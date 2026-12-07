package ru.yandex.practicum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.exceptions.InvalidWordException;
import ru.yandex.practicum.exceptions.WordNotFound;

import java.io.PrintWriter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WordleGameTest {
    private WordleGame game;

    @BeforeEach
    void createGame() {
        PrintWriter log = new PrintWriter(System.out, true);
        game = new WordleGame(new WordleDictionary(List.of("маска", "касса", "ЖЁЛЧЬ"), log), log, "маска");
    }

    @Test
    void rejectsMalformedAndUnknownInputWithoutSpendingAttempts() {
        for (String invalid : List.of("", "маск", "масками", "маскa", "кас-а", "12345")) {
            assertThrows(InvalidWordException.class, () -> game.validateWorld(invalid));
        }

        assertThrows(WordNotFound.class, () -> game.validateWorld("герой"));
        assertEquals(6, game.getSteps());
        assertFalse(game.isWin());
        assertFalse(game.isGameOver());
    }

    @Test
    void normalizesInputAndSkipsPreviousWordsWhenSuggesting() throws Exception {
        assertEquals("-----", game.validateWorld("ЖЁЛЧЬ"));
        assertEquals("^++-+", game.validateWorld("КАССА"));
        assertEquals("маска", game.getHint());
        assertEquals("+++++", game.validateWorld("МаСкА"));
        assertTrue(game.isWin());
        assertTrue(game.isGameOver());
    }

    @Test
    void allowsWinningOnSixthAttemptAndRejectsMovesAfterGameOver() throws Exception {
        for (int i = 0; i < 5; i++) {
            game.validateWorld("касса");
        }
        assertEquals(1, game.getSteps());
        assertFalse(game.isGameOver());
        game.validateWorld("маска");
        assertTrue(game.isWin());
        assertTrue(game.isGameOver());
        assertThrows(IllegalStateException.class, () -> game.validateWorld("касса"));
        assertEquals(0, game.getSteps());
    }
}
