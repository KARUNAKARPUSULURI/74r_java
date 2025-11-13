class Student {
    private String name;
    private int age;
    private String gender;
    Student(String name, int age, String gender){
        this.name = name;
        this.age = age;
        this.gender = gender;
    }
    //getters -> accessors
    public String getName(){
        return this.name;
    }
    public int getAge(){
        return this.age;
    }
    public String getGender(){
        return this.gender;
    }
    //setters -> modifiers
    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public void setGender(String gender){
        this.gender = gender;
    }
}
