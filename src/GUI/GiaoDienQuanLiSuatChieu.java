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
import java.awt.event.MouseListener;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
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
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import com.github.lgooddatepicker.components.DateTimePicker;

import DAO.PhimDAO;
import DAO.PhongChieuDAO;
import DAO.SuatChieuDAO;
import control.NhanVienQuanLy;
import entity.Phim;
import entity.PhongChieu;
import entity.SuatChieu;

public class GiaoDienQuanLiSuatChieu extends JPanel implements ActionListener, MouseListener {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private DefaultTableModel model;
	private JTable table;
	private JButton btnQLPhim, btnQLSuatChieu, btnDangXuat, btnThem, btnXoa, btnSua, btnLamMoi, btnThongKe;
	private JTextField txtTim;
	private JComboBox<String> comboPhim;
	private JComboBox<String> comboPhongChieu;
	private JTextField txtMaSuatChieu;
	private JTextField txtDinhDang;
	private JTextField txtSoLuongVe;
	private DateTimePicker timePicker;

	private NhanVienQuanLy nvQL;
	private JButton btnTim;

	public GiaoDienQuanLiSuatChieu(NhanVienQuanLy nvQL) {
		// FORM THÔNG TIN QUẢN LÍ SUẤT CHIẾU
		JPanel formPanel = new JPanel();
		formPanel.setBackground(new Color(220, 215, 215));
		formPanel.setLayout(null);

		JLabel lblFormTieuDe = new JLabel("SUẤT CHIẾU");
		lblFormTieuDe.setFont(new Font("Arial", Font.BOLD, 24));
		lblFormTieuDe.setBounds(105, 25, 170, 40);
		formPanel.add(lblFormTieuDe);

		txtMaSuatChieu = new JTextField();
		txtDinhDang = new JTextField();
		txtSoLuongVe = new JTextField();
		comboPhongChieu = new JComboBox<String>();
		comboPhim = new JComboBox<String>();
		timePicker = new DateTimePicker();

		comboPhim.addItem("--Chọn Phim--");
		initDSPhim();
		comboPhongChieu.addItem("--Chọn Phòng Chiếu--");
		initDSPhongChieu();
		comboPhim.setSelectedIndex(0);
		comboPhongChieu.setSelectedIndex(0);

		JLabel lblThongTin1 = new JLabel("Mã suất chiếu");
		JLabel lblThongTin2 = new JLabel("Định dạng");
		JLabel lblThongTin3 = new JLabel("Số lượng vé");
		JLabel lblThongTin4 = new JLabel("Phòng chiếu");
		JLabel lblThongTin5 = new JLabel("Phim");
		JLabel lblThongTin6 = new JLabel("Ngày/Giờ");

		lblThongTin1.setBounds(5, 105, 90, 25);
		lblThongTin2.setBounds(5, 140, 90, 25);
		lblThongTin3.setBounds(5, 175, 90, 25);
		lblThongTin4.setBounds(5, 210, 90, 25);
		lblThongTin5.setBounds(5, 245, 90, 25);
		lblThongTin6.setBounds(5, 280, 90, 25);

		txtMaSuatChieu.setBounds(95, 105, 245, 25);
		txtDinhDang.setBounds(95, 140, 245, 25);
		txtSoLuongVe.setBounds(95, 175, 245, 25);
		comboPhongChieu.setBounds(95, 210, 245, 25);
		comboPhim.setBounds(95, 245, 245, 25);
		timePicker.setBounds(95, 280, 245, 25);

		formPanel.add(lblThongTin1);
		formPanel.add(txtMaSuatChieu);
		formPanel.add(lblThongTin2);
		formPanel.add(txtDinhDang);
		formPanel.add(lblThongTin3);
		formPanel.add(txtSoLuongVe);
		formPanel.add(lblThongTin4);
		formPanel.add(comboPhongChieu);
		formPanel.add(lblThongTin5);
		formPanel.add(comboPhim);
		formPanel.add(lblThongTin6);
		formPanel.add(timePicker);

		// Nút thêm / xóa / sửa / làm mới

		btnThem = new JButton("Thêm");
		btnThem.setBackground(new Color(18, 123, 58));
		btnThem.setForeground(Color.WHITE);
		btnThem.setBounds(10, 400, 330, 40);
		btnThem.setFont(new Font("Arial", Font.BOLD, 24));
		formPanel.add(btnThem);

		btnThem.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnThem.setBackground(new Color(40, 20, 20));
				btnThem.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnThem.setBackground(new Color(18, 123, 58));
				btnThem.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
			}
		});

		btnXoa = new JButton("Xóa");
		btnXoa.setBackground(new Color(171, 30, 30));
		btnXoa.setForeground(Color.WHITE);
		btnXoa.setFont(new Font("Arial", Font.BOLD, 24));
		btnXoa.setBounds(10, 450, 330, 40);
		formPanel.add(btnXoa);

		btnXoa.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnXoa.setBackground(new Color(40, 20, 20));
				btnXoa.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnXoa.setBackground(new Color(171, 30, 30));
				btnXoa.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
			}
		});

		btnSua = new JButton("Sửa");
		btnSua.setBackground(new Color(40, 20, 169));
		btnSua.setForeground(Color.WHITE);
		btnSua.setFont(new Font("Arial", Font.BOLD, 24));
		btnSua.setBounds(10, 500, 330, 40);
		formPanel.add(btnSua);

		btnSua.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnSua.setBackground(new Color(40, 20, 20));
				btnSua.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnSua.setBackground(new Color(40, 20, 169));
				btnSua.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
			}
		});

		btnLamMoi = new JButton("Làm mới");
		btnLamMoi.setBounds(10, 590, 330, 40);
		btnLamMoi.setBackground(new Color(106, 91, 91));
		btnLamMoi.setForeground(Color.WHITE);
		btnLamMoi.setFont(new Font("Arial", Font.BOLD, 24));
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

		txtTim = new JTextField(20);

		btnTim = new JButton();
		btnTim.setIcon(new ImageIcon("src\\imgGUI\\findMa.png"));
		txtTim.setBackground(Color.LIGHT_GRAY);
		txtTim.setPreferredSize(new Dimension(20, 25));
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
		// RELOAD
		JButton btnReload = new JButton("Reload");
		btnReload.setBackground(new Color(50, 100, 150));
		btnReload.setForeground(Color.WHITE);
		btnReload.setPreferredSize(new Dimension(90, 35));

		btnReload.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnReload.setBackground(new Color(40, 20, 20));
				btnReload.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnReload.setBackground(new Color(50, 100, 150));
				btnReload.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
			}
		});
		btnReload.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				loadData();
				clear();

				JOptionPane.showMessageDialog(GiaoDienQuanLiSuatChieu.this, "Danh sách suất chiếu đã được làm mới!",
						"Thông báo", JOptionPane.INFORMATION_MESSAGE);
			}
		});

		// THÔNG BÁO TÌM KIẾM
		JLabel lblThongBaoTim = new JLabel("*");
		lblThongBaoTim.setFont(new Font("Time new roman", Font.ITALIC, 10));
		lblThongBaoTim.setForeground(Color.red);

		searchPanel.add(new JLabel("Nhập mã:"));
		searchPanel.add(txtTim);
		searchPanel.add(btnTim);
		searchPanel.add(btnReload);
		searchPanel.add(lblThongBaoTim);

		// Bảng dữ liệu
		String[] columnNames = { "Mã suất chiếu", "Phim", "Định dạng", "Phòng chiếu", "Ngày chiếu", "Giờ chiếu",
				"Số vé" };
		model = new DefaultTableModel(columnNames, 0);
		table = new JTable(model);
		table.setRowHeight(30); // Tăng chiều cao hàng
		table.setFont(new Font("Segoe UI", Font.PLAIN, 14));

		// Căn giữa dữ liệu trong các cột
		DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
		centerRenderer.setHorizontalAlignment(JLabel.CENTER);
		for (int i = 0; i < table.getColumnCount(); i++) {
			table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
		}

		// Thiết lập chiều rộng tương đối cho các cột
		table.getColumnModel().getColumn(0).setPreferredWidth(70);
		table.getColumnModel().getColumn(1).setPreferredWidth(200);
		table.getColumnModel().getColumn(2).setPreferredWidth(30);
		table.getColumnModel().getColumn(3).setPreferredWidth(100);
		table.getColumnModel().getColumn(4).setPreferredWidth(120);
		table.getColumnModel().getColumn(5).setPreferredWidth(100);
		table.getColumnModel().getColumn(6).setPreferredWidth(80);
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		JScrollPane tableScroll = new JScrollPane(table);
		JTableHeader tblHeader = table.getTableHeader();
		tblHeader.setFont(new Font("Segoe UI", Font.BOLD, 15));
		tblHeader.setBackground(new Color(100, 60, 60));
		tblHeader.setForeground(Color.WHITE);

		rightPanel.add(searchPanel, BorderLayout.NORTH);
		rightPanel.add(tableScroll, BorderLayout.CENTER);

		loadData();

		JSplitPane centerSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, formPanel, rightPanel);
		centerSplit.setDividerLocation(350);
		//
		setLayout(new BorderLayout());
		add(centerSplit, BorderLayout.CENTER);
		// ACTION
		btnThem.addActionListener(this);
		btnSua.addActionListener(this);
		btnXoa.addActionListener(this);
		btnLamMoi.addActionListener(this);
		table.addMouseListener(this);
		btnTim.addActionListener(this);
		//
		btnThem.setFocusPainted(false);
		btnSua.setFocusPainted(false);
		btnXoa.setFocusPainted(false);
		btnTim.setFocusPainted(false);
		btnLamMoi.setFocusPainted(false);
		btnReload.setFocusPainted(false);
		//
		this.nvQL = nvQL;
		//
		txtMaSuatChieu.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.GRAY),
				BorderFactory.createEmptyBorder(5, 5, 5, 5)));
		txtDinhDang.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.GRAY),
				BorderFactory.createEmptyBorder(5, 5, 5, 5)));
		txtSoLuongVe.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.GRAY),
				BorderFactory.createEmptyBorder(5, 5, 5, 5)));
		txtTim.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.GRAY),
				BorderFactory.createEmptyBorder(5, 5, 5, 5)));

		btnReload.setFocusPainted(false);
		btnLamMoi.setFocusPainted(false);
		btnSua.setFocusPainted(false);
		btnThem.setFocusPainted(false);
		btnTim.setFocusPainted(false);
		btnXoa.setFocusPainted(false);
		// PHim tat
		addKeyboardShortcuts();

	}

	private void initDSPhongChieu() {
		try {
			ArrayList<PhongChieu> dsPhongChieu = PhongChieuDAO.getAll();
			for (PhongChieu pc : dsPhongChieu) {
				comboPhongChieu.addItem(pc.getMaPhongChieu());
			}
		} catch (SQLException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Lỗi khi tải danh sách phòng chiếu: " + e.getMessage());
		}
	}

//
	private void initDSPhim() {
		try {
			ArrayList<Phim> dsPhim = PhimDAO.getAll();
			for (Phim p : dsPhim) {
				comboPhim.addItem(p.getMaPhim() + " - " + p.getTenPhim()); // Lưu cả maPhim và tenPhim
			}
		} catch (SQLException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Lỗi khi tải danh sách phim: " + e.getMessage());
		}
	}

	private void loadData() {
		// TODO Auto-generated method stub

		try {
			model.setRowCount(0);
			for (SuatChieu sc : SuatChieuDAO.getAll()) {
				model.addRow(new Object[] { sc.getMaSuatChieu(),
						sc.getPhim() != null ? sc.getPhim().getMaPhim() + " - " + sc.getPhim().getTenPhim() : "N/A", // Kiểm
																														// tra
																														// null
						sc.getDinhDang(), sc.getPhongChieu() != null ? sc.getPhongChieu().getMaPhongChieu() : "N/A",
						sc.getNgayChieu(), sc.getGioChieu().toLocalTime(), sc.getSlVe() });

			}
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Lỗi khi tải dữ liệu: " + e.getMessage());
		}

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object o = e.getSource();
		if (o.equals(btnThem)) {
			themActions();
		} else if (o.equals(btnSua)) {
			SuaSuatChieu();
		} else if (o.equals(btnXoa)) {
			xoaSuatChieu();
		} else if (o.equals(btnLamMoi)) {
			clear();
		} else if (o.equals(btnTim)) {
			timSuatChieuTheoMa();
		}
	}

	private void clear() {
		// TODO Auto-generated method stub
		txtMaSuatChieu.setText("");
		txtDinhDang.setText("");
		txtSoLuongVe.setText("");
		comboPhongChieu.setSelectedIndex(0);
		comboPhim.setSelectedIndex(0);
		timePicker.getDatePicker().setDate(null);
		timePicker.getTimePicker().setTime(null);
		table.clearSelection();
	}

	private void xoaSuatChieu() {
		// TODO Auto-generated method stub
		int row = table.getSelectedRow();
		if (row == -1) {
			JOptionPane.showMessageDialog(this, "Vui lòng chọn dòng cần xóa");
			return;
		} else {
			String maSuatChieu = model.getValueAt(row, 0).toString();
			try {
				int luachon = JOptionPane.showConfirmDialog(this, "Chắc chắn xóa không", "Xóa suất chiếu",
						JOptionPane.YES_NO_OPTION);
				if (luachon == JOptionPane.YES_OPTION) {
					SuatChieuDAO.delete(maSuatChieu);
					model.removeRow(row);
					loadData();
				}
			} catch (Exception e) {
				JOptionPane.showMessageDialog(this, "Không thể xóa");
				e.printStackTrace();
			}
		}

	}

	private void SuaSuatChieu() {
		// Kiểm tra dòng được chọn
		int row = table.getSelectedRow();
		if (row == -1) {
			JOptionPane.showMessageDialog(this, "Vui lòng chọn một suất chiếu để sửa!");
			return;
		}

		// Lấy dữ liệu từ form
		String maSuatChieu = txtMaSuatChieu.getText().trim();
		String dinhDang = txtDinhDang.getText().trim();
		String soVeText = txtSoLuongVe.getText().trim();
		String phongChieuItem = (String) comboPhongChieu.getSelectedItem();
		String phimItem = (String) comboPhim.getSelectedItem();

		// Kiểm tra dữ liệu đầu vào
		if (maSuatChieu.isEmpty() || dinhDang.isEmpty() || soVeText.isEmpty() || phimItem.equals("--Chọn Phim--")
				|| phongChieuItem.equals("--Chọn Phòng Chiếu--")) {
			JOptionPane.showMessageDialog(this, "Vui lòng điền đầy đủ thông tin và chọn phim/phòng chiếu hợp lệ!");
			return;
		}

		// Kiểm tra mã suất chiếu có khớp với dòng được chọn
		String maSuatChieuTable = (String) model.getValueAt(row, 0);
		if (!maSuatChieu.equals(maSuatChieuTable)) {
			JOptionPane.showMessageDialog(this, "Mã suất chiếu không được thay đổi!");
			return;
		}

		// Kiểm tra số lượng vé
		int soVe;
		try {
			soVe = Integer.parseInt(soVeText);
			if (soVe <= 0) {
				JOptionPane.showMessageDialog(this, "Số lượng vé phải lớn hơn 0!");
				return;
			}
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Số lượng vé phải là số nguyên hợp lệ!");
			return;
		}

		// Lấy PhongChieu
		PhongChieu phong = null;
		try {
			phong = PhongChieuDAO.getByMaPhongChieu(phongChieuItem);
			if (phong == null) {
				JOptionPane.showMessageDialog(this, "Phòng chiếu không tồn tại!");
				return;
			}
			// Kiểm tra số lượng vé không vượt quá số ghế
			if (soVe > phong.getSoLuongGhe()) {
				JOptionPane.showMessageDialog(this,
						"Số lượng vé không được vượt quá số ghế (" + phong.getSoLuongGhe() + ")!");
				return;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Lỗi khi lấy thông tin phòng chiếu: " + e.getMessage());
			return;
		}

		// Lấy Phim
		Phim phim = null;
		try {
			String maPhim = phimItem.split(" - ")[0]; // Lấy maPhim từ chuỗi "maPhim - tenPhim"
			phim = PhimDAO.getByMaPhim(maPhim);
			if (phim == null) {
				JOptionPane.showMessageDialog(this, "Phim không tồn tại!");
				return;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Lỗi khi lấy thông tin phim: " + e.getMessage());
			return;
		}

		// Lấy ngày và giờ
		LocalDate ngay = timePicker.getDatePicker().getDate();
		LocalDateTime gio = LocalDateTime.of(ngay, timePicker.getTimePicker().getTime());
		if (ngay == null || gio == null) {
			JOptionPane.showMessageDialog(this, "Vui lòng chọn ngày và giờ hợp lệ!");
			return;
		}

		// Tạo SuatChieu
		SuatChieu sc = new SuatChieu(maSuatChieu, phim, dinhDang, phong, ngay, gio, soVe);
		try {
			SuatChieuDAO.update(sc);
			JOptionPane.showMessageDialog(this, "Cập nhật suất chiếu thành công");
			loadData();
			// Reset form
			txtMaSuatChieu.setText("");
			txtDinhDang.setText("");
			txtSoLuongVe.setText("");
			comboPhim.setSelectedIndex(0);
			comboPhongChieu.setSelectedIndex(0);
			timePicker.getDatePicker().setDate(null);
			timePicker.getTimePicker().setTime(null);
		} catch (SQLException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Lỗi khi cập nhật suất chiếu: " + e.getMessage());
		}
	}

	public SuatChieu layDataTuForm() {
		String maSuatChieu = txtMaSuatChieu.getText().trim();
		String dinhDang = txtDinhDang.getText().trim();
		String soVeText = txtSoLuongVe.getText().trim();
		String phongChieuItem = (String) comboPhongChieu.getSelectedItem();
		String phimItem = (String) comboPhim.getSelectedItem();

		int soVe = 0;
		try {
			soVe = Integer.parseInt(soVeText);
			if (soVe <= 0) {
				JOptionPane.showMessageDialog(this, "Số lượng vé phải lớn hơn 0!");
				return null;
			}
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Số lượng vé phải là số nguyên hợp lệ!");
			return null;
		}

		PhongChieu phong = null;
		try {
			phong = PhongChieuDAO.getByMaPhongChieu(phongChieuItem);
			if (phong == null) {
				JOptionPane.showMessageDialog(this, "Phòng chiếu không tồn tại!");
				return null;
			}
			// Kiểm tra số lượng vé không vượt quá số ghế
			if (soVe > phong.getSoLuongGhe()) {
				JOptionPane.showMessageDialog(this,
						"Số lượng vé không được vượt quá số ghế (" + phong.getSoLuongGhe() + ")!");
				return null;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Lỗi khi lấy thông tin phòng chiếu: " + e.getMessage());

		}

		Phim phim = null;
		try {
			String maPhim = phimItem.split(" - ")[0]; // Lấy maPhim từ chuỗi "maPhim - tenPhim"
			phim = PhimDAO.getByMaPhim(maPhim);
			if (phim == null) {
				JOptionPane.showMessageDialog(this, "Phim không tồn tại!");
				return null;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Lỗi khi lấy thông tin phim: " + e.getMessage());
			return null;
		}
		LocalDate ngay = timePicker.getDatePicker().getDate();

		LocalDateTime gio = LocalDateTime.of(ngay, timePicker.getTimePicker().getTime());
		return new SuatChieu(maSuatChieu, phim, dinhDang, phong, ngay, gio, soVe);
	}

	private void themActions() {
		SuatChieu sc = layDataTuForm();
		if (sc != null) {
			try {
				if (SuatChieuDAO.add(sc)) {
					JOptionPane.showMessageDialog(this, "Thêm suất chiếu thành công");
					loadData();
				}
			} catch (SQLException e) {
				JOptionPane.showMessageDialog(this, "Trùng mã suất chiếu");
				e.printStackTrace();
			}
		}

	}

	@Override
	public void mouseClicked(MouseEvent e) {
		int row = table.getSelectedRow();
		txtMaSuatChieu.setText(table.getValueAt(row, 0).toString());
		txtDinhDang.setText(table.getValueAt(row, 2).toString());
		txtSoLuongVe.setText(table.getValueAt(row, 6).toString());
		comboPhongChieu.setSelectedItem(table.getValueAt(row, 3));
		String phim = table.getValueAt(row, 1).toString();
		if (phim.equals("N/A")) {
			comboPhim.setSelectedIndex(0);
		} else {
			comboPhim.setSelectedItem(phim);
		}

		LocalDate ngay = LocalDate.parse(table.getValueAt(row, 4).toString());
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
		LocalTime time = LocalTime.parse(table.getValueAt(row, 5).toString(), formatter);

		timePicker.setDateTimePermissive(LocalDateTime.of(ngay, time));
	}

	private void timSuatChieuTheoMa() {
		String maSuatChieu = txtTim.getText().trim();
		if (maSuatChieu.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Vui lòng nhập mã suất chiếu để tìm");
			return;
		}
		SuatChieu sc = SuatChieuDAO.getSuatChieuByMa(maSuatChieu);
		if (sc != null) {
			model.setRowCount(0);
			model.addRow(new Object[] { sc.getMaSuatChieu(),
					sc.getPhim().getMaPhim() + " - " + sc.getPhim().getTenPhim(), sc.getDinhDang(),
					sc.getPhongChieu().getMaPhongChieu(), sc.getNgayChieu(), sc.getGioChieu(), sc.getSlVe() });
			table.setRowSelectionInterval(0, 0);
			txtMaSuatChieu.setText(sc.getMaSuatChieu());
			txtDinhDang.setText(sc.getDinhDang());
			txtSoLuongVe.setText(String.valueOf(sc.getSlVe()));
			comboPhongChieu.setSelectedItem(sc.getPhongChieu().getMaPhongChieu());
			comboPhim.setSelectedItem(sc.getPhim().getMaPhim() + " - " + sc.getPhim().getTenPhim());

			timePicker.getDatePicker().setDate(sc.getNgayChieu());
			LocalTime localTime = sc.getGioChieu().toLocalTime();
			timePicker.getTimePicker().setTime(localTime);

		}

	}

	private void addKeyboardShortcuts() {
		// Ctrl+A: Thêm
		KeyStroke keyStrokeAdd = KeyStroke.getKeyStroke(KeyEvent.VK_A, KeyEvent.CTRL_DOWN_MASK);
		btnThem.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(keyStrokeAdd, "add");
		btnThem.getActionMap().put("add", new AbstractAction() {
			@Override
			public void actionPerformed(ActionEvent e) {
				btnThem.doClick();
			}
		});
		btnThem.setToolTipText("Thêm (Ctrl+A)");

		// Ctrl+D: Xóa
		KeyStroke keyStrokeDelete = KeyStroke.getKeyStroke(KeyEvent.VK_D, KeyEvent.CTRL_DOWN_MASK);
		btnXoa.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(keyStrokeDelete, "delete");
		btnXoa.getActionMap().put("delete", new AbstractAction() {
			@Override
			public void actionPerformed(ActionEvent e) {
				btnXoa.doClick();
			}
		});
		btnXoa.setToolTipText("Xóa (Ctrl+D)");

		// Ctrl+E: Sửa
		KeyStroke keyStrokeEdit = KeyStroke.getKeyStroke(KeyEvent.VK_E, KeyEvent.CTRL_DOWN_MASK);
		btnSua.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(keyStrokeEdit, "edit");
		btnSua.getActionMap().put("edit", new AbstractAction() {
			@Override
			public void actionPerformed(ActionEvent e) {
				btnSua.doClick();
			}
		});
		btnSua.setToolTipText("Sửa (Ctrl+E)");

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
		// Ctrl+F: Tìm kiếm
		KeyStroke keyStrokeSearch = KeyStroke.getKeyStroke(KeyEvent.VK_F, KeyEvent.CTRL_DOWN_MASK);
		btnTim.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(keyStrokeSearch, "search");
		btnTim.getActionMap().put("search", new AbstractAction() {
			@Override
			public void actionPerformed(ActionEvent e) {
				btnTim.doClick();
			}
		});
		btnTim.setToolTipText("Tìm kiếm (Ctrl+F)");

		// F3: Di chuyển focus vào ô tìm kiếm
		KeyStroke keyStrokeFocusSearch = KeyStroke.getKeyStroke(KeyEvent.VK_F3, 0);
		txtTim.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(keyStrokeFocusSearch, "focusSearch");
		txtTim.getActionMap().put("focusSearch", new AbstractAction() {
			@Override
			public void actionPerformed(ActionEvent e) {
				txtTim.requestFocusInWindow();
			}
		});
		txtTim.setToolTipText("Nhấn F3 để chuyển nhanh đến ô tìm kiếm");
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stubs
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
	}
}
