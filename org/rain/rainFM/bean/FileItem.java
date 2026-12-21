package org.rain.rainFM.bean;

public class FileItem {
	String fileName;
	String filePath;
	String fileType;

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
//		return fileType;
		return getFileExt(fileName);
	}

	public void setFileType(String fileType) {
		this.fileType = fileType;

	}

	String getFileExt(String fileName) {
		if (fileName == null) {
			return "";
		}
		int lastDoIndex = fileName.lastIndexOf('.');
		return lastDoIndex <= 0 ? "" : fileName.substring(lastDoIndex + 1).toLowerCase();
	}
}
