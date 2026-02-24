package main.java.texteditorapp.controller;

import main.java.texteditorapp.AppViewFactory;
import main.java.texteditorapp.model.RecordManager;
import main.java.texteditorapp.shared.IView;
import main.java.texteditorapp.shared.Choices.*;

/**
 * This class contains the main controller for this program.
 */
public class MainController {
	
	//Class variables
	private final RecordManager recordManager;
	private IView currentView;
	
	
	/**
	 * Constructor instantiates recordManager.
	 */
	public MainController() {
		recordManager = new RecordManager();
	}
	
	/**
	 * Sets the current view instance.<br>
	 * Calls runUI() for the current view instance to build the UI.<br>
	 * Sets the current content in the current view.
	 * @param viewIn the view instance to be used.
	 */
	public void setView(IView viewIn) {
		this.currentView = viewIn;
		currentView.runUI();
		currentView.setContent(recordManager.getCurrentContent());
	}
	
	/**
	 * If there is a current view attached: makes view query user whether to switch. <br>
	 * If there is no current view attached: creates a new instance of AppViewFactory to let the user select a new view.
	 */
	public void switchUI() {
		ViewType viewType = null;
		
		if (currentView != null) {
			OkCancel choice = currentView.confirmSwitchUI();
			
			//Get current viewType for fallback option
			viewType = currentView.getViewType();
			
			switch (choice) {
				case OK:
					currentView.disposeSelf();
					break;
				case CANCEL:
					return;
			}
		}
		
		new AppViewFactory(this, viewType);
	}

	
	/**
	 * If the current record has no save path: queries user to save before open.<br>
	 * If YES to save before open: calls saveAs().<br>
	 * If CANCEL: returns to view. <br>
	 * If NO: makes view query user for path, saves to path if (path != null).
	 */
	public void open() {
		if (recordManager.getCurrentPath() == null) {
			YesNoCancel choice = currentView.confirmSaveBeforeOpen();
			
			switch (choice) {
				case YES:
					saveAs("saveAs");
					break;
				case NO:
					break;
				case CANCEL:
					return;
			}
		}
		
		String path = currentView.requestFilePath("open");
		
		if (path == null) {
			return;
		}
		
		if (!recordManager.open(path)) {
			currentView.viewError("Something went wrong. Could not open file at path: " + path);
			return;
		}
		else {
			currentView.viewConfirmation("File opened successfully from path: " + path);
			currentView.setContent(recordManager.getCurrentContent());
		}
	}

	/**
	 * Gets the path of the current record.<br>
	 * If (path == null): makes view query user for path.<br>
	 * If user provided path == null: returns to view. <br>
	 * Updates the content of the current record and saves record to path.<br>
	 * @param action action string to relay to requestFilePath() used for determining which dialog to display
	 */
	public void saveAs(String action) {
		String path = recordManager.getCurrentPath();
		
		if (path == null) {
			path = currentView.requestFilePath(action);
			
			if (path == null) {
				currentView.viewError("Path can not be null");
				return;
			}
			
			recordManager.setCurrentPath(path);
		}
		
		recordManager.setCurrentContent(currentView.getContent());
		
		if (recordManager.save().equals(false)) {
			currentView.viewError("Path: " + path + " - could not be resolved. Saved to project root directory");
		}
		else {
			currentView.viewConfirmation("File saved to: " + path);
		}
	}
	
	/**
	 * Makes view query user to confirm create new.<br>
	 * If OK: makes recordManager create a new record and sets the content of that record in the view.<br>
	 * If CANCEL: returns to view.
	 */
	public void createNew() {
		OkCancel choice = currentView.confirmCreate();
		
		switch (choice) {
			case OK:
				recordManager.createRecord();
				currentView.setContent(recordManager.getCurrentContent());
				break;
			case CANCEL:
				return;
		}
	}
	
	/**
	 * Makes the view query user to confirm save before exit.<br>
	 * If YES: calls saveAs(), exitChoice() to confirm exit.<br>
	 * If NO: calls exitChoice() to confirm exit.<br>
	 * If CANCEL: returns to view.
	 */
	public void exit() {
		YesNoCancel choice = currentView.confirmSaveBeforeExit();
		
		switch (choice) {
			case YES: 
				saveAs("save");
				exitChoice();
				break;
			case NO:
				exitChoice();
				break;
			case CANCEL:
				return;
		}
	}
	
	/**
	 * Makes view query user to confirm exit.<br>
	 * If OK: exits system with code "0" (good exit).<br>
	 * If CANCEL: returns to view.
	 */
	public void exitChoice() {
		OkCancel exitChoice = currentView.confirmExit();
		
		switch (exitChoice) {
			case OK:
				System.exit(0);
			case CANCEL:
				return;
		}
	}
}
