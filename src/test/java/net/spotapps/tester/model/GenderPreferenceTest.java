package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class GenderPreferenceTest {

    @ParameterizedTest
    @MethodSource("provideDifferentGenderPreferences")
    public void testGenderPreferenceInequality(GenderPreference testGenderPreference1,
            GenderPreference testGenderPreference2) {
        EqualityTestHelper.assertInequality(testGenderPreference1, testGenderPreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalGenderPreferences")
    public void testGenderPreferenceEquality(GenderPreference testGenderPreference1,
            GenderPreference testGenderPreference2) {
        EqualityTestHelper.assertEquality(testGenderPreference1, testGenderPreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalGenderPreferences")
    public void testGenderPreferenceHashcodeEquality(GenderPreference testGenderPreference1,
            GenderPreference testGenderPreference2) {
        EqualityTestHelper.assertHashcodeEquality(testGenderPreference1, testGenderPreference2);
    }

    @Test
    public void testGenderPreferenceDifferentTypeInequality() {
        EqualityTestHelper.assertDifferentTypeInequality(createFullGenderPreference(1L));
    }

    private static Stream<Arguments> provideDifferentGenderPreferences() {
        GenderPreference genderPreference1 = new GenderPreference();
        genderPreference1.setUserId(1L);

        GenderPreference genderPreference2 = new GenderPreference();
        genderPreference2.setUserId(2L);

        GenderPreference genderPreferenceNull1 = new GenderPreference();
        GenderPreference genderPreferenceNull2 = new GenderPreference();

        GenderPreference genderPreference1AllFields = createFullGenderPreference(1L);
        GenderPreference genderPreference2AllFields = createFullGenderPreference(2L);

        return Stream.of(
                Arguments.of(genderPreference1, genderPreference2),
                Arguments.of(genderPreference1, genderPreferenceNull1),
                Arguments.of(genderPreferenceNull1, genderPreferenceNull2),
                Arguments.of(genderPreference1, null),
                Arguments.of(genderPreference1AllFields, genderPreference2AllFields));
    }

    private static Stream<Arguments> provideIdenticalGenderPreferences() {
        GenderPreference genderPreference1 = new GenderPreference();
        genderPreference1.setUserId(1L);

        GenderPreference genderPreference2 = new GenderPreference();
        genderPreference2.setUserId(1L);

        GenderPreference genderPreference1AllFields = createFullGenderPreference(1L);

        return Stream.of(
                Arguments.of(genderPreference1, genderPreference1),
                Arguments.of(genderPreference1, genderPreference2),
                Arguments.of(genderPreference1, genderPreference1AllFields));
    }

    private static GenderPreference createFullGenderPreference(Long userId) {
        GenderPreference genderPreference = new GenderPreference();
        genderPreference.setUserId(userId);
        genderPreference.setGender(new Gender("Man"));
        genderPreference.setTrans(true);
        genderPreference.setOrientation(new Orientation("Straight"));
        return genderPreference;
    }
}
