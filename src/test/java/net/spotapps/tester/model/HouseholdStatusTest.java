package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class HouseholdStatusTest {

    @ParameterizedTest
    @MethodSource("provideDifferentHouseholdStatuses")
    public void testHouseholdStatusInequality(HouseholdStatus testHouseholdStatus1, HouseholdStatus testHouseholdStatus2) {
        EqualityTestHelper.assertInequality(testHouseholdStatus1, testHouseholdStatus2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalHouseholdStatuses")
    public void testHouseholdStatusEquality(HouseholdStatus testHouseholdStatus1, HouseholdStatus testHouseholdStatus2) {
        EqualityTestHelper.assertEquality(testHouseholdStatus1, testHouseholdStatus2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalHouseholdStatuses")
    public void testHouseholdStatusHashcodeEquality(HouseholdStatus testHouseholdStatus1, HouseholdStatus testHouseholdStatus2) {
        EqualityTestHelper.assertHashcodeEquality(testHouseholdStatus1, testHouseholdStatus2);
    }

    @Test
    public void testHouseholdStatusDifferentTypeInequality() {
        HouseholdStatus householdStatus = new HouseholdStatus("Full-time");
        householdStatus.setHouseholdStatusId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(householdStatus);
    }

    private static Stream<Arguments> provideDifferentHouseholdStatuses() {
        HouseholdStatus householdStatus1 = new HouseholdStatus("Full-time");
        householdStatus1.setHouseholdStatusId(1L);

        HouseholdStatus householdStatus2 = new HouseholdStatus("Part-time");
        householdStatus2.setHouseholdStatusId(2L);

        return Stream.of(
                Arguments.of(householdStatus1, householdStatus2),
                Arguments.of(householdStatus1, null));
    }

    private static Stream<Arguments> provideIdenticalHouseholdStatuses() {
        HouseholdStatus householdStatus1 = new HouseholdStatus("Full-time");
        householdStatus1.setHouseholdStatusId(1L);

        HouseholdStatus householdStatus2 = new HouseholdStatus("Full-time");
        householdStatus2.setHouseholdStatusId(2L);

        return Stream.of(
                Arguments.of(householdStatus1, householdStatus1),
                Arguments.of(householdStatus1, householdStatus2));
    }
}
