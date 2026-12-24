package synth.envelope;

public class Envelope {

  private final double attack;
  private final double decay;
  private final double sustain;
  private final double release;

  private final double sampleRate;
  private double sample = 0;

  private EnvelopeState state = EnvelopeState.IDLE;
  private double released;

  public Envelope(double attack, double decay, double sustain, double release, double sampleRate) {
    this.attack = attack;
    this.decay = decay;
    this.sustain = sustain;
    this.release = release;
    this.sampleRate = sampleRate;
  }

  public void advance() { //attack, decay or release must never be 0 to avoid popping
    if (state == EnvelopeState.ATTACK) {
      sample += (1 / sampleRate) / attack;
      if (sample >= 1) {
        sample = 1;
        state = EnvelopeState.DECAY;
      }
    } else if (state == EnvelopeState.DECAY) {
      sample -= ((1 - sustain) / sampleRate) / decay;
      if (sample <= sustain) {
        sample = sustain;
        state = EnvelopeState.SUSTAIN;
      }
    } else if (state == EnvelopeState.RELEASE) {
      sample -= (released / sampleRate) / release;
      if (sample <= 0) {
        sample = 0;
        state = EnvelopeState.IDLE;
      }
    }
  }

  public void noteOn() {
    state = EnvelopeState.ATTACK;
  }

  public void noteOff() {
    state = EnvelopeState.RELEASE;
    released = sample;
  }

  public EnvelopeState getState() {
    return state;
  }

  public double getSample() {
    return sample;
  }
}
