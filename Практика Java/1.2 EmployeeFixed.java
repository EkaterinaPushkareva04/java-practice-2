public class EmployeeFixed {
    private String name;
    private int age;
    private double salary;
    private String password;

    public EmployeeFixed(String name, int age, double salary, String password) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.password = password;
    }

    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    public double getSalary() {
        return salary;
    }


    public String getRole() {
        return "Employee";
    }

    public void promote(double raise) {
        this.salary += raise;
    }

    public void printSummary() {
        System.out.println(name + ", " + age + " лет, " + salary + " руб.");
    }

    private boolean validatePassword(String input) {
        return password.equals(input);
    }

    public boolean authenticate(String input) {
        return validatePassword(input);
    }

    public static void main(String[] args) {
        EmployeeFixed emp = new EmployeeFixed("Иван", 30, 80000, "secret");
        
        System.out.println(" Проверка EmployeeFixed ");
        System.out.println("Имя: " + emp.getName());
        System.out.println("Возраст: " + emp.getAge());
        System.out.println("Зарплата: " + emp.getSalary());
        
        emp.promote(5000);
        System.out.println("После повышения: " + emp.getSalary());
        
        emp.printSummary();
        
        System.out.println("Пароль 'secret' - " + emp.authenticate("secret"));
        System.out.println("Пароль 'wrong' - " + emp.authenticate("wrong"));
    }
}