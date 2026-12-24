import audio.AudioEngine;
import synth.Synth;
import synth.SynthConfig;
import ui.SynthUI;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class SynthApp implements KeyListener {

  private final SynthConfig config;
  private final Synth synth;
  private final AudioEngine engine;
  private final SynthUI ui;
  private final Set<Integer> heldKeys = new HashSet<>();

  //TODO create better synth input
  private final int[] keys = new int[]{65, 83, 68, 70, 71, 72, 74, 75, 76};
  Map<Integer, Integer> keysToNotes = new HashMap<>();

  public static void main(String[] args) {
    new SynthApp();
  }

  public SynthApp() {
    float sampleRate = 44100;

    keysToNotes.put(65, 60);//middle C
    keysToNotes.put(83, 62);//D
    keysToNotes.put(68, 64);//E
    keysToNotes.put(70, 65);//F
    keysToNotes.put(71, 67);//G
    keysToNotes.put(72, 69);//A
    keysToNotes.put(74, 71);//B

    config = new SynthConfig();
    synth = new Synth(sampleRate, config);
    engine = new AudioEngine(sampleRate, synth);
    ui = new SynthUI(config);

    ui.addKeyListener(this);
    ui.setFocusable(true);
    ui.requestFocusInWindow();
    ui.setLayout(null);
    ui.doLayout();

    engine.start();
  }

  @Override
  public void keyTyped(KeyEvent e) {

  }

  @Override
  public void keyPressed(KeyEvent e) {
    int keyCode = e.getKeyCode();

    if(heldKeys.add(keyCode) && keysToNotes.containsKey(keyCode)){
      synth.scheduleNoteOn(keysToNotes.get(keyCode));
    }
  }

  @Override
  public void keyReleased(KeyEvent e) {
    int keyCode = e.getKeyCode();

    if (heldKeys.remove(keyCode) && keysToNotes.containsKey(keyCode)) {
      synth.scheduleNoteOff(keysToNotes.get(keyCode));
    }
  }
}
