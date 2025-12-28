package entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class SuatChieu {
	private String maSuatChieu;
	private Phim phim;
	private String dinhDang;
	private PhongChieu phongChieu;
	private LocalDate ngayChieu;
	private LocalDateTime gioChieu;
	private int slVe;

	// Constructor
	public SuatChieu(String maSuatChieu, Phim phim, String dinhDang, PhongChieu phongChieu, LocalDate ngayChieu,
			LocalDateTime gioChieu, int slVe) {
		this.maSuatChieu = maSuatChieu;
		this.phim = phim;
		this.dinhDang = dinhDang;
		this.phongChieu = phongChieu;
		this.ngayChieu = ngayChieu;
		this.gioChieu = gioChieu;
		this.slVe = slVe;
	}

	public SuatChieu(String maSuatChieu) {
		this.maSuatChieu = maSuatChieu;
		this.phim = new Phim();
		this.dinhDang = "";
		this.phongChieu = new PhongChieu();
		this.ngayChieu = LocalDate.now();
		this.gioChieu = LocalDateTime.now();
		this.slVe = 0;
	}

	public String getDinhDang() {
		return dinhDang;
	}

	public void setDinhDang(String dinhDang) {
		this.dinhDang = dinhDang;
	}

	// Default constructor
	public SuatChieu() {
		this.maSuatChieu = "";
		this.phim = null;
		this.dinhDang = "";
		this.phongChieu = null;
		this.ngayChieu = LocalDate.now();
		this.gioChieu = LocalDateTime.now();
		this.slVe = 0;
	}

	// Getters and Setters
	public String getMaSuatChieu() {
		return maSuatChieu;
	}

	public void setMaSuatChieu(String maSuatChieu) {
		this.maSuatChieu = maSuatChieu;
	}

	public Phim getPhim() {
		return phim;
	}

	public void setPhim(Phim phim) {
		this.phim = phim;
	}

	public PhongChieu getPhongChieu() {
		return phongChieu;
	}

	public void setPhongChieu(PhongChieu phongChieu) {
		this.phongChieu = phongChieu;
	}

	public LocalDate getNgayChieu() {
		return ngayChieu;
	}

	public void setNgayChieu(LocalDate ngayChieu) {
		this.ngayChieu = ngayChieu;
	}

	public LocalDateTime getGioChieu() {
		return gioChieu;
	}

	public void setGioChieu(LocalDateTime gioChieu) {
		this.gioChieu = gioChieu;
	}
//
//	public List<Ve> getDsVe() {
//		return dsVe;
//	}
//
//	public void setDsVe(List<Ve> dsVe) {
//		this.dsVe = dsVe;
//	}
//
//	public void themVe(Ve ve) {
//		if (ve != null) {
//			this.dsVe.add(ve);
//		}
//	}
//
//	public void xoaVe(String maVe) {
//		this.dsVe.removeIf(ve -> ve.getMaVe().equals(maVe));
//	}
//
//	public boolean kiemTraGheTrong(String ghe) {
//		return dsVe.stream().noneMatch(ve -> ve.getGhe().equals(ghe));
//	}

	@Override
	public String toString() {
		return maSuatChieu;
	}

	public int getSlVe() {
		return slVe;
	}

	public void setSlVe(int slVe) {
		this.slVe = slVe;
	}
}