package data_access;

import java.util.Random;
import use_case.SecretCodeGenerator.SecretCodeGenerator;

/**
 * Generates random five-digit codes for candle game to use.
 */

public class RandomSecretCodeGen implements SecretCodeGenerator {
  private static final String DIGITS = "0123456789";
  private static final int CODE_LENGTH = 5;
  private static final Random RANDOM = new Random();

  /**
   * Generates a random five digit secret code.
   *
   * @return a randomly generated five-digit code.
   */

  @Override
  public String generate() {
    StringBuilder secretCode = new StringBuilder();

    for (int i = 0; i < CODE_LENGTH; i++) {

      // pick a random position in digits
      int index = RANDOM.nextInt(DIGITS.length());
      // add Character one by one in end of the secretCode
      secretCode.append(DIGITS.charAt(index));
    }

    return secretCode.toString();
  }
}
