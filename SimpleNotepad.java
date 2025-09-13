package com.notepad;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;




public class SimpleNotepad {
	private JFrame frame;
	private JTextArea textArea;
	
	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				new SimpleNotepad();
			}
		});
	}
	
	public SimpleNotepad() {
		createAndShowGUI();
		
		
	}
	
	private void createAndShowGUI() {
		frame=new JFrame("Simple Notepad - Java 24");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(800,600);
		
		textArea = new JTextArea();
		JScrollPane scrollPane = new JScrollPane(textArea);
		frame.add(scrollPane, BorderLayout.CENTER);
		
		createMenuBar();
		
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
		
	}
	
	private void createMenuBar() {
		JMenuBar menuBar = new JMenuBar();
		
		JMenu fileMenu = new JMenu("File");
		
		JMenuItem newItem = new JMenuItem("new");
		newItem.addActionListener(e->textArea.setText(""));
		
		JMenuItem openItem = new JMenuItem("Open");
		openItem.addActionListener(e-> openFile());
		
		JMenuItem saveItem = new JMenuItem("Save");
		saveItem.addActionListener(e->saveFile());
		
		JMenuItem exitItem = new JMenuItem("Exit");
		exitItem.addActionListener(e->System.exit(0));
		
		fileMenu.add(newItem);
		fileMenu.add(openItem);
		fileMenu.add(saveItem);
		fileMenu.addSeparator();
		fileMenu.add(exitItem);
		
		menuBar.add(fileMenu);
		frame.setJMenuBar(menuBar);
		
		JMenu editMenu = new JMenu("Edit");
		
		JMenuItem cutItem = new JMenuItem("Cut");
		cutItem.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) {
				textArea.cut();
			}
		});
		
		JMenuItem copyItem = new JMenuItem("Copy");
		copyItem.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) {
				textArea.copy();
			}
		});
		
		
		JMenuItem pasteItem = new JMenuItem("Paste");
		pasteItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textArea.paste();
			}
		});
		
		editMenu.add(cutItem);
		editMenu.add(copyItem);
		editMenu.add(pasteItem);
		
		JMenu helpMenu = new JMenu("Help");
		
		JMenuItem aboutItem = new JMenuItem ("About");
		aboutItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				showAboutDialog();
			}
		});
		
		helpMenu.add(aboutItem);
		
		editMenu.addSeparator();
		
		JMenuItem fontItem = new JMenuItem("Font");
		fontItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				chooseFont();
				
			}
		});
		
		JMenuItem colorItem = new JMenuItem("Text Color");
		colorItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				chooseColor();
			}
		});
		
		editMenu.add(fontItem);
		editMenu.add(colorItem);
		
		menuBar.add(fileMenu);
		menuBar.add(editMenu);
		menuBar.add(helpMenu);
		
		frame.setJMenuBar(menuBar);
		
		
		
		
		
	}
	
	private void openFile() {
		JFileChooser fileChooser = new JFileChooser();
		int result = fileChooser.showOpenDialog(frame);
		
		if(result==JFileChooser.APPROVE_OPTION) {
			File file = fileChooser.getSelectedFile();
			try(BufferedReader reader = new BufferedReader(new FileReader(file))){
				textArea.read(reader, null);
				
			}catch (IOException e) {
				JOptionPane.showMessageDialog(frame, "Error opening file: " + e.getMessage(), 
						"Error", JOptionPane.ERROR_MESSAGE);
				
			}
		}
	}
	
	private void saveFile() {
		JFileChooser fileChooser = new JFileChooser();
		int result = fileChooser.showSaveDialog(frame);
		
		if (result == JFileChooser.APPROVE_OPTION) {
			File file = fileChooser.getSelectedFile();
			try(BufferedWriter writer = new BufferedWriter(new FileWriter(file))){
				
				textArea.write(writer);
				
			}catch (IOException e) {
				JOptionPane.showMessageDialog(frame,  "Error saving file: " + e.getMessage(),
						"Error", JOptionPane.ERROR_MESSAGE);
			}
		}
	
	}
	
	private void showAboutDialog() {
		JOptionPane.showMessageDialog(frame,
				"Simple Notepad is created by Tanuli Erathna (16438).",
				"About",JOptionPane.INFORMATION_MESSAGE);
		
	}
	
	private void chooseFont() {
		String[] fontNames = {"Arial","Times New Roman","Courier New","Verdana"
	};
		String selectedFont = (String) JOptionPane.showInputDialog(frame, 
				"Choose a font:",
				"Font selection",
				JOptionPane.QUESTION_MESSAGE,
				null,
				fontNames,
				fontNames[0]);
		
		if (selectedFont!=null) {
			textArea.setFont(new Font(selectedFont,Font.PLAIN,12));
		}
	}
	
	private void chooseColor() {
		Color color = JColorChooser.showDialog(frame, "Choose Text Color", textArea.getForeground());
		
		if (color!=null) {
			textArea.setForeground(color);
		}
	}
	

	

}
