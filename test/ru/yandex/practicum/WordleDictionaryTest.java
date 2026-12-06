package ru.yandex.practicum;

import org.junit.jupiter.api.Test;

import java.io.PrintWriter;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class WordleDictionaryTest {
    private final PrintWriter log = new PrintWriter(System.out, true);

    @Test
    void matchesExactLettersBeforeMisplacedRepeats() {
        assertEquals("^++-+", WordleDictionary.compare("касса", "маска"));
        assertEquals("^-^++", WordleDictionary.compare("ссаса", "касса"));
        assertEquals("+^-^-", WordleDictionary.compare("гонец", "герой"));
    }

    @Test
    void findsCandidateThatReproducesAllEarlierFeedback() {
        WordleDictionary dictionary = new WordleDictionary(List.of("маска", "касса", "майка"), log);
        Map<String, String> history = Map.of("касса", "^++-+", "майка", "++-++");

        assertTrue(dictionary.checkWord("маска", history));
        assertEquals("маска", dictionary.getHint(history));
    }

    @Test
    void filtersAndNormalizesDictionaryWords() {
        WordleDictionary dictionary = new WordleDictionary(List.of("ЖЁЛЧЬ", "желчь", "хи-хи", "окно"), log);
        assertEquals("желчь", dictionary.getRandomWorld());
        assertFalse(dictionary.contains("хи-хи"));
        assertFalse(dictionary.contains("окно"));
    }
}
