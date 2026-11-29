package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class ChildGenderTest {

    @ParameterizedTest
    @MethodSource("provideDifferentChildGenders")
    public void testChildGenderInequality(ChildGender testChildGender1, ChildGender testChildGender2) {
        EqualityTestHelper.assertInequality(testChildGender1, testChildGender2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalChildGenders")
    public void testChildGenderEquality(ChildGender testChildGender1, ChildGender testChildGender2) {
        EqualityTestHelper.assertEquality(testChildGender1, testChildGender2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalChildGenders")
    public void testChildGenderHashcodeEquality(ChildGender testChildGender1, ChildGender testChildGender2) {
        EqualityTestHelper.assertHashcodeEquality(testChildGender1, testChildGender2);
    }

    @Test
    public void testChildGenderDifferentTypeInequality() {
        ChildGender childGender = new ChildGender("Male");
        childGender.setChildGenderId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(childGender);
    }

    private static Stream<Arguments> provideDifferentChildGenders() {
        ChildGender childGender1 = new ChildGender("Male");
        childGender1.setChildGenderId(1L);

        ChildGender childGender2 = new ChildGender("Female");
        childGender2.setChildGenderId(2L);

        ChildGender childGenderNullName1 = new ChildGender();
        ChildGender childGenderNullName2 = new ChildGender();

        return Stream.of(
                Arguments.of(childGender1, childGender2),
                Arguments.of(childGenderNullName1, childGenderNullName2),
                Arguments.of(childGender1, childGenderNullName1),
                Arguments.of(childGender1, null));
    }

    private static Stream<Arguments> provideIdenticalChildGenders() {
        ChildGender childGender1 = new ChildGender("Male");
        childGender1.setChildGenderId(1L);

        ChildGender childGender2 = new ChildGender("Male");
        childGender2.setChildGenderId(2L);

        return Stream.of(
                Arguments.of(childGender1, childGender1),
                Arguments.of(childGender1, childGender2));
    }
}
