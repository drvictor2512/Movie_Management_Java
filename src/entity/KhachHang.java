package entity;

import java.time.LocalDateTime;

public class KhachHang {
	private String maKH;
	private String tenKH;
	private String email;
	private String SDT;

	public KhachHang() {
		this("", "", "", "");
	}

	public KhachHang(String ma, String tenKH, String email, String SDT) {
		this.maKH = LocalDateTime.now().toString();
		this.tenKH = tenKH;
		this.email = email;
		this.SDT = SDT;
	}

	public String getMaKH() {
		return maKH;
	}

	public void setMaKH(String maKH) {
		this.maKH = maKH;
	}

	public String getTenKH() {
		return tenKH;
	}

	public void setTenKH(String tenKH) {
		this.tenKH = tenKH;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSDT() {
		return SDT;
	}

	public void setSDT(String SDT) {
		this.SDT = SDT;
	}

}
