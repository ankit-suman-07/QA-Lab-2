package com.ontariotechu.sofe3980U;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class BinaryTest {

    // Multiplication tests

    @Test
    public void multiplyTwoNonZeroNumbers() {
        Binary result = Binary.multiply(
                new Binary("110"),
                new Binary("101")
        );

        assertEquals("11110", result.getValue());
    }

    @Test
    public void multiplyByZero() {
        Binary result = Binary.multiply(
                new Binary("1011"),
                new Binary("0")
        );

        assertEquals("0", result.getValue());
    }

    @Test
    public void multiplyByOne() {
        Binary result = Binary.multiply(
                new Binary("1011"),
                new Binary("1")
        );

        assertEquals("1011", result.getValue());
    }

    @Test
    public void multiplyNumbersOfDifferentLengths() {
        Binary result = Binary.multiply(
                new Binary("11"),
                new Binary("1001")
        );

        assertEquals("11011", result.getValue());
    }

    @Test
    public void multiplyValuesContainingLeadingZeros() {
        Binary result = Binary.multiply(
                new Binary("0011"),
                new Binary("0010")
        );

        assertEquals("110", result.getValue());
    }

    // AND tests

    @Test
    public void andTwoBinaryNumbers() {
        Binary result = Binary.and(
                new Binary("1101"),
                new Binary("1011")
        );

        assertEquals("1001", result.getValue());
    }

    @Test
    public void andWithZero() {
        Binary result = Binary.and(
                new Binary("1011"),
                new Binary("0")
        );

        assertEquals("0", result.getValue());
    }

    @Test
    public void andWithItself() {
        Binary result = Binary.and(
                new Binary("1011"),
                new Binary("1011")
        );

        assertEquals("1011", result.getValue());
    }

    @Test
    public void andNumbersOfDifferentLengths() {
        Binary result = Binary.and(
                new Binary("11"),
                new Binary("1001")
        );

        assertEquals("1", result.getValue());
    }

    @Test
    public void andWithNoMatchingOneBits() {
        Binary result = Binary.and(
                new Binary("1010"),
                new Binary("0101")
        );

        assertEquals("0", result.getValue());
    }

    // OR tests

    @Test
    public void orTwoBinaryNumbers() {
        Binary result = Binary.or(
                new Binary("1101"),
                new Binary("0011")
        );

        assertEquals("1111", result.getValue());
    }

    @Test
    public void orWithZero() {
        Binary result = Binary.or(
                new Binary("1011"),
                new Binary("0")
        );

        assertEquals("1011", result.getValue());
    }

    @Test
    public void orWithItself() {
        Binary result = Binary.or(
                new Binary("1011"),
                new Binary("1011")
        );

        assertEquals("1011", result.getValue());
    }

    @Test
    public void orNumbersOfDifferentLengths() {
        Binary result = Binary.or(
                new Binary("11"),
                new Binary("1001")
        );

        assertEquals("1011", result.getValue());
    }

    @Test
    public void orComplementaryBits() {
        Binary result = Binary.or(
                new Binary("1010"),
                new Binary("0101")
        );

        assertEquals("1111", result.getValue());
    }

    // Input-handling tests

    @Test
    public void constructorRemovesLeadingZeros() {
        Binary number = new Binary("000101");

        assertEquals("101", number.getValue());
    }

    @Test
    public void constructorConvertsInvalidInputToZero() {
        Binary number = new Binary("10A01");

        assertEquals("0", number.getValue());
    }

    @Test
    public void constructorConvertsEmptyInputToZero() {
        Binary number = new Binary("");

        assertEquals("0", number.getValue());
    }
}