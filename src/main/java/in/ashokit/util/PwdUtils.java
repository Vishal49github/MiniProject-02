package in.ashokit.util;

import java.security.SecureRandom;
import org.springframework.stereotype.Component;

@Component
public class PwdUtils {
	
	private PwdUtils() {
		
	}

    private static final String[] charCategories = new String[] {
            "abcdefghijklmnopqrstuvwxyz",
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ",
            "0123456789"
    };

    public static String generatePwd(int length) {
        StringBuilder password = new StringBuilder(length);
        SecureRandom secureRandom = new SecureRandom(); // ✅ SecureRandom instead of Random

        for (int i = 0; i < length; i++) {
            String charCategory = charCategories[secureRandom.nextInt(charCategories.length)];
            int position = secureRandom.nextInt(charCategory.length());
            password.append(charCategory.charAt(position));
        }

        return password.toString();
    }
}
