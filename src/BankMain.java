
public class BankMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		SavingAccount so =new SavingAccount(102,"Mayuri", "Saving", 1000, 7.5f);
		System.out.println("AccountNumber : "+so.getAccountNumber());
		System.out.println("Customer Name : "+so.getCustName());
		System.out.println("AccountType : "+so.getAccType());
		System.out.println("Account Balance : "+so.getAccBal());
		System.out.println("Interst Rate : "+so.getInterestRate());
		
		
		CurrentAccount co =new CurrentAccount(100, "Ampl", "Current", 2000, "TeaStall");
		System.out.println("AccountNumber : "+co.getAccountNumber());
		System.out.println("Customer Name : "+co.getCustName());
		System.out.println("AccountType : "+co.getAccType());
		System.out.println("Account Balance : "+co.getAccBal());
		System.out.println("ShopName : "+co.getShopName());
		

	}

}
