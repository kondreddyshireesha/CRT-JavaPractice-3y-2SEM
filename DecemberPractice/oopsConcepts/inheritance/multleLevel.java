package DecemberPractice.oopsConcepts.inheritance;

public class multleLevel {
    public static void main(String[] args) {
        chaishop branch1 = new chaishop();
        branch1.branchName = "Ammu";
        branch1.Profit = 50;
        branch1.display();

    }
}

class owner {
    String Ownername = "Animuthyam";
    int age = 22;
}

class chaishop extends owner {
    String branchName;
    int Profit;

    void display() {
        System.out.println(branchName);
        System.out.println(Profit);
        System.out.println(Ownername);
        System.out.println(age);
    }
}

class XeroxShop extends owner {
    String name;
    int noOfPages;

    void display() {
        System.out.println(name);
        System.out.println(noOfPages);
    }
}
