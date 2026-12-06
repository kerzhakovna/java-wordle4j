package ru.yandex.practicum;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ru.yandex.practicum.exceptions.FileReadingException;

import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class WordleDictionaryLoaderTest {
    @TempDir
    Path folder;

    private final WordleDictionaryLoader loader = new WordleDictionaryLoader(new PrintWriter(System.out, true));

    @Test
    void readsUtf8ThroughLastLine() throws Exception {
        Path file = folder.resolve("words.txt");
        Files.writeString(file, "длинноеслово\nЖЁЛЧЬ\nмаска", StandardCharsets.UTF_8);

        WordleDictionary dictionary = loader.readFile(file.toString());

        assertTrue(dictionary.contains("желчь"));
        assertTrue(dictionary.contains("маска"));
        assertFalse(dictionary.contains("длинноеслово"));
    }

    @Test
    void reportsMissingDictionary() {
        assertThrows(FileReadingException.class, () -> loader.readFile(folder.resolve("missing.txt").toString()));
    }

    @Test
    void reportsDictionaryWithoutPlayableWords() throws Exception {
        Path file = folder.resolve("empty.txt");
        Files.writeString(file, "а\nля-ля", StandardCharsets.UTF_8);
        assertThrows(FileReadingException.class, () -> loader.readFile(file.toString()));
    }
}
