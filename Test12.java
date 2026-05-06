class Payment{
    void pay(){
        System.out.println("Payment method");
    }
}
class UPI extends Payment{
    void pay(){
        System.out.println("Payment done using UPI");

    }
}
class CreditCard extends Payment{
    void pay(){
        System.out.println("Payment done using CreditCard");
    }
}
class DebitCard extends Payment{
    void pay(){
        System.out.println("Payment done using DebitCard");
    }
}
public class Test12 {
  public static void main(String[] args) {
    
    Payment p;

    p = new UPI();
    p.pay();

    p= new CreditCard();
    p.pay();

    p = new DebitCard();
    p.pay();
  }  
}
