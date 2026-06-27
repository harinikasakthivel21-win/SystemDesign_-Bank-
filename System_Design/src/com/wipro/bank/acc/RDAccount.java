package com.wipro.bank.acc;

public class RDAccount extends Account {
	// parameterized constructor
	public RDAccount(int tenture, float principal) {
		super(tenture, principal);
		this.tenure=tenture;
		this.principal=principal;
	}

	public float calculateAmountDeposited() {
		return principal*tenure*12;
		
	}

	public float calculateInterest() {

	    int n = 12;
	    float r = rateOfInterest/100;

	    double amount = principal * Math.pow((1 + r / n), n * tenure);

	    return (float)(amount - principal);
	}
	public void setInterest(int age, String gender) {
		 super.setInterest(age, gender);

	}

	
}
