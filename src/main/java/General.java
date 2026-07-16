import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Scanner;

public class General {
    public static boolean check_prime(int x) {
        if (x < 2) return false;
        for (int i = 2; i <= x/2; i++) {
            if (x % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static String reverse(String str) {
        StringBuilder reverse = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            reverse.append(str.charAt(i));
        }

//        String reverse = new StringBuilder(str).reverse().toString();

        return reverse.toString();
    }

    // fibonacci dãy n phần tử O(n)
    public static void fibonacci(int n) {
        int a = 0, b = 1;

        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");

            int c = a + b;
            a = b;
            b = c;
        }
    }

    // số fib thứ n đệ quy
    public static int fib(int n) {
        if (n <= 1)
            return n;

        return fib(n - 1) + fib(n - 2);
    }

    public static int find_max(int[] arr) {
        int max = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
        }

        return max;
    }

    public static int find_min(int[] arr) {
        int min = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (min > arr[i]) {
                min = arr[i];
            }
        }

        return min;
    }

    public static HashMap<Character, Integer> count_char(String str) {
        HashMap<Character, Integer> hashMap = new HashMap<>();
        for (int i = 0; i < str.length(); i++) {
            char key = str.charAt(i);

            if (hashMap.containsKey(key)) {
                hashMap.put(key, hashMap.get(key) + 1);
            } else {
                hashMap.put(key, 1);
            }
        }
        return hashMap;
    }

    public static String remote_duply_char(String str) {
        LinkedHashSet<Character> linkedHashSet = new LinkedHashSet<>();

        for (int i = 0; i < str.length(); i++) {
            linkedHashSet.add(str.charAt(i));
        }

        StringBuilder strB = new StringBuilder();

        for (char c : linkedHashSet)
            strB.append(c);

        return strB.toString();
    }

    public static void main() {
        Scanner scanner = new Scanner(System.in);

        int[] arr = {2, 7, 5, 3, 6};

        String str = "banana";

        System.out.print(remote_duply_char(str));
    }

}
