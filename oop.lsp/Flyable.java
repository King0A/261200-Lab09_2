package oop.lsp;

public interface Flyable extends Moveable {
    void fly();
}

/*
 * Interface Flyable
 * ใช้แทน บิน
 *
 * หลัก LSP:
 * - Flyable เป็น Subset ของ Moveable
 * - ดังนั้นนกที่บินได้ ต้องเคลื่อนที่ได้
 * - ดังนั้น Flyable ใช้แทน Moveable ได้
 */