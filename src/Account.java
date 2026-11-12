import java.util.*;
import java.io.*;
/// class is used for as a bank account making holding money
public class Account{
		private int checking = 0;
		private int savings = 0;
		private int total = checking + savings;
		private int accountNumber = 0;
		private String password = "";
		private String accountHolder = "";
		private Scanner scan = new Scanner(System.in);

	public Account(Scanner scan, int accountNumber){



	}
	private void getFile(Scanner scan){
			try{
				scan = new Scanner(new File("History.txt"));
		}catch (FileNotFoundException fnfe){
			System.out.println("No file.");
			//figure out how to create file.
		}
	}
	private void setCheckings(int money){
		this.checking = money;


	}
	private void setSavings(int savings){
		savings = savings;
	}
	private void setAccountNumber(int an){
		accountNumber = an;
	}
	private void setPassword(String password){
		password = password;
	}
	private void setAccountHolder(){

	}
	public int getCheckings(){
		return checking;
	}
	public int getSavings(){
		int savings = this.savings;
		return savings;
	}
	public int getTotal(){
		int total = this.total;
		return total;
	}
	public int getAccountNumber(){
		return accountNumber;
	}
	private String getPassword(){
		return password;
	}
	public String getAccountHolder(){
		return accountHolder;
	}
}
