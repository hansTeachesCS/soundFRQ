# Song to Samples: Run Your FRQ Code on a Real Song

On paper, you wrote two methods from the **2011 AP Computer Science A free-response question 1 (Sound)**:

- `limitAmplitude(int limit)` caps every sample beyond ±limit and returns how many it changed.
- `trimSilenceFromBeginning()` removes the leading zeros and makes `samples` refer to a shorter array.

The FRQ used arrays of 14 and 16 values. A real song has thousands of samples every second. In this project you load a clip of a song into your own `int[]`, run your FRQ methods on it, and **hear** what your code did.

**Tool:** [Song to samples](https://claude.ai/artifact/7BAuFyqiaL5qtkw7FghMvk)

## How the pieces fit

```
song  →  Song to samples (Step 1)  →  song.txt  →  your Java code  →  console  →  Song to samples (Step 2)  →  listen
```

## Step 1: Turn a song into numbers

1. Open **Song to samples**.
2. Load an audio file (MP3, WAV or M4A), or click **Use the sample song (Jingle Bells)**. Streaming apps like Spotify don't give you a file, so use a song you own or one from a free music library.
3. Drag the slider to pick your clip. Keep it short: 4 seconds is a good start.
4. Choose **8,000** samples per second. Leave **First line is the count** checked.
5. Click **Make numbers**, then **Copy numbers**.

The first number is the count. A 4-second clip at 8,000 samples per second holds 4 × 8,000 = 32,000 samples.

## Step 2: Load the song into an array

1. In PickCode, open the starter code and create a file named `song.txt`.
2. Paste your numbers into `song.txt`.
3. Finish `loadSamples`:
   - **TODO 1:** Read the count and create `samples` with that length.
   - **TODO 2:** Use a loop to fill `samples` with the rest of the numbers.
4. Run it. The console should say `Loaded 32000 samples.`

## Step 3: Run your FRQ methods

1. Paste your `limitAmplitude` and `trimSilenceFromBeginning` code into the starter.
2. In `experiment()`, uncomment **one** line at a time and run.
3. Check the console:
   - `trimSilenceFromBeginning` should lower the count. With the Jingle Bells sample at 8,000 samples per second, it drops from 32,000 to 24,000.
   - `limitAmplitude(8000)` should report how many values it changed.

## Step 4: Print the array and listen

1. Finish **TODO 3**, `printSamples`: print 20 values per line with a space between them.
2. Run it, then copy all of the console output after `Now holding ... samples.`
3. In **Song to samples, Step 2**, paste it into **Edited by your code**.
4. Click **Play original**, then **Play edited**. Compare the waves.

## Things to try

- **Limits:** Try `limitAmplitude(16000)`, `8000`, `2000` and `500`. When does the song start to sound distorted? What do the flat tops on the wave mean?
- **Silence:** Use your own song. Does `trimSilenceFromBeginning` remove anything? Real recordings rarely start with exact zeros. How would you change the method to treat "very quiet" as silence?
- **Sample rate:** Make the same clip at 4,000 and 16,000 samples per second. How does the array size change? How does the sound change?

## Why this matters

Streaming services and space telescopes send huge amounts of data, so they **compress** it to make it smaller.

- Trimming silence is a real technique called *silence compression*. You get less data with nothing you can hear lost.
- Limiting and lowering the sample rate are *lossy*. Data is thrown away, and you can't get it back.

Every time you choose a sample rate in the tool, you're making the same trade-off Netflix and Spotify make: smaller files or better sound.

Read more: [Silence compression (Wikipedia)](https://en.wikipedia.org/wiki/Silence_compression)
