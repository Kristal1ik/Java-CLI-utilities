public class Main {
    public static void main(String[] args) {
        boolean isSignChange = false, isBaseWaiting = false, isNumberWaiting = false;
        int baseFrom = 0, baseTo = 0, maxSystem = 36, baseForSignChanging = 10;
        String curNumber = "", convertedNumber = "";
        for (String arg : args) {
            switch (arg) {
                case "-s" -> {
                    isSignChange = true;
                }
                case "-b" -> {
                    isBaseWaiting = true;
                    continue;
                }
                case "-i" -> {
                    isNumberWaiting = true;
                    continue;
                }
                default -> {
                    ;
                }
            }
            if (isBaseWaiting) {
                if (baseFrom == 0) {
                    baseFrom = Integer.parseInt(arg);
                } else {
                    baseTo = Integer.parseInt(arg);
                }
                isBaseWaiting = false;
            }
            if (isNumberWaiting) {
                curNumber = arg;
                isNumberWaiting = false;
            }
        }

        if (isSignChange)
            if (!curNumber.equals("") && baseTo == baseForSignChanging) {
                int numberSignChanging;

                System.out.printf("The number before the sign changing: %s\n", curNumber);
                numberSignChanging = signBitsChanger(curNumber);
                System.out.printf("The number after the sign changing: %s\n", numberSignChanging);
            } else {
                System.out.println("Cannot change the sign!");
            }
        if ((baseFrom > 1 && baseFrom <= maxSystem) && (baseTo > 1 && baseTo <= maxSystem) && !curNumber.equals("") && isSatisfies(baseFrom, curNumber)) {
            {
                convertedNumber = numberConverterFrom10(baseFrom, baseTo, curNumber);
                System.out.println("The converted number is: " + convertedNumber);
            }
        } else {
            System.out.println("Wrong input!");
        }
    }

    public static int signBitsChanger(String number) {
        int numberInt = Integer.parseInt(number);
        int invertedNumber = ~numberInt;
        return invertedNumber + 1;
    }

    public static int numberConverterTo10Whole(int baseFrom, String number) {
        int pow = number.length() - 1;
        int convertedNumber = 0;

        for (int i = 0; i < number.length(); i++) {
            char curLetter = number.charAt(i);

            int curDigit = digitDeterminant(curLetter);

            convertedNumber += curDigit * Math.pow(baseFrom, pow);
            pow--;
        }
        return convertedNumber;
    }

    public static double numberConverterTo10Decimal(int baseFrom, String number) {
        int pow = -1;
        double convertedNumber = 0;

        for (int i = 0; i < number.length(); i++) {
            char curLetter = number.charAt(i);

            int curDigit = digitDeterminant(curLetter);
            if (curDigit != -1) {
                convertedNumber += curDigit * Math.pow(baseFrom, pow);
                pow--;
            } else {
                return -1;
            }
        }
        return convertedNumber;
    }

    public static int digitDeterminant(char curLetter) {
        char digitZero = '0', letterA = 'A';
        if (curLetter >= '0' && curLetter <= '9') {
            return curLetter - digitZero;
        }
        if (curLetter >= 'A' && curLetter <= 'Z') {
            return (curLetter - letterA) + 10;
        }
        return -1;
    }

    public static double numberConverterTo10(int baseFrom, String number) {
        double convertedNumber;
        boolean isNegative;
        String wholePart, decimalPart;

        String[] numberSplit = number.split("\\.");

        wholePart = numberSplit[0];
        decimalPart = numberSplit.length == 2 ? numberSplit[1] : "";

        isNegative = negativeChecker(wholePart);
        wholePart = (isNegative) ? wholePart.substring(1) : wholePart;

        convertedNumber = numberConverterTo10Whole(baseFrom, wholePart) + numberConverterTo10Decimal(baseFrom, decimalPart);
        return convertedNumber;
    }

    public static boolean negativeChecker(String WholePart) {
        return WholePart.charAt(0) == '-';
    }

    public static String numberConverterFrom10(int baseFrom, int baseTo, String number) {
        boolean isNegative = negativeChecker(number);
        String WholePart, decimalPart;

        String[] numberSplit = number.split("\\.");

        WholePart = numberSplit[0];
        decimalPart = numberSplit.length == 2 ? numberSplit[1] : "";

        WholePart = (isNegative) ? WholePart.substring(1) : WholePart;

        double decimalValue = numberConverterTo10(baseFrom, WholePart + (decimalPart.isEmpty() ? "" : "." + decimalPart));

        int wholePartInt = (int) decimalValue;
        double fractionalPart = decimalValue - wholePartInt;

        String convertedWhole = numberConverterFrom10Whole(baseTo, Integer.toString(Math.abs(wholePartInt)));
        String convertedDecimal = numberConverterFrom10Decimal(baseTo, fractionalPart);

        String result = (isNegative ? "-" : "") + convertedWhole;
        if (!convertedDecimal.isEmpty()) {
            result += "." + convertedDecimal;
        }
        return result;
    }


    public static char charDeterminant(int curDigit) {
        char digitZero = '0', letterA = 'A';

        if (curDigit >= 10) {
            return (char) (letterA + (curDigit - 10));
        }
        return (char) (digitZero + curDigit);
    }

    public static String numberConverterFrom10Whole(int baseTo, String number) {
        int numberInt = Integer.parseInt(number), curDigit;
        StringBuilder convertedNumber = new StringBuilder();

        if (numberInt == 0) {
            return "0";
        }

        while (numberInt != 0) {
            curDigit = numberInt % baseTo;
            convertedNumber.append(charDeterminant(curDigit));
            numberInt /= baseTo;
        }
        return convertedNumber.reverse().toString();
    }


    public static String numberConverterFrom10Decimal(int baseTo, double number) {
        int decimalPlaces = 6, curDecimalPlace = 0;
        StringBuilder convertedNumber = new StringBuilder();
        double decimalPart = number;

        while (curDecimalPlace < decimalPlaces && decimalPart > 0) {
            decimalPart *= baseTo;
            int curDigit = (int) decimalPart;
            convertedNumber.append(charDeterminant(curDigit));
            decimalPart -= curDigit;
            curDecimalPlace++;
        }

        return convertedNumber.toString();
    }

    public static boolean isSatisfies(int baseFrom, String number) {
        for (int i = 0; i < number.length(); i++) {
            char item = number.charAt(i);
            int itemCode = digitDeterminant(item);
            if (itemCode >= baseFrom) {
                return false;
            }
        }
        return true;
    }
}



/*

-------------------------------------------------------------------------
Tests                                                        | Result
-------------------------------------------------------------------------
-b 10 -b 7 -i 0 (0 в качестве числа)                         | The converted number is: 0
-b 10 -b 7 (нет числа)                                       | Wrong input!
-b 10 -i 7 (нет второй системы счисления)                    | Wrong input!
-b 10 -i B -b 2 (число не соответствует системе счисления)   | Wrong input!
-b 10 -i 7 -b 7 -s (нельзя поменять знак)                    | Cannot change the sign!\n The converted number is: 10
-b 7 -i 7 -b 10 -s (можно поменять знак)                     | The number before the sign changing: 7\n The number after the sign changing: -7\n The converted number is: 7
-b 10 -i -7 -b 7 (конвертация отриц числа)                   | The converted number is: -10
-b 10 -b 7 -i 7.7 (десятичное число)                         | The converted number is: 10.462046

*/

