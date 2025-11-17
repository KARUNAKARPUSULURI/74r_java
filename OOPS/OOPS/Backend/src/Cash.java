public class Cash extends Payment{
    @Override
    public void pay(){
        System.out.println("paid with cash");
    }
    public void notes(){
        System.out.println("need to give only 100's");
    }
}
