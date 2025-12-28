package entity;

public abstract class NhanVien {
	protected String maNhanVien, tenNhanVien, SDT, email, taiKhoan, matKhau, phanQuyen;

	public NhanVien(String maNhanVien, String tenNhanVien, String sDT, String email, String taiKhoan, String matKhau,
			String phanQuyen) {
		this.maNhanVien = maNhanVien;
		this.tenNhanVien = tenNhanVien;
		SDT = sDT;
		this.email = email;
		this.taiKhoan = taiKhoan;
		this.matKhau = matKhau;
		this.phanQuyen = phanQuyen;
	}

	public NhanVien() {
		this("", "", "", "", "", "", "");
	}

	public String getMaNhanVien() {
		return maNhanVien;
	}

	public void setMaNhanVien(String maNhanVien) {
		this.maNhanVien = maNhanVien;
	}

	public String getTenNhanVien() {
		return tenNhanVien;
	}

	public void setTenNhanVien(String tenNhanVien) {
		this.tenNhanVien = tenNhanVien;
	}

	public String getSDT() {
		return SDT;
	}

	public void setSDT(String sDT) {
		SDT = sDT;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTaiKhoan() {
		return taiKhoan;
	}

	public void setTaiKhoan(String taiKhoan) {
		this.taiKhoan = taiKhoan;
	}

	public String getMatKhau() {
		return matKhau;
	}

	public void setMatKhau(String matKhau) {
		this.matKhau = matKhau;
	}

	public abstract String getPhanQuyen();

	public void setPhanQuyen(String phanQuyen) {
		this.phanQuyen = phanQuyen;
	}
}
