package ru.yandex.practicum;

import java.io.*;

/*
в главном классе нам нужно:
    создать лог-файл (он должен передаваться во все классы)
    создать загрузчик словарей WordleDictionaryLoader
    загрузить словарь WordleDictionary с помощью класса WordleDictionaryLoader
    затем создать игру WordleGame и передать ей словарь
    вызвать игровой метод в котором в цикле опрашивать пользователя и передавать информацию в игру
    вывести состояние игры и конечный результат
 */
public class Wordle {

    private static final String DICTIONARY_PATH = "words_ru.txt";

    public static void main(String[] args) {
        try {
            Logger logger = new Logger("./logs.txt");
            WordleDictionaryLoader loader = new WordleDictionaryLoader(logger);
            WordleDictionary dictionary = loader.readFile(DICTIONARY_PATH);
            WordleGame game = new WordleGame(dictionary, logger);


        } catch (Exception e) {

        }
    }

    public void startGame(WordleGame wordleGame) {
        try (
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out))
        ) {
            writer.write("Добро пожаловать в игру Wordle!\n");

        } catch (IOException e) {

        }
    }

}
