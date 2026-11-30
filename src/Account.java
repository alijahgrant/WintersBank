import java.io.*;
import java.nio.file.Path;
import java.util.*;
/// class holds information about the user for verifications and account status
public class Account{
		private double checking = 0;
		private double savings = 0;
		private double total = checking + savings;
		private int accountNumber = 0;
		private String password;
		private String accountHolder;

// Used to retrieve accounts from history and create an account in the terminal
	public Account(int accountNumber, String password){
		try(Scanner scan = new Scanner(Path.of("History.txt"))) {
			boolean found = false;
			//iterates through history to find account information
			while (scan.hasNextLine() && !found) {
				String line = scan.nextLine().trim();
				if (line.isEmpty()) {
					continue;
				}
				Scanner lineScanner = new Scanner(line);
				int fileAccountNum = lineScanner.nextInt();
				String filePassword = lineScanner.next();
				// Uses data from the history to create account
				if (accountNumber == fileAccountNum && filePassword.equals(password)) {
					this.accountNumber = fileAccountNum;
					this.password = filePassword;
					this.accountHolder = lineScanner.next() + " " + lineScanner.next();
					this.checking = lineScanner.nextDouble();
					this.savings = lineScanner.nextDouble();
					found = true;
				}
				lineScanner.close();
			}
			if (!found) {
				throw new IllegalArgumentException("Invalid account number or password.");
			}
		}catch(IOException e){
			System.out.println("Error reading History.txt");
		}
	}
	//fix/remove these when finished so people don't add money infinite money to their accounts
	public void addChecking(double money){
		checking+= money;
	}
	public void subtractChecking(double money){
		if(checking-money< 0){
			throw new IllegalArgumentException("Not enough funds to Withdraw that much money.");
		}else {
			checking -= money;
		}
	}
	public void addSavings(double money){
		savings+= money;
	}
	public void subtractSavings(double money){
		savings-= money;
	}
	public String divide(double deposit, double percent){
		if(percent>99 || percent<1){
			return "Asset seperation failed please enter a valid percentage";
		}
		this.checking += deposit/percent;
		this.savings  += deposit/(1-percent);
		return "Asset seperation complete.";
	}
	private void setCheckings(double money){
		this.checking = money;
	}
	private void setSavings(double savings){
		this.savings = savings;
	}
	private void setAccountNumber(int an){
		accountNumber = an;
	}
	private void setPassword(String password){
		this.password = password;
	}
	private void setAccountHolder(String name){
		this.accountHolder = name;
	}
	public double getCheckings(){
		return checking;
	}
	public double getSavings(){
		return savings;
	}
	public double getTotal(){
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
