package ui.module;

import synth.SynthConfig;

import javax.swing.*;

public class AmplitudeModule extends SynthModule {

    private JSlider amplitudeSlider;

    private JSlider lfoModSlider;

    public AmplitudeModule(SynthConfig config) {
        super(config, 425, 125, "AMPLITUDE");

        setupComponents();

    }

    private void setupComponents(){
        final double SLIDER_SCALE = 1000.0;

        amplitudeSlider = new JSlider(0, 1000, (int)(config.getAmplitude() * SLIDER_SCALE));
        amplitudeSlider.setFocusable(false);
        amplitudeSlider.addChangeListener(e -> config.setAmplitude((double) amplitudeSlider.getValue() / SLIDER_SCALE));

        lfoModSlider = new JSlider(0, 1000, (int)(config.getLfo_amplitudeMod() * SLIDER_SCALE));
        lfoModSlider.setFocusable(false);
        lfoModSlider.addChangeListener(e -> config.setLfo_amplitudeMod((double) lfoModSlider.getValue() / SLIDER_SCALE));

        content.add(createLabeledSlider(amplitudeSlider, "amplitude:", 1 /SLIDER_SCALE, "%"));
        content.add(createLabeledSlider(lfoModSlider, "amplitude modulation (LFO):", 1 /SLIDER_SCALE, "%"));
    }
}
