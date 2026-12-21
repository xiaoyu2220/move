package org.rain.rainFM.skin;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JFrame;

import org.rain.rainFM.RainFileMoveWindows;


public class RainChecks {
	boolean hasFile = false;
//	List<JCheckBox> checkfiles = new ArrayList<JCheckBox>();
	List<RainJCheckBox> checkfiles = new ArrayList<RainJCheckBox>();

	public List<RainJCheckBox> getCheckfiles() {
		return checkfiles;
	}

	public boolean addCheck(JFrame win, String show, String id) {

		int checkXY = RainFileMoveWindows.XY + RainFileMoveWindows.XY_LEN * (checkfiles.size() + 2);
		RainJCheckBox jcbIn = new RainJCheckBox(show + ":" + id, true);

		jcbIn.setBounds(20, checkXY, 300, 30);

		checkfiles.add(jcbIn);
		win.add(jcbIn);

		return true;
	}

	public boolean addCheckTip(JFrame win, String show, String id, String tip) {

		int checkXY = RainFileMoveWindows.XY + RainFileMoveWindows.XY_LEN * (checkfiles.size() + 2);
		RainJCheckBox jcbIn = new RainJCheckBox("文件类型：" + show + "  文件个数:" + id, true);

		jcbIn.setBounds(20, checkXY, 300, 30);
		jcbIn.setToolTipText(tip);

		checkfiles.add(jcbIn);
		win.add(jcbIn);

		return true;
	}

	public boolean addSelfCheckTip(JFrame win, String show, String id, String tip, boolean checked) {

		int checkXY = RainFileMoveWindows.XY + RainFileMoveWindows.XY_LEN * (checkfiles.size() + 3);
		RainJCheckBox jcbIn = new RainJCheckBox("文件类型：" + show + "  文件个数:" + id, true);

		jcbIn.setBounds(20, checkXY, 300, 30);
		jcbIn.setToolTipText(tip);
//		jcbIn.setFileName(fileName);
		jcbIn.setFileType(show);
		jcbIn.setHasChecked(checked);

		checkfiles.add(jcbIn);
		win.add(jcbIn);

		return true;
	}
}