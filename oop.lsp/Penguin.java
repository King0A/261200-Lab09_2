package oop.lsp;

public class Penguin implements Moveable {

    @Override
    public void move() {
        System.out.println("Penguin waddles on the ice.");
    }

    @Override
    public String toString() {
        return "Penguin";
    }
}

/*
 * Penguin บินไม่ได้
 *
 * หลัก LSP:
 * - ให้ Penguin implement แค่ Moveable เท่านั้น
 * - ไม่ให้มี fly() เพราะมันบินไม่ได้ (เดี๋ยวผิดหลัก LSP)
 */