package main.java.texteditorapp.view;

import javax.swing.*;

import main.java.texteditorapp.controller.MainController;

public class View extends JFrame {

	private static final long serialVersionUID = 1L;
	private MainController controller;
	private Components components;
	private ViewListener viewListener;
	private MainPanelBundle bundle;
	
	public View(MainController controllerIn) {
		controller = controllerIn;
		viewListener = new ViewListener(this);
		components = new Components(viewListener);
	}
	
	/**
	 * Initiates creation of the UI
	 */
	public void runUI() {
		components.configureMainFrame(this);
		bundle = components.createMainPanel();
		
		setJMenuBar(components.createMenuBar(bundle.textArea()));
		add(bundle.panel());
		addWindowListener(viewListener);
		setVisible(true);
	}
	
	/**
	 * "Switchboard" -  Controls the UI-flow
	 * @param action the action-string to be relayed if relay-method needs it
	 */
	public void handleEvent(String action) {
		switch(action) {
		case "open":
		    relayOpen(action);
			break;
		case "new":
			relayCreateNew();
			break;
		case "save":
			relaySaveAs(action);
			break;
		case "saveAs":
			relaySaveAs(action);
			break;
		case "exit":
			relayExit();
			break;
		}
	}
	
	/**
	 * Checks if the current record has save-path.
	 * If no path: calls prompt for user to save or not before opening
	 * 		If yes: let user save the current project
	 * Prompts the user for save-path
	 * If path != null: relays save to controller (saves to path)
	 * Displays error message if not successful
	 * Displays confirmation if successful
	 * @param action the action string for this event
	 */
	public void relayOpen(String action) {
		if (controller.getCurrentPath() == null) {
			int option = confirmSaveBeforeOpen();
			
			if (option == JOptionPane.YES_OPTION) {
				relaySaveAs("saveAs");
			}
		}
		
		String path = viewFileChooser(action);
		
		if (path == null) {
			return;
		}
		
		String newContent = controller.open(path);
		
		if (newContent == null) {
			viewError("The chosen file could not be opened");
		}
		else {
			viewRefresh(newContent);
		}
	}
	
	/**
	 * Prompts the user for confirmation to create new
	 * If yes: relays create new to controller - receives and refreshes content string
	 */
	public void relayCreateNew() {
		if (confirmCreate() == JOptionPane.OK_OPTION) {
			viewRefresh(controller.createNew());
		}
	}
	
	/**
	 * If action is "saveAs" or the current record does not have a savepath: prompts user for path
	 * If file chooser is cancelled: returns
	 * @param action the action string for this event
	 */
	public void relaySaveAs(String action) {
		String content = getTextAreaContent();
		String path = controller.getCurrentPath();
		
		if (action.equals("saveAs") || path == null) {
			path = viewFileChooser(action);
			
			//If cancel file chooser
			if (path == null) {
				return;
			}
		}
		
		Boolean success = controller.saveAs(path, content);
		
		if (!success) {
			viewError("The file could not be saved to: " + path);
		}
		else {
			viewConfirmation("File saved to:" + path);
		}
	}
	
	/**
	 * Prompts user to save before exiting
	 * If yes to save: relays "saveAs" then prompts user to confirm exit
	 * 		If cancel exit: returns
	 * If no to save: calls on controller to exit
	 */
	public void relayExit() {
		int option = confirmSaveBeforeExit();
		
		if (option == JOptionPane.YES_OPTION) {
			relaySaveAs("save");
			if (confirmExit() == JOptionPane.OK_OPTION) {
				System.exit(0);
			}
			else {
				return;
			}
		}
		else if (option == JOptionPane.NO_OPTION) {
			controller.exit();
		}
	}
	
	/**
	 * @return the text of the textArea in bundle
	 */
	public String getTextAreaContent() {
		return bundle.textArea().getText();
	}
	
	/**
	 * @param choice the user choice of "open" or "save"
	 * @return null if cancelled : path of selected file if approved
	 */
	public String viewFileChooser(String choice) {
		final JFileChooser fileChooser = new JFileChooser();
		int result;
		
		if ("open".equals(choice)) {
			result = fileChooser.showOpenDialog(null);
		}
		else if ("save".equals(choice) || "saveAs".equals(choice)) {
			result = fileChooser.showSaveDialog(null);
		} 
		else {
			return null;
		}
		
		if (result == JFileChooser.APPROVE_OPTION) {
			return fileChooser.getSelectedFile().getPath();
		} else {
			return null;
		}
	}
	
	/**
	 * Updates the content of the textArea in bundle
	 * @param content the content string to update
	 */
	public void viewRefresh(String content) {
		bundle.textArea().setText(content);
	}
	
	/**
	 * Prompts user to confirm save before open
	 * @return the user choice
	 */
	public int confirmSaveBeforeOpen() {
		return JOptionPane.showConfirmDialog(
				null,
				"Do you want to save before opening?",
				"Save before open",
				JOptionPane.YES_NO_OPTION,
				JOptionPane.QUESTION_MESSAGE);
	}
	
	/**
	 * Prompts user to confirm save before exit
	 * @return the user choice
	 */
	public int confirmSaveBeforeExit() {
		return JOptionPane.showConfirmDialog(
				null,
				"Do you want to save before exiting?",
				"Save before exit",
				JOptionPane.YES_NO_CANCEL_OPTION,
				JOptionPane.QUESTION_MESSAGE);
	}
	
	/**
	 * Prompts user to confirm exit
	 * @return the user choice
	 */
	public int confirmExit() {
		return JOptionPane.showConfirmDialog(
				null,
				"Are you sure you want to exit?",
				"Confirm exit",
				JOptionPane.OK_OPTION,
				JOptionPane.QUESTION_MESSAGE);
	}

	/**
	 * Displays confirmation message
	 * @param message the message to be displayed
	 */
	public void viewConfirmation(String message) {
		JOptionPane.showMessageDialog(
				null,
				message,
				"Success!",
				JOptionPane.INFORMATION_MESSAGE);
	}
	
	/**
	 * Displays error message
	 * @param message the message to be displayed
	 */
	public void viewError(String message) {
		JOptionPane.showMessageDialog(
				null,
				message,
				"Something went wrong",
				JOptionPane.ERROR_MESSAGE);
	}
	
	/**
	 * Prompts user to confirm creation of a new record
	 * @return the user choice
	 */
	public int confirmCreate() {
		return JOptionPane.showConfirmDialog(
				null,
				"Unsaved progress will be lost",
				"Create new document?",
				JOptionPane.OK_CANCEL_OPTION,
				JOptionPane.QUESTION_MESSAGE);
	}
}
