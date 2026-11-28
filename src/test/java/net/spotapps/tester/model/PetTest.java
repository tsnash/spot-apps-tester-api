package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class PetTest {

    @ParameterizedTest
    @MethodSource("provideDifferentPets")
    public void testPetInequality(Pet testPet1, Pet testPet2) {
        EqualityTestHelper.assertInequality(testPet1, testPet2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalPets")
    public void testPetEquality(Pet testPet1, Pet testPet2) {
        EqualityTestHelper.assertEquality(testPet1, testPet2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalPets")
    public void testPetHashcodeEquality(Pet testPet1, Pet testPet2) {
        EqualityTestHelper.assertHashcodeEquality(testPet1, testPet2);
    }

    @Test
    public void testPetDifferentTypeInequality() {
        EqualityTestHelper.assertDifferentTypeInequality(createFullPet(1L));
    }

    private static Stream<Arguments> provideDifferentPets() {
        Pet pet1 = new Pet();
        pet1.setPetId(1L);

        Pet pet2 = new Pet();
        pet2.setPetId(2L);

        Pet petNull1 = new Pet();
        Pet petNull2 = new Pet();

        Pet pet1AllFields = createFullPet(1L);
        Pet pet2AllFields = createFullPet(2L);

        return Stream.of(
                Arguments.of(pet1, pet2),
                Arguments.of(pet1, petNull1),
                Arguments.of(petNull1, petNull2),
                Arguments.of(pet1, null),
                Arguments.of(pet1AllFields, pet2AllFields));
    }

    private static Stream<Arguments> provideIdenticalPets() {
        Pet pet1 = new Pet();
        pet1.setPetId(1L);

        Pet pet2 = new Pet();
        pet2.setPetId(1L);

        Pet pet1AllFields = createFullPet(1L);

        return Stream.of(
                Arguments.of(pet1, pet1),
                Arguments.of(pet1, pet2),
                Arguments.of(pet1, pet1AllFields));
    }

    private static Pet createFullPet(Long petId) {
        Pet pet = new Pet();
        pet.setPetId(petId);
        pet.setPetType(new PetType("Dog"));
        pet.setQuantity(2);
        return pet;
    }
}
