//single inheritance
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
public class singleInheritance {
    public static void main(String[] args) {
        Java j =new Java();
        j.program();
        j.java();
    }
}
