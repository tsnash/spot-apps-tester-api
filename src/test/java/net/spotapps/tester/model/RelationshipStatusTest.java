package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class RelationshipStatusTest {

    @ParameterizedTest
    @MethodSource("provideDifferentRelationshipStatuses")
    public void testRelationshipStatusInequality(RelationshipStatus testRelationshipStatus1, RelationshipStatus testRelationshipStatus2) {
        EqualityTestHelper.assertInequality(testRelationshipStatus1, testRelationshipStatus2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalRelationshipStatuses")
    public void testRelationshipStatusEquality(RelationshipStatus testRelationshipStatus1, RelationshipStatus testRelationshipStatus2) {
        EqualityTestHelper.assertEquality(testRelationshipStatus1, testRelationshipStatus2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalRelationshipStatuses")
    public void testRelationshipStatusHashcodeEquality(RelationshipStatus testRelationshipStatus1, RelationshipStatus testRelationshipStatus2) {
        EqualityTestHelper.assertHashcodeEquality(testRelationshipStatus1, testRelationshipStatus2);
    }

    @Test
    public void testRelationshipStatusDifferentTypeInequality() {
        RelationshipStatus relationshipStatus = new RelationshipStatus("Single");
        relationshipStatus.setRelationshipStatusId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(relationshipStatus);
    }

    private static Stream<Arguments> provideDifferentRelationshipStatuses() {
        RelationshipStatus relationshipStatus1 = new RelationshipStatus("Single");
        relationshipStatus1.setRelationshipStatusId(1L);

        RelationshipStatus relationshipStatus2 = new RelationshipStatus("Married");
        relationshipStatus2.setRelationshipStatusId(2L);

        return Stream.of(
                Arguments.of(relationshipStatus1, relationshipStatus2),
                Arguments.of(relationshipStatus1, null));
    }

    private static Stream<Arguments> provideIdenticalRelationshipStatuses() {
        RelationshipStatus relationshipStatus1 = new RelationshipStatus("Single");
        relationshipStatus1.setRelationshipStatusId(1L);

        RelationshipStatus relationshipStatus2 = new RelationshipStatus("Single");
        relationshipStatus2.setRelationshipStatusId(2L);

        return Stream.of(
                Arguments.of(relationshipStatus1, relationshipStatus1),
                Arguments.of(relationshipStatus1, relationshipStatus2));
    }
}
