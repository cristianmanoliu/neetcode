package io.github.cristianmanoliu.graphs;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

// JUnit 5 tests for PacificAtlanticWaterFlow
class PacificAtlanticWaterFlowTest {

  private final PacificAtlanticWaterFlow sol = new PacificAtlanticWaterFlow();

  // Normalize result order for consistent comparisons
  private List<List<Integer>> norm(List<List<Integer>> in) {
    List<List<Integer>> copy = new ArrayList<>();
    for (List<Integer> p : in) {
      copy.add(List.of(p.get(0), p.get(1)));
    }
    copy.sort(Comparator.<List<Integer>, Integer>comparing(p -> p.get(0))
        .thenComparing(p -> p.get(1)));
    return copy;
  }

  private void assertSame(List<List<Integer>> expected, List<List<Integer>> actual) {
    assertEquals(norm(expected), norm(actual));
  }

  @Test
  @DisplayName("LeetCode classic example")
  void classic() {
    int[][] heights = {
        {1, 2, 2, 3, 5},
        {3, 2, 3, 4, 4},
        {2, 4, 5, 3, 1},
        {6, 7, 1, 4, 5},
        {5, 1, 1, 2, 4}
    };
    List<List<Integer>> expected = Arrays.asList(
        List.of(0, 4), List.of(1, 3), List.of(1, 4),
        List.of(2, 2), List.of(3, 0), List.of(3, 1), List.of(4, 0)
    );
    assertSame(expected, sol.pacificAtlantic(heights));
  }

  @Test
  @DisplayName("Single cell grid")
  void singleCell() {
    int[][] h = {{7}};
    assertSame(List.of(List.of(0, 0)), sol.pacificAtlantic(h));
  }

  @Test
  @DisplayName("All equal heights: all cells reach both")
  void allEqual() {
    int[][] h = {{2, 2}, {2, 2}};
    List<List<Integer>> expected = Arrays.asList(
        List.of(0, 0), List.of(0, 1), List.of(1, 0), List.of(1, 1)
    );
    assertSame(expected, sol.pacificAtlantic(h));
  }

  @Test
  @DisplayName("Strictly increasing to bottom-right: only boundary-to-Atlantic cells qualify")
  void increasing() {
    int[][] h = {{1, 2, 3}, {2, 3, 4}, {3, 4, 5}};
    List<List<Integer>> expected = Arrays.asList(
        List.of(0, 2),
        List.of(1, 2),
        List.of(2, 0),
        List.of(2, 1),
        List.of(2, 2)
    );
    assertSame(expected, sol.pacificAtlantic(h));
  }

  @Test
  @DisplayName("One row and one column cases")
  void oneRowOneCol() {
    int[][] row = {{1, 2, 3, 4}};
    assertSame(Arrays.asList(List.of(0, 0), List.of(0, 1), List.of(0, 2), List.of(0, 3)),
        sol.pacificAtlantic(row));

    int[][] col = {{4}, {3}, {2}, {1}};
    assertSame(Arrays.asList(List.of(0, 0), List.of(1, 0), List.of(2, 0), List.of(3, 0)),
        sol.pacificAtlantic(col));
  }

  @Test
  @DisplayName("Empty/degenerate handled")
  void emptyDegenerate() {
    assertSame(Collections.emptyList(), sol.pacificAtlantic(new int[][]{}));
    assertSame(Collections.emptyList(), sol.pacificAtlantic(new int[][]{{}}));
  }
}
