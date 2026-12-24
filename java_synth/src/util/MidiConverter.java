package util;

public class MidiConverter {
  private MidiConverter(){}

  public static double getFrequency(int midiNote) {
    return 440.0 * Math.pow(2.0, (midiNote - 69) / 12.0);
  }
}
