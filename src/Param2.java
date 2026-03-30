class Param2 {

	static void drawGrid (ColorImage img, int sizeGrid){

	    for (int x=0; x!=3*sizeGrid && x<img.getWidth(); x++)
	        for (int y=sizeGrid; y!=3*sizeGrid && y<img.getHeight() ; y+=sizeGrid)
	            img.setColor (x, y, new Color (150,150,150));

	    for (int x=sizeGrid; x!=3*sizeGrid && x<img.getWidth(); x+=sizeGrid)
	        for (int y=0; y!=3*sizeGrid && y<img.getHeight(); y++)
	            img.setColor (x, y, new Color (150,150,150));

	}

	// Q1 - 1.2

	static void drawBoard (ColorImage img, int sizeGrid, char [][] matrizJogo){

		
		drawGrid (img, sizeGrid);
		for (int i=0; i!=matrizJogo.length; i++)
			for (int j=0; j!=matrizJogo[i].length; j++){
	
				Color c = (matrizJogo[i][j]=='O') ? new Color (255,0,0) : new Color (0, 255, 0);
				
				if (matrizJogo[i][j] != ' ')
					img.drawCenteredText(j*sizeGrid +sizeGrid/2, i*sizeGrid +sizeGrid/2, String.valueOf(matrizJogo[i][j]), sizeGrid, c );			
				}

	}
	
	// Q2
		
		
	static void drawSquareAndText (ColorImage img, int x0, int y0, Color colorSquare, Color colorText, int size, String palavra){

	    for (int x=x0-size/2; x!=x0+size/2; x++)
	        for (int y=y0-size/2; y!=y0+size/2; y++)
	        	img.setColor(x,y,colorSquare);
	   
	    img.drawCenteredText(x0, y0+size, palavra, size, colorText);
	    
		
	}
	
	// Q3 - 3.1
	
	static String getFirstWord (String palavra){
	
		String firstWord="";
		
		for (int i=0; i!=palavra.length(); i++)
			if (palavra.charAt(i)!=' ')
				firstWord+=palavra.charAt(i);
			else
				break;
		
		return firstWord;
			
	}

	// Q3 - 3.2
	
	static String getLastWord (String palavra){
		
		String lastWord="";
		
		for (int i=palavra.length()-1; i>=0; i--)
			if (palavra.charAt(i)!=' ')
				lastWord = palavra.charAt(i) + lastWord;
			else
				break;
		
		return lastWord;
			
	}
	
	// Q4
	
	static char allEqual (char[] v){

	for (int i=0; i!=v.length; i++)
		if (v[i]!=v[0])
			return '_';
	
	return v[0];
	
	}
	
	static char [] getColumn (char [][] m,  int column){
		
		char [] v = new char [m.length];
		
		for (int i=0; i!=m.length; i++)
			v[i]=m[i][column];
		
		return v;
		
	}
	
	
	// teste
	
	static void main () {
		
	ColorImage img = new ColorImage (300, 400);
	ColorImage img2 = new ColorImage (350, 300);
	char [][] m = { {'X',' ', 'O'},{'X',' ',' '},{'O',' ','X'}};
	String s = "Olá cá estou eu outra vez";
	
	drawGrid(img, 40);
	drawBoard (img2, 50, m);
	drawSquareAndText(img, 150, 150, new Color(255, 255,0), new Color( 10, 150, 120), 30, "Teste");
	String first = getFirstWord(s);
	String last =getLastWord(s);
	return;
	
		
		
	}
	
}