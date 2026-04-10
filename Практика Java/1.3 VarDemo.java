import java.util.ArrayList;
import java.util.Arrays;

public class VarDemo {
    
    public static void main(String[] args) {
        
        var number = 42;
        System.out.println(number + " -> " + ((Object)number).getClass().getSimpleName());
        
        var text = "Java";
        System.out.println(text + " -> " + text.getClass().getSimpleName());
        
        var list = new ArrayList<String>();
        list.add("один");
        list.add("два");
        System.out.println(list + " -> " + list.getClass().getSimpleName());
        
        var array = new int[]{1, 2, 3};
        System.out.println(Arrays.toString(array) + " -> " + array.getClass().getSimpleName());
        
        var account = new TestAccount("Тест", 1000);
        System.out.println(account + " -> " + account.getClass().getSimpleName());
    }
}

class TestAccount {
    private String owner;
    private double balance;
    
    public TestAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }
    
    @Override
    public String toString() {
        return owner + ": " + balance + " руб.";
    }
}