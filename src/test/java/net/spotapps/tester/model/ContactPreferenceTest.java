package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class ContactPreferenceTest {

    @ParameterizedTest
    @MethodSource("provideDifferentContactPreferences")
    public void testContactPreferenceInequality(ContactPreference testContactPreference1,
            ContactPreference testContactPreference2) {
        EqualityTestHelper.assertInequality(testContactPreference1, testContactPreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalContactPreferences")
    public void testContactPreferenceEquality(ContactPreference testContactPreference1,
            ContactPreference testContactPreference2) {
        EqualityTestHelper.assertEquality(testContactPreference1, testContactPreference2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalContactPreferences")
    public void testContactPreferenceHashcodeEquality(ContactPreference testContactPreference1,
            ContactPreference testContactPreference2) {
        EqualityTestHelper.assertHashcodeEquality(testContactPreference1, testContactPreference2);
    }

    @Test
    public void testContactPreferenceDifferentTypeInequality() {
        EqualityTestHelper.assertDifferentTypeInequality(createFullContactPreference(1L));
    }

    private static Stream<Arguments> provideDifferentContactPreferences() {
        ContactPreference contactPreference1 = new ContactPreference();
        contactPreference1.setUserId(1L);

        ContactPreference contactPreference2 = new ContactPreference();
        contactPreference2.setUserId(2L);

        ContactPreference contactPreferenceNull1 = new ContactPreference();
        ContactPreference contactPreferenceNull2 = new ContactPreference();

        ContactPreference contactPreference3AllFields = createFullContactPreference(3L);
        ContactPreference contactPreference4AllFields = createFullContactPreference(4L);

        return Stream.of(
                Arguments.of(contactPreference1, contactPreference2),
                Arguments.of(contactPreference1, contactPreferenceNull1),
                Arguments.of(contactPreferenceNull1, contactPreferenceNull2),
                Arguments.of(contactPreference1, null),
                Arguments.of(contactPreference3AllFields, contactPreference4AllFields));
    }

    private static Stream<Arguments> provideIdenticalContactPreferences() {
        ContactPreference contactPreference1 = new ContactPreference();
        contactPreference1.setUserId(1L);

        ContactPreference contactPreference2 = new ContactPreference();
        contactPreference2.setUserId(1L);

        ContactPreference contactPreference1AllFields = createFullContactPreference(1L);

        return Stream.of(
                Arguments.of(contactPreference1, contactPreference1),
                Arguments.of(contactPreference1, contactPreference2),
                Arguments.of(contactPreference1, contactPreference1AllFields));
    }

    private static ContactPreference createFullContactPreference(Long userId) {
        ContactPreference contactPreference = new ContactPreference();
        contactPreference.setUserId(userId);
        contactPreference.setFirstName("John");
        contactPreference.setLastName("Doe");
        contactPreference.setPhoneNumber("1234567890");
        contactPreference.setEmailAddress("john.doe@example.com");
        contactPreference.setEmailVerified(true);
        return contactPreference;
    }
}
