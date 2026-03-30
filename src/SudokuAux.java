class SudokuAux {
	
	static boolean isValid (int n){
		return n>=1 && n<=9;
	}

	static boolean isValidMatrix (int [][] m) {
		
		if (m.length!=9)
			return false;
		
		for (int i=0; i!=m.length ; i++)
			if (m[i].length!=9)
				return false;

		return validValues(m);	
	}
	
	static boolean validValues (int [][] m) {
		
		for (int i=0; i!=m.length ; i++)
			for (int j=0; j!=m[i].length ; j++)
				if (!(isValid(m[i][j]) || m[i][j]==0))
					return false;

		return true;
	}
	
	static int [][] generateMatrix (int [][] m, double p) {
		
		int [][] newGame = new int [9][9];
		
		for (int i=0; i!=m.length ; i++)
			for (int j=0; j!=m[i].length ; j++)
				newGame[i][j]= Math.random()>p ? 0 : m[i][j];

		return newGame;
	}
	
	static String toString (int [][] m) {
	
		String s = "";
		
		for (int i=0; i!=m.length ; i++)
			for (int j=0; j!=m[i].length ; j++)
				s += j!=m[i].length-1 ? String.valueOf(m[i][j])+" " : String.valueOf(m[i][j])+"\n"; 
		
		return s;
	}
	
	static void drawBoard(int [][] m, int [][] state, ColorImage img) {
	
		for (int i=0; i!=m.length ; i++)
			for (int j=0; j!=m[i].length ; j++)
				drawIcon( i, j, m[i][j], img, state[i][j]);

		drawGrid(img);	
	}

	static void drawLineWarning (int i, ColorImage img) {
		drawRect(xPos(0)-Param.SPACING/2, yPos(i)-Param.SPACING, xPos(9)-Param.SPACING/2+1, yPos(i+1)-Param.SPACING/2+1, Param.WARNING_OUTLINE_COLOR, img, Param.WARNING_THICKNESS);
	}
		
	static void drawColumnWarning (int j, ColorImage img) {
		drawRect(xPos(j)-Param.SPACING/2, yPos(0)-Param.SPACING, xPos(j+1)-Param.SPACING/2+1, yPos(9)-Param.SPACING/2+1, Param.WARNING_OUTLINE_COLOR, img, Param.WARNING_THICKNESS);
	}

	static void drawSegmentWarning (int i, int j, ColorImage img) {
		drawRect(xPos(3*j)-Param.SPACING/2, yPos(3*i)-Param.SPACING, xPos(3*(j+1))-Param.SPACING/2+1, yPos(3*(i+1))-Param.SPACING/2+1, Param.WARNING_OUTLINE_COLOR, img, Param.WARNING_THICKNESS);	
	}
	
	static void drawRect (int x0, int y0, int xf, int yf, Color color, ColorImage img, int thick) {
		drawHorzLine (x0, y0, xf, color, img, thick);
		drawHorzLine (x0, yf, xf, color, img, thick);
		drawVertLine (x0, y0, yf, color, img, thick);
		drawVertLine (xf, y0, yf, color, img, thick);
	}

	static void drawVertLine (int x0, int y0, int yf, Color color, ColorImage img, int thick) {
		
		for (int y = y0; y!=yf; y++)
			for (int x = x0-thick/2; x!=x0+thick/2 +1; x++)
				img.setColor(x, y ,color);	
	}

	static void drawHorzLine (int x0, int y0, int xf, Color color, ColorImage img, int thick) {
		
		for (int x = x0; x!=xf; x++)
			for (int y = y0-thick/2; y!=y0+thick/2 +1; y++)
				img.setColor(x, y, color);
	}

	static void drawGrid (ColorImage img) {
	
		for (int x = xPos(0)- Param.SPACING/2; x<xPos(9) ; x+=(Param.SQUARE_SIZE+Param.SPACING))
			drawVertLine(x, yPos(0)- Param.SPACING/2, yPos(9)- Param.SPACING/2, Param.GRID_COLOR, img, Param.GRID_THICKNESS) ;
			
		for (int y = yPos(0)- Param.SPACING/2; y<yPos(9); y+=(Param.SQUARE_SIZE+Param.SPACING))
			drawHorzLine( xPos(0), y, xPos(9), Param.GRID_COLOR, img, Param.GRID_THICKNESS);
	
		for (int x = xPos(0)- Param.SPACING/2; x<xPos(9) ; x+=3*(Param.SQUARE_SIZE+Param.SPACING))
			drawVertLine(x, yPos(0)- Param.SPACING/2, yPos(9)- Param.SPACING/2, Param.SEGMENT_GRID_COLOR, img, Param.SEGMENT_GRID_THICKNESS) ;
			
		for (int y = yPos(0)- Param.SPACING/2; y<yPos(9); y+=3*(Param.SQUARE_SIZE+Param.SPACING))
			drawHorzLine( xPos(0)- Param.SPACING/2, y, xPos(9)- Param.SPACING/2,Param.SEGMENT_GRID_COLOR, img, Param.SEGMENT_GRID_THICKNESS);
	
	}
	
	static int xPos (int j) {
		
		return 200 + j*(Param.SQUARE_SIZE+Param.SPACING);
	}

	static int yPos (int i) {
	
		return 200 + i*(Param.SQUARE_SIZE+Param.SPACING);	
	}

	static void drawIcon (int i, int j, int n, ColorImage img, int state) {
		
		for (int x = xPos(j)+Param.SPACING/2; x!=xPos(j)+Param.SQUARE_SIZE ; x++)
			for (int y = yPos(i)+Param.SPACING/2; y!=yPos(i)+Param.SQUARE_SIZE ; y++)
				img.setColor(x,y,backColor(state));
		
		if (n!=0)
			img.drawCenteredText(xPos(j)+Param.SQUARE_SIZE/2+Param.SPACING/2-1, yPos(i)+Param.SQUARE_SIZE/2+Param.SPACING/2-1, String.valueOf(n), Param.LETTER_SIZE, textColor(state) );	
	}
	
	static Color backColor (int state) {
		
		switch (state) {
		
		case Param.DEFAULT				:
		case Param.EMPTY				: return Param.SQUARE_COLOR;
		case Param.PLAYED_NUMBER		: return Param.PLAYED_BACKCOLOR;
		case Param.SAME_COL_LIN_SEGM	: return Param.PLAYED_ROW_COL_SEGM_BACKCOLOR;
		case Param.PLAYED_REPLICAS		: return Param.REPLICAS_BACKCOLOR;
		case Param.ERROR				: return Param.ERROR_BACKCOLOR;
		}
		return Param.SQUARE_COLOR	;	
	}

	static Color textColor (int state) {
		
		switch (state) {
		
		case Param.PLAYED_NUMBER		: return Param.PLAYED_TEXTCOLOR;
		case Param.PLAYED_REPLICAS		: return Param.REPLICA_TEXTCOLOR;
		case Param.ERROR				: return Param.ERROR_TEXTCOLOR;
		}
		return Param.TEXTCOLOR;		
	}

	static int [][] getMatrix () {
	
		int [][] m = generateMatrix(Param.m, 0.75);
		
		if (!isValidMatrix(Param.m)) 
			throw new IllegalArgumentException("Matriz invalida");
		
		return m;
	}
	
}