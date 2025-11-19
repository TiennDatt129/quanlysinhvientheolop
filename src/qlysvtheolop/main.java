package qlysvtheolop;

import java.time.LocalDate;
import java.util.Scanner;


public class main {
	static qlylop ql = new qlylop();
	static Scanner sc = new Scanner(System.in);
	static qlysinhvien qlsv = new qlysinhvien();

	public static void main(String[] args) {
		System.out.println("===== MENU CHINH =====");
		System.out.println("1. Quan ly sinh vien");
		System.out.println("2. Quan ly lop");
		System.out.println("3. Thoat");
		boolean z = false;
		int chon = sc.nextInt();
		while (!z) {
			switch (chon) {
			case 1: {
				System.out.println("===== MENU QUẢN LÝ SINH VIEN =====");
				System.out.println("1. Them sinh vien");
				System.out.println("2. Sua thong tin sinh vien");
				System.out.println("3. Xoa sinh vien");
				System.out.println("4. Hien thi tat ca sinh vien");
				System.out.println("5. Tim sinh vien theo ten");
				System.out.println("6. Tim sinh vien theo khoa");
				System.out.println("7. Thong ke so luong sinh vien moi lop");
				int y = 0;
				int choose = sc.nextInt();
				sc.nextLine();
				switch (choose) {
				case 1: {
					addsvien();
					showsvien();
					break;
				}
				case 2: {
					updatesvien();
					showsvien();
					break;
				}
				case 3: {
					deletesvien();
					showsvien();
					break;
				}
				case 4: {
					showsvien();
					break;
				}
				case 5: {
					findsvienbyten();
					showsvien();
					break;
				}
				case 6: {
					findsvienbykhoa();
					showsvien();
					break;
				}
				case 7: {
					thongkesvien();
					showsvien();
					break;
				}
				default:
					throw new IllegalArgumentException("Unexpected value: " + y);
				}
				break;
			}
			case 2:{
				System.out.println("===== MENU QUẢN LÝ LỚP =====");
				System.out.println("1. Them lop");
				System.out.println("2. Sua thong tin lop");
				System.out.println("3. Xoa lop");
				System.out.println("4. Hien thi tat ca cac lop");
				int x = 0;
				int nhap = sc.nextInt();
				sc.nextLine();
				switch (nhap) {
				case 1: {
					addLop();
					showLop();
					break;
				}
				case 2: {
					editLop();
					showLop();
					break;
				}
				case 3: {
					deleteLop();
					showLop();
					break;
				}
				case 4: {
					showLop();
					break;
				}
				default:
					throw new IllegalArgumentException("Unexpected value: " + x);
				}
				break;
			}
			case 3:{
				z = true;
				break;
			}
			default:
				throw new IllegalArgumentException("Unexpected value: " + chon);
			}
		}
		
		
		
	}

	private static void thongkesvien() {
		// TODO Auto-generated method stub
		qlsv.thongKe();
	}

	private static void findsvienbykhoa() {
		// TODO Auto-generated method stub
		System.out.print("Nhập tên khoa: ");
	    String khoa = sc.nextLine();
	    qlsv.timTheoKhoa(khoa);
	}

	private static void findsvienbyten() {
		// TODO Auto-generated method stub
		 System.out.print("Nhập tên cần tìm: ");
		 String key = sc.nextLine();
		 qlsv.timTheoTen(key);
	}

	private static void deletesvien() {
		// TODO Auto-generated method stub
		boolean y = false;
		int MaSV = 0;
		while (!y) {
			try {
				System.out.println("Nhap ma sinh vien can xoa: ");
				MaSV = sc.nextInt();
				y = true;
			} catch (Exception e) {
				System.out.println("Nhap sai!! Nhap lai");
			}
		}
		qlsv.xoaSinhVien(MaSV);
	}

	private static void updatesvien() {
		sinhvien svien = null;
		try {
			System.out.println("Nhap ma sinh vien can sua = ");
			int MaSV = sc.nextInt();
			System.out.println("Ten sinh vien  moi = ");
			String TenSV = sc.nextLine();
			System.out.println("Ngay sinh moi = ");
			String NgaySinhstr = sc.nextLine();
			LocalDate NgaySinh = LocalDate.parse(NgaySinhstr);
			System.out.println("Gioi tinh moi: ");
			String GioiTinh = sc.nextLine();
			System.out.println("Email moi: ");
			String Email = sc.nextLine();
			System.out.println("Ma lop moi: ");
			String MaLop = sc.nextLine();
			svien = new sinhvien(MaSV, TenSV, NgaySinh, GioiTinh, Email, MaLop);
		} catch (Exception e) {
			System.out.println("Nhap sai!! Nhap lai");
		}
	qlsv.suaSinhVien(svien);;
		
	}

	private static void showsvien() {
		// TODO Auto-generated method stub
		sinhvien[] svien = qlsv.hienThiSinhVien();
		for (sinhvien sv : svien) {
			System.out.println(sv.toString());
		}
	}

	private static void addsvien() {
		// TODO Auto-generated method stub
		sinhvien svien = null;
		System.out.println("Nhập mã sinh vien: ");
		int MaSV = sc.nextInt();
		sc.nextLine();
		System.out.println("Nhập tên sinh vien: ");
		String TenSV = sc.nextLine();
		System.out.println("Nhập ngay sinh (yyyy-mm-dd): ");
		String NgaySinhStr = sc.nextLine();
		LocalDate NgaySinh = LocalDate.parse(NgaySinhStr);
		System.out.println("Nhap gioi tinh: ");
		String GioiTinh = sc.nextLine();
		System.out.println("Nhap dia chi email: ");
		String Email = sc.nextLine();
		System.out.println("Nhap ma lop: ");
		String MaLop = sc.nextLine();
		svien = new sinhvien(MaSV, TenSV, NgaySinh, GioiTinh, Email, MaLop);
		qlsv.themSinhVien(svien);
	}

	private static void deleteLop() {
		boolean y = false;
		String MaL = null;
		while (!y) {
			try {
				System.out.println("Nhap ma lop can xoa: ");
				MaL = sc.nextLine();
				y = true;
			} catch (Exception e) {
				System.out.println("Nhap sai!! Nhap lai");
			}
		}
		ql.XoaLop(MaL);
	}

	private static void showLop() {
		lop[] clas = ql.getLop();
		for (lop sa : clas) {
			System.out.println(sa.toString());
		}
	}

	private static void editLop() {
		lop clas = null;
			try {
				System.out.println("Ma Lop can sua = ");
				String MaL = sc.nextLine();
				System.out.println("Ten Lop moi = ");
				String TenL = sc.nextLine();
				System.out.println("Ten Khoa moi = ");
				String Khoa = sc.nextLine();
				clas = new lop(MaL,TenL,Khoa);
			} catch (Exception e) {
				System.out.println("Nhap sai!! Nhap lai");
			}
		ql.SuaLop(clas);
	}

	private static void addLop() {
		lop lop = null;
		System.out.println("Nhập mã lớp: ");
		String MaL = sc.nextLine();
//			if (ql.exist(MaL)) {
//	            System.out.println("Mã lớp đã tồn tại!");
//	        }
		System.out.println("Nhập tên lớp: ");
		String TenL = sc.nextLine();
		System.out.println("Nhập khoa: ");
		String Khoa = sc.nextLine();
		lop = new lop(MaL, TenL, Khoa); 
		ql.ThemLop(lop);
	}
}
