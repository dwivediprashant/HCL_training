package polymorphism;

public class Test {
    public static void main(String[] args) {
        // byte range : -128 to 127 ; total=256
        byte a = (byte) 135;
        System.out.println(a);// -121=135-256
    }
}
// EXPLANATION

/*
 * A Java byte holds 8 bits of data using two's complement representation, so
 * casting 135 to a byte drops the upper bits of the int and interprets the
 * remaining 8 bits as -121.
 * 
 * 1. How Java Stores 135 (as an int)
 * 
 * By default, whole numbers like 135 are int values, which take up 32 bits (4
 * bytes).
 * In binary, 135 is:
 * 00000000 00000000 00000000 10000111
 * 
 * 2. What (byte) Casting Does
 * 
 * When you explicitly cast (byte) 135, Java keeps only the lowest 8 bits and
 * throws away the first 24 bits:
 * • Remaining 8 bits: 10000111
 * 
 * 3. Why 10000111 Equals -121 (Two's Complement)
 * 
 * In Java, a byte is signed, meaning the leftmost bit (the Most Significant
 * Bit) acts as the sign indicator:
 * • 0 = positive number
 * • 1 = negative number
 * Because 10000111 starts with 1, Java reads it as a negative number using
 * two's complement:
 * 1. Flip all the bits (0 becomes 1, 1 becomes 0):
 * 10000111 \(\rightarrow \) 01111000
 * 2. Add 1 to the result:
 * 01111000 + 1 = 01111001
 * 3. Convert to decimal and apply the negative sign:
 * 01111001 in decimal is \(64 + 32 + 16 + 8 + 1 = 121\).
 * With the negative sign, the final value is -121.
 * 
 * The Shortcut Formula
 * 
 * Because 8 bits wrap around every 256 values (\(2^{8}\)), any number exceeding
 * 127 simply wraps around to the negative side:
 * \(\text{Result}=135-256=-121\)
 * If you'd like, I can show you:
 * • How overflow works in loops or arithmetic operations
 * • How unsigned conversion (Byte.toUnsignedInt()) retrieves the original 135
 * • Examples with other data types like short or int
 * 
 */