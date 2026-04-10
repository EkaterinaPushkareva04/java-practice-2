import java.util.*;

enum Grade {
    A("Отлично", 4.0),
    B("Хорошо", 3.0),
    C("Удовлетворительно", 2.0),
    D("Неудовлетворительно", 1.0),
    F("Провал", 0.0);
    
    private final String description;
    private final double gpaValue;
    
    Grade(String description, double gpaValue) {
        this.description = description;
        this.gpaValue = gpaValue;
    }
    
    public String getDescription() { return description; }
    public double getGpaValue() { return gpaValue; }
    
    public boolean isPassing() {
        return this != F && this != D;
    }
    
    public static Grade fromScore(int score) {
        if (score >= 90) return A;
        if (score >= 80) return B;
        if (score >= 70) return C;
        if (score >= 60) return D;
        return F;
    }
}

record Student(String name, int id) {
    public Student {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        if (id <= 0) {
            throw new IllegalArgumentException("ID должен быть больше 0");
        }
    }
}

public class GradeSystem {
    public static void main(String[] args) {
        Object[][] studentData = {
            {"Анна", 1, 95},
            {"Борис", 2, 82},
            {"Виктор", 3, 74},
            {"Галина", 4, 65},
            {"Дмитрий", 5, 45},
            {"Елена", 6, 88},
            {"Фёдор", 7, 92}
        };
        
        EnumMap<Grade, List<Student>> studentsByGrade = new EnumMap<>(Grade.class);
        for (Grade g : Grade.values()) {
            studentsByGrade.put(g, new ArrayList<>());
        }
        
        for (Object[] data : studentData) {
            String name = (String) data[0];
            int id = (int) data[1];
            int score = (int) data[2];
            Grade grade = Grade.fromScore(score);
            studentsByGrade.get(grade).add(new Student(name, id));
        }
        
        EnumSet<Grade> passingGrades = EnumSet.range(Grade.A, Grade.C);
        
        System.out.println("=== Сводка по оценкам ===");
        for (Grade g : Grade.values()) {
            List<Student> students = studentsByGrade.get(g);
            System.out.printf("%s (%s): %d студентов%n", g, g.getDescription(), students.size());
            for (Student s : students) {
                System.out.printf("  %s (ID: %d)%n", s.name(), s.id());
            }
        }
        
        System.out.println("\n=== Проходные оценки ===");
        for (Grade g : passingGrades) {
            System.out.print(g + " ");
        }
        System.out.println();
        
        double totalGpa = 0;
        int studentCount = 0;
        for (Object[] data : studentData) {
            int score = (int) data[2];
            totalGpa += Grade.fromScore(score).getGpaValue();
            studentCount++;
        }
        System.out.printf("\nСредний GPA: %.2f%n", totalGpa / studentCount);
    }
}