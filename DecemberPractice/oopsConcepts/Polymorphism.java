package DecemberPractice.oopsConcepts;

public class Polymorphism {
    // method overloading
    public static void main(String[] args) {
        chaishop a = new chaishop();
        a.fun();
        a.fun(5);
        a.fun(1, 1);
        a.fun(null, 0);
        a.fun(0, null);
        Xeroxshop b = new Xeroxshop();
        b.display();

    }

}

class chaishop {
    // same function name but different order ||datatype||no of parameters
    void fun() {
        System.out.println("no parameter");
    }

    void fun(int a) {
        System.out.println("single parameter");
    }

    void fun(int a, int b) {
        System.out.println("two parameter,Integer,Integer");
    }

    void fun(int a, String b) {
        System.out.println("two parameter,Integer,String");
    }

    void fun(String b, int a) {
        System.out.println("two parameter,String,Integer");
    }

    void display() {
        System.out.println("inside the parents class");
    }
}

//
/**
 * InnerPolymorphism
 */
// method overloading having same function name,with same order && same type &&
// same no of parameters
class Xeroxshop extends chaishop {
    void display() {
        System.out.println("Inside the child class");
    }
}
