package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class ChildrenPreferenceTest {

    @ParameterizedTest
    @MethodSource("provideDifferentChildrenPreferences")
    public void testChildrenPreferenceInequality(ChildrenPreference testChildrenPreference1,
            ChildrenPreference testChildrenPreference2) {
        EqualityTestHelper.assertInequality(testChildrenPreference1, testChildrenPreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalChildrenPreferences")
    public void testChildrenPreferenceEquality(ChildrenPreference testChildrenPreference1,
            ChildrenPreference testChildrenPreference2) {
        EqualityTestHelper.assertEquality(testChildrenPreference1, testChildrenPreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalChildrenPreferences")
    public void testChildrenPreferenceHashcodeEquality(ChildrenPreference testChildrenPreference1,
            ChildrenPreference testChildrenPreference2) {
        EqualityTestHelper.assertHashcodeEquality(testChildrenPreference1, testChildrenPreference2);
    }

    @Test
    public void testChildrenPreferenceDifferentTypeInequality() {
        ChildrenPreference childrenPreference = new ChildrenPreference();
        childrenPreference.setUserId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(childrenPreference);
    }

    private static Stream<Arguments> provideDifferentChildrenPreferences() {
        ChildrenPreference childrenPreference1 = new ChildrenPreference();
        childrenPreference1.setUserId(1L);

        ChildrenPreference childrenPreference2 = new ChildrenPreference();
        childrenPreference2.setUserId(2L);

        ChildrenPreference childrenPreferenceNull = new ChildrenPreference();
        childrenPreferenceNull.setUserId(null);

        ChildrenPreference childrenPreferenceNull2 = new ChildrenPreference();
        childrenPreferenceNull2.setUserId(null);

        ChildrenPreference childrenPreference1AllFields = new ChildrenPreference();
        childrenPreference1AllFields.setUserId(1L);
        childrenPreference1AllFields.setMoreChildren(true);

        ChildrenPreference childrenPreference2AllFields = new ChildrenPreference();
        childrenPreference2AllFields.setUserId(2L);
        childrenPreference2AllFields.setMoreChildren(true);

        return Stream.of(
                Arguments.of(childrenPreference1, childrenPreference2),
                Arguments.of(childrenPreference1, childrenPreferenceNull),
                Arguments.of(childrenPreferenceNull, childrenPreferenceNull2),
                Arguments.of(childrenPreference1, null),
                Arguments.of(childrenPreference1AllFields, childrenPreference2AllFields));
    }

    private static Stream<Arguments> provideIdenticalChildrenPreferences() {
        ChildrenPreference childrenPreference1 = new ChildrenPreference();
        childrenPreference1.setUserId(1L);

        ChildrenPreference childrenPreference2 = new ChildrenPreference();
        childrenPreference2.setUserId(1L);

        ChildrenPreference childrenPreference1AllFields = new ChildrenPreference();
        childrenPreference1AllFields.setUserId(1L);
        childrenPreference1AllFields.setMoreChildren(true);

        return Stream.of(
                Arguments.of(childrenPreference1, childrenPreference1),
                Arguments.of(childrenPreference1, childrenPreference2),
                Arguments.of(childrenPreference1, childrenPreference1AllFields));
    }
}
