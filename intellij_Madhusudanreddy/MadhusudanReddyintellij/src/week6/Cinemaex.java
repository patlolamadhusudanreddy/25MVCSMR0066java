package week6;
abstract class Edhocinema{
    abstract void avatartechnology();
}
class avatar extends Edhocinema{

    @Override
    void avatartechnology() {
        System.out.println("i know avatar technology");
    }
}
public class Cinemaex {
    public static void main(String[] args) {
        Edhocinema obj=new avatar();
        obj.avatartechnology();

    }
}
