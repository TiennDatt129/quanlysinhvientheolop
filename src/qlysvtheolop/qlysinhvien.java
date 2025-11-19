package qlysvtheolop;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class qlysinhvien implements Iqlysinhvien {
	Connection cn;
	public void getCon() {
		String hostName = "localhost";
		String port = "3306";
		String dbName = "qlsvl";
		String userName = "root";
		String password = "120904";
		
		String connect= "jdbc:mysql://" + hostName + ":" + port + "/" + dbName + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
        try {
            cn = DriverManager.getConnection(connect,userName,password);
            System.out.println("Ket noi thanh cong");
        } catch (Exception e) {
            System.out.println("That bai"+e.getMessage());
        }
	}

	@Override
	public Date convertToDate(String input) {
		try {
	        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
	        sdf.setLenient(false);
	        java.util.Date d = sdf.parse(input);
	        return new java.sql.Date(d.getTime());
	    } catch (Exception e) {
	        return null;
	    }
	}

	@Override
	public boolean checkLopExist(String MaL) {
		 String sql = "SELECT * FROM Lop WHERE MaLop = ?";
		try {
			PreparedStatement pstm = cn.prepareStatement(sql); 
		    pstm.setString(1, MaL);
		    ResultSet rs = pstm.executeQuery();
		    return rs.next();
		} catch (Exception e) {
			System.out.println("Loi kiem tra  "+e.getMessage());
		}
		return false;
	}

	@Override
	public void themSinhVien(sinhvien sv) {
		getCon();
		String sql = "INSERT INTO sinhvien(MaSV, HoTen, NgaySinh, GioiTinh, Email, MaLop_FK) VALUES (?, ?, ?, ?, ?, ?)";
		try {
			PreparedStatement pstm = cn.prepareStatement(sql);
			pstm.setInt(1, sv.getMaSV());
			pstm.setString(2, sv.getHoTen());
			pstm.setDate(3, java.sql.Date.valueOf(sv.getNgaySinh()));
	        pstm.setString(4, sv.getGioiTinh());
	        pstm.setString(5, sv.getEmail());
	        pstm.setString(6, sv.getMaLop_FK());
	        int res = pstm.executeUpdate();
			if (res>0) {
				System.out.println("Da them thanh cong");
			}
		} catch (Exception e) {
			System.out.println("Loi them sinh vien "+e.getMessage());
		}
	}

	@Override
	public void suaSinhVien(sinhvien sv) {
		getCon();
		String sql = "UPDATE SinhVien SET HoTen=?, NgaySinh=?, GioiTinh=?, Email=?, MaLop_FK=? WHERE MaSV=?";
		try {
			PreparedStatement pstm = cn.prepareStatement(sql);
			pstm.setString(1, sv.getHoTen());
	        pstm.setDate(2, java.sql.Date.valueOf(sv.getNgaySinh()));
	        pstm.setString(3, sv.getGioiTinh());
	        pstm.setString(4, sv.getEmail());
	        pstm.setString(5, sv.getMaLop_FK());
	        pstm.setInt(6, sv.getMaSV());
	        int res = pstm.executeUpdate();
			if (res>0) {
				System.out.println("Da sua thanh cong");
			}
		} catch (Exception e) {
			System.out.println("Loi sua sinh vien "+e.getMessage());
		}
		
	}

	@Override
	public void xoaSinhVien(int MaSV) {
		getCon();
		String sql = "DELETE FROM SinhVien WHERE MaSV=?";
	    try {
	        PreparedStatement pstm = cn.prepareStatement(sql);
	        pstm.setInt(1, MaSV);
	        int res = pstm.executeUpdate();
	        if (res>0) {
				System.out.println("Da xoa thanh cong");
			}
	    } catch (Exception e) {
	    	System.out.println("Loi xoa sinh vien "+e.getMessage());
	    }	
	}

	@Override
	public sinhvien[] hienThiSinhVien() {
		// TODO Auto-generated method stub
		getCon();
		String sql = """
		        SELECT MaSV, HoTen, NgaySinh, GioiTinh, Email, Lop.TenL
				FROM SinhVien
				JOIN Lop ON SinhVien.MaLop_FK = Lop.MaL
		    """;
		List<sinhvien> dssvien = new ArrayList<sinhvien>();
		try {
			Statement stm = cn.createStatement();
			ResultSet res = stm.executeQuery(sql);
			while (res.next()) {
				sinhvien sv = new sinhvien();
				sv.setMaSV(res.getInt(1));
				sv.setHoTen(res.getString(2));
				sv.setNgaySinh(res.getDate(3).toLocalDate());
				sv.setGioiTinh(res.getString(4));
				sv.setEmail(res.getString(5));
				sv.setMaLop_FK(res.getString(6));
				dssvien.add(sv);
				}
			cn.close();
		} catch (Exception e) {
			System.out.println("test"+e.getMessage());
		}
		return dssvien.toArray(new sinhvien[0]);
	}

	@Override
	public void timTheoTen(String key) {
		 getCon();
		 String sql = "SELECT * FROM SinhVien WHERE HoTen LIKE ?";
		 try {
			 PreparedStatement pstm = cn.prepareStatement(sql); 

			        pstm.setString(1, "%" + key + "%");
			        ResultSet rs = pstm.executeQuery();

			        while (rs.next()) {
			            System.out.println(rs.getInt("MaSV") + " | " + rs.getString("HoTen"));
			        }
			 
		} catch (Exception e) {
			System.out.println("Loi tim sinh vien "+e.getMessage());
		}
		
	}

	@Override
	public void timTheoKhoa(String khoa) {
		getCon();
		String sql = """
		        SELECT HoTen, Email, TenL, Lop.Khoa 
		        FROM SinhVien
		        JOIN Lop ON SinhVien.MaLop_FK = Lop.MaL
		        WHERE Lop.Khoa LIKE ?
		    """;
		 try{
		        PreparedStatement pstm = cn.prepareStatement(sql); 

		        pstm.setString(1, "%" + khoa + "%");
		        ResultSet rs = pstm.executeQuery();

		        while (rs.next()) {
		            System.out.println(
		                rs.getString("HoTen") + " | " +
		                rs.getString("Email") + " | " +
		                rs.getString("TenL")
		            );
		        }
		    } catch (Exception e) {
		    	System.out.println("Loi tim sinh vien "+e.getMessage());
		    }
		
	}

	@Override
	public void thongKe() {
		getCon();
		String sql = """
		        SELECT TenL, COUNT(SinhVien.MaSV) AS SoLuong
		        FROM Lop
		        LEFT JOIN SinhVien ON Lop.MaL = SinhVien.MaLop_FK
		        GROUP BY Lop.MaL, Lop.TenL
		    """;

		    try {
		         PreparedStatement pstm = cn.prepareStatement(sql);
		         ResultSet rs = pstm.executeQuery(); 

		        while (rs.next()) {
		            System.out.println(rs.getString("TenL") + ": " + rs.getInt("SoLuong") + " sinh viên");
		        }
		    } catch (Exception e) {
		        System.out.println("Loi thong ke"+e.getMessage());
		    }
	}

	

}
