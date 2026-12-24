package synth;

import synth.effects.DistortionGenerator;
import synth.effects.EchoGenerator;
import synth.envelope.Envelope;
import synth.envelope.EnvelopeState;
import synth.filter.LowPassFilter;
import synth.oscillator.*;
import util.MidiConverter;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;

public class Synth {
  private final float sampleRate;
  private double sample = 0.0;

  private final LowPassFilter lowPassFilter;
  private final DistortionGenerator distortionGenerator;
  private final EchoGenerator echoGenerator;
  private final ArrayList<Voice> voices;

  private final ConcurrentLinkedQueue<Integer> scheduledNoteActions = new ConcurrentLinkedQueue<>();

  private final SynthConfig config;

  public Synth(float sampleRate, SynthConfig config) {
    this.sampleRate = sampleRate;
    this.config = config;

    voices =  new ArrayList<>();
    lowPassFilter = new LowPassFilter(config.getFilter_cutoffFrequency(), sampleRate);
    distortionGenerator = new DistortionGenerator(config.getDistortion());
    echoGenerator = new EchoGenerator(sampleRate, config.getEcho_level(), config.getEcho_time(), config.getEcho_repeatLevel());
  }

  public void scheduleNoteOn(int midiNote){
    scheduledNoteActions.offer(midiNote);
  }

  public void scheduleNoteOff(int midiNote){
    scheduledNoteActions.offer(-midiNote);
  }

  private void noteOn(int midiNote) {
    Envelope envelope = new Envelope(config.getEnvelope_attack(), config.getEnvelope_decay(), config.getEnvelope_sustain(), config.getEnvelope_release(), sampleRate);
    Oscillator primaryOscillator;
    Oscillator secondaryOscillator;
    Oscillator lowFrequencyOscillator;
    double frequency = MidiConverter.getFrequency(midiNote);

    switch (config.getOscillator_primaryWaveform()){
        case SINE -> primaryOscillator = new SineOscillator(frequency, sampleRate);
        case SAW -> primaryOscillator = new SawOscillator(frequency, sampleRate);
        case TRI -> primaryOscillator = new TriOscillator(frequency, sampleRate);
        case null, default -> primaryOscillator = new SquareOscillator(frequency, sampleRate);
    }

    switch (config.getOscillator_secondaryWaveform()){
      case SINE -> secondaryOscillator = new SineOscillator(frequency, sampleRate);
      case SAW -> secondaryOscillator = new SawOscillator(frequency, sampleRate);
      case TRI -> secondaryOscillator = new TriOscillator(frequency, sampleRate);
      case null, default -> secondaryOscillator = new SquareOscillator(frequency, sampleRate);
    }

    switch (config.getLfo_waveform()){
      case SINE -> lowFrequencyOscillator = new SineOscillator(config.getLfo_frequency(), sampleRate);
      case SAW -> lowFrequencyOscillator = new SawOscillator(config.getLfo_frequency(), sampleRate);
      case TRI -> lowFrequencyOscillator = new TriOscillator(config.getLfo_frequency(), sampleRate);
      case null, default -> lowFrequencyOscillator = new SquareOscillator(config.getLfo_frequency(), sampleRate);
    }

    Voice voice = new Voice(envelope, primaryOscillator, secondaryOscillator, lowFrequencyOscillator, config.getOscillator_blend(), config.getOscillator_noise(), config.getLfo_oscillatorFrequencyMod(), config.getLfo_amplitudeMod(), config.getEnvelope_oscillatorFrequencyMod());

    voices.add(voice);
    voice.getEnvelope().noteOn();
  }

  private void noteOff(int midiNote) {
    Voice latestNote = null;
    for (Voice voice : voices) {
      if (voice.getBaseFrequency() == MidiConverter.getFrequency(midiNote)
          && voice.getEnvelope().getState() != EnvelopeState.RELEASE &&
          voice.getEnvelope().getState() != EnvelopeState.IDLE) {
        latestNote = voice;
      }
    }
    if (latestNote != null) {
      latestNote.getEnvelope().noteOff();
    }

  }

  public void advance() {
    sample = 0.0;
    //create scheduled notes
    while (!scheduledNoteActions.isEmpty()){
      int noteAction = scheduledNoteActions.poll();

      if(noteAction >= 0){
        noteOn(noteAction);
      }
      else{
        noteOff(-noteAction);
      }
    }

    //remove inactive notes
    voices.removeIf(voice -> voice.getEnvelope().getState() == EnvelopeState.IDLE);

    //get modulating envelope and LFO sample
    double modulatingEnvelopeSample = 0;
    double modulatingLfoSample = 0;
    if(!voices.isEmpty()){
      Voice lastNote = voices.getLast();
      modulatingEnvelopeSample = (lastNote.getEnvelope().getSample() - 0.5) * 2;
      modulatingLfoSample = lastNote.getLfo().getSample();
    }

    distortionGenerator.setDistortion(config.getDistortion());
    //process oscillators
    for (Voice voice : voices) {
      voice.advance();
      //distort
      double distorted = distortionGenerator.process(voice.getSample());
      sample += distorted;
    }

    //modulate and process filter
    double filterModulation = (config.getFilter_cutoffFrequency() * modulatingLfoSample * config.getLfo_lpfCutoffMod()) + (config.getFilter_cutoffFrequency() * modulatingEnvelopeSample * config.getEnvelope_lpfCutoffMod());
    double filterCutoff = Math.clamp(config.getFilter_cutoffFrequency() + filterModulation, 20.0, 20000.0);
    lowPassFilter.setCutoffFrequency(filterCutoff);
    sample = lowPassFilter.process(sample);

    //apply global amplitude
    sample *= config.getAmplitude();
    sample /= 7;

    //echo
    echoGenerator.setLevel(config.getEcho_level());
    echoGenerator.setTime(config.getEcho_time());
    echoGenerator.setRepeatLevel(config.getEcho_repeatLevel());
    sample = echoGenerator.process(sample);

    //clamp for safety
    sample = Math.clamp(sample, -1, 1);

  }

  public double getSample(){
    return sample;
  }
}
