package main.java.texteditorapp.view;

import javax.swing.JPanel;
import javax.swing.JTextArea;

/**
 * Bundles a panel and a textArea so as to make both accessible in one return statement.
 */
public record MainPanelBundle(JPanel panel, JTextArea textArea) {}
