package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class EducationDegreeTest {

    @ParameterizedTest
    @MethodSource("provideDifferentEducationDegrees")
    public void testEducationDegreeInequality(EducationDegree testEducationDegree1, EducationDegree testEducationDegree2) {
        EqualityTestHelper.assertInequality(testEducationDegree1, testEducationDegree2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalEducationDegrees")
    public void testEducationDegreeEquality(EducationDegree testEducationDegree1, EducationDegree testEducationDegree2) {
        EqualityTestHelper.assertEquality(testEducationDegree1, testEducationDegree2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalEducationDegrees")
    public void testEducationDegreeHashcodeEquality(EducationDegree testEducationDegree1, EducationDegree testEducationDegree2) {
        EqualityTestHelper.assertHashcodeEquality(testEducationDegree1, testEducationDegree2);
    }

    @Test
    public void testEducationDegreeDifferentTypeInequality() {
        EducationDegree educationDegree = new EducationDegree("Bachelor");
        educationDegree.setEducationDegreeId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(educationDegree);
    }

    private static Stream<Arguments> provideDifferentEducationDegrees() {
        EducationDegree educationDegree1 = new EducationDegree("Bachelor");
        educationDegree1.setEducationDegreeId(1L);

        EducationDegree educationDegree2 = new EducationDegree("Master");
        educationDegree2.setEducationDegreeId(2L);

        return Stream.of(
                Arguments.of(educationDegree1, educationDegree2),
                Arguments.of(educationDegree1, null));
    }

    private static Stream<Arguments> provideIdenticalEducationDegrees() {
        EducationDegree educationDegree1 = new EducationDegree("Bachelor");
        educationDegree1.setEducationDegreeId(1L);

        EducationDegree educationDegree2 = new EducationDegree("Bachelor");
        educationDegree2.setEducationDegreeId(2L);

        return Stream.of(
                Arguments.of(educationDegree1, educationDegree1),
                Arguments.of(educationDegree1, educationDegree2));
    }
}
