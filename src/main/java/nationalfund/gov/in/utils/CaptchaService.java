package nationalfund.gov.in.utils;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component
public class CaptchaService {

	
	private final Random random = new Random();

	public Captcha generateCaptcha() {
		int num1 = random.nextInt(10) + 1;
		int num2 = random.nextInt(10) + 1;
		String question;
		int answer;

		int operation = random.nextInt(3);

		switch (operation) {
		case 0: // Addition
			question = num1 + " + " + num2;
			answer = num1 + num2;
			break;
		case 1: // Multiplication
			question = num1 + " x " + num2;
			answer = num1 * num2;
			break;
		case 2: // Division

			num1 = num1 * num2;
			question = num1 + " / " + num2;
			answer = num1 / num2;
			break;
		default:
			throw new IllegalStateException("Unexpected operation: " + operation);
		}

		return new Captcha(question, answer);
	}

    public boolean validateCaptcha(int providedAnswer, int correctAnswer) {
        return providedAnswer == correctAnswer;
    }

    public static class Captcha {
        private String question;
        private int answer;

        public Captcha(String question, int answer) {
            this.question = question;
            this.answer = answer;
        }

        public String getQuestion() {
            return question;
        }

        public int getAnswer() {
            return answer;
        }
    }
	
	
}
