package week6;
abstract class vijayshankar{
    abstract void helicoptershot();
    void drive(){
        System.out.println("i know drive" );
    }

}
class dhoni extends vijayshankar{

    @Override
    void helicoptershot() {
        System.out.println("i know helicopter shot");
    }
}

public class Cricketex {
    public static void main(String[] args) {
        vijayshankar obj=new dhoni();
        obj.helicoptershot();
        obj.drive();


    }
}
