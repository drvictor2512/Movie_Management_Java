package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import connectDBS.ConnectDBS;
import entity.PhongChieu;
import entity.SuatChieu;

public class PhongChieuDAO {
	public static ArrayList<PhongChieu> getAll() throws SQLException {
		ArrayList<PhongChieu> dsPhong = new ArrayList<>();
		String sql = "SELECT * FROM PhongChieu";

		try (Connection conn = ConnectDBS.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql);
				ResultSet rs = stmt.executeQuery()) {
			while (rs.next()) {
				PhongChieu pc = new PhongChieu();
				pc.setMaPhongChieu(rs.getString("maPhongChieu"));

				ArrayList<SuatChieu> dsSC = SuatChieuDAO.getByMaPhongChieu(pc.getMaPhongChieu());
				pc.setDsSuatChieu(dsSC);

				pc.setSoLuongGhe(Integer.parseInt(rs.getString("soLuongGhe")));
				dsPhong.add(pc);
			}
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi lấy danh sách phòng chiếu ! PHONG CHIEU DAO");
		}
		return dsPhong;
	}

	public static PhongChieu getByMaPhongChieu(String maPhongChieu) throws SQLException {
		String sql = "SELECT maPhongChieu, soLuongGhe FROM PhongChieu WHERE maPhongChieu = ?";
		try (Connection conn = ConnectDBS.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, maPhongChieu);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					PhongChieu phongChieu = new PhongChieu();
					phongChieu.setMaPhongChieu(rs.getString("maPhongChieu"));

					phongChieu.setSoLuongGhe(rs.getInt("soLuongGhe"));
					return phongChieu;
				}
			} catch (SQLException e) {
				e.printStackTrace();
				JOptionPane.showMessageDialog(null, "Lỗi khi lấy phòng chiếu bằng mã phòng chiếu ! PHONG CHIEU DAO");
			}
		}
		return null;
	}

}
