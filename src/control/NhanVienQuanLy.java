package control;

import java.time.LocalDate;
import java.util.ArrayList;

import entity.NhanVien;
import entity.Phim;
import entity.SuatChieu;

public class NhanVienQuanLy extends NhanVien {
	private ArrayList<Phim> dsPhim;
	private ArrayList<SuatChieu> dsSuatChieu;

	public NhanVienQuanLy(String maNhanVien, String tenNhanVien, String sDT, String email, String taiKhoan,
			String matKhau, String phanQuyen) {
		super(maNhanVien, tenNhanVien, sDT, email, taiKhoan, matKhau, phanQuyen);
		dsPhim = new ArrayList<Phim>();
		dsSuatChieu = new ArrayList<SuatChieu>();
	}

	public ArrayList<Phim> getDsPhim() {
		return dsPhim;
	}

	public void setDsPhim(ArrayList<Phim> dsPhim) {
		this.dsPhim = dsPhim;
	}

	public ArrayList<SuatChieu> getDsSuatChieu() {
		return dsSuatChieu;
	}

	public void setDsSuatChieu(ArrayList<SuatChieu> dsSuatChieu) {
		this.dsSuatChieu = dsSuatChieu;
	}

	// CÁC PHƯƠNG THỨC VỀ PHIM
	public int soLuongPhim() {
		return dsPhim.size();
	}

	public boolean themPhim(Phim phim) {
		if (phim == null || phim.getMaPhim().isEmpty()) {
			return false;
		}
		for (Phim ph : dsPhim) {
			if (ph.getMaPhim().equalsIgnoreCase(phim.getMaPhim())) {
				return false;
			}
		}
		return dsPhim.add(phim);
	}

	public boolean capNhatPhim(Phim phim) {
		if (phim == null || phim.getMaPhim().isEmpty()) {
			return false;
		}
		for (Phim ph : dsPhim) {
			if (ph.getMaPhim().equalsIgnoreCase(phim.getMaPhim())) {
				ph.setTenPhim(phim.getTenPhim());
				ph.setDaoDien(phim.getDaoDien());
				ph.setDienVien(phim.getDienVien());
				ph.setTheLoai(phim.getTheLoai());
				ph.setNgayKhoiChieu(phim.getNgayKhoiChieu());
				return true;
			}
		}
		return false;
	}

	public Phim xoaPhim(String ma) {
		if (ma == null || ma.isEmpty()) {
			return null;
		}
		for (int i = 0; i < dsPhim.size(); i++) {
			Phim phim = dsPhim.get(i);
			if (phim.getMaPhim().equalsIgnoreCase(ma)) {
				dsPhim.remove(i);
				return phim;
			}
		}
		return null;
	}

	public Phim timPhim(String ma) {
		if (ma == null || ma.isEmpty()) {
			return null;
		}
		for (Phim phim : dsPhim) {
			if (phim.getMaPhim().equalsIgnoreCase(ma)) {
				return phim;
			}
		}
		return null;
	}
	// SUAT CHIẾU

	public boolean themSuatChieu(SuatChieu suatChieu) {
		if (suatChieu == null || suatChieu.getMaSuatChieu().isEmpty()) {
			return false;
		}
		for (SuatChieu sc : dsSuatChieu) {
			if (sc.getMaSuatChieu().equalsIgnoreCase(suatChieu.getMaSuatChieu())) {
				return false;
			}
		}
		return dsSuatChieu.add(suatChieu);
	}

	public boolean capNhatSuatChieu(SuatChieu suatChieu) {
		if (suatChieu == null || suatChieu.getMaSuatChieu().isEmpty()) {
			return false;
		}
		for (SuatChieu sc : dsSuatChieu) {
			if (sc.getMaSuatChieu().equalsIgnoreCase(suatChieu.getMaSuatChieu())) {
				sc.setSlVe(sc.getSlVe());
				sc.setPhim(suatChieu.getPhim());
				sc.setNgayChieu(suatChieu.getNgayChieu());
				sc.setGioChieu(suatChieu.getGioChieu());
				sc.setDinhDang(suatChieu.getDinhDang());
				sc.setPhongChieu(suatChieu.getPhongChieu());
				return true;
			}
		}
		return false;
	}

	public SuatChieu xoaSuatChieu(String ma) {
		if (ma == null || ma.isEmpty()) {
			return null;
		}
		for (int i = 0; i < dsSuatChieu.size(); i++) {
			SuatChieu sc = dsSuatChieu.get(i);
			if (sc.getMaSuatChieu().equalsIgnoreCase(ma)) {
				dsSuatChieu.remove(i);
				return sc;
			}
		}
		return null;
	}

	public SuatChieu timSuatChieu(String ma) {
		if (ma == null || ma.isEmpty()) {
			return null;
		}
		for (SuatChieu sc : dsSuatChieu) {
			if (sc.getMaSuatChieu().equalsIgnoreCase(ma)) {
				return sc;
			}
		}
		return null;
	}

	public double thongKeDoanhThu(LocalDate ngayBatDau, LocalDate ngayKetThuc, Phim phim, SuatChieu suatChieu,
			int trangThai, int option) {
		return 0;
	}

	@Override
	public String getPhanQuyen() {
		return phanQuyen;
	}

}
