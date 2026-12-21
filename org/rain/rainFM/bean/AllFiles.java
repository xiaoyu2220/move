package org.rain.rainFM.bean;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public class AllFiles {
	Map<String, FileTypeItems> allFiletypes = new HashMap<String, FileTypeItems>();

	public Map<String, FileTypeItems> getAllFiletypes() {

		return allFiletypes;
	}

	public Map<String, FileTypeItems> getAllFiletypes(FilesHome fh) {
		allFiletypes.clear();
		getFileTypes(fh);

		return allFiletypes;
	}

	public boolean clearAllFiletypes() {
		allFiletypes.clear();
		return true;
	}

	public FilesHome getFiles(String inPath, FilesHome fh) {
		Path checkPath = Paths.get(inPath);

		try (Stream<Path> pathFiles = Files.walk(checkPath)) {
			pathFiles.filter(Files::isRegularFile).forEach(path -> {
				FileItem fi = new FileItem();
				fi.setFileName(path.getFileName().toString());
				fi.setFilePath(path.toAbsolutePath().toString());
				fh.addFileItem(fi);
//				System.out.println(path.toAbsolutePath());

			});

		} catch (Exception e) {

			e.printStackTrace();
			return null;
		}
		return fh;
	}

	public List<FileItem> getFileSelected(List<String> typeSelect, FilesHome fh) {

		List<FileItem> fileItems = fh.getAllHome();
		List<FileItem> fileItemsSelects = new ArrayList<FileItem>();
		for (FileItem item : fileItems) {
			if (typeSelect.contains(item.getFileType())) {
				fileItemsSelects.add(item);
//				System.out.println("$$"+item.getFileType());
			}
		}

		return fileItemsSelects;
	}

	public boolean getFileTypes(FilesHome fh) {
		Map<String, FileTypeItems> allTypeItem = new HashMap<String, FileTypeItems>();

		List<FileItem> fileItems = fh.getAllHome();
		List<String> allFiletypesList = new ArrayList<String>();

		for (FileItem item : fileItems) {
			if (!allFiletypesList.contains(item.getFileType())) {
				allFiletypesList.add(item.getFileType());

				FileTypeItems typeItem = allTypeItem.get(item.getFileType());
				if (null != typeItem) {
					FileTypeItems filetypes = typeItem;
					filetypes.addTypeFile(item);
					allTypeItem.put(item.getFileType(), filetypes);
				} else {
					FileTypeItems filetypes = new FileTypeItems();
					filetypes.addTypeFile(item);
					allTypeItem.put(item.getFileType(), filetypes);
				}

			} else {
				FileTypeItems filetypes = allTypeItem.get(item.getFileType());

				filetypes.addTypeFile(item);
				allTypeItem.put(item.getFileType(), filetypes);
			}

		}
		for (String fileType : allFiletypesList) {
			allFiletypes.put(fileType, allTypeItem.get(fileType));
		}
//		System.out.println("$$$"+allTypeItem.size());
		return true;
	}
}
