class Demo{
	String name;
	int age;
	static int num;
	Demo(int x){
		String[] nums = {"", "", ""};
		main(nums);
		System.out.println(3);
	}
	Demo(){
		this(10);
		System.out.println(1 + " " + this.name);
	}
	Demo(String name, int age, int num){
		this();
		this.name = name;
		this.age = age;
		Demo.num = num;
		System.out.println(2 + " " + this.num);
	}
	public static void main(String[] args){
		Demo d = new Demo("john", 20, 20);
	}
}