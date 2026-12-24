package ui.module;

import synth.SynthConfig;

import javax.swing.*;

public class FilterModule extends SynthModule {

    private JSlider cutoffSlider;

    private JSlider envelopeModSlider;
    private JSlider lfoModSlider;

    public FilterModule(SynthConfig config) {
        super(config, 425, 125, "LPF");

        setupComponents();

    }

    private void setupComponents(){
        final double SLIDER_SCALE = 1000.0;

        cutoffSlider = new JSlider(80, 20000, (int)(config.getFilter_cutoffFrequency() * 4));
        cutoffSlider.setFocusable(false);
        cutoffSlider.addChangeListener(e -> config.setFilter_cutoffFrequency((double) cutoffSlider.getValue() / 4));

        envelopeModSlider = new JSlider(0, 1000, (int)(config.getEnvelope_lpfCutoffMod() * SLIDER_SCALE));
        envelopeModSlider.setFocusable(false);
        envelopeModSlider.addChangeListener(e -> config.setEnvelope_lpfCutoffMod((double) envelopeModSlider.getValue() / SLIDER_SCALE));

        lfoModSlider = new JSlider(0, 1000, (int)(config.getLfo_lpfCutoffMod() * SLIDER_SCALE));
        lfoModSlider.setFocusable(false);
        lfoModSlider.addChangeListener(e -> config.setLfo_lpfCutoffMod((double) lfoModSlider.getValue() / SLIDER_SCALE));

        content.add(createLabeledSlider(cutoffSlider, "filter cutoff:", (double) 1 /4, "Hz"));
        content.add(createLabeledSlider(envelopeModSlider, "filter modulation (envelope):", 1/SLIDER_SCALE, "%"));
        content.add(createLabeledSlider(lfoModSlider, "filter modulation (LFO):", 1 /SLIDER_SCALE, "%"));
    }
}
