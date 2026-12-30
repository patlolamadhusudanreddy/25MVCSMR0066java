package week6;
abstract class rehan{
    abstract void engine();
}
class venkat extends rehan{

    @Override
    void engine() {
        System.out.println("i know how engine works");
    }
}
public class Abstractionex {
    public static void main(String[] args) {
        rehan obj= new venkat();
        obj.engine();

    }
}
/*
Abstraction 2 types
abstract class
interface


hiding implementation showing only essestial parts

Note:

if there is 1 abstract class or 1 interface
there should be atleast 1 class which implements it
 */