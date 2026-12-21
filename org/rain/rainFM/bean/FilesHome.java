package org.rain.rainFM.bean;

import java.util.ArrayList;
import java.util.List;


public class  FilesHome {
	List<FileItem> allHome = new ArrayList<FileItem>();

	public boolean addFileItem(FileItem item) {
		allHome.add(item);
		return true;
	}

	public List<FileItem> getAllHome() {
		return allHome;
	}

}
