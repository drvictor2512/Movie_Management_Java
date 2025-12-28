package GUI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.text.DecimalFormat;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import DAO.PhimDAO;
import DAO.SuatChieuDAO;
import entity.HoaDon;
import entity.KhachHang;
import entity.NhanVien;
import entity.Phim;
import entity.SuatChieu;
import entity.Ve;

public class GuiHoaDon extends JFrame {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private DefaultTableModel model;
	private JTable table;
	private final double GIA_BAP = 20000.0;
	private final double GIA_NUOC = 25000.0;
	private final double GIA_VE = 300000.0;

	public GuiHoaDon(HoaDon hd, NhanVien nv, ArrayList<Ve> dsVe, KhachHang kh, double tienNhan) {
		// Header and thong tin chung
		// Tieu de
		JPanel pnlTieuDe = new JPanel();
		JLabel lblTieuDe = new JLabel("THÔNG TIN THANH TOÁN");
		lblTieuDe.setForeground(Color.white);
		lblTieuDe.setFont(new Font("Arial", Font.BOLD, 32));
		pnlTieuDe.setPreferredSize(new Dimension(800, 50));
		pnlTieuDe.setBackground(new Color(116, 42, 54));
		pnlTieuDe.add(lblTieuDe);
		// Thong tin chung
		JPanel pnlThongTinChung = new JPanel();
		pnlThongTinChung.setPreferredSize(new Dimension(800, 140));

		JLabel lblThongTin1 = new JLabel("Khách hàng:");
		JLabel lblThongTin2 = new JLabel("SDT:");
		JLabel lblThongTin3 = new JLabel("Email:");
		JLabel lblThongTin4 = new JLabel("Mã hd:");
		JLabel lblThongTin5 = new JLabel("Nhân viên:");
		JLabel lblThongTin6 = new JLabel("Ngày:");

		lblThongTin1.setFont(new Font("Arial", Font.BOLD, 12));
		lblThongTin2.setFont(new Font("Arial", Font.BOLD, 12));
		lblThongTin3.setFont(new Font("Arial", Font.BOLD, 12));
		lblThongTin4.setFont(new Font("Arial", Font.BOLD, 12));
		lblThongTin5.setFont(new Font("Arial", Font.BOLD, 12));
		lblThongTin6.setFont(new Font("Arial", Font.BOLD, 12));

		JLabel lblThongTin1Value = new JLabel("");
		JLabel lblThongTin2Value = new JLabel("");
		JLabel lblThongTin3Value = new JLabel("");
		JLabel lblThongTin4Value = new JLabel("");
		JLabel lblThongTin5Value = new JLabel("");
		JLabel lblThongTin6Value = new JLabel("");

		lblThongTin1Value.setFont(new Font("Arial", Font.PLAIN, 12));
		lblThongTin2Value.setFont(new Font("Arial", Font.PLAIN, 12));
		lblThongTin3Value.setFont(new Font("Arial", Font.PLAIN, 12));
		lblThongTin4Value.setFont(new Font("Arial", Font.PLAIN, 12));
		lblThongTin5Value.setFont(new Font("Arial", Font.PLAIN, 12));
		lblThongTin6Value.setFont(new Font("Arial", Font.PLAIN, 12));

		pnlThongTinChung.setLayout(null);

		lblThongTin1.setBounds(35, 30, 100, 30);
		lblThongTin2.setBounds(35, 65, 100, 30);
		lblThongTin3.setBounds(35, 100, 100, 30);
		lblThongTin4.setBounds(435, 30, 100, 30);
		lblThongTin5.setBounds(435, 65, 100, 30);
		lblThongTin6.setBounds(435, 100, 100, 30);

		lblThongTin1Value.setBounds(135, 30, 230, 30);
		lblThongTin2Value.setBounds(135, 65, 230, 30);
		lblThongTin3Value.setBounds(135, 100, 230, 30);
		lblThongTin4Value.setBounds(535, 30, 230, 30);
		lblThongTin5Value.setBounds(535, 65, 230, 30);
		lblThongTin6Value.setBounds(635, 100, 230, 30);

		pnlThongTinChung.add(lblThongTin1);
		pnlThongTinChung.add(lblThongTin2);
		pnlThongTinChung.add(lblThongTin3);
		pnlThongTinChung.add(lblThongTin4);
		pnlThongTinChung.add(lblThongTin5);
		pnlThongTinChung.add(lblThongTin6);
		pnlThongTinChung.add(lblThongTin1Value);
		pnlThongTinChung.add(lblThongTin2Value);
		pnlThongTinChung.add(lblThongTin3Value);
		pnlThongTinChung.add(lblThongTin4Value);
		pnlThongTinChung.add(lblThongTin5Value);
		pnlThongTinChung.add(lblThongTin6Value);

		JPanel pnlTopALL = new JPanel();
		pnlTopALL.setLayout(new BoxLayout(pnlTopALL, BoxLayout.Y_AXIS));

		pnlTopALL.add(pnlTieuDe);
		pnlTopALL.add(pnlThongTinChung);
		// Bang cen ter
		String[] col = { "Loại", "Số lượng", "Đơn giá", "Tổng thành tiền" };

		model = new DefaultTableModel(col, 0);
		table = new JTable(model);
		JScrollPane scroll = new JScrollPane(table);
		JTableHeader tblHeader = table.getTableHeader();
		tblHeader.setFont(new Font("Segoe UI", Font.BOLD, 15));
		tblHeader.setBackground(new Color(100, 60, 60));
		tblHeader.setForeground(Color.WHITE);
		// Footer
		JPanel pnlFooter = new JPanel();
		pnlFooter.setLayout(null);

		JLabel lblFooter1 = new JLabel("Tổng tiền:");
		JLabel lblFooter2 = new JLabel("Tiền nhận:");
		JLabel lblFooter3 = new JLabel("Tiền thối lại:");

		JLabel lblFooter1Value = new JLabel("VND");
		JLabel lblFooter2Value = new JLabel("VND");
		JLabel lblFooter3Value = new JLabel("VND");

		lblFooter1.setBounds(35, 5, 110, 30);
		lblFooter2.setBounds(35, 40, 110, 30);
		lblFooter3.setBounds(35, 75, 110, 30);

		lblFooter1Value.setBounds(130, 5, 630, 30);
		lblFooter2Value.setBounds(130, 40, 630, 30);
		lblFooter3Value.setBounds(130, 75, 630, 30);

		lblFooter1.setFont(new Font("Arial", Font.BOLD, 12));
		lblFooter2.setFont(new Font("Arial", Font.BOLD, 12));
		lblFooter3.setFont(new Font("Arial", Font.BOLD, 12));

		lblFooter1Value.setFont(new Font("Arial", Font.BOLD, 24));
		lblFooter2Value.setFont(new Font("Arial", Font.BOLD, 24));
		lblFooter3Value.setFont(new Font("Arial", Font.BOLD, 24));

		lblFooter1Value.setForeground(Color.red);
		lblFooter2Value.setForeground(Color.red);
		lblFooter3Value.setForeground(Color.red);

		lblFooter1Value.setHorizontalAlignment(SwingConstants.RIGHT);
		lblFooter2Value.setHorizontalAlignment(SwingConstants.RIGHT);
		lblFooter3Value.setHorizontalAlignment(SwingConstants.RIGHT);

		pnlFooter.setPreferredSize(new Dimension(800, 120));
		pnlFooter.add(lblFooter1);
		pnlFooter.add(lblFooter2);
		pnlFooter.add(lblFooter3);
		pnlFooter.add(lblFooter1Value);
		pnlFooter.add(lblFooter2Value);
		pnlFooter.add(lblFooter3Value);
		// Dieu chinh thong tin
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		lblThongTin1Value.setText(kh.getTenKH());
		lblThongTin2Value.setText(kh.getSDT());
		lblThongTin3Value.setText(kh.getEmail());
		lblThongTin4Value.setText(hd.getMaHD());
		lblThongTin5Value.setText(nv.getTenNhanVien());
		lblThongTin6Value.setText(dtf.format(hd.getNgayLapHoaDon()));

		initVe(dsVe);
		addRowNuocBap(hd);

		DecimalFormat df = new DecimalFormat("#,##0.0 VND");
		double tienThoi = tienNhan - hd.getTongTien();
		lblFooter1Value.setText(df.format(hd.getTongTien()));
		lblFooter2Value.setText(df.format(tienNhan));
		lblFooter3Value.setText(df.format(tienThoi));

		// Add vao jfram
		add(pnlTopALL, BorderLayout.NORTH);
		add(scroll, BorderLayout.CENTER);
		add(pnlFooter, BorderLayout.SOUTH);
		setTitle("THÔNG TIN THANH TOÁN");
		setSize(800, 600);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setVisible(true);
	}

	public void initVe(ArrayList<Ve> dsVe) {
		for (Ve ve : dsVe) {
			addRowVe(ve);
		}
	}

	public void addRowVe(Ve ve) {
		SuatChieu sc = SuatChieuDAO.getSuatChieuByMa(ve.getSuatChieu().getMaSuatChieu());
		Phim phim = new Phim();
		try {
			phim = PhimDAO.getByMaPhim(sc.getPhim().getMaPhim());
		} catch (Exception e) {
			e.printStackTrace();
		}
		Object[] o = { "Ve: " + phim.getTenPhim() + " | Ghế: " + ve.getGhe(), 1, GIA_VE, GIA_VE + " VND" };
		model.addRow(o);
	}

	public void addRowNuocBap(HoaDon hd) {
		int slBap = hd.getSlBap();
		int slNuoc = hd.getSlNuoc();

		Object[] o1 = { "Bắp", slBap, slBap * GIA_BAP, slBap * GIA_BAP + " VND" };
		model.addRow(o1);
		Object[] o2 = { "Nước", slNuoc, slNuoc * GIA_NUOC, slNuoc * GIA_NUOC + " VND" };
		model.addRow(o2);
	}

}
