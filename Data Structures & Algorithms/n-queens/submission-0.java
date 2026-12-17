class Solution {
    public List<List<String>> solveNQueens(int n) {
        if(n==0) return new ArrayList<>();
        List<List<String>> answer = new ArrayList<>();
        List<List<String>> board = new ArrayList<>();
        for(int i=0;i<n;i++) board.add(new ArrayList<>());
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board.get(i).add(".");
            }
        }
        boolean[] done = new boolean[1];
        fillQueens(board,0,done,answer);
        return answer;
    }
    public void fillQueens(List<List<String>> board,int row, boolean[] done,List<List<String>> answer){
        int n = board.size();
        if(row == n){
            // done[0] = true;
            List<String> solution = new ArrayList<>();
            for(int i=0;i<board.size();i++){
                StringBuilder sb = new StringBuilder("");
                for(int j=0;j<board.size();j++) sb.append(board.get(i).get(j));
                solution.add(sb.toString());
            }
            answer.add(solution);
            return;
        }
        for(int j=0;j<n;j++){
            if(board.get(row).get(j).equals(".")){
                if(isSafe(board,row,j)){
                    board.get(row).set(j,"Q");
                    fillQueens(board,row+1,done,answer);
                    // if(done[0]) break;
                    board.get(row).set(j,".");
                } 
            }
        }
    }
    public boolean isSafe(List<List<String>> board,int row, int col){
        int n = board.size();
        // row check
        for(int j=0;j<n;j++){
            if(board.get(row).get(j).equals("Q")) return false;
        }
        // col check
        for(int i=0;i<n;i++){
            if(board.get(i).get(col).equals("Q")) return false;
        }
        int diff = col-row,sum = col+row;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i+j==sum){
                    if(board.get(i).get(j).equals("Q")) return false;
                }
                if(j-i==diff){
                    if(board.get(i).get(j).equals("Q")) return false;
                }
            }
        }
        return true;
    }
}
