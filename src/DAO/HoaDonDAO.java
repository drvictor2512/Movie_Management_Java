package DAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import connectDBS.ConnectDBS;
import control.NhanVienBanVe;
import entity.HoaDon;
import entity.KhachHang;

public class HoaDonDAO {
	public static ArrayList<HoaDon> getAll() {
		String sql = "select * from HoaDon";
		ArrayList<HoaDon> dsHoaDon = new ArrayList<HoaDon>();
		try {
			Connection con = ConnectDBS.getConnection();
			Statement stmt = con.createStatement();

			ResultSet rs = stmt.executeQuery(sql);

			while (rs.next()) {
				HoaDon hd = new HoaDon();

				hd.setMaHD(rs.getString("maHoaDon"));

				KhachHang kh = new KhachHang();
				kh.setMaKH(rs.getString("maKhachHang"));
				hd.setKhachhang(kh);

				hd.setSlBap(rs.getInt("slBap"));
				hd.setSlNuoc(rs.getInt("slNuoc"));

				hd.setTongTien(rs.getDouble("tongTien"));
				hd.setNgayLapHoaDon(rs.getDate("ngayLap").toLocalDate());

				NhanVienBanVe nvVe = new NhanVienBanVe();
				nvVe.setMaNhanVien(rs.getString("maNhanVien"));
				hd.setNhanvienbanve(nvVe);

				dsHoaDon.add(hd);
			}

		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi lấy danh sách hóa đơn ! HOA DON DAO");
		}
		return dsHoaDon;
	}

	public static boolean themHoaDon(HoaDon hd) {
		String sql = "insert into HoaDon values(?,?,?,?,?,?,?)";
		PreparedStatement stmt = null;
		Connection con = null;
		try {
			con = ConnectDBS.getConnection();
			stmt = con.prepareStatement(sql);

			stmt.setString(1, hd.getMaHD());
			stmt.setString(2, hd.getKhachhang().getMaKH());
			stmt.setDouble(3, hd.getTongTien());
			stmt.setDate(4, Date.valueOf(hd.getNgayLapHoaDon()));
			stmt.setString(5, hd.getNhanvienbanve().getMaNhanVien());
			stmt.setInt(6, hd.getSlBap());
			stmt.setInt(7, hd.getSlNuoc());

			return stmt.executeUpdate() > 0;
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi thêm hóa đơn! HOA DON DAO");
		} finally {
			try {
				if (stmt != null && !stmt.isClosed()) {
					stmt.close();
				}
				if (con != null && !con.isClosed()) {
					con.close();
				}
			} catch (SQLException e2) {
				e2.printStackTrace();
				JOptionPane.showMessageDialog(null, "Lỗi khi đóng DATABASE tại add hao don ! HOA DON DAO");
			}
		}
		return false;
	}

	public static ArrayList<Object[]> thongKeNgay(LocalDate ngayBatDau, LocalDate ngayKetThuc) {
		String sql = "Select ngayLap, sum(tongTien) as DoanhThu from HoaDon where ngayLap between ? and ? group by ngayLap";
		PreparedStatement stmt = null;
		Connection con = null;
		ResultSet rs = null;
		ArrayList<Object[]> dsRow = new ArrayList<Object[]>();
		try {
			con = ConnectDBS.getConnection();
			stmt = con.prepareStatement(sql);

			stmt.setDate(1, Date.valueOf(ngayBatDau));
			stmt.setDate(2, Date.valueOf(ngayKetThuc));

			rs = stmt.executeQuery();

			while (rs.next()) {
				Object[] o = { rs.getDate("ngayLap").toLocalDate(), rs.getDouble("DoanhThu") };

				dsRow.add(o);
			}
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi thống kê ngày ! HOA DON DAO");
		}
		return dsRow;
	}

	public static ArrayList<Object[]> thongKeThang(LocalDate ngayBatDau, LocalDate ngayKetThuc) {
		String sql = "Select ngayLap, sum(tongTien) as DoanhThu from HoaDon where month(ngayLap) between ? and ? group by ngayLap";
		PreparedStatement stmt = null;
		Connection con = null;
		ResultSet rs = null;
		ArrayList<Object[]> dsRow = new ArrayList<Object[]>();
		try {
			con = ConnectDBS.getConnection();
			stmt = con.prepareStatement(sql);

			stmt.setInt(1, ngayBatDau.getMonthValue());
			stmt.setInt(2, ngayKetThuc.getMonthValue());

			rs = stmt.executeQuery();

			while (rs.next()) {
				Object[] o = { rs.getDate("ngayLap").toLocalDate(), rs.getDouble("DoanhThu") };

				dsRow.add(o);
			}
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi thống kê tháng ! HOA DON DAO");
		}
		return dsRow;
	}

	public static ArrayList<Object[]> thongKeNam(LocalDate ngayBatDau, LocalDate ngayKetThuc) {
		String sql = "Select ngayLap, sum(tongTien) as DoanhThu from HoaDon where year(ngayLap) between ? and ? group by ngayLap";
		PreparedStatement stmt = null;
		Connection con = null;
		ResultSet rs = null;
		ArrayList<Object[]> dsRow = new ArrayList<Object[]>();
		try {
			con = ConnectDBS.getConnection();
			stmt = con.prepareStatement(sql);

			stmt.setInt(1, ngayBatDau.getYear());
			stmt.setInt(2, ngayKetThuc.getYear());

			rs = stmt.executeQuery();

			while (rs.next()) {
				Object[] o = { rs.getDate("ngayLap").toLocalDate(), rs.getDouble("DoanhThu") };

				dsRow.add(o);
			}
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi thống kê năm ! HOA DON DAO");
		}
		return dsRow;
	}
}
