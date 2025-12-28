package GUI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.ListSelectionModel;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import com.github.lgooddatepicker.components.DatePicker;

import DAO.PhimDAO;
import control.NhanVienQuanLy;
import entity.Phim;

public class GiaoDienQuanLiPhim extends JPanel implements ActionListener {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private DefaultTableModel model;
	private JTable table;
	private JButton btnThem, btnXoa, btnSua, btnLamMoi, btnLayAnh, btnThongKe;
	private JTextField txtMaPhim, txtTenPhim, txtTheLoai, txtDaoDien, txtDienVien, txtTim;
	private DatePicker dateChoose;
	private JComboBox<String> comboThoiLuong;
	private JLabel lblImg;
	private NhanVienQuanLy nvQL;
	private JButton btnTim;

	public GiaoDienQuanLiPhim(NhanVienQuanLy nvQL) {

		// FORM HIEN THI CAC CHUC NANG
		JPanel formPanel = new JPanel();
		formPanel.setBackground(new Color(220, 215, 215));
		formPanel.setLayout(null);

		lblImg = new JLabel();
		lblImg.setBounds(50, 24, 250, 250);
		lblImg.setBorder(BorderFactory.createLineBorder(Color.GRAY));
		formPanel.add(lblImg);

		btnLayAnh = new JButton("Lấy ảnh");
		btnLayAnh.setBounds(100, 280, 160, 45);
		btnLayAnh.setBackground(new Color(11, 11, 1));
		btnLayAnh.setForeground(Color.WHITE);
		btnLayAnh.setFont(new Font("Arial", Font.BOLD, 15));
		formPanel.add(btnLayAnh);

		btnLayAnh.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnLayAnh.setBackground(new Color(18, 123, 58));
				btnLayAnh.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnLayAnh.setBackground(new Color(11, 11, 1));
				btnLayAnh.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
			}
		});

		// Các trường nhập
		txtMaPhim = new JTextField();
		txtTenPhim = new JTextField();
		txtTheLoai = new JTextField();
		txtDaoDien = new JTextField();
		txtDienVien = new JTextField();
		String[] thoiLuong = { "60phut", "120phut", "180phut", "240phut" };
		comboThoiLuong = new JComboBox<String>(thoiLuong);

		int y = 340;
		int labelWidth = 80;
		int fieldWidth = 200;

		String[] labels = { "Mã phim", "Tên phim", "Thể loại", "Đạo diễn", "Diễn viên" };
		JTextField[] fields = { txtMaPhim, txtTenPhim, txtTheLoai, txtDaoDien, txtDienVien };

		for (int i = 0; i < labels.length; i++) {
			JLabel label = new JLabel(labels[i]);
			label.setBounds(30, y, labelWidth, 25);
			formPanel.add(label);

			fields[i].setBounds(120, y, fieldWidth, 25);
			formPanel.add(fields[i]);

			y += 35;
		}
		// JDateChooser
		JLabel lblThoiLuong = new JLabel("Thời lượng:");
		lblThoiLuong.setBounds(30, 515, labelWidth, 25);
		formPanel.add(lblThoiLuong);
		comboThoiLuong.setBounds(120, y, fieldWidth, 25);
		formPanel.add(comboThoiLuong);
		y += 35;

		dateChoose = new DatePicker();
		dateChoose.setFont(new Font("Arial", Font.PLAIN, 14));

		JLabel label = new JLabel("Ngày chiếu");
		label.setBounds(30, 550, labelWidth, 25);
		formPanel.add(label);
		dateChoose.setBounds(120, y, fieldWidth, 25);
		formPanel.add(dateChoose);
		y += 35;

		// Nút Thêm / Xóa / Sửa / Làm mới
		btnThem = new JButton("Thêm");
		btnThem.setBackground(new Color(18, 123, 58));
		btnThem.setForeground(Color.WHITE);
		btnThem.setBounds(30, y + 10, 80, 30);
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
		btnXoa.setBounds(140, y + 10, 80, 30);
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
		btnSua.setBounds(240, y + 10, 80, 30);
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
		btnLamMoi.setBounds(130, y + 45, 100, 30);
		btnLamMoi.setBackground(new Color(106, 91, 91));
		btnLamMoi.setForeground(Color.WHITE);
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
				DocDuLieuTuDatabase();
				xoaTrang();
				if (lblImg.getIcon() != null) {
					lblImg.setIcon(null);
					lblImg.setName("");
				}
				JOptionPane.showMessageDialog(GiaoDienQuanLiPhim.this, "Danh sách phim đã được làm mới!", "Thông báo",
						JOptionPane.INFORMATION_MESSAGE);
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
		String[] columnNames = { "Mã phim", "Tên phim", "Thể loại", "Đạo diễn", "Ngày chiếu", "Diễn Viên" };
		model = new DefaultTableModel(columnNames, 0);
		table = new JTable(model);
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		table.setRowHeight(30);
		table.setFont(new Font("Segoe UI", Font.PLAIN, 14));

		DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
		centerRenderer.setHorizontalAlignment(JLabel.CENTER);
		for (int i = 0; i < table.getColumnCount(); i++) {
			table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
		}

		JScrollPane tableScroll = new JScrollPane(table);
		JTableHeader tblHeader = table.getTableHeader();
		tblHeader.setFont(new Font("Segoe UI", Font.BOLD, 15));
		tblHeader.setBackground(new Color(100, 60, 60));
		tblHeader.setForeground(Color.WHITE);

		rightPanel.add(searchPanel, BorderLayout.NORTH);
		rightPanel.add(tableScroll, BorderLayout.CENTER);

		JSplitPane centerSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, formPanel, rightPanel);
		centerSplit.setDividerLocation(350);

		//
		setLayout(new BorderLayout());
		add(centerSplit, BorderLayout.CENTER);
		// ACTION
		btnThem.addActionListener(this);
		btnSua.addActionListener(this);
		btnLamMoi.addActionListener(this);
		btnXoa.addActionListener(this);
		btnLayAnh.addActionListener(this);
		btnTim.addActionListener(this);
		btnReload.addActionListener(this);
		//
		this.nvQL = nvQL;
		try {
			this.nvQL.setDsPhim(PhimDAO.getAll());
		} catch (Exception e) {
			e.printStackTrace();
		}
		///
		tableSelection();
		DocDuLieuTuDatabase();
		addKeyboardShortcuts();
		//
		btnThem.setFocusPainted(false);
		btnXoa.setFocusPainted(false);
		btnSua.setFocusPainted(false);
		btnLamMoi.setFocusPainted(false);
		btnTim.setFocusPainted(false);
		btnReload.setFocusPainted(false);
		////
		table.getColumnModel().getColumn(1).setPreferredWidth(200);
		txtMaPhim.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.GRAY),
				BorderFactory.createEmptyBorder(5, 5, 5, 5)));
		txtTenPhim.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.GRAY),
				BorderFactory.createEmptyBorder(5, 5, 5, 5)));
		txtTheLoai.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.GRAY),
				BorderFactory.createEmptyBorder(5, 5, 5, 5)));
		txtDaoDien.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.GRAY),
				BorderFactory.createEmptyBorder(5, 5, 5, 5)));
		txtDienVien.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.GRAY),
				BorderFactory.createEmptyBorder(5, 5, 5, 5)));
		txtTim.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.GRAY),
				BorderFactory.createEmptyBorder(5, 5, 5, 5)));

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object o = e.getSource();
		if (o == btnThem) {
			themActions();
		} else if (o == btnLayAnh) {
			layAnh();
		} else if (o == btnXoa) {
			XoaActions();
		} else if (o == btnSua) {
			SuaActions();
		} else if (o == btnLamMoi) {
			xoaTrang();
		} else if (o == btnTim) {
			timPhimTheoMa();
		}
	}

	private void timPhimTheoMa() {
		String maPhim = txtTim.getText().trim();
		if (maPhim.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Vui lòng nhập mã phim để tìm kiếm.", "Thông báo",
					JOptionPane.INFORMATION_MESSAGE);
			return;
		}

		try {
			Phim phim = PhimDAO.getByMaPhim(maPhim);
			if (phim != null) {
				model.setRowCount(0);
				model.addRow(new Object[] { phim.getMaPhim(), phim.getTenPhim(), phim.getTheLoai(), phim.getDaoDien(),
						phim.getNgayKhoiChieu(), phim.getDienVien() });
				table.setRowSelectionInterval(0, 0);
				txtMaPhim.setText(phim.getMaPhim());
				txtTenPhim.setText(phim.getTenPhim());
				txtTheLoai.setText(phim.getTheLoai());
				txtDaoDien.setText(phim.getDaoDien());
				txtDienVien.setText(phim.getDienVien());
				dateChoose.setDate(phim.getNgayKhoiChieu());

				if (phim.getImg() != null && !phim.getImg().isEmpty()) {
					ImageIcon icon = new ImageIcon(phim.getImg());
					Image image = icon.getImage().getScaledInstance(lblImg.getWidth(), lblImg.getHeight(),
							Image.SCALE_SMOOTH);
					lblImg.setIcon(new ImageIcon(image));
					lblImg.setName(phim.getImg());
				} else {
					lblImg.setIcon(null);
				}

			} else {
				JOptionPane.showMessageDialog(this, "Không tìm thấy phim với mã: " + maPhim, "Thông báo",
						JOptionPane.INFORMATION_MESSAGE);
				int choice = JOptionPane.showConfirmDialog(this, "Bạn có muốn hiển thị lại danh sách phim đầy đủ?",
						"Quay lại danh sách", JOptionPane.YES_NO_OPTION);
				if (choice == JOptionPane.YES_OPTION) {
					DocDuLieuTuDatabase();
				}
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Lỗi khi tìm kiếm phim: " + e.getMessage(), "Lỗi",
					JOptionPane.ERROR_MESSAGE);
			e.printStackTrace();
		}

	}

	public String layAnh() {
		JFileChooser fileChooser = new JFileChooser();
		fileChooser.setDialogTitle("Chọn ảnh");
		String path = "";
		// Chỉ cho phép chọn file ảnh
		FileNameExtensionFilter filter = new FileNameExtensionFilter("jpg", "jpeg", "png");
		fileChooser.setFileFilter(filter);

		int result = fileChooser.showOpenDialog(null);
		if (result == JFileChooser.APPROVE_OPTION) {
			File selectedFile = fileChooser.getSelectedFile();
			path = selectedFile.getAbsolutePath();

			// Hiển thị ảnh
			ImageIcon icon = new ImageIcon(path);
			Image image = icon.getImage().getScaledInstance(lblImg.getWidth(), lblImg.getHeight(), Image.SCALE_SMOOTH);
			lblImg.setIcon(new ImageIcon(image));

			// Save the path to the label's name property
			lblImg.setName(path);
		}
		return path;
	}

	private void SuaActions() {
		int row = table.getSelectedRow();
		if (row < 0) {
			JOptionPane.showMessageDialog(this, "Vui lòng chọn một phim để cập nhật.", "Thông báo",
					JOptionPane.INFORMATION_MESSAGE);
			return;
		}
		if (txtMaPhim.getText().trim().isEmpty() || txtTenPhim.getText().trim().isEmpty()
				|| txtTheLoai.getText().trim().isEmpty() || txtDaoDien.getText().trim().isEmpty()
				|| dateChoose.getDate() == null) {

			JOptionPane.showMessageDialog(this, "Vui lòng điền đầy đủ thông tin phim.", "Thông báo",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		String ma = txtMaPhim.getText().trim();
		String tenPhim = txtTenPhim.getText().trim();
		String theLoai = txtTheLoai.getText().trim();
		String daoDien = txtDaoDien.getText().trim();
		String dienVien = txtDienVien.getText().trim();
		String thoiLuong = (String) comboThoiLuong.getSelectedItem();
		LocalDate ngay = dateChoose.getDate();
		String img = "";
		if (lblImg.getIcon() != null) {
			img = lblImg.getName();
		}

		Phim phim = new Phim(ma, tenPhim, thoiLuong, theLoai, daoDien, ngay, dienVien, img);

		try {
			if (PhimDAO.update(phim)) {
				table.setValueAt(ma, row, 0);
				table.setValueAt(tenPhim, row, 1);
				table.setValueAt(theLoai, row, 2);
				table.setValueAt(daoDien, row, 3);
				table.setValueAt(ngay, row, 4);
				table.setValueAt(dienVien, row, 5);

				JOptionPane.showMessageDialog(this, "Cập nhật phim thành công!");
			} else {
				JOptionPane.showMessageDialog(this, "Không thể cập nhật phim. Vui lòng thử lại.", "Lỗi",
						JOptionPane.ERROR_MESSAGE);
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Lỗi khi cập nhật phim: " + e.getMessage(), "Lỗi",
					JOptionPane.ERROR_MESSAGE);
			e.printStackTrace();
		}
	}

	private void DocDuLieuTuDatabase() {
		List<Phim> list;
		try {
			model.setRowCount(0);

			list = PhimDAO.getAll();
			for (Phim phim : list) {
				model.addRow(new Object[] { phim.getMaPhim(), phim.getTenPhim(), phim.getTheLoai(), phim.getDaoDien(),
						phim.getNgayKhoiChieu(), phim.getDienVien() });
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private void XoaActions() {
		int row = table.getSelectedRow();
		if (row >= 0) {
			String maPhim = table.getValueAt(row, 0).toString();
			int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xóa phim có mã " + maPhim + "?",
					"Xác nhận xóa", JOptionPane.YES_NO_OPTION);

			if (confirm == JOptionPane.YES_OPTION) {
				try {
					if (PhimDAO.delete(maPhim)) {
						model.removeRow(row);
						xoaTrang();
						JOptionPane.showMessageDialog(this, "Xóa phim thành công!");
					} else {
						JOptionPane.showMessageDialog(this, "Không thể xóa phim. Vui lòng thử lại sau.", "Lỗi",
								JOptionPane.ERROR_MESSAGE);
					}
				} catch (SQLException e) {
					JOptionPane.showMessageDialog(this, "Lỗi khi xóa phim: " + e.getMessage(), "Lỗi",
							JOptionPane.ERROR_MESSAGE);
					e.printStackTrace();
				}
			}
		} else {
			JOptionPane.showMessageDialog(this, "Vui lòng chọn một phim để xóa.", "Thông báo",
					JOptionPane.INFORMATION_MESSAGE);
		}
	}

	private void xoaTrang() {
		txtMaPhim.setText("");
		txtTenPhim.setText("");
		txtTheLoai.setText("");
		txtDaoDien.setText("");
		txtDienVien.setText("");
		lblImg.setIcon(null);
		txtMaPhim.requestFocus();
		table.clearSelection();

	}

	private void themActions() {
		if (txtMaPhim.getText().trim().isEmpty() || txtTenPhim.getText().trim().isEmpty()
				|| txtTheLoai.getText().trim().isEmpty() || txtDaoDien.getText().trim().isEmpty()
				|| dateChoose.getDate() == null) {

			JOptionPane.showMessageDialog(this, "Vui lòng điền đầy đủ thông tin phim.", "Thông báo",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		String ma = txtMaPhim.getText().trim();
		String tenPhim = txtTenPhim.getText().trim();
		String theLoai = txtTheLoai.getText().trim();
		String daoDien = txtDaoDien.getText().trim();
		String dienVien = txtDienVien.getText().trim();
		String thoiLuong = (String) comboThoiLuong.getSelectedItem();
		LocalDate ngay = dateChoose.getDate();

		String img = "";
		if (lblImg.getIcon() != null && lblImg.getName() != null && !lblImg.getName().isEmpty()) {
			img = lblImg.getName();
		}

		Phim phim = new Phim(ma, tenPhim, thoiLuong, theLoai, daoDien, ngay, dienVien, img);

		try {
			if (PhimDAO.add(phim)) {
				model.addRow(new Object[] { phim.getMaPhim(), phim.getTenPhim(), phim.getTheLoai(), phim.getDaoDien(),
						phim.getNgayKhoiChieu(), phim.getDienVien() });
				JOptionPane.showMessageDialog(this, "Thêm phim thành công!");
				xoaTrang();
			} else {
				JOptionPane.showMessageDialog(this, "Không thể thêm phim. Vui lòng thử lại.", "Lỗi",
						JOptionPane.ERROR_MESSAGE);
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
			e.printStackTrace();
		}
	}

	public void tableSelection() {
		table.getSelectionModel().addListSelectionListener(e -> {
			if (!e.getValueIsAdjusting()) {
				int selectedRow = table.getSelectedRow();
				if (selectedRow >= 0) {
					String maPhim = table.getValueAt(selectedRow, 0).toString();
					txtMaPhim.setText(maPhim);
					txtTenPhim.setText(table.getValueAt(selectedRow, 1).toString());
					txtTheLoai.setText(table.getValueAt(selectedRow, 2).toString());
					txtDaoDien.setText(table.getValueAt(selectedRow, 3).toString());

					Object dateValue = table.getValueAt(selectedRow, 4);
					if (dateValue instanceof LocalDate) {
						dateChoose.setDate((LocalDate) dateValue);
					} else if (dateValue != null) {
						try {
							LocalDate date = LocalDate.parse(dateValue.toString());
							dateChoose.setDate(date);
						} catch (Exception ex) {
							dateChoose.clear();
						}
					}

					txtDienVien.setText(table.getValueAt(selectedRow, 5).toString());

					try {
						Phim phim = PhimDAO.getByMaPhim(maPhim);
						if (phim != null && phim.getImg() != null && !phim.getImg().isEmpty()) {
							try {
								ImageIcon icon = new ImageIcon(phim.getImg());
								Image image = icon.getImage().getScaledInstance(lblImg.getWidth(), lblImg.getHeight(),
										Image.SCALE_SMOOTH);
								lblImg.setIcon(new ImageIcon(image));
								lblImg.setName(phim.getImg());
							} catch (Exception ex) {
								lblImg.setIcon(null);
								System.err.println("Could not load image: " + phim.getImg());
							}
						} else {
							lblImg.setIcon(null);
						}
					} catch (SQLException ex) {
						ex.printStackTrace();
						lblImg.setIcon(null);
					}
				}
			}
		});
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

		// Ctrl+I: Lấy ảnh
		KeyStroke keyStrokeImage = KeyStroke.getKeyStroke(KeyEvent.VK_I, KeyEvent.CTRL_DOWN_MASK);
		btnLayAnh.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(keyStrokeImage, "image");
		btnLayAnh.getActionMap().put("image", new AbstractAction() {
			@Override
			public void actionPerformed(ActionEvent e) {
				btnLayAnh.doClick();
			}
		});
		btnLayAnh.setToolTipText("Lấy ảnh (Ctrl+I)");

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
}
