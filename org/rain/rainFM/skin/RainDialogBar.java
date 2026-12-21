package org.rain.rainFM.skin;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JProgressBar;
import javax.swing.SwingUtilities;

public class RainDialogBar extends JDialog {
	static boolean noDo = false;
	static boolean hasFinish = false;
	static int barLen = 0;
	static RainBarGo bar = new RainBarGo();
	static JLabel jl = new JLabel("正移动文件:");
	static JLabel jlDone = new JLabel();
	static JLabel jlCount = new JLabel("文件移动总数比例:");
	
	static String moveFile = "";
	static String moveFileCount = "";
	
	
	
	
	
	public static boolean isNoDo() {
		return noDo;
	}
	public static void setNoDo(boolean noDo) {
		RainDialogBar.noDo = noDo;
	}
	public static boolean isHasFinish() {
		return hasFinish;
	}
	public static void setHasFinish(boolean hasFinish) {
		RainDialogBar.hasFinish = hasFinish;
	}
	public static int getBarLen() {
		return barLen;
	}
	public static void setBarLen(int barLen) {
		RainDialogBar.barLen = barLen;
	}
	public static RainBarGo getBar() {
		return bar;
	}
	public static void setBar(RainBarGo bar) {
		RainDialogBar.bar = bar;
	}
	public static JLabel getJl() {
		return jl;
	}
	public static void setJl(JLabel jl) {
		RainDialogBar.jl = jl;
	}
	public static JLabel getJlDone() {
		return jlDone;
	}
	public static void setJlDone(JLabel jlDone) {
		RainDialogBar.jlDone = jlDone;
	}
	public static JLabel getJlCount() {
		return jlCount;
	}
	public static void setJlCount(JLabel jlCount) {
		RainDialogBar.jlCount = jlCount;
	}
	public static String getMoveFile() {
		return moveFile;
	}
	public static void setMoveFile(String moveFile) {
		RainDialogBar.moveFile = moveFile;
	}
	public static String getMoveFileCount() {
		return moveFileCount;
	}
	public static void setMoveFileCount(String moveFileCount) {
		RainDialogBar.moveFileCount = moveFileCount;
	}
	RainDialogBar(JFrame owner, String title, boolean modal){
		super(owner, title, modal);
		setSize(600, 400);
		setResizable(false);
		setLayout(null);


		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		int centerX = (screenSize.width - this.getWidth()) / 2;
		int centerY = (screenSize.height - this.getHeight()) / 2;
		setLocation(centerX, centerY);
		
		setVisible(true);
		
		JLabel jlTip = new JLabel("所选文件移动中...");
		jlTip.setForeground(Color.BLUE);
		jlTip.setBounds(150, 20, 300, 40);

		add(jlTip);

//		JLabel jl = new JLabel("文件移动:");
		jl.setBounds(150, 60, 600, 30);
		add(jl);

//		RainBarGo bar = new RainBarGo();
		bar.setBounds(150, 100, 300, 30);
		add(bar);
		
//		JLabel jlCount = new JLabel("文件移动总数比例:");
		jlCount.setBounds(150, 140, 300, 30);
		add(jlCount);
		
		//移动完成
//		JLabel jlDone = new JLabel();
		jlDone.setForeground(Color.red);
		jlDone.setBounds(150, 170, 300, 30);
		add(jlDone);
		


		JButton jb = new JButton("取消移动文件");
		
		jb.addActionListener(e -> {
			jb.setEnabled(false);
			noDo = true;
//			toActionGo();
			for(int j=0;j<100;j++) {
				try {
					Thread.sleep(20);
				} catch (Exception ejb) {
					ejb.printStackTrace();
				}
			jlCount.setText("文件移动总数R"+j);
			}

		});
		jb.setBounds(150, 200, 300, 30);
//		jb.setBounds(150, 200, 300, 30);
		add(jb);
		setVisible(true);
		
//		for(int j=0;j<100;j++) {
//			try {
//				Thread.sleep(20);
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//			jlCount.setText("文件移动总数"+j);
//			
//		}
		
//		JButton jbClose = new JButton("关闭回到主窗体");
//		jbClose.addActionListener(e -> {
//			jbClose.setEnabled(false);
//			noDo = true;
//		});
//		jbClose.setBounds(150, 240, 300, 30);
////		jbClose.setBounds(150, 240, 300, 30);
//		rainDialog.add(jbClose);
		
//		repaint();
//		
//		new Thread(() -> {
//			try {
//			for (; barLen <= 100; barLen++) {
//				
//					if (!noDo) {
//						Thread.sleep(20);
//						jl.setText(getMoveFile()+barLen);
////						jlCount.setText("文件移动总数比例:"+moveFileCount);
////						System.out.println("@@正在移动文件:"+moveFile);
//						bar.setValue(barLen);
//						
//					}else {
//						return;
//					}
//				
//			}
//			} catch (Exception ex) {
//				ex.printStackTrace();
//			}
//			
//			if(barLen==101) {
//				hasFinish=true;
//				
//				jlDone.setText("移动完成");
//			}
//		}).start();
		setVisible(true);
	}
//	public  void toActionWinFinish() {
//
//		RainDialog rainDialog = new RainDialog();
//
//		JLabel jlTip = new JLabel("所选文件移动中...");
//		jlTip.setForeground(Color.BLUE);
//		jlTip.setBounds(150, 20, 300, 40);
//
//		rainDialog.add(jlTip);
//
//		JLabel jl = new JLabel("文件移动:");
//		jl.setBounds(150, 60, 300, 30);
//		rainDialog.add(jl);
//
//		RainBar bar = new RainBar();
//		bar.setBounds(150, 100, 300, 30);
//		rainDialog.add(bar);
//		
//		//移动完成
//		JLabel jlDone = new JLabel();
//		jlDone.setForeground(Color.red);
//		jlDone.setBounds(150, 140, 300, 30);
//		rainDialog.add(jlDone);
//
//		JButton jb = new JButton("取消移动文件");
//		jb.addActionListener(e -> {
//			jb.setEnabled(false);
//			noDo = true;
//		});
//		jb.setBounds(150, 200, 300, 30);
//		rainDialog.add(jb);
//		
//		JButton jbClose = new JButton("关闭回到主窗体");
//		jbClose.addActionListener(e -> {
//			jbClose.setEnabled(false);
//			noDo = true;
//		});
//		jbClose.setBounds(150, 240, 300, 30);
//		rainDialog.add(jbClose);
//		
//		rainDialog.repaint();
//		new Thread(() -> {
////			SwingUtilities.invokeLater(() -> {
//			for (; barLen <= 100; barLen++) {
//				try {
//					if (!noDo) {
//						Thread.sleep(5);
////						jl.setText(getMoveFile()+barLen);
////						jlCount.setText("文件移动总数比例:"+barLen);
//						bar.setValue(barLen);
//						
//					}else {
//						return;
//					}
//				} catch (Exception ex) {
//					ex.printStackTrace();
//				}
//			}
//			
//			if(barLen==101) {
//				hasFinish=true;
//				
//				jlDone.setText("移动完成");
//			}
////			});
//			
//		}).start();
//	}
	public void toActionGo() {
		new Thread(() -> {
			try {
				this.repaint();
			for (; barLen <= 100; barLen++) {
				
					if (!noDo) {
						Thread.sleep(20);
						jl.setText(getMoveFile());
//						jlCount.setText("文件移动总数比例:"+moveFileCount);
//						System.out.println("@@正在移动文件:"+moveFile);
						bar.setValue(barLen);
						
					}else {
						return;
					}
				this.repaint();
			}
			} catch (Exception ex) {
				ex.printStackTrace();
			}
			
			
			if(barLen==101) {
				hasFinish=true;
				
				jlDone.setText("移动完成");
			}
		}).start();
	}
	static int barLenHome = 3;
	static int barTotalCountHome = 12;
	static int barShowCountHome = 0;
	static int barTotalShowHome = 100;
	public static void main(String[] args) {
//		barShowCountHome=barTotalShowHome/barLenHome;
//		barShowCountHome=(barTotalCountHome*barTotalShowHome/((barTotalCountHome/barLenHome)*barTotalCountHome));
//		System.out.println(barShowCountHome);
		JFrame owner=new JFrame();
		owner.setSize(600, 800);
		owner.setLayout(null);

		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		int centerX = (screenSize.width - owner.getWidth()) / 2;
		int centerY = (screenSize.height - owner.getHeight()) / 2;
		owner.setLocation(centerX, centerY);

		owner.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		owner.setVisible(true);
		
		
		
		
		RainDialogBar b=new RainDialogBar(owner, "move", false);//true is save
//		b.toActionWinFinish();
		b.toActionGo();
//		b.repaint();
		
//		for(int j=0;j<100;j++) {
//			try {
//				Thread.sleep(20);
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//			jlCount.setText("文件移动总数R"+j);
//			
//		}
	}

}
