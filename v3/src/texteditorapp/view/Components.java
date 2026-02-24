package main.java.texteditorapp.view;

import java.awt.BorderLayout;
import java.awt.ComponentOrientation;

import javax.swing.*;

/**
 * This class builds all the swing view components.
 */
public class Components {
	
	//Class variables
	private ViewListener listener;
	
	/**
	 * Constructor initializes class variables.
	 * @param listenerIn the instance of ViewListener to be added to interactive elements of components
	 */
	public Components(ViewListener listenerIn) {
		listener = listenerIn;
	}
	
	/**
	 * Builds the main frame of the application
	 * @return the built JFrame
	 */
	public JFrame configureMainFrame(View viewFrame) {
		viewFrame.setTitle("Text Editor");
		viewFrame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		viewFrame.setResizable(true);
		viewFrame.setSize(800,600);
		viewFrame.setLocationRelativeTo(null);
		
		return viewFrame;
	}
	
	/**
	 * Builds the main panel of the application
	 * @return the main panel and the textArea as a bundle (record)
	 */
	public MainPanelBundle createMainPanel() {
		JPanel mainPanel = new JPanel(new BorderLayout());
		mainPanel.setSize(780,580);
		
		JTextArea textArea = createTextArea();
		
		JScrollPane scrollPane = new JScrollPane(textArea);
		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		
		mainPanel.add(scrollPane, BorderLayout.CENTER);
		
		return new MainPanelBundle(mainPanel, textArea);
	}
	
	/**
	 * Builds the textArea of the application
	 * @return the built textArea
	 */
	public JTextArea createTextArea() {
		JTextArea textArea = new JTextArea();
		textArea.setRows(55);
		textArea.setColumns(65);
		textArea.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
		
		return textArea;
	}
	
	/**
	 * Orchestrates building of the menu bar
	 * @param textAreaIn a reference to the textArea of the application
	 * @return the built menu bar with menus attached
	 */
	public JMenuBar createMenuBar(JTextArea textAreaIn) {
		JMenuBar menuBar = new JMenuBar();
		
		menuBar.add(createFileMenu());
		menuBar.add(createEditMenu(textAreaIn));
		
		return menuBar;
	}
	
	/**
	 * Builds the "File" menu of the menu bar
	 * @return the built menu with items attached
	 */
	public JMenu createFileMenu() {
		JMenu menu = new JMenu("File");
		
		menu.add(createOpenItem());
		menu.add(createNewItem());
		menu.add(createSaveItem());
		menu.add(createSaveAsItem());
		menu.add(createExitItem());
		menu.add(createSwitchUiItem());
		
		return menu;
	}
	
	/**
	 * Builds the "Edit" menu of the menu bar
	 * @param textAreaIn the text area of the application
	 * @return the built menu with items attached
	 */
	public JMenu createEditMenu(JTextArea textAreaIn) {
		JMenu menu = new JMenu("Edit");
		
		menu.add(createCopyItem(textAreaIn));
		menu.add(createPasteItem(textAreaIn));
		menu.add(createCutItem(textAreaIn));
		
		return menu;
	}
	
	/**
	 * Builds the "copy" menu item
	 * Adds an actionListener that invokes an inline method call to the "copy" method of the text area
	 * @param textAreaIn the text area of the application
	 * @return the "copy" menu item
	 */
	public JMenuItem createCopyItem(JTextArea textAreaIn) {
		JMenuItem item = new JMenuItem("Copy");
		item.addActionListener(e -> textAreaIn.copy());
		item.setText("Copy");
		
		return item;
	}
	
	/**
	 * Builds the "paste" menu item
	 * Adds an actionListener that invokes an inline method call to the "paste" method of the text area
	 * @param textAreaIn the text area of the application
	 * @return the "paste" menu item
	 */
	public JMenuItem createPasteItem(JTextArea textAreaIn) {
		JMenuItem item = new JMenuItem("Paste");
		item.addActionListener(e -> textAreaIn.paste());
		item.setText("Paste");
		
		return item;
	}
	
	/**
	 * Builds the "cut" menu item
	 * Adds an actionListener that invokes an inline method call to the "cut" method of the text area
	 * @param textAreaIn the text area of the application
	 * @return the "cut" menu item
	 */
	public JMenuItem createCutItem(JTextArea textAreaIn) {
		JMenuItem item = new JMenuItem("Cut");
		item.addActionListener(e -> textAreaIn.cut());
		item.setText("Cut");
		
		return item;
	}
	
	/**
	 * Builds the "open" menu item
	 * Sets the actionCommand "open"
	 * Adds the actionListener "listener"
	 * @return the "open" menu item
	 */
	public JMenuItem createOpenItem() {
		JMenuItem item = new JMenuItem("Open");
		item.setActionCommand("open");
		item.addActionListener(listener);
		
		return item;
	}
	
	/**
	 * Builds the "new" menu item
	 * Sets the actionCommand "open"
	 * Adds the actionListener "listener"
	 * @return the "new" menu item
	 */
	public JMenuItem createNewItem() {
		JMenuItem item = new JMenuItem("New");
		item.setActionCommand("new");
		item.addActionListener(listener);
		
		return item;
	}
	
	/**
	 * Builds the "save" menu item
	 * Sets the actionCommand "save"
	 * Adds the actionListener "listener"
	 * @return the "save" menu item
	 */
	public JMenuItem createSaveItem() {
		JMenuItem item = new JMenuItem("Save");
		item.setActionCommand("save");
		item.addActionListener(listener);
		
		return item;
	}

	/**
	 * Builds the "save as" menu item
	 * Sets the actionCommand "saveAs"
	 * Adds the actionListener "listener"
	 * @return the "save as" menu item
	 */
	public JMenuItem createSaveAsItem() {
		JMenuItem item = new JMenuItem("Save as");
		item.setActionCommand("saveAs");
		item.addActionListener(listener);
		
		return item;
	}
	
	
	/**
	 * Builds the "switch UI" menu item
	 * Sets the actionCommand "switchUI"
	 * Adds the actionListener "listener"
	 * @return the "switch UI" menu item
	 */
	public JMenuItem createSwitchUiItem() {
		JMenuItem item = new JMenuItem("Switch UI");
		item.setActionCommand("switchUI");
		item.addActionListener(listener);
		
		return item;
	}
	
	/**
	 * Builds the "exit" menu item
	 * Sets the actionCommand "exit"
	 * Adds the actionListener "listener"
	 * @return the "exit" menu item
	 */
	public JMenuItem createExitItem() {
		JMenuItem item = new JMenuItem("Exit");
		item.setActionCommand("exit");
		item.addActionListener(listener);
		
		return item;
	}
}
