package Foo;

import java.util.concurrent.atomic.AtomicInteger;

class Foo {
    private AtomicInteger s;
    public Foo() {
        s = new AtomicInteger(1);
    }

    public void first(Runnable printFirst) throws InterruptedException {
        while (s.get() != 1) Thread.yield();
        // printFirst.run() outputs "first". Do not change or remove this line.
        printFirst.run();
        s.set(2);
    }

    public void second(Runnable printSecond) throws InterruptedException {
        while (s.get() != 2) Thread.yield();
        // printSecond.run() outputs "second". Do not change or remove this line.
        printSecond.run();
        s.set(3);
    }

    public void third(Runnable printThird) throws InterruptedException {
        while (s.get() != 3) Thread.yield();
        // printThird.run() outputs "third". Do not change or remove this line.
        printThird.run();
        s.set(1);
    }
}
