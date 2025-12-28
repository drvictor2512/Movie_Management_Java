package DAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import connectDBS.ConnectDBS;
import entity.HoaDon;
import entity.SuatChieu;
import entity.Ve;

public class VeDAO {
	public static ArrayList<Ve> getAll() {
		String sql = "Select * from Ve";
		ArrayList<Ve> dsVe = new ArrayList<Ve>();
		try {
			Connection con = ConnectDBS.getConnection();
			PreparedStatement stmt = con.prepareStatement(sql);

			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				Ve ve = new Ve();

				ve.setMaVe(rs.getString("maVe"));

				SuatChieu sc = new SuatChieu();
				sc.setMaSuatChieu(rs.getString("maSuatChieu"));
				ve.setSuatChieu(sc);

				ve.setGhe(rs.getString("ghe"));
				ve.setNgayDat(rs.getDate("ngayDat").toLocalDate());
				ve.setDaThanhToan(rs.getBoolean("daThanhToan"));

				HoaDon hd = new HoaDon();
				hd.setMaHD(rs.getString("maHoaDon"));
				ve.setHoaDon(hd);

				dsVe.add(ve);
			}

		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi lấy danh sách vé ! VE DAO");
		}
		return dsVe;
	}

	public static ArrayList<Ve> getVeByMaSuatChieu(String maSuatChieu) {
		String sql = "select * from Ve where maSuatChieu = ?";
		ArrayList<Ve> dsVe = new ArrayList<Ve>();
		PreparedStatement stmt = null;
		Connection con = null;
		ResultSet rs = null;
		try {
			con = ConnectDBS.getConnection();
			stmt = con.prepareStatement(sql);

			stmt.setString(1, maSuatChieu);

			rs = stmt.executeQuery();

			while (rs.next()) {
				Ve ve = new Ve();

				ve.setMaVe(rs.getString("maVe"));

				SuatChieu sc = new SuatChieu();
				sc.setMaSuatChieu(rs.getString("maSuatChieu"));
				ve.setSuatChieu(sc);

				ve.setGhe(rs.getString("ghe"));
				ve.setNgayDat(rs.getDate("ngayDat").toLocalDate());
				ve.setDaThanhToan(rs.getBoolean("daThanhToan"));
				HoaDon hd = new HoaDon();
				hd.setMaHD(rs.getString("maHoaDon"));
				ve.setHoaDon(hd);

				dsVe.add(ve);
			}
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi lấy vé bằng mã suất chiếu ! VE DAO");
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
				JOptionPane.showMessageDialog(null, "Lỗi khi đóng database khi lấy vé bằng mã suất chiếu ! VE DAO");
			}
		}
		return dsVe;
	}

	public static boolean themVe(Ve ve) {
		String sql = "insert into Ve values(?,?,?,?,?,?,?)";
		try {
			Connection con = ConnectDBS.getConnection();
			PreparedStatement stmt = con.prepareStatement(sql);

			stmt.setString(1, ve.getMaVe());
			stmt.setString(2, ve.getSuatChieu().getMaSuatChieu());
			stmt.setString(3, ve.getGhe());
			stmt.setDouble(4, ve.getGiaVe());
			stmt.setDate(5, Date.valueOf(ve.getNgayDat()));
			stmt.setBoolean(6, ve.isDaThanhToan());
			stmt.setString(7, ve.getHoaDon().getMaHD());

			return stmt.executeUpdate() > 0;
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi thêm vé vào database ! VE DAO");
		}
		return false;
	}
}
