package GUI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;

import javax.swing.JPanel;
import javax.swing.JTabbedPane;

import control.NhanVienQuanLy;

public class GiaoDienThongKe extends JPanel {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public GiaoDienThongKe(NhanVienQuanLy nvQl) {
		//
		JTabbedPane tabPane = new JTabbedPane();

		JPanel pnlPhim = new GiaoDienThongKePhim(nvQl);
		JPanel pnlSuatChieu = new GiaoDienThongKeSuatChieu(nvQl);
		JPanel pnlVe = new GiaoDienThongKeVe(nvQl);

		tabPane.add(pnlPhim, "Thống kê theo phim");
		tabPane.add(pnlSuatChieu, "Thống kê theo suất chiếu");
		tabPane.add(pnlVe, "Thống kế theo vé");

		tabPane.setFont(new Font("Arial", Font.PLAIN, 15));
		tabPane.setForeground(Color.white);
		tabPane.setBackground(new Color(100, 60, 60));

		//
		setLayout(new BorderLayout());
		add(tabPane, BorderLayout.CENTER);
	}

}
