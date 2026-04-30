import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class SudokuUI extends Sudoku {
	
	private JFrame jFrame;
	private JButton solveButton;
	private JButton clearButton;
	private JButton exitButton;
	private JTextField[] fields;
    JLabel jLabel;

    public SudokuUI() {
        jFrame = new JFrame();
        jFrame.setPreferredSize(new Dimension(700, 700));

        JPanel panel = new JPanel();

        solveButton = new JButton("Solve");
        solveButton.setForeground(Color.BLUE);
        solveButton.addActionListener(e -> {
            jLabel.setVisible(false);
	    	UIToSudoku(fields);
     	});

        clearButton = new JButton("Clear");
        clearButton.setForeground(Color.MAGENTA);
        clearButton.addActionListener(e -> {
            jLabel.setVisible(false);
        	for (int i=0; i<81; i++) {
        		fields[i].setText("");
        		fields[i].setBackground(Color.LIGHT_GRAY);
                fields[i].setForeground(Color.BLACK);
        	}
     	});

        exitButton = new JButton("Exit");
        exitButton.setForeground(Color.RED);
        exitButton.addActionListener(e -> {
            jFrame.dispose();
           System.out.println("Exited from Game");
    	});
        
        fields = getClearedFields();
        
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        panel.setLayout(new GridLayout(10, 3));
        for (int i=0 ; i<81 ; i++) {
           panel.add(fields[i]);
        }
        panel.add(solveButton);
        panel.add(clearButton);
        panel.add(exitButton);

        jLabel = new JLabel("Invalid Input");
        jLabel.setForeground(Color.RED);
        panel.add(jLabel);
        jLabel.setVisible(false);

        jFrame.add(panel, BorderLayout.CENTER);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.setTitle("Play Sudoku");
        jFrame.pack();
        jFrame.setVisible(true);
    
    }

    JTextField[] getClearedFields() {
    	JTextField[] newFields = new JTextField[81];
        for (int i = 0 ; i < 81 ; i++){
        	newFields[i] = new JTextField();
            JTextField f = newFields[i];
            f.setHorizontalAlignment(JTextField.CENTER);
            f.setBackground(Color.LIGHT_GRAY);
            f.setEditable(true);
            Border border = BorderFactory.createLineBorder(Color.BLACK, 1);
            f.setBorder(border);
            
            f.addKeyListener(new KeyAdapter() {
                public void keyPressed(KeyEvent ke) {
                   char pressedKey = ke.getKeyChar();
                   if (pressedKey == 8) {
                	   f.setText("");
                	   f.setBackground(Color.LIGHT_GRAY);
                   } else if ((pressedKey >= '1' && pressedKey <= '9')) {
                       f.setText(""+pressedKey);
                	   f.setEditable(false);
                	   f.setBackground(Color.GRAY);
                   } else {
                	   f.setEditable(false);
                   }
                }
             });
             f.setEditable(true);
        }
        
        return newFields;
    }
    
    void populateFieldInteractive(JTextField f, int numberToUpdate, int initial) {
    	f.setEditable(true);
    	if (initial == 0) {
    		f.setForeground(Color.BLUE);
    	} else {
    		f.setForeground(Color.BLACK);
    	}
		f.setText(""+numberToUpdate);
		f.setEditable(false);
    }
    
    void SudokuToGUI(int[][] solution, int[][] initialSudoku){
    	for (int i=0; i<9; i++) {
    		for (int j=0; j<9; j++) {
    			populateFieldInteractive(fields[(i*9) + j], solution[i][j], initialSudoku[i][j]);
    		}
    	}
    }
    
    void copySudoku(int[][] originalSudoku, int[][] copiedSudoku) {
    	for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
            	copiedSudoku[i][j] = originalSudoku[i][j];
            }
        }
    }
    
    void UIToSudoku(JTextField[] fields){
        Sudoku sudokuPuzzle = new Sudoku();
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                String val = fields[9 * i + j].getText();
                if (val.equals("")) {
                    sudokuPuzzle.sudokuVar[i][j] = 0;
                } else {
                    sudokuPuzzle.sudokuVar[i][j] = Integer.parseInt(val);
                }
            }
        }
        
        if (isValid()){
            int[][] initialSudoku = new int[9][9];
            copySudoku(sudokuPuzzle.sudokuVar, initialSudoku);
            
            int[][] solution = new int[9][9];
            solveAndGetFirstSolution(0, 0, solution);
            
            SudokuToGUI(solution, initialSudoku);
        }

        
    }

}