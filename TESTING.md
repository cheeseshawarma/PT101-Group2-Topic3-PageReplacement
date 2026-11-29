This document presents the testing and verification of our Java Swing Page Replacement Simulator. It verifies the program's actual output against manually calculated expected results using three page replacement algorithms: FIFO (First-In, First-Out), LRU (Least Recently Used), and Optimal.

### 2. Testing Objectives

- Verify the correct implementation of FIFO, LRU, and Optimal algorithms.
- Check the accuracy of page hits and page faults.
- Compare actual results with expected manual calculations.
- Verify hit ratios, fault ratios, and final frame contents.

---

## 3. Test Case 1: Textbook Example (Sample 1)

*Input Page-Reference String:* 7, 0, 1, 2, 0, 3, 0, 4, 2, 3, 0, 3, 2

*Number of Frames:* 3

*Total References:* 13

### Expected Results (Manual Trace)

| Step | Page | FIFO | LRU | Optimal |
|---|---|---|---|---|
| 1 | 7 | 7,-,- (FAULT) | 7,-,- (FAULT) | 7,-,- (FAULT) |
| 2 | 0 | 7,0,- (FAULT) | 7,0,- (FAULT) | 7,0,- (FAULT) |
| 3 | 1 | 7,0,1 (FAULT) | 7,0,1 (FAULT) | 7,0,1 (FAULT) |
| 4 | 2 | 2,0,1 (FAULT) | 2,0,1 (FAULT) | 2,0,1 (FAULT) |
| 5 | 0 | 2,0,1 (HIT) | 2,0,1 (HIT) | 2,0,1 (HIT) |
| 6 | 3 | 2,3,1 (FAULT) | 2,0,3 (FAULT) | 2,0,3 (FAULT) |
| 7 | 0 | 2,3,0 (FAULT) | 2,0,3 (HIT) | 2,0,3 (HIT) |
| 8 | 4 | 4,3,0 (FAULT) | 4,0,3 (FAULT) | 2,4,3 (FAULT) |
| 9 | 2 | 4,2,0 (FAULT) | 4,0,2 (FAULT) | 2,4,3 (HIT) |
| 10 | 3 | 4,2,3 (FAULT) | 4,3,2 (FAULT) | 2,4,3 (HIT) |
| 11 | 0 | 0,2,3 (FAULT) | 0,3,2 (FAULT) | 2,0,3 (FAULT) |
| 12 | 3 | 0,2,3 (HIT) | 0,3,2 (HIT) | 2,0,3 (HIT) |
| 13 | 2 | 0,2,3 (HIT) | 0,3,2 (HIT) | 2,0,3 (HIT) |

### Expected Analytics Summary

| Algorithm | Hits | Faults | Hit Rate | Fault Rate |
|---|---:|---:|---:|---:|
| FIFO | 3 | 10 | 23.08% | 76.92% |
| LRU | 4 | 9 | 30.77% | 69.23% |
| Optimal | 6 | 7 | 46.15% | 53.85% |

### Actual Results

![Test Case 1 - Textbook Example](sample1.png)

![Test Case 2 - Locality Test](sample2.png)

![Test Case 3 - Extended Test](sample3.png)

*Screenshot 1 – Test Case 1*

![Test Case 1](sample1.png)
