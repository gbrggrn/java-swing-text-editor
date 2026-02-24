package main.java.texteditorapp.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class ViewListener extends WindowAdapter implements ActionListener{
	
	private final View view;
	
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
