package main.java.texteditorapp.view;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

import main.java.texteditorapp.controller.MainController;
import main.java.texteditorapp.shared.Choices.ViewType;
import main.java.texteditorapp.shared.Choices.OkCancel;
import main.java.texteditorapp.shared.Choices.YesNoCancel;
import main.java.texteditorapp.shared.IView;

/**
 * This class contains the console view of this program.
 */
public class ViewConsole implements IView {
	
	//Class variables
	private final MainController controller;
	private final Scanner scanner;
	private List<Integer> validMenuChoices;
	private List<String> validYesNo;
	private List<String> validOkCancel;
	private List<String> lines;
	
	/**
	 * Constructor initializes class variables. <br>
	 * @param controllerIn the instance of controller alive for this run
	 */
	public ViewConsole(MainController controllerIn) {
		controller = controllerIn;
		scanner = new Scanner(System.in);
		validMenuChoices = List.of(1, 2, 3, 0); //Set valid menu choices
		validYesNo = List.of("y", "n"); //Set "y" & "n" as valid choices
		validOkCancel = List.of("ok", "cancel"); // Set "ok" & "cancel" as valid choices
		lines = new ArrayList<String>();
	}
	
	/**
	 * Returns the enum type representation of this class.
	 */
	public ViewType getViewType() {
		return ViewType.CONSOLE;
	}
	
	/**
	 * Displays the main menu in the console and handles choices
	 */
	public void runUI() {
		int choice = 100;
		
		while (!validMenuChoices.contains(choice)) {
			System.out.println("--- Console Text Editor Menu ---");
			
			System.out.println("1. Read file");
			System.out.println("2. Create new");
			System.out.println("3. Switch UI");
			System.out.println("0. Exit");
			
			System.out.println("Enter your choice: ");
			
			choice = scanner.nextInt();
			scanner.nextLine(); //Remove newline left after nextInt that caused the chosen option to appear twice
		}
		
		switch (choice) {
			case 1:
				controller.open();
				break;
			case 2:
				controller.createNew();
				break;
			case 3:
				controller.switchUI();
				break;
			case 0:
				controller.exit();
			default:
				runUI();
		}
	}
	
	/**
	 * Queries the user for a file path
	 * @return the entered file path
	 */
	@Override
	public String requestFilePath(String action) {
		String path = null;
		
		if (action.equals("open")) {
			System.out.println("Enter the path of the file: ");
			path = scanner.nextLine().trim();
		}
		else if (action.equals("save") || action.equals("saveAs")) {
			System.out.println("Enter the path of the file to save: ");
			path = scanner.nextLine().trim();
		}
		
		return path;
	}
	
	/**
	 * Displays a records content in the console.<br>
	 * Clears the "lines" ArrayList.<br>
	 * Splits the incoming string at line breaks into a String array.<br>
	 * Adds the string array elements as separate entries to the lines ArrayList.<br>
	 * Prints each line to the console.<br>
	 * Calls runUI() for main menu display.<br>
	 * @param contentIn the content string to be displayed
	 */
	@Override
	public void setContent(String contentIn) {
		lines.clear();
		
		String[] split = contentIn.split("\n");
		Collections.addAll(lines, split);
		
		System.out.println("- - - - - Displaying current record - - - - - -");
		for (String line : lines) {
			System.out.println(line);
		}
		System.out.println("- - - - - End of current record - - - - - -");
		
		runUI();
	}

	/**
	 * If editing was enabled: returns the current content. <br>
	 * @return the current content string.
	 */
	@Override
	public String getContent() {
		// TODO Auto-generated method stub
		return null;
	}

	/**
	 * Displays an error message.
	 * @param message the message to be displayed.
	 */
	@Override
	public void viewError(String message) {
		System.out.println(message);
	}

	/**
	 * Displays a confirmation message.
	 * @param message the message to be displayed.
	 */
	@Override
	public void viewConfirmation(String message) {
		System.out.println(message);
	}

	/**
	 * Queries user about saving before exiting the program. <br>
	 * If YES: returns the enum representation of the choice YES. <br>
	 * If NO: returns the enum representation of the choice NO.
	 * @return the enum representation of the user choice.
	 */
	@Override
	public YesNoCancel confirmSaveBeforeExit() {
		String choice = "";
		
		while (!validYesNo.contains(choice)) {
			System.out.println("Do you want to save before exit? (y/n)");
			
			choice = scanner.nextLine();
		}
		
		if (choice.equals("y")) {
			return YesNoCancel.YES;
		}
		return YesNoCancel.NO;
	}

	/**
	 * Queries user about saving before opening a new file. <br>
	 * If YES: returns the enum representation of choice YES. <br>
	 * If NO: returns the enum representation of choice NO.
	 * @return the enum representation of the user choice.
	 */
	@Override
	public YesNoCancel confirmSaveBeforeOpen() {
		String choice = "";
		
		while (!validYesNo.contains(choice)) {
			System.out.println("Do you want to save before open? (y/n)");
			
			choice = scanner.nextLine();
		}
		
		if (choice.equals("y")) {
			return YesNoCancel.YES;
		}
		return YesNoCancel.NO;
	}

	/**
	 * Queries user about exiting the program. <br>
	 * If OK: returns enum representation of choice OK. <br>
	 * If CANCEL: returns enum representation of choice CANCEL.
	 * @return the enum representation of the user choice.
	 */
	@Override
	public OkCancel confirmExit() {
		String choice = "";
		
		while (!validOkCancel.contains(choice)) {
			System.out.println("Do you want to exit? (ok/cancel)");
			
			choice = scanner.nextLine();
		}
		
		if (choice.equals("ok")) {
			System.out.println("Exiting...");
			return OkCancel.OK;
		}
		return OkCancel.CANCEL;
	}

	/**
	 * Queries user for switching of UI. <br>
	 * If OK: returns enum representation of choice OK.<br>
	 * If CANCEL: returns enum representation of choice CANCEL.
	 * @return the enum representation of the user choice.
	 */
	@Override
	public OkCancel confirmSwitchUI() {
		String choice = "";
		
		while (!validOkCancel.contains(choice)) {
			System.out.println("Do you want to switch UI? (ok/cancel)");
			
			choice = scanner.nextLine();
		}
		
		if (choice.equals("ok")) {
			return OkCancel.OK;
		}
		runUI();
		return OkCancel.CANCEL;
	}

	/**
	 * Queries user for creation of a new record.<br>
	 * If OK: returns enum representation of choice OK.<br>
	 * If CANCEL: returns enum representation of choice CANCEL.
	 * @return the enum representation of the user choice
	 */
	@Override
	public OkCancel confirmCreate() {
		String choice = "";
		
		while (!validOkCancel.contains(choice)) {
			System.out.println("Do you want to create a new record? (ok/cancel)");
			
			choice = scanner.nextLine();
		}
		
		if (choice.equals("ok")) {
			System.out.println("New record created, it's not saved");
			return OkCancel.OK;
		}
		System.out.println("Displaying current record");
		return OkCancel.CANCEL;
	}
	
	/**
	 * No windows to dispose for the console view.
	 */
	@Override
	public void disposeSelf() {
		return;
	}
}
