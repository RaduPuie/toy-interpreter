package interpreter;

import interpreter.controller.Controller;
import interpreter.model.PrgState;
import interpreter.model.exp.*;
import interpreter.model.stmt.*;
import interpreter.model.type.BoolType;
import interpreter.model.type.IntType;
import interpreter.model.type.StringType;
import interpreter.model.value.BoolValue;
import interpreter.model.value.IntValue;
import interpreter.model.value.StringValue;
import interpreter.repository.IRepository;
import interpreter.repository.Repository;
import interpreter.view.Examples;
import interpreter.view.ExitCommand;
import interpreter.view.RunExampleCommand;
import interpreter.view.TextMenu;

public class Main {
    public static void main(String[] args) {

        IStmt ex1 = new CompStmt(new VarDeclStmt("v", new IntType()),
                new CompStmt(new AssignStmt("v", new ValueExp(new IntValue(2))),
                        new PrintStmt(new VarExp("v"))));

        IStmt ex2 = new CompStmt(new VarDeclStmt("a", new IntType()),
                new CompStmt(new VarDeclStmt("b", new IntType()),
                        new CompStmt(new AssignStmt("a", new ArithExp(ArithOp.ADD, new ValueExp(new IntValue(2)),
                                new ArithExp(ArithOp.MUL, new ValueExp(new IntValue(3)), new ValueExp(new IntValue(5))))),
                                new CompStmt(new AssignStmt("b", new ArithExp(ArithOp.ADD, new VarExp("a"), new ValueExp(new IntValue(1)))),
                                        new PrintStmt(new VarExp("b"))))));

        IStmt ex3 = new CompStmt(new VarDeclStmt("a", new BoolType()),
                new CompStmt(new VarDeclStmt("v", new IntType()),
                        new CompStmt(new AssignStmt("a", new ValueExp(new BoolValue(true))),
                                new CompStmt(new IfStmt(new VarExp("a"),
                                        new AssignStmt("v", new ValueExp(new IntValue(2))),
                                        new AssignStmt("v", new ValueExp(new IntValue(3)))),
                                        new PrintStmt(new VarExp("v"))))));

        IStmt ex4 = new CompStmt(
                new VarDeclStmt("varf", new StringType()),
                new CompStmt(new AssignStmt("varf", new ValueExp(new StringValue("test.in"))),
                        new CompStmt(new OpenRFileStmt(new VarExp("varf")),
                                new CompStmt(new VarDeclStmt("varc", new IntType()),
                                        new CompStmt(new ReadFileStmt(new VarExp("varf"), "varc"),
                                                new CompStmt(new PrintStmt(new VarExp("varc")),
                                                        new CompStmt(new ReadFileStmt(new VarExp("varf"), "varc"),
                                                                new CompStmt(new PrintStmt(new VarExp("varc")),
                                                                        new CloseRFileStmt(new VarExp("varf"))))))))));

        IStmt ex5 = new CompStmt(new VarDeclStmt("v", new IntType()),
                new CompStmt(new AssignStmt("v", new ValueExp(new IntValue(4))),
                        new CompStmt(new VarDeclStmt("a", new IntType()),
                                new CompStmt(new AssignStmt("a", new ValueExp(new IntValue(3))),
                                        new CompStmt(new IfStmt(new RelationalExp(Relop.GREATER, new VarExp("v"), new VarExp("a")),
                                                new AssignStmt("v", new ValueExp(new IntValue(5))),
                                                new AssignStmt("v", new ValueExp(new IntValue(6)))),
                                                new PrintStmt(new VarExp("v")))))));

        TextMenu menu = new TextMenu();
        menu.addCommand(new ExitCommand("0", "exit"));

        PrgState prg1 = PrgState.of(ex1);
        IRepository repo1 = new Repository(prg1, "log1.txt");
        Controller ctr1 = new Controller(repo1, true);
        menu.addCommand(new RunExampleCommand("1", "Run Example 1", ctr1));

        PrgState prg2 = PrgState.of(ex2);
        IRepository repo2 = new Repository(prg2, "log2.txt");
        Controller ctr2 = new Controller(repo2, true);
        menu.addCommand(new RunExampleCommand("2", "Run Example 2", ctr2));

        PrgState prg3 = PrgState.of(ex3);
        IRepository repo3 = new Repository(prg3, "log3.txt");
        Controller ctr3 = new Controller(repo3, true);
        menu.addCommand(new RunExampleCommand("3", "Run Example 3", ctr3));

        PrgState prg4 = PrgState.of(ex4);
        IRepository repo4 = new Repository(prg4, "log4.txt");
        Controller ctr4 = new Controller(repo4, true);
        menu.addCommand(new RunExampleCommand("4", "Run File Example (Ex 4)", ctr4));

        PrgState prg5 = PrgState.of(ex5);
        IRepository repo5 = new Repository(prg5, "log5.txt");
        Controller ctr5 = new Controller(repo5, true);
        menu.addCommand(new RunExampleCommand("5", "Run Relational Example (Ex 5)", ctr5));

        PrgState prg6 = PrgState.of(Examples.EX6);
        Controller ctr6 = new Controller(new Repository(prg6, "log6.txt"), true);
        menu.addCommand(new RunExampleCommand("6", "Run Heap Example (Ex 6): new, print references", ctr6));

        PrgState prg7 = PrgState.of(Examples.EX7);
        Controller ctr7 = new Controller(new Repository(prg7, "log7.txt"), true);
        menu.addCommand(new RunExampleCommand("7", "Run Heap Example (Ex 7): rH", ctr7));

        PrgState prg8 = PrgState.of(Examples.EX8);
        Controller ctr8 = new Controller(new Repository(prg8, "log8.txt"), true);
        menu.addCommand(new RunExampleCommand("8", "Run Heap Example (Ex 8): wH", ctr8));

        PrgState prg9 = PrgState.of(Examples.EX9);
        Controller ctr9 = new Controller(new Repository(prg9, "log9.txt"), true);
        menu.addCommand(new RunExampleCommand("9", "Run Garbage Collector Example (Ex 9)", ctr9));

        PrgState prg10 = PrgState.of(Examples.EX10);
        Controller ctr10 = new Controller(new Repository(prg10, "log10.txt"), true);
        menu.addCommand(new RunExampleCommand("10", "Run While Example (Ex 10)", ctr10));

        PrgState prg11 = PrgState.of(Examples.EX11);
        Controller ctr11 = new Controller(new Repository(prg11, "log11.txt"), true);
        menu.addCommand(new RunExampleCommand("11", "Run Garbage Demo (Ex 11): location 1 becomes garbage", ctr11));

        menu.show();
    }
}