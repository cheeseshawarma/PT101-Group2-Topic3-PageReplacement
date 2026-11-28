/*
 * File: FifoLru.java
 * Project: PT 101 Final Project - Topic 3: Page Replacement Simulator
 * Description: Implements the FIFO (First-In, First-Out) and LRU (Least Recently
 *              Used) page replacement algorithms with step-by-step frame traces.
 * Course/Section: PT 101 [IT 2107]
 * Group: 2
 * Authors: Garcia, Christine T. (development); Umali, Valerie A. (inline comments)
 * Date: [11/28/2026]
 * References:
 *   - Silberschatz, A., Galvin, P. B., & Gagne, G. (2018). Operating System
 *     Concepts (10th ed.). Wiley. Chapter 10: Virtual Memory.
 *   - Oracle Java SE Documentation (javax.swing and java.awt).
 * Disclosure: Google Gemini was used to assist with parts of the code. All code
 *             was reviewed, tested, and verified by Group 2.
 */

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// FIFO and LRU Algorithms

public class FifoLru {

    // First-In, First-Out (FIFO)
    // Replaces the page that has been in memory the longest
    public static Models.Result runFIFO(int[] pages, int frameCount) {

        // frames holds the pages currently in memory
        List<Integer> frames = new ArrayList<>();
        // steps stores one trace row per page reference for the trace table
        List<Models.Step> steps = new ArrayList<>();
        int index = 0; // Points to the oldest page
        int hits = 0;
        int faults = 0;

        // Process each page of the reference string, one step at a time
        for (int page : pages) {
            String status;
            if (frames.contains(page)) {
                // HIT: the page is already in a frame, so nothing is replaced
                status = "HIT";
                hits++;
            } else {
                // FAULT: the page is not in any frame
                status = "FAULT";
                faults++;
                if (frames.size() < frameCount) {
                    // An empty frame is available, so load the page without replacing
                    frames.add(page);
                } else {
                    // Frames are full: replace the oldest page (FIFO)
                    frames.set(index, page);
                    // Move index to the next oldest frame (wraps around to 0)
                    index = (index + 1) % frameCount;
                }
            }
            // Save a copy of the frames for this step so the trace table can show it
            steps.add(new Models.Step(page, Models.copyFrames(frames, frameCount), status));
        }

        return new Models.Result("FIFO", steps, new ArrayList<>(frames), pages.length, hits, faults);
    }

    // Least Recently Used (LRU)
    // Replaces the page that was used the longest time ago
    public static Models.Result runLRU(int[] pages, int frameCount) {
        // frames holds the pages currently in memory
        List<Integer> frames = new ArrayList<>();
        // lastUsed maps each page to the time (step number) it was last referenced
        Map<Integer, Integer> lastUsed = new HashMap<>();
        // steps stores one trace row per page reference for the trace table
        List<Models.Step> steps = new ArrayList<>();
        int hits = 0;
        int faults = 0;

        // time is the current step number, starting at 0
        for (int time = 0; time < pages.length; time++) {
            int page = pages[time];
            String status;

            if (frames.contains(page)) {
                // HIT: the page is already in a frame, so nothing is replaced
                status = "HIT";
                hits++;
            } else {
                // FAULT: the page is not in any frame
                status = "FAULT";
                faults++;
                if (frames.size() < frameCount) {
                    // An empty frame is available, so load the page without replacing
                    frames.add(page);
                } else {
                    // Find the page with the oldest lastUsed time
                    // Start by assuming the first frame holds the least recently used page
                    int oldestPage = frames.get(0);
                    int oldestTime = lastUsed.get(oldestPage);

                    // Compare every page in memory and keep the one with the smallest lastUsed time
                    for (int f : frames) {
                        if (lastUsed.get(f) < oldestTime) {
                            oldestTime = lastUsed.get(f);
                            oldestPage = f;
                        }
                    }
                    // Replace the least recently used page in its same frame position
                    int replacePos = frames.indexOf(oldestPage);
                    frames.set(replacePos, page);
                }
            }

            // Record the current time as this page's last use (on both HIT and FAULT)
            lastUsed.put(page, time);
            // Save a copy of the frames for this step so the trace table can show it
            steps.add(new Models.Step(page, Models.copyFrames(frames, frameCount), status));
        }

        return new Models.Result("LRU", steps, new ArrayList<>(frames), pages.length, hits, faults);
    }
}
