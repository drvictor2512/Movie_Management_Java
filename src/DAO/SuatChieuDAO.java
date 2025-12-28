package DAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import connectDBS.ConnectDBS;
import entity.Phim;
import entity.PhongChieu;
import entity.SuatChieu;

public class SuatChieuDAO {

	public static ArrayList<SuatChieu> getAll() throws SQLException {
		ArrayList<SuatChieu> danhSachSuatChieu = new ArrayList<>();
		String sql = "SELECT * FROM SuatChieu";
		try (Connection conn = ConnectDBS.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql);
				ResultSet rs = stmt.executeQuery()) {
			while (rs.next()) {
				SuatChieu suatChieu = new SuatChieu();
				suatChieu.setMaSuatChieu(rs.getString("maSuatChieu"));
				Phim phim = PhimDAO.getByMaPhim(rs.getString("maPhim"));
				suatChieu.setPhim(phim);
				suatChieu.setDinhDang(rs.getString("dinhDang"));
				PhongChieu phongChieu = PhongChieuDAO.getByMaPhongChieu(rs.getString("maPhongChieu"));
				suatChieu.setPhongChieu(phongChieu);
				suatChieu.setNgayChieu(rs.getDate("ngayChieu").toLocalDate());
				suatChieu.setGioChieu(rs.getTimestamp("gioChieu").toLocalDateTime());
				suatChieu.setSlVe(rs.getInt("SlVe"));
				danhSachSuatChieu.add(suatChieu);
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Lỗi khi lấy danh sách suất chiếu ! SUAT CHIEU DAO");
		}
		return danhSachSuatChieu;
	}

	public static ArrayList<SuatChieu> getSuatChieuByMaPhim(String maPhim) {
		String sql = "Select * from SuatChieu where maPhim = ?";
		ArrayList<SuatChieu> dsSuatChieu = new ArrayList<SuatChieu>();
		try {
			Connection con = ConnectDBS.getConnection();
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, maPhim);

			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				SuatChieu sc = new SuatChieu();
				sc.setMaSuatChieu(rs.getString("maSuatChieu"));

				Phim ph = new Phim();
				ph.setMaPhim(maPhim);
				
//				ph.setMaPhim(rs.getString("maPhim"));;
				sc.setPhim(ph);

				sc.setDinhDang(rs.getString("dinhDang"));

				PhongChieu pc = new PhongChieu();
				pc.setMaPhongChieu(rs.getString("maPhongChieu"));
				sc.setPhongChieu(pc);

				sc.setNgayChieu(rs.getDate("ngayChieu").toLocalDate());
				sc.setGioChieu(rs.getTimestamp("gioChieu").toLocalDateTime());
				sc.setSlVe(rs.getInt("SlVe"));

				dsSuatChieu.add(sc);
			}
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi lấy danh sách suất chiếu bằng mã phim ! SUAT CHIEU DAO");
		}
		return dsSuatChieu;
	}

	public static SuatChieu getSuatChieuByMa(String maSuatChieu) {
		String sql = "Select * from SuatChieu where maSuatChieu = ?";
		PreparedStatement stmt = null;
		Connection con = null;
		ResultSet rs = null;
		try {
			con = ConnectDBS.getConnection();
			stmt = con.prepareStatement(sql);
			stmt.setString(1, maSuatChieu);
			rs = stmt.executeQuery();
			if (rs.next()) {
				SuatChieu sc = new SuatChieu();
				sc.setMaSuatChieu(rs.getString("maSuatChieu"));

				Phim phim = new Phim();
				phim.setMaPhim(rs.getString("maPhim"));
				sc.setPhim(phim);
				sc.setDinhDang(rs.getString("dinhDang"));

				PhongChieu pc = new PhongChieu();
				pc.setMaPhongChieu(rs.getString("maPhongChieu"));
				sc.setPhongChieu(pc);
				sc.setNgayChieu(rs.getDate("ngayChieu").toLocalDate());
				sc.setGioChieu(rs.getTimestamp("gioChieu").toLocalDateTime());
				sc.setSlVe(rs.getInt("SlVe"));

				return sc;
			}
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi lấy suất chiếu bằng mã suất chiếu !");
		}
		return null;
	}

	public static boolean add(SuatChieu suatChieu) throws SQLException {
		String sql = "INSERT INTO SuatChieu (maSuatChieu, maPhim, dinhDang, maPhongChieu, ngayChieu, gioChieu, SlVe) VALUES (?, ?, ?, ?, ?, ?, ?)";
		// CHECK MA
		ArrayList<SuatChieu> dsSC = SuatChieuDAO.getAll();
		for (SuatChieu sc : dsSC) {
			if (sc.getMaSuatChieu().equalsIgnoreCase(suatChieu.getMaSuatChieu())) {
				JOptionPane.showMessageDialog(null, "Trùng mã suất chiếu khi thêm ! SUAT CHIEU DAO");
				return false;
			}
		}
		try (Connection conn = ConnectDBS.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, suatChieu.getMaSuatChieu());
			stmt.setString(2, suatChieu.getPhim().getMaPhim());
			stmt.setString(3, suatChieu.getDinhDang());
			stmt.setString(4, suatChieu.getPhongChieu().getMaPhongChieu());
			stmt.setDate(5, Date.valueOf(suatChieu.getNgayChieu()));
			stmt.setTime(6, Time.valueOf(suatChieu.getGioChieu().toLocalTime()));
			stmt.setInt(7, suatChieu.getSlVe());
			stmt.executeUpdate();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SQLException("Lỗi khi thêm suất chiếu: SUAT CHIEU DAO" + e.getMessage(), e);
		}
	}

	public static boolean update(SuatChieu suatChieu) throws SQLException {
		String sql = "UPDATE SuatChieu SET maPhim = ?, dinhDang = ?, maPhongChieu = ?, ngayChieu = ?, gioChieu = ?, SlVe = ? WHERE maSuatChieu = ?";
		try (Connection conn = ConnectDBS.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, suatChieu.getPhim().getMaPhim());
			stmt.setString(2, suatChieu.getDinhDang());
			stmt.setString(3, suatChieu.getPhongChieu().getMaPhongChieu());
			stmt.setDate(4, Date.valueOf(suatChieu.getNgayChieu()));
			stmt.setTime(5, Time.valueOf(suatChieu.getGioChieu().toLocalTime()));
			stmt.setInt(6, suatChieu.getSlVe());
			stmt.setString(7, suatChieu.getMaSuatChieu());

			return stmt.executeUpdate() > 0;
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi update suất chiếu ! SUAT CHIEU DAO");
			return false;
		}
	}

	// CHINH LAI
	public static void delete(String maSuatChieu) throws SQLException {
		String sql = "DELETE FROM SuatChieu WHERE maSuatChieu = ?";
		try (Connection conn = ConnectDBS.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, maSuatChieu);
			stmt.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi xóa suất chiếu ! SUAT CHIEU DAO");
		}
	}

	public static ArrayList<SuatChieu> getByMaPhongChieu(String maPhongChieu) {
		String sql = "Select * from SuatChieu where maPhongChieu = ?";
		PreparedStatement stmt = null;
		Connection con = null;
		ResultSet rs = null;
		ArrayList<SuatChieu> dsSuatChieu = new ArrayList<SuatChieu>();
		try {
			con = ConnectDBS.getConnection();
			stmt = con.prepareStatement(sql);

			stmt.setString(1, maPhongChieu);

			rs = stmt.executeQuery();

			while (rs.next()) {
				SuatChieu sc = new SuatChieu();
				sc.setMaSuatChieu(rs.getString("maSuatChieu"));

				Phim phim = new Phim();
				phim.setMaPhim(rs.getString("maPhim"));
				sc.setPhim(phim);
				sc.setDinhDang(rs.getString("dinhDang"));

				PhongChieu pc = new PhongChieu();
				pc.setMaPhongChieu(rs.getString("maPhongChieu"));
				sc.setPhongChieu(pc);

				sc.setNgayChieu(rs.getDate("ngayChieu").toLocalDate());
				sc.setGioChieu(rs.getTimestamp("gioChieu").toLocalDateTime());
				sc.setSlVe(rs.getInt("SlVe"));

				dsSuatChieu.add(sc);

			}

		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null,
					"Lỗi không thể lấy danh sách suất chiếu bay mã phòng chiếu ! SUAT CHIEU DAO");
		} finally {
			try {
				if (rs != null && !rs.isClosed()) {
					rs.close();
				}
				if (stmt != null && !stmt.isClosed()) {
					stmt.close();
				}
				if (con != null && !con.isClosed()) {
					con.close();
				}
			} catch (SQLException e2) {
				e2.printStackTrace();
			}
		}
		return dsSuatChieu;
	}

}
