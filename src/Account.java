
public class Account {
	
	public int accountNumber;
	public String custName;
	public String accType;
	public float accBal;
	public Account(int accountNumber, String custName, String accType, float accBal) {
		this.accountNumber = accountNumber;
		this.custName = custName;
		this.accType = accType;
		this.accBal = accBal;
	}
	public int getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}
	public String getCustName() {
		return custName;
	}
	public void setCustName(String custName) {
		this.custName = custName;
	}
	public String getAccType() {
		return accType;
	}
	public void setAccType(String accType) {
		this.accType = accType;
	}
	public float getAccBal() {
		return accBal;
	}
	public void setAccBal(float accBal) {
		this.accBal = accBal;
	}
	
	
	

}
