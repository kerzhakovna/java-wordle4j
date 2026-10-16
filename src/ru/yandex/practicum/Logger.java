package ru.yandex.practicum;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
    private final PrintWriter printWriter;

    public Logger(String path) throws FileNotFoundException {
        this.printWriter = new PrintWriter(path);
    }

    public void print(String logInfo) {
        LocalDateTime currentDateTime = LocalDateTime.now();
        printWriter.printf("[%s] %s%n", currentDateTime.format(formatter));
    }

}
