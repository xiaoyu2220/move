package org.rain.rainFM.bean;

import java.util.ArrayList;
import java.util.List;

public class FileTypeItems {
	String typeName = "";
	int typeCount = 0;
	boolean typeChecked = false;
	List<FileItem> typeFiles = new ArrayList<FileItem>();

	public String getFileList() {
		StringBuffer sb = new StringBuffer();
		sb.append("<html>");
		sb.append("<p style=\"color: red;font-size: 20px;\"><b>文件详细列表:</b></p><br>");
		for (FileItem item : typeFiles) {
			sb.append(item.getFilePath());
			sb.append("<br>");
		}
		sb.append("</html>");
		return sb.toString();
	}

	public String getFileListName() {
		StringBuffer sb = new StringBuffer();
		sb.append("<html>");
		sb.append("<p style=\"color: red;font-size: 20px;\"><b>文件详细列表:</b></p><br>");
		for (FileItem item : typeFiles) {
			sb.append(item.getFileName());
			sb.append("<br>");
		}
		sb.append("</html>");
		return sb.toString();
	}

	public String getTypeName() {
		return typeName;
	}

	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}

	public int getTypeCount() {
		return typeFiles.size();
//		return typeCount;
	}

	public void setTypeCount(int typeCount) {
		this.typeCount = typeCount;
	}

	public boolean isTypeChecked() {
		return typeChecked;
	}

	public void setTypeChecked(boolean typeChecked) {
		this.typeChecked = typeChecked;
	}

	public List<FileItem> getTypeFiles() {
		return typeFiles;
	}

	public boolean addTypeFile(FileItem fileItem) {
		typeFiles.add(fileItem);
		return true;
	}

	public boolean clearTypeFile() {
		typeFiles.clear();
		return true;
	}
}