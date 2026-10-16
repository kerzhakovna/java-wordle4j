package ru.yandex.practicum;

import java.util.List;
import java.util.Random;

/*
этот класс содержит в себе список слов List<String>
    его методы похожи на методы списка, но учитывают особенности игры
    также этот класс может содержать рутинные функции по сравнению слов, букв и т.д.
 */
public class WordleDictionary {

    private List<String> words;
    private final Logger logger;
    private final Random random;

    public WordleDictionary(List<String> words, Logger logger) {
        this.logger = logger;
        this.words = words;
        random = new Random();
    }

    public String getRandomWorld() {
        int randomIndex = random.nextInt();
        return words.get(randomIndex);
    }

}
