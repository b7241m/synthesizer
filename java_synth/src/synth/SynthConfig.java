package synth;

import synth.oscillator.Waveform;

public class SynthConfig {
  private volatile double envelope_attack;
  private volatile double envelope_decay;
  private volatile double envelope_sustain;
  private volatile double envelope_release;
  private volatile double envelope_oscillatorFrequencyMod;
  private volatile double envelope_lpfCutoffMod;

  private volatile double filter_cutoffFrequency;

  private volatile double distortion;

  private volatile Waveform oscillator_primaryWaveform;
  private volatile Waveform oscillator_secondaryWaveform;
  private volatile double oscillator_blend;
  private volatile double oscillator_noise;

  private volatile double lfo_frequency;
  private volatile Waveform lfo_waveform;
  private volatile double lfo_amplitudeMod;
  private volatile double lfo_oscillatorFrequencyMod;
  private volatile double lfo_lpfCutoffMod;

  private volatile double amplitude;

  private volatile double echo_level;
  private volatile double echo_time;
  private volatile double echo_repeatLevel;

  public SynthConfig() {
    envelope_attack = 0.010;
    envelope_decay = 0.005;
    envelope_sustain = 1;
    envelope_release = 0.010;
    envelope_oscillatorFrequencyMod = 0;
    envelope_lpfCutoffMod = 0;

    filter_cutoffFrequency = 5000;

    distortion = 0;

    oscillator_primaryWaveform = Waveform.SINE;
    oscillator_secondaryWaveform = Waveform.SQUARE;
    oscillator_blend = 0;
    oscillator_noise = 0;

    lfo_frequency = 1;
    lfo_waveform = Waveform.SINE;
    lfo_amplitudeMod = 0;
    lfo_oscillatorFrequencyMod = 0;
    lfo_lpfCutoffMod = 0;

    amplitude = 1;

    echo_level = 0;
    echo_time = 0.5;
    echo_repeatLevel = 0.35;
  }

  public double getEnvelope_attack() {
    return envelope_attack;
  }

  public void setEnvelope_attack(double envelope_attack) {
    this.envelope_attack = envelope_attack;
  }

  public double getEnvelope_decay() {
    return envelope_decay;
  }

  public void setEnvelope_decay(double envelope_decay) {
    this.envelope_decay = envelope_decay;
  }

  public double getEnvelope_sustain() {
    return envelope_sustain;
  }

  public void setEnvelope_sustain(double envelope_sustain) {
    this.envelope_sustain = envelope_sustain;
  }

  public double getEnvelope_release() {
    return envelope_release;
  }

  public void setEnvelope_release(double envelope_release) {
    this.envelope_release = envelope_release;
  }

  public double getEnvelope_oscillatorFrequencyMod() {
    return envelope_oscillatorFrequencyMod;
  }

  public void setEnvelope_oscillatorFrequencyMod(double envelope_oscillatorFrequencyMod) {
    this.envelope_oscillatorFrequencyMod = envelope_oscillatorFrequencyMod;
  }

  public double getEnvelope_lpfCutoffMod() {
    return envelope_lpfCutoffMod;
  }

  public void setEnvelope_lpfCutoffMod(double envelope_lpfCutoffMod) {
    this.envelope_lpfCutoffMod = envelope_lpfCutoffMod;
  }

  public double getFilter_cutoffFrequency() {
    return filter_cutoffFrequency;
  }

  public void setFilter_cutoffFrequency(double filter_cutoffFrequency) {
    this.filter_cutoffFrequency = filter_cutoffFrequency;
  }

  public double getDistortion() {
    return distortion;
  }

  public void setDistortion(double distortion) {
    this.distortion = distortion;
  }

  public Waveform getOscillator_primaryWaveform() {
    return oscillator_primaryWaveform;
  }

  public void setOscillator_primaryWaveform(Waveform oscillator_primaryWaveform) {
    this.oscillator_primaryWaveform = oscillator_primaryWaveform;
  }

  public Waveform getOscillator_secondaryWaveform() {
    return oscillator_secondaryWaveform;
  }

  public void setOscillator_secondaryWaveform(Waveform oscillator_secondaryWaveform) {
    this.oscillator_secondaryWaveform = oscillator_secondaryWaveform;
  }

  public double getOscillator_blend() {
    return oscillator_blend;
  }

  public void setOscillator_blend(double oscillator_blend) {
    this.oscillator_blend = oscillator_blend;
  }

  public double getOscillator_noise() {
    return oscillator_noise;
  }

  public void setOscillator_noise(double oscillator_noise) {
    this.oscillator_noise = oscillator_noise;
  }

  public double getLfo_frequency() {
    return lfo_frequency;
  }

  public void setLfo_frequency(double lfo_frequency) {
    this.lfo_frequency = lfo_frequency;
  }

  public Waveform getLfo_waveform() {
    return lfo_waveform;
  }

  public void setLfo_waveform(Waveform lfo_waveform) {
    this.lfo_waveform = lfo_waveform;
  }

  public double getLfo_amplitudeMod() {
    return lfo_amplitudeMod;
  }

  public void setLfo_amplitudeMod(double lfo_amplitudeMod) {
    this.lfo_amplitudeMod = lfo_amplitudeMod;
  }

  public double getLfo_oscillatorFrequencyMod() {
    return lfo_oscillatorFrequencyMod;
  }

  public void setLfo_oscillatorFrequencyMod(double lfo_oscillatorFrequencyMod) {
    this.lfo_oscillatorFrequencyMod = lfo_oscillatorFrequencyMod;
  }

  public double getLfo_lpfCutoffMod() {
    return lfo_lpfCutoffMod;
  }

  public void setLfo_lpfCutoffMod(double lfo_lpfCutoffMod) {
    this.lfo_lpfCutoffMod = lfo_lpfCutoffMod;
  }

  public double getAmplitude() {
    return amplitude;
  }

  public void setAmplitude(double amplitude) {
    this.amplitude = amplitude;
  }

  public double getEcho_level() {
    return echo_level;
  }

  public void setEcho_level(double echo_level) {
    this.echo_level = echo_level;
  }

  public double getEcho_time() {
    return echo_time;
  }

  public void setEcho_time(double echo_time) {
    this.echo_time = echo_time;
  }

  public double getEcho_repeatLevel() {
    return echo_repeatLevel;
  }

  public void setEcho_repeatLevel(double echo_repeatLevel) {
    this.echo_repeatLevel = echo_repeatLevel;
  }
}
