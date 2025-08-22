//multiple Inheritance
interface Programming{
    void program();
}
class java implements Programming{
    public void program(){
        System.out.println("Java Programming");
    }
}
class cpp implements Programming{
    public void program(){
        System.out.println("CPP Programming");
    }
}
public class multipleInheritance {
    public static void main(String[] args) {
        Programming p1 = new java();
        Programming p2 = new cpp();
        p1.program();
        p2.program();
    }
}
