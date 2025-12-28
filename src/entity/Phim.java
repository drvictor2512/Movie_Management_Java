package entity;

import java.time.LocalDate;

public class Phim {
	private String maPhim;
	private String tenPhim;
	private String thoiLuong;
	private String theLoai;
	private String daoDien;
	private LocalDate ngayKhoiChieu;
	private String dienVien;
	private String img;

	public Phim(String maPhim, String tenPhim, String thoiLuong, String theLoai, String daoDien,
			LocalDate ngayKhoiChieu, String dienVien, String img) {
		this.maPhim = maPhim;
		this.tenPhim = tenPhim;
		this.thoiLuong = thoiLuong;
		this.theLoai = theLoai;
		this.daoDien = daoDien;
		this.ngayKhoiChieu = ngayKhoiChieu;
		this.dienVien = dienVien;
		this.img = img;
	}

	public Phim() {
		this("", "", "", "", "", LocalDate.now(), "", "");
	}

	public String getImg() {
		return img;
	}

	public void setImg(String img) {
		this.img = img;
	}

	public Phim(String maPhim) {
		this.maPhim = maPhim;
	}

	public String getTenPhim() {
		return tenPhim;
	}

	public void setTenPhim(String tenPhim) {
		this.tenPhim = tenPhim;
	}

	public String getTheLoai() {
		return theLoai;
	}

	public void setTheLoai(String theLoai) {
		this.theLoai = theLoai;
	}

	public String getDaoDien() {
		return daoDien;
	}

	public void setDaoDien(String daoDien) {
		this.daoDien = daoDien;
	}

	public String getMaPhim() {
		return maPhim;
	}

	public void setMaPhim(String maPhim) {
		this.maPhim = maPhim;
	}

	public String getDienVien() {
		return dienVien;
	}

	public void setDienVien(String dienVien) {
		this.dienVien = dienVien;
	}

	public LocalDate getNgayKhoiChieu() {
		return ngayKhoiChieu;
	}

	public void setNgayKhoiChieu(LocalDate ngayKhoiChieu) {
		this.ngayKhoiChieu = ngayKhoiChieu;
	}

	public String getThoiLuong() {
		return thoiLuong;
	}

	public void setThoiLuong(String thoiLuong) {
		this.thoiLuong = thoiLuong;
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return tenPhim;
	}

}
