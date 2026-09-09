class Sample extends Thread {
    int counter;

    Sample() {
        this.counter = 0;
    }


    @Override
    public void run() {
        try {
            while (true) {
                System.out.println(this.counter++);

                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}



class Main {
    public static void main(String[] args) {
        Sample s = new Sample();
        Thread[] jthreads = new Thread[10];

        for (int i = 1; i < jthreads.length; i++) {
            jthreads[i] = new Thread(s, "Thread #$d" .formatted(i));
            jthreads[i].start();
        }

        for (int i = 1; i < jthreads.length; i++) {

        }

    }
}
