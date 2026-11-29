package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class GenderTest {

    @ParameterizedTest
    @MethodSource("provideDifferentGenders")
    public void testGenderInequality(Gender testGender1, Gender testGender2) {
        EqualityTestHelper.assertInequality(testGender1, testGender2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalGenders")
    public void testGenderEquality(Gender testGender1, Gender testGender2) {
        EqualityTestHelper.assertEquality(testGender1, testGender2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalGenders")
    public void testGenderHashcodeEquality(Gender testGender1, Gender testGender2) {
        EqualityTestHelper.assertHashcodeEquality(testGender1, testGender2);
    }

    @Test
    public void testGenderDifferentTypeInequality() {
        Gender gender = new Gender("Man");
        gender.setGenderId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(gender);
    }

    private static Stream<Arguments> provideDifferentGenders() {
        Gender gender1 = new Gender("Man");
        gender1.setGenderId(1L);

        Gender gender2 = new Gender("Woman");
        gender2.setGenderId(2L);

        return Stream.of(
                Arguments.of(gender1, gender2),
                Arguments.of(gender1, null));
    }

    private static Stream<Arguments> provideIdenticalGenders() {
        Gender gender1 = new Gender("Man");
        gender1.setGenderId(1L);

        Gender gender2 = new Gender("Man");
        gender2.setGenderId(2L);

        return Stream.of(
                Arguments.of(gender1, gender1),
                Arguments.of(gender1, gender2));
    }
}
