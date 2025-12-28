package GUI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;

import control.NhanVienQuanLy;
import dangnhap.DangNhapGUI;

public class QuanLyGUI extends JFrame implements ActionListener {

	private JButton btnQLPhim;
	private JButton btnQLSuatChieu;
	private JButton btnThongKe;
	private JButton btnDangXuat;

	private JPanel pnlHienTai;
	private NhanVienQuanLy nvQL;

	public QuanLyGUI(NhanVienQuanLy nvQL) {
		this.nvQL = nvQL;
		// Sidebar

		JPanel sidebar = new JPanel();
		sidebar.setBackground(new Color(40, 20, 20));
		sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
		sidebar.setPreferredSize(new Dimension(270, 0));

		// Avatar và tiêu đề
		ImageIcon originalIcon = new ImageIcon("src\\imgGUI\\user_Java.png");
		Image scaledImage = originalIcon.getImage().getScaledInstance(90, 120, Image.SCALE_SMOOTH);
		ImageIcon resizedIcon = new ImageIcon(scaledImage);

		// Tạo các JPanel chứa avatar và tiêu đề
		JPanel pnlTop1 = new JPanel();
		JPanel pnlTop2 = new JPanel();
		JPanel pnlTop3 = new JPanel();

		// Sử dụng BoxLayout để căn chỉnh theo chiều ngang (X_AXIS)
		pnlTop1.setLayout(new BoxLayout(pnlTop1, BoxLayout.X_AXIS));
		pnlTop2.setLayout(new BoxLayout(pnlTop2, BoxLayout.X_AXIS));
		pnlTop3.setLayout(new BoxLayout(pnlTop3, BoxLayout.X_AXIS));

		pnlTop1.setBackground(null);
		pnlTop2.setBackground(null);
		pnlTop3.setBackground(null);

		// Tạo các JLabel cho avatar và tiêu đề
		JLabel avatar = new JLabel(resizedIcon);
		JLabel title = new JLabel("welcome");
		JLabel title2 = new JLabel("QUẢN LÝ");
		title.setForeground(Color.WHITE);
		title.setFont(new Font("Arial", Font.BOLD, 24));
		title2.setForeground(Color.WHITE);
		title2.setFont(new Font("Arial", Font.BOLD, 24));

		// Đặt cho avatar và tiêu đề căn giữa
		pnlTop1.setBackground(null);
		pnlTop2.setBackground(null);
		pnlTop3.setBackground(null);

		pnlTop1.add(Box.createHorizontalGlue());
		pnlTop1.add(avatar);
		pnlTop1.add(Box.createHorizontalGlue());

		pnlTop2.add(Box.createHorizontalGlue());
		pnlTop2.add(title);
		pnlTop2.add(Box.createHorizontalGlue());

		pnlTop3.add(Box.createHorizontalGlue());
		pnlTop3.add(title2);
		pnlTop3.add(Box.createHorizontalGlue());

		// Cấu hình các nút
		btnQLPhim = new JButton("QUẢN LÝ PHIM");
		btnQLSuatChieu = new JButton("QUẢN LÝ SUẤT CHIẾU");
		btnThongKe = new JButton("THỐNG KÊ DOANH THU");
		btnDangXuat = new JButton("Đăng xuất");

		// Tùy chỉnh style cho các nút
		btnQLPhim.setAlignmentX(Component.LEFT_ALIGNMENT);
		btnQLSuatChieu.setAlignmentX(Component.LEFT_ALIGNMENT);
		btnDangXuat.setAlignmentX(Component.LEFT_ALIGNMENT);
		btnThongKe.setAlignmentX(Component.LEFT_ALIGNMENT);
		btnQLPhim.setForeground(Color.white);
		btnQLSuatChieu.setForeground(Color.white);
		btnDangXuat.setForeground(Color.white);
		btnThongKe.setForeground(Color.white);

		// Đặt các nút không có background, viền, và border
		btnQLPhim.setContentAreaFilled(false);
		btnQLPhim.setFocusPainted(false);
		btnQLPhim.setBorder(BorderFactory.createEmptyBorder());

		btnQLSuatChieu.setContentAreaFilled(false);
		btnQLSuatChieu.setFocusPainted(false);
		btnQLSuatChieu.setBorder(BorderFactory.createEmptyBorder());

		btnThongKe.setContentAreaFilled(false);
		btnThongKe.setFocusPainted(false);
		btnThongKe.setBorder(BorderFactory.createEmptyBorder());

		btnDangXuat.setContentAreaFilled(false);
		btnDangXuat.setFocusPainted(false);
		btnDangXuat.setBorder(BorderFactory.createEmptyBorder());

		// Đặt font và icon cho các nút
		btnQLPhim.setFont(new Font("Arial", Font.BOLD, 18));
		btnQLSuatChieu.setFont(new Font("Arial", Font.BOLD, 18));
		btnThongKe.setFont(new Font("Arial", Font.BOLD, 18));
		btnDangXuat.setFont(new Font("Arial", Font.BOLD, 18));

		btnQLPhim.setIcon(new ImageIcon("src//imgGUI//phimIcon.png"));
		btnQLPhim.setHorizontalTextPosition(SwingConstants.RIGHT);
		btnQLPhim.setHorizontalAlignment(SwingConstants.LEFT);

		btnQLSuatChieu.setIcon(new ImageIcon("src//imgGUI//suatchieuIcon.png"));
		btnQLSuatChieu.setHorizontalTextPosition(SwingConstants.RIGHT);
		btnQLSuatChieu.setHorizontalAlignment(SwingConstants.LEFT);

		btnThongKe.setIcon(new ImageIcon("src//imgGUI//tkdtIcon.png"));
		btnThongKe.setHorizontalTextPosition(SwingConstants.RIGHT);
		btnThongKe.setHorizontalAlignment(SwingConstants.LEFT);

		btnDangXuat.setIcon(new ImageIcon("src//imgGUI//exitIcon.png"));
		btnDangXuat.setHorizontalTextPosition(SwingConstants.RIGHT);
		btnDangXuat.setHorizontalAlignment(SwingConstants.LEFT);

		// HOVER hiệu ứng cho các nút
		btnQLPhim.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnQLPhim.setForeground(Color.blue);
				btnQLPhim.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnQLPhim.setForeground(Color.white);
				btnQLPhim.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
			}
		});

		btnQLSuatChieu.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnQLSuatChieu.setForeground(Color.blue);
				btnQLSuatChieu.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnQLSuatChieu.setForeground(Color.white);
				btnQLSuatChieu.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
			}
		});

		btnThongKe.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnThongKe.setForeground(Color.blue);
				btnThongKe.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnThongKe.setForeground(Color.white);
				btnThongKe.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
			}
		});

		btnDangXuat.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnDangXuat.setForeground(new Color(171, 30, 30));
				btnDangXuat.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnDangXuat.setForeground(Color.white);
				btnDangXuat.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
			}
		});
		// CĂN TRÁI CHO CHỨC NĂNG
		JPanel pnlTop4 = new JPanel();
		JPanel pnlTop5 = new JPanel();
		JPanel pnlTop6 = new JPanel();
		JPanel pnlTop7 = new JPanel();

		pnlTop4.setLayout(new BoxLayout(pnlTop4, BoxLayout.X_AXIS));
		pnlTop5.setLayout(new BoxLayout(pnlTop5, BoxLayout.X_AXIS));
		pnlTop6.setLayout(new BoxLayout(pnlTop6, BoxLayout.X_AXIS));
		pnlTop7.setLayout(new BoxLayout(pnlTop7, BoxLayout.X_AXIS));

		pnlTop4.setBackground(null);
		pnlTop5.setBackground(null);
		pnlTop6.setBackground(null);
		pnlTop7.setBackground(null);

		pnlTop4.setPreferredSize(new Dimension(250, 0));
		pnlTop4.add(Box.createHorizontalStrut(10));
		pnlTop4.add(btnQLPhim);
		pnlTop4.add(Box.createHorizontalGlue());

		pnlTop5.setPreferredSize(new Dimension(250, 0));
		pnlTop5.add(Box.createHorizontalStrut(10));
		pnlTop5.add(btnQLSuatChieu);
		pnlTop5.add(Box.createHorizontalGlue());

		pnlTop6.setPreferredSize(new Dimension(250, 20));
		pnlTop6.add(Box.createHorizontalStrut(10));
		pnlTop6.add(btnDangXuat);
		pnlTop6.add(Box.createHorizontalGlue());

		pnlTop7.setPreferredSize(new Dimension(250, 0));
		pnlTop7.add(Box.createHorizontalStrut(10));
		pnlTop7.add(btnThongKe);
		pnlTop7.add(Box.createHorizontalGlue());

		// Thêm các phần tử vào sidebar
		sidebar.add(Box.createVerticalStrut(40));
		sidebar.add(pnlTop1);
		sidebar.add(pnlTop2);
		sidebar.add(pnlTop3);
		sidebar.add(Box.createVerticalStrut(150));
		sidebar.add(pnlTop4);
		sidebar.add(Box.createVerticalStrut(0));
		sidebar.add(pnlTop5);
		sidebar.add(pnlTop7);
		sidebar.add(Box.createVerticalGlue());
		sidebar.add(pnlTop6);
		sidebar.add(Box.createVerticalStrut(10));
		// MAIN

		//
		add(sidebar, BorderLayout.WEST);
		try {
			add(new GiaoDienQuanLiPhim(nvQL), BorderLayout.CENTER);
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Lỗi khi tải giao diện quản lý phim: " + e.getMessage(), "Lỗi",
					JOptionPane.ERROR_MESSAGE);
		}
		GiaoDienQuanLiPhim giaoDienPhim = new GiaoDienQuanLiPhim(nvQL);
		pnlHienTai = giaoDienPhim;
		add(pnlHienTai, BorderLayout.CENTER);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setTitle("QUẢN LÍ");
		setSize(1400, 700);
		setLocationRelativeTo(null);

		setVisible(true);
		// ACTION
		btnDangXuat.addActionListener(this);
		btnQLPhim.addActionListener(this);
		btnQLSuatChieu.addActionListener(this);
		btnThongKe.addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object o = e.getSource();
		if (o.equals(btnQLPhim)) {
			chuyenGUI(new GiaoDienQuanLiPhim(nvQL));
		} else if (o.equals(btnQLSuatChieu)) {
			chuyenGUI(new GiaoDienQuanLiSuatChieu(nvQL));
		} else if (o.equals(btnThongKe)) {
			chuyenGUI(new GiaoDienThongKe(nvQL));
		} else if (o.equals(btnDangXuat)) {
			dispose();
			new DangNhapGUI();
		}
	}

	public void chuyenGUI(JPanel pnlNew) {
		remove(pnlHienTai);
		pnlHienTai = pnlNew;
		add(pnlHienTai, BorderLayout.CENTER);
		revalidate();
		repaint();
	}

	private void addKeyboardShortcuts() {
		// Ctrl+O: Đăng xuất (OUT)
		KeyStroke keyStrokeAdd = KeyStroke.getKeyStroke(KeyEvent.VK_O, KeyEvent.CTRL_DOWN_MASK);
		btnDangXuat.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(keyStrokeAdd, "out");
		btnDangXuat.getActionMap().put("out", new AbstractAction() {
			@Override
			public void actionPerformed(ActionEvent e) {
				btnDangXuat.doClick();
			}
		});
		btnDangXuat.setToolTipText("Đăng xuất (Ctrl+O)");

	}

}
