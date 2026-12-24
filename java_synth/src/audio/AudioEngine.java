package audio;

import synth.Synth;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;

public class AudioEngine extends Thread {
  private final float sampleRate;
  private final Synth synth;
  private final AudioFormat format;

  public AudioEngine(float sampleRate, Synth synth) {
    this.sampleRate = sampleRate;
    this.synth = synth;
    format = new AudioFormat(
        sampleRate,
        16,
        1,
        true,
        false
    );
  }

  public void run() {

    SourceDataLine line = null;
    try {
      line = AudioSystem.getSourceDataLine(format);
      line.open(format, 1024);
      line.start();


      while (true) {
        byte[] buffer = new byte[1024];

        for (int i = 0; i < buffer.length; i += 2) {

          synth.advance();
          double value = synth.getSample();

          short sample =
              (short) (value * Short.MAX_VALUE);

          buffer[i] =
              (byte) (sample & 0xff);

          buffer[i + 1] =
              (byte) ((sample >> 8) & 0xff);

        }
        line.write(buffer, 0, buffer.length);

      }
    } catch (LineUnavailableException e) {
      throw new RuntimeException(e);
    } finally {
      line.close();
    }

  }

}
