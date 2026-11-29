package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class DietPreferenceTest {

    @ParameterizedTest
    @MethodSource("provideDifferentDietPreferences")
    public void testDietPreferenceInequality(DietPreference testDietPreference1, DietPreference testDietPreference2) {
        EqualityTestHelper.assertInequality(testDietPreference1, testDietPreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalDietPreferences")
    public void testDietPreferenceEquality(DietPreference testDietPreference1, DietPreference testDietPreference2) {
        EqualityTestHelper.assertEquality(testDietPreference1, testDietPreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalDietPreferences")
    public void testDietPreferenceHashcodeEquality(DietPreference testDietPreference1, DietPreference testDietPreference2) {
        EqualityTestHelper.assertHashcodeEquality(testDietPreference1, testDietPreference2);
    }

    @Test
    public void testDietPreferenceDifferentTypeInequality() {
        DietPreference dietPreference = new DietPreference();
        dietPreference.setUserId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(dietPreference);
    }

    private static Stream<Arguments> provideDifferentDietPreferences() {
        DietPreference dietPreference1 = new DietPreference();
        dietPreference1.setUserId(1L);

        DietPreference dietPreference2 = new DietPreference();
        dietPreference2.setUserId(2L);

        DietPreference dietPreferenceNull = new DietPreference();
        dietPreferenceNull.setUserId(null);

        DietPreference dietPreferenceNull2 = new DietPreference();
        dietPreferenceNull2.setUserId(null);

        DietPreference dietPreference1AllFields = new DietPreference();
        dietPreference1AllFields.setUserId(1L);
        dietPreference1AllFields.setImportance(5);

        DietPreference dietPreference2AllFields = new DietPreference();
        dietPreference2AllFields.setUserId(2L);
        dietPreference2AllFields.setImportance(5);

        return Stream.of(
                Arguments.of(dietPreference1, dietPreference2),
                Arguments.of(dietPreference1, dietPreferenceNull),
                Arguments.of(dietPreferenceNull, dietPreferenceNull2),
                Arguments.of(dietPreference1, null),
                Arguments.of(dietPreference1AllFields, dietPreference2AllFields));
    }

    private static Stream<Arguments> provideIdenticalDietPreferences() {
        DietPreference dietPreference1 = new DietPreference();
        dietPreference1.setUserId(1L);

        DietPreference dietPreference2 = new DietPreference();
        dietPreference2.setUserId(1L);

        DietPreference dietPreference1AllFields = new DietPreference();
        dietPreference1AllFields.setUserId(1L);
        dietPreference1AllFields.setImportance(5);

        return Stream.of(
                Arguments.of(dietPreference1, dietPreference1),
                Arguments.of(dietPreference1, dietPreference2),
                Arguments.of(dietPreference1, dietPreference1AllFields));
    }
}
