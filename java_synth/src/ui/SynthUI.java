package ui;

import synth.SynthConfig;
import ui.module.*;

import javax.swing.*;
import java.awt.*;

public class SynthUI extends JFrame {
  private final SynthConfig config;

  private final Color backgroundColor = new Color(200,200,200);

  private JPanel mainPanel;

  private SynthModule oscModule;
  private SynthModule lfoModule;
  private SynthModule envelopeModule;
  private SynthModule filterModule;
  private SynthModule amplitudeModule;
  private SynthModule effectsModule;

  public SynthUI(SynthConfig config) {
    this.config = config;

    this.setTitle("java_synth");
    this.setResizable(false);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    setupComponents();

    this.add(mainPanel);

    this.setVisible(true);
    this.setFocusable(true);
    this.pack();
  }

  private void setupComponents() {

    mainPanel = new JPanel();
    mainPanel.setPreferredSize(new Dimension(900, 570));
    mainPanel.setLayout(new FlowLayout());
    mainPanel.setBackground(backgroundColor);

    oscModule = new OscModule(config);
    envelopeModule = new EnvelopeModule(config);
    filterModule = new FilterModule(config);
    lfoModule = new LfoModule(config);
    amplitudeModule = new AmplitudeModule(config);
    effectsModule = new EchoModule(config);

    mainPanel.add(oscModule);
    mainPanel.add(envelopeModule);
    mainPanel.add(filterModule);
    mainPanel.add(lfoModule);
    mainPanel.add(amplitudeModule);
    mainPanel.add(effectsModule);
  }

}
