package floodFill;

class Solution {
    private int root;
    private int color;
    private int[][] image;
    private boolean[][] vis;
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        this.image = image;
        this.color = color;
        this.root = image[sr][sc];
        this.vis = new boolean[image.length][image[0].length];
        dfs(sr, sc);
        return image;
    }

    private void dfs(int r, int c) {
        int n = this.image.length;
        int m = this.image[0].length;
        if (r < 0 || r >= n || c < 0 || c >= m)
            return;
        if (vis[r][c])
            return;
        vis[r][c] = true;
        if (image[r][c] == root)
            image[r][c] = color;
        else
            return;
        dfs(r + 1, c);
        dfs(r - 1, c);
        dfs(r, c + 1);
        dfs(r, c - 1);
    }
}
