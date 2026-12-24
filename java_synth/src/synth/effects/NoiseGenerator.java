package synth.effects;
import java.util.Random;

public class NoiseGenerator{
    private final Random random;

    private double sample;

    public NoiseGenerator() {
        this.random = new Random();
        this.sample = 0;
    }

    public void advance(){
        sample = random.nextDouble(-1, Math.nextUp(1));
    }

    public double getSample() {
        return sample;
    }
}
