package ui.module;

import synth.SynthConfig;
import ui.EnvelopeDisplay;

import javax.swing.*;

public class EnvelopeModule extends SynthModule {

    private JSlider attackSlider;
    private JSlider decaySlider;
    private JSlider sustainSlider;
    private JSlider releaseSlider;

    private EnvelopeDisplay envelopeDisplay;

    public EnvelopeModule(SynthConfig config) {
        super(config, 425, 285, "ENVELOPE");

        setupComponents();

    }

    private void setupComponents(){

        final double SLIDER_SCALE = 1000.0;

        attackSlider = new JSlider(5, 5000, (int)(config.getEnvelope_attack() * SLIDER_SCALE));
        attackSlider.setFocusable(false);
        attackSlider.addChangeListener(e -> config.setEnvelope_attack((double) attackSlider.getValue() / SLIDER_SCALE));

        decaySlider = new JSlider(5, 5000, (int)(config.getEnvelope_decay() * SLIDER_SCALE));
        decaySlider.setFocusable(false);
        decaySlider.addChangeListener(e -> config.setEnvelope_decay((double) decaySlider.getValue() / SLIDER_SCALE));

        sustainSlider = new JSlider(0, 1000, (int)(config.getEnvelope_sustain() * SLIDER_SCALE));
        sustainSlider.setFocusable(false);
        sustainSlider.addChangeListener(e -> config.setEnvelope_sustain((double) sustainSlider.getValue() / SLIDER_SCALE));

        releaseSlider = new JSlider(5, 5000, (int)(config.getEnvelope_release() * SLIDER_SCALE));
        releaseSlider.setFocusable(false);
        releaseSlider.addChangeListener(e -> config.setEnvelope_release((double) releaseSlider.getValue() / SLIDER_SCALE));

        envelopeDisplay = new EnvelopeDisplay(200, 125, config.getEnvelope_attack(), config.getEnvelope_decay(), config.getEnvelope_sustain(), config.getEnvelope_release());
        attackSlider.addChangeListener(e -> envelopeDisplay.updateAttack((double) attackSlider.getValue() / SLIDER_SCALE));
        decaySlider.addChangeListener(e -> envelopeDisplay.updateDecay((double) decaySlider.getValue() / SLIDER_SCALE));
        sustainSlider.addChangeListener(e -> envelopeDisplay.updateSustain((double) sustainSlider.getValue() / SLIDER_SCALE));
        releaseSlider.addChangeListener(e -> envelopeDisplay.updateRelease((double) releaseSlider.getValue() / SLIDER_SCALE));

        content.add(createLabeledSlider(attackSlider, "attack:", 1/SLIDER_SCALE, "s"));
        content.add(createLabeledSlider(decaySlider, "decay:", 1/SLIDER_SCALE, "s"));
        content.add(createLabeledSlider(sustainSlider, "sustain:", (double) 1 /sustainSlider.getMaximum(), "%"));
        content.add(createLabeledSlider(releaseSlider, "release:", 1/SLIDER_SCALE, "s"));
        content.add(envelopeDisplay);

    }
}
