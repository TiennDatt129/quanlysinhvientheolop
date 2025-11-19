package qlysvtheolop;

public class lop {
	private String MaLop;
	private String TenLop;
	private String Khoa;
	
	public String getMaLop() {return MaLop;}
	public void setMaLop(String maLop) {MaLop = maLop;}
	public String getTenLop() {return TenLop;}
	public void setTenLop(String tenLop) {TenLop = tenLop;}
	public String getKhoa() {return Khoa;}
	public void setKhoa(String khoa) {Khoa = khoa;}
	
	public lop(String maLop, String tenLop, String khoa) {
		super();
		MaLop = maLop;
		TenLop = tenLop;
		Khoa = khoa;
	}
	
	public lop() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public String toString() {
		return "lop [MaLop=" + MaLop + ", TenLop=" + TenLop + ", Khoa=" + Khoa + "]";
	}
	
}
