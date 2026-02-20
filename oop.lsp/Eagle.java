package oop.lsp;

public class Eagle implements Flyable {

    @Override
    public void move() {
        System.out.println("Eagle walks proudly on the cliff.");
    }

    @Override
    public void fly() {
        System.out.println("Eagle soars high with powerful wings.");
    }

    @Override
    public String toString() {
        return "Eagle";
    }
}

/*
 * Eagle เป็นนกที่บินได้
 *
 * หลัก LSP:
 * - Eagle เป็น Flyable
 * - ใช้แทน Moveable ได้
 * - ไม่ขัดแย้งกับ superclass
 */