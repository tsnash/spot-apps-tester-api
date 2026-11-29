package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class SocialPersonalityTest {

    @ParameterizedTest
    @MethodSource("provideDifferentSocialPersonalities")
    public void testSocialPersonalityInequality(SocialPersonality testSocialPersonality1,
            SocialPersonality testSocialPersonality2) {
        EqualityTestHelper.assertInequality(testSocialPersonality1, testSocialPersonality2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalSocialPersonalities")
    public void testSocialPersonalityEquality(SocialPersonality testSocialPersonality1,
            SocialPersonality testSocialPersonality2) {
        EqualityTestHelper.assertEquality(testSocialPersonality1, testSocialPersonality2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalSocialPersonalities")
    public void testSocialPersonalityHashcodeEquality(SocialPersonality testSocialPersonality1,
            SocialPersonality testSocialPersonality2) {
        EqualityTestHelper.assertHashcodeEquality(testSocialPersonality1, testSocialPersonality2);
    }

    @Test
    public void testSocialPersonalityDifferentTypeInequality() {
        EqualityTestHelper.assertDifferentTypeInequality(createFullSocialPersonality(1L));
    }

    private static Stream<Arguments> provideDifferentSocialPersonalities() {
        SocialPersonality socialPersonality1 = new SocialPersonality();
        socialPersonality1.setUserId(1L);

        SocialPersonality socialPersonality2 = new SocialPersonality();
        socialPersonality2.setUserId(2L);

        SocialPersonality socialPersonalityNull1 = new SocialPersonality();
        SocialPersonality socialPersonalityNull2 = new SocialPersonality();

        SocialPersonality socialPersonality1AllFields = createFullSocialPersonality(1L);
        SocialPersonality socialPersonality2AllFields = createFullSocialPersonality(2L);

        return Stream.of(
                Arguments.of(socialPersonality1, socialPersonality2),
                Arguments.of(socialPersonality1, socialPersonalityNull1),
                Arguments.of(socialPersonalityNull1, socialPersonalityNull2),
                Arguments.of(socialPersonality1, null),
                Arguments.of(socialPersonality1AllFields, socialPersonality2AllFields));
    }

    private static Stream<Arguments> provideIdenticalSocialPersonalities() {
        SocialPersonality socialPersonality1 = new SocialPersonality();
        socialPersonality1.setUserId(1L);

        SocialPersonality socialPersonality2 = new SocialPersonality();
        socialPersonality2.setUserId(1L);

        SocialPersonality socialPersonality1AllFields = createFullSocialPersonality(1L);

        return Stream.of(
                Arguments.of(socialPersonality1, socialPersonality1),
                Arguments.of(socialPersonality1, socialPersonality2),
                Arguments.of(socialPersonality1, socialPersonality1AllFields));
    }

    private static SocialPersonality createFullSocialPersonality(Long userId) {
        SocialPersonality socialPersonality = new SocialPersonality();
        socialPersonality.setUserId(userId);
        socialPersonality.setOpenness(new PersonalityScale("1"));
        socialPersonality.setConscientiousness(new PersonalityScale("2"));
        socialPersonality.setExtraversion(new PersonalityScale("3"));
        socialPersonality.setAgreeableness(new PersonalityScale("4"));
        socialPersonality.setNeuroticism(new PersonalityScale("5"));
        return socialPersonality;
    }
}
