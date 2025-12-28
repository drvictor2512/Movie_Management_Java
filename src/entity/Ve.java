package entity;

import java.time.LocalDate;

public class Ve {
	private String maVe;
	private SuatChieu suatChieu;
	private String ghe;
	private double giaVe;
	private LocalDate ngayDat;
	private boolean daThanhToan;
	private HoaDon hoaDon;

	// Constructor
	public Ve(String maVe, SuatChieu suatChieu, String ghe, double giaVe, LocalDate ngayDat, boolean daThanhToan,
			HoaDon hoaDon) {
		this.maVe = maVe;
		this.suatChieu = suatChieu;
		this.ghe = ghe;
		this.giaVe = giaVe;
		this.ngayDat = ngayDat;
		this.daThanhToan = daThanhToan;
		this.hoaDon = hoaDon;
	}

	public Ve() {
		this.maVe = "";
		this.suatChieu = null;
		this.ghe = "";
		this.giaVe = 0.0;
		this.ngayDat = LocalDate.now();
		this.daThanhToan = false;
	}

	public boolean isDaThanhToan() {
		return daThanhToan;
	}

	public void setDaThanhToan(boolean daThanhToan) {
		this.daThanhToan = daThanhToan;
	}

	// Getters and Setters
	public String getMaVe() {
		return maVe;
	}

	public void setMaVe(String maVe) {
		this.maVe = maVe;
	}

	public SuatChieu getSuatChieu() {
		return suatChieu;
	}

	public void setSuatChieu(SuatChieu suatChieu) {
		this.suatChieu = suatChieu;
	}

	public String getGhe() {
		return ghe;
	}

	public void setGhe(String ghe) {
		this.ghe = ghe;
	}

	public double getGiaVe() {
		return giaVe;
	}

	public void setGiaVe(double giaVe) {
		this.giaVe = giaVe;
	}

	public LocalDate getNgayDat() {
		return ngayDat;
	}

	public void setNgayDat(LocalDate ngayDat) {
		this.ngayDat = ngayDat;
	}

	@Override
	public String toString() {
		return "Ve{" + "maVe='" + maVe + '\'' + ", suatChieu="
				+ (suatChieu != null ? suatChieu.getMaSuatChieu() : "null") + ", ghe='" + ghe + '\'' + ", giaVe="
				+ giaVe + ", ngayDat='" + ngayDat + '\'';
	}

	public HoaDon getHoaDon() {
		return hoaDon;
	}

	public void setHoaDon(HoaDon hoaDon) {
		this.hoaDon = hoaDon;
	}

}