package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class TravelPreferenceTest {

    @ParameterizedTest
    @MethodSource("provideDifferentTravelPreferences")
    public void testTravelPreferenceInequality(TravelPreference testTravelPreference1,
            TravelPreference testTravelPreference2) {
        EqualityTestHelper.assertInequality(testTravelPreference1, testTravelPreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalTravelPreferences")
    public void testTravelPreferenceEquality(TravelPreference testTravelPreference1,
            TravelPreference testTravelPreference2) {
        EqualityTestHelper.assertEquality(testTravelPreference1, testTravelPreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalTravelPreferences")
    public void testTravelPreferenceHashcodeEquality(TravelPreference testTravelPreference1,
            TravelPreference testTravelPreference2) {
        EqualityTestHelper.assertHashcodeEquality(testTravelPreference1, testTravelPreference2);
    }

    @Test
    public void testTravelPreferenceDifferentTypeInequality() {
        EqualityTestHelper.assertDifferentTypeInequality(createFullTravelPreference(1L));
    }

    private static Stream<Arguments> provideDifferentTravelPreferences() {
        TravelPreference travelPreference1 = new TravelPreference();
        travelPreference1.setUserId(1L);

        TravelPreference travelPreference2 = new TravelPreference();
        travelPreference2.setUserId(2L);

        TravelPreference travelPreferenceNull1 = new TravelPreference();
        TravelPreference travelPreferenceNull2 = new TravelPreference();

        TravelPreference travelPreference1AllFields = createFullTravelPreference(1L);
        TravelPreference travelPreference2AllFields = createFullTravelPreference(2L);

        return Stream.of(
                Arguments.of(travelPreference1, travelPreference2),
                Arguments.of(travelPreference1, travelPreferenceNull1),
                Arguments.of(travelPreferenceNull1, travelPreferenceNull2),
                Arguments.of(travelPreference1, null),
                Arguments.of(travelPreference1AllFields, travelPreference2AllFields));
    }

    private static Stream<Arguments> provideIdenticalTravelPreferences() {
        TravelPreference travelPreference1 = new TravelPreference();
        travelPreference1.setUserId(1L);

        TravelPreference travelPreference2 = new TravelPreference();
        travelPreference2.setUserId(1L);

        TravelPreference travelPreference1AllFields = createFullTravelPreference(1L);

        return Stream.of(
                Arguments.of(travelPreference1, travelPreference1),
                Arguments.of(travelPreference1, travelPreference2),
                Arguments.of(travelPreference1, travelPreference1AllFields));
    }

    private static TravelPreference createFullTravelPreference(Long userId) {
        TravelPreference travelPreference = new TravelPreference();
        travelPreference.setUserId(userId);
        travelPreference.setFrequency(new TravelFrequency("Often"));
        travelPreference.setImportance(5);
        return travelPreference;
    }
}
