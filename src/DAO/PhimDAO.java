package DAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

import connectDBS.ConnectDBS;
import entity.Phim;

public class PhimDAO {
	public static ArrayList<Phim> getAll() throws SQLException {
		ArrayList<Phim> danhSachPhim = new ArrayList<>();
		String sql = "SELECT * FROM Phim";
		try (Connection conn = ConnectDBS.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql);
				ResultSet rs = stmt.executeQuery()) {
			while (rs.next()) {
				Phim phim = new Phim();
				phim.setMaPhim(rs.getString("maPhim"));
				phim.setTenPhim(rs.getString("tenPhim"));
				phim.setThoiLuong(rs.getString("thoiLuong"));
				phim.setTheLoai(rs.getString("theLoai"));
				phim.setDaoDien(rs.getString("daoDien"));
				phim.setNgayKhoiChieu(rs.getObject("ngayKhoiChieu", LocalDate.class));
				phim.setDienVien(rs.getString("dienVien"));
				phim.setImg(rs.getString("img"));
				danhSachPhim.add(phim);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return danhSachPhim;
	}

	public static Phim getByMaPhim(String maPhim) throws SQLException {
		String sql = "SELECT * FROM Phim WHERE maPhim = ?";
		try (Connection conn = ConnectDBS.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, maPhim);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					Phim phim = new Phim();
					phim.setMaPhim(rs.getString("maPhim"));
					phim.setTenPhim(rs.getString("tenPhim"));
					phim.setThoiLuong(rs.getString("thoiLuong"));
					phim.setTheLoai(rs.getString("theLoai"));
					phim.setDaoDien(rs.getString("daoDien"));
					phim.setNgayKhoiChieu(rs.getObject("ngayKhoiChieu", LocalDate.class));
					phim.setDienVien(rs.getString("dienVien"));
					phim.setImg(rs.getString("img"));
					return phim;
				}
			}
		}
		return null;
	}

	public static boolean add(Phim phim) throws SQLException {
		String sql = "INSERT INTO Phim (maPhim, tenPhim, thoiLuong, theLoai, daoDien, ngayKhoiChieu, dienVien, img) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
		try (Connection conn = ConnectDBS.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, phim.getMaPhim());
			stmt.setString(2, phim.getTenPhim());
			stmt.setString(3, phim.getThoiLuong());
			stmt.setString(4, phim.getTheLoai());
			stmt.setString(5, phim.getDaoDien());
			stmt.setDate(6, Date.valueOf(phim.getNgayKhoiChieu()));
			stmt.setString(7, phim.getDienVien());
			stmt.setString(8, phim.getImg());
			stmt.executeUpdate();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public static boolean update(Phim phim) throws SQLException {
		String sql = "UPDATE Phim SET tenPhim = ?, thoiLuong = ?, theLoai = ?, daoDien = ?, dienVien = ?, ngayKhoiChieu = ?, img = ? WHERE maPhim = ?";
		try (Connection conn = ConnectDBS.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, phim.getTenPhim());
			stmt.setString(2, phim.getThoiLuong());
			stmt.setString(3, phim.getTheLoai());
			stmt.setString(4, phim.getDaoDien());
			stmt.setString(5, phim.getDienVien());
			stmt.setDate(6, Date.valueOf(phim.getNgayKhoiChieu()));
			stmt.setString(7, phim.getImg());
			stmt.setString(8, phim.getMaPhim());
			stmt.executeUpdate();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public static boolean delete(String maPhim) throws SQLException {
		String sql = "DELETE FROM Phim WHERE maPhim = ?";
		try (Connection conn = ConnectDBS.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, maPhim);
			stmt.executeUpdate();
			return true;
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return false;
		}
	}
}