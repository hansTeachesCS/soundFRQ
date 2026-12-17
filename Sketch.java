import processing.core.PApplet;
import java.util.Scanner;
import java.io.File;

public class Sketch extends PApplet {

    int[] samples;

    // ==================== YOUR CODE ====================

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

    // Paste in your methods from the 2011 Sound FRQ.
    public int limitAmplitude(int limit) {

        return 0; // replace this line
    }

    public void trimSilenceFromBeginning() {

    }

    // Try one change at a time. Uncomment a line, run, and listen to the result.
    public void experiment() {
        // trimSilenceFromBeginning();
        // IO.println("Values changed: " + limitAmplitude(8000));
    }

    // TODO: Print samples 20 per line, with a space between values,
    // so you can copy the console into the Song to samples page.
    public void printSamples() {

    }

    // Optional: show your song on the canvas.
    public void draw() {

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

        IO.println("Loaded " + samples.length + " samples.");
        experiment();
        IO.println("Now holding " + samples.length + " samples.");
        printSamples();
    }
}
