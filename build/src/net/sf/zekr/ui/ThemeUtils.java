package net.sf.zekr.ui;

import org.eclipse.swt.custom.CTabFolder;
import org.eclipse.swt.custom.SashForm;
import org.eclipse.swt.custom.ScrolledComposite;
import org.eclipse.swt.graphics.Color;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Combo;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Control;
import org.eclipse.swt.widgets.Group;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Table;
import org.eclipse.swt.widgets.TableItem;
import org.eclipse.swt.widgets.Text;
import org.eclipse.swt.widgets.ToolBar;
import org.eclipse.swt.widgets.Tree;
import org.eclipse.swt.widgets.TreeItem;

import net.sf.zekr.engine.theme.ThemeData;

public class ThemeUtils {

	public static Color parseColor(String hexColor, Color fallback) {
		if (hexColor == null || hexColor.trim().isEmpty()) {
			return fallback;
		}
		try {
			String hex = hexColor.trim();
			if (hex.startsWith("#")) {
				hex = hex.substring(1);
			}
			if (hex.length() == 6) {
				int r = Integer.parseInt(hex.substring(0, 2), 16);
				int g = Integer.parseInt(hex.substring(2, 4), 16);
				int b = Integer.parseInt(hex.substring(4, 6), 16);
				return new Color(null, r, g, b);
			}
		} catch (Exception e) {
		}
		return fallback;
	}

	public static void applyThemeToWindow(Shell shell, ThemeData themeData) {
		if (shell == null || shell.isDisposed() || themeData == null || themeData.props == null) {
			return;
		}

		String bgStr = themeData.props.get("window_bgColor");
		String fgStr = themeData.props.get("window_fgColor");
		String cardBgStr = themeData.props.get("window_cardBgColor");
		String inputBgStr = themeData.props.get("window_inputBgColor");
		String inputFgStr = themeData.props.get("window_inputFgColor");
		String borderStr = themeData.props.get("window_borderColor");

		if (bgStr == null && themeData.props.get("quran_bgColor") != null) {
			String qBg = themeData.props.get("quran_bgColor").trim();
			if (qBg.startsWith("#0") || qBg.startsWith("#1") || qBg.startsWith("#2")) {
				bgStr = qBg;
				fgStr = "#e2ede8";
				cardBgStr = qBg;
			}
		}

		if (bgStr == null) {
			return;
		}

		Color bgColor = parseColor(bgStr, null);
		Color fgColor = parseColor(fgStr, null);
		Color cardBgColor = parseColor(cardBgStr, bgColor);
		Color inputBgColor = parseColor(inputBgStr, cardBgColor);
		Color inputFgColor = parseColor(inputFgStr, fgColor);
		Color borderColor = parseColor(borderStr, cardBgColor);

		applyToControl(shell, bgColor, fgColor, cardBgColor, inputBgColor, inputFgColor, borderColor);
	}

	private static void applyToControl(Control control, Color bgColor, Color fgColor, Color cardBgColor,
			Color inputBgColor, Color inputFgColor, Color borderColor) {
		if (control == null || control.isDisposed()) {
			return;
		}

		if (control instanceof Shell) {
			control.setBackground(bgColor);
			control.setForeground(fgColor);
		} else if (control instanceof Group) {
			control.setBackground(cardBgColor);
			control.setForeground(fgColor);
		} else if (control instanceof ScrolledComposite) {
			control.setBackground(bgColor);
			control.setForeground(fgColor);
		} else if (control instanceof CTabFolder) {
			control.setBackground(cardBgColor);
			control.setForeground(fgColor);
		} else if (control instanceof SashForm) {
			control.setBackground(borderColor);
		} else if (control instanceof Composite) {
			control.setBackground(bgColor);
			control.setForeground(fgColor);
		} else if (control instanceof Label) {
			control.setBackground(control.getParent() != null ? control.getParent().getBackground() : bgColor);
			control.setForeground(fgColor);
		} else if (control instanceof Button) {
			control.setBackground(inputBgColor);
			control.setForeground(inputFgColor);
		} else if (control instanceof Text || control instanceof Combo) {
			control.setBackground(inputBgColor);
			control.setForeground(inputFgColor);
		} else if (control instanceof Tree) {
			control.setBackground(inputBgColor);
			control.setForeground(inputFgColor);
			Tree tree = (Tree) control;
			for (TreeItem item : tree.getItems()) {
				applyToTreeItem(item, inputBgColor, inputFgColor);
			}
		} else if (control instanceof Table) {
			control.setBackground(inputBgColor);
			control.setForeground(inputFgColor);
			Table table = (Table) control;
			for (TableItem item : table.getItems()) {
				item.setBackground(inputBgColor);
				item.setForeground(inputFgColor);
			}
		} else if (control instanceof ToolBar) {
			control.setBackground(bgColor);
			control.setForeground(fgColor);
		}

		if (control instanceof Composite) {
			Composite comp = (Composite) control;
			for (Control child : comp.getChildren()) {
				applyToControl(child, bgColor, fgColor, cardBgColor, inputBgColor, inputFgColor, borderColor);
			}
		}
	}

	private static void applyToTreeItem(TreeItem item, Color bgColor, Color fgColor) {
		if (item == null || item.isDisposed()) {
			return;
		}
		item.setBackground(bgColor);
		item.setForeground(fgColor);
		for (TreeItem child : item.getItems()) {
			applyToTreeItem(child, bgColor, fgColor);
		}
	}
}
