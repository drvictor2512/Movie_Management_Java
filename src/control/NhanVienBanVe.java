package control;

import entity.NhanVien;

public class NhanVienBanVe extends NhanVien {

	public NhanVienBanVe(String maNhanVien, String tenNhanVien, String sDT, String email, String taiKhoan,
			String matKhau, String phanQuyen) {
		super(maNhanVien, tenNhanVien, sDT, email, taiKhoan, matKhau, phanQuyen);
	}

	public NhanVienBanVe() {
		super("", "", "", "", "", "", "");
	}

	// Tạo hóa đơn

	@Override
	public String getPhanQuyen() {
		return phanQuyen;
	}

}
