package entity;

import java.util.ArrayList;

public class ChiTietHoaDon {
	private HoaDon hoaDon;
	private ArrayList<Ve> dsVe;
	private int soLuong;

	public ChiTietHoaDon(HoaDon hoaDon, ArrayList<Ve> dsVe) {
		this.hoaDon = hoaDon;
		this.dsVe = dsVe;
		this.soLuong = soLuong;
	}

	public HoaDon getHoaDon() {
		return hoaDon;
	}

	public void setHoaDon(HoaDon hoaDon) {
		this.hoaDon = hoaDon;
	}

	public ArrayList<Ve> getVe() {
		return dsVe;
	}

	public void setVe(ArrayList<Ve> dsVe) {
		this.dsVe = dsVe;
	}

	public int getSoLuong() {
		return soLuong;
	}

	public void setSoLuong(int soLuong) {
		this.soLuong = soLuong;
	}

}
