package ui.module;

import synth.SynthConfig;
import synth.oscillator.Waveform;

import javax.swing.*;

public class LfoModule extends SynthModule {

    private JSlider frequencySlider;

    private JComboBox<Waveform> waveformSelect;

    public LfoModule(SynthConfig config) {
        super(config, 425, 125, "LFO");

        setupComponents();

    }

    private void setupComponents(){

        final double SLIDER_SCALE = 100;

        frequencySlider = new JSlider(1, 2000, (int)(config.getLfo_frequency() * SLIDER_SCALE));
        frequencySlider.setFocusable(false);
        frequencySlider.addChangeListener(e -> config.setLfo_frequency((double) frequencySlider.getValue() / SLIDER_SCALE));

        waveformSelect = new JComboBox<>(new Waveform[]{Waveform.SINE, Waveform.SAW, Waveform.TRI, Waveform.SQUARE});
        waveformSelect.setFocusable(false);
        waveformSelect.setSelectedItem(Waveform.SINE);
        waveformSelect.addActionListener(e -> {config.setLfo_waveform((Waveform) waveformSelect.getSelectedItem());});

        content.add(createLabeledSlider(frequencySlider, "rate:", 1/SLIDER_SCALE, "Hz"));
        content.add(createLabeledComponent(waveformSelect, "waveform:"));
    }
}
