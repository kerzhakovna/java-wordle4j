package ru.yandex.practicum;

import java.util.LinkedHashMap;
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

    private final WordleDictionary dictionary;

    private final Map<String, Integer> hints = new LinkedHashMap<>();

    private final Logger logger;

    private String answer;

    private int steps;

    public WordleGame(WordleDictionary dictionary, Logger logger) {
        this.dictionary = dictionary;
        this.logger = logger;
    }


    public String getAnswer() {
        return answer;
    }

    public int getSteps() {
        return steps;
    }
}
