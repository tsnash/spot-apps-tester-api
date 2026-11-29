package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class ReligionPreferenceTest {

    @ParameterizedTest
    @MethodSource("provideDifferentReligionPreferences")
    public void testReligionPreferenceInequality(ReligionPreference testReligionPreference1,
            ReligionPreference testReligionPreference2) {
        EqualityTestHelper.assertInequality(testReligionPreference1, testReligionPreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalReligionPreferences")
    public void testReligionPreferenceEquality(ReligionPreference testReligionPreference1,
            ReligionPreference testReligionPreference2) {
        EqualityTestHelper.assertEquality(testReligionPreference1, testReligionPreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalReligionPreferences")
    public void testReligionPreferenceHashcodeEquality(ReligionPreference testReligionPreference1,
            ReligionPreference testReligionPreference2) {
        EqualityTestHelper.assertHashcodeEquality(testReligionPreference1, testReligionPreference2);
    }

    @Test
    public void testReligionPreferenceDifferentTypeInequality() {
        EqualityTestHelper.assertDifferentTypeInequality(createFullReligionPreference(1L));
    }

    private static Stream<Arguments> provideDifferentReligionPreferences() {
        ReligionPreference religionPreference1 = new ReligionPreference();
        religionPreference1.setUserId(1L);

        ReligionPreference religionPreference2 = new ReligionPreference();
        religionPreference2.setUserId(2L);

        ReligionPreference religionPreferenceNull1 = new ReligionPreference();
        ReligionPreference religionPreferenceNull2 = new ReligionPreference();

        ReligionPreference religionPreference1AllFields = createFullReligionPreference(1L);
        ReligionPreference religionPreference2AllFields = createFullReligionPreference(2L);

        return Stream.of(
                Arguments.of(religionPreference1, religionPreference2),
                Arguments.of(religionPreference1, religionPreferenceNull1),
                Arguments.of(religionPreferenceNull1, religionPreferenceNull2),
                Arguments.of(religionPreference1, null),
                Arguments.of(religionPreference1AllFields, religionPreference2AllFields));
    }

    private static Stream<Arguments> provideIdenticalReligionPreferences() {
        ReligionPreference religionPreference1 = new ReligionPreference();
        religionPreference1.setUserId(1L);

        ReligionPreference religionPreference2 = new ReligionPreference();
        religionPreference2.setUserId(1L);

        ReligionPreference religionPreference1AllFields = createFullReligionPreference(1L);

        return Stream.of(
                Arguments.of(religionPreference1, religionPreference1),
                Arguments.of(religionPreference1, religionPreference2),
                Arguments.of(religionPreference1, religionPreference1AllFields));
    }

    private static ReligionPreference createFullReligionPreference(Long userId) {
        ReligionPreference religionPreference = new ReligionPreference();
        religionPreference.setUserId(userId);
        religionPreference.setReligion(new Religion("Christianity", "Catholic"));
        religionPreference.setImportance(5);
        religionPreference.setSameReligion(true);
        return religionPreference;
    }
}
