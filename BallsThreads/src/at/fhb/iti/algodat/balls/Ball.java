package at.fhb.iti.algodat.balls;

import at.fhb.iti.algodat.balls.balls.BasicBall;
import at.fhb.iti.algodat.balls.defs.Definitions;
import at.fhb.iti.algodat.balls.grafics.BallsPanel;

public class Ball extends BasicBall implements Runnable {

    private BallRectangle theRectangle;
    private Thread theThread;
    private boolean shallRun;

    public Ball(BallsPanel ballsPanel, BallRectangle br) {
        super(ballsPanel);
        theRectangle = br;

        this.shallRun = true;
        this.theThread = new Thread(this);
        this.theThread.start();

    }

    public void run() {
        while (shallRun) {
            while (!isTouching(theRectangle) && shallRun) {
                delay();
                move();
            }
            if (shallRun) {
                theRectangle.occupy();
                while (isTouching(theRectangle) && shallRun) {
                    delay();
                    move();
                }
                theRectangle.free();
            }
        }
    }

    public void stop () {
        shallRun = false;
        if (theThread != null) {
            theThread.interrupt();
        }
    }

    private void delay () {
        try {
            Thread.sleep(Definitions.DELAY);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
