package test;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Test{
	public static void main(String[]args) {
		SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				createAndShowGUI();
			}
			
		});
	}
	
	private static void createAndShowGUI() {
		JFrame frame = new JFrame("Test - Java 24");
		frame.setSize(300,200);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	
	}


	
}