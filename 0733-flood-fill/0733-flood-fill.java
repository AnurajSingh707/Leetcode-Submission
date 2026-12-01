class Solution {

    int[] dx = {-1, 1, 0, 0};
    int[] dy = {0, 0, -1, 1};

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        int original = image[sr][sc];

        if(original == color) {
            return image;
        }

        dfs(image, sr, sc, original, color);

        return image;
    }

    void dfs(int[][] image, int i, int j, int original, int color) {

        image[i][j] = color;

        for(int k = 0; k < 4; k++) {

            int ni = i + dx[k];
            int nj = j + dy[k];

            if(ni >= 0 && ni < image.length &&
               nj >= 0 && nj < image[0].length &&
               image[ni][nj] == original) {

                dfs(image, ni, nj, original, color);
            }
        }
    }
}