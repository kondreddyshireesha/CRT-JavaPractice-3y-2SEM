package DecemberPractice.oopsConcepts;

public class inheritance {
    public static void main(String[] args) {
        teaShop branch1 = new teaShop("branch1", 10, 2);
        branch1.display();
        System.out.println(branch1.name);
        Xerox branch2 = new Xerox("Ammu", 200);
        System.out.println(branch2.name);
        branch2.display();
        teaShop b2 = new teaShop("ram", 20, 9);
        b2.display();
    }
}

class owner {
    String name = "Animuthyam";
    int age = 19;

}

class teaShop extends owner {
    String branchname;
    int teacups;
    int noOfEmployee;

    teaShop(String peru, int cups, int noofmember) {
        this.branchname = peru;
        this.teacups = cups;
        this.noOfEmployee = noofmember;
    }

    void display() {
        System.out.println(branchname);
        System.out.println(teacups);
        System.out.println(noOfEmployee);

    }
}

class Xerox extends owner {
    String branchname;
    int pepars;

    Xerox(String name, int noofpepars) {
        this.branchname = name;
        this.pepars = noofpepars;
    }

    void display() {
        System.out.println(branchname);
        System.out.println(pepars);
    }
}
