package synth;

import synth.envelope.Envelope;
import synth.effects.NoiseGenerator;
import synth.oscillator.Oscillator;

public class Voice {
  private final Envelope envelope;
  private final Oscillator primaryOscillator;
  private final Oscillator secondaryOscillator;

  private final double oscillatorBlend;

  private final NoiseGenerator noiseGenerator;
  private final double noiseAmount;

  private final Oscillator lfo;

  private final double lfoPitchModulation;
  private final double lfoAmplitudeModulation;
  private final double envelopePitchModulation;

  private double sample;

  public Voice(Envelope envelope, Oscillator primaryOscillator, Oscillator secondaryOscillator, Oscillator lfo, double oscillatorBlend, double noiseAmount, double lfoPitchModulation, double lfoAmplitudeModulation, double envelopePitchModulation) {
    this.envelope = envelope;
    this.primaryOscillator = primaryOscillator;
    this.secondaryOscillator = secondaryOscillator;
    this.lfo = lfo;
    this.oscillatorBlend = oscillatorBlend;
    this.noiseAmount = noiseAmount;
    this.lfoPitchModulation = lfoPitchModulation;
    this.lfoAmplitudeModulation = lfoAmplitudeModulation;
    this.envelopePitchModulation = envelopePitchModulation;
    noiseGenerator = new NoiseGenerator();
  }

  public void advance() {
    envelope.advance();
    lfo.advance();
    //modulate frequency
    double lfoSemitoneOffset = lfoPitchModulation * lfo.getSample();
    double envelopeSemiToneOffset = envelopePitchModulation * envelope.getSample();
    double pitchMultiplier = Math.pow(2.0, lfoSemitoneOffset / 12.0) * Math.pow(2.0, envelopeSemiToneOffset / 12.0);
    double modulatedFrequency = Math.max(1.0, primaryOscillator.getBaseFrequency() * pitchMultiplier);
    primaryOscillator.setFrequency(modulatedFrequency);
    secondaryOscillator.setFrequency(modulatedFrequency);

    //modulate and process amplitude


    primaryOscillator.advance();
    secondaryOscillator.advance();
    noiseGenerator.advance();

    //crossfade
    double modifiedSample = (primaryOscillator.getSample() * (1 - oscillatorBlend)) + (secondaryOscillator.getSample() * oscillatorBlend);

    //add noise
    modifiedSample = modifiedSample + (noiseGenerator.getSample() * noiseAmount);

    //modulate amplitude
    double amplitude = 1.0 + (lfoAmplitudeModulation * lfo.getSample());
    modifiedSample *= amplitude;
    modifiedSample *= envelope.getSample();

    sample = modifiedSample;
  }

  public double getSample(){
    return sample;
  }

  public double getBaseFrequency(){
    return primaryOscillator.getBaseFrequency();
  }

  public Envelope getEnvelope() {
    return envelope;
  }

  public Oscillator getLfo(){
    return lfo;
  }
}
