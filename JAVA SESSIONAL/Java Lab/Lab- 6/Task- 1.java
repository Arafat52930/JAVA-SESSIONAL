class GrandFather {
    String name = "rahman";

    void company() {
        System.out.println(name + " Owns a company");
    }
}

class Father extends GrandFather {
    public Father() {
        this.name = "Rahnab";
    }

    void car() {
        System.out.println(name + " Owns a car");
    }
}

class Son  extends Father {
    public Son(String n ) {
        this.name = "Arafat";
    }

    void doesNothing() {
        System.out.println("Eat sleep Drive Car, Repeat");
    }
}

public class Main {
    public static void main(String[] args) {
        Son son = new Son("Sibgam");

        son.company();
        son.car();
        son.doesNothing();
    }
}
