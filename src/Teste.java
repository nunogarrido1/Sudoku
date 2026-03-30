import javax.swing.*;

class Teste {

	static void main () {

		SudokuBoard sud1 = new SudokuBoard ();

		JFrame frame1 = sud1.img.show("1");
		sud1.autoPlay();
		JFrame frame2 = sud1.img.show("2");
		sud1.autoPlay();
		JFrame frame3 = sud1.img.show("3");
		sud1.autoPlay();
		sud1.img.refresh(frame3);
		sud1.autoPlay();
		sud1.img.refresh(frame3);
		sud1.autoPlay();
		sud1.img.refresh(frame3);
		sud1.autoPlay();

		SudokuBoard sud2 = new SudokuBoard ();
		
		return;
		
	}
	
}