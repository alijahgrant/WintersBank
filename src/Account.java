import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Account {
	private double checking = 0;
	private double savings = 0;
	private int accountNumber;
	private String password;
	private String accountHolder;

	private static final String HISTORY_FILE = "History.txt";

	// Constructor for creating a NEW account
	public Account(String accountHolder, String password) {
		this.accountHolder = accountHolder;
		this.password = password;
		this.accountNumber = generateNextAccountNumber();
		saveToHistory(); // Immediately save the new account to History.txt
		System.out.println("Account created! Your new Account Number is: " + this.accountNumber);
	}

	// Constructor for LOGGING IN to an existing account
	public Account(int accountNumber, String password) {
		boolean found = false;
		try (Scanner scan = new Scanner(Path.of(HISTORY_FILE))) {
			while (scan.hasNextLine() && !found) {
				String line = scan.nextLine().trim();
				if (line.isEmpty()) {
					continue;
				}
				try (Scanner lineScanner = new Scanner(line)) {
					int fileAccountNum = lineScanner.nextInt();
					String filePassword = lineScanner.next();

					if (accountNumber == fileAccountNum && filePassword.equals(password)) {
						this.accountNumber = fileAccountNum;
						this.password = filePassword;
						this.accountHolder = lineScanner.next() + " " + lineScanner.next();
						this.checking = lineScanner.nextDouble();
						this.savings = lineScanner.nextDouble();
						found = true;
					}
				}
			}
		} catch (IOException e) {
			System.out.println("Error reading " + HISTORY_FILE);
		}

		if (!found) {
			throw new IllegalArgumentException("Invalid account number or password.");
		}
	}

	private int generateNextAccountNumber() {
		int lastAccountNum = 1000; // Default starting number if file is empty/missing
		Path path = Path.of(HISTORY_FILE);

		if (!Files.exists(path)) {
			return lastAccountNum + 1;
		}

		try (Scanner scan = new Scanner(path)) {
			String lastLine = "";
			while (scan.hasNextLine()) {
				String line = scan.nextLine().trim();
				if (!line.isEmpty()) {
					lastLine = line;
				}
			}
			if (!lastLine.isEmpty()) {
				try (Scanner lineScanner = new Scanner(lastLine)) {
					if (lineScanner.hasNextInt()) {
						lastAccountNum = lineScanner.nextInt();
					}
				}
			}
		} catch (IOException e) {
			System.out.println("Error reading " + HISTORY_FILE);
		}
		return lastAccountNum + 1;
	}

	// Updates this account's record in History.txt (or appends it if new)
	public void saveToHistory() {
		Path path = Path.of(HISTORY_FILE);
		List<String> lines = new ArrayList<>();
		boolean updated = false;
		String formattedRecord = String.format("%d %s %s %.2f %.2f",
				accountNumber, password, accountHolder, checking, savings);

		try {
			if (Files.exists(path)) {
				lines = Files.readAllLines(path);
			}
			for (int i = 0; i < lines.size(); i++) {
				String line = lines.get(i).trim();
				if (!line.isEmpty() && line.startsWith(accountNumber + " ")) {
					lines.set(i, formattedRecord);
					updated = true;
					break;
				}
			}
			if (!updated) {
				lines.add(formattedRecord);
			}
			Files.write(path, lines);
		} catch (IOException e) {
			System.out.println("Error saving to " + HISTORY_FILE);
		}
	}

	public void depositChecking(double money) {
		if (money <= 0) {
			throw new IllegalArgumentException("Deposit amount must be positive.");
		}
		checking += money;
		saveToHistory();
	}

	public void withdrawChecking(double money) {
		if (money <= 0) {
			throw new IllegalArgumentException("Withdrawal amount must be positive.");
		}
		if (checking - money < 0) {
			throw new IllegalArgumentException("Not enough funds in checking.");
		}
		checking -= money;
		saveToHistory();
	}

	public void depositSavings(double money) {
		if (money <= 0) {
			throw new IllegalArgumentException("Deposit amount must be positive.");
		}
		savings += money;
		saveToHistory();
	}

	public void withdrawSavings(double money) {
		if (money <= 0) {
			throw new IllegalArgumentException("Withdrawal amount must be positive.");
		}
		if (savings - money < 0) {
			throw new IllegalArgumentException("Not enough funds in savings.");
		}
		savings -= money;
		saveToHistory();
	}

	// Expects percent as a decimal between 0.01 and 0.99 (e.g., 0.50 for 50%)
	public String divide(double deposit, double percent) {
		if (deposit <= 0) {
			return "Deposit amount must be positive.";
		}
		if (percent > 0.99 || percent < 0.01) {
			return "Asset separation failed: please enter a valid percentage (1-99%).";
		}
		this.checking += deposit * percent;
		this.savings += deposit * (1.0 - percent);
		saveToHistory();
		return "Asset separation complete.";
	}

	public double getCheckings() {
		return checking;
	}

	public double getSavings() {
		return savings;
	}

	public double getTotal() {
		return checking + savings;
	}

	public int getAccountNumber() {
		return accountNumber;
	}

	public String getAccountHolder() {
		return accountHolder;
	}
}
