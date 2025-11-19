package qlysvtheolop;

import java.util.Date;

public interface Iqlysinhvien {
	Date convertToDate(String input);
	boolean checkLopExist(String MaL);
	sinhvien[] hienThiSinhVien();
	void thongKe();
	void themSinhVien(sinhvien sv);
	void suaSinhVien(sinhvien sv);
	void xoaSinhVien(int MaSV);
	void timTheoTen(String key);
	void timTheoKhoa(String khoa);
}
