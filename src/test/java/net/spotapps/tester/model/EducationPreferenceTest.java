package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class EducationPreferenceTest {

    @ParameterizedTest
    @MethodSource("provideDifferentEducationPreferences")
    public void testEducationPreferenceInequality(EducationPreference testEducationPreference1,
            EducationPreference testEducationPreference2) {
        EqualityTestHelper.assertInequality(testEducationPreference1, testEducationPreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalEducationPreferences")
    public void testEducationPreferenceEquality(EducationPreference testEducationPreference1,
            EducationPreference testEducationPreference2) {
        EqualityTestHelper.assertEquality(testEducationPreference1, testEducationPreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalEducationPreferences")
    public void testEducationPreferenceHashcodeEquality(EducationPreference testEducationPreference1,
            EducationPreference testEducationPreference2) {
        EqualityTestHelper.assertHashcodeEquality(testEducationPreference1, testEducationPreference2);
    }

    @Test
    public void testEducationPreferenceDifferentTypeInequality() {
        EqualityTestHelper.assertDifferentTypeInequality(createFullEducationPreference(1L));
    }

    private static Stream<Arguments> provideDifferentEducationPreferences() {
        EducationPreference educationPreference1 = new EducationPreference();
        educationPreference1.setUserId(1L);

        EducationPreference educationPreference2 = new EducationPreference();
        educationPreference2.setUserId(2L);

        EducationPreference educationPreferenceNull1 = new EducationPreference();
        EducationPreference educationPreferenceNull2 = new EducationPreference();

        EducationPreference educationPreference1AllFields = createFullEducationPreference(1L);
        EducationPreference educationPreference2AllFields = createFullEducationPreference(2L);

        return Stream.of(
                Arguments.of(educationPreference1, educationPreference2),
                Arguments.of(educationPreference1, educationPreferenceNull1),
                Arguments.of(educationPreferenceNull1, educationPreferenceNull2),
                Arguments.of(educationPreference1, null),
                Arguments.of(educationPreference1AllFields, educationPreference2AllFields));
    }

    private static Stream<Arguments> provideIdenticalEducationPreferences() {
        EducationPreference educationPreference1 = new EducationPreference();
        educationPreference1.setUserId(1L);

        EducationPreference educationPreference2 = new EducationPreference();
        educationPreference2.setUserId(1L);

        EducationPreference educationPreference1AllFields = createFullEducationPreference(1L);

        return Stream.of(
                Arguments.of(educationPreference1, educationPreference1),
                Arguments.of(educationPreference1, educationPreference2),
                Arguments.of(educationPreference1, educationPreference1AllFields));
    }

    private static EducationPreference createFullEducationPreference(Long userId) {
        EducationPreference educationPreference = new EducationPreference();
        educationPreference.setUserId(userId);
        educationPreference.setHighestDegree(new EducationDegree("Bachelor"));
        educationPreference.setConcentration("Computer Science");
        educationPreference.setImportance(5);
        return educationPreference;
    }
}
