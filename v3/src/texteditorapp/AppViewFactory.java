package main.java.texteditorapp;

import javax.swing.JOptionPane;
import main.java.texteditorapp.controller.MainController;
import main.java.texteditorapp.shared.IView;
import main.java.texteditorapp.view.View;
import main.java.texteditorapp.view.ViewConsole;
import main.java.texteditorapp.shared.Choices.ViewType;

/**
 * This class is built as a unit which both prompts the user for view choice and instantiates the chosen view.
 */
public class AppViewFactory {
	
	//Class variables
	private final MainController controller;
	private final ViewType currentViewType;
	
	/**
	 * Constructor initializes class variables and calls chooseView() to display prompt.
	 * @param controllerIn the instance of controller alive for this run
	 * @param currentViewTypeIn the enum representation of the type of view to instantiate
	 */
	public AppViewFactory(MainController controllerIn, ViewType currentViewTypeIn) {
		controller = controllerIn;
		currentViewType = currentViewTypeIn;
		chooseView();
	}
	
	/**
	 * Prompts user for choice between console or swing UI. <br>
	 * Makes the controller set the returned view from createView(). 
	 */
	public void chooseView() {
		Object[] options = { "Console", "Swing" };
		
		int choice = JOptionPane.showOptionDialog(
				null,
				"Choose a view: Console or Swing",
				"Choose view",
				JOptionPane.YES_NO_OPTION,
				JOptionPane.QUESTION_MESSAGE,
				null,
				options,
				options[0]);
		
		switch (choice) {
			case 0:
				controller.setView(viewCreator(ViewType.CONSOLE));
				break;
			case 1:
				controller.setView(viewCreator(ViewType.SWING));
				break;
			default:
				//If a view exists
				if (currentViewType != null) {
					controller.setView(viewCreator(currentViewType));
				}
				//Else default to swing view
				else {
					controller.setView(viewCreator(ViewType.SWING));
				}
		}
	}
	
	/**
	 * A factory creator-method that instantiates and returns either a console or swing view based on a selection enum. <br>
	 * This method defaults to a swing view if choice is corrupted.
	 * @param choiceIn the choice of view
	 */
	public IView viewCreator(ViewType choiceIn) {
		switch(choiceIn) {
			case CONSOLE:
				ViewConsole consoleView = new ViewConsole(controller);
				return consoleView;
			case SWING:
				View swingView = new View(controller);
				return swingView;
		}
		
		//Factory method needs to return an instance of IView
		View defaultSwingView = new View(controller);
		return defaultSwingView;
	}
}
