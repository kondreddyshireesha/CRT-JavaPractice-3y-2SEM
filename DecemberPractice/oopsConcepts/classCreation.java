package DecemberPractice.oopsConcepts;

public class classCreation {
    public static void main(String[] args) {
        teaShop branch = new teaShop("ammu", 78, 0);
        teaShop branch1 = new teaShop("ramu", 98, 0);
        int x = 2;

        branch1.profit(5);
        branch1.profit(5);
        branch1.display();

    }
}

class teaShop {
    String name;
    int rollno;
    int members;

    public teaShop(String peru, int roll, int mem) {
        name = peru;
        rollno = roll;
        members = mem;
    }

    public void profit(int m) {
        members += m;
    }

    void display() {
        // System.out.println(name);
        // System.out.println(rollno);
        System.out.println(members);
        // System.out.println("iam in inside function:");
    }
}

// classCreation branch1 = new classCreation()
