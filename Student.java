import java.util.Arrays;

public class Student implements Gradable, Comparable<Student> {

    private int id;
    private String name;
    private int[] marks; // 5 subjects

    public Student(int id, String name, int[] marks) throws InvalidMarksException {
        this.id = id;
        this.name = name;

        if (marks.length != 5) {
            throw new InvalidMarksException("Exactly 5 subjects required!");
        }

        for (int mark : marks) {
            if (mark < 0 || mark > 100) {
                throw new InvalidMarksException("Marks must be between 0 and 100");
            }
        }

        this.marks = marks;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    @Override
    public double calculateTotal() {
        int total = 0;
        for (int m : marks) {
            total += m;
        }
        return total;
    }

    @Override
    public double calculatePercentage() {
        return calculateTotal() / 5.0;
    }

    @Override
    public String assignGrade() {
        double percentage = calculatePercentage();

        if (percentage >= 80) return "A";
        else if (percentage >= 60) return "B";
        else if (percentage >= 40) return "C";
        else return "F";
    }

    @Override
    public int compareTo(Student other) {
        return Double.compare(other.calculatePercentage(), this.calculatePercentage());
    }

    @Override
    public String toString() {
        return id + "," + name + "," +
                Arrays.toString(marks).replaceAll("[\\[\\] ]", "") + "," +
                calculateTotal() + "," +
                calculatePercentage() + "," +
                assignGrade();
    }
}
