package ui.module;

import synth.SynthConfig;
import synth.oscillator.Waveform;

import javax.swing.*;

public class OscModule extends SynthModule {

    private JComboBox primaryWaveformSelect;
    private JComboBox secondaryWaveformSelect;

    private JSlider oscillatorBlendSlider;

    private JSlider envelopeModSlider;
    private JSlider lfoModSlider;

    private JSlider noiseSlider;

    private JSlider distortionSlider;

    public OscModule(SynthConfig config) {
        super(config, 425, 285, "OSC");

        setupComponents();

    }

    private void setupComponents(){

        final double SLIDER_SCALE = 1000.0;

        primaryWaveformSelect = new JComboBox<>(new Waveform[]{Waveform.SINE, Waveform.SAW, Waveform.TRI, Waveform.SQUARE});
        primaryWaveformSelect.setFocusable(false);
        primaryWaveformSelect.setSelectedItem(Waveform.SINE);
        primaryWaveformSelect.addActionListener(e -> {config.setOscillator_primaryWaveform((Waveform) primaryWaveformSelect.getSelectedItem());});

        secondaryWaveformSelect = new JComboBox<>(new Waveform[]{Waveform.SINE, Waveform.SAW, Waveform.TRI, Waveform.SQUARE});
        secondaryWaveformSelect.setFocusable(false);
        secondaryWaveformSelect.setSelectedItem(Waveform.SQUARE);
        secondaryWaveformSelect.addActionListener(e -> config.setOscillator_secondaryWaveform((Waveform) secondaryWaveformSelect.getSelectedItem()));

        oscillatorBlendSlider = new JSlider(0, 1000, (int)(config.getOscillator_blend() * SLIDER_SCALE));
        oscillatorBlendSlider.setFocusable(false);
        oscillatorBlendSlider.addChangeListener(e -> config.setOscillator_blend((double) oscillatorBlendSlider.getValue() / SLIDER_SCALE));

        envelopeModSlider = new JSlider(0, 12000, (int)(config.getEnvelope_oscillatorFrequencyMod() * SLIDER_SCALE));
        envelopeModSlider.setFocusable(false);
        envelopeModSlider.addChangeListener(e -> config.setEnvelope_oscillatorFrequencyMod((double) envelopeModSlider.getValue() / SLIDER_SCALE));

        lfoModSlider = new JSlider(0, 12000, (int)(config.getLfo_oscillatorFrequencyMod() * SLIDER_SCALE));
        lfoModSlider.setFocusable(false);
        lfoModSlider.addChangeListener(e -> config.setLfo_oscillatorFrequencyMod((double) lfoModSlider.getValue() / SLIDER_SCALE));

        noiseSlider = new JSlider(0, 1000, (int)(config.getOscillator_noise() * SLIDER_SCALE));
        noiseSlider.setFocusable(false);
        noiseSlider.addChangeListener(e -> config.setOscillator_noise((double) noiseSlider.getValue() / SLIDER_SCALE));

        distortionSlider = new JSlider(0, 5000, (int)(config.getDistortion() * SLIDER_SCALE));
        distortionSlider.setFocusable(false);
        distortionSlider.addChangeListener(e -> config.setDistortion((double) distortionSlider.getValue() / SLIDER_SCALE));

        content.add(createLabeledComponent(primaryWaveformSelect, "primary waveform:"));
        content.add(createLabeledComponent(secondaryWaveformSelect, "secondary waveform:"));
        content.add(createLabeledSlider(oscillatorBlendSlider, "oscillator blend:", (double) 1 /oscillatorBlendSlider.getMaximum(), "%"));
        content.add(createLabeledSlider(envelopeModSlider, "pitch modulation (envelope):", (double) 1/envelopeModSlider.getMaximum(), "%"));
        content.add(createLabeledSlider(lfoModSlider, "pitch modulation (LFO):", (double) 1 /lfoModSlider.getMaximum(), "%"));
        content.add(createLabeledSlider(noiseSlider, "noise:", (double) 1 /noiseSlider.getMaximum(), "%"));
        content.add(createLabeledSlider(distortionSlider, "distortion:", 1/SLIDER_SCALE, "%"));
    }
}
