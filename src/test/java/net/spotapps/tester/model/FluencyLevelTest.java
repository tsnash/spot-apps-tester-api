package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class FluencyLevelTest {

    @ParameterizedTest
    @MethodSource("provideDifferentFluencyLevels")
    public void testFluencyLevelInequality(FluencyLevel testFluencyLevel1, FluencyLevel testFluencyLevel2) {
        EqualityTestHelper.assertInequality(testFluencyLevel1, testFluencyLevel2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalFluencyLevels")
    public void testFluencyLevelEquality(FluencyLevel testFluencyLevel1, FluencyLevel testFluencyLevel2) {
        EqualityTestHelper.assertEquality(testFluencyLevel1, testFluencyLevel2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalFluencyLevels")
    public void testFluencyLevelHashcodeEquality(FluencyLevel testFluencyLevel1, FluencyLevel testFluencyLevel2) {
        EqualityTestHelper.assertHashcodeEquality(testFluencyLevel1, testFluencyLevel2);
    }

    @Test
    public void testFluencyLevelDifferentTypeInequality() {
        FluencyLevel fluencyLevel = new FluencyLevel("Native");
        fluencyLevel.setFluencyLevelId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(fluencyLevel);
    }

    private static Stream<Arguments> provideDifferentFluencyLevels() {
        FluencyLevel fluencyLevel1 = new FluencyLevel("Native");
        fluencyLevel1.setFluencyLevelId(1L);

        FluencyLevel fluencyLevel2 = new FluencyLevel("Fluent");
        fluencyLevel2.setFluencyLevelId(2L);

        FluencyLevel fluencyWithSameIdDifferentName = new FluencyLevel("Fluent");
        fluencyWithSameIdDifferentName.setFluencyLevelId(1L);

        return Stream.of(
                Arguments.of(fluencyLevel1, fluencyLevel2),
                Arguments.of(fluencyLevel1, fluencyWithSameIdDifferentName),
                Arguments.of(fluencyLevel1, null));
    }

    private static Stream<Arguments> provideIdenticalFluencyLevels() {
        FluencyLevel fluencyLevel1 = new FluencyLevel("Native");
        fluencyLevel1.setFluencyLevelId(1L);

        FluencyLevel fluencyLevel2 = new FluencyLevel("Native");
        fluencyLevel2.setFluencyLevelId(2L);

        return Stream.of(
                Arguments.of(fluencyLevel1, fluencyLevel1),
                Arguments.of(fluencyLevel1, fluencyLevel2));
    }
}
