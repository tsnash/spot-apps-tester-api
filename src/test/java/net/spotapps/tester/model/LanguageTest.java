package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class LanguageTest {

    @ParameterizedTest
    @MethodSource("provideDifferentLanguages")
    public void testLanguageInequality(Language testLanguage1, Language testLanguage2) {
        EqualityTestHelper.assertInequality(testLanguage1, testLanguage2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalLanguages")
    public void testLanguageEquality(Language testLanguage1, Language testLanguage2) {
        EqualityTestHelper.assertEquality(testLanguage1, testLanguage2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalLanguages")
    public void testLanguageHashcodeEquality(Language testLanguage1, Language testLanguage2) {
        EqualityTestHelper.assertHashcodeEquality(testLanguage1, testLanguage2);
    }

    @Test
    public void testLanguageDifferentTypeInequality() {
        EqualityTestHelper.assertDifferentTypeInequality(createFullLanguage(1L));
    }

    private static Stream<Arguments> provideDifferentLanguages() {
        Language language1 = new Language();
        language1.setLanguageId(1L);

        Language language2 = new Language();
        language2.setLanguageId(2L);

        Language languageNull1 = new Language();
        Language languageNull2 = new Language();

        Language language1AllFields = createFullLanguage(1L);
        Language language2AllFields = createFullLanguage(2L);

        return Stream.of(
                Arguments.of(language1, language2),
                Arguments.of(language1, languageNull1),
                Arguments.of(languageNull1, languageNull2),
                Arguments.of(language1, null),
                Arguments.of(language1AllFields, language2AllFields));
    }

    private static Stream<Arguments> provideIdenticalLanguages() {
        Language language1 = new Language();
        language1.setLanguageId(1L);

        Language language2 = new Language();
        language2.setLanguageId(1L);

        Language language1AllFields = createFullLanguage(1L);

        return Stream.of(
                Arguments.of(language1, language1),
                Arguments.of(language1, language2),
                Arguments.of(language1, language1AllFields));
    }

    private static Language createFullLanguage(Long languageId) {
        Language language = new Language();
        language.setLanguageId(languageId);
        language.setName("English");
        language.setFluency(new FluencyLevel("Native"));
        return language;
    }
}
