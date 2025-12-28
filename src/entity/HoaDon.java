package entity;

import java.time.LocalDate;

import control.NhanVienBanVe;

public class HoaDon {
	private String MaHD;
	private LocalDate ngayLapHoaDon;
	private KhachHang khachhang;
	private double tongTien;
	private int slBap, slNuoc;
	private NhanVienBanVe nhanvienbanve;

	public HoaDon(String maHD, LocalDate ngayLapHoaDon, KhachHang khachhang, double tongTien,
			NhanVienBanVe nhanvienbanve, int slBap, int slNuoc) {
		MaHD = maHD;
		this.ngayLapHoaDon = ngayLapHoaDon;
		this.khachhang = khachhang;
		this.nhanvienbanve = nhanvienbanve;
		this.tongTien = tongTien;
		this.slBap = slBap;
		this.slNuoc = slNuoc;
	}

	public HoaDon() {
		this("", LocalDate.now(), new KhachHang(), 0.0, new NhanVienBanVe(), 0, 0);
	}

	public String getMaHD() {
		return MaHD;
	}

	public void setMaHD(String maHD) {
		MaHD = maHD;
	}

	public LocalDate getNgayLapHoaDon() {
		return ngayLapHoaDon;
	}

	public void setNgayLapHoaDon(LocalDate ngayLapHoaDon) {
		this.ngayLapHoaDon = ngayLapHoaDon;
	}

	public KhachHang getKhachhang() {
		return khachhang;
	}

	public void setKhachhang(KhachHang khachhang) {
		this.khachhang = khachhang;
	}

	public NhanVienBanVe getNhanvienbanve() {
		return nhanvienbanve;
	}

	public void setNhanvienbanve(NhanVienBanVe nhanvienbanve) {
		this.nhanvienbanve = nhanvienbanve;
	}

	public double getTongTien() {
		return tongTien;
	}

	public void setTongTien(double tongTien) {
		this.tongTien = tongTien;
	}

	public int getSlBap() {
		return slBap;
	}

	public void setSlBap(int slBap) {
		this.slBap = slBap;
	}

	public int getSlNuoc() {
		return slNuoc;
	}

	public void setSlNuoc(int slNuoc) {
		this.slNuoc = slNuoc;
	}

}
