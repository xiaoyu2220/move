package org.rain.rainFM.skin;

import javax.swing.JMenuItem;

public class RainBYMenuItem extends JMenuItem {
	public RainBYMenuItem(String text) {
		super(text);
	}

	String rainClassName;

	public String getRainClassName() {
		return rainClassName;
	}

	public void setRainClassName(String rainClassName) {
		this.rainClassName = rainClassName;
	}

}
