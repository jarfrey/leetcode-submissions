class FooBar {
    private int n;
    // private boolean lockBar;
    // private boolean lockFoo;
    private Semaphore lockFoo; 
    private Semaphore lockBar;

    public FooBar(int n) {
        this.n = n;
        this.lockFoo = new Semaphore(1, true); // start at 1 so it starts w foo
        this.lockBar = new Semaphore(0, true); // start at 0 so it waits its turn
    }

    public void foo(Runnable printFoo) throws InterruptedException {
        
        for (int i = 0; i < n; i++) {
            lockFoo.acquire(); // get it for foo   
        	// printFoo.run() outputs "foo". Do not change or remove this line.
            printFoo.run();
            lockBar.release(); // release for bar
        }
    }

    public void bar(Runnable printBar) throws InterruptedException {
        
        for (int i = 0; i < n; i++) {
            lockBar.acquire(); // vice versa
            // printBar.run() outputs "bar". Do not change or remove this line.
            printBar.run();
            lockFoo.release();
        }
    }
}