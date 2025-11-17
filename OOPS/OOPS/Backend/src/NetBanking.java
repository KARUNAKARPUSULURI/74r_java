public class NetBanking extends Payment{
    @Override
    public void pay(){
        System.out.println("paid with netbanking");
    }
    public void isActive(){
        System.out.println("it is currently active");
    }
}
