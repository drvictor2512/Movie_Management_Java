package entity;

import java.util.ArrayList;

public class PhongChieu {
	private String maPhongChieu;
	private int soLuongGhe;
	private ArrayList<SuatChieu> dsSuatChieu;

	public PhongChieu(String maPhongChieu, int soLuongGhe, ArrayList<SuatChieu> dsSuatChieu) {
		this.maPhongChieu = maPhongChieu;
		this.soLuongGhe = soLuongGhe;
		this.dsSuatChieu = dsSuatChieu;
	}

	public PhongChieu() {
		this("", 0, null);
	}

	public String getMaPhongChieu() {
		return maPhongChieu;
	}

	public void setMaPhongChieu(String maPhongChieu) {
		this.maPhongChieu = maPhongChieu;
	}

	public int getSoLuongGhe() {
		return soLuongGhe;
	}

	public void setSoLuongGhe(int soLuongGhe) {
		this.soLuongGhe = soLuongGhe;
	}

	public ArrayList<SuatChieu> getDsSuatChieu() {
		return dsSuatChieu;
	}

	public void setDsSuatChieu(ArrayList<SuatChieu> dsSuatChieu) {
		this.dsSuatChieu = dsSuatChieu;
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return maPhongChieu;
	}

}
