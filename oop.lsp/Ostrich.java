package oop.lsp;

public class Ostrich implements Moveable {

    @Override
    public void move() {
        System.out.println("Ostrich runs fast on land.");
    }

    @Override
    public String toString() {
        return "Ostrich";
    }
}

/*
 * Ostrich บินไม่ได้ แต่วิ่งได้เร็วมาก
 *
 * หลัก LSP:
 * - Implement แค่ Moveable
 * - ไม่ใส่ fly() เพราะมันบินบ่ได้เด้อ (เริ่มขี้เกลียจพิมแล้ว T.T)
 * - ทำให้ไม่เกิด logical error
 */