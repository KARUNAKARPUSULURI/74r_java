public class UPI extends Payment{
    @Override
    public void pay(){
        System.out.println("paid with UPI");
    }

    public void upiLink(){
        System.out.println("linked to upi");
    }
}
