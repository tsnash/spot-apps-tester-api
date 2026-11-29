package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class UserInterestTest {

    @ParameterizedTest
    @MethodSource("provideDifferentUserInterests")
    public void testUserInterestInequality(UserInterest testUserInterest1, UserInterest testUserInterest2) {
        EqualityTestHelper.assertInequality(testUserInterest1, testUserInterest2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalUserInterests")
    public void testUserInterestEquality(UserInterest testUserInterest1, UserInterest testUserInterest2) {
        EqualityTestHelper.assertEquality(testUserInterest1, testUserInterest2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalUserInterests")
    public void testUserInterestHashcodeEquality(UserInterest testUserInterest1, UserInterest testUserInterest2) {
        EqualityTestHelper.assertHashcodeEquality(testUserInterest1, testUserInterest2);
    }

    @Test
    public void testUserInterestDifferentTypeInequality() {
        EqualityTestHelper.assertDifferentTypeInequality(new UserInterest(1L, "coding"));
    }

    private static Stream<Arguments> provideDifferentUserInterests() {
        UserInterest userInterest1 = new UserInterest(1L, "coding");
        UserInterest userInterest2 = new UserInterest(2L, "coding");
        UserInterest userInterest3 = new UserInterest(1L, "swimming");
        UserInterest userInterestNullId = new UserInterest(null, "coding");
        UserInterest userInterestNullStr = new UserInterest(1L, null);
        UserInterest userInterestNullAll = new UserInterest();

        return Stream.of(
                Arguments.of(userInterest1, userInterest2),
                Arguments.of(userInterest1, userInterest3),
                Arguments.of(userInterest1, userInterestNullId),
                Arguments.of(userInterest1, userInterestNullStr),
                Arguments.of(userInterest1, userInterestNullAll),
                Arguments.of(userInterest1, null));
    }

    private static Stream<Arguments> provideIdenticalUserInterests() {
        UserInterest userInterest1 = new UserInterest(1L, "coding");
        UserInterest userInterest2 = new UserInterest(1L, "coding");
        UserInterest userInterestNull1 = new UserInterest();
        UserInterest userInterestNull2 = new UserInterest();

        return Stream.of(
                Arguments.of(userInterest1, userInterest1),
                Arguments.of(userInterest1, userInterest2),
                Arguments.of(userInterestNull1, userInterestNull2));
    }
}
