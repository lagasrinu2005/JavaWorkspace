package com.javaintro;






public class Bank{
    static int accountno;
    String name;
    int balance;
    {
        accountno++;
    }
    void details(String n,int b){
        name=n;
        balance=b;
    }
    void display(){
        System.out.println("account number:" +accountno);
        System.out.println("name:"+name);
        System.out.println("balance:"+balance);

    }
    public static void main(String[] args ){
        Bank b=new Bank();
        b.name="ravi";
        b.balance=2000;
        b.display();
        Bank b1=new Bank();
        b1.name="harsha";
        b1.balance=3000;
        b1.display();
        Bank b2=new Bank();
        b2.name="srinu";
        b2.balance=3000;
        b2.display();
    }
}



