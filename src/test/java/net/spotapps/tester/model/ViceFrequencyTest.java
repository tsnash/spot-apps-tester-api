package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class ViceFrequencyTest {

    @ParameterizedTest
    @MethodSource("provideDifferentViceFrequencies")
    public void testViceFrequencyInequality(ViceFrequency testViceFrequency1, ViceFrequency testViceFrequency2) {
        EqualityTestHelper.assertInequality(testViceFrequency1, testViceFrequency2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalViceFrequencies")
    public void testViceFrequencyEquality(ViceFrequency testViceFrequency1, ViceFrequency testViceFrequency2) {
        EqualityTestHelper.assertEquality(testViceFrequency1, testViceFrequency2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalViceFrequencies")
    public void testViceFrequencyHashcodeEquality(ViceFrequency testViceFrequency1, ViceFrequency testViceFrequency2) {
        EqualityTestHelper.assertHashcodeEquality(testViceFrequency1, testViceFrequency2);
    }

    @Test
    public void testViceFrequencyDifferentTypeInequality() {
        ViceFrequency viceFrequency = new ViceFrequency("Never");
        viceFrequency.setViceFrequencyId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(viceFrequency);
    }

    private static Stream<Arguments> provideDifferentViceFrequencies() {
        ViceFrequency viceFrequency1 = new ViceFrequency("Never");
        viceFrequency1.setViceFrequencyId(1L);

        ViceFrequency viceFrequency2 = new ViceFrequency("Sometimes");
        viceFrequency2.setViceFrequencyId(2L);

        return Stream.of(
                Arguments.of(viceFrequency1, viceFrequency2),
                Arguments.of(viceFrequency1, null));
    }

    private static Stream<Arguments> provideIdenticalViceFrequencies() {
        ViceFrequency viceFrequency1 = new ViceFrequency("Never");
        viceFrequency1.setViceFrequencyId(1L);

        ViceFrequency viceFrequency2 = new ViceFrequency("Never");
        viceFrequency2.setViceFrequencyId(2L);

        return Stream.of(
                Arguments.of(viceFrequency1, viceFrequency1),
                Arguments.of(viceFrequency1, viceFrequency2));
    }
}
