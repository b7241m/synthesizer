package synth.effects;

public class DistortionGenerator {
    private double drive;

    public DistortionGenerator(double drive){
        this.drive = drive;
    }

    public double process(double sample) {
        if (drive <= 1.0) {
            return sample;
        }

        return Math.tanh(sample * drive);
    }

    public void setDistortion(double distortion) {
        this.drive = distortion + 1;
    }
}
