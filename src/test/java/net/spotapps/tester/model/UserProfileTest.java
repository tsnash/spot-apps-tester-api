package net.spotapps.tester.model;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class UserProfileTest {

    @ParameterizedTest
    @MethodSource("provideDifferentUserProfiles")
    public void testUserProfileInequality(UserProfile testUserProfile1, UserProfile testUserProfile2) {
        EqualityTestHelper.assertInequality(testUserProfile1, testUserProfile2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalUserProfiles")
    public void testUserProfileEquality(UserProfile testUserProfile1, UserProfile testUserProfile2) {
        EqualityTestHelper.assertEquality(testUserProfile1, testUserProfile2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalUserProfiles")
    public void testUserProfileHashcodeEquality(UserProfile testUserProfile1, UserProfile testUserProfile2) {
        EqualityTestHelper.assertHashcodeEquality(testUserProfile1, testUserProfile2);
    }

    @Test
    public void testUserProfileDifferentTypeInequality() {
        EqualityTestHelper.assertDifferentTypeInequality(createUserProfile(1L));
    }

    private static Stream<Arguments> provideDifferentUserProfiles() {
        UserProfile userProfile1 = createUserProfile(1L);
        UserProfile userProfile2 = createUserProfile(2L);
        UserProfile userProfileNull1 = createUserProfile(null);
        UserProfile userProfileNull2 = createUserProfile(null);
        UserProfile userProfile3AllFields = createFullUserProfile(3L);
        UserProfile userProfile4AllFields = createFullUserProfile(4L);

        return Stream.of(
                Arguments.of(userProfile1, userProfile2),
                Arguments.of(userProfile1, userProfileNull1),
                Arguments.of(userProfileNull1, userProfileNull2),
                Arguments.of(userProfile1, null),
                Arguments.of(userProfile3AllFields, userProfile4AllFields));
    }

    private static Stream<Arguments> provideIdenticalUserProfiles() {
        UserProfile userProfile1 = createUserProfile(1L);
        UserProfile userProfile2 = createUserProfile(1L);
        UserProfile userProfile1AllFields = createFullUserProfile(1L);

        return Stream.of(
                Arguments.of(userProfile1, userProfile1),
                Arguments.of(userProfile1, userProfile2),
                Arguments.of(userProfile1, userProfile1AllFields));
    }

    private static UserProfile createUserProfile(Long userId) {
        UserProfile userProfile = new UserProfile();
        userProfile.setUserId(userId);
        return userProfile;
    }

    private static UserProfile createFullUserProfile(Long userId) {
        UserProfile userProfile = createUserProfile(userId);
        userProfile.setImages(new LinkedHashSet<>(Arrays.asList(new UserImage())));
        userProfile.setContactPreference(new ContactPreference());
        userProfile.setLocationPreference(new LocationPreference());
        userProfile.setSocialPersonality(new SocialPersonality());
        userProfile.setGenderPreference(new GenderPreference());
        userProfile.setRelationshipPreference(new RelationshipPreference());
        userProfile.setChildrenPreference(new ChildrenPreference());
        userProfile.setAgePreference(new AgePreference());
        userProfile.setReligionPreference(new ReligionPreference());
        userProfile.setEducationPreference(new EducationPreference());
        userProfile.setLanguagePreference(new LanguagePreference());
        userProfile.setVicePreference(new VicePreference());
        userProfile.setPetsPreference(new PetsPreference());
        userProfile.setTravelPreference(new TravelPreference());
        userProfile.setDietPreference(new DietPreference());
        userProfile.setInterests(new LinkedHashSet<>(Arrays.asList(new UserInterest())));
        return userProfile;
    }
}
