package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class LifeStageTest {

    @ParameterizedTest
    @MethodSource("provideDifferentLifeStages")
    public void testLifeStageInequality(LifeStage testLifeStage1, LifeStage testLifeStage2) {
        EqualityTestHelper.assertInequality(testLifeStage1, testLifeStage2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalLifeStages")
    public void testLifeStageEquality(LifeStage testLifeStage1, LifeStage testLifeStage2) {
        EqualityTestHelper.assertEquality(testLifeStage1, testLifeStage2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalLifeStages")
    public void testLifeStageHashcodeEquality(LifeStage testLifeStage1, LifeStage testLifeStage2) {
        EqualityTestHelper.assertHashcodeEquality(testLifeStage1, testLifeStage2);
    }

    @Test
    public void testLifeStageDifferentTypeInequality() {
        LifeStage lifeStage = new LifeStage("Infant");
        lifeStage.setLifeStageId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(lifeStage);
    }

    private static Stream<Arguments> provideDifferentLifeStages() {
        LifeStage lifeStage1 = new LifeStage("Infant");
        lifeStage1.setLifeStageId(1L);

        LifeStage lifeStage2 = new LifeStage("Toddler");
        lifeStage2.setLifeStageId(2L);

        LifeStage lifeStage3 = new LifeStage("Toddler");
        lifeStage3.setLifeStageId(1L);

        return Stream.of(
                Arguments.of(lifeStage1, lifeStage2),
                Arguments.of(lifeStage1, lifeStage3),
                Arguments.of(lifeStage1, null));
    }

    private static Stream<Arguments> provideIdenticalLifeStages() {
        LifeStage lifeStage1 = new LifeStage("Infant");
        lifeStage1.setLifeStageId(1L);

        LifeStage lifeStage2 = new LifeStage("Infant");
        lifeStage2.setLifeStageId(2L);

        return Stream.of(
                Arguments.of(lifeStage1, lifeStage1),
                Arguments.of(lifeStage1, lifeStage2));
    }
}
