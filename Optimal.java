/*
 * File: Optimal.java
 * Project: PT 101 Final Project - Topic 3: Page Replacement Simulator
 * Description: Implements the Optimal (OPT) page replacement algorithm, which
 *              replaces the page that will not be used for the longest time
 *              in the future.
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
import java.util.List;

// Optimal Page Replacement Algorithm

public class Optimal {

    // Optimal (OPT)
    // Replaces the page that will not be used for the longest time in the future.
    public static Models.Result runOptimal(int[] pages, int frameCount) {

        // frames holds the pages currently in memory
        List<Integer> frames = new ArrayList<>();
        // steps stores one trace row per page reference for the trace table
        List<Models.Step> steps = new ArrayList<>();
        int hits = 0;
        int faults = 0;
        
        // now is the position of the current page in the reference string
        for (int now = 0; now < pages.length; now++) {
            int page = pages[now];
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
                    // All frames are full: look ahead to choose the victim, then replace it
                    int replacePos = findFarthestPage(frames, pages, now);
                    frames.set(replacePos, page);
                }
            }
            
            // Save a copy of the frames for this step so the trace table can show it
            steps.add(new Models.Step(page, Models.copyFrames(frames, frameCount), status));
        }

        return new Models.Result("Optimal", steps, new ArrayList<>(frames), pages.length, hits, faults);
    }

    // Looks ahead to find which page in frames is needed farthest in the future
    private static int findFarthestPage(List<Integer> frames, int[] pages, int now) {
        int replacePos = 0;
        int farthest = -1;

        for (int i = 0; i < frames.size(); i++) {
            int currentFramePage = frames.get(i);
            int nextUse = Integer.MAX_VALUE; // Used if page never appears again

            // Scan the rest of the reference string for the next use of this page
            for (int next = now + 1; next < pages.length; next++) {
                if (pages[next] == currentFramePage) {
                    nextUse = next;
                    break;
                }
            }

            // Keep the page whose next use is farthest away (never used again always wins)
            if (nextUse > farthest) {
                farthest = nextUse;
                replacePos = i;
            }
        }
        return replacePos;
    }
}
