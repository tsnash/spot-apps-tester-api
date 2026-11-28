package net.spotapps.tester.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import net.spotapps.tester.EqualityTestHelper;

public class ChildTest {

    @ParameterizedTest
    @MethodSource("provideDifferentChildren")
    public void testChildInequality(Child testChild1, Child testChild2) {
        EqualityTestHelper.assertInequality(testChild1, testChild2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalChildren")
    public void testChildEquality(Child testChild1, Child testChild2) {
        EqualityTestHelper.assertEquality(testChild1, testChild2);
    }

    @ParameterizedTest
    @MethodSource("provideIdenticalChildren")
    public void testChildHashcodeEquality(Child testChild1, Child testChild2) {
        EqualityTestHelper.assertHashcodeEquality(testChild1, testChild2);
    }

    @Test
    public void testChildDifferentTypeInequality() {
        EqualityTestHelper.assertDifferentTypeInequality(createFullChild(1L));
    }

    private static Stream<Arguments> provideDifferentChildren() {
        Child child1 = new Child();
        child1.setChildId(1L);

        Child child2 = new Child();
        child2.setChildId(2L);

        Child childNull1 = new Child();
        Child childNull2 = new Child();

        Child child1AllFields = createFullChild(1L);
        Child child2AllFields = createFullChild(2L);

        return Stream.of(
                Arguments.of(child1, child2),
                Arguments.of(child1, childNull1),
                Arguments.of(childNull1, childNull2),
                Arguments.of(child1, null),
                Arguments.of(child1AllFields, child2AllFields));
    }

    private static Stream<Arguments> provideIdenticalChildren() {
        Child child1 = new Child();
        child1.setChildId(1L);

        Child child2 = new Child();
        child2.setChildId(1L);

        Child child1AllFields = createFullChild(1L);

        return Stream.of(
                Arguments.of(child1, child1),
                Arguments.of(child1, child2),
                Arguments.of(child1, child1AllFields));
    }

    private static Child createFullChild(Long childId) {
        Child child = new Child();
        child.setChildId(childId);
        child.setLifeStage(new LifeStage());
        child.setGender(new ChildGender());
        child.setInHousehold(new HouseholdStatus());
        return child;
    }
}
