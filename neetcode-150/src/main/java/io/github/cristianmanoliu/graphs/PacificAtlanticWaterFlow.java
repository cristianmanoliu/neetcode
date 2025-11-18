package io.github.cristianmanoliu.graphs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// https://neetcode.io/problems/pacific-atlantic-water-flow?list=neetcode150
// https://leetcode.com/problems/pacific-atlantic-water-flow/
public class PacificAtlanticWaterFlow {

  // Main function: return coordinates [r, c] that can reach both oceans.
  // Strategy (Reverse Flow + Two Flood Fills):
  // - Run reverse DFS from Pacific edges (top row + left col), allowing moves to
  //   neighbors of >= height. Mark pac[r][c] = true if reachable.
  // - Run reverse DFS from Atlantic edges (bottom row + right col) similarly, mark atl[r][c].
  // - Cells where pac[r][c] && atl[r][c] are the answer.
  //
  // Complexity:
  //   Time:  O(R*C) — each cell visited at most once per ocean
  //   Space: O(R*C) — visited arrays + recursion stack in worst case
  public List<List<Integer>> pacificAtlantic(int[][] heights) {
    if (heights == null || heights.length == 0 || heights[0].length == 0) {
      return Collections.emptyList();
    }

    int rows = heights.length, cols = heights[0].length;
    boolean[][] pac = new boolean[rows][cols];
    boolean[][] atl = new boolean[rows][cols];

    // Pacific: top row and left column
    for (int c = 0; c < cols; c++) {
      dfs(0, c, heights, pac);
    }
    for (int r = 0; r < rows; r++) {
      dfs(r, 0, heights, pac);
    }

    // Atlantic: bottom row and right column
    for (int c = 0; c < cols; c++) {
      dfs(rows - 1, c, heights, atl);
    }
    for (int r = 0; r < rows; r++) {
      dfs(r, cols - 1, heights, atl);
    }

    // Collect intersection
    List<List<Integer>> ans = new ArrayList<>();
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {
        if (pac[r][c] && atl[r][c]) {
          ans.add(List.of(r, c));
        }
      }
    }
    return ans;
  }

  // Reverse-flow DFS: from (r,c), expand to neighbors with height >= current height.
  private void dfs(int r, int c, int[][] h, boolean[][] seen) {
    if (seen[r][c]) {
      return;
    }
    seen[r][c] = true;

    int rows = h.length, cols = h[0].length;
    // Down
    if (r + 1 < rows && h[r + 1][c] >= h[r][c]) {
      dfs(r + 1, c, h, seen);
    }
    // Up
    if (r - 1 >= 0 && h[r - 1][c] >= h[r][c]) {
      dfs(r - 1, c, h, seen);
    }
    // Right
    if (c + 1 < cols && h[r][c + 1] >= h[r][c]) {
      dfs(r, c + 1, h, seen);
    }
    // Left
    if (c - 1 >= 0 && h[r][c - 1] >= h[r][c]) {
      dfs(r, c - 1, h, seen);
    }
  }
}