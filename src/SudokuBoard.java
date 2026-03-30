public class SudokuBoard {

	private int [][] game, state;
	private int [][][] history = new int [81][9][9];
	private int play, maxPlay, errors;
	private ColorImage original;
	
	ColorImage img;
	
	// construtor 
	
	public SudokuBoard () {
		
		game = SudokuAux.getMatrix();
		state = new int [9][9];		
		original = new ColorImage ("backdrop.png");
		img = new ColorImage (original.getWidth(),original.getHeight());
		saveGame(); play++;
		refresh();
	}
	
	// metodos publicos 
	
	public boolean play (int i, int j, int n){

		try {
			if (! SudokuAux.isValid(i+1) || ! SudokuAux.isValid(j+1) || game[i][j]!=0 )
				throw new IllegalArgumentException("Posição inválida");
		
			if (! SudokuAux.isValid(n))
				throw new IllegalArgumentException("Valor inválido");
			
			setState(i, j, n);
			saveGame();
			maxPlay = ++play;
			refresh();
		}
		catch(IllegalArgumentException e) {
			return false;
			
		}
		return true;
	}
	
	public void autoPlay () {

		while (!play ((int)(Math.random()*9),(int)(Math.random()*9),1+(int)(Math.random()*9)));
	}
	
	public void undo () {

		if (play<=1)
			return;
		game = history [play-2]; --play;
		refresh();
	}

	public void redo () {

		if (play>=maxPlay)
			return;
		game = history [play++];
		refresh();
	}

	// metodos privados 
			
	private void refresh () {
	
		resetBackground();
		drawWarnings();
		img.drawCenteredText(img.getWidth()/2, img.getHeight()-3*Param.LETTER_SIZE, "Jogada : "+play+"    Erros : "+errors, Param.LETTER_SIZE, Param.TEXTCOLOR );
	}
	
	private void resetBackground (){
		
		for (int x=0; x!=img.getWidth(); x++)
			for (int y=0; y!=img.getHeight(); y++)
				img.setColor(x,y,original.getColor(x,y));
	
		SudokuAux.drawBoard(game, state, img);
	}
	
	private void saveGame (){
				
		for (int i=0; i!=9; i++)
			for (int j=0; j!=9; j++)
				history [play][i][j] = game[i][j];
	}

	private void setState (int i0, int j0, int n){
		
		game[i0][j0]=n;
		
		for (int i=0; i!=9; i++)
			for (int j=0; j!=9; j++)
				state [i][j] = ((i==i0)||(j==j0)||((j/3==j0/3)&&(i0/3==i/3)))? ((game[i][j]==n && ( i!=i0 || j!=j0 ))? 
					Param.ERROR : Param.SAME_COL_LIN_SEGM) : (game[i][j]==n)? Param.PLAYED_REPLICAS : Param.DEFAULT;
				
		state[i0][j0]=Param.PLAYED_NUMBER;
	}

	private void drawWarnings(){
		
		errors=0;
		for (int line=0; line!=9; line++)
			if (badLine(line)){
				SudokuAux.drawLineWarning(line, img); errors++;}
		
		for (int col=0; col!=9; col++)
			if (badCol(col)){
				SudokuAux.drawColumnWarning(col, img); errors++;}

		for (int i=0; i!=3; i++)
			for (int j=0; j!=3; j++)
				if (badSegm(i,j)){
					SudokuAux.drawSegmentWarning(i, j, img); errors++;}
	}
	
	private boolean badLine (int line){
		
		for (int n=1, cont=0; n!=9; n++, cont=0)
			for (int i=0; i!=9 ; i++)
				if (game[line][i]==n)
					if (++cont >1)						
						return true;
		return false;
	}
					
	private boolean badCol (int col){
		
		for (int n=1, cont=0; n!=9; n++, cont=0)
			for (int i=0; i!=9 ; i++)
				if (game[i][col]==n)
					if (++cont >1)						
						return true;	
		return false;
	}
	
	private boolean badSegm (int i0, int j0){
		
		for (int n=1, cont=0; n!=9; n++, cont=0)
			for (int i=0; i!=3; i++)
				for (int j=0; j!=3 ; j++)
					if (game[3*i0+i][3*j0+j]==n)
						if (++cont >1)						
							return true;
		return false;
	}	
}