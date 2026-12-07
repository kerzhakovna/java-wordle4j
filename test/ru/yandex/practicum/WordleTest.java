package ru.yandex.practicum;

import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WordleTest {
    private final PrintWriter log = new PrintWriter(System.out, true);
    private final StringWriter console = new StringWriter();
    private final WordleGame game = new WordleGame(
            new WordleDictionary(List.of("маска", "касса"), log), log, "маска");

    @Test
    void playsToVictoryUsingEnterAfterInvalidInputAndFirstGuess() throws Exception {
        play("abcde\nкасса\n\n");

        String output = console.toString();
        assertTrue(output.contains("Введите слово из пяти русских букв"));
        assertTrue(output.contains("^++-+"));
        assertTrue(output.contains("+++++"));
        assertTrue(output.contains("Вы победили!"));
        assertTrue(output.contains("Загаданное слово: маска"));
        assertEquals(4, game.getSteps());
    }

    @Test
    void revealsAnswerAfterSixIncorrectGuesses() throws Exception {
        play("касса\n".repeat(6));

        assertTrue(console.toString().contains("Вы проиграли."));
        assertTrue(console.toString().contains("Загаданное слово: маска"));
        assertEquals(0, game.getSteps());
    }

    @Test
    void stopsOnEndOfInput() throws Exception {
        play("");

        assertEquals(6, game.getSteps());
        assertFalse(console.toString().contains("Загаданное слово"));
    }

    private void play(String input) throws Exception {
        try (BufferedReader reader = new BufferedReader(new StringReader(input))) {
            Wordle.play(game, reader, new PrintWriter(console, true), log);
        }
    }
}
