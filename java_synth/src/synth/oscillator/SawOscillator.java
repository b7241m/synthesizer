package synth.oscillator;

public class SawOscillator extends Oscillator {
  private double phase = 0;

  public SawOscillator(double frequency, double sampleRate) {
    super(frequency, sampleRate);
  }

  @Override
  public void advance() {
    sample = -1 + (phase * 2);

    phase += frequency / sampleRate;

    if (phase >= 1) {
      phase -= 1;
    }
  }

}
