package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class ViceTest {

    @ParameterizedTest
    @MethodSource("provideDifferentVices")
    public void testViceInequality(Vice testVice1, Vice testVice2) {
        EqualityTestHelper.assertInequality(testVice1, testVice2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalVices")
    public void testViceEquality(Vice testVice1, Vice testVice2) {
        EqualityTestHelper.assertEquality(testVice1, testVice2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalVices")
    public void testViceHashcodeEquality(Vice testVice1, Vice testVice2) {
        EqualityTestHelper.assertHashcodeEquality(testVice1, testVice2);
    }

    @Test
    public void testViceDifferentTypeInequality() {
        EqualityTestHelper.assertDifferentTypeInequality(createFullVice(1L));
    }

    private static Stream<Arguments> provideDifferentVices() {
        Vice vice1 = new Vice();
        vice1.setViceId(1L);

        Vice vice2 = new Vice();
        vice2.setViceId(2L);

        Vice viceNull1 = new Vice();
        Vice viceNull2 = new Vice();

        Vice vice1AllFields = createFullVice(1L);
        Vice vice2AllFields = createFullVice(2L);

        return Stream.of(
                Arguments.of(vice1, vice2),
                Arguments.of(vice1, viceNull1),
                Arguments.of(viceNull1, viceNull2),
                Arguments.of(vice1, null),
                Arguments.of(vice1AllFields, vice2AllFields));
    }

    private static Stream<Arguments> provideIdenticalVices() {
        Vice vice1 = new Vice();
        vice1.setViceId(1L);

        Vice vice2 = new Vice();
        vice2.setViceId(1L);

        Vice vice1AllFields = createFullVice(1L);

        return Stream.of(
                Arguments.of(vice1, vice1),
                Arguments.of(vice1, vice2),
                Arguments.of(vice1, vice1AllFields));
    }

    private static Vice createFullVice(Long viceId) {
        Vice vice = new Vice();
        vice.setViceId(viceId);
        vice.setViceType(new ViceType("Smoking"));
        vice.setFrequency(new ViceFrequency("Never"));
        return vice;
    }
}
