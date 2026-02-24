package main.java.texteditorapp.model;

import main.java.texteditorapp.io.FileManager;

public class RecordManager {
	
	private Record currentRecord;
	
	public RecordManager() {
		currentRecord = createRecord();
	}
	
	/**
	 * @return path of the current record
	 */
	public String getCurrentPath() {
		return currentRecord.getPath();
	}
	
	/**
	 * @return content of the current record
	 */
	public String getCurrentContent() {
		return currentRecord.getContent();
	}

	/**
	 * Instantiates a new Record and assigns it to currentRecord
	 * @return the current record instance
	 */
	public Record createRecord() {
		currentRecord = new Record();
		
		return currentRecord;
	}
	
	/**
	 * Calls fileManager to load a file from the received path
	 * If fileManager returns "null", this method returns "false"
	 * If fileManager returns "Record", that instance of record is set to currentRecord and "true" is returned
	 * @param pathIn the path of the file to open
	 * @return true if "open" successful : false if not
	 */
	public Boolean open(String pathIn) {
		Record loaded = FileManager.loadFile(pathIn);
		
		if (loaded == null) return false;
		
		currentRecord = loaded;
		
		return true;
	}
	
	/**
	 * @return the boolean result of FileManager.saveFile() - true if successful save : false if not
	 */
	public Boolean save() {
		return FileManager.saveFile(currentRecord);
	}
	
	/**
	 * Sets the content of the current record
	 * @param contentIn the content to set
	 */
	public void updateContent(String contentIn) {
		currentRecord.setContent(contentIn);
	}
}
