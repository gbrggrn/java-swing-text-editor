package main.java.texteditorapp;

import main.java.texteditorapp.controller.MainController;

/**
 * This class is the starting point of this program.
 */
public class App {

	/**
	 * Instantiates mainController. <br>
	 * Calls mainController.switchUI() to trigger first UI switch prompt.
	 * @param args
	 */
	public static void main(String[] args) {
		MainController mainController = new MainController();

		mainController.switchUI();
	}
}