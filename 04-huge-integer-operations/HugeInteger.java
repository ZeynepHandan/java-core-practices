import java.util.Scanner;

public class HugeInteger {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Bir sayı ifadesi giriniz:");
        String str = input.nextLine();
        HugeInteger number = new HugeInteger();
        number.parse(str);

        System.out.println("İkinci bir sayı ifadesi giriniz:");
        String str1 = input.nextLine();
        HugeInteger number1 = new HugeInteger();
        number1.parse(str1);

        System.out.println("Girilen sayı:" + number.toString());
        System.out.println("Girilen sayı:" + number1.toString());
        System.out.println("Sayı sıfır mı?" + number.isZero());
        System.out.println("Sayı sıfır mı?" + number1.isZero());
        System.out.println("İki sayının toplamı:" + number.add(number1));
        System.out.println("İki sayının farkı:" + number.subtract(number1));
        System.out.println("İki sayı eşit mi?" + number.isEqualTo(number1));

    }

    int[] array = new int[40];

    public void parse(String string) {
        if (string.length() > 40) {
            throw new IllegalArgumentException("Sayı en fazla 40 basamak olabilir");
        }
        for (int i = 0; i < string.length(); i++) {
            int array_index = 40 - string.length() + i;
            array[array_index] = string.charAt(i) - '0';
        }
    }

    public HugeInteger add(HugeInteger A) {
        HugeInteger result = new HugeInteger();
        int carry = 0;
        for (int i = array.length - 1; i >= 0; i--) {
            int sum = (this.array[i] + A.array[i] + carry);
            result.array[i] = sum % 10;
            carry = sum / 10;
        }
        if (carry > 0) {
            System.out.println("Taşma oluştu!"); // ya da overflow handling
        }
        return result;
    }

    public HugeInteger subtract(HugeInteger A) {
        HugeInteger result = new HugeInteger();
        int borrow = 0;
        for (int i = array.length - 1; i >= 0; i--) {
            int temp = this.array[i] - A.array[i] - borrow;
            if (temp < 0) {
                temp += 10;
                borrow = 1;
                result.array[i] = temp;
            } else {
                result.array[i] = temp;
                borrow = 0;
            }
        }
        return result;
    }

    // Override
    public String toString() {
        String s = "";
        boolean value = false;
        for (int i = 0; i < array.length; i++) {
            if (value == false && array[i] != 0) {
                value = true;
            }
            if (value) {
                s = s + array[i];
            }
        }
        if (s.length() == 0) {
            return "0";
        } else {
            return s;
        }
    }

    public boolean isEqualTo(HugeInteger A) {
        for (int i = 0; i < array.length; i++) {
            if (this.array[i] != A.array[i]) {
                return false;
            }
        }
        return true;
    }

    public boolean isNotEqualTo(HugeInteger A) {
        for (int i = 0; i < array.length; i++) {
            if (this.array[i] != A.array[i]) {
                return true;
            }
        }
        return false;
    }

    public int getDigitCount() {
        int i = 0;
        while (i < array.length && array[i] == 0) {
            i++;
        }
        return array.length - i;
    }

    public boolean isGreaterThan(HugeInteger A) {
        if (this.getDigitCount() > A.getDigitCount()) {
            return true;
        }
        if (this.getDigitCount() < A.getDigitCount()) {
            return false;
        } else {
            int startThis = array.length - getDigitCount();
            int startA = A.array.length - A.getDigitCount();
            for (int i = 0; i < this.getDigitCount(); i++) {
                int valThis = array[startThis + i];
                int valA = A.array[startA + i];
                if (valThis > valA) {
                    return true;
                }
                if (valThis < valA) {
                    return false;
                }
            }
        }
        return false;
    }

    public boolean isLessThan(HugeInteger A) {
        if (this.getDigitCount() > A.getDigitCount()) {
            return false;
        }
        if (this.getDigitCount() < A.getDigitCount()) {
            return true;
        } else {
            int startThis = array.length - getDigitCount();
            int startA = A.array.length - A.getDigitCount();
            for (int i = 0; i < this.getDigitCount(); i++) {
                int valThis = array[startThis + i];
                int valA = A.array[startA + i];
                if (valThis > valA) {
                    return false;
                }
                if (valThis < valA) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isGreaterThanOrEqualTo(HugeInteger A) {
        if (this.isGreaterThan(A) || this.isEqualTo(A)) {
            return true;
        }
        return false;
    }

    public boolean isLessThanOrEqualTo(HugeInteger A) {
        if (this.isLessThan(A) || this.isEqualTo(A)) {
            return true;
        }
        return false;
    }

    public boolean isZero() {
        for (int i = 0; i < array.length; i++) {
            if (array[i] != 0) {
                return false;
            }
        }
        return true;
    }
}
