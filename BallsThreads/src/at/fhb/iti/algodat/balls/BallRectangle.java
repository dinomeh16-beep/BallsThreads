package at.fhb.iti.algodat.balls;

import at.fhb.iti.algodat.balls.balls.BasicBallRectangle;

public class BallRectangle extends BasicBallRectangle {

    // Zustandsvariable- Ist Rechteck grade?
    private boolean isOccupied = false;

    public BallRectangle(int d, int e, int f, int g) {
        super(d,e,f,g);
    }

    // Versucht ins Rechteck einzutretten, falls besetzt, wartet auf aufrufende Thread
    public synchronized void occupy() {
        // Besetzt = Warten
        while (isOccupied) {
            try {
                wait();
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }
        isOccupied = true;
    }

    public synchronized void free() {
        isOccupied = false;
        // Wartende Bälle kriegen Nachricht, dass wieder frei ist
        notifyAll();
    }


}

