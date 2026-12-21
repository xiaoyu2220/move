package org.rain.rainFM.bean;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class RainFChooseFiles {
	boolean hasFile = false;
	List<File> checkfiles = new ArrayList();

	public boolean isHasFile() {
		return hasFile;
	}

	public void setHasFile(boolean hasFile) {
		this.hasFile = hasFile;
	}

	public boolean addFile(File f) {
		checkfiles.add(f);
		return true;
	}

	public List<File> getCheckfiles() {
		return checkfiles;
	}

}