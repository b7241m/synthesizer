package synth.oscillator;

public class TriOscillator extends Oscillator {
  private double phase = 0;

  public TriOscillator(double frequency, double sampleRate) {
    super(frequency, sampleRate);
  }

  @Override
  public void advance() {
    sample = phase < 0.5 ? 1 - (phase * 4) : -1 + ((phase - 0.5) * 4);

    phase += frequency / sampleRate;

    if (phase >= 1) {
      phase -= 1;
    }
  }
}
