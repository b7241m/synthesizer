package synth.oscillator;

public abstract class Oscillator {

  //TODO fix inconsistency between oscillators starting samples
  protected double frequency;
  protected double sampleRate;
  protected double sample;
  protected final double baseFrequency;

  Oscillator(double frequency, double sampleRate) {
    this.frequency = frequency;
    this.sampleRate = sampleRate;
    this.baseFrequency = frequency;
    this.sample = 0;
  }

  public void advance() {}

  public double getSample(){return sample;}

  public void setFrequency(double frequency) {
    this.frequency = frequency;
  }

  public double getFrequency() {
    return frequency;
  }

  public double getBaseFrequency() {
    return baseFrequency;
  }
}
