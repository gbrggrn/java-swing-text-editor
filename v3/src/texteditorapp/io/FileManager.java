package main.java.texteditorapp.io;

import main.java.texteditorapp.model.Record;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;

/**
 * This class contains file operations (open, save) for this program.
 */
public class FileManager {

	/**
	 * Tries to write content to the path of the received record
	 * This method returns "false" if record is null
	 * This method returns "true" if save is successful
	 * @param currentRecordIn the record to save (contains path + content)
	 * @return false if record == null : true if save successful
	 */
	public static Boolean saveFile(Record currentRecordIn) {
		if (currentRecordIn == null) {
			return false;
		}
		
		String path = currentRecordIn.getPath();
		String content = currentRecordIn.getContent();
		
		try (BufferedWriter write = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(path), StandardCharsets.UTF_8))) {
			write.write(content);
			write.close();
		} catch (Exception e) {
			//Ignore stack trace because it messes up the console view.
			return false;
		}
		
		return true;
	}
	
	/**
	 * Tries to read a file from the received path
	 * This method returns null if received "path == null" OR "read fails"
	 * This method instantiates a new Record with the read path and content if read is successful
	 * @param path the path of the file to read
	 * @return null if "path == null" OR "read fails" : new Record(path, content) if read is successful
	 */
	public static Record loadFile(String path) {
		if (path == null) return null;
		
		StringBuilder content = new StringBuilder();
		
		try (BufferedReader read = new BufferedReader(new InputStreamReader(new FileInputStream(path), StandardCharsets.UTF_8))){
			String line;
			
			while ((line = read.readLine()) != null) {
				content.append(line).append(System.lineSeparator());
			}
			
			read.close();
			return new Record(path, content.toString());
			
		} catch (Exception e) {
			//Ignore stack trace because it messes up the console view.
			return null;
		}
	}
}
