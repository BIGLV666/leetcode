package FooBar;

import java.util.concurrent.atomic.AtomicInteger;

class FooBar {
    private int n;
    private AtomicInteger s;
    public FooBar(int n) {
        this.n = n;
        s = new AtomicInteger(0);
    }

    public void foo(Runnable printFoo) throws InterruptedException {
        for (int i = 0; i < n; i++) {
            while (s.get() != 0) Thread.yield();
            // printFoo.run() outputs "foo". Do not change or remove this line.
            printFoo.run();
            s.set(1);
        }
    }

    public void bar(Runnable printBar) throws InterruptedException {
        for (int i = 0; i < n; i++) {
            while (s.get() != 1) Thread.yield();
            // printBar.run() outputs "bar". Do not change or remove this line.
            printBar.run();
            s.set(0);
        }
    }
}
