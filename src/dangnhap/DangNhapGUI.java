package dangnhap;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import DAO.NhanVienDAO;
import GUI.TaiDuLieu;
import entity.NhanVien;

public class DangNhapGUI extends JFrame {
	private static final long serialVersionUID = 1L;
	private JTextField txtTaiKhoan;
	private JPasswordField txtMatKhau;

	public DangNhapGUI() {

		// Tieu de dang nhap

		JPanel pnlTieuDe = new JPanel();
		JLabel lblTieuDe = new JLabel("ĐĂNG NHẬP");

		lblTieuDe.setFont(new Font("Arial", Font.BOLD, 30));
		lblTieuDe.setForeground(Color.white);

		pnlTieuDe.add(lblTieuDe);
		pnlTieuDe.setBackground(null);

		pnlTieuDe.setBounds(200, 80, 190, 40);

		// Tai khoan
		JLabel lblTaiKhoan = new JLabel("Tài khoản");
		lblTaiKhoan.setFont(new Font("Arial", Font.BOLD, 20));
		lblTaiKhoan.setForeground(Color.white);

		JLabel lblTaiKhoanText = new JLabel("*");
		lblTaiKhoanText.setFont(new Font("Arial", Font.BOLD, 20));
		lblTaiKhoanText.setForeground(Color.red);

		lblTaiKhoan.setBounds(130, 210, 100, 30);
		lblTaiKhoanText.setBounds(235, 210, 250, 30);

		JLabel lblImgTaiKhoan = new JLabel();
		lblImgTaiKhoan.setIcon(new ImageIcon("src\\dangnhap\\img\\userDangNhap.png"));
		lblImgTaiKhoan.setBounds(76, 235, 50, 50);

		txtTaiKhoan = new JTextField();
		txtTaiKhoan.setBounds(128, 235, 350, 50);

		// MAT KHAU

		JLabel lblMatKhau = new JLabel("Mật khẩu");
		lblMatKhau.setFont(new Font("Arial", Font.BOLD, 20));
		lblMatKhau.setForeground(Color.white);

		JLabel lblMatKhauText = new JLabel("*");
		lblMatKhauText.setFont(new Font("Arial", Font.BOLD, 20));
		lblMatKhauText.setForeground(Color.red);

		lblMatKhau.setBounds(130, 300, 100, 30);
		lblMatKhauText.setBounds(235, 300, 250, 30);

		JLabel lblImgMatKhau = new JLabel();
		lblImgMatKhau.setIcon(new ImageIcon("src\\dangnhap\\img\\matKhauDangNhap.png"));
		lblImgMatKhau.setBounds(70, 325, 60, 60);

		txtMatKhau = new JPasswordField();
		txtMatKhau.setBounds(0, 0, 350, 50);
		txtMatKhau.setEchoChar('*');
		//
		txtTaiKhoan.setFont(new Font("Arial", Font.PLAIN, 20));
		txtMatKhau.setFont(new Font("Arial", Font.PLAIN, 20));
		//
		// CON MAT MAT KHAU
		JButton btnHideAndView = new JButton();
		btnHideAndView.setIcon(new ImageIcon("src\\imgGUI\\hide.png"));
		btnHideAndView.setBounds(310, 10, 30, 30);

		btnHideAndView.setContentAreaFilled(false);
		btnHideAndView.setFocusPainted(false);
		btnHideAndView.setBorder(BorderFactory.createEmptyBorder());

		btnHideAndView.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				if (btnHideAndView.getIcon().toString().equalsIgnoreCase("src\\imgGUI\\hide.png")) {
					btnHideAndView.setIcon(new ImageIcon("src\\imgGUI\\view.png"));
					txtMatKhau.setEchoChar((char) 0);
				} else {
					btnHideAndView.setIcon(new ImageIcon("src\\imgGUI\\hide.png"));
					txtMatKhau.setEchoChar('*');
				}
			}
		});

		JLayeredPane layerPane = new JLayeredPane();
		layerPane.setLayout(null);
		layerPane.setBounds(128, 325, 350, 50);

		layerPane.add(txtMatKhau, Integer.valueOf(0));
		layerPane.add(btnHideAndView, Integer.valueOf(1));

		// BUTTON DANG NHAP
		JButton btnDangNhap = new JButton("ĐĂNG NHẬP");
		btnDangNhap.setFont(new Font("Arial", Font.BOLD, 24));
		btnDangNhap.setForeground(Color.WHITE);
		btnDangNhap.setBackground(new Color(59, 130, 246));
		btnDangNhap.setBounds(128, 400, 350, 50);

		//

		btnDangNhap.addActionListener(e -> {
			String username = txtTaiKhoan.getText();
			String password = new String(txtMatKhau.getPassword());
			ArrayList<NhanVien> dsNhanVien = NhanVienDAO.getAll();

			for (NhanVien nv : dsNhanVien) {
				if (nv.getTaiKhoan().equalsIgnoreCase(username) && nv.getMatKhau().equalsIgnoreCase(password)) {
					dispose();
					if (nv.getPhanQuyen().equalsIgnoreCase("QuanLy")) {
						new TaiDuLieu(1, nv);
					} else {
						new TaiDuLieu(2, nv);
					}
					return;
				}
			}
			JOptionPane.showMessageDialog(this, "Sai tài khoản hoặc mật khẩu", "Lỗi đăng nhập",
					JOptionPane.ERROR_MESSAGE);
		});
		// LÀM MÀU BELIKE
		btnDangNhap.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnDangNhap.setBackground(Color.decode("#83B4FF"));
				btnDangNhap.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnDangNhap.setBackground(new Color(59, 130, 246));
				btnDangNhap.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
			}
		});
		btnDangNhap.setFocusPainted(false);
		// TUY CHINH JFRAME

		setLayout(null);
		this.getContentPane().setBackground(Color.decode("#03346E"));

		// THEM VAO JFRAMe
		add(pnlTieuDe);
		add(lblTaiKhoan);
		add(lblTaiKhoanText);
		add(lblImgTaiKhoan);
		add(txtTaiKhoan);
		add(lblMatKhau);
		add(lblMatKhauText);
		add(lblImgMatKhau);
		add(layerPane);
		add(btnDangNhap);
		//
		setTitle("ĐĂNG NHẬP");
		setSize(600, 530);
		setLocationRelativeTo(null);
		setVisible(true);
	}

	public static void main(String[] args) {
		new DangNhapGUI();
	}
}
