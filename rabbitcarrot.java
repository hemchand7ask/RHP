#include <bits/stdc++.h>
using namespace std;

int solve() {
    int r, c;
    cin >> r >> c;

    vector<vector<char>> grid(r, vector<char>(c));
    queue<tuple<int,int,int>> q;

    vector<vector<bool>> vis(r, vector<bool>(c, false));

    for(int i = 0; i < r; i++) {
        for(int j = 0; j < c; j++) {
            cin >> grid[i][j];

            if(grid[i][j] == 'R') {
                q.push({i, j, 0});
                vis[i][j] = true;
            }
        }
    }

    int dir[8][2] = {
        {0,1}, {0,-1}, {1,0}, {-1,0},
        {1,1}, {1,-1}, {-1,1}, {-1,-1}
    };

    while(!q.empty()) {
        auto [row, col, step] = q.front();
        q.pop();

        if(grid[row][col] == 'C')
            return step;

        for(int i = 0; i < 8; i++) {
            int nr = row + dir[i][0];
            int nc = col + dir[i][1];

            if(nr >= 0 && nc >= 0 && nr < r && nc < c &&
               !vis[nr][nc] &&
               (grid[nr][nc] == '0' || grid[nr][nc] == 'C')) {

                vis[nr][nc] = true;
                q.push({nr, nc, step + 1});
            }
        }
    }

    return -1;
}

int main() {
    cout << "Answer : " << solve();
    return 0;
}
