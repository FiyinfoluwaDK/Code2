import java.util.*;

public class ProblemChecklist {

    public enum Category {
        FINANCIAL,
        SPIRITUAL,
        EDUCATIONAL,
        TECHNICAL,
        BUSINESS
    }

    private final Map<Category, List<String>> problems;

    public ProblemChecklist() {

        problems = new EnumMap<>(Category.class);

        for (Category category : Category.values()) {
            problems.put(category, new ArrayList<>());
        }
    }

    public boolean addProblem(Category category, String problemName) {

        if (category == null || problemName == null ||
                problemName.trim().isEmpty()) {
            return false;
        }

        String name = problemName.trim();

        if (problems.get(category).contains(name)) {
            return false;
        }

        problems.get(category).add(name);

        return true;
    }

    public boolean removeProblem(Category category, String problemName) {

        if (category == null || problemName == null) {
            return false;
        }

        return problems.get(category).remove(problemName.trim());
    }

    public Map<Category, List<String>> getAllProblems() {

        Map<Category, List<String>> result = new EnumMap<>(Category.class);

        for (Category category : Category.values()) {
            result.put(category,
                    new ArrayList<>(problems.get(category)));
        }

        return result;
    }

    public boolean isEmpty() {

        for (List<String> categoryProblems : problems.values()) {

            if (!categoryProblems.isEmpty()) {
                return false;
            }
        }

        return true;
    }
}