package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class UserTest {

    @ParameterizedTest
    @MethodSource("provideDifferentUsers")
    public void testUserInequality(User user1, User user2) {
        EqualityTestHelper.assertInequality(user1, user2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalUsers")
    public void testUserEquality(User user1, User user2) {
        EqualityTestHelper.assertEquality(user1, user2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalUsers")
    public void testUserHashcodeEquality(User user1, User user2) {
        EqualityTestHelper.assertHashcodeEquality(user1, user2);
    }

    @Test
    public void testUserDifferentTypeInequality() {
        User user = new User();
        user.setUserId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(user);
    }

    private static Stream<Arguments> provideDifferentUsers() {
        User user1 = new User();
        user1.setUserId(1L);

        User user2 = new User();
        user2.setUserId(2L);

        User userNull1 = new User();
        User userNull2 = new User();

        return Stream.of(
                Arguments.of(user1, user2),
                Arguments.of(user1, userNull1),
                Arguments.of(userNull1, userNull2),
                Arguments.of(user1, null));
    }

    private static Stream<Arguments> provideIdenticalUsers() {
        User user1 = new User();
        user1.setUserId(1L);

        User user2 = new User();
        user2.setUserId(1L);

        return Stream.of(
                Arguments.of(user1, user1),
                Arguments.of(user1, user2));
    }
}
