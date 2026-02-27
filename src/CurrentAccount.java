
public class CurrentAccount extends Account {
	
	public String ShopName;

	public CurrentAccount(int accountNumber, String custName, String accType, float accBal, String shopName) {
		super(accountNumber, custName, accType, accBal);
		ShopName = shopName;
	}

	public String getShopName() {
		return ShopName;
	}

	public void setShopName(String shopName) {
		ShopName = shopName;
	}
	
	

}
