package interpreter.view;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class TextMenu {
    private final Map<String, Command> commands = new LinkedHashMap<>();

    public void addCommand(Command c) {
        commands.put(c.getKey(), c);
    }

    public void show() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            commands.values().forEach(c -> System.out.printf("%s : %s\n", c.getKey(), c.getDescription()));
            System.out.print("Input: ");
            String key = scanner.nextLine();
            Command c = commands.get(key);
            if (c == null) {
                System.out.println("Invalid Option");
                continue;
            }
            c.execute();
        }
    }
}