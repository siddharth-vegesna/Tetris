public class sPiece extends Piece
{
    int state = 0;

    public sPiece()
    {
        place(4, 1, 0);
        type = 'S';
    }

    private int[][] cells(int px, int py, int s){
        if(s == 0) return new int[][]{{px+1,py-1}, {px,py-1}, {px,py}, {px-1,py}};
        return            new int[][]{{px,py},     {px-1,py-1}, {px,py+1}, {px-1,py}};
    }

    private void place(int px, int py, int s){
        int[][] c = cells(px, py, s);
        for(int i = 0; i < 4; i++){ xArr[i] = c[i][0]; yArr[i] = c[i][1]; }
        state = s;
    }

    private boolean mine(int x, int y){
        for(int i = 0; i < 4; i++) if(xArr[i] == x && yArr[i] == y) return true;
        return false;
    }

    private boolean free(int x, int y){
        return x >= 0 && x <= 9 && y >= 0 && y <= 23
            && (Game.board[y][x] == Game.def || mine(x, y));
    }

    private boolean canShift(int dx, int dy){
        for(int i = 0; i < 4; i++) if(!free(xArr[i] + dx, yArr[i] + dy)) return false;
        return true;
    }

    @Override public boolean canMoveDown()  { return canShift(0, 1);  }
    @Override public boolean canMoveRight() { return canShift(1, 0);  }
    @Override public boolean canMoveLeft()  { return canShift(-1, 0); }

    public void rotate(){
        int p  = (state == 0) ? 2 : 0;
        int px = xArr[p], py = yArr[p], ns = 1 - state;

        for(int[] c : cells(px, py, ns))
            if(!free(c[0], c[1])) return;

        for(int i = 0; i < 4; i++) Game.board[yArr[i]][xArr[i]] = Game.def;
        place(px, py, ns);
        for(int i = 0; i < 4; i++) Game.board[yArr[i]][xArr[i]] = type;
    }

    public void revRotate(){ rotate(); }
}
