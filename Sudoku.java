public class Sudoku {

    static int[][] sudokuVar = new int[9][9];
    static SudokuUI sudokuUI;

    static void show(){
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                System.out.print(sudokuVar[i][j] + "  ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static boolean checkRow(int i, int j){
        for (int col=0; col<9; col++){
            if (col == j) continue;
            if(sudokuVar[i][col] == sudokuVar[i][j] && sudokuVar[i][col] != 0){
                return false;
            }
        }
        return true;
    }

    public static boolean checkColumn(int i, int j){
        for (int row=0; row<9; row++){
            if (row == i) continue;
            if(sudokuVar[row][j] == sudokuVar[i][j] && sudokuVar[row][j] != 0){
                return false;
            }
        }
        return true;
    }

    public static int[] getBox(int i, int j){
        if (i == 0 || i == 1 || i == 2){
            if (j == 0 || j == 1 || j == 2){
                return new int[] {0,0};
            }
            else if(j == 3 || j == 4 || j == 5){
                return new int[] {0, 3};
            }
            else{
                return new int[] {0, 6};
            }
        }
        else if (i == 3 || i == 4 || i == 5){
            if (j == 0 || j == 1 || j == 2){
                return new int[] {3,0};
            }
            else if(j == 3 || j == 4 || j == 5){
                return new int[] {3, 3};
            }
            else{
                return new int[] {3, 6};
            }
        }else{
            if (j == 0 || j == 1 || j == 2){
                return new int[] {6,0};
            }
            else if(j == 3 || j == 4 || j == 5){
                return new int[] {6, 3};
            }
            else{
                return new int[] {6, 6};
            }
        }
    }

    public static boolean checkBox(int i, int j){
        int[] startingPt = getBox(i, j);
        for(int row = startingPt[0]; row < startingPt[0] + 3; row++){
            for(int col = startingPt[1]; col < startingPt[1] + 3; col++){
                if (row == i && col == j) continue;
                if(sudokuVar[row][col] == sudokuVar[i][j] && sudokuVar[row][col] != 0){
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean isValid(){
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if (checkRow(i, j) && checkColumn(i, j) && checkBox(i, j)){
                    continue;
                } else {
                    System.out.println("Invalid Input");
                    sudokuUI.jLabel.setVisible(true);
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean isEmpty(int cell){
        if (cell >= 1 && cell <= 9) return false;
        return true;
    }
    
    public static void solve(int i, int j) {
        if (i == 8 && j == 9) {
            show();
            return;
        }

        if(j >= 9 && i < 8){
            solve(i+1,  0);
            return;
        }

        if(isEmpty(sudokuVar[i][j])){
            for(int val = 1; val <= 9; val++){
                sudokuVar[i][j] = val;
                if (checkRow(i, j) && checkColumn(i, j) && checkBox(i, j)) {
                    solve(i, j+1);
                }
                sudokuVar[i][j] = 0;
            }
        } else {
            solve(i, j+1);
        }
    }

    public static void updateResult(int[][] result, int[][] solution) {
    	for (int i=0; i<9; i++) {
    		for (int j=0; j<9; j++) {
    			solution[i][j] = result[i][j];
    		}
    	}
    }

    public static boolean solveAndGetFirstSolution(int i, int j, int[][] solution) {
    	if (i == 8 && j == 9) {
            updateResult(sudokuVar, solution);
            return true;
        }

        if(j >= 9 && i < 8){
        	if (solveAndGetFirstSolution(i+1,  0, solution)) {
        		return true;
        	}
            return false;
        }

        if(isEmpty(sudokuVar[i][j])){
            for(int val = 1; val <= 9; val++){
                sudokuVar[i][j] = val;
                if (checkRow(i, j) && checkColumn(i, j) && checkBox(i, j)) {
                    if (solveAndGetFirstSolution(i, j+1, solution)) {
                    	return true;
                    }
                }
                sudokuVar[i][j] = 0;
            }
        } else {
        	if (solveAndGetFirstSolution(i, j+1, solution)) {
        		return true;
        	}
        }
        return false;
    }
    
    public static void main(String[] args) {
        sudokuUI = new SudokuUI();
    }
}