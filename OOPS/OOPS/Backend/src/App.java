public class App {
    public static void main(String[] args) throws Exception {
        // Encapsulation en = new Encapsulation("john", 30, "male");
        // System.out.println(en.name());
        // System.out.println(en.age());
        // System.out.println(en.gender());        

        Student stu = new Student("john", 30, "male");
        System.out.println(stu.getName());
        System.out.println(stu.getAge());
        System.out.println(stu.getGender());
        // System.out.println("Hello, World!");
    }
}
