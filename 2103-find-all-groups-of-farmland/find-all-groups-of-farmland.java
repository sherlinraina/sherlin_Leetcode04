import java.util.*;
class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> result = new ArrayList<>();
        int m = land.length;
        int n = land[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1) {
                    int rightCol = j;
                    int bottomRow = i;
                    while (rightCol < n && land[i][rightCol] == 1) {
                        rightCol++;
                    }
                    while (bottomRow < m && land[bottomRow][j] == 1) {
                        bottomRow++;
                    }
                    result.add(new int[]{
                        i, j, bottomRow - 1, rightCol - 1
                    });
                    for (int r = i; r < bottomRow; r++) {
                        for (int c = j; c < rightCol; c++) {
                            land[r][c] = 0;
                        }
                    }
                }
            }
        }
        return result.toArray(new int[result.size()][]);
    }
}