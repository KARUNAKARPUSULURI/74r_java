Encapsulation:- 
----------------

encapsulation -> private, getters -> accessors /setters -> modifiers -> methods
POJO -> PLAIN OLD JAVA OBJECT & JAVA BEAN 
->
//records
class Encapsulation implements Serializable{
    private int balance; //1000
    private int accountNumber;
    Encapsulation(int bal, int ac){
        this.balanace = bal;
        this.accountNumber = ac;
    }
    //getters -> accessors
    public int getBalance(){
        return balance;
    }
    public int getAccountNumber(){
        return accountNumber;
    }
    //setters -> modifiers
    public int setBalance(int amount){
        if(amount > 0){
            this.balance = this.balance + amount;
        }else{
            this.balance;
        }
    }
}

class Main{
    public static void main(String[] args){
        Encapsulation john = new Encapsulation(1000, 123454321);
        Encapsulation joseph = new Encapsulation(4000, 1239871239871);
        Encapsulation abhi = new Encapsulation(1230, 123123123);
        en.setBalance(5000);
        en.setBalance(-1000);
    }
}

--------------------------------------------------
Polymorphism :- 
----------------
What is polymorphism? 
poly -> many
morphism -> forms

-> many forms ->
A -> public void add(int a, int b){a + b}
void add(int a, int b){a + b}
B is a A{
    //inherited method -> add -> override -> runtime polymorphism
        
    public void mul(int a, int b){a * b};

}
B.add(4,5);

public private> protected > default > 

how to achieve polymorphism? 
types of polymorphism :- 
compile time polymorphism or static polymorphism -> overloading
runtime polymorphism or dynamic polymorphism -> overriding
Dynamic method dispatch(DMD) -> 
Upcasting