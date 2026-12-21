package org.rain.rainFM;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Toolkit;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

import org.rain.rainFM.bean.AllFiles;
import org.rain.rainFM.bean.FileItem;
import org.rain.rainFM.bean.FileTypeItems;
import org.rain.rainFM.bean.FilesHome;
import org.rain.rainFM.bean.RainFChooseFiles;
import org.rain.rainFM.skin.RainBYMenuItem;
import org.rain.rainFM.skin.RainChecks;
import org.rain.rainFM.skin.RainJCheckBox;


public class RainFileMoveWindows extends JFrame {
	static final String MOVED_PATH = "D:\\晓雨\\";
	static boolean hasChooseed = false;

	public static String getFileNamesMove() {
		return fileNamesMove;
	}

	public static void setFileNamesMove(String fileNamesMove) {
		RainFileMoveWindows.fileNamesMove = fileNamesMove;
	}

	static RainFChooseFiles rainFiles;

	public final static int  XY = 50;
	public final static int XY_LEN = 40;
	static File fileToSave;
	static File fileToDoSave;

	static String fileNamesMove = "";

	static List<String> allDeskUp = new ArrayList<String>();

	public static File getFileToDoSave() {
		return fileToDoSave;
	}

	public static void setFileToDoSave(File fileToDoSave) {
		RainFileMoveWindows.fileToDoSave = fileToDoSave;
	}

	static FilesHome rainFilesHome = new FilesHome();
	static RainChecks checksFileItem = new RainChecks();
	static boolean hasRightCheck = false;

	static int barLenHome = 0;
	static int barTotalCountHome = 0;
	static int barShowCountHome = 0;
	static int barTotalShowHome = 100;
	static int barMiddleTotalShowHome = 0;
	static JLabel jlHome = new JLabel();

	static boolean moveStart = false;

	public static JLabel getJlHome() {
		return jlHome;
	}


	public static boolean isHasRightCheck() {
		return hasRightCheck;
	}

	public static void setHasRightCheck(boolean hasRightCheck) {
		RainFileMoveWindows.hasRightCheck = hasRightCheck;
	}

	public static FilesHome getRainFilesHome() {
		return rainFilesHome;
	}

	public static void setRainFilesHome(FilesHome rainFilesHome) {
		RainFileMoveWindows.rainFilesHome = rainFilesHome;
	}

	public static File getFileToSave() {
		return fileToSave;
	}

	public static void setFileToSave(File fileToSave) {
		RainFileMoveWindows.fileToSave = fileToSave;
	}

	public static RainFChooseFiles getRainFiles() {
		return rainFiles;
	}

	public static void setRainFiles(RainFChooseFiles rainFiles) {
		RainFileMoveWindows.rainFiles = rainFiles;
	}

	public static boolean isHasChooseed() {
		return hasChooseed;
	}

	public static void setHasChooseed(boolean hasChooseed) {
		RainFileMoveWindows.hasChooseed = hasChooseed;
	}

	private RainFileMoveWindows() {
		setTitle("晓雨文件整理软件");
		setSize(600, 800);
		setLayout(null);

		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		int centerX = (screenSize.width - this.getWidth()) / 2;
		int centerY = (screenSize.height - this.getHeight()) / 2;
		setLocation(centerX, centerY);

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	}

	public boolean moveFiles(String rainInFile, String rainToFile) {
		long lasting = System.currentTimeMillis();
		Path pathMove = Paths.get(rainInFile);
		Path pathMoveDone = Paths.get(rainToFile);
		try {
			Files.copy(pathMove, pathMoveDone, StandardCopyOption.REPLACE_EXISTING);
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean chooseFile(JFrame jf) {
		JFileChooser fileChooser = new JFileChooser("D:" + File.separator);
		fileChooser.setDialogTitle("选择被整理文件夹路径：");
		fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
		int returnValue = fileChooser.showOpenDialog(jf);
		if (returnValue == JFileChooser.APPROVE_OPTION) {
			File fileSelect = fileChooser.getSelectedFile();
			if (!isDeskRoot(fileSelect.getAbsolutePath())) {
				setHasChooseed(true);
				setFileToSave(fileSelect);
			} else {
				setHasChooseed(false);
				JOptionPane.showMessageDialog(jf, "不能选择盘根目录和C盘下文件，请选择盘中文件夹");
				return false;
			}
		} else {
			setHasChooseed(false);
			JOptionPane.showMessageDialog(jf, "没有选择被整理文件夹路径");
		}

		return true;
	}

	public void setWindowsUI(String windowsStyle, JFrame rainJrame) {
		try {
			UIManager.setLookAndFeel(windowsStyle);
			SwingUtilities.updateComponentTreeUI(rainJrame);

		} catch (ClassNotFoundException e1) {
			e1.printStackTrace();
		} catch (InstantiationException e1) {
			e1.printStackTrace();
		} catch (IllegalAccessException e1) {
			e1.printStackTrace();
		} catch (UnsupportedLookAndFeelException e1) {
			e1.printStackTrace();
		}
	}

	public JMenu addItemUp(JMenu jm, JFrame jWin) {
		UIManager.LookAndFeelInfo[] rlafSystems = UIManager.getInstalledLookAndFeels();
		for (UIManager.LookAndFeelInfo rlafsystem : rlafSystems) {
			RainBYMenuItem openItem = new RainBYMenuItem(rlafsystem.getName());
			openItem.setRainClassName(rlafsystem.getClassName());
			openItem.addActionListener(e -> {
				setWindowsUI(rlafsystem.getClassName(), jWin);
			});
			jm.add(openItem);
		}

		return jm;

	}

	public boolean isDeskRoot(String check) {
		boolean isRoot = false;
		for (String s : allDeskUp) {
			;
			if (check.toUpperCase().equals(s)) {
				;
				isRoot = true;
			} else if (check.toUpperCase().startsWith("C")) {
				isRoot = true;
			}
		}
		return isRoot;
	}



	public static void main(String[] args) {
		RainFileMoveWindows win = new RainFileMoveWindows();
		File directory = new File(MOVED_PATH);
		if (!directory.exists()) {
			directory.mkdir();
		}
		for (File desk : File.listRoots()) {
			allDeskUp.add(desk.getAbsolutePath().toUpperCase());
		}



		AllFiles rainAllFiles = new AllFiles();

		JMenuBar menuBar = new JMenuBar();

		JMenu fileMenu = new JMenu("皮肤风格");

		win.addItemUp(fileMenu, win);

		menuBar.add(fileMenu);

		JMenu fileMenuSelf = new JMenu("关于软件");
		JMenuItem jMenuItemSelf = new JMenuItem("晓雨软件帮助");

		jMenuItemSelf.addActionListener(eself -> {
			StringBuffer sb = new StringBuffer();
			sb.append("<html>");
			sb.append("<br>");
			sb.append("<p style=\"color: blue;font-size: 12px;\"><b>软件作者联系方式:</b><br>");
			sb.append("联系电子邮箱：xiaoyustudio@163.com");
			sb.append("<br>");
			sb.append("或者联系电子邮箱：rainbowstudio@yeah.net");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("</p></html>");
			JOptionPane.showMessageDialog(win, sb.toString());
		});

		fileMenuSelf.add(jMenuItemSelf);
		menuBar.add(fileMenuSelf);

		win.setJMenuBar(menuBar);

		JLabel jl = new JLabel("(原文件不删)整理文件按文件类型分类存储到D:\\晓雨\\");
		
		jl.setBounds(60, 0, 600, 50);
		jl.setForeground(Color.BLUE);
		jl.setFont(new Font("黑体", Font.BOLD, 20));
		win.add(jl);

		JButton jb = new JButton("选择被整理文件夹路径....");
		JButton jbDo = new JButton("整理被选择文件夹");
		jb.setBounds(130, XY, 300, 30);
		
		jb.addActionListener(e -> {

			Boolean cSelect = win.chooseFile(win);
			if (isHasChooseed() && cSelect) {
				jb.setEnabled(false);
				if (null != rainAllFiles.getFiles(getFileToSave().getAbsolutePath(), rainFilesHome)) {

					List<FileItem> itemFiles = rainFilesHome.getAllHome();

					win.repaint();

					Map<String, FileTypeItems> rainTypes = rainAllFiles.getAllFiletypes(rainFilesHome);
					for (Map.Entry<String, FileTypeItems> item : rainTypes.entrySet()) {
						String rainKey = item.getKey();
						FileTypeItems rainValue = item.getValue();
						String rainItem = String.valueOf(rainValue.getTypeCount());

						checksFileItem.addSelfCheckTip(win, rainKey, rainItem, rainValue.getFileListName(), true);
					}
					jb.setEnabled(false);
					jbDo.setVisible(true);
					win.repaint();
				} else {
					rainFilesHome.getAllHome().clear();
					rainAllFiles.clearAllFiletypes();
					jb.setEnabled(true);
					win.repaint();
				}
				win.repaint();
			}

		});
		win.add(jb);


		jlHome.setText("");
		jlHome.setBounds(130, XY + 2 * XY_LEN, 300, 30);
		jlHome.setForeground(Color.BLUE);
		win.add(jlHome);

		List<String> selectTypes = new ArrayList<String>();

		Thread th = new Thread(() -> {
			for (barMiddleTotalShowHome=0; moveStart; barMiddleTotalShowHome++) {// ?
				try {
					Thread.sleep(50);
					
				} catch (Exception e) {
					e.printStackTrace();
				}
				System.out.println("Home:" + getFileNamesMove() + "^^" + barLenHome + "^^"+barMiddleTotalShowHome);
				jlHome.setText(getFileNamesMove());
				

				}
			moveStart=false;


		});

//		JButton jbDo = new JButton("整理被选择文件夹");
		jbDo.setVisible(false);
		jbDo.setBounds(130, XY + XY_LEN, 300, 30);
		jbDo.addActionListener(e -> {
			if (isHasChooseed()) {
				jbDo.setEnabled(false);
				for (RainJCheckBox checkItem : checksFileItem.getCheckfiles()) {
					if (checkItem.isSelected()) {
						selectTypes.add(checkItem.getFileType());
					}

					checkItem.setEnabled(false);
				}
				win.doFileMovePath(selectTypes);
				List<FileItem> filesMoveItems = rainAllFiles.getFileSelected(selectTypes, rainFilesHome);
				if (filesMoveItems != null) {

					String movePathName = MOVED_PATH;


					moveStart = true;


					th.start();
					new Thread(()->{
						
					for (FileItem itemMove : filesMoveItems) {
						
						String moveDoneFile = MOVED_PATH +itemMove.getFileType()+"文件"+File.separator+ itemMove.getFileName();
						barLenHome++;
						barShowCountHome++;
						setFileNamesMove("文件移动中:" + itemMove.getFileName());

						win.moveFiles(itemMove.getFilePath(), moveDoneFile);

						if(barLenHome==(filesMoveItems.size())){
							moveStart = false;
							JOptionPane.showMessageDialog(win, "  被整理文件夹移动完成，文件目录为D:\\晓雨\\  ");
							System.out.println("$$");
						}
					}
					}).start();
					
				}

			} else {
				JOptionPane.showMessageDialog(win, "请选择被整理文件夹路径");
			}
		});
		win.add(jbDo);

		
		
		
		win.repaint();
		win.setVisible(true);

		moveStart = true;

	}


	public boolean doFileMovePath(List<String> selectTypes) {
		
		for(String typeSelct: selectTypes) {
			File directory = new File(MOVED_PATH+typeSelct+"文件"+File.separator);
			if (!directory.exists()) {
				directory.mkdir();
			}
		}
		return true;
	}
	public boolean start() {
		new Thread(() -> {
			while (moveStart) {
				try {
					Thread.sleep(5);
					System.out.println("Home:" + getFileNamesMove() + barLenHome);
					jlHome.setText(getFileNamesMove() + barLenHome);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}).start();

		return true;
	}

	public boolean start(RainFileMoveWindows win) {
		new Thread(() -> {
			while (moveStart) {
				try {
					Thread.sleep(50);
				} catch (Exception e) {
					e.printStackTrace();
				}
				System.out.println("Home:" + getFileNamesMove() + barLenHome);
				jlHome.setText(getFileNamesMove() + barLenHome);
				jlHome.repaint();
				win.repaint();

			}
		}).start();

		return true;
	}

	

}














