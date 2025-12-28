package GUI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.stream.Collectors;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import com.github.lgooddatepicker.components.DatePicker;

import DAO.ThongKeDAO;
import control.NhanVienQuanLy;

public class GiaoDienThongKeVe extends JPanel implements ActionListener {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private DefaultTableModel model;
	private JTable table;
	private JButton btnQLPhim, btnQLSuatChieu, btnDangXuat, btnThongKeNgay, btnThongKeThang, btnThongKeNam, btnLamMoi,
			btnThongKe;
	private JTextField txtTim;
	private DatePicker dateBegin, dateEnd;

	private NhanVienQuanLy nvQL;
	private JComboBox<String> comboPhim;
	private JLabel lblThongBaoTim;
	private JLabel lblTongThongKeText;
	private JLabel lblTongThongKeValue;

	private ArrayList<Object[]> dsRow;
	private DatePicker dateFind;
	private JButton btnTim;

	// Panel

	public GiaoDienThongKeVe(NhanVienQuanLy nvQl) {
		// Form thống kê
		dsRow = new ArrayList<Object[]>();

		JPanel formPanel = new JPanel();
		formPanel.setBackground(new Color(220, 215, 215));
		formPanel.setLayout(null);

		JLabel lblFormTieuDe = new JLabel("BỘ LỌC THỐNG KÊ");
		lblFormTieuDe.setFont(new Font("Arial", Font.BOLD, 24));
		lblFormTieuDe.setBounds(65, 0, 300, 40);
		formPanel.add(lblFormTieuDe);

		dateBegin = new DatePicker();
		dateEnd = new DatePicker();

		JLabel lblThongTin2 = new JLabel("Ngày bắt đầu");
		JLabel lblThongTin3 = new JLabel("Ngày kết thúc");
		lblThongTin2.setBounds(5, 50, 90, 25);
		lblThongTin3.setBounds(5, 85, 90, 25);

		dateBegin.setBounds(95, 50, 245, 25);
		dateEnd.setBounds(95, 85, 245, 25);

		formPanel.add(lblThongTin2);
		formPanel.add(dateBegin);
		formPanel.add(lblThongTin3);
		formPanel.add(dateEnd);
//		formPanel.add(menuBar);

		// Nút thêm / xóa / sửa / làm mới

		btnThongKeNgay = new JButton("Thống kê theo ngày");
		btnThongKeNgay.setBackground(new Color(18, 123, 58));
		btnThongKeNgay.setForeground(Color.WHITE);
		btnThongKeNgay.setBounds(690, 20, 200, 40);
		btnThongKeNgay.setFont(new Font("Arial", Font.BOLD, 16));
		formPanel.add(btnThongKeNgay);

		btnThongKeNgay.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnThongKeNgay.setBackground(new Color(40, 20, 20));
				btnThongKeNgay.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnThongKeNgay.setBackground(new Color(18, 123, 58));
				btnThongKeNgay.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
			}
		});

		btnThongKeThang = new JButton("Thống kê theo tháng");
		btnThongKeThang.setBackground(new Color(18, 123, 58));
		btnThongKeThang.setForeground(Color.WHITE);
		btnThongKeThang.setFont(new Font("Arial", Font.BOLD, 15));
		btnThongKeThang.setBounds(900, 20, 200, 40);
		formPanel.add(btnThongKeThang);

		btnThongKeThang.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnThongKeThang.setBackground(new Color(40, 20, 20));
				btnThongKeThang.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnThongKeThang.setBackground(new Color(18, 123, 58));
				btnThongKeThang.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
			}
		});

		btnThongKeNam = new JButton("Thống kê theo năm");
		btnThongKeNam.setBackground(new Color(18, 123, 58));
		btnThongKeNam.setForeground(Color.WHITE);
		btnThongKeNam.setFont(new Font("Arial", Font.BOLD, 15));
		btnThongKeNam.setBounds(690, 70, 200, 40);
		formPanel.add(btnThongKeNam);

		btnThongKeNam.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnThongKeNam.setBackground(new Color(40, 20, 20));
				btnThongKeNam.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnThongKeNam.setBackground(new Color(18, 123, 58));
				btnThongKeNam.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
			}
		});

		btnLamMoi = new JButton("Làm mới");
		btnLamMoi.setBounds(900, 70, 200, 40);
		btnLamMoi.setBackground(new Color(106, 91, 91));
		btnLamMoi.setForeground(Color.WHITE);
		btnLamMoi.setFont(new Font("Arial", Font.BOLD, 15));
		formPanel.add(btnLamMoi);

		btnLamMoi.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnLamMoi.setBackground(new Color(40, 20, 20));
				btnLamMoi.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnLamMoi.setBackground(new Color(106, 91, 91));
				btnLamMoi.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
			}
		});

		// BÊN PHẢI FORM

		JPanel rightPanel = new JPanel();
		rightPanel.setLayout(new BorderLayout());
		rightPanel.setBackground(Color.LIGHT_GRAY);

		// Thanh tìm kiếm
		JPanel searchPanel = new JPanel();
		searchPanel.setBackground(Color.WHITE);
		searchPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

		dateFind = new DatePicker();

		btnTim = new JButton();
		btnTim.setIcon(new ImageIcon("src\\imgGUI\\findMa.png"));
		btnTim.setBackground(new Color(150, 100, 50));
		btnTim.setForeground(Color.WHITE);

		btnTim.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnTim.setBackground(new Color(40, 20, 20));
				btnTim.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnTim.setBackground(new Color(150, 100, 50));
				btnTim.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
			}
		});

		// Bỏ focus painted
		btnThongKeNgay.setFocusPainted(false);
		btnThongKeThang.setFocusPainted(false);
		btnThongKeNam.setFocusPainted(false);
		btnLamMoi.setFocusPainted(false);

		// THÔNG BÁO TÌM KIẾM
		lblThongBaoTim = new JLabel("*");
		lblThongBaoTim.setFont(new Font("Time new roman", Font.ITALIC, 15));
		lblThongBaoTim.setForeground(Color.red);
		///

		searchPanel.add(new JLabel("Ngày tìm:"));
		searchPanel.add(dateFind);
		searchPanel.add(btnTim);
		searchPanel.add(lblThongBaoTim);

		// Bảng dữ liệu
		String[] columnNames = { "Ngày tháng", "Mã Vé", "Mã Hóa Đơn", "Mã Suất Chiếu", "Ghế", "Giá Vé", "Thanh Toán",
				"Phim", "Ngày Chiếu", "Giờ Chiếu", "Phòng Chiếu", "Khach Hang" };
		model = new DefaultTableModel(columnNames, 0);
		table = new JTable(model);
		//
		table.getColumnModel().getColumn(7).setPreferredWidth(200);
		table.getColumnModel().getColumn(4).setPreferredWidth(20);
		DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
		centerRenderer.setHorizontalAlignment(JLabel.CENTER);
		for (int i = 0; i < table.getColumnCount(); i++) {
			table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
		}

		table.setRowHeight(30);
		table.setFont(new Font("Segoe UI", Font.PLAIN, 14));

		JScrollPane tableScroll = new JScrollPane(table);
		JTableHeader tblHeader = table.getTableHeader();
		tblHeader.setFont(new Font("Segoe UI", Font.BOLD, 15));
		tblHeader.setBackground(new Color(100, 60, 60));
		tblHeader.setForeground(Color.WHITE);

		// THỐNG KÊ
		lblTongThongKeText = new JLabel("Tổng thống kê:");
		lblTongThongKeText.setPreferredSize(new Dimension(120, 50));
		lblTongThongKeText.setFont(new Font("Arial", Font.BOLD, 15));
		lblTongThongKeText.setHorizontalAlignment(SwingConstants.RIGHT);

		lblTongThongKeValue = new JLabel("0.0 VND");
		lblTongThongKeValue.setPreferredSize(new Dimension(300, 50));
		lblTongThongKeValue.setFont(new Font("Arial", Font.BOLD, 20));
		lblTongThongKeValue.setForeground(Color.red);
		lblTongThongKeValue.setHorizontalAlignment(SwingConstants.RIGHT);

		JPanel pnlThongKe = new JPanel();
		pnlThongKe.add(lblTongThongKeText);
		pnlThongKe.add(lblTongThongKeValue);

		rightPanel.add(searchPanel, BorderLayout.NORTH);
		rightPanel.add(tableScroll, BorderLayout.CENTER);
		rightPanel.add(pnlThongKe, BorderLayout.SOUTH);

		JSplitPane centerSplit = new JSplitPane(JSplitPane.VERTICAL_SPLIT, formPanel, rightPanel);
		centerSplit.setDividerLocation(120);
		//
		setLayout(new BorderLayout());
		add(centerSplit, BorderLayout.CENTER);
		// ACTION LISTENER
		btnThongKeNgay.addActionListener(this);
		btnThongKeThang.addActionListener(this);
		btnThongKeNam.addActionListener(this);
		btnLamMoi.addActionListener(this);
		btnTim.addActionListener(this);
		//
		this.nvQL = nvQl;
		//
		btnThongKeNgay.setFocusPainted(false);
		btnThongKeThang.setFocusPainted(false);
		btnThongKeNam.setFocusPainted(false);
		btnTim.setFocusPainted(false);
		btnLamMoi.setFocusPainted(false);
		// Init
		addKeyboardShortcuts();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object o = e.getSource();
		if (o.equals(btnLamMoi)) {
			lamMoi();
		} else if (o.equals(btnTim)) {
			tim();
		} else {
			LocalDate ngayBatDau = getNgayBatDau();
			LocalDate ngayKetThuc = null;
			if (ngayBatDau != null) {
				ngayKetThuc = getNgayKetThuc();
				if (ngayKetThuc != null) {
					if (o == btnThongKeNgay) {
						thongKe(getNgayBatDau(), getNgayKetThuc(), 1);
					} else if (o == btnThongKeNam) {
						thongKe(getNgayBatDau(), getNgayKetThuc(), 3);
					} else if (o == btnThongKeThang) {
						thongKe(getNgayBatDau(), getNgayKetThuc(), 2);
					}
				}
			}
		}

	}

	private LocalDate getNgayBatDau() {
		LocalDate ngayBD = dateBegin.getDate();
		if (ngayBD == null) {
			JOptionPane.showMessageDialog(this, "Vui lòng nhập ngày bắt đầu!");
			return null;
		}
		return ngayBD;
	}

	private LocalDate getNgayKetThuc() {
		LocalDate ngayKT = dateEnd.getDate();
		if (ngayKT == null) {
			JOptionPane.showMessageDialog(this, "Vui lòng nhập ngày kết thúc!");
			return null;
		}
		return ngayKT;
	}

	public double tongThongKe() {
		int soDong = model.getRowCount();
		double tong = 0.0;
		for (int i = 0; i < soDong; i++) {
			tong += Double.parseDouble(table.getValueAt(i, 5).toString());
		}
		return tong;
	}

	public void thongKe(LocalDate ngayBatDau, LocalDate ngayKetThuc, int loai) {
		if (ngayBatDau != null && ngayKetThuc != null) {
			if (!ngayBatDau.isAfter(ngayKetThuc)) {
				model.setRowCount(0);
				if (loai == 1)
					dsRow = ThongKeDAO.thongKeVeNgay(ngayBatDau, ngayKetThuc);
				else if (loai == 2)
					dsRow = ThongKeDAO.thongKeVeThang(ngayBatDau, ngayKetThuc);
				else if (loai == 3)
					dsRow = ThongKeDAO.thongKeVeNam(ngayBatDau, ngayKetThuc);
				if (!(dsRow.size() == 0)) {
					lblThongBaoTim.setText("*");
					dsRow = sapXep(dsRow);
					for (Object[] o : dsRow)
						model.addRow(o);
					DecimalFormat df = new DecimalFormat("#,##0.0 VND");
					lblTongThongKeValue.setText(df.format(tongThongKe()));
				} else {
					lblThongBaoTim.setText("Không tìm thấy kết quả nào !");
					lblTongThongKeValue.setText("0.0 VND");
				}
			} else {
				JOptionPane.showMessageDialog(this, "Ngày bắt đầu phải trước ngày kết thúc");
			}

		}
	}

	public ArrayList<Object[]> sapXep(ArrayList<Object[]> dsRow) {
		dsRow.sort((a, b) -> Integer.compare(Integer.parseInt(a[1].toString().split("Ve")[1]),
				Integer.parseInt(b[1].toString().split("Ve")[1])));
		return dsRow;
	}

	private void addKeyboardShortcuts() {
		// Ctrl+D: Thống kê ngày
		KeyStroke keyStrokeAdd = KeyStroke.getKeyStroke(KeyEvent.VK_D, KeyEvent.CTRL_DOWN_MASK);
		btnThongKeNgay.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(keyStrokeAdd, "ngay");
		btnThongKeNgay.getActionMap().put("ngay", new AbstractAction() {
			@Override
			public void actionPerformed(ActionEvent e) {
				btnThongKeNgay.doClick();
			}
		});
		btnThongKeNgay.setToolTipText("Thống kê ngày (Ctrl+D)");

		// Ctrl+M: Thống kê tháng
		KeyStroke keyStrokeDelete = KeyStroke.getKeyStroke(KeyEvent.VK_M, KeyEvent.CTRL_DOWN_MASK);
		btnThongKeThang.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(keyStrokeDelete, "thang");
		btnThongKeThang.getActionMap().put("thang", new AbstractAction() {
			@Override
			public void actionPerformed(ActionEvent e) {
				btnThongKeThang.doClick();
			}
		});
		btnThongKeThang.setToolTipText("Thống kê tháng (Ctrl+M)");

		// Ctrl+E: Thống kê năm
		KeyStroke keyStrokeEdit = KeyStroke.getKeyStroke(KeyEvent.VK_Y, KeyEvent.CTRL_DOWN_MASK);
		btnThongKeNam.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(keyStrokeEdit, "nam");
		btnThongKeNam.getActionMap().put("nam", new AbstractAction() {
			@Override
			public void actionPerformed(ActionEvent e) {
				btnThongKeNam.doClick();
			}
		});
		btnThongKeNam.setToolTipText("Thống kê năm (Ctrl+Y)");
		// Ctrl+R: Làm mới
		KeyStroke keyStrokeRefresh = KeyStroke.getKeyStroke(KeyEvent.VK_R, KeyEvent.CTRL_DOWN_MASK);
		btnLamMoi.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(keyStrokeRefresh, "refresh");
		btnLamMoi.getActionMap().put("refresh", new AbstractAction() {
			@Override
			public void actionPerformed(ActionEvent e) {
				btnLamMoi.doClick();
			}
		});
		btnLamMoi.setToolTipText("Làm mới (Ctrl+R)");

	}

	public void lamMoi() {
		dateBegin.clear();
		dateEnd.clear();
		table.clearSelection();
		model.setRowCount(0);
		lblThongBaoTim.setText("*");
	}

	public void tim() {
		LocalDate ngayTim = dateFind.getDate();
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		if (ngayTim != null) {
			model.setRowCount(0);
			ArrayList<Object[]> dsLoc = dsRow.stream()
					.filter(a -> (LocalDate.parse(a[0].toString(), dtf)).isEqual(ngayTim))
					.collect(Collectors.toCollection(ArrayList::new));
			if (dsLoc.size() == 0) {
				lblThongBaoTim.setText("Không tìm thấy kết quả phù hợp !");
				loadRow(dsRow);
			} else {
				lblThongBaoTim.setText("Tìm thấy " + dsLoc.size() + " kết quả tìm kiếm !");
				loadRow(dsLoc);
			}
		} else {
			JOptionPane.showMessageDialog(this, "Vui lòng nhập ngày tìm");
			dateFind.requestFocus();
		}
	}

	public void loadRow(ArrayList<Object[]> ds) {
		model.setRowCount(0);
		for (Object[] o : ds) {
			model.addRow(o);
		}
	}

}
