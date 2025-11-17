public class App {
    public void add(int a, int b){
        System.out.println(a + b);
    }

    public void add(String a, int b){
        System.out.println(a + b);
    }

    public void add(boolean a, String b){
        System.out.println(a + b);
    }
    public static void main(String[] args) throws Exception {
        App app = new App();
        app.add(10, 20);

        //smaller to bigger -> implicit -> byte b = 10; byte c  = 20; 
        // Payment pay1 = new UPI();
        // pay1.pay();
        // UPI upi = (UPI) pay1;
        // upi.upiLink();
        // Payment pay2 = new Cash();
        // pay2.pay();
        // Cash notes = (Cash) pay2;
        // notes.notes();
        // Payment pay3 = new NetBanking();
        // pay3.pay();
        // NetBanking nb = (NetBanking) pay3;
        // nb.isActive();
        // Payment pay;
        // pay = new UPI();
        // pay.pay();
        // pay = new NetBanking();
        // pay.pay();
        // pay = new Cash();
        // pay.pay();

        //downcasting
        // UPI upi = (UPI) pay;
        // upi.upiLink();
        // NetBanking nb = (NetBanking) pay;
        // nb.isActive();
        // Cash cash = (Cash) pay;
        // cash.notes();


        // UPI upi = new UPI();
        // upi.pay();
        // upi.upiLink();
        // NetBanking netBanking = new NetBanking();
        // netBanking.isActive();
        // netBanking.pay();
        // Cash cash = new Cash();
        // cash.pay();
        // cash.notes();






        // Encapsulation en = new Encapsulation("john", 30, "male");
        // System.out.println(en.name());
        // System.out.println(en.age());
        // System.out.println(en.gender());        

        // Student stu = new Student("john", 30, "male");
        // System.out.println(stu.getName());
        // System.out.println(stu.getAge());
        // System.out.println(stu.getGender());
        // System.out.println("Hello, World!");
    }
}
