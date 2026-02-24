package main.java.texteditorapp.view;

import javax.swing.*;

import main.java.texteditorapp.controller.MainController;
import main.java.texteditorapp.shared.Choices.OkCancel;
import main.java.texteditorapp.shared.Choices.YesNoCancel;
import main.java.texteditorapp.shared.Choices.ViewType;
import main.java.texteditorapp.shared.IView;

/**
 * This class contains the UI flow of the swing view attached to this program.<br>
 * This class needs Components.java to build its' constituent parts.
 */
public class View extends JFrame implements IView {

	//Class variables
	private static final long serialVersionUID = 1L;
	private MainController controller;
	private Components components;
	private ViewListener viewListener;
	private MainPanelBundle bundle;
	
	/**
	 * Controller initializes class variables.
	 * @param controllerIn the instance of mainController alive during this run
	 */
	public View(MainController controllerIn) {
		controller = controllerIn;
		viewListener = new ViewListener(this);
		components = new Components(viewListener);
	}
	
	/**
	 * Initiates creation of this UI.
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
	 * Returns the enum type representation of this view.
	 */
	public ViewType getViewType() {
		return ViewType.SWING;
	}
	
	/**
	 * "Switchboard" -  Relays events to controller.
	 * @param action the action-string to be relayed if relay-method needs it
	 */
	public void handleEvent(String action) {
		switch(action) {
		case "open":
		    controller.open();
			break;
		case "new":
			controller.createNew();
			break;
		case "save":
			controller.saveAs(action);
			break;
		case "saveAs":
			controller.saveAs(action);
			break;
		case "exit":
			controller.exit();
			break;
		case "switchUI":
			controller.switchUI();
			break;
		}
	}

	public void disposeSelf() {
		this.setVisible(false);
		this.dispose();
	}
	
	/**
	 * @return the text of the textArea in bundle
	 */
	public String getContent() {
		return bundle.textArea().getText();
	}
	
	/**
	 * @param choice the user choice of "open" or "save"
	 * @return null if cancelled : path of selected file if approved
	 */
	public String requestFilePath(String choice) {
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
	public void setContent(String content) {
		bundle.textArea().setText(content);
	}
	
	/**
	 * Converts a JOptionPane option into an enum YES, NO or CANCEL option.
	 * @param option the JOptionPane option to be converted
	 * @return the converted enum option
	 */
	public YesNoCancel optionConverterYesNoCancel(int option) {
		switch (option) {
			case JOptionPane.YES_OPTION:
				return YesNoCancel.YES;
			case JOptionPane.NO_OPTION:
				return YesNoCancel.NO;
			default:
				return YesNoCancel.CANCEL;
		}
	}
	
	/**
	 * Converts a JOptionPane option into an enum OK or CANCEL option.
	 * @param option the JOptionPane option to be converted
	 * @return the converted enum option
	 */
	public OkCancel optionConverterOkCancel(int option) {
		switch (option) {
			case JOptionPane.OK_OPTION:
				return OkCancel.OK;
			default:
				return OkCancel.CANCEL;
		}
	}
	
	/**
	 * Queries user to confirm save before open.
	 * @return the user choice
	 */
	public YesNoCancel confirmSaveBeforeOpen() {
		int option = JOptionPane.showConfirmDialog(
				null,
				"Do you want to save before opening?",
				"Save before open",
				JOptionPane.YES_NO_OPTION,
				JOptionPane.QUESTION_MESSAGE);
		
		return optionConverterYesNoCancel(option);
	}
	
	/**
	 * Queries user to confirm save before exit.
	 * @return the user choice
	 */
	public YesNoCancel confirmSaveBeforeExit() {
		int option = JOptionPane.showConfirmDialog(
				null,
				"Do you want to save before exiting?",
				"Save before exit",
				JOptionPane.YES_NO_CANCEL_OPTION,
				JOptionPane.QUESTION_MESSAGE);
		
		return optionConverterYesNoCancel(option);
	}
	
	/**
	 * Queries user to confirm exit.
	 * @return the user choice
	 */
	public OkCancel confirmExit() {
		int option = JOptionPane.showConfirmDialog(
				null,
				"Are you sure you want to exit?",
				"Confirm exit",
				JOptionPane.OK_OPTION,
				JOptionPane.QUESTION_MESSAGE);
		
		return optionConverterOkCancel(option);
	}
	
	/**
	 * Queries user to confirm switching UI.
	 */
	public OkCancel confirmSwitchUI() {
		int option = JOptionPane.showConfirmDialog(
				null,
				"Are you sure you want to switch UI? Unsaved changes will persist",
				"Confirm switch UI",
				JOptionPane.OK_CANCEL_OPTION,
				JOptionPane.QUESTION_MESSAGE);
		
		return optionConverterOkCancel(option);
	}
	
	/**
	 * Queries user to confirm creation of a new record.
	 * @return the user choice
	 */
	public OkCancel confirmCreate() {
		int option = JOptionPane.showConfirmDialog(
				null,
				"Unsaved progress will be lost",
				"Create new document?",
				JOptionPane.OK_CANCEL_OPTION,
				JOptionPane.QUESTION_MESSAGE);
		
		return optionConverterOkCancel(option);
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
}
