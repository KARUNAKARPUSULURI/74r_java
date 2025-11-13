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