package loopStatements;

public class LoginAttempt {

public static void main(String[] args) {
		
		int attempts = 1;
		
		while (attempts <= 3) {
			System.out.println("Attempt " + attempts + ":Trying to login...");
			attempts++;
		}
		System.out.println("Account Locked!");

	}

}
