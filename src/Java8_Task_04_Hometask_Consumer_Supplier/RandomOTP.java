package Java8_Task_04_Hometask_Consumer_Supplier;

import java.util.Random;
import java.util.function.Supplier;

public class RandomOTP {
	class OTPSupplier {
		private static final int OTP_LENGTH = 6; 
		private static final Random RANDOM = new Random();

		public static Supplier<String> randomOTPSupplier = () -> {
			StringBuilder otp = new StringBuilder(OTP_LENGTH);
			for (int i = 0; i < OTP_LENGTH; i++) {
				otp.append(RANDOM.nextInt(10)); 
			}
			return otp.toString();
		};

		public static void main(String[] args) {
			
			for (int i = 0; i < 5; i++) {
				String randomOTP = randomOTPSupplier.get();
				System.out.println("Generated OTP: " + randomOTP);
			}
		}
	}

}
