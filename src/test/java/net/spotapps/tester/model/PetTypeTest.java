package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class PetTypeTest {

    @ParameterizedTest
    @MethodSource("provideDifferentPetTypes")
    public void testPetTypeInequality(PetType testPetType1, PetType testPetType2) {
        EqualityTestHelper.assertInequality(testPetType1, testPetType2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalPetTypes")
    public void testPetTypeEquality(PetType testPetType1, PetType testPetType2) {
        EqualityTestHelper.assertEquality(testPetType1, testPetType2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalPetTypes")
    public void testPetTypeHashcodeEquality(PetType testPetType1, PetType testPetType2) {
        EqualityTestHelper.assertHashcodeEquality(testPetType1, testPetType2);
    }

    @Test
    public void testPetTypeDifferentTypeInequality() {
        PetType petType = new PetType("Dog");
        petType.setPetTypeId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(petType);
    }

    private static Stream<Arguments> provideDifferentPetTypes() {
        PetType petType1 = new PetType("Dog");
        petType1.setPetTypeId(1L);

        PetType petType2 = new PetType("Cat");
        petType2.setPetTypeId(2L);

        return Stream.of(
                Arguments.of(petType1, petType2),
                Arguments.of(petType1, null));
    }

    private static Stream<Arguments> provideIdenticalPetTypes() {
        PetType petType1 = new PetType("Dog");
        petType1.setPetTypeId(1L);

        PetType petType2 = new PetType("Dog");
        petType2.setPetTypeId(2L);

        return Stream.of(
                Arguments.of(petType1, petType1),
                Arguments.of(petType1, petType2));
    }
}
