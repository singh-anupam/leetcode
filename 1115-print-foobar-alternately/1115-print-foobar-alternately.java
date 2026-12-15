class FooBar {
    private int n;
    private boolean fooPrinted = false;

    public FooBar(int n) {
        this.n = n;
    }

    public void foo(Runnable printFoo) throws InterruptedException {
        
        for (int i = 0; i < n; i++) {
            
        	// printFoo.run() outputs "foo". Do not change or remove this line.
            synchronized(this){
                while(fooPrinted)
                {
                    wait();
                }
                fooPrinted=true;
                printFoo.run();
                notify();



            }
            
        	
        }
    }

    public void bar(Runnable printBar) throws InterruptedException {
        
        for (int i = 0; i < n; i++) {
            
            // printBar.run() outputs "bar". Do not change or remove this line.
            synchronized(this){
            while(!fooPrinted)
             {
                wait();
             }
        	printBar.run();
            fooPrinted = false;
            notify();
            }
        }
    }
}