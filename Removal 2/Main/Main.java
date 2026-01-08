

import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("1=Linear Probing");
        System.out.println("2=Separate Chaining");

        int choice;
        while (true) {
            System.out.print("Select a number: ");
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                if (choice == 1 || choice == 2) break;
            }
            sc.nextLine();
        }

        int size;
        while (true) {
            System.out.print("\nEnter Table Size: ");
            if (sc.hasNextInt()) {
                size = sc.nextInt();
                if (size > 0) break;
            }
            sc.nextLine();
        }

        sc.nextLine(); // clear buffer

        // EXACT VALUE COUNT INPUT
        ArrayList<Integer> values = new ArrayList<>();

        while (values.size() < size) {
            System.out.print("Values: ");
            String input = sc.nextLine();
            String[] parts = input.split(",");

            for (String p : parts) {
                try {
                    int num = Integer.parseInt(p.trim());

                    if (!values.contains(num)) {
                        values.add(num);
                    }

                    if (values.size() == size) break;

                } catch (Exception e) {
                    // ignore invalid input
                }
            }
        }

        if (choice == 1) {
            linearProbing(values, size);
        } else {
            separateChaining(values, size);
        }
    }

    // ---------------- LINEAR PROBING ----------------
    static void linearProbing(ArrayList<Integer> values, int size) {

        Integer[] table = new Integer[size];

        for (int v : values) {
            int index = v % size;
            System.out.print("\nh(" + v + ") = " + v + " mod " + size + " = " + index);

            if (table[index] == null) {
                table[index] = v;
            } else {
                System.out.println(" | Collision at index " + index);
                int i = 1;
                while (true) {
                    int newIndex = (index + i) % size;
                    
                    if (table[newIndex] == null) {
                        System.out.println("(" + index + "+" + i + ") mod " + size + " = " + newIndex);
                        table[newIndex] = v;
                        break;
                    } else {
                        System.out.println("(" + index + "+" + i + ") mod " + size + " = " + newIndex
                                            + " | Collision at index " + newIndex);

                    }
                    i++;
                }
            }
            displayLinear(table);
        }

        reverseLinear(table);
    }

    static void displayLinear(Integer[] table) {
        System.out.print("[");
        for (int i = 0; i < table.length; i++) {
            System.out.print(table[i] == null ? "0" : table[i]);
            if (i < table.length - 1) System.out.print(",");
        }
        System.out.println("]");
    }

    static void reverseLinear(Integer[] table) {
        ArrayList<Integer> reversed = new ArrayList<>();
        for (int i = table.length - 1; i >= 0; i--) {
            if (table[i] != null) reversed.add(table[i]);
        }
        System.out.println("\nReversed Order: " + reversed);
    }

    // ---------------- SEPARATE CHAINING ----------------
    static void separateChaining(ArrayList<Integer> values, int size) {

        LinkedList<Integer>[] table = new LinkedList[size];
        for (int i = 0; i < size; i++) table[i] = new LinkedList<>();

        for (int v : values) {
            int index = v % size;
            System.out.print("\nh(" + v + ") = " + v + " mod " + size + " = " + index);

            if (!table[index].isEmpty()) {
                System.out.println("| Collision at index " + index);
                System.out.print("h(" + v + ") = " + v + " mod " + size + " = " + index);
            }

            table[index].add(v);
            displayChain(table);
        }

        reverseChain(table);
    }

    static void displayChain(LinkedList<Integer>[] table) {
        System.out.print(" | [");
        for (int i = 0; i < table.length; i++) {
            if (table[i].isEmpty()) System.out.print("0");
            else System.out.print(table[i]);
            if (i < table.length - 1) System.out.print(",");
        }
        System.out.println("]");
    }

    static void reverseChain(LinkedList<Integer>[] table) {
        ArrayList<String> reversed = new ArrayList<>();
        for (int i = table.length - 1; i >= 0; i--) {
            reversed.add(table[i].isEmpty() ? "0" : table[i].toString());
        }
        System.out.println("\nReversed Order: " + reversed);
    }
}

