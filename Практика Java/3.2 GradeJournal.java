public class GradeJournal {
    
    static double average(int[] grades) {
        if (grades.length == 0) return 0;
        int sum = 0;
        for (int g : grades) sum += g;
        return (double) sum / grades.length;
    }
    
    static int max(int[] grades) {
        int max = grades[0];
        for (int g : grades) if (g > max) max = g;
        return max;
    }
    
    static int min(int[] grades) {
        int min = grades[0];
        for (int g : grades) if (g < min) min = g;
        return min;
    }
    
    public static void main(String[] args) {
        String[] names = {"Алиса", "Борис", "Вера", "Глеб"};
        
        int[][] grades = {
            {5, 4, 5, 5, 3},
            {3, 3, 4},
            {5, 5, 5, 5, 5, 4},
            {4, 3, 4, 5}
        };
        
        System.out.println("=== Журнал оценок ===");
        
        String bestStudent = "";
        double bestAverage = 0;
        
        for (int i = 0; i < names.length; i++) {
            double avg = average(grades[i]);
            System.out.printf("%-7s | Оценок: %d | Средний: %.2f | Мин: %d | Макс: %d%n",
                names[i], grades[i].length, avg, min(grades[i]), max(grades[i]));
            
            if (avg > bestAverage) {
                bestAverage = avg;
                bestStudent = names[i];
            }
        }
        
        System.out.printf("%nЛучший студент: %s (средний балл: %.2f)%n", bestStudent, bestAverage);
    }
}