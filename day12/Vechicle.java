abstract class Motor{
    abstract void bus();
    
}
class busstart extends Motor{
    void bus(){
        System.out.println("Bus started");
    }
}
class busstop extends Motor{
    void bus(){
        System.out.println("bus stoped in a location");
    }
}
class busongoing extends Motor{
    void bus(){
        System.out.println("bus is on going here location");
    }
}
public class Vechicle {
    public static void main(String[]args){
        Motor v1= new busstart();
        Motor v2= new busstop();
        Motor v3= new busongoing();
        v1.bus();
        v2.bus();
        v3.bus();
    }
}



