package GUI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JSplitPane;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.event.ListDataEvent;
import javax.swing.event.ListDataListener;

import com.github.lgooddatepicker.components.DateTimePicker;

import DAO.HoaDonDAO;
import DAO.KhachHangDAO;
import DAO.PhimDAO;
import DAO.SuatChieuDAO;
import DAO.VeDAO;
import control.NhanVienBanVe;
import dangnhap.DangNhapGUI;
import entity.HoaDon;
import entity.KhachHang;
import entity.Phim;
import entity.SuatChieu;
import entity.Ve;

public class GuiNhanVienVe extends JFrame implements ActionListener, ChangeListener, ListDataListener {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JButton btnDangXuat, btnLamMoi, btnThanhToan;
	private JTextField txtTenKH, txtEmail, txtPhongChieu, txtSDT, txtTienNhan;
	private DateTimePicker dateChoose;
	private JComboBox<String> danhSachGheChon;

	private NhanVienBanVe nvVE;
	private JComboBox<Phim> comboPhim;
	private JComboBox<SuatChieu> comboSuatChieu;
	private JComboBox<String> comboThanhToan;
	private JSpinner spinBap;
	private JSpinner spinNuoc;

	private JLabel imgLabel;
	private JLabel lbltongThanhToanValue;

	private final double GIA_BAP = 20000.0;
	private final double GIA_NUOC = 25000.0;
	private final double GIA_VE = 300000.0;
	private DefaultComboBoxModel<String> modelComboboxGhe;
	private JPanel pnlDanhSachGhe;

	public GuiNhanVienVe(NhanVienBanVe nvBV) {
		// Sidebar
		JPanel sidebar = new JPanel();
		sidebar.setBackground(new Color(116, 42, 54));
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
		JLabel title2 = new JLabel("NHÂN VIÊN VÉ");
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
		btnDangXuat = new JButton("Đăng xuất");
		// Tùy chỉnh style cho các nút
		btnDangXuat.setAlignmentX(Component.LEFT_ALIGNMENT);
		btnDangXuat.setForeground(Color.white);

		// Đặt các nút không có background, viền, và border

		btnDangXuat.setContentAreaFilled(false);
		btnDangXuat.setFocusPainted(false);
		btnDangXuat.setBorder(BorderFactory.createEmptyBorder());

		// Đặt font và icon cho các nút
		btnDangXuat.setFont(new Font("Arial", Font.BOLD, 18));

		btnDangXuat.setIcon(new ImageIcon("src//imgGUI//exitIcon.png"));
		btnDangXuat.setHorizontalTextPosition(SwingConstants.RIGHT);
		btnDangXuat.setHorizontalAlignment(SwingConstants.LEFT);

		// HOVER hiệu ứng cho các nút

		btnDangXuat.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnDangXuat.setForeground(new Color(40, 20, 20));
				btnDangXuat.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnDangXuat.setForeground(Color.white);
				btnDangXuat.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
			}
		});
		// CĂN TRÁI CHO CHỨC NĂNG
		JPanel pnlTop6 = new JPanel();

		pnlTop6.setLayout(new BoxLayout(pnlTop6, BoxLayout.X_AXIS));

		pnlTop6.setBackground(null);

		pnlTop6.setPreferredSize(new Dimension(250, 20));
		pnlTop6.add(Box.createHorizontalStrut(10));
		pnlTop6.add(btnDangXuat);
		pnlTop6.add(Box.createHorizontalGlue());

		// Thêm các phần tử vào sidebar
		sidebar.add(Box.createVerticalStrut(40));
		sidebar.add(pnlTop1);
		sidebar.add(pnlTop2);
		sidebar.add(pnlTop3);
		sidebar.add(Box.createVerticalStrut(390));
		sidebar.add(pnlTop6);
		sidebar.add(Box.createVerticalStrut(10));

		// Form tra cứu phim

		JPanel formPanel = new JPanel();
		formPanel.setBackground(new Color(220, 215, 215));
		formPanel.setLayout(null);

		JLabel lblFormTieuDe = new JLabel("TRA CỨU PHIM");
		lblFormTieuDe.setFont(new Font("Arial", Font.BOLD, 24));
		lblFormTieuDe.setBounds(90, 0, 300, 40);
		formPanel.add(lblFormTieuDe);

		imgLabel = new JLabel();
		imgLabel.setBounds(50, 40, 250, 250);
		imgLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
		formPanel.add(imgLabel);

		comboPhim = new JComboBox<Phim>();
		dateChoose = new DateTimePicker();
		dateChoose.setEnabled(false);
		comboSuatChieu = new JComboBox<>();
		txtPhongChieu = new JTextField();
		txtPhongChieu.setEditable(false);
		txtTenKH = new JTextField();
		txtEmail = new JTextField();
		txtSDT = new JTextField();
		String[] phuongThucThanhToan = { "--Phương thức thanh toán--", "Tiền mặt", "Thẻ ngân hàng", "QR" };
		comboThanhToan = new JComboBox<String>(phuongThucThanhToan);
		spinBap = new JSpinner(new SpinnerNumberModel(0, 0, 999, 1));
		spinNuoc = new JSpinner(new SpinnerNumberModel(0, 0, 999, 1));
		txtTienNhan = new JTextField();

		Phim phimTemp = new Phim("-1", "--Chọn phim--", "", "", "", LocalDate.now(), "", "");
		comboPhim.addItem(phimTemp);
		comboPhim.setSelectedIndex(0);
		SuatChieu suatChieu = new SuatChieu("Không tìm thấy suất chiếu");
		comboSuatChieu.addItem(suatChieu);

		comboSuatChieu.setSelectedIndex(0);
		comboThanhToan.setSelectedIndex(0);

		JLabel lblThongTin1 = new JLabel("Phim");
		JLabel lblThongTin2 = new JLabel("Suất chiếu");
		JLabel lblThongTin3 = new JLabel("Phòng chiếu");
		JLabel lblThongTin4 = new JLabel("Ngày/giờ");
		JLabel lblThongTin5 = new JLabel("Tên KH");
		JLabel lblThongTin6 = new JLabel("Email");
		JLabel lblThongTin7 = new JLabel("SDT");
		JLabel lblThongTin8 = new JLabel("Thanh toán");
		JLabel lblThongTin9 = new JLabel("Bắp");
		JLabel lblThongTin10 = new JLabel("Nước");
		JLabel lblThongTin11 = new JLabel("Tiền nhận");

		lblThongTin1.setBounds(5, 300, 90, 25);
		lblThongTin2.setBounds(5, 335, 90, 25);
		lblThongTin3.setBounds(5, 370, 90, 25);
		lblThongTin4.setBounds(5, 405, 90, 25);
		lblThongTin5.setBounds(5, 440, 90, 25);
		lblThongTin6.setBounds(5, 475, 90, 25);
		lblThongTin7.setBounds(5, 510, 90, 25);
		lblThongTin8.setBounds(5, 545, 90, 25);
		lblThongTin9.setBounds(5, 580, 90, 25);
		lblThongTin10.setBounds(200, 580, 90, 25);
		lblThongTin11.setBounds(5, 615, 90, 25);

		comboPhim.setBounds(95, 300, 245, 25);
		comboSuatChieu.setBounds(95, 335, 245, 25);
		txtPhongChieu.setBounds(95, 370, 245, 25);
		dateChoose.setBounds(95, 405, 245, 25);
		txtTenKH.setBounds(95, 440, 245, 25);
		txtEmail.setBounds(95, 475, 245, 25);
		txtSDT.setBounds(95, 510, 245, 25);
		comboThanhToan.setBounds(95, 545, 245, 25);
		spinBap.setBounds(95, 580, 80, 25);
		spinNuoc.setBounds(260, 580, 80, 25);
		txtTienNhan.setBounds(95, 615, 245, 25);

		formPanel.add(lblThongTin1);
		formPanel.add(comboPhim);
		formPanel.add(lblThongTin2);
		formPanel.add(comboSuatChieu);
		formPanel.add(lblThongTin3);
		formPanel.add(dateChoose);
		formPanel.add(lblThongTin4);
		formPanel.add(txtTenKH);
		formPanel.add(lblThongTin5);
		formPanel.add(txtEmail);
		formPanel.add(lblThongTin6);
		formPanel.add(comboThanhToan);
		formPanel.add(lblThongTin7);
		formPanel.add(spinBap);
		formPanel.add(lblThongTin8);
		formPanel.add(spinNuoc);
		formPanel.add(lblThongTin9);
		formPanel.add(txtPhongChieu);
		formPanel.add(lblThongTin10);
		formPanel.add(txtSDT);
		formPanel.add(lblThongTin11);
		formPanel.add(txtTienNhan);

		// Nút thêm / xóa / sửa / làm mới

		btnThanhToan = new JButton("THANH TOÁN");
		btnThanhToan.setBackground(new Color(18, 123, 58));
		btnThanhToan.setForeground(Color.WHITE);
		btnThanhToan.setBounds(5, 660, 165, 40);
		btnThanhToan.setFont(new Font("Arial", Font.BOLD, 18));
		formPanel.add(btnThanhToan);

		btnThanhToan.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnThanhToan.setBackground(new Color(40, 20, 20));
				btnThanhToan.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnThanhToan.setBackground(new Color(18, 123, 58));
				btnThanhToan.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
			}
		});

		btnLamMoi = new JButton("Làm mới");
		btnLamMoi.setBounds(175, 660, 165, 40);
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

		// CHÚ THÍCH GHẾ
		JLabel lblColorGreen = new JLabel(" ");
		JLabel lblColorBlue = new JLabel(" ");
		JLabel lblColorRed = new JLabel(" ");

		JLabel lblGreenText = new JLabel("Ghế trống");
		JLabel lblBlueText = new JLabel("Đang chọn");
		JLabel lblRedText = new JLabel("Đã mua");

		lblColorGreen.setPreferredSize(new Dimension(25, 25));
		lblColorBlue.setPreferredSize(new Dimension(25, 25));
		lblColorRed.setPreferredSize(new Dimension(25, 25));

		lblColorGreen.setBackground(new Color(30, 178, 74));
		lblColorBlue.setBackground(new Color(39, 10, 133));
		lblColorRed.setBackground(new Color(171, 30, 30));

		lblColorGreen.setOpaque(true);
		lblColorBlue.setOpaque(true);
		lblColorRed.setOpaque(true);

		lblGreenText.setPreferredSize(new Dimension(200, 50));
		lblBlueText.setPreferredSize(new Dimension(200, 50));
		lblRedText.setPreferredSize(new Dimension(200, 50));

		JPanel pnlTopRight = new JPanel();

		pnlTopRight.add(lblColorGreen);
		pnlTopRight.add(lblGreenText);
		pnlTopRight.add(lblColorBlue);
		pnlTopRight.add(lblBlueText);
		pnlTopRight.add(lblColorRed);
		pnlTopRight.add(lblRedText);

		// Bảng dữ liệu

		pnlDanhSachGhe = new JPanel();
		pnlDanhSachGhe.setLayout(new GridLayout(10, 10, 5, 5));

		//
		// THỐNG KÊ

		JLabel lblSoGhe = new JLabel("Số ghế:");
		lblSoGhe.setFont(new Font("Arial", Font.BOLD, 18));

		modelComboboxGhe = new DefaultComboBoxModel<String>();
		danhSachGheChon = new JComboBox<String>(modelComboboxGhe);
		danhSachGheChon.addItem("--Ghế--");
		danhSachGheChon.setSelectedIndex(0);

		lblSoGhe.setPreferredSize(new Dimension(100, 50));
		danhSachGheChon.setPreferredSize(new Dimension(120, 30));

		JLabel lbltongThanhToan = new JLabel("Tổng thanh toán:");
		lbltongThanhToan.setPreferredSize(new Dimension(180, 50));
		lbltongThanhToan.setFont(new Font("Arial", Font.BOLD, 18));

		lbltongThanhToanValue = new JLabel("0 VND");
		lbltongThanhToanValue.setHorizontalAlignment(SwingConstants.RIGHT);
		lbltongThanhToanValue.setFont(new Font("Arial", Font.BOLD, 20));
		lbltongThanhToanValue.setForeground(Color.red);
		lbltongThanhToanValue.setPreferredSize(new Dimension(400, 50));

		JPanel pnlBottomRight = new JPanel();
		pnlBottomRight.add(lblSoGhe);
		pnlBottomRight.add(danhSachGheChon);
		pnlBottomRight.add(lbltongThanhToan);
		pnlBottomRight.add(lbltongThanhToanValue);

		rightPanel.add(pnlTopRight, BorderLayout.NORTH);
		rightPanel.add(pnlDanhSachGhe, BorderLayout.CENTER);
		rightPanel.add(pnlBottomRight, BorderLayout.SOUTH);

		JSplitPane centerSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, formPanel, rightPanel);
		centerSplit.setDividerLocation(350);
		//
		add(sidebar, BorderLayout.WEST);
		add(centerSplit, BorderLayout.CENTER);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setTitle("Nhân Viên Bán Vé");
		setSize(1470, 750);
		setLocationRelativeTo(null);
		setVisible(true);
		// Action
		btnThanhToan.addActionListener(this);
		btnDangXuat.addActionListener(this);
		btnLamMoi.addActionListener(this);
		comboPhim.addActionListener(this);
		comboSuatChieu.addActionListener(this);
		spinBap.addChangeListener(this);
		spinNuoc.addChangeListener(this);
		modelComboboxGhe.addListDataListener(this);

		btnThanhToan.setFocusPainted(false);
		btnLamMoi.setFocusPainted(false);
		////
		nvVE = nvBV;
		// Them du lieu tu data base vao
		initPhim();
		addKeyboardShortcuts();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object o = e.getSource();
		if (o.equals(btnThanhToan)) {
			int rs = thanhToan();
			if (rs == 2) {
				JOptionPane.showMessageDialog(this, "Thanh toán không thành công !");
			} else if (rs == 1) {
				JOptionPane.showMessageDialog(this, "Thanh toán thành công !");
			}
		} else if (o.equals(btnDangXuat)) {
			dispose();
			new DangNhapGUI();
		} else if (o.equals(btnLamMoi)) {
			lamMoi();
		} else if (o.equals(comboPhim)) {
			actionComboPhim();
		} else if (o.equals(comboSuatChieu)) {
			actionComboSuatChieu();
		}
	}

	public void initPhim() {
		ArrayList<Phim> dsPhim = new ArrayList<>();
		try {
			dsPhim = PhimDAO.getAll();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Không thể init danh sách phim !");
		}

		for (Phim ph : dsPhim) {
			comboPhim.addItem(ph);
		}
	}

	public void initSuatChieu(String maPhim) {
		ArrayList<SuatChieu> dsSuatChieu = SuatChieuDAO.getSuatChieuByMaPhim(maPhim);
		if (dsSuatChieu.size() > 0) {
			comboSuatChieu.removeAllItems();
			SuatChieu scTemp = new SuatChieu("--Chọn suất chiếu---");
			comboSuatChieu.addItem(scTemp);
			comboSuatChieu.setSelectedIndex(0);
			for (SuatChieu sc : dsSuatChieu) {
				comboSuatChieu.addItem(sc);
			}
		} else {
			comboSuatChieu.removeAllItems();
			SuatChieu scTemp = new SuatChieu("Không tìm thấy suất chiếu");
			comboSuatChieu.addItem(scTemp);
			comboSuatChieu.setSelectedIndex(0);
		}
	}

	public boolean checkTenKH(String tenKH) {
		return tenKH.matches("^[a-zA-Z ]+$");
	}

	public boolean checkEmail(String email) {
		return email.matches("^[a-zA-Z][a-zA-Z0-9]+@gmail\\.com$");
	}

	public boolean checkSDT(String sdt) {
		return sdt.matches("^(09|08|02)[0-9]{8}$");
	}

	public void initGhe(SuatChieu sc) {
		pnlDanhSachGhe.removeAll();
		ArrayList<Ve> dsVe = VeDAO.getVeByMaSuatChieu(sc.getMaSuatChieu());
		int slGhe = sc.getSlVe();
		String[] soGhe = { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J" };

		for (int i = 0; i < 100; i++) {
			if (i < slGhe) {
				JButton btnGhe = new JButton(soGhe[(i / 10)] + ((i % 10) + 1) + "");
				btnGhe.setFont(new Font("Arial", Font.BOLD, 20));
				Color colorGreen = new Color(30, 178, 74);
				btnGhe.setForeground(Color.white);
				boolean checkDaMua = false;
				for (Ve ve : dsVe) {
					if (ve.getGhe().equals(btnGhe.getText())) {
						checkDaMua = true;
						break;
					}
				}
				if (checkDaMua) {
					btnGhe.setBackground(new Color(171, 30, 30));
				} else {
					btnGhe.setBackground(new Color(30, 178, 74));
					btnGhe.setForeground(Color.white);
					btnGhe.addActionListener(new ActionListener() {
						@Override
						public void actionPerformed(ActionEvent e) {
							JButton btn = (JButton) e.getSource();
							Color currentColor = btn.getBackground();
							if (currentColor.equals(colorGreen)) {
								btn.setBackground(new Color(39, 10, 133));
								danhSachGheChon.addItem(btn.getText());
							} else {
								btn.setBackground(new Color(30, 178, 74));
								danhSachGheChon.removeItem(btn.getText());
							}
						}
					});
				}
				pnlDanhSachGhe.add(btnGhe);
			} else {
				JButton btnGhe = new JButton();
				btnGhe.setContentAreaFilled(false);
				btnGhe.setFocusPainted(false);
				btnGhe.setBorder(BorderFactory.createEmptyBorder());
				pnlDanhSachGhe.add(btnGhe);
			}

		}
		pnlDanhSachGhe.revalidate();
		pnlDanhSachGhe.repaint();
	}

	@Override
	public void stateChanged(ChangeEvent e) {
		Object o = e.getSource();

		if (o.equals(spinBap)) {
			int slBap = (int) spinBap.getValue();
			int slNuoc = (int) spinNuoc.getValue();
			int slGhe = danhSachGheChon.getItemCount() - 1;
			double tong = (slBap * GIA_BAP) + (slNuoc * GIA_NUOC) + (slGhe * GIA_VE);
			DecimalFormat df = new DecimalFormat("#,##0.0 VND");
			lbltongThanhToanValue.setText(df.format(tong));
		} else if (o.equals(spinNuoc)) {
			int slBap = (int) spinBap.getValue();
			int slNuoc = (int) spinNuoc.getValue();
			int slGhe = danhSachGheChon.getItemCount() - 1;
			double tong = (slBap * GIA_BAP) + (slNuoc * GIA_NUOC) + (slGhe * GIA_VE);
			DecimalFormat df = new DecimalFormat("#,##0.0 VND");
			lbltongThanhToanValue.setText(df.format(tong));
		}

	}

	@Override
	public void intervalAdded(ListDataEvent e) {
		Object o = e.getSource();
		if (o.equals(modelComboboxGhe)) {
			int slBap = (int) spinBap.getValue();
			int slNuoc = (int) spinNuoc.getValue();
			int slGhe = danhSachGheChon.getItemCount() - 1;
			double tong = (slBap * GIA_BAP) + (slNuoc * GIA_NUOC) + (slGhe * GIA_VE);
			DecimalFormat df = new DecimalFormat("#,##0.0 VND");
			lbltongThanhToanValue.setText(df.format(tong));
		}
	}

	@Override
	public void intervalRemoved(ListDataEvent e) {
		int slBap = (int) spinBap.getValue();
		int slNuoc = (int) spinNuoc.getValue();
		int slGhe = danhSachGheChon.getItemCount() - 1;
		double tong = (slBap * GIA_BAP) + (slNuoc * GIA_NUOC) + (slGhe * GIA_VE);
		DecimalFormat df = new DecimalFormat("#,##0.0 VND");
		lbltongThanhToanValue.setText(df.format(tong));
	}

	@Override
	public void contentsChanged(ListDataEvent e) {
		// TODO Auto-generated method stub

	}

	public void lamMoi() {
		comboPhim.setSelectedIndex(0);
		dateChoose.clear();
		comboSuatChieu.setSelectedIndex(0);
		txtTenKH.setText("");
		txtEmail.setText("");
		txtSDT.setText("");
		comboThanhToan.setSelectedIndex(0);
		spinBap.setValue(0);
		spinNuoc.setValue(0);
		txtTienNhan.setText("");
		imgLabel.setIcon(null);
		pnlDanhSachGhe.removeAll();
		danhSachGheChon.removeAllItems();
		danhSachGheChon.addItem("--Ghế--");
		danhSachGheChon.setSelectedIndex(0);
		pnlDanhSachGhe.revalidate();
		pnlDanhSachGhe.repaint();
	}

	public void actionComboSuatChieu() {
		SuatChieu sc = (SuatChieu) comboSuatChieu.getSelectedItem();
		if (sc != null && comboSuatChieu.getSelectedIndex() != 0) {
			initGhe(sc);
			txtPhongChieu.setText(sc.getPhongChieu().getMaPhongChieu());
			LocalDateTime ngayGio = LocalDateTime.of(sc.getNgayChieu(), sc.getGioChieu().toLocalTime());
			dateChoose.setDateTimeStrict(ngayGio);
		} else {
			txtPhongChieu.setText("");
			dateChoose.clear();
			pnlDanhSachGhe.removeAll();
			danhSachGheChon.removeAllItems();
			danhSachGheChon.addItem("--Ghế--");
			danhSachGheChon.setSelectedIndex(0);
			pnlDanhSachGhe.revalidate();
			pnlDanhSachGhe.repaint();
		}
	}

	public void actionComboPhim() {
		Phim phim = (Phim) comboPhim.getSelectedItem();
		if (comboPhim.getSelectedIndex() == 0) {
			initSuatChieu("");
			imgLabel.setIcon(null);
			pnlDanhSachGhe.removeAll();
			danhSachGheChon.removeAllItems();
			danhSachGheChon.addItem("--Ghế--");
			danhSachGheChon.setSelectedIndex(0);
			pnlDanhSachGhe.revalidate();
			pnlDanhSachGhe.repaint();
		} else {
			initSuatChieu(phim.getMaPhim());
			ImageIcon icon = new ImageIcon(phim.getImg());
			Image image = icon.getImage().getScaledInstance(imgLabel.getWidth(), imgLabel.getHeight(),
					Image.SCALE_SMOOTH);
			imgLabel.setIcon(new ImageIcon(image));
			pnlDanhSachGhe.removeAll();
			danhSachGheChon.removeAllItems();
			danhSachGheChon.addItem("--Ghế--");
			danhSachGheChon.setSelectedIndex(0);
			pnlDanhSachGhe.revalidate();
			pnlDanhSachGhe.repaint();
		}
	}

	public int thanhToan() {
		if (comboPhim.getSelectedIndex() == 0) {
			JOptionPane.showMessageDialog(this, "Vui lòng chọn phim !");
			comboPhim.requestFocus();
			return 0;
		}
		if (comboSuatChieu.getSelectedIndex() == 0) {
			JOptionPane.showMessageDialog(this, "Vui lòng chọn suất chiếu !");
			comboSuatChieu.requestFocus();
			return 0;
		}
		String tenKH = txtTenKH.getText().trim();
		if (tenKH.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Vui lòng nhập tên khách hàng !");
			txtTenKH.requestFocus();
			return 0;
		} else if (!checkTenKH(tenKH)) {
			JOptionPane.showMessageDialog(this, "Tên khách hàng không chứa chữ số hay kí tự đặc biệt !");
			txtTenKH.requestFocus();
			txtTenKH.selectAll();
			return 0;
		}

		String email = txtEmail.getText().trim();
		if (email.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Vui lòng nhập email !");
			txtEmail.requestFocus();
			return 0;
		} else if (!checkEmail(email)) {
			JOptionPane.showMessageDialog(this, "Vui lòng nhập email đúng: abc12@gmail.com");
			txtEmail.requestFocus();
			txtEmail.selectAll();
			return 0;
		}

		String sdt = txtSDT.getText().trim();
		if (sdt.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Vui lòng nhập số điện thoại !");
			txtSDT.requestFocus();
			return 0;
		} else if (!checkSDT(sdt)) {
			JOptionPane.showMessageDialog(this, "Vui lòng nhập sdt đúng ! Có 10 chữ số và bắt đầu bằng 09,08,02");
			txtSDT.requestFocus();
			txtSDT.selectAll();
			return 0;
		}

		if (comboThanhToan.getSelectedIndex() == 0) {
			JOptionPane.showMessageDialog(this, "Vui lòng chọn phương thức thanh toán !");
			comboThanhToan.requestFocus();
			return 0;
		}

		SuatChieu sc = (SuatChieu) comboSuatChieu.getSelectedItem();
		int slBap = (int) spinBap.getValue();
		int slNuoc = (int) spinNuoc.getValue();

		ArrayList<Ve> dsVe = VeDAO.getAll();
		int soLuongGhe = danhSachGheChon.getItemCount();

		if (soLuongGhe <= 1) {
			JOptionPane.showMessageDialog(this, "Vui lòng chọn ghế !");
			return 0;
		}

		ArrayList<HoaDon> dsHoaDon = HoaDonDAO.getAll();
		ArrayList<KhachHang> dsKhachHang = KhachHangDAO.getAll();

		KhachHang newKH = new KhachHang();
		newKH.setTenKH(tenKH);
		newKH.setEmail(email);
		newKH.setSDT(sdt);

		boolean khachHangMoi = true;
		for (KhachHang kh : dsKhachHang) {
			if (kh.getSDT().equalsIgnoreCase(newKH.getSDT()) || kh.getEmail().equalsIgnoreCase(newKH.getEmail())) {
				khachHangMoi = false;
				newKH.setMaKH(kh.getMaKH());
				break;
			}
		}

		if (khachHangMoi) {
			newKH.setMaKH("KH" + (dsKhachHang.size() + 1));
		}

		double tong = (slBap * GIA_BAP) + (slNuoc * GIA_NUOC) + ((soLuongGhe - 1) * GIA_VE);
		HoaDon newHoaDon = new HoaDon(("HD" + (dsHoaDon.size() + 1)), LocalDate.now(), newKH, tong, nvVE, slBap,
				slNuoc);

		String tienNhan = txtTienNhan.getText().trim();
		double tienNhanDouble = 0.0;
		if (tienNhan.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Vui lòng nhập tiền nhận !");
			txtTienNhan.requestFocus();
			txtTienNhan.selectAll();
			return 0;
		} else {
			try {
				tienNhanDouble = Double.parseDouble(tienNhan);
			} catch (Exception e) {
				JOptionPane.showConfirmDialog(this, "Vui lòng nhập tiền nhận là giá trị số !");
				txtTienNhan.requestFocus();
				txtTienNhan.selectAll();
				return 0;
			}
			if (tienNhanDouble < tong) {
				JOptionPane.showConfirmDialog(this, "Tiền nhận không đủ thanh toán !");
				txtTienNhan.requestFocus();
				txtTienNhan.selectAll();
				return 0;
			}
		}
		ArrayList<Ve> dsVeMoi = new ArrayList<Ve>();
		String maMoi = taoMaVeMoi();
		for (int i = 1; i < soLuongGhe; i++) {
			Ve ve = new Ve(maMoi, sc, danhSachGheChon.getItemAt(i), GIA_VE, LocalDate.now(), true, newHoaDon);
			maMoi = "Ve" + (Integer.parseInt(maMoi.split("Ve")[1]) + 1);
			dsVeMoi.add(ve);
		}
		if (khachHangMoi) {
			if (KhachHangDAO.themKhachHang(newKH)) {
				if (HoaDonDAO.themHoaDon(newHoaDon)) {
					lamMoi();
					themVe(dsVeMoi);
					new GuiHoaDon(newHoaDon, nvVE, dsVeMoi, newKH, tienNhanDouble);
					return 1;
				} else {
					return 2;
				}
			} else {
				JOptionPane.showMessageDialog(this, "Trùng mã của khách hàng !");
				txtSDT.requestFocus();
				txtSDT.selectAll();
				return 0;
			}
		} else {
			if (HoaDonDAO.themHoaDon(newHoaDon)) {
				lamMoi();
				themVe(dsVeMoi);
				new GuiHoaDon(newHoaDon, nvVE, dsVeMoi, newKH, tienNhanDouble);
				return 1;
			} else {
				return 2;
			}
		}
	}

	public void themVe(ArrayList<Ve> dsVe) {
		for (Ve ve : dsVe) {
			VeDAO.themVe(ve);
		}
	}

	private void addKeyboardShortcuts() {
		// Ctrl+P: Thanh toán
		KeyStroke keyStrokeAdd = KeyStroke.getKeyStroke(KeyEvent.VK_P, KeyEvent.CTRL_DOWN_MASK);
		btnThanhToan.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(keyStrokeAdd, "pay");
		btnThanhToan.getActionMap().put("pay", new AbstractAction() {
			@Override
			public void actionPerformed(ActionEvent e) {
				btnThanhToan.doClick();
			}
		});
		btnThanhToan.setToolTipText("Thanh toán (Ctrl+P)");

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

	public String taoMaVeMoi() {
		ArrayList<Ve> dsVe = VeDAO.getAll();
		dsVe.sort((a, b) -> Integer.compare(Integer.parseInt(a.getMaVe().split("Ve")[1]),
				Integer.parseInt(b.getMaVe().split("Ve")[1])));
		int maSoTruoc = 0;
		if (!dsVe.isEmpty()) {
			maSoTruoc = Integer.parseInt(dsVe.get(dsVe.size() - 1).getMaVe().split("Ve")[1]);
		}
		return "Ve" + (maSoTruoc + 1);
	}

}
