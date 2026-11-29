package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class LanguagePreferenceTest {

    @ParameterizedTest
    @MethodSource("provideDifferentLanguagePreferences")
    public void testLanguagePreferenceInequality(LanguagePreference testLanguagePreference1,
            LanguagePreference testLanguagePreference2) {
        EqualityTestHelper.assertInequality(testLanguagePreference1, testLanguagePreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalLanguagePreferences")
    public void testLanguagePreferenceEquality(LanguagePreference testLanguagePreference1,
            LanguagePreference testLanguagePreference2) {
        EqualityTestHelper.assertEquality(testLanguagePreference1, testLanguagePreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalLanguagePreferences")
    public void testLanguagePreferenceHashcodeEquality(LanguagePreference testLanguagePreference1,
            LanguagePreference testLanguagePreference2) {
        EqualityTestHelper.assertHashcodeEquality(testLanguagePreference1, testLanguagePreference2);
    }

    @Test
    public void testLanguagePreferenceDifferentTypeInequality() {
        LanguagePreference languagePreference = new LanguagePreference();
        languagePreference.setUserId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(languagePreference);
    }

    private static Stream<Arguments> provideDifferentLanguagePreferences() {
        LanguagePreference languagePreference1 = new LanguagePreference();
        languagePreference1.setUserId(1L);

        LanguagePreference languagePreference2 = new LanguagePreference();
        languagePreference2.setUserId(2L);

        LanguagePreference languagePreferenceNull = new LanguagePreference();
        languagePreferenceNull.setUserId(null);

        LanguagePreference languagePreferenceNull2 = new LanguagePreference();
        languagePreferenceNull2.setUserId(null);

        LanguagePreference languagePreference1AllFields = new LanguagePreference();
        languagePreference1AllFields.setUserId(1L);
        languagePreference1AllFields.setImportance(5);

        LanguagePreference languagePreference2AllFields = new LanguagePreference();
        languagePreference2AllFields.setUserId(2L);
        languagePreference2AllFields.setImportance(5);

        return Stream.of(
                Arguments.of(languagePreference1, languagePreference2),
                Arguments.of(languagePreference1, languagePreferenceNull),
                Arguments.of(languagePreferenceNull, languagePreferenceNull2),
                Arguments.of(languagePreference1, null),
                Arguments.of(null, languagePreference1),
                Arguments.of(languagePreference1AllFields, languagePreference2AllFields));
    }

    private static Stream<Arguments> provideIdenticalLanguagePreferences() {
        LanguagePreference languagePreference1 = new LanguagePreference();
        languagePreference1.setUserId(1L);

        LanguagePreference languagePreference2 = new LanguagePreference();
        languagePreference2.setUserId(1L);

        LanguagePreference languagePreference1AllFields = new LanguagePreference();
        languagePreference1AllFields.setUserId(1L);
        languagePreference1AllFields.setImportance(5);

        LanguagePreference languagePreferenceDifferentImportance = new LanguagePreference();
        languagePreferenceDifferentImportance.setUserId(1L);
        languagePreferenceDifferentImportance.setImportance(3);

        return Stream.of(
                Arguments.of(languagePreference1, languagePreference1),
                Arguments.of(languagePreference1, languagePreference2),
                Arguments.of(languagePreference1, languagePreference1AllFields),
                Arguments.of(languagePreference1AllFields, languagePreferenceDifferentImportance));
    }
}
