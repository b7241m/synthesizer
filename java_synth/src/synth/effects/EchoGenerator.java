package synth.effects;

import java.util.ArrayDeque;
import java.util.Queue;

public class EchoGenerator {

    private final float sampleRate;

    private double level;
    private double repeatLevel;

    private final Queue<Double> echoQueue;
    private int queueSize;

    public EchoGenerator(float sampleRate, double level, double time, double repeatLevel) {
        this.sampleRate = sampleRate;
        this.level = level;
        this.repeatLevel = repeatLevel;
        echoQueue = new ArrayDeque<>(queueSize);
        setTime(time);
    }

    public double process(double sample) {
        double echoed = 0;

        if (echoQueue.size() >= queueSize) {
            echoed = echoQueue.poll();
        }

        double output = sample + (echoed * repeatLevel);

        echoQueue.offer(output * level);

        return output;
    }

    public void setLevel(double level) {
        this.level = level;
    }

    public void setTime(double time) {
        this.queueSize = Math.max(1, (int) (time * sampleRate));

        //get rid of excess when queue size is decreased
        while (echoQueue.size() > queueSize) {
            echoQueue.poll();
        }
    }

    public void setRepeatLevel(double repeatLevel) {
        this.repeatLevel = repeatLevel;
    }
}