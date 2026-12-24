package synth.oscillator;

public class SquareOscillator extends Oscillator {
  private double phase = 0;

  public SquareOscillator(double frequency, double sampleRate) {
    super(frequency, sampleRate);
  }

  @Override
  public void advance() {
    sample = phase < 0.5 ? 1 : -1;

    phase += frequency / sampleRate;

    if (phase >= 1) {
      phase -= 1;
    }
  }

}
