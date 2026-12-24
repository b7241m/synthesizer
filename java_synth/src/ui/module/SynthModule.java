package ui.module;

import synth.SynthConfig;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public abstract class SynthModule extends JPanel {

    protected final SynthConfig config;

    protected final JPanel topBar;
    protected final JPanel content;

    protected Font titleFont = new Font(Font.DIALOG, Font.ITALIC, 14);

    protected Color topBarColor = Color.GRAY;

    public SynthModule(SynthConfig config, int width, int height, String titleText) {
        this.config = config;
        this.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 0));
        this.setPreferredSize(new Dimension(width, height));

        int topBarHeight = 28;

        this.topBar = new JPanel(new FlowLayout(FlowLayout.CENTER));
        topBar.setPreferredSize(new Dimension(width, topBarHeight));
        topBar.setBackground(topBarColor);
        Label titleLabel = new Label(titleText, Label.CENTER);
        titleLabel.setFont(titleFont);
        topBar.add(titleLabel);

        this.content = new JPanel(new FlowLayout(FlowLayout.TRAILING));
        content.setPreferredSize(new Dimension(width, height-topBarHeight));

        this.add(topBar);
        this.add(content);
    }

    protected JPanel createLabeledComponent(JComponent component, String label){
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEADING));

        JLabel jlabel = new JLabel(label);

        panel.add(jlabel);
        panel.add(component);

        return panel;
    }

    //TODO delete this and find a better solution

    protected JPanel createLabeledSlider(JSlider slider, String label, double multiplier, String suffix) {
        JPanel panel = createLabeledComponent(slider, label);

        JLabel valueLabel = new JLabel(String.format("%.3f", slider.getValue() * multiplier)
                 + suffix);

        slider.addChangeListener(e -> valueLabel.setText(String.format("%.3f", slider.getValue() * multiplier)
                + suffix));

        panel.add(valueLabel);

        return panel;
    }
}
