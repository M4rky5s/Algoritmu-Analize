import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Įveskite lentos dydį (pvz. 4–8): ");
        int n = sc.nextInt();

        System.out.println("Pasirinkite figūros tipą:");
        System.out.println("1 - Žirgai (Knight)");
        System.out.println("2 - Rikių (Bishop)");
        System.out.println("3 - Valdovių (Queen)");
        System.out.println("4 - Rikių skaičiavimas (euristinis algoritmas)");
        System.out.print("Įveskite skaičių: ");
        int pasirinkimas = sc.nextInt();

        switch (pasirinkimas) {
            case 1:
                System.out.println("Skaičiuojama su žirgais...");
                KnightSolver knightSolver = new KnightSolver(n);
                knightSolver.solve();
                knightSolver.printBoard();
                break;

            case 2:
                System.out.println("Skaičiuojama su rikiais...");
                BishopSolver bishopSolver = new BishopSolver(n);
                bishopSolver.solve();
                bishopSolver.printBoard();
                break;

            case 3:
                System.out.println("Skaičiuojama su valdovėmis...");
                QueenSolver queenSolver = new QueenSolver(n);
                queenSolver.solve();
                queenSolver.printBoard();
                break;

            case 4:
                System.out.println("Skaičiuojama su rikiais (euristinis algoritmas)...");
                BishopHeuristicSolver bishopHeuristicSolver = new BishopHeuristicSolver(n);
                bishopHeuristicSolver.solve();
                bishopHeuristicSolver.printBoard();
                break;

            default:
                System.out.println("Neteisingas pasirinkimas. Baigiama.");
        }

        sc.close();
    }
}