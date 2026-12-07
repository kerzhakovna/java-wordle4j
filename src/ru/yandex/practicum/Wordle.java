package ru.yandex.practicum;

import ru.yandex.practicum.exceptions.GameException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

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
    private static final Path LOG_PATH = Path.of("logs.txt");

    public static void main(String[] args) {
        try (PrintWriter log = new PrintWriter(Files.newBufferedWriter(LOG_PATH, StandardCharsets.UTF_8), true)) {
            initAndStartPlay(log);
        } catch (Exception e) {
            System.err.println("Не удалось инициализировать приложение.");
            e.printStackTrace(System.err);
        }
    }

    static void initAndStartPlay(PrintWriter log) {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            WordleDictionary dictionary = new WordleDictionaryLoader(log).readFile(DICTIONARY_PATH);
            WordleGame game = new WordleGame(dictionary, log);
            play(game, reader, new PrintWriter(System.out, true), log);
        } catch (IOException e) {
            e.printStackTrace(log);
        }
    }

    static void play(WordleGame game, BufferedReader reader, PrintWriter output, PrintWriter log) throws IOException {
        output.println("Угадайте слово из пяти русских букв за шесть попыток.");
        output.println("+ буква на месте, ^ буква на другой позиции, - совпадения нет.");
        output.println("Нажмите Enter на пустой строке, чтобы компьютер сделал ход.");

        while (!game.isGameOver()) {
            String input = reader.readLine();
            if (input == null) {
                log.printf("Ввод завершён. Осталось попыток: %d%n", game.getSteps());
                return;
            }

            if (input.isEmpty()) {
                input = game.getHint();
                output.println(input);
            }

            try {
                output.println(game.validateWorld(input));
            } catch (GameException e) {
                output.println(e.getMessage());
            }
        }

        output.println(game.isWin() ? "Вы победили!" : "Вы проиграли.");
        output.println("Загаданное слово: " + game.getAnswer());
    }
}
