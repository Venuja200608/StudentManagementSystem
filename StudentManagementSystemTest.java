public class StudentManagementSystemTest {

    private static int passed = 0;

    private static void check(String testName, boolean condition) {
        if (!condition) {
            throw new AssertionError("FAILED: " + testName);
        }

        passed++;
        System.out.println("PASSED: " + testName);
    }

    public static void main(String[] args) {
        check("Absent marks display correctly",
                "Absent".equals(StudentManagementSystem.getMarkDisplay(-1)));

        check("Not-applicable marks display correctly",
                "N/A".equals(StudentManagementSystem.getMarkDisplay(-2)));

        check("Regular marks display correctly",
                "85".equals(StudentManagementSystem.getMarkDisplay(85)));

        check("Existing student can be found",
                StudentManagementSystem.findStudent("PR24105001") >= 0);

        check("Student registration lookup ignores letter case",
                StudentManagementSystem.findStudent("pr24105001")
                        == StudentManagementSystem.findStudent("PR24105001"));

        check("Unknown student returns -1",
                StudentManagementSystem.findStudent("INVALID") == -1);

        check("Existing batch can be found",
                StudentManagementSystem.findBatch(105) >= 0);

        check("Unknown batch returns -1",
                StudentManagementSystem.findBatch(999) == -1);

        System.out.println("\nAll " + passed + " tests passed.");
    }
}
