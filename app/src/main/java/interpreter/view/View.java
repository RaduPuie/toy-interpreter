package interpreter.view;
import interpreter.model.PrgState;
import interpreter.model.adt.*;
import interpreter.model.stmt.IStmt;
import interpreter.repository.IRepository;
import interpreter.repository.Repository;
import interpreter.controller.Controller;
import java.util.Scanner;

public class View {
    private void runProgram(IStmt program) {
        try {
            PrgState state = new PrgState(new MyStack<>(), new MyDictionary<>(), new MyList<>(), program);
            IRepository repo = new Repository(state);
            Controller controller = new Controller(repo, true); // display flag activat pentru a afișa pașii
            controller.allStep();
        } catch (Exception e) {
            System.out.println("Eroare la executie: " + e.getMessage());
        }
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== Meniu Toy Language ===");
            System.out.println("1. Ruleaza Ex1: int v; v=2; print(v)");
            System.out.println("2. Ruleaza Ex2: int a; int b; a=2+3*5; b=a+1; print(b)");
            System.out.println("3. Ruleaza Ex3: bool a; int v; a=true; (if a then v=2 else v=3); print(v)");
            System.out.println("0. Iesire");
            System.out.print("Alege o optiune: ");

            String input = scanner.nextLine();
            switch (input) {
                case "1" -> runProgram(Examples.EX1);
                case "2" -> runProgram(Examples.EX2);
                case "3" -> runProgram(Examples.EX3);
                case "0" -> { return; }
                default -> System.out.println("Optiune invalida!");
            }
        }
    }
}