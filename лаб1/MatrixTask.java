import java.util.*;
public class MatrixTask {

    private static short clampToShort(long v) {
        if (v > Short.MAX_VALUE) return Short.MAX_VALUE;
        if (v < Short.MIN_VALUE) return Short.MIN_VALUE;
        return (short) v;
    }

    public static short[][] readMatrix(Scanner sc, int n, int m, String name) {
        short[][] a = new short[n][m];

        while (true) {
            System.out.println("Введіть рівно " + (n * m) + " чисел для матриці " + name +
                    " (" + n + "x" + m + "), через пробіл або з переходами рядків:");

            String line = sc.nextLine().trim();

            String[] parts = line.split("\\s+");

            if (parts.length != n * m) {
                System.out.println("Помилка: потрібно " + (n * m) +
                        " чисел, а введено " + parts.length + ". Спробуйте ще раз.");
                continue;
            }

            boolean ok = true;
            int idx = 0;
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    try {
                        a[i][j] = Short.parseShort(parts[idx++]);
                    } catch (NumberFormatException ex) {
                        System.out.println("Помилка: \"" + parts[idx - 1] +
                                "\" не є числом типу short. Спробуйте ще раз.");
                        ok = false;
                        break;
                    }
                }
                if (!ok) break;
            }

            if (ok) break;
        }

        return a;
    }

    public static short[][] randomMatrix(int n, int m, int lo, int hi, Random rng) {
        short[][] a = new short[n][m];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                a[i][j] = (short) (lo + rng.nextInt(hi - lo + 1));
        return a;
    }

    public static void printMatrix(short[][] a, String title) {
        System.out.println(title + " (" + a.length + "x" + a[0].length + "):");
        for (short[] row : a) {
            for (short v : row) System.out.printf("%6d", (int) v);
            System.out.println();
        }
    }

    public static short[][] add(short[][] A, short[][] B) {
        if (A.length != B.length || A[0].length != B[0].length)
            throw new IllegalArgumentException("Для додавання розміри A і B мають збігатися.");
        int n = A.length, m = A[0].length;
        short[][] C = new short[n][m];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                C[i][j] = clampToShort((long) A[i][j] + B[i][j]);
        return C;
    }

    public static long sumOfColumnMax(short[][] C) {
        int n = C.length, m = C[0].length;
        long sum = 0;
        for (int j = 0; j < m; j++) {
            short colMax = C[0][j];
            for (int i = 1; i < n; i++) {
                if (C[i][j] > colMax) colMax = C[i][j];
            }
            sum += colMax;
        }
        return sum;
    }

    public static void main(String[] args) {
        final int C5 = 2;
        final int C7 = 2;
        final int C11 = 2;

        System.out.println("Варіант за № у групі = 2");
        System.out.println("C5=" + C5 + " → C = A + B");
        System.out.println("C7=" + C7 + " → тип елементів: short");
        System.out.println("C11=" + C11 + " → сума максимумів по стовпцях C");
        System.out.println();

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Введіть розміри матриць n m: ");
            int n = sc.nextInt();
            int m = sc.nextInt();
            if (n <= 0 || m <= 0) throw new IllegalArgumentException("Розміри мають бути додатні.");

            System.out.print("Заповнити випадково? (y/n): ");
            boolean randomFill = sc.next().trim().equalsIgnoreCase("y");
            sc.nextLine();

            short[][] A, B;
            if (randomFill) {
                System.out.print("Межі випадкових значень (lo hi), напр. -50 50: ");
                int lo = sc.nextInt(), hi = sc.nextInt();
                if (lo > hi) { int t = lo; lo = hi; hi = t; }
                Random rng = new Random();
                A = randomMatrix(n, m, lo, hi, rng);
                B = randomMatrix(n, m, lo, hi, rng);
            } else {
                A = readMatrix(sc, n, m, "A");
                B = readMatrix(sc, n, m, "B");
            }

            printMatrix(A, "Матриця A");
            printMatrix(B, "Матриця B");

            short[][] C = add(A, B);
            printMatrix(C, "C = A + B");

            long result = sumOfColumnMax(C);
            System.out.println("Результат дії з C (сума максимумів стовпців): " + result);

        } catch (InputMismatchException ex) {
            System.err.println("Помилка: очікувалось ціле число. " + ex.getMessage());
        } catch (IllegalArgumentException ex) {
            System.err.println("Помилка аргументів: " + ex.getMessage());
        } catch (Exception ex) {
            System.err.println("Непередбачена помилка: " + ex.getMessage());
        }
    }
}
