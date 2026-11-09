package org.howard.edu.lsp.assignment6;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Assignment 6: JUnit 5 tests for IntegerSet.
 *
 * Complete every TODO. Do not remove, rename, or disable test methods.
 * Each test must contain meaningful assertions and run independently.
 *
 * @author [Saleh]
 */
public class IntegerSetTest {

    /**
     * Helper method to construct and populate an IntegerSet.
     *
     * @param values the integer values to add to the set
     * @return a populated IntegerSet instance
     */
    private IntegerSet createSet(int... values) {
        IntegerSet s = new IntegerSet();
        for (int v : values) {
            s.add(v);
        }
        return s;
    }

    // ===== clear() =====

    /**
     * Create a populated set; call clear(); assert that it is empty and its length is zero.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testClearClearsPopulatedSet() {
        IntegerSet set = createSet(1, 2, 3);
        set.clear();
        assertTrue(set.isEmpty());
        assertEquals(0, set.length());
        assertEquals("[]", set.toString());
    }

    /**
     * Clear an already empty set; verify it remains empty.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testClearClearsEmptySet() {
        IntegerSet set = new IntegerSet();
        set.clear();
        assertTrue(set.isEmpty());
        assertEquals(0, set.length());
        assertEquals("[]", set.toString());
    }

    // ===== length() =====

    /**
     * Add repeated and unique integers; assert the number of distinct elements.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testLengthCountsUniqueElements() {
        IntegerSet set = createSet(3, 3, 2, 1, 1);
        assertEquals(3, set.length());
    }

    /**
     * Verify a new empty set has length zero.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testLengthEmptySetLength() {
        IntegerSet set = new IntegerSet();
        assertEquals(0, set.length());
    }

    // ===== equals() =====

    /**
     * Construct sets with identical elements in different insertion orders; assert equality.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testEqualsIgnoresInsertionOrder() {
        IntegerSet setA = createSet(1, 2, 3);
        IntegerSet setB = createSet(3, 1, 2);
        assertTrue(setA.equals(setB));
        assertTrue(setB.equals(setA));
    }

    /**
     * Construct sets of equal length with different elements; assert inequality.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testEqualsDetectsDifferentContents() {
        IntegerSet setA = createSet(1, 2);
        IntegerSet setB = createSet(1, 3);
        assertFalse(setA.equals(setB));
        assertFalse(setB.equals(setA));
    }

    /**
     * Verify two separately constructed empty sets compare equal.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testEqualsEmptySetsEqual() {
        IntegerSet setA = new IntegerSet();
        IntegerSet setB = new IntegerSet();
        assertTrue(setA.equals(setB));
    }

    /**
     * Verify a set equals itself and differs from a set of another size.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testEqualsSameObjectAndDifferentSizes() {
        IntegerSet setA = createSet(-1, 0);
        IntegerSet setB = createSet(-1);
        assertTrue(setA.equals(setA));
        assertFalse(setA.equals(setB));
    }

    // ===== contains() =====

    /**
     * Verify contains() is true for a present element and false for an absent one.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testContainsPresentAndAbsent() {
        IntegerSet set = createSet(-3, 0, 9);
        assertTrue(set.contains(-3));
        assertTrue(set.contains(0));
        assertTrue(set.contains(9));
        assertFalse(set.contains(8));
    }

    /**
     * Verify an empty set does not contain an arbitrary integer.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testContainsEmptySetContainsNothing() {
        IntegerSet set = new IntegerSet();
        assertFalse(set.contains(0));
        assertFalse(set.contains(10));
    }

    // ===== largest() =====

    /**
     * Verify largest() returns the maximum across negative, zero, and positive values.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testLargestNegativeAndPositiveValues() {
        IntegerSet set = createSet(-20, -5, 0, 13);
        assertEquals(13, set.largest());
    }

    /**
     * Use assertThrows() to verify IllegalStateException for an empty set.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testLargestEmptySetThrowsException() {
        IntegerSet set = new IntegerSet();
        assertThrows(IllegalStateException.class, () -> set.largest());
    }

    // ===== smallest() =====

    /**
     * Verify smallest() returns the minimum across negative, zero, and positive values.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testSmallestNegativeAndPositiveValues() {
        IntegerSet set = createSet(20, -5, 0, 13);
        assertEquals(-5, set.smallest());
    }

    /**
     * Use assertThrows() to verify IllegalStateException for an empty set.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testSmallestEmptySetThrowsException() {
        IntegerSet set = new IntegerSet();
        assertThrows(IllegalStateException.class, () -> set.smallest());
    }

    // ===== add() =====

    /**
     * Add the same integer repeatedly; verify only one copy exists.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testAddIgnoresDuplicates() {
        IntegerSet set = new IntegerSet();
        set.add(4);
        set.add(4);
        set.add(4);
        assertEquals(1, set.length());
        assertEquals("[4]", set.toString());
    }

    /**
     * Add Integer.MIN_VALUE, Integer.MAX_VALUE, and zero; verify all are represented.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testAddHandlesIntegerBoundaries() {
        IntegerSet set = createSet(Integer.MAX_VALUE, Integer.MIN_VALUE, 0);
        assertEquals(3, set.length());
        assertEquals("[-2147483648, 0, 2147483647]", set.toString());
    }

    // ===== remove() =====

    /**
     * Remove a present element; verify it is absent and others remain.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testRemoveRemovesExistingElement() {
        IntegerSet set = createSet(1, 2, 3);
        set.remove(2);
        assertFalse(set.contains(2));
        assertEquals("[1, 3]", set.toString());
    }

    /**
     * Remove an absent element; verify the set is unchanged.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testRemoveIgnoresAbsentElement() {
        IntegerSet set = createSet(1);
        set.remove(9);
        assertEquals(1, set.length());
        assertEquals("[1]", set.toString());
    }

    // ===== union() =====

    /**
     * Verify union() contains all distinct elements from two overlapping sets.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testUnionOverlappingSets() {
        IntegerSet setA = createSet(-3, 0, 8);
        IntegerSet setB = createSet(8, 11);
        IntegerSet result = setA.union(setB);
        assertEquals("[-3, 0, 8, 11]", result.toString());
    }

    /**
     * Verify union with an empty set and with the same object.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testUnionEmptyAndSameOperand() {
        IntegerSet setA = createSet(1, 2);
        IntegerSet empty = new IntegerSet();
        assertEquals("[1, 2]", setA.union(empty).toString());
        assertEquals("[1, 2]", setA.union(setA).toString());
    }

    /**
     * Verify both inputs remain unchanged; modify the result and verify the inputs are still unchanged.
     * Assignment 5 equivalent: 3 point(s).
     */
    @Test
    public void testUnionDoesNotMutateInputs() {
        IntegerSet setA = createSet(1, 2);
        IntegerSet setB = createSet(2, 3);
        IntegerSet result = setA.union(setB);
        assertEquals("[1, 2]", setA.toString());
        assertEquals("[2, 3]", setB.toString());
        result.add(99);
        assertEquals("[1, 2]", setA.toString());
        assertEquals("[2, 3]", setB.toString());
        assertNotSame(setA, result);
        assertNotSame(setB, result);
    }

    // ===== intersect() =====

    /**
     * Verify intersection contains exactly the shared elements.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIntersectOverlappingSets() {
        IntegerSet setA = createSet(-3, 0, 8);
        IntegerSet setB = createSet(8, -3, 11);
        IntegerSet result = setA.intersect(setB);
        assertEquals("[-3, 8]", result.toString());
    }

    /**
     * Verify disjoint intersection is empty and self-intersection is unchanged.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIntersectDisjointAndSameOperand() {
        IntegerSet setA = createSet(1);
        IntegerSet setB = createSet(2);
        assertEquals("[]", setA.intersect(setB).toString());
        IntegerSet setC = createSet(1, 2);
        assertEquals("[1, 2]", setC.intersect(setC).toString());
    }

    /**
     * Modify the intersection result and verify both input sets remain unchanged.
     * Assignment 5 equivalent: 3 point(s).
     */
    @Test
    public void testIntersectIndependentResult() {
        IntegerSet setA = createSet(1, 2);
        IntegerSet setB = createSet(2, 3);
        IntegerSet result = setA.intersect(setB);
        result.remove(2);
        assertEquals("[1, 2]", setA.toString());
        assertEquals("[2, 3]", setB.toString());
        assertNotSame(setA, result);
        assertNotSame(setB, result);
    }

    // ===== diff() =====

    /**
     * Verify A.diff(B) returns elements in A but not B, and distinguish direction.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testDiffDirectionMatters() {
        IntegerSet setA = createSet(1, 2, 3);
        IntegerSet setB = createSet(2, 3, 4);
        assertEquals("[1]", setA.diff(setB).toString());
        assertEquals("[4]", setB.diff(setA).toString());
    }

    /**
     * Verify difference with an empty set and difference with itself.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testDiffEmptyAndSameOperand() {
        IntegerSet setA = createSet(1, 2);
        IntegerSet empty = new IntegerSet();
        assertEquals("[]", setA.diff(setA).toString());
        assertEquals("[1, 2]", setA.diff(empty).toString());
    }

    /**
     * Modify the difference result and verify neither input changes.
     * Assignment 5 equivalent: 3 point(s).
     */
    @Test
    public void testDiffIndependentResult() {
        IntegerSet setA = createSet(1, 2);
        IntegerSet setB = createSet(2, 3);
        IntegerSet result = setA.diff(setB);
        result.add(99);
        assertEquals("[1, 2]", setA.toString());
        assertEquals("[2, 3]", setB.toString());
        assertNotSame(setA, result);
        assertNotSame(setB, result);
    }

    // ===== complement() =====

    /**
     * Verify A.complement(B) returns elements in B but not A.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testComplementReverseDifference() {
        IntegerSet setA = createSet(1, 2, 3);
        IntegerSet setB = createSet(2, 3, 4);
        assertEquals("[4]", setA.complement(setB).toString());
    }

    /**
     * Verify complement with an empty receiver and with an empty argument.
     * Assignment 5 equivalent: 1 point(s).
     */
    @Test
    public void testComplementEmptyOperands() {
        IntegerSet empty = new IntegerSet();
        IntegerSet set5 = createSet(5);
        assertEquals("[5]", empty.complement(set5).toString());
        assertEquals("[]", set5.complement(empty).toString());
    }

    /**
     * Modify the complement result and verify neither input changes.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testComplementIndependentResult() {
        IntegerSet setA = createSet(1, 2);
        IntegerSet setB = createSet(2, 3);
        IntegerSet result = setA.complement(setB);
        result.add(99);
        assertEquals("[1, 2]", setA.toString());
        assertEquals("[2, 3]", setB.toString());
        assertNotSame(setA, result);
        assertNotSame(setB, result);
    }

    // ===== isSubsetOf() =====

    /**
     * Verify a proper subset is recognized.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIsSubsetOfProperSubset() {
        IntegerSet subset = createSet(1, 2);
        IntegerSet superset = createSet(1, 2, 3);
        assertTrue(subset.isSubsetOf(superset));
    }

    /**
     * Verify a set with an element missing from the other set is not a subset.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIsSubsetOfNotSubset() {
        IntegerSet setA = createSet(1, 4);
        IntegerSet setB = createSet(1, 2, 3);
        assertFalse(setA.isSubsetOf(setB));
    }

    /**
     * Verify equal sets are subsets of each other.
     * Assignment 5 equivalent: 1 point(s).
     */
    @Test
    public void testIsSubsetOfEqualSets() {
        IntegerSet setA = createSet(2, 1);
        IntegerSet setB = createSet(1, 2);
        assertTrue(setA.isSubsetOf(setB));
        assertTrue(setB.isSubsetOf(setA));
    }

    /**
     * Verify the empty set is a subset of a nonempty set, but not vice versa.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIsSubsetOfEmptyCases() {
        IntegerSet empty = new IntegerSet();
        IntegerSet set1 = createSet(1);
        assertTrue(empty.isSubsetOf(set1));
        assertFalse(set1.isSubsetOf(empty));
    }

    // ===== isDisjoint() =====

    /**
     * Verify disjoint sets return true.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIsDisjointNoOverlap() {
        IntegerSet setA = createSet(1, 2);
        IntegerSet setB = createSet(3, 4);
        assertTrue(setA.isDisjoint(setB));
        assertTrue(setB.isDisjoint(setA));
    }

    /**
     * Verify overlapping sets return false.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIsDisjointOverlap() {
        IntegerSet setA = createSet(1, 2);
        IntegerSet setB = createSet(2, 4);
        assertFalse(setA.isDisjoint(setB));
        assertFalse(setB.isDisjoint(setA));
    }

    /**
     * Verify disjointness with an empty set and with the same nonempty object.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIsDisjointEmptyAndSameOperand() {
        IntegerSet empty = new IntegerSet();
        IntegerSet set1 = createSet(1);
        assertTrue(empty.isDisjoint(set1));
        assertFalse(set1.isDisjoint(set1));
    }

    // ===== symmetricDiff() =====

    /**
     * Verify symmetric difference contains elements appearing in exactly one set.
     * Assignment 5 equivalent: 3 point(s).
     */
    @Test
    public void testSymmetricDiffPartiallyOverlappingSets() {
        IntegerSet setA = createSet(-3, 0, 8, 15);
        IntegerSet setB = createSet(-3, 8, 11, 22);
        IntegerSet result = setA.symmetricDiff(setB);
        assertEquals("[0, 11, 15, 22]", result.toString());
    }

    /**
     * Verify symmetric difference of identical sets is empty.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testSymmetricDiffIdenticalSets() {
        IntegerSet set = createSet(1, 2);
        assertEquals("[]", set.symmetricDiff(set).toString());
    }

    /**
     * Verify behavior with an empty set and with disjoint sets.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testSymmetricDiffEmptyAndDisjointSets() {
        IntegerSet empty = new IntegerSet();
        IntegerSet setA = createSet(2, 3);
        IntegerSet setB = createSet(1);
        IntegerSet setC = createSet(2);
        assertEquals("[2, 3]", empty.symmetricDiff(setA).toString());
        assertEquals("[1, 2]", setB.symmetricDiff(setC).toString());
    }

    /**
     * Modify the result and verify both input sets remain unchanged.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testSymmetricDiffIndependentResult() {
        IntegerSet setA = createSet(1, 2);
        IntegerSet setB = createSet(2, 3);
        IntegerSet result = setA.symmetricDiff(setB);
        result.remove(1);
        assertEquals("[1, 2]", setA.toString());
        assertEquals("[2, 3]", setB.toString());
        assertNotSame(setA, result);
        assertNotSame(setB, result);
    }

    // ===== isEmpty() =====

    /**
     * Verify a newly constructed set is empty.
     * Assignment 5 equivalent: 1 point(s).
     */
    @Test
    public void testIsEmptyNewSet() {
        IntegerSet set = new IntegerSet();
        assertTrue(set.isEmpty());
    }

    /**
     * Verify a set with an element is not empty.
     * Assignment 5 equivalent: 1 point(s).
     */
    @Test
    public void testIsEmptyPopulatedSet() {
        IntegerSet set = createSet(0);
        assertFalse(set.isEmpty());
    }

    /**
     * Clear a populated set and verify it is empty.
     * Assignment 5 equivalent: 1 point(s).
     */
    @Test
    public void testIsEmptyAfterClear() {
        IntegerSet set = createSet(1);
        set.clear();
        assertTrue(set.isEmpty());
    }

    // ===== toString() =====

    /**
     * Verify elements appear in ascending numeric order regardless of insertion order.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testToStringAscendingOrder() {
        IntegerSet set = createSet(8, -3, 15, 0);
        assertEquals("[-3, 0, 8, 15]", set.toString());
    }

    /**
     * Verify an empty set formats as [].
     * Assignment 5 equivalent: 1 point(s).
     */
    @Test
    public void testToStringEmptyFormatting() {
        IntegerSet set = new IntegerSet();
        assertEquals("[]", set.toString());
    }

    /**
     * Verify comma-space formatting, brackets, and duplicate suppression.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testToStringExactSpacingAndDuplicates() {
        IntegerSet set = createSet(2, 1, 2, 3);
        assertEquals("[1, 2, 3]", set.toString());
    }
}
