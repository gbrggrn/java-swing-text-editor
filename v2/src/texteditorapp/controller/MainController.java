package main.java.texteditorapp.controller;

import main.java.texteditorapp.model.RecordManager;

public class MainController {
	
	private final RecordManager recordManager;
	
	public MainController() {
		recordManager = new RecordManager();
	}

	/**
	 * Opens the file at the specified part and returns its' content
	 * 
	 * If the file can not be opened, this method returns null
	 * @param path the path of the file to be opened
	 * @return the content of the record to be opened or null
	 */
	public String open(String path) {
		if (recordManager.open(path)) {
			return recordManager.getCurrentContent();
		}
		
		return null;
	}
	
	/**
	 * @return path the path of the current record active in recordManager
	 */
	public String getCurrentPath() {
		return recordManager.getCurrentPath();
	}

	/**
	 * Calls recordManager to update content of the current record, then calls it to save
	 * @param path the path of the file to save
	 * @param content the content to save
	 * @return true if save successful, false if not
	 */
	public Boolean saveAs(String path, String content) {
		recordManager.updateContent(content);
		if (recordManager.save().equals(false)) {
			return false;
		}
		
		return true;
	}
	
	/**
	 * Creates a new record and returns its' content
	 * @return the content of the newly created record (empty)
	 */
	public String createNew() {
		recordManager.createRecord();
		
		return recordManager.getCurrentContent();
	}
	
	/**
	 * Exits with code "0" (good exit)
	 */
	public void exit() {
		System.exit(0);
	}
}
