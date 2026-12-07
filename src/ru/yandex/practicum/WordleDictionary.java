package ru.yandex.practicum;

import ru.yandex.practicum.exceptions.FileReadingException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Pattern;

/*
этот класс содержит в себе список слов List<String>
    его методы похожи на методы списка, но учитывают особенности игры
    также этот класс может содержать рутинные функции по сравнению слов, букв и т.д.
 */
public class WordleDictionary {
    private static final int WORD_LENGTH = 5;
    private static final Pattern RUSSIAN_WORD = Pattern.compile("[а-я]{" + WORD_LENGTH + "}");

    private final List<String> words;
    private final Set<String> wordSet;

    public WordleDictionary(List<String> words, PrintWriter log) {
        this.words = words.stream()
                .map(WordleDictionary::normalize)
                .filter(WordleDictionary::isGameWord)
                .distinct()
                .toList();
        if (this.words.isEmpty()) {
            throw new FileReadingException("В словаре нет подходящих слов");
        }
        wordSet = Set.copyOf(this.words);
        log.printf("Слов в игровом словаре: %d%n", this.words.size());
    }

    public static String normalize(String word) {
        return word.toLowerCase(Locale.ROOT).replace('ё', 'е');
    }

    public static boolean isGameWord(String word) {
        return RUSSIAN_WORD.matcher(word).matches();
    }

    public String getRandomWorld() {
        return randomWord(words);
    }

    public boolean contains(String word) {
        return wordSet.contains(word);
    }

    public String getHint(Map<String, String> history) {
        List<String> candidates = words.stream()
                .filter(word -> !history.containsKey(word))
                .filter(word -> checkWord(word, history))
                .toList();
        if (candidates.isEmpty()) {
            throw new IllegalStateException("Нет подходящих слов для подсказки");
        }
        return randomWord(candidates);
    }

    public boolean checkWord(String candidate, Map<String, String> history) {
        for (Map.Entry<String, String> guess : history.entrySet()) {
            if (!compare(guess.getKey(), candidate).equals(guess.getValue())) {
                return false;
            }
        }
        return true;
    }

    public static String compare(String guess, String answer) {
        StringBuilder feedback = new StringBuilder("-".repeat(WORD_LENGTH));
        int[] remaining = new int['я' - 'а' + 1];

        for (int i = 0; i < WORD_LENGTH; i++) {
            char letter = answer.charAt(i);
            if (guess.charAt(i) == letter) {
                feedback.setCharAt(i, '+');
            } else {
                remaining[letter - 'а']++;
            }
        }

        for (int i = 0; i < WORD_LENGTH; i++) {
            int letter = guess.charAt(i) - 'а';
            if (feedback.charAt(i) == '-' && remaining[letter] > 0) {
                feedback.setCharAt(i, '^');
                remaining[letter]--;
            }
        }
        return feedback.toString();
    }

    private static String randomWord(List<String> candidates) {
        return candidates.get(ThreadLocalRandom.current().nextInt(candidates.size()));
    }
}
