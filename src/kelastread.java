class kelastread extends Thread {

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread berjalan... langkah " + i);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Terjadi error pada thread");
            }
        }
    }
}
