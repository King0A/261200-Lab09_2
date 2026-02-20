package oop.lsp;

import java.util.ArrayList;
import java.util.List;

public class Main {
    //เดิน
    public static void makeItMove(Moveable m) {
        System.out.print("[makeItMove] ");
        m.move();
    }
    //บิน
    public static void makeItFly(Flyable f) {
        System.out.print("[makeItFly] ");
        f.fly();
    }

    public static void main(String[] args) {

        // Create different bird types
        Moveable penguin = new Penguin();
        Moveable ostrich = new Ostrich();
        Flyable sparrow = new Sparrow();
        Flyable eagle = new Eagle();

        System.out.println("=== 1) Polymorphic calls ===");
        makeItMove(penguin);
        makeItMove(ostrich);
        makeItMove(sparrow); // LSP: Flyable can be used where Moveable is expected
        makeItMove(eagle);   // LSP: Flyable can be used where Moveable is expected

        System.out.println("\n=== 2) Polymorphic collection (Moveable list) ===");
        List<Moveable> allMoveables = new ArrayList<>();
        allMoveables.add(penguin);
        allMoveables.add(ostrich);
        allMoveables.add(sparrow);
        allMoveables.add(eagle);

        for (Moveable m : allMoveables) {
            System.out.print(m + " -> ");
            m.move();
        }

        System.out.println("\n=== 3) Flyable collection (only birds that fly) ===");
        List<Flyable> allFlyables = new ArrayList<>();
        allFlyables.add(sparrow);
        allFlyables.add(eagle);

        for (Flyable f : allFlyables) {
            System.out.print(f + " -> ");
            f.fly();
        }

        System.out.println("\n=== 4) Why this respects LSP (no runtime/logical issues) ===");
        System.out.println("- We never force Penguin/Ostrich to implement fly().");
        System.out.println("- So we avoid code like Penguin.fly() throwing exceptions.");
        System.out.println("- Any Flyable is always a valid Moveable, so substitution is safe.");
    }
}

/*
 * คลาสทดสอบ Code
 * 1) สามารถสร้างนกหลายชนิดได้
 * 2) ใช้ Polymorphism ได้
 * 3) Flyable ใช้แทน Moveable ได้ (LSP)
 * 4) ไม่มี runtime error เพราะไม่มีการบังคับนกบินไม่ได้ให้บิน
 */