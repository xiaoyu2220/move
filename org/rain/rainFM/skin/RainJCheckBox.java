package org.rain.rainFM.skin;
import javax.swing.JCheckBox;

public class RainJCheckBox extends JCheckBox {
	String fileName;
	String filePath;
	String fileType;
	boolean hasChecked;

	public boolean isHasChecked() {
		return hasChecked;
	}

	public void setHasChecked(boolean hasChecked) {
		this.hasChecked = hasChecked;
	}

	RainJCheckBox(String name, boolean check) {
		super(name, check);
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public String getFileType() {
		return fileType;
	}

	public void setFileType(String fileType) {
		this.fileType = fileType;
	}

}