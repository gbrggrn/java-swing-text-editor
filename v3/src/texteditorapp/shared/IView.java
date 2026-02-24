package main.java.texteditorapp.shared;

import main.java.texteditorapp.shared.Choices.*;

/**
 * View interface for this program. <br>
 * Needs to be implemented by any view attached to mainController.
 */
public interface IView {
	public void runUI();
	public void setContent(String content);
	public String getContent();
	public ViewType getViewType();
	public void viewError(String message);
	public void viewConfirmation(String message);
	public YesNoCancel confirmSaveBeforeExit();
	public YesNoCancel confirmSaveBeforeOpen();
	public OkCancel confirmExit();
	public OkCancel confirmSwitchUI();
	public OkCancel confirmCreate();
	public String requestFilePath(String action);
	public void disposeSelf();
}