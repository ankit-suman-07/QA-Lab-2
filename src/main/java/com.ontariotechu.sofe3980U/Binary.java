package com.ontariotechu.sofe3980U;

/**
 * Unsigned integer Binary variable
 *
 */
public class Binary
{
    private String number="0";  // string containing the binary value '0' or '1'
    /**
     * A constructor that generates a binary object.
     *
     * @param number a String of the binary values. It should contain only zeros or ones with any length and order. otherwise, the value of "0" will be stored.   Trailing zeros will be excluded and empty string will be considered as zero.
     */
    public Binary(String number) {
        if (number == null || number.isEmpty()) {
            this.number = "0"; // Default to "0" for null or empty input
            return;
        }

        // Validate the binary string (only '0' or '1' allowed)
        for (int i = 0; i < number.length(); i++) {
            char ch = number.charAt(i);
            if (ch != '0' && ch != '1') {
                this.number = "0"; // Default to "0" for invalid input
                return;
            }
        }

        // Remove leading zeros
        int beg;
        for (beg = 0; beg < number.length(); beg++) {
            if (number.charAt(beg) != '0') {
                break;
            }
        }

        // If all digits are '0', ensure number is "0"
        this.number = (beg == number.length()) ? "0" : number.substring(beg);

        // Ensure empty strings are replaced with "0"
        if (this.number.isEmpty()) {
            this.number = "0";
        }
    }
    /**
     * Return the binary value of the variable
     *
     * @return the binary value in a string format.
     */
    public String getValue()
    {
        return this.number;
    }
    /**
     * Adding two binary variables. For more information, visit <a href="https://www.wikihow.com/Add-Binary-Numbers"> Add-Binary-Numbers </a>.
     *
     * @param num1 The first addend object
     * @param num2 The second addend object
     * @return A binary variable with a value of <i>num1+num2</i>.
     */
    public static Binary add(Binary num1,Binary num2)
    {
        // the index of the first digit of each number
        int ind1=num1.number.length()-1;
        int ind2=num2.number.length()-1;
        //initial variable
        int carry=0;
        String num3="";  // the binary value of the sum
        while(ind1>=0 ||  ind2>=0 || carry!=0) // loop until all digits are processed
        {
            int sum=carry; // previous carry
            if(ind1>=0){ // if num1 has a digit to add
                sum += (num1.number.charAt(ind1)=='1')? 1:0; // convert the digit to int and add it to sum
                ind1--; // update ind1
            }
            if(ind2>=0){ // if num2 has a digit to add
                sum += (num2.number.charAt(ind2)=='1')? 1:0; // convert the digit to int and add it to sum
                ind2--; //update ind2
            }
            carry=sum/2; // the new carry
            sum=sum%2;  // the resultant digit
            num3 =( (sum==0)? "0":"1")+num3; //convert sum to string and append it to num3
        }
        Binary result=new Binary(num3);  // create a binary object with the calculated value.
        return result;

    }

    /**
     * Multiplies two binary numbers using binary shift-and-add.
     *
     * @param num1 first binary number
     * @param num2 second binary number
     * @return the product of num1 and num2
     */
    public static Binary multiply(Binary num1, Binary num2) {
        Binary result = new Binary("0");
        String shiftedNumber = num1.getValue();

        // Read the second operand from right to left.
        for (int i = num2.getValue().length() - 1; i >= 0; i--) {
            if (num2.getValue().charAt(i) == '1') {
                result = Binary.add(result, new Binary(shiftedNumber));
            }

            // Left shift by appending one zero.
            shiftedNumber = shiftedNumber + "0";
        }

        return result;
    }

    /**
     * Performs a bitwise AND operation.
     *
     * @param num1 first binary number
     * @param num2 second binary number
     * @return the bitwise AND result
     */
    public static Binary and(Binary num1, Binary num2) {
        String first = num1.getValue();
        String second = num2.getValue();

        int maximumLength = Math.max(first.length(), second.length());

        first = padWithLeadingZeros(first, maximumLength);
        second = padWithLeadingZeros(second, maximumLength);

        String result = "";

        for (int i = 0; i < maximumLength; i++) {
            if (first.charAt(i) == '1' && second.charAt(i) == '1') {
                result += "1";
            } else {
                result += "0";
            }
        }

        return new Binary(result);
    }

    /**
     * Performs a bitwise OR operation.
     *
     * @param num1 first binary number
     * @param num2 second binary number
     * @return the bitwise OR result
     */
    public static Binary or(Binary num1, Binary num2) {
        String first = num1.getValue();
        String second = num2.getValue();

        int maximumLength = Math.max(first.length(), second.length());

        first = padWithLeadingZeros(first, maximumLength);
        second = padWithLeadingZeros(second, maximumLength);

        String result = "";

        for (int i = 0; i < maximumLength; i++) {
            if (first.charAt(i) == '1' || second.charAt(i) == '1') {
                result += "1";
            } else {
                result += "0";
            }
        }

        return new Binary(result);
    }

    /**
     * Adds leading zeros until a binary string reaches the required length.
     */
    private static String padWithLeadingZeros(String number, int requiredLength) {
        while (number.length() < requiredLength) {
            number = "0" + number;
        }

        return number;
    }
}