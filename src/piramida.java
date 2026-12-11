void main() {
    int n = Integer.parseInt(IO.readln("Sa rreshta?"));

    for (int row = 1; row <= n; row++) {

        for (int space = 1; space <= n - row; space++) {
            IO.print(" ");
        }

        for (int col = 1; col <= 2 * row - 1; col++) {
            IO.print("*");
        }

        IO.println();
    }
}