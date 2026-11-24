import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class ProblemChecklistTest {

    private ProblemChecklist checklist;

    @BeforeEach
    public void setUp() {
        checklist = new ProblemChecklist();
    }

    @Test
    public void testAddProblem() {

        boolean result = checklist.addProblem(
                ProblemChecklist.Category.FINANCIAL,
                "School fees");

        assertTrue(result);
    }

    @Test
    public void testAddEmptyProblem() {

        boolean result = checklist.addProblem(
                ProblemChecklist.Category.FINANCIAL,
                "");

        assertFalse(result);
    }

    @Test
    public void testAddDuplicateProblem() {

        checklist.addProblem(
                ProblemChecklist.Category.EDUCATIONAL,
                "Poor academic performance");

        boolean result = checklist.addProblem(
                ProblemChecklist.Category.EDUCATIONAL,
                "Poor academic performance");

        assertFalse(result);
    }

    @Test
    public void testRemoveProblem() {

        checklist.addProblem(
                ProblemChecklist.Category.TECHNICAL,
                "Broken laptop");

        boolean result = checklist.removeProblem(
                ProblemChecklist.Category.TECHNICAL,
                "Broken laptop");

        assertTrue(result);
    }

    @Test
    public void testRemoveNonexistentProblem() {

        boolean result = checklist.removeProblem(
                ProblemChecklist.Category.BUSINESS,
                "Low sales");

        assertFalse(result);
    }

    @Test
    public void testListAllProblems() {

        checklist.addProblem(
                ProblemChecklist.Category.FINANCIAL,
                "Debt");

        checklist.addProblem(
                ProblemChecklist.Category.SPIRITUAL,
                "Lack of spiritual growth");

        Map<ProblemChecklist.Category, List<String>> result = checklist.getAllProblems();

        assertTrue(result.get(
                ProblemChecklist.Category.FINANCIAL).contains("Debt"));

        assertTrue(result.get(
                ProblemChecklist.Category.SPIRITUAL).contains("Lack of spiritual growth"));
    }

    @Test
    public void testEmptyChecklist() {

        assertTrue(checklist.isEmpty());
    }

    @Test
    public void testChecklistNotEmpty() {

        checklist.addProblem(
                ProblemChecklist.Category.BUSINESS,
                "Low sales");

        assertFalse(checklist.isEmpty());
    }


    @Test
    public void testAddProblemWithNullCategory() {

        boolean result = checklist.addProblem(
                null,
                "School fees");

        assertFalse(result);
    }

    @Test
    public void testAddProblemWithNullName() {

        boolean result = checklist.addProblem(
                ProblemChecklist.Category.FINANCIAL,
                null);

        assertFalse(result);
    }
}