package com.wipro.bank.acc;

import com.wipro.bank.exception.BankValidationException;
import com.wipro.bank.service.BankService;
import java.util.Scanner;
abstract class Account_A {
    int tenure;
    float principal;
    float rateOfInterest;
    
    public Account_A(int tenure, float principal) {
    	this.tenure=tenure;
    	this.principal=principal;
    }

    abstract void acc();
    public abstract float calculateInterest();
    public abstract float calculateAmountDeposited();
}

public class Account extends Account_A {

    public Account(int tenure, float principal) {
		super(tenure, principal);
		
	}

	void acc() {
        System.out.println("Account details:");
        
    }

    public void setInterest(int age, String gender) {

        if (age < 60 && gender.equalsIgnoreCase("male")) {
            this.rateOfInterest=9.8f;
        } 
        else if (age >= 60 && gender.equalsIgnoreCase("male")) {
        	this.rateOfInterest=10.5f;
        } 
        else if (age < 58 && gender.equalsIgnoreCase("female")) {
        	this.rateOfInterest=10.2f;
        } 
        else if (age >= 58 && gender.equalsIgnoreCase("female")) {
        	this.rateOfInterest=10.8f;
        }
    }
    
    public  float calculateInterest() {
		return ((principal*rateOfInterest*tenure)/100);
	}
    public  float calculateAmountDeposited() {
		return principal;
	}
    public float calculateMaturityAmount() {
    	
    	return calculateAmountDeposited()+calculateInterest();
    }
    public float getRateOfInterest() {
        return rateOfInterest;
    }

    public static void main(String[] args) throws BankValidationException {
      
       Scanner sc = new Scanner(System.in);

       System.out.println("Enter Tenure (5 or 10 years):");
       int tenure = sc.nextInt();

       System.out.println("Enter Principal Amount:");
       float principal = sc.nextFloat();

       System.out.println("Enter Age:");
       int age = sc.nextInt();

       System.out.println("Enter Gender (Male/Female):");
       String gender = sc.next();

       BankService bs = new BankService();

       bs.calculate(principal, tenure, age, gender);


    }
}



