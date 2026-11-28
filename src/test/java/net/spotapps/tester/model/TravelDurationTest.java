package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class TravelDurationTest {

    @ParameterizedTest
    @MethodSource("provideDifferentTravelDurations")
    public void testTravelDurationInequality(TravelDuration testTravelDuration1, TravelDuration testTravelDuration2) {
        EqualityTestHelper.assertInequality(testTravelDuration1, testTravelDuration2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalTravelDurations")
    public void testTravelDurationEquality(TravelDuration testTravelDuration1, TravelDuration testTravelDuration2) {
        EqualityTestHelper.assertEquality(testTravelDuration1, testTravelDuration2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalTravelDurations")
    public void testTravelDurationHashcodeEquality(TravelDuration testTravelDuration1, TravelDuration testTravelDuration2) {
        EqualityTestHelper.assertHashcodeEquality(testTravelDuration1, testTravelDuration2);
    }

    @Test
    public void testTravelDurationDifferentTypeInequality() {
        TravelDuration travelDuration = new TravelDuration("Weekend");
        travelDuration.setTravelDurationId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(travelDuration);
    }

    private static Stream<Arguments> provideDifferentTravelDurations() {
        TravelDuration travelDuration1 = new TravelDuration("Weekend");
        TravelDuration travelDuration2 = new TravelDuration("Week");

        return Stream.of(
                Arguments.of(travelDuration1, travelDuration2),
                Arguments.of(travelDuration1, null));
    }

    private static Stream<Arguments> provideIdenticalTravelDurations() {
        TravelDuration travelDuration1 = new TravelDuration("Weekend");
        travelDuration1.setTravelDurationId(1L);

        TravelDuration travelDuration2 = new TravelDuration("Weekend");
        travelDuration2.setTravelDurationId(2L);

        return Stream.of(
                Arguments.of(travelDuration1, travelDuration1),
                Arguments.of(travelDuration1, travelDuration2));
    }
}
