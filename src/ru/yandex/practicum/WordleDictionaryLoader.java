package ru.yandex.practicum;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/*
этот класс содержит в себе всю рутину по работе с файлами словарей и с кодировками
    ему нужны методы по загрузке списка слов из файла по имени файла
    на выходе должен быть класс WordleDictionary
 */
public class WordleDictionaryLoader {

    private final Logger logger;

    public WordleDictionaryLoader(Logger logger) {
        this.logger = logger;
    }

    public WordleDictionary readFile(String path) {
        try(BufferedReader reader = new BufferedReader(new FileReader(path, StandardCharsets.UTF_8))) {
            List<String> words = readFile(reader);

            logger.print("Успешное чтение файла по пути: %s".formatted(path));
            return new WordleDictionary(words, logger);
        } catch (IOException e) {
            logger.print("Ошибка чтения файла по пути: %s".formatted(path));
            return null;
        }
    }

    private List<String> readFile(BufferedReader reader) throws IOException {
        List<String> words = new ArrayList<>();
        while (reader.ready()) {
            String word = reader.readLine()
                    .toLowerCase()
                    .replace('ё', 'е');
            words.add(word);
        }
        return words;
    }

}
