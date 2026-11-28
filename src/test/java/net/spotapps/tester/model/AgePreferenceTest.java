package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class AgePreferenceTest {

    @ParameterizedTest
    @MethodSource("provideDifferentAgePreferences")
    public void testAgePreferenceInequality(AgePreference testAgePreference1, AgePreference testAgePreference2) {
        EqualityTestHelper.assertInequality(testAgePreference1, testAgePreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalAgePreferences")
    public void testAgePreferenceEquality(AgePreference testAgePreference1, AgePreference testAgePreference2) {
        EqualityTestHelper.assertEquality(testAgePreference1, testAgePreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalAgePreferences")
    public void testAgePreferenceHashcodeEquality(AgePreference testAgePreference1, AgePreference testAgePreference2) {
        EqualityTestHelper.assertHashcodeEquality(testAgePreference1, testAgePreference2);
    }

    @Test
    public void testAgePreferenceDifferentTypeInequality() {
        EqualityTestHelper.assertDifferentTypeInequality(createFullAgePreference(1L));
    }

    private static Stream<Arguments> provideDifferentAgePreferences() {
        AgePreference agePreference1 = new AgePreference();
        agePreference1.setUserId(1L);

        AgePreference agePreference2 = new AgePreference();
        agePreference2.setUserId(2L);

        AgePreference agePreferenceNull1 = new AgePreference();
        AgePreference agePreferenceNull2 = new AgePreference();

        AgePreference agePreference1AllFields = createFullAgePreference(1L);
        AgePreference agePreference2AllFields = createFullAgePreference(2L);

        return Stream.of(
                Arguments.of(agePreference1, agePreference2),
                Arguments.of(agePreference1, agePreferenceNull1),
                Arguments.of(agePreferenceNull1, agePreferenceNull2),
                Arguments.of(agePreference1, null),
                Arguments.of(agePreference1AllFields, agePreference2AllFields));
    }

    private static Stream<Arguments> provideIdenticalAgePreferences() {
        AgePreference agePreference1 = new AgePreference();
        agePreference1.setUserId(1L);

        AgePreference agePreference2 = new AgePreference();
        agePreference2.setUserId(1L);

        AgePreference agePreference1AllFields = createFullAgePreference(1L);

        return Stream.of(
                Arguments.of(agePreference1, agePreference1),
                Arguments.of(agePreference1, agePreference2),
                Arguments.of(agePreference1, agePreference1AllFields));
    }

    private static AgePreference createFullAgePreference(Long userId) {
        AgePreference agePreference = new AgePreference();
        agePreference.setUserId(userId);
        agePreference.setDay("01");
        agePreference.setMonth("01");
        agePreference.setYear("2000");
        agePreference.setMinAge(18);
        agePreference.setMaxAge(30);
        return agePreference;
    }
}
