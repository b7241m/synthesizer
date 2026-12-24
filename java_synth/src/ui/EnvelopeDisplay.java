package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;

public class EnvelopeDisplay extends JPanel {
    private double attack;
    private double decay;
    private double sustain;
    private double release;

    private final int margin;

    private final Color graphColor = new Color(70,70,95);

    public EnvelopeDisplay(int width, int height, double attack, double decay, double sustain, double release) {
        this.attack = attack;
        this.decay = decay;
        this.sustain = sustain;
        this.release = release;

        margin = 3;
        this.setPreferredSize(new Dimension(width, height));
        this.setBackground(Color.lightGray);

    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        int width = getWidth();
        int height = getHeight();

        int usableWidth = width - (margin + margin);
        int usableHeight = height - (margin + margin);

        int leftBound = 0 + margin;
        int rightBound = width - margin;
        int topBound = 0 + margin;
        int bottomBound = height - margin;

        double relativeWidth = attack + decay + release + 1;
        double xScaleFactor = (double) usableWidth / relativeWidth;

        double sustainHeight = bottomBound - (sustain * (usableHeight));

        double startX = leftBound;
        double startY = bottomBound;

        double attackX = startX + attack * xScaleFactor;
        double attackY = topBound;

        double decayX = attackX + decay * xScaleFactor;
        double decayY = sustainHeight;

        double sustainX = decayX + xScaleFactor;
        double sustainY = sustainHeight;

        Path2D.Double path = new Path2D.Double();

        path.moveTo(startX, startY);
        path.lineTo(attackX, attackY);
        path.lineTo(decayX, decayY);
        path.lineTo(sustainX, sustainY);
        path.lineTo(rightBound, bottomBound);
        path.closePath();

        g2.setColor(graphColor);
        g2.fill(path);

        g2.dispose();
    }

    public void updateAttack(double attack) {
        this.attack = attack;
        repaint();
    }

    public void updateDecay(double decay) {
        this.decay = decay;
        repaint();
    }

    public void updateSustain(double sustain) {
        this.sustain = sustain;
        repaint();
    }

    public void updateRelease(double release) {
        this.release = release;
        repaint();
    }
}
