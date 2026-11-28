package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class UserImageTest {

    @ParameterizedTest
    @MethodSource("provideDifferentUserImages")
    public void testUserImageInequality(UserImage testUserImage1, UserImage testUserImage2) {
        EqualityTestHelper.assertInequality(testUserImage1, testUserImage2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalUserImages")
    public void testUserImageEquality(UserImage testUserImage1, UserImage testUserImage2) {
        EqualityTestHelper.assertEquality(testUserImage1, testUserImage2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalUserImages")
    public void testUserImageHashcodeEquality(UserImage testUserImage1, UserImage testUserImage2) {
        EqualityTestHelper.assertHashcodeEquality(testUserImage1, testUserImage2);
    }

    @Test
    public void testUserImageDifferentTypeInequality() {
        EqualityTestHelper.assertDifferentTypeInequality(new UserImage(1L, "img.png"));
    }

    private static Stream<Arguments> provideDifferentUserImages() {
        UserImage userImage1 = new UserImage(1L, "img.png");
        UserImage userImage2 = new UserImage(2L, "img.png");
        UserImage userImage3 = new UserImage(1L, "other.png");
        UserImage userImageNullId = new UserImage(null, "img.png");
        UserImage userImageNullStr = new UserImage(1L, null);
        UserImage userImageNullAll = new UserImage();

        return Stream.of(
                Arguments.of(userImage1, userImage2),
                Arguments.of(userImage1, userImage3),
                Arguments.of(userImage1, userImageNullId),
                Arguments.of(userImage1, userImageNullStr),
                Arguments.of(userImage1, userImageNullAll),
                Arguments.of(userImage1, null));
    }

    private static Stream<Arguments> provideIdenticalUserImages() {
        UserImage userImage1 = new UserImage(1L, "img.png");
        UserImage userImage2 = new UserImage(1L, "img.png");
        UserImage userImageNull1 = new UserImage();
        UserImage userImageNull2 = new UserImage();

        return Stream.of(
                Arguments.of(userImage1, userImage1),
                Arguments.of(userImage1, userImage2),
                Arguments.of(userImageNull1, userImageNull2));
    }
}
