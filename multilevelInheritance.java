//multilevel Inheritance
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
class Code extends Java{
    void code(){
        System.out.println("In java file name and class name should be same");
    }
}
public class multilevelInheritance {
    public static void main(String[] args) {
        Code c =new Code();
        c.program();
        c.java();
        c.code();
    }
    
}
