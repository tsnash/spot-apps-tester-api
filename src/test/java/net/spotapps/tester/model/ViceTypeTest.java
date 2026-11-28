package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class ViceTypeTest {

    @ParameterizedTest
    @MethodSource("provideDifferentViceTypes")
    public void testViceTypeInequality(ViceType testViceType1, ViceType testViceType2) {
        EqualityTestHelper.assertInequality(testViceType1, testViceType2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalViceTypes")
    public void testViceTypeEquality(ViceType testViceType1, ViceType testViceType2) {
        EqualityTestHelper.assertEquality(testViceType1, testViceType2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalViceTypes")
    public void testViceTypeHashcodeEquality(ViceType testViceType1, ViceType testViceType2) {
        EqualityTestHelper.assertHashcodeEquality(testViceType1, testViceType2);
    }

    @Test
    public void testViceTypeDifferentTypeInequality() {
        ViceType viceType = new ViceType("Smoking");
        viceType.setViceTypeId(1L);
        EqualityTestHelper.assertDifferentTypeInequality(viceType);
    }

    private static Stream<Arguments> provideDifferentViceTypes() {
        ViceType viceType1 = new ViceType("Smoking");
        viceType1.setViceTypeId(1L);

        ViceType viceType2 = new ViceType("Drinking");
        viceType2.setViceTypeId(2L);

        return Stream.of(
                Arguments.of(viceType1, viceType2),
                Arguments.of(viceType1, null));
    }

    private static Stream<Arguments> provideIdenticalViceTypes() {
        ViceType viceType1 = new ViceType("Smoking");
        viceType1.setViceTypeId(1L);

        ViceType viceType2 = new ViceType("Smoking");
        viceType2.setViceTypeId(2L);

        return Stream.of(
                Arguments.of(viceType1, viceType1),
                Arguments.of(viceType1, viceType2));
    }
}
