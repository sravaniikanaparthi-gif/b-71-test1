package com.javaintro;

public class Bank {
	int accountNumber; 
	String accountHolderName;
	double balance;
	String branch;
	String bankName;
	 
     void display() {
		System.out.println("account Number:" + accountNumber);
		System.out.println("account Holder Name:" + accountHolderName);
		System.out.println("balance:"+ balance);
		System.out.println("branch:"+ branch);
		System.out.println("bankName:"+ bankName);
		System.out.println();
     }
      public static void main(String[] args) {
    	  Bank user1 = new Bank();
    	  user1.accountNumber=100;
    	  user1.accountHolderName="sravani";
    	  user1.balance=10000;
    	  user1.branch="kkd";
    	  user1.bankName="SBI";
    	  Bank user2= new Bank();
    	  user2.accountNumber=101;
    	  user2.accountHolderName="ruchitha";
    	  user2.balance=20000;
    	  user2.branch="rjy";
    	  user2.bankName="CANARA";
    	  Bank user3 = new Bank();
    	  user3.accountNumber=102;
    	  user3.accountHolderName="mounika";
    	  user3.balance=30000;
    	  user3.branch="rcpm";
    	  user3.bankName="HDFC";
    	  Bank user4 = new Bank();
    	  user4.accountNumber=103;
    	  user4.accountHolderName="ganga";
    	  user4.balance=40000;
    	  user4.branch="mdp";
    	  user4.bankName="SBI";
    	  
  user1.display();
  user2.display();
  user3.display();
  user4.display();
    	  
    	  
      }
		

		


		
		
		// TODO Auto-generated method stub

	}

