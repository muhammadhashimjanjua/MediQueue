package mediqueue.model;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * JUnit 4 tests for TriageCategory.
 */
public class TriageCategoryTest {

    @Test
    public void testFromLevel() {
        assertEquals(TriageCategory.CATEGORY_1, TriageCategory.fromLevel(1));
        assertEquals(TriageCategory.CATEGORY_5, TriageCategory.fromLevel(5));
        assertEquals(TriageCategory.CATEGORY_4, TriageCategory.fromLevel(99));
    }

    @Test
    public void testCategoryDetails() {
        assertEquals(0, TriageCategory.CATEGORY_1.getTargetWaitMinutes());
        assertEquals("Red", TriageCategory.CATEGORY_1.getColorName());
        assertTrue(TriageCategory.CATEGORY_1.toString().contains("Immediate"));
    }
}
