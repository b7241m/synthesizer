package synth.filter;

public class LowPassFilter {
  private double alpha;
  private double lastOutput = 0.0;

  private final double sampleRate;
  private double cutoffFrequency;

  public LowPassFilter(double cutoffFrequency, double sampleRate) {
    this.cutoffFrequency = cutoffFrequency;
    this.sampleRate = sampleRate;
  }

  public double process(double input) {
    double output = ((1 - alpha) * lastOutput) + (alpha * input);
    lastOutput = output;
    return output;
  }

  public void setCutoffFrequency(double cutoffFrequency) {
    this.cutoffFrequency = cutoffFrequency;

    double omegaC = 2.0 * Math.PI * cutoffFrequency / sampleRate;
    double cosOmegaC = Math.cos(omegaC);
    alpha = (cosOmegaC - 1.0) + Math.sqrt((cosOmegaC * cosOmegaC) - (4.0 * cosOmegaC) + 3.0);
  }
}
