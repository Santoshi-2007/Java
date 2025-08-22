//hierarchical Inheritance
class Programming{
    void program(){
        System.out.print("Programming Language name:");
    }
}
class Java extends Programming{
    void java(){
        System.out.println(" Java Programming");
    }
}
class CPP extends Programming{
    void cpp(){
        System.out.println(" C++ Programming");
    }
}
public class hierarchicalInheritance {
    public static void main(String[] args) {
        Java j = new Java();
        CPP c = new CPP();
        j.program();
        j.java();
        c.program();
        c.cpp();
    }
    
}
