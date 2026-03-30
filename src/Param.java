class Param {

	
	// Color pallete 
	
	static final Color SEGMENT_GRID_COLOR = new Color (56,72,95);				// Azul escuro		- cor da grelha segmentos
	static final Color GRID_COLOR = new Color (206,210,220);					// Cinzento			- cor da grelha
	static final Color WARNING_OUTLINE_COLOR = new Color (213,70,70);			// Vermelho			- cor do outline erros
	
	static final Color TEXTCOLOR = new Color (61,77,99);						// Cinzento escuro	- cor dos numeros
	static final Color PLAYED_TEXTCOLOR = new Color (56,72,95);					// Cinzento escuro	- cor do numero jogado
	static final Color REPLICA_TEXTCOLOR = new Color (56,72,95);				// Azul forte		- cor das replicas do numero jogado
	static final Color ERROR_TEXTCOLOR = new Color (213,102,110);				// Vermelho 		- cor dos numeros errados

	static final Color SQUARE_COLOR = new Color (255,255,255);					// Branco 			- cor dos quadrados
	static final Color PLAYED_BACKCOLOR = new Color (194,221,248);				// Cyan 			- cor de fundo do quadrado jogado
	static final Color PLAYED_ROW_COL_SEGM_BACKCOLOR = new Color (228,235,242);	// Cyan 			- cor de fundo do segmento, linha e coluna da jogada
	static final Color REPLICAS_BACKCOLOR = new Color (199,215,232);			// Cyan	escuro		- cor de fundo das replicas
	static final Color ERROR_BACKCOLOR = new Color (241,209,214);				// Rosa 			- cor de fundo dos numeros errados

	
	// State parameters

	static final int EMPTY = 0;
	static final int DEFAULT = 1;
	static final int PLAYED_NUMBER = 2;
	static final int PLAYED_REPLICAS = 3;
	static final int SAME_COL_LIN_SEGM = 4;
	static final int ERROR = 5;
	
	

	// Dimension parameters

	static final int LETTER_SIZE = 20;											// Tamanho dos numeros
	static final int SQUARE_SIZE = 30;											// Tamanho do quadrado
	static final int SPACING = 2;												// Espacamento entre quadrados			
	static final int GRID_THICKNESS = 2;										// Grossura da grelha
	static final int WARNING_THICKNESS = 2;										// Grossura dos rectangulos de aviso
	static final int SEGMENT_GRID_THICKNESS = 2;								// Grossura dos segmentos
	
	
	// Test parameters

	static final int [][] m = {													// Exemplo de grelha de jogo
			{1,2,3,4,5,6,7,8,9},												// (jogo1.sud)
			{4,5,6,7,8,9,1,2,3},	
			{7,8,9,1,2,3,4,5,6},
			{2,1,4,3,6,5,8,9,7},
			{3,6,5,8,9,7,2,1,4},
			{8,9,7,2,1,4,3,6,5},
			{5,3,1,6,4,2,9,7,8},
			{6,4,2,9,7,8,5,3,1},
			{9,7,8,5,3,1,6,4,2}
			};

	
}