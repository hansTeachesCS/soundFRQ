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
3. Pick your clip with the slider. Keep it short: 4 seconds is a good start. For Jingle Bells, leave the start at **0 s** so the clip includes the silence at the beginning.
4. Choose **8,000** samples per second. Leave **First line is the count** checked.
5. Click **Make numbers**, then **Copy numbers**.

The first number is the count. A 4-second clip at 8,000 samples per second holds 4 × 8,000 = 32,000 samples.

## Step 2: Load the song into an array

1. In PickCode, open the starter code and create a file named `song.txt`.
2. Paste your numbers into `song.txt`.
3. Read through `loadSamples`. It uses the count on the first line to create `samples`, then a `while` loop to fill it with the rest of the numbers.
4. Run it. The canvas draws your song as a wave, and the console prints your whole array with `Arrays.toString()`.
5. Check it (see **Checking your array** below). It should report 32,000 samples, the same as the original.

## Step 3: Run your FRQ methods

1. Paste your `limitAmplitude` and `trimSilenceFromBeginning` code into the starter.
2. In `experiment()`, uncomment **one** line at a time and run.
3. Check each result:
   - `trimSilenceFromBeginning` should lower the count. With Jingle Bells (start 0 s, 4 seconds, 8,000 samples per second), it drops from 32,000 to 24,000. On the canvas, the flat line at the start disappears.
   - `limitAmplitude(8000)` should leave flat tops at ±8,000. The page reports how many samples sit there. On the canvas, the tallest peaks get cut off.
4. Click **Play original**, then **Play edited**. Can you hear what your code did?

## Checking your array

1. Click in the PickCode console, select everything (**Ctrl+A**, or **Cmd+A** on a Mac) and copy it.
2. In **Song to samples, Step 2**, paste it into **Edited by your code**.
3. Make sure **Samples per second** matches the rate you used in Step 1.
4. If the **Original** box is empty (for example, after you reload the page), click **Or load a .txt file** under it and load your `song.txt`.
5. Read the stats under each box and compare the two waves.

## Things to try

- **Canvas:** `draw()` shows your array as a sound wave. Compare it before and after each method. Then remix it: change the colors, draw the original and edited waves together, or mark the limit lines.
- **Limits:** Try `limitAmplitude(16000)`, `8000`, `2000` and `500`. When does the song start to sound distorted? What do the flat tops on the wave mean?
- **Silence:** Use your own song. Does `trimSilenceFromBeginning` remove anything? Real recordings rarely start with exact zeros. How would you change the method to treat "very quiet" as silence?
- **Sample rate:** Make the same clip at 4,000 and 16,000 samples per second. How does the array size change? How does the sound change?

## Why this matters

Streaming services and space telescopes send huge amounts of data, so they **compress** it to make it smaller.

- Trimming silence is a real technique called *silence compression*. You get less data with nothing you can hear lost.
- Limiting and lowering the sample rate are *lossy*. Data is thrown away, and you can't get it back.

Every time you choose a sample rate in the tool, you're making the same trade-off Netflix and Spotify make: smaller files or better sound.

Read more: [Silence compression (Wikipedia)](https://en.wikipedia.org/wiki/Silence_compression)
