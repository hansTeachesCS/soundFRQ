import processing.core.PApplet;
import java.util.Scanner;
import java.io.File;
import java.util.Arrays;

public class Sketch extends PApplet {

    int[] samples;

    // ============ SAMPLE SOLUTION (teacher copy) ============

    // Reads song.txt into samples. Read through it to see how it works.
    public void loadSamples(Scanner input) {
        // The first number in song.txt is the count, so it sets the array's length.
        samples = new int[input.nextInt()];

        // Every number after the count is one sample.
        int i = 0;
        while (input.hasNextInt() && i < samples.length) {
            samples[i] = input.nextInt();
            i++;
        }
    }

    // Paste in your code from paper for the 2011 Sound FRQ.
    public int limitAmplitude(int limit) {
        int count = 0;
        for (int i = 0; i < samples.length; i++) {
            if (samples[i] > limit) {
                samples[i] = limit;
                count++;
            } else if (samples[i] < -limit) {
                samples[i] = -limit;
                count++;
            }
        }
        return count;
    }

    public void trimSilenceFromBeginning() {
        int start = 0;
        while (samples[start] == 0) {
            start++;
        }
        int[] newSamples = new int[samples.length - start];
        for (int i = start; i < samples.length; i++) {
            newSamples[i - start] = samples[i];
        }
        samples = newSamples;
    }

    // Try one change at a time: uncomment a line, run, then check the result
    // in Song to samples, Step 2.
    public void experiment() {
        trimSilenceFromBeginning();
        limitAmplitude(8000);
    }

    // Draws the wave: one vertical line per column, from the lowest
    // to the highest sample in that slice of the array.
    public void draw() {
        background(255);
        stroke(200);
        line(0, height / 2, width, height / 2);
        if (samples == null) {
            return;
        }
        stroke(40, 110, 200);
        int perColumn = samples.length / width + 1;
        for (int x = 0; x < width; x++) {
            int lo = 0;
            int hi = 0;
            for (int i = x * perColumn; i < (x + 1) * perColumn && i < samples.length; i++) {
                lo = Math.min(lo, samples[i]);
                hi = Math.max(hi, samples[i]);
            }
            float yHi = height / 2 - hi / (float) 32768 * (height / 2);
            float yLo = height / 2 - lo / (float) 32768 * (height / 2);
            line(x, yHi, x, yLo);
        }
        noLoop();
    }

    // ======= Everything below is done for you. =======

    public void settings() {
        size(800, 400);
    }

    public void setup() {
        try {
            Scanner input = new Scanner(new File("song.txt"));
            loadSamples(input);
            input.close();
        } catch (Exception e) {
            IO.println("Could not read song.txt: " + e.getMessage());
            return;
        }

        if (samples == null) {
            IO.println("loadSamples hasn't created the array yet.");
            return;
        }

        experiment();
        IO.println(Arrays.toString(samples));
    }
}
