package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class DietaryRestrictionTest {

    @ParameterizedTest
    @MethodSource("provideDifferentDietaryRestrictions")
    public void testDietaryRestrictionInequality(DietaryRestriction testDietaryRestriction1,
            DietaryRestriction testDietaryRestriction2) {
        EqualityTestHelper.assertInequality(testDietaryRestriction1, testDietaryRestriction2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalDietaryRestrictions")
    public void testDietaryRestrictionEquality(DietaryRestriction testDietaryRestriction1,
            DietaryRestriction testDietaryRestriction2) {
        EqualityTestHelper.assertEquality(testDietaryRestriction1, testDietaryRestriction2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalDietaryRestrictions")
    public void testDietaryRestrictionHashcodeEquality(DietaryRestriction testDietaryRestriction1,
            DietaryRestriction testDietaryRestriction2) {
        EqualityTestHelper.assertHashcodeEquality(testDietaryRestriction1, testDietaryRestriction2);
    }

    @Test
    public void testDietaryRestrictionDifferentTypeInequality() {
        EqualityTestHelper.assertDifferentTypeInequality(DietaryRestriction.VEGAN);
    }

    private static Stream<Arguments> provideDifferentDietaryRestrictions() {
        return Stream.of(
                Arguments.of(DietaryRestriction.VEGAN, DietaryRestriction.VEGETARIAN),
                Arguments.of(DietaryRestriction.VEGAN, DietaryRestriction.HALAL),
                Arguments.of(DietaryRestriction.VEGAN, null));
    }

    private static Stream<Arguments> provideIdenticalDietaryRestrictions() {
        return Stream.of(
                Arguments.of(DietaryRestriction.VEGAN, DietaryRestriction.VEGAN),
                Arguments.of(DietaryRestriction.VEGETARIAN, DietaryRestriction.VEGETARIAN));
    }
}
