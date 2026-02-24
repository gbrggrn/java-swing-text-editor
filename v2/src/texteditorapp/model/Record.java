package main.java.texteditorapp.model;

import java.io.Serializable;

public class Record implements Serializable {

	private static final long serialVersionUID = 1L;
	private String path;
	private String content;
	
	//Chained
	public Record() {
		this(null, "");
	}
	
	//Chained
	public Record(String pathIn, String contentIn) {
		this.path = pathIn;
		this.content = contentIn;
	}
	
	/**
	 * @return the content of this instance
	 */
	public String getContent() {
		return this.content;
	}
	
	/**
	 * @return the path of this instance
	 */
	public String getPath() {
		return this.path;
	}
	
	/**
	 * Sets the content of this instance
	 * @param contentIn the content to set
	 */
	public void setContent(String contentIn) {
		this.content = contentIn;
	}
	
	/**
	 * Sets the path of this instance
	 * @param pathIn the path to set
	 */
	public void setPath(String pathIn) {
		this.path = pathIn;
	}
}
