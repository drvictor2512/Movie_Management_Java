package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import connectDBS.ConnectDBS;
import entity.KhachHang;

public class KhachHangDAO {
	public static ArrayList<KhachHang> getAll() {
		String sql = "select * from KhachHang";
		Statement stmt = null;
		Connection con = null;
		ResultSet rs = null;
		ArrayList<KhachHang> dsKH = new ArrayList<KhachHang>();
		try {
			con = ConnectDBS.getConnection();
			stmt = con.createStatement();

			rs = stmt.executeQuery(sql);

			while (rs.next()) {
				KhachHang kh = new KhachHang();

				kh.setMaKH(rs.getString("maKhachHang"));
				kh.setTenKH(rs.getString("tenKhachHang"));
				kh.setEmail(rs.getString("email"));
				kh.setSDT(rs.getString("sdt"));

				dsKH.add(kh);
			}
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi lấy danh sách khách hàng ! KHACH HANG DAO");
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
				JOptionPane.showMessageDialog(null,
						"Lỗi khi đóng database khi lấy danh sách khách hàng ! KHACH HANG DAO");
			}
		}
		return dsKH;
	}

	public static boolean themKhachHang(KhachHang kh) {
		String sql = "Insert into KhachHang values(?,?,?,?)";
		PreparedStatement stmt = null;
		Connection con = null;
		try {
			con = ConnectDBS.getConnection();
			stmt = con.prepareStatement(sql);

			stmt.setString(1, kh.getMaKH());
			stmt.setString(2, kh.getTenKH());
			stmt.setString(3, kh.getEmail());
			stmt.setString(4, kh.getSDT());

			return stmt.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi thêm khách hàng ! KHACH HANG DAO");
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
				JOptionPane.showMessageDialog(null, "Lỗi khi đóng database khi thêm khách hàng ! KHACH HANG DAO");
			}
		}
		return false;
	}
}
