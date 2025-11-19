package qlysvtheolop;

import java.time.LocalDate;

public class sinhvien {
	private int MaSV;
	private String HoTen;
	private LocalDate NgaySinh;
	private String GioiTinh;
	private String Email;
	private String maLop_FK;
	
	
	public int getMaSV() {return MaSV;}
	public void setMaSV(int maSV) {MaSV = maSV;}
	public String getHoTen() {return HoTen;}
	public void setHoTen(String hoTen) {HoTen = hoTen;}
	public LocalDate getNgaySinh() {return NgaySinh;}
	public void setNgaySinh(LocalDate ngaySinh) {NgaySinh = ngaySinh;}
	public String getGioiTinh() {return GioiTinh;}
	public void setGioiTinh(String gioiTinh) {GioiTinh = gioiTinh;}
	public String getEmail() {return Email;}
	public void setEmail(String email) {Email = email;}
	public String getMaLop_FK() {return maLop_FK;}
	public void setMaLop_FK(String maLop_FK) {this.maLop_FK = maLop_FK;}
	
	
	public sinhvien(int maSV, String hoTen, LocalDate ngaySinh, String gioiTinh, String email, String maLop_FK) {
		super();
		MaSV = maSV;
		HoTen = hoTen;
		NgaySinh = ngaySinh;
		GioiTinh = gioiTinh;
		Email = email;
		this.maLop_FK = maLop_FK;
	}
	
	
	
	public sinhvien() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "sinhvien [MaSV=" + MaSV + ", HoTen=" + HoTen + ", NgaySinh=" + NgaySinh + ", GioiTinh=" + GioiTinh
				+ ", Email=" + Email + "]";
	}
	
	
}
