/*
 * File: Models.java
 * Project: PT 101 Final Project - Topic 3: Page Replacement Simulator
 * Description: Data models (Step and Result) and input validation for the
 *              simulator. Validates the page-reference string and the number
 *              of frames (1 to 15).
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

import java.util.List;

// Models & Input Validation - Holds the step by step data structures and validates user inputs.

public class Models {

    // Stores one column (step) of the trace table
    public static class Step {
        // the page referenced at this step
        public int page;
        // contents of each frame after this step ("-" = empty)
        public String[] frameValues;
        public String status; // "HIT" or "FAULT"

        public Step(int page, String[] frameValues, String status) {
            this.page = page;
            this.frameValues = frameValues;
            this.status = status;
        }
    }

    // Stores the complete result of an algorithm run
    public static class Result {
        // algorithm name: FIFO, LRU, or Optimal
        public String name;
        public List<Step> steps;
        // pages left in memory at the end of the run
        public List<Integer> finalFrames;
        public int totalPages;
        public int hits;
        public int faults;

        public Result(String name, List<Step> steps, List<Integer> finalFrames,
                      int totalPages, int hits, int faults) {
            this.name = name;
            this.steps = steps;
            this.finalFrames = finalFrames;
            this.totalPages = totalPages;
            this.hits = hits;
            this.faults = faults;
        }

        // Hit rate (%) = hits / total references x 100
        public double getHitRate() {
            return (hits * 100.0) / totalPages;
        }

        // Fault rate (%) = faults / total references x 100
        public double getFaultRate() {
            return (faults * 100.0) / totalPages;
        }
    }

    // Converts user text input into an array of page numbers
    // Throws IllegalArgumentException if invalid; MainApp shows it in a warning dialog
    public static int[] getPages(String text) {
        // Reject null or empty input
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("Please enter a page-reference string.");
        }

        // Treat commas as spaces so "7, 0, 1" and "7 0 1" work the same
        String cleanText = text.trim().replace(",", " ");
        // Split on one or more spaces
        String[] parts = cleanText.split("\\s+");
        // Reject input that has only commas/spaces (no page numbers), e.g. "," or ", ,"
if (parts.length == 0) {
    throw new IllegalArgumentException("Please enter a page-reference string.");
}
        int[] pages = new int[parts.length];

        for (int i = 0; i < parts.length; i++) {
            try {
                int num = Integer.parseInt(parts[i]);
                // Page numbers must be non-negative
                if (num < 0) {
                    throw new IllegalArgumentException("Page numbers cannot be negative: " + num);
                }
                pages[i] = num;
                // Not a whole number (letters, symbols, decimals, or too large)
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number '" + parts[i] + "'. Use spaces or commas between numbers.");
            }
        }
        return pages;
    }

    // Validates and returns the number of frames
    public static int getFrameCount(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("Please enter the number of frames.");
        }
        try {
            int count = Integer.parseInt(text.trim());
            // The GUI only supports 1 to 15 frames
            if (count < 1 || count > 15) {
                throw new IllegalArgumentException("Number of frames must be between 1 and 15.");
            }
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Number of frames must be a positive whole number.");
        }
    }

    // Fills empty frame slots with "-" so the table stays aligned
    // Returns the frames as text, always frameCount long ("-" for empty slots)
    public static String[] copyFrames(List<Integer> frames, int frameCount) {
        String[] copy = new String[frameCount];
        for (int i = 0; i < frameCount; i++) {
            copy[i] = (i < frames.size()) ? String.valueOf(frames.get(i)) : "-";
        }
        return copy;
    }
}

