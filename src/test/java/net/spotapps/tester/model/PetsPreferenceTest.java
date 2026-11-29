package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class PetsPreferenceTest {

    @ParameterizedTest
    @MethodSource("provideDifferentPetsPreferences")
    public void testPetsPreferenceInequality(PetsPreference testPetsPreference1,
            PetsPreference testPetsPreference2) {
        EqualityTestHelper.assertInequality(testPetsPreference1, testPetsPreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalPetsPreferences")
    public void testPetsPreferenceEquality(PetsPreference testPetsPreference1,
            PetsPreference testPetsPreference2) {
        EqualityTestHelper.assertEquality(testPetsPreference1, testPetsPreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalPetsPreferences")
    public void testPetsPreferenceHashcodeEquality(PetsPreference testPetsPreference1,
            PetsPreference testPetsPreference2) {
        EqualityTestHelper.assertHashcodeEquality(testPetsPreference1, testPetsPreference2);
    }

    @Test
    public void testPetsPreferenceDifferentTypeInequality() {
        EqualityTestHelper.assertDifferentTypeInequality(createFullPetsPreference(1L));
    }

    private static Stream<Arguments> provideDifferentPetsPreferences() {
        PetsPreference petsPreference1 = new PetsPreference();
        petsPreference1.setUserId(1L);

        PetsPreference petsPreference2 = new PetsPreference();
        petsPreference2.setUserId(2L);

        PetsPreference petsPreferenceNull1 = new PetsPreference();
        PetsPreference petsPreferenceNull2 = new PetsPreference();

        PetsPreference petsPreference1AllFields = createFullPetsPreference(1L);
        PetsPreference petsPreference2AllFields = createFullPetsPreference(2L);

        return Stream.of(
                Arguments.of(petsPreference1, petsPreference2),
                Arguments.of(petsPreference1, petsPreferenceNull1),
                Arguments.of(petsPreferenceNull1, petsPreferenceNull2),
                Arguments.of(petsPreference1, null),
                Arguments.of(petsPreference1AllFields, petsPreference2AllFields));
    }

    private static Stream<Arguments> provideIdenticalPetsPreferences() {
        PetsPreference petsPreference1 = new PetsPreference();
        petsPreference1.setUserId(1L);

        PetsPreference petsPreference2 = new PetsPreference();
        petsPreference2.setUserId(1L);

        PetsPreference petsPreference1AllFields = createFullPetsPreference(1L);

        return Stream.of(
                Arguments.of(petsPreference1, petsPreference1),
                Arguments.of(petsPreference1, petsPreference2),
                Arguments.of(petsPreference1, petsPreference1AllFields));
    }

    private static PetsPreference createFullPetsPreference(Long userId) {
        PetsPreference petsPreference = new PetsPreference();
        petsPreference.setUserId(userId);
        petsPreference.setImportance(5);
        petsPreference.setIsAllowed(true);
        return petsPreference;
    }
}
