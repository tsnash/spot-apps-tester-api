package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class TravelGroupSizeTest {

    @ParameterizedTest
    @MethodSource("provideDifferentTravelGroupSizes")
    public void testTravelGroupSizeInequality(TravelGroupSize testTravelGroupSize1, TravelGroupSize testTravelGroupSize2) {
        EqualityTestHelper.assertInequality(testTravelGroupSize1, testTravelGroupSize2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalTravelGroupSizes")
    public void testTravelGroupSizeEquality(TravelGroupSize testTravelGroupSize1, TravelGroupSize testTravelGroupSize2) {
        EqualityTestHelper.assertEquality(testTravelGroupSize1, testTravelGroupSize2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalTravelGroupSizes")
    public void testTravelGroupSizeHashcodeEquality(TravelGroupSize testTravelGroupSize1, TravelGroupSize testTravelGroupSize2) {
        EqualityTestHelper.assertHashcodeEquality(testTravelGroupSize1, testTravelGroupSize2);
    }

    @Test
    public void testTravelGroupSizeDifferentTypeInequality() {
        TravelGroupSize travelGroupSize = new TravelGroupSize("Solo");
        travelGroupSize.setTravelGroupSizeId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(travelGroupSize);
    }

    private static Stream<Arguments> provideDifferentTravelGroupSizes() {
        TravelGroupSize travelGroupSize1 = new TravelGroupSize("Solo");
        travelGroupSize1.setTravelGroupSizeId(1L);

        TravelGroupSize travelGroupSize2 = new TravelGroupSize("Couple");
        travelGroupSize2.setTravelGroupSizeId(2L);

        TravelGroupSize travelGroupSizeNull = null;

        return Stream.of(
                Arguments.of(travelGroupSize1, travelGroupSize2),
                Arguments.of(travelGroupSize1, travelGroupSizeNull));
    }

    private static Stream<Arguments> provideIdenticalTravelGroupSizes() {
        TravelGroupSize travelGroupSize1 = new TravelGroupSize("Solo");
        travelGroupSize1.setTravelGroupSizeId(1L);

        TravelGroupSize travelGroupSize2 = new TravelGroupSize("Solo");
        travelGroupSize2.setTravelGroupSizeId(2L);

        return Stream.of(
                Arguments.of(travelGroupSize1, travelGroupSize1),
                Arguments.of(travelGroupSize1, travelGroupSize2));
    }
}
