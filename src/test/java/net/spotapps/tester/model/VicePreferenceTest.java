package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class VicePreferenceTest {

    @ParameterizedTest
    @MethodSource("provideDifferentVicePreferences")
    public void testVicePreferenceInequality(VicePreference testVicePreference1,
            VicePreference testVicePreference2) {
        EqualityTestHelper.assertInequality(testVicePreference1, testVicePreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalVicePreferences")
    public void testVicePreferenceEquality(VicePreference testVicePreference1,
            VicePreference testVicePreference2) {
        EqualityTestHelper.assertEquality(testVicePreference1, testVicePreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalVicePreferences")
    public void testVicePreferenceHashcodeEquality(VicePreference testVicePreference1,
            VicePreference testVicePreference2) {
        EqualityTestHelper.assertHashcodeEquality(testVicePreference1, testVicePreference2);
    }

    @Test
    public void testVicePreferenceDifferentTypeInequality() {
        VicePreference vicePreference = new VicePreference();
        vicePreference.setUserId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(vicePreference);
    }

    private static Stream<Arguments> provideDifferentVicePreferences() {
        VicePreference vicePreference1 = new VicePreference();
        vicePreference1.setUserId(1L);

        VicePreference vicePreference2 = new VicePreference();
        vicePreference2.setUserId(2L);

        VicePreference vicePreferenceNull = new VicePreference();
        vicePreferenceNull.setUserId(null);

        VicePreference vicePreferenceNull2 = new VicePreference();
        vicePreferenceNull2.setUserId(null);

        VicePreference vicePreference1AllFields = new VicePreference();
        vicePreference1AllFields.setUserId(1L);
        vicePreference1AllFields.setImportance(5);

        VicePreference vicePreference2AllFields = new VicePreference();
        vicePreference2AllFields.setUserId(2L);
        vicePreference2AllFields.setImportance(5);

        return Stream.of(
                Arguments.of(vicePreference1, vicePreference2),
                Arguments.of(vicePreference1, vicePreferenceNull),
                Arguments.of(vicePreferenceNull, vicePreferenceNull2),
                Arguments.of(vicePreference1, null),
                Arguments.of(vicePreference1AllFields, vicePreference2AllFields));
    }

    private static Stream<Arguments> provideIdenticalVicePreferences() {
        VicePreference vicePreference1 = new VicePreference();
        vicePreference1.setUserId(1L);

        VicePreference vicePreference2 = new VicePreference();
        vicePreference2.setUserId(1L);

        VicePreference vicePreference1AllFields = new VicePreference();
        vicePreference1AllFields.setUserId(1L);
        vicePreference1AllFields.setImportance(5);

        return Stream.of(
                Arguments.of(vicePreference1, vicePreference1),
                Arguments.of(vicePreference1, vicePreference2),
                Arguments.of(vicePreference1, vicePreference1AllFields));
    }
}
