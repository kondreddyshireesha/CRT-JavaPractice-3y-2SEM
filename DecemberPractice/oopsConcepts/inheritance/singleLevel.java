package DecemberPractice.oopsConcepts.inheritance;

// single-level
public class singleLevel {
    public static void main(String[] args) {
        chaishop branch1 = new chaishop();
        branch1.branchName = "Ammu";
        branch1.Profit = 50;
        branch1.display();

    }
}

class chaishop {
    String branchName;
    int Profit;

    public void display() {
        System.out.println(branchName);
        System.out.println(Profit);
    }
}
