package DAO;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import connectDBS.ConnectDBS;
import control.NhanVienBanVe;
import control.NhanVienQuanLy;
import entity.NhanVien;

public class NhanVienDAO {

	public static ArrayList<NhanVien> getAll() {
		String sql = "select * from NhanVien";
		Statement stmt = null;
		Connection con = null;
		ResultSet rs = null;
		ArrayList<NhanVien> dsNhanVien = new ArrayList<NhanVien>();
		try {
			con = ConnectDBS.getConnection();
			stmt = con.createStatement();

			rs = stmt.executeQuery(sql);

			while (rs.next()) {

				String ma = rs.getString("maNhanVien");
				String ten = rs.getString("tenNhanVien");
				String taiKhoan = rs.getString("taiKhoan");
				String matKhau = rs.getString("matKhau");
				String phanQuyen = rs.getString("phanQuyen");
				String email = rs.getString("email");
				String sdt = rs.getString("sdt");

				if (phanQuyen.equalsIgnoreCase("NhanVienBanVe")) {
					NhanVien nv = new NhanVienBanVe(ma, ten, sdt, email, taiKhoan, matKhau, phanQuyen);
					dsNhanVien.add(nv);
				} else {
					NhanVien nv = new NhanVienQuanLy(ma, ten, sdt, email, taiKhoan, matKhau, phanQuyen);
					dsNhanVien.add(nv);
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi lấy danh sách nhân viên ! NHAN VIEN DAO");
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
						"Lỗi khi đóng database khi lấy danh sách nhân viên ! NHAN VIEN DAO");
			}
		}
		return dsNhanVien;
	}

	public static int getTongNhanVien() {
		String sql = "Select count(*) as TongNhanVien from NhanVien";
		int tongNV = 0;
		Statement stmt = null;
		Connection con = null;
		ResultSet rs = null;
		try {
			con = ConnectDBS.getConnection();
			stmt = con.createStatement();
			rs = stmt.executeQuery(sql);

			if (rs.next()) {
				tongNV = rs.getInt("TongNhanVien");
			}
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi lấy tổng số lượng nhân viên ! NHAN VIEN DAO");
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
						"Lỗi khi đóng database khi lấy tổng số lượng nhân viên ! NHAN VIEN DAO");
			}
		}
		return tongNV;
	}
}
