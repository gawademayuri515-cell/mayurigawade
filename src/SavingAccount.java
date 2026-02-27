
public class SavingAccount extends Account {
	
	public float InterestRate;

	public SavingAccount(int accountNumber, String custName, String accType, float accBal, float interestRate) {
		super(accountNumber, custName, accType, accBal);
		InterestRate = interestRate;
	}

	public float getInterestRate() {
		return InterestRate;
	}

	public void setInterestRate(float interestRate) {
		InterestRate = interestRate;
	}
	
	

	
	}


