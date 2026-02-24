package main.java.texteditorapp;

import main.java.texteditorapp.controller.MainController;
import main.java.texteditorapp.view.View;

public class App {

	
	/**
	 * Instantiates mainController and the view.
	 * Passes a reference to this instance of mainController to view.
	 * Calls view.runUI() to start building the UI.
	 * @param args
	 */
	public static void main(String[] args) {
		MainController mainController = new MainController();
		View view = new View(mainController);
		
		view.runUI();
	}
}