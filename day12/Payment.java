abstract class Bank {
    abstract void makepayment();
}
class Upipayment extends Bank{
    void makepayment() {
        System.out.println("Upi payment");
    }
}
class netbanking extends Bank{
    void makepayment() {
          System.out.println("net banking");

    }
}
class creditcard extends Bank{
    void makepayment() {
          System.out.println("creditcard payment");
    }
}
public class Payment{
    public static void main(String[]args){
        Bank b1=new Upipayment();
        Bank b2=new netbanking();
        Bank b3=new creditcard();
        b1.makepayment();
        b2.makepayment();
        b3.makepayment();

    }
}