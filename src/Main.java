import java.util.Random;
import java.util.Scanner;

public class Main {
    private static final String COLOR_PURPLE = "\u001B[35m";
    private static final String COLOR_ORANGE = "\u001B[38;5;208m";
    private static final String COLOR_RESET = "\u001B[0m";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        printPlayerExplanation();

        boolean anotherRound = true;
        while (anotherRound) {
            int difficulty = chooseDifficulty(scanner);
            if (difficulty == -1) {
                break;
            }

            int codeLength = getCodeLength(difficulty);
            int maxAttempts = getMaxAttempts(difficulty);
            playGame(scanner, codeLength, maxAttempts);

            anotherRound = askForAnotherRound(scanner);
        }

        System.out.println("Danke fürs Spielen. Auf Wiedersehen!");
        scanner.close();
    }

    private static void printPlayerExplanation() {
        System.out.println("Willkommen beim Zahlen-Geheimcode-Spiel!");
        System.out.println();
        System.out.println("Ziel: Errate den zufälligen Geheimcode vor Ende der Versuche.");
        System.out.println("Ablauf: Wähle eine Schwierigkeitsstufe und gib danach Tipps ein.");
        System.out.println("Erlaubt sind ausschließlich die Ziffern 0 bis 9.");
        System.out.println("Jede Ziffer darf sowohl im Geheimcode als auch in deinem Tipp maximal zweimal vorkommen.");
        System.out.println("Eine führende Null ist erlaubt.");
        System.out.println();
        System.out.println("Farben:");
        System.out.println("  " + COLOR_PURPLE + "Lila" + COLOR_RESET
                + ": Richtige Ziffer an der richtigen Stelle.");
        System.out.println("  " + COLOR_ORANGE + "Orange" + COLOR_RESET
                + ": Richtige Ziffer an der falschen Stelle.");
        System.out.println("  Ohne Farbe: Die Ziffer ist nicht im Code enthalten oder wurde bereits berücksichtigt.");
        System.out.println("Jede Ziffer wird nur so oft farbig markiert, wie sie tatsächlich im Geheimcode enthalten ist.");
        System.out.println("X oder x beendet die aktuelle Runde ohne einen Versuch.");
        System.out.println();
        System.out.println("1 - Leicht: 4 Ziffern | 5 Versuche");
        System.out.println("2 - Mittel: 6 Ziffern | 7 Versuche");
        System.out.println("3 - Schwer: 8 Ziffern | 9 Versuche");
        System.out.println("Ungültige Eingaben werden nicht als Versuch gezählt.");
        System.out.println();
    }

    private static int chooseDifficulty(Scanner scanner) {
        while (true) {
            System.out.print("Wähle eine Schwierigkeitsstufe (1, 2 oder 3): ");
            if (!scanner.hasNextLine()) {
                return -1;
            }

            String selection = scanner.nextLine();
            if (selection.equals("1")) {
                return 1;
            }
            if (selection.equals("2")) {
                return 2;
            }
            if (selection.equals("3")) {
                return 3;
            }
            System.out.println("Ungültige Auswahl. Bitte gib genau 1, 2 oder 3 ein.");
        }
    }

    static int getCodeLength(int difficulty) {
        if (difficulty == 1) {
            return 4;
        }
        if (difficulty == 2) {
            return 6;
        }
        return 8;
    }

    static int getMaxAttempts(int difficulty) {
        if (difficulty == 1) {
            return 5;
        }
        if (difficulty == 2) {
            return 7;
        }
        return 9;
    }

    private static void playGame(Scanner scanner, int codeLength, int maxAttempts) {
        String secretCode = createSecretCode(codeLength);
        int currentAttempt = 0;
        boolean codeGuessed = false;
        String[] guessHistory = new String[maxAttempts];
        String[] feedbackHistory = new String[maxAttempts];

        while (currentAttempt < maxAttempts && !codeGuessed) {
            System.out.print("Dein Tipp (genau " + codeLength + " Ziffern von 0 bis 9): ");
            if (!scanner.hasNextLine()) {
                return;
            }

            String guess = scanner.nextLine();
            if (guess.equals("X") || guess.equals("x")) {
                System.out.println("Die aktuelle Runde wurde abgebrochen.");
                return;
            }
            if (hasMoreThanTwoEqualDigits(guess)) {
                System.out.println("Ungültige Eingabe! Jede Ziffer darf maximal zweimal vorkommen. Bitte versuche es erneut.");
                continue;
            }
            if (!isValidGuess(guess, codeLength)) {
                System.out.println("Ungültige Eingabe. Bitte gib genau " + codeLength
                        + " Ziffern von 0 bis 9 ohne Leerzeichen ein.");
                continue;
            }

            currentAttempt++;
            String feedback = createFeedback(secretCode, guess);
            guessHistory[currentAttempt - 1] = guess;
            feedbackHistory[currentAttempt - 1] = feedback;

            System.out.println("Versuch " + currentAttempt + " von " + maxAttempts
                    + " – Verbleibende Versuche: " + (maxAttempts - currentAttempt));
            printHistory(guessHistory, feedbackHistory, currentAttempt);

            if (countCorrectPositions(secretCode, guess) == codeLength) {
                codeGuessed = true;
            }
        }

        if (codeGuessed) {
            System.out.println("Glückwunsch! Du hast den Geheimcode " + COLOR_PURPLE
                    + secretCode + COLOR_RESET + " in " + currentAttempt + " Versuch(en) erraten.");
        } else {
            System.out.println("Leider verloren! Der richtige Geheimcode war " + COLOR_PURPLE
                    + secretCode + COLOR_RESET + ".");
        }
    }

    static String createSecretCode(int codeLength) {
        Random random = new Random();
        char[] code = new char[codeLength];
        int[] digitCount = new int[10];
        for (int position = 0; position < codeLength; position++) {
            int digit = random.nextInt(10);
            while (digitCount[digit] >= 2) {
                digit = random.nextInt(10);
            }
            digitCount[digit]++;
            code[position] = (char) ('0' + digit);
        }
        return new String(code);
    }

    private static boolean hasMoreThanTwoEqualDigits(String input) {
        int[] digitCount = new int[10];
        for (int position = 0; position < input.length(); position++) {
            char character = input.charAt(position);
            if (character >= '0' && character <= '9') {
                int digit = character - '0';
                digitCount[digit]++;
                if (digitCount[digit] > 2) {
                    return true;
                }
            }
        }
        return false;
    }

    static boolean isValidGuess(String guess, int codeLength) {
        if (guess.length() != codeLength) {
            return false;
        }

        for (int position = 0; position < codeLength; position++) {
            char character = guess.charAt(position);
            if (character < '0' || character > '9') {
                return false;
            }
        }
        return true;
    }

    static int countCorrectPositions(String secretCode, String guess) {
        int count = 0;
        for (int position = 0; position < secretCode.length(); position++) {
            if (secretCode.charAt(position) == guess.charAt(position)) {
                count++;
            }
        }
        return count;
    }

    static String createFeedback(String secretCode, String guess) {
        char[] feedback = new char[secretCode.length()];
        boolean[] usedSecretPosition = new boolean[secretCode.length()];
        for (int position = 0; position < secretCode.length(); position++) {
            feedback[position] = '-';
        }

        // Richtige Positionen zuerst markieren.
        for (int position = 0; position < secretCode.length(); position++) {
            if (secretCode.charAt(position) == guess.charAt(position)) {
                feedback[position] = 'P';
                usedSecretPosition[position] = true;
            }
        }

        // Übrige Ziffern nur für noch nicht verwendete Geheimcode-Stellen markieren.
        for (int guessPosition = 0; guessPosition < guess.length(); guessPosition++) {
            if (feedback[guessPosition] == 'P') {
                continue;
            }

            char digit = guess.charAt(guessPosition);
            for (int secretPosition = 0; secretPosition < secretCode.length(); secretPosition++) {
                if (!usedSecretPosition[secretPosition]
                        && secretCode.charAt(secretPosition) == digit) {
                    feedback[guessPosition] = 'O';
                    usedSecretPosition[secretPosition] = true;
                    break;
                }
            }
        }
        return new String(feedback);
    }

    private static void printColoredFeedback(String feedback, String guess) {
        for (int position = 0; position < feedback.length(); position++) {
            char digit = guess.charAt(position);
            if (feedback.charAt(position) == 'P') {
                System.out.print(COLOR_PURPLE + digit + COLOR_RESET);
            } else if (feedback.charAt(position) == 'O') {
                System.out.print(COLOR_ORANGE + digit + COLOR_RESET);
            } else {
                System.out.print(digit);
            }
        }
        System.out.println();
    }

    private static void printHistory(String[] guessHistory, String[] feedbackHistory, int attemptCount) {
        if (attemptCount == 0) {
            return;
        }

        System.out.println("Versuchshistorie:");
        for (int index = 0; index < attemptCount; index++) {
            System.out.print((index + 1) + ": ");
            printColoredFeedback(feedbackHistory[index], guessHistory[index]);
        }
    }

    private static boolean askForAnotherRound(Scanner scanner) {
        while (true) {
            System.out.print("Möchtest du noch eine Runde spielen? (J/N) ");
            if (!scanner.hasNextLine()) {
                return false;
            }

            String answer = scanner.nextLine();
            if (answer.equals("J") || answer.equals("j")) {
                return true;
            }
            if (answer.equals("N") || answer.equals("n")) {
                return false;
            }
            System.out.println("Ungültige Eingabe. Bitte antworte mit J oder N.");
        }
    }
}
