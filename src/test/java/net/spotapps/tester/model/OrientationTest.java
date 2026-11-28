package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class OrientationTest {

    @ParameterizedTest
    @MethodSource("provideDifferentOrientations")
    public void testOrientationInequality(Orientation testOrientation1, Orientation testOrientation2) {
        EqualityTestHelper.assertInequality(testOrientation1, testOrientation2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalOrientations")
    public void testOrientationEquality(Orientation testOrientation1, Orientation testOrientation2) {
        EqualityTestHelper.assertEquality(testOrientation1, testOrientation2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalOrientations")
    public void testOrientationHashcodeEquality(Orientation testOrientation1, Orientation testOrientation2) {
        EqualityTestHelper.assertHashcodeEquality(testOrientation1, testOrientation2);
    }

    @Test
    public void testOrientationDifferentTypeInequality() {
        Orientation orientation = new Orientation("Straight");
        orientation.setOrientationId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(orientation);
    }

    private static Stream<Arguments> provideDifferentOrientations() {
        Orientation orientation1 = new Orientation("Straight");
        orientation1.setOrientationId(1L);

        Orientation orientation2 = new Orientation("Gay");
        orientation2.setOrientationId(2L);

        Orientation orientationNull1 = new Orientation("Straight");
        Orientation orientationNull2 = new Orientation("Straight");

        return Stream.of(
                Arguments.of(orientation1, orientation2),
                Arguments.of(orientation1, orientationNull1),
                Arguments.of(orientationNull1, orientationNull2),
                Arguments.of(orientation1, null));
    }

    private static Stream<Arguments> provideIdenticalOrientations() {
        Orientation orientation1 = new Orientation("Straight");
        orientation1.setOrientationId(1L);

        Orientation orientation2 = new Orientation("DifferentName");
        orientation2.setOrientationId(1L);

        return Stream.of(
                Arguments.of(orientation1, orientation1),
                Arguments.of(orientation1, orientation2));
    }
}
