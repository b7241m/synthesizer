package ui.module;

import synth.SynthConfig;

import javax.swing.*;

public class EchoModule extends SynthModule{

    private JSlider levelSlider;
    private JSlider timeSlider;
    private JSlider repeatLevelSlider;

    public EchoModule(SynthConfig config) {
        super(config, 425, 125, "ECHO");

        setupComponents();

    }

    private void setupComponents(){

        double SLIDER_SCALE = 1000.0;

        levelSlider = new JSlider(0, 1000, (int)(config.getEcho_level() * SLIDER_SCALE));
        levelSlider.setFocusable(false);
        levelSlider.addChangeListener(e -> config.setEcho_level((double) levelSlider.getValue() / SLIDER_SCALE));

        timeSlider = new JSlider(1, 1000, (int)(config.getEcho_time() * SLIDER_SCALE));
        timeSlider.setFocusable(false);
        timeSlider.addChangeListener(e -> config.setEcho_time((double) timeSlider.getValue() / SLIDER_SCALE));

        repeatLevelSlider = new JSlider(0, 900, (int)(config.getEcho_repeatLevel() * SLIDER_SCALE));
        repeatLevelSlider.setFocusable(false);
        repeatLevelSlider.addChangeListener(e -> config.setEcho_repeatLevel((double) repeatLevelSlider.getValue() / SLIDER_SCALE));

        content.add(createLabeledSlider(levelSlider, "echo level:", 1/SLIDER_SCALE, "%"));
        content.add(createLabeledSlider(timeSlider, "echo time:", 1/SLIDER_SCALE, "s"));
        content.add(createLabeledSlider(repeatLevelSlider, "echo repeat level:", 1 /SLIDER_SCALE, "%"));


    }
}
