package ru.yandex.practicum;

import ru.yandex.practicum.exceptions.InvalidWordException;
import ru.yandex.practicum.exceptions.WordNotFound;

import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

/*
в этом классе хранится словарь и состояние игры
    текущий шаг
    всё что пользователь вводил
    правильный ответ

в этом классе нужны методы, которые
    проанализируют совпадение слова с ответом
    предложат слово-подсказку с учётом всего, что вводил пользователь ранее

не забудьте про специальные типы исключений для игровых и неигровых ошибок
 */
public class WordleGame {

    private static final int MAX_STEPS = 6;
    private final WordleDictionary dictionary;
    private final Map<String, String> history = new HashMap<>();
    private final PrintWriter log;
    private final String answer;
    private int steps = MAX_STEPS;
    private boolean win;

    public WordleGame(WordleDictionary dictionary, PrintWriter log) {
        this(dictionary, log, dictionary.getRandomWorld());
    }

    public WordleGame(WordleDictionary dictionary, PrintWriter log, String answer) {
        if (!dictionary.contains(answer)) {
            throw new IllegalArgumentException("Загаданное слово отсутствует в словаре");
        }

        this.dictionary = dictionary;
        this.log = log;
        this.answer = answer;
        log.printf("Игра началась. Попыток: %d%n", steps);
    }

    public String validateWorld(String input) throws InvalidWordException, WordNotFound {
        if (isGameOver()) {
            throw new IllegalStateException("Игра уже завершена");
        }

        String word = WordleDictionary.normalize(input);
        if (!WordleDictionary.isGameWord(word)) {
            throw new InvalidWordException("Введите слово из пяти русских букв");
        }
        if (!dictionary.contains(word)) {
            throw new WordNotFound("Слово не найдено в словаре");
        }

        String feedback = WordleDictionary.compare(word, answer);
        history.put(word, feedback);
        steps--;

        win = word.equals(answer);
        log.printf("Ход: %s %s. Осталось попыток: %d. Победа: %b%n", word, feedback, steps, win);
        return feedback;
    }

    public String getAnswer() {
        return answer;
    }

    public int getSteps() {
        return steps;
    }

    public boolean isGameOver() {
        return steps == 0 || win;
    }

    public boolean isWin() {
        return win;
    }

    public String getHint() {
        if (isGameOver()) {
            throw new IllegalStateException("Игра уже завершена");
        }
        if (!dictionary.checkWord(answer, history)) {
            throw new IllegalStateException("Загаданное слово не соответствует истории ходов");
        }
        return dictionary.getHint(history);
    }
}
