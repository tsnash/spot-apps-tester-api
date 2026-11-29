package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class RelationshipPracticeTest {

    @ParameterizedTest
    @MethodSource("provideDifferentRelationshipPractices")
    public void testRelationshipPracticeInequality(RelationshipPractice testRelationshipPractice1,
            RelationshipPractice testRelationshipPractice2) {
        EqualityTestHelper.assertInequality(testRelationshipPractice1, testRelationshipPractice2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalRelationshipPractices")
    public void testRelationshipPracticeEquality(RelationshipPractice testRelationshipPractice1,
            RelationshipPractice testRelationshipPractice2) {
        EqualityTestHelper.assertEquality(testRelationshipPractice1, testRelationshipPractice2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalRelationshipPractices")
    public void testRelationshipPracticeHashcodeEquality(RelationshipPractice testRelationshipPractice1,
            RelationshipPractice testRelationshipPractice2) {
        EqualityTestHelper.assertHashcodeEquality(testRelationshipPractice1, testRelationshipPractice2);
    }

    @Test
    public void testRelationshipPracticeDifferentTypeInequality() {
        RelationshipPractice relationshipPractice = new RelationshipPractice("Monogamy");
        relationshipPractice.setRelationshipPracticeId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(relationshipPractice);
    }

    private static Stream<Arguments> provideDifferentRelationshipPractices() {
        RelationshipPractice relationshipPractice1 = new RelationshipPractice("Monogamy");
        relationshipPractice1.setRelationshipPracticeId(1L);

        RelationshipPractice relationshipPractice2 = new RelationshipPractice("Polyamory");
        relationshipPractice2.setRelationshipPracticeId(2L);

        RelationshipPractice relationshipPracticeNullName1 = new RelationshipPractice();
        RelationshipPractice relationshipPracticeNullName2 = new RelationshipPractice();

        return Stream.of(
                Arguments.of(relationshipPractice1, relationshipPractice2),
                Arguments.of(relationshipPractice1, relationshipPracticeNullName1),
                Arguments.of(relationshipPracticeNullName1, relationshipPracticeNullName2),
                Arguments.of(relationshipPractice1, null));
    }

    private static Stream<Arguments> provideIdenticalRelationshipPractices() {
        RelationshipPractice relationshipPractice1 = new RelationshipPractice("Monogamy");
        relationshipPractice1.setRelationshipPracticeId(1L);

        RelationshipPractice relationshipPractice2 = new RelationshipPractice("Monogamy");
        relationshipPractice2.setRelationshipPracticeId(2L);

        return Stream.of(
                Arguments.of(relationshipPractice1, relationshipPractice1),
                Arguments.of(relationshipPractice1, relationshipPractice2));
    }
}
