package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class TravelDistanceTest {

    @ParameterizedTest
    @MethodSource("provideDifferentTravelDistances")
    public void testTravelDistanceInequality(TravelDistance testTravelDistance1, TravelDistance testTravelDistance2) {
        EqualityTestHelper.assertInequality(testTravelDistance1, testTravelDistance2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalTravelDistances")
    public void testTravelDistanceEquality(TravelDistance testTravelDistance1, TravelDistance testTravelDistance2) {
        EqualityTestHelper.assertEquality(testTravelDistance1, testTravelDistance2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalTravelDistances")
    public void testTravelDistanceHashcodeEquality(TravelDistance testTravelDistance1, TravelDistance testTravelDistance2) {
        EqualityTestHelper.assertHashcodeEquality(testTravelDistance1, testTravelDistance2);
    }

    @Test
    public void testTravelDistanceDifferentTypeInequality() {
        TravelDistance travelDistance = new TravelDistance("Short");
        travelDistance.setTravelDistanceId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(travelDistance);
    }

    private static Stream<Arguments> provideDifferentTravelDistances() {
        TravelDistance travelDistance1 = new TravelDistance("Short");
        travelDistance1.setTravelDistanceId(1L);

        TravelDistance travelDistance2 = new TravelDistance("Long");
        travelDistance2.setTravelDistanceId(2L);

        return Stream.of(
                Arguments.of(travelDistance1, travelDistance2),
                Arguments.of(travelDistance1, null));
    }

    private static Stream<Arguments> provideIdenticalTravelDistances() {
        TravelDistance travelDistance1 = new TravelDistance("Short");
        travelDistance1.setTravelDistanceId(1L);

        TravelDistance travelDistance2 = new TravelDistance("Short");
        travelDistance2.setTravelDistanceId(2L);

        return Stream.of(
                Arguments.of(travelDistance1, travelDistance1),
                Arguments.of(travelDistance1, travelDistance2));
    }
}
