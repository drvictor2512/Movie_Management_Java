package DAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import connectDBS.ConnectDBS;

public class ThongKeDAO {

	public static ArrayList<Object[]> thongKePhimNgay(LocalDate ngayBatDau, LocalDate ngayKetThuc) {
		String sql = "Select p.ngayKhoiChieu , p.tenPhim,Count(v.maVe) as SoLuongVe,Sum(v.giaVe) as DoanhThu From Phim p JOIN SuatChieu sc on p.maPhim = sc.maPhim JOIN Ve v on sc.maSuatChieu = v.maSuatChieu where v.ngayDat between ? and ? group by p.tenPhim, p.ngayKhoiChieu order by DoanhThu desc";
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		ArrayList<Object[]> dsRow = new ArrayList<Object[]>();
		try {
			con = ConnectDBS.getConnection();
			stmt = con.prepareStatement(sql);

			stmt.setDate(1, Date.valueOf(ngayBatDau));
			stmt.setDate(2, Date.valueOf(ngayKetThuc));

			rs = stmt.executeQuery();
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			DecimalFormat df = new DecimalFormat("#0");
			while (rs.next()) {
				Object[] o = { dtf.format(rs.getDate("ngayKhoiChieu").toLocalDate()), rs.getString("tenPhim"),
						rs.getInt("SoLuongVe"), df.format(rs.getDouble("DoanhThu")) };
				dsRow.add(o);
			}

		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi thống kê phim theo ngày ! THONG KE");
		}
		return dsRow;
	}

	public static ArrayList<Object[]> thongKePhimThang(LocalDate ngayBatDau, LocalDate ngayKetThuc) {
		String sql = "Select p.ngayKhoiChieu , p.tenPhim,Count(v.maVe) as SoLuongVe,Sum(v.giaVe) as DoanhThu From Phim p JOIN SuatChieu sc on p.maPhim = sc.maPhim JOIN Ve v on sc.maSuatChieu = v.maSuatChieu where month(v.ngayDat) between ? and ? group by p.tenPhim, p.ngayKhoiChieu order by DoanhThu desc";
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		ArrayList<Object[]> dsRow = new ArrayList<Object[]>();
		try {
			con = ConnectDBS.getConnection();
			stmt = con.prepareStatement(sql);

			stmt.setInt(1, ngayBatDau.getMonthValue());
			stmt.setInt(2, ngayKetThuc.getMonthValue());

			rs = stmt.executeQuery();
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			DecimalFormat df = new DecimalFormat("#0");
			while (rs.next()) {
				Object[] o = { dtf.format(rs.getDate("ngayKhoiChieu").toLocalDate()), rs.getString("tenPhim"),
						rs.getInt("SoLuongVe"), df.format(rs.getDouble("DoanhThu")) };
				dsRow.add(o);
			}

		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi thống kê phim theo ngày ! THONG KE");
		}
		return dsRow;
	}

	public static ArrayList<Object[]> thongKePhimNam(LocalDate ngayBatDau, LocalDate ngayKetThuc) {
		String sql = "Select p.ngayKhoiChieu , p.tenPhim,Count(v.maVe) as SoLuongVe,Sum(v.giaVe) as DoanhThu From Phim p JOIN SuatChieu sc on p.maPhim = sc.maPhim JOIN Ve v on sc.maSuatChieu = v.maSuatChieu where year(v.ngayDat) between ? and ? group by p.tenPhim, p.ngayKhoiChieu order by DoanhThu desc";
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		ArrayList<Object[]> dsRow = new ArrayList<Object[]>();
		try {
			con = ConnectDBS.getConnection();
			stmt = con.prepareStatement(sql);

			stmt.setInt(1, ngayBatDau.getYear());
			stmt.setInt(2, ngayKetThuc.getYear());

			rs = stmt.executeQuery();
			DecimalFormat df = new DecimalFormat("#0");
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			while (rs.next()) {
				Object[] o = { dtf.format(rs.getDate("ngayKhoiChieu").toLocalDate()), rs.getString("tenPhim"),
						rs.getInt("SoLuongVe"), df.format(rs.getDouble("DoanhThu")) };
				dsRow.add(o);
			}

		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi thống kê phim theo ngày ! THONG KE");
		}
		return dsRow;
	}

	public static ArrayList<Object[]> thongKeSuatChieuNgay(LocalDate ngayBatDau, LocalDate ngayKetThuc) {
		String sql = "Select sc.maSuatChieu,p.tenPhim,sc.ngayChieu,sc.gioChieu,pc.maPhongChieu as PhongChieu,pc.soLuongGhe,COUNT(v.maVe) as SoLuongVe,COUNT(v.maVe) * 1.0/ pc.soLuongGhe * 100 as TyLeLapDay, sum(v.giaVe) as doanhThu From SuatChieu sc join Phim p on sc.maPhim = p.maPhim join PhongChieu pc on sc.maPhongChieu = pc.maPhongChieu JOIN Ve v on sc.maSuatChieu = v.maSuatChieu where sc.ngayChieu between ? and ? group by sc.maSuatChieu, p.tenPhim, sc.ngayChieu, sc.gioChieu, pc.maPhongChieu, pc.soLuongGhe order by SoLuongVe desc";
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		ArrayList<Object[]> dsRow = new ArrayList<Object[]>();
		try {
			con = ConnectDBS.getConnection();
			stmt = con.prepareStatement(sql);
			stmt.setDate(1, Date.valueOf(ngayBatDau));
			stmt.setDate(2, Date.valueOf(ngayKetThuc));

			rs = stmt.executeQuery();
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			DecimalFormat df = new DecimalFormat("#0");
			while (rs.next()) {
				Object[] o = { dtf.format(rs.getDate("ngayChieu").toLocalDate()), rs.getString("maSuatChieu"),
						rs.getString("tenPhim"), rs.getString("PhongChieu"), rs.getInt("SoLuongVe"),
						Math.round(rs.getDouble("TyLeLapDay")) + "%", df.format(rs.getDouble("DoanhThu")) };
				dsRow.add(o);
			}
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi thống kê suất chiếu ngày ! THONG KE");
		}
		return dsRow;
	}

	public static ArrayList<Object[]> thongKeSuatChieuThang(LocalDate ngayBatDau, LocalDate ngayKetThuc) {
		String sql = "Select sc.maSuatChieu,p.tenPhim,sc.ngayChieu,sc.gioChieu,pc.maPhongChieu as PhongChieu,pc.soLuongGhe,COUNT(v.maVe) as SoLuongVe,COUNT(v.maVe) * 1.0/ pc.soLuongGhe * 100 as TyLeLapDay, sum(v.giaVe) as doanhThu From SuatChieu sc join Phim p on sc.maPhim = p.maPhim join PhongChieu pc on sc.maPhongChieu = pc.maPhongChieu JOIN Ve v on sc.maSuatChieu = v.maSuatChieu where month(sc.ngayChieu) between ? and ? group by sc.maSuatChieu, p.tenPhim, sc.ngayChieu, sc.gioChieu, pc.maPhongChieu, pc.soLuongGhe order by SoLuongVe desc";
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		ArrayList<Object[]> dsRow = new ArrayList<Object[]>();
		try {
			con = ConnectDBS.getConnection();
			stmt = con.prepareStatement(sql);
			stmt.setInt(1, ngayBatDau.getMonthValue());
			stmt.setInt(2, ngayKetThuc.getMonthValue());

			rs = stmt.executeQuery();
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			DecimalFormat df = new DecimalFormat("#0");
			while (rs.next()) {
				Object[] o = { dtf.format(rs.getDate("ngayChieu").toLocalDate()), rs.getString("maSuatChieu"),
						rs.getString("tenPhim"), rs.getString("PhongChieu"), rs.getInt("SoLuongVe"),
						Math.round(rs.getDouble("TyLeLapDay")) + "%", df.format(rs.getDouble("DoanhThu")) };
				dsRow.add(o);
			}
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi thống kê suất chiếu ngày ! THONG KE");
		}
		return dsRow;
	}

	public static ArrayList<Object[]> thongKeSuatChieuNam(LocalDate ngayBatDau, LocalDate ngayKetThuc) {
		String sql = "Select sc.maSuatChieu,p.tenPhim,sc.ngayChieu,sc.gioChieu,pc.maPhongChieu as PhongChieu,pc.soLuongGhe,COUNT(v.maVe) as SoLuongVe,COUNT(v.maVe) * 1.0/ pc.soLuongGhe * 100 as TyLeLapDay, sum(v.giaVe) as doanhThu From SuatChieu sc join Phim p on sc.maPhim = p.maPhim join PhongChieu pc on sc.maPhongChieu = pc.maPhongChieu JOIN Ve v on sc.maSuatChieu = v.maSuatChieu where year(sc.ngayChieu) between ? and ? group by sc.maSuatChieu, p.tenPhim, sc.ngayChieu, sc.gioChieu, pc.maPhongChieu, pc.soLuongGhe order by SoLuongVe desc";
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		ArrayList<Object[]> dsRow = new ArrayList<Object[]>();
		try {
			con = ConnectDBS.getConnection();
			stmt = con.prepareStatement(sql);
			stmt.setInt(1, ngayBatDau.getYear());
			stmt.setInt(2, ngayKetThuc.getYear());

			rs = stmt.executeQuery();
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			DecimalFormat df = new DecimalFormat("#0");
			while (rs.next()) {
				Object[] o = { dtf.format(rs.getDate("ngayChieu").toLocalDate()), rs.getString("maSuatChieu"),
						rs.getString("tenPhim"), rs.getString("PhongChieu"), rs.getInt("SoLuongVe"),
						Math.round(rs.getDouble("TyLeLapDay")) + "%", df.format(rs.getDouble("DoanhThu")) };
				dsRow.add(o);
			}
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi thống kê suất chiếu ngày ! THONG KE");
		}
		return dsRow;
	}

	public static ArrayList<Object[]> thongKeVeNgay(LocalDate ngayBatDau, LocalDate ngayKetThuc) {
		String sql = "Select v.maVe,v.maHoaDon,v.maSuatChieu,v.ghe,v.giaVe,v.ngayDat,v.daThanhToan,p.tenPhim,sc.ngayChieu,sc.gioChieu,pc.maPhongChieu as PhongChieu,kh.tenKhachHang From Ve v join SuatChieu sc on v.maSuatChieu = sc.maSuatChieu join Phim p on sc.maPhim = p.maPhim join PhongChieu pc on sc.maPhongChieu = pc.maPhongChieu join HoaDon h on v.maHoaDon = h.maHoaDon join KhachHang kh on h.maKhachHang = kh.maKhachHang where v.ngayDat between ? and ?";
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		ArrayList<Object[]> dsRow = new ArrayList<Object[]>();
		try {
			con = ConnectDBS.getConnection();
			stmt = con.prepareStatement(sql);
			stmt.setDate(1, Date.valueOf(ngayBatDau));
			stmt.setDate(2, Date.valueOf(ngayKetThuc));

			rs = stmt.executeQuery();
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			DecimalFormat df = new DecimalFormat("#0");
			while (rs.next()) {
				Object[] o = { dtf.format(rs.getDate("ngayDat").toLocalDate()), rs.getString("maVe"),
						rs.getString("maHoaDon"), rs.getString("maSuatChieu"), rs.getString("ghe"),
						df.format(rs.getDouble("giaVe")), rs.getBoolean("daThanhToan") ? "v" : "x",
						rs.getString("tenPhim"), dtf.format(rs.getDate("ngayChieu").toLocalDate()),
						rs.getTime("gioChieu"), rs.getString("phongChieu"), rs.getString("tenKhachHang") };
				dsRow.add(o);
			}
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi thống kê vé theo ngày ! THONG KE ");
		}
		return dsRow;
	}

	public static ArrayList<Object[]> thongKeVeThang(LocalDate ngayBatDau, LocalDate ngayKetThuc) {
		String sql = "Select v.maVe,v.maHoaDon,v.maSuatChieu,v.ghe,v.giaVe,v.ngayDat,v.daThanhToan,p.tenPhim,sc.ngayChieu,sc.gioChieu,pc.maPhongChieu as PhongChieu,kh.tenKhachHang From Ve v join SuatChieu sc on v.maSuatChieu = sc.maSuatChieu join Phim p on sc.maPhim = p.maPhim join PhongChieu pc on sc.maPhongChieu = pc.maPhongChieu join HoaDon h on v.maHoaDon = h.maHoaDon join KhachHang kh on h.maKhachHang = kh.maKhachHang where month(v.ngayDat) between ? and ?";
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		ArrayList<Object[]> dsRow = new ArrayList<Object[]>();
		try {
			con = ConnectDBS.getConnection();
			stmt = con.prepareStatement(sql);
			stmt.setInt(1, ngayBatDau.getMonthValue());
			stmt.setInt(2, ngayKetThuc.getMonthValue());

			rs = stmt.executeQuery();
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			DecimalFormat df = new DecimalFormat("#0");
			while (rs.next()) {
				Object[] o = { dtf.format(rs.getDate("ngayDat").toLocalDate()), rs.getString("maVe"),
						rs.getString("maHoaDon"), rs.getString("maSuatChieu"), rs.getString("ghe"),
						df.format(rs.getDouble("giaVe")), rs.getBoolean("daThanhToan") ? "v" : "x",
						rs.getString("tenPhim"), dtf.format(rs.getDate("ngayChieu").toLocalDate()),
						rs.getTime("gioChieu"), rs.getString("phongChieu"), rs.getString("tenKhachHang") };
				dsRow.add(o);
			}
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi thống kê vé theo ngày ! THONG KE ");
		}
		return dsRow;
	}

	public static ArrayList<Object[]> thongKeVeNam(LocalDate ngayBatDau, LocalDate ngayKetThuc) {
		String sql = "Select v.maVe,v.maHoaDon,v.maSuatChieu,v.ghe,v.giaVe,v.ngayDat,v.daThanhToan,p.tenPhim,sc.ngayChieu,sc.gioChieu,pc.maPhongChieu as PhongChieu,kh.tenKhachHang From Ve v join SuatChieu sc on v.maSuatChieu = sc.maSuatChieu join Phim p on sc.maPhim = p.maPhim join PhongChieu pc on sc.maPhongChieu = pc.maPhongChieu join HoaDon h on v.maHoaDon = h.maHoaDon join KhachHang kh on h.maKhachHang = kh.maKhachHang where year(v.ngayDat) between ? and ?";
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		ArrayList<Object[]> dsRow = new ArrayList<Object[]>();
		try {
			con = ConnectDBS.getConnection();
			stmt = con.prepareStatement(sql);
			stmt.setInt(1, ngayBatDau.getYear());
			stmt.setInt(2, ngayKetThuc.getYear());

			rs = stmt.executeQuery();
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			DecimalFormat df = new DecimalFormat("#0");
			while (rs.next()) {
				Object[] o = { dtf.format(rs.getDate("ngayDat").toLocalDate()), rs.getString("maVe"),
						rs.getString("maHoaDon"), rs.getString("maSuatChieu"), rs.getString("ghe"),
						df.format(rs.getDouble("giaVe")), rs.getBoolean("daThanhToan") ? "v" : "x",
						rs.getString("tenPhim"), dtf.format(rs.getDate("ngayChieu").toLocalDate()),
						rs.getTime("gioChieu"), rs.getString("phongChieu"), rs.getString("tenKhachHang") };
				dsRow.add(o);
			}
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi thống kê vé theo ngày ! THONG KE ");
		}
		return dsRow;
	}
}
