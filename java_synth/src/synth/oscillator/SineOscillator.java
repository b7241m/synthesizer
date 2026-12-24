package synth.oscillator;

public class SineOscillator extends Oscillator {
  private double phase = 0;

  public SineOscillator(double frequency, double sampleRate) {
    super(frequency, sampleRate);
  }

  @Override
  public void advance() {
    sample = Math.sin(phase);

    phase += 2 * Math.PI * frequency / sampleRate;

    if (phase >= 2 * Math.PI) {
      phase -= 2 * Math.PI;
    }
  }

}
