package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class RelationshipInterestTest {

    @ParameterizedTest
    @MethodSource("provideDifferentRelationshipInterests")
    public void testRelationshipInterestInequality(RelationshipInterest testRelationshipInterest1, RelationshipInterest testRelationshipInterest2) {
        EqualityTestHelper.assertInequality(testRelationshipInterest1, testRelationshipInterest2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalRelationshipInterests")
    public void testRelationshipInterestEquality(RelationshipInterest testRelationshipInterest1, RelationshipInterest testRelationshipInterest2) {
        EqualityTestHelper.assertEquality(testRelationshipInterest1, testRelationshipInterest2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalRelationshipInterests")
    public void testRelationshipInterestHashcodeEquality(RelationshipInterest testRelationshipInterest1, RelationshipInterest testRelationshipInterest2) {
        EqualityTestHelper.assertHashcodeEquality(testRelationshipInterest1, testRelationshipInterest2);
    }

    @Test
    public void testRelationshipInterestDifferentTypeInequality() {
        RelationshipInterest relationshipInterest = new RelationshipInterest("Friendship");
        relationshipInterest.setRelationshipInterestId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(relationshipInterest);
    }

    private static Stream<Arguments> provideDifferentRelationshipInterests() {
        RelationshipInterest relationshipInterest1 = new RelationshipInterest("Friendship");
        relationshipInterest1.setRelationshipInterestId(1L);

        RelationshipInterest relationshipInterest2 = new RelationshipInterest("Dating");
        relationshipInterest2.setRelationshipInterestId(2L);

        return Stream.of(
                Arguments.of(relationshipInterest1, relationshipInterest2),
                Arguments.of(relationshipInterest1, null));
    }

    private static Stream<Arguments> provideIdenticalRelationshipInterests() {
        RelationshipInterest relationshipInterest1 = new RelationshipInterest("Friendship");
        relationshipInterest1.setRelationshipInterestId(1L);

        RelationshipInterest relationshipInterest2 = new RelationshipInterest("Friendship");
        relationshipInterest2.setRelationshipInterestId(2L);

        return Stream.of(
                Arguments.of(relationshipInterest1, relationshipInterest1),
                Arguments.of(relationshipInterest1, relationshipInterest2));
    }
}
