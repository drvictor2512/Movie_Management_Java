package GUI;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;
import javax.swing.Timer;

import control.NhanVienBanVe;
import control.NhanVienQuanLy;
import entity.NhanVien;

public class TaiDuLieu extends JFrame {

	private JProgressBar progressBar;
	private Timer timer;
	private int progressValue = 0;
	private JLabel lblGif;
	private JLabel lblText;
	private JLabel lblTextPercent;

	private NhanVien nhanVien;
	private int capBac;

	public TaiDuLieu(int capBac, NhanVien nv) {
		nhanVien = nv;
		this.capBac = capBac;
		//
		setTitle("LOADING...");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(680, 470);
		setLocationRelativeTo(null);
		setResizable(false);

		// Tạo layeredPane
		JLayeredPane layeredPane = new JLayeredPane();
		layeredPane.setBounds(0, 0, 680, 450);
		layeredPane.setLayout(null);

		// Tạo JLabel chứa GIF
		ImageIcon imageIcon = new ImageIcon("src\\dangnhap\\img\\background4.gif");
		lblGif = new JLabel(imageIcon);
		lblGif.setBounds(0, 0, 680, 450);
		layeredPane.add(lblGif, Integer.valueOf(0));
		// TEXT
		lblText = new JLabel("Loading");
		lblText.setForeground(Color.white);
		lblText.setFont(new Font("SansSerif", Font.BOLD, 40));
		lblText.setBounds(0, 200, 680, 60);
		lblText.setOpaque(false);
		lblText.setHorizontalAlignment(SwingConstants.CENTER);
		layeredPane.add(lblText, Integer.valueOf(1));

		lblTextPercent = new JLabel("0%");
		lblTextPercent.setForeground(Color.white);
		lblTextPercent.setFont(new Font("Arial", Font.BOLD, 10));
		lblTextPercent.setBounds(0, 255, 680, 20);
		lblTextPercent.setOpaque(false);
		lblTextPercent.setHorizontalAlignment(SwingConstants.CENTER);
		layeredPane.add(lblTextPercent, Integer.valueOf(1));

		// Tạo ProgressBar
		progressBar = new JProgressBar(0, 100);
		progressBar.setStringPainted(false);
		progressBar.setBounds(5, 420, 655, 10);
		progressBar.setOpaque(true);
		progressBar.setBackground(new Color(11, 11, 1));
		progressBar.setForeground(Color.white);

		layeredPane.add(progressBar, Integer.valueOf(1));
		add(layeredPane);
		revalidate();
		repaint();

		xuLy();
		setVisible(true);
	}

	private void xuLy() {
		timer = new Timer(40, new ActionListener() {
			private NhanVien nv;

			@Override
			public void actionPerformed(ActionEvent e) {
				progressValue++;
				lblTextPercent.setText(progressValue + "%");
				if (progressValue > 100) {
					timer.stop();
					try {
						Thread.sleep(100);
						dispose();
						if (capBac == 2) {
							new GuiNhanVienVe((NhanVienBanVe) nhanVien);
						} else {
							new QuanLyGUI((NhanVienQuanLy) nhanVien);
						}
					} catch (InterruptedException e1) {
						e1.printStackTrace();
					}
				}
				progressBar.setValue(progressValue);
				if (progressValue == 10) {
					lblText.setText("Connecting to database...");
				} else if (progressValue == 20) {
					lblText.setText("Initializing components...");
				} else if (progressValue == 30) {
					lblText.setText("Preparing interface...");
				} else if (progressValue == 40) {
					lblText.setText("Loading data...");
				} else if (progressValue == 80) {
					lblText.setText("Finalizing process...");
				} else if (progressValue == 100) {
					lblText.setText("Done!");
				}
			}
		});
		timer.start();
	}

}
