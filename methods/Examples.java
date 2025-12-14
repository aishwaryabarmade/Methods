package methods;

class Examples {

    // 1. Square
    int square(int n) {               // parameterized
        return n * n;
    }

    int square() {                     // non-parameterized
        int n = 5;
        return n * n;
    }

    // 2. Cube
    int cube(int n) {                  // parameterized
        return n * n * n;
    }

    int cube() {                        // non-parameterized
        int n = 3;
        return n * n * n;
    }

    // 3. Sum of two numbers 
    int sum(int a, int b) {            // parameterized
        return a + b;
    }

    int sum() {                         // non-parameterized
        int a = 10, b = 20;
        return a + b;
    }

    //4. Greatest of three numbers
    int greatest(int a, int b, int c) {  // parameterized
        if (a > b && a > c)
            return a;
        else if (b > c)
            return b;
        else
            return c;
    }

    int greatest() {                    // non-parameterized
        int a = 10, b = 25, c = 15;

        if (a > b && a > c)
            return a;
        else if (b > c)
            return b;
        else
            return c;
    }

    // 5. Even or not ----------------
    boolean isEven(int n) {          // parameterized
        return n % 2 == 0;
    }

    boolean isEven() {               // non-parameterized
        int n = 8;
        return n % 2 == 0;
    }

    // 6. Factorial
    int factorial(int n) {          // parameterized
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        return fact;
    }

    int factorial() {              // non-parameterized
        int n = 5;
        int fact = 1;

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        return fact;
    }

    // 7. Reverse of number
    int reverse(int n) {            // parameterized
        int rev = 0;

        while (n != 0) {
            rev = rev * 10 + n % 10;
            n = n / 10;
        }
        return rev;
    }

    int reverse() {                 // non-parameterized
        int n = 1234, rev = 0;

        while (n != 0) {
            rev = rev * 10 + n % 10;
            n = n / 10;
        }
        return rev;
    }

    //  8. Prime number
    boolean isPrime(int n) {         // parameterized
        if (n <= 1)
            return false;

        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    boolean isPrime() {               // non-parameterized
        int n = 7;

        if (n <= 1)
            return false;

        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    // 9. Count digits
    int countDigits(int n) {           // parameterized
        int count = 0;

        while (n != 0) {
            count++;
            n = n / 10;
        }
        return count;
    }

    int countDigits() {                // non-parameterized
        int n = 12345;
        int count = 0;

        while (n != 0) {
            count++;
            n = n / 10;
        }
        return count;
    }

    
    public static void main(String[] args) {

        Examples obj = new Examples();

        System.out.println("1. Square (para) = " + obj.square(6));
        System.out.println("1. Square (non)  = " + obj.square());

        System.out.println("2. Cube (para)   = " + obj.cube(4));
        System.out.println("2. Cube (non)    = " + obj.cube());

        System.out.println("3. Sum (para)    = " + obj.sum(5, 7));
        System.out.println("3. Sum (non)     = " + obj.sum());

        System.out.println("4. Greatest (para)= " + obj.greatest(10, 50, 30));
        System.out.println("4. Greatest (non) = " + obj.greatest());

        System.out.println("5. Even (para)   = " + obj.isEven(9));
        System.out.println("5. Even (non)    = " + obj.isEven());

        System.out.println("6. Factorial (para)= " + obj.factorial(6));
        System.out.println("6. Factorial (non) = " + obj.factorial());

        System.out.println("7. Reverse (para)  = " + obj.reverse(987));
        System.out.println("7. Reverse (non)   = " + obj.reverse());

        System.out.println("8. Prime (para)    = " + obj.isPrime(11));
        System.out.println("8. Prime (non)     = " + obj.isPrime());

        System.out.println("9. Digits (para)   = " + obj.countDigits(87654));
        System.out.println("9. Digits (non)    = " + obj.countDigits());
    }
}
