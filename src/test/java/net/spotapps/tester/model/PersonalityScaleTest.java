package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class PersonalityScaleTest {

    @ParameterizedTest
    @MethodSource("provideDifferentPersonalityScales")
    public void testPersonalityScaleInequality(PersonalityScale testPersonalityScale1, PersonalityScale testPersonalityScale2) {
        EqualityTestHelper.assertInequality(testPersonalityScale1, testPersonalityScale2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalPersonalityScales")
    public void testPersonalityScaleEquality(PersonalityScale testPersonalityScale1, PersonalityScale testPersonalityScale2) {
        EqualityTestHelper.assertEquality(testPersonalityScale1, testPersonalityScale2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalPersonalityScales")
    public void testPersonalityScaleHashcodeEquality(PersonalityScale testPersonalityScale1, PersonalityScale testPersonalityScale2) {
        EqualityTestHelper.assertHashcodeEquality(testPersonalityScale1, testPersonalityScale2);
    }

    @Test
    public void testPersonalityScaleDifferentTypeInequality() {
        PersonalityScale personalityScale = new PersonalityScale("1");
        personalityScale.setPersonalityScaleId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(personalityScale);
    }

    private static Stream<Arguments> provideDifferentPersonalityScales() {
        PersonalityScale personalityScale1 = new PersonalityScale("1");
        personalityScale1.setPersonalityScaleId(1L);

        PersonalityScale personalityScale2 = new PersonalityScale("2");
        personalityScale2.setPersonalityScaleId(2L);

        return Stream.of(
                Arguments.of(personalityScale1, personalityScale2),
                Arguments.of(personalityScale1, null));
    }

    private static Stream<Arguments> provideIdenticalPersonalityScales() {
        PersonalityScale personalityScale1 = new PersonalityScale("1");
        personalityScale1.setPersonalityScaleId(1L);

        PersonalityScale personalityScale2 = new PersonalityScale("1");
        personalityScale2.setPersonalityScaleId(2L);

        return Stream.of(
                Arguments.of(personalityScale1, personalityScale1),
                Arguments.of(personalityScale1, personalityScale2));
    }
}
