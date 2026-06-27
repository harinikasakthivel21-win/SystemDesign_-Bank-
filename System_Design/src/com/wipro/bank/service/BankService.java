package com.wipro.bank.service;

import com.wipro.bank.acc.RDAccount;
import com.wipro.bank.exception.BankValidationException;

public class BankService {
	 public void calculate(float principal, int tenure, int age, String gender) throws BankValidationException {

	        boolean result = validateData(principal, tenure, age, gender);

	        if (result) {

	            RDAccount rd = new RDAccount(tenure, principal);

	            rd.setInterest(age, gender);

	            System.out.println("Rate of Interest : " + rd.getRateOfInterest());

	            System.out.println("Interest : " + rd.calculateInterest());

	            System.out.println("Amount Deposited : " + rd.calculateAmountDeposited());

	            System.out.println("Maturity Amount : " + rd.calculateMaturityAmount());

	        } else {
	            System.out.println("Invalid Input");
	        }
	    }
	public boolean validateData	(float principal, int tenure, int age, String gender) 
			throws BankValidationException {
		
		try {
			if(principal>=500 && (tenure==5 || tenure==10) && (age<100 &&age>1)
					&&(gender.equalsIgnoreCase("male")||gender.equalsIgnoreCase("female"))) {
				return true;
			}
			else {
                throw new IllegalArgumentException("Input variables failed rule validation.");
            }
			
		}
		catch( IllegalArgumentException e) {
			throw new BankValidationException();
			
		}
	}
}
