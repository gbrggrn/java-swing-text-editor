package main.java.texteditorapp.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * This class contains listener logic applied to the swing view of this application.
 */
public class ViewListener extends WindowAdapter implements ActionListener{
	
	//Class variables
	private final View view;
	
	/**
	 * Constructor initializes class variables.
	 * @param viewIn the instance of View (swing) that events are to be relayed to
	 */
	public ViewListener(View viewIn) {
		view = viewIn;
	}

	/**
	 *Overrides the actionPerformed method of ActionListener
	 *Calls for the view to handle the event and passes the actionCommand of the ActionEvent
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		view.handleEvent(e.getActionCommand());
	}
	
	/**
	 *Overrides the windowClosing method of WindowAdapter
	 *Calls for the view to handle the event with actionCommand "exit"
	 */
	@Override
	public void windowClosing(WindowEvent w) {
		view.handleEvent("exit");
	}
}
