package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class TravelFrequencyTest {

    @ParameterizedTest
    @MethodSource("provideDifferentTravelFrequencies")
    public void testTravelFrequencyInequality(TravelFrequency testTravelFrequency1, TravelFrequency testTravelFrequency2) {
        EqualityTestHelper.assertInequality(testTravelFrequency1, testTravelFrequency2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalTravelFrequencies")
    public void testTravelFrequencyEquality(TravelFrequency testTravelFrequency1, TravelFrequency testTravelFrequency2) {
        EqualityTestHelper.assertEquality(testTravelFrequency1, testTravelFrequency2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalTravelFrequencies")
    public void testTravelFrequencyHashcodeEquality(TravelFrequency testTravelFrequency1, TravelFrequency testTravelFrequency2) {
        EqualityTestHelper.assertHashcodeEquality(testTravelFrequency1, testTravelFrequency2);
    }

    @Test
    public void testTravelFrequencyDifferentTypeInequality() {
        TravelFrequency travelFrequency = new TravelFrequency("Never");
        travelFrequency.setTravelFrequencyId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(travelFrequency);
    }

    private static Stream<Arguments> provideDifferentTravelFrequencies() {
        TravelFrequency travelFrequency1 = new TravelFrequency("Never");
        travelFrequency1.setTravelFrequencyId(1L);

        TravelFrequency travelFrequency2 = new TravelFrequency("Often");
        travelFrequency2.setTravelFrequencyId(2L);

        return Stream.of(
                Arguments.of(travelFrequency1, travelFrequency2),
                Arguments.of(travelFrequency1, null));
    }

    private static Stream<Arguments> provideIdenticalTravelFrequencies() {
        TravelFrequency travelFrequency1 = new TravelFrequency("Never");
        travelFrequency1.setTravelFrequencyId(1L);

        TravelFrequency travelFrequency2 = new TravelFrequency("Never");
        travelFrequency2.setTravelFrequencyId(2L);

        return Stream.of(
                Arguments.of(travelFrequency1, travelFrequency1),
                Arguments.of(travelFrequency1, travelFrequency2));
    }
}
