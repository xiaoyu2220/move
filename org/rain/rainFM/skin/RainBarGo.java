package org.rain.rainFM.skin;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JProgressBar;

public class RainBarGo extends JProgressBar {
	RainBarGo() {
		super();
		setMinimum(0);
		setMaximum(100);
		setPreferredSize(new Dimension(300, 30));
		setStringPainted(true);
		setForeground(Color.BLUE);

	}
}