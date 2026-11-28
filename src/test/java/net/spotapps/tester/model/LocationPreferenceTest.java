package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class LocationPreferenceTest {

    @ParameterizedTest
    @MethodSource("provideDifferentLocationPreferences")
    public void testLocationPreferenceInequality(LocationPreference testLocationPreference1,
            LocationPreference testLocationPreference2) {
        EqualityTestHelper.assertInequality(testLocationPreference1, testLocationPreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalLocationPreferences")
    public void testLocationPreferenceEquality(LocationPreference testLocationPreference1,
            LocationPreference testLocationPreference2) {
        EqualityTestHelper.assertEquality(testLocationPreference1, testLocationPreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalLocationPreferences")
    public void testLocationPreferenceHashcodeEquality(LocationPreference testLocationPreference1,
            LocationPreference testLocationPreference2) {
        EqualityTestHelper.assertHashcodeEquality(testLocationPreference1, testLocationPreference2);
    }

    @Test
    public void testLocationPreferenceDifferentTypeInequality() {
        EqualityTestHelper.assertDifferentTypeInequality(createFullLocationPreference(1L));
    }

    private static Stream<Arguments> provideDifferentLocationPreferences() {
        LocationPreference locationPreference1 = new LocationPreference();
        locationPreference1.setUserId(1L);

        LocationPreference locationPreference2 = new LocationPreference();
        locationPreference2.setUserId(2L);

        LocationPreference locationPreferenceNull1 = new LocationPreference();
        LocationPreference locationPreferenceNull2 = new LocationPreference();

        LocationPreference locationPreference1AllFields = createFullLocationPreference(1L);
        LocationPreference locationPreference2AllFields = createFullLocationPreference(2L);

        return Stream.of(
                Arguments.of(locationPreference1, locationPreference2),
                Arguments.of(locationPreference1, locationPreferenceNull1),
                Arguments.of(locationPreferenceNull1, locationPreferenceNull2),
                Arguments.of(locationPreference1, null),
                Arguments.of(locationPreference1AllFields, locationPreference2AllFields));
    }

    private static Stream<Arguments> provideIdenticalLocationPreferences() {
        LocationPreference locationPreference1 = new LocationPreference();
        locationPreference1.setUserId(1L);

        LocationPreference locationPreference2 = new LocationPreference();
        locationPreference2.setUserId(1L);

        LocationPreference locationPreference1AllFields = createFullLocationPreference(1L);

        return Stream.of(
                Arguments.of(locationPreference1, locationPreference1),
                Arguments.of(locationPreference1, locationPreference2),
                Arguments.of(locationPreference1, locationPreference1AllFields));
    }

    private static LocationPreference createFullLocationPreference(Long userId) {
        LocationPreference locationPreference = new LocationPreference();
        locationPreference.setUserId(userId);
        locationPreference.setUseLocal(true);
        locationPreference.setDistanceInMiles(50.0);
        return locationPreference;
    }
}
