package oop.lsp;

public class Sparrow implements Flyable {

    @Override
    public void move() {
        System.out.println("Sparrow hops on the ground.");
    }

    @Override
    public void fly() {
        System.out.println("Sparrow flies across the sky.");
    }

    @Override
    public String toString() {
        return "Sparrow";
    }
}

/*
 * Sparrow เป็นนกที่บินได้
 *
 * หลัก LSP:
 * - Implement Flyable มันบินได้
 * - เพราะ Flyable extends Moveable
 * - ดังนั้น Sparrow สามารถใช้ Flyable ได้ มันบินได้
 */