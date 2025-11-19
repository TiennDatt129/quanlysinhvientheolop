package qlysvtheolop;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


public class qlylop implements Iqlylop {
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
	public void ThemLop(lop l) {
		getCon();
		String sql = "insert into lop(MaL, TenL, Khoa) values (?, ?, ?)";
		try {
			PreparedStatement pstm = cn.prepareStatement(sql);
			pstm.setString(1, l.getMaLop());
			pstm.setString(2, l.getTenLop());
			pstm.setString(3, l.getKhoa());
			int res = pstm.executeUpdate();
			if (res>0) {
				System.out.println("Da them thanh cong");
			}
		} catch (Exception e) {
			System.out.println("Loi them lop "+e.getMessage());
		}
	}
	
	@Override
	public void SuaLop(lop l) {
		getCon();
		String sql = "UPDATE lop SET TenL=?, Khoa=? WHERE MaL=?";
		try {
			PreparedStatement pstm = cn.prepareStatement(sql);
			pstm.setString(1, l.getTenLop());
			pstm.setString(2, l.getKhoa());
			pstm.setString(3, l.getMaLop());
			int res = pstm.executeUpdate();
			if (res>0) {
				System.out.println("Da sua thanh cong");
			}
		} catch (Exception e) {
			System.out.println("Loi sua lop "+e.getMessage());
		}
	}

	@Override
	public void XoaLop(String MaL) {
		getCon();
		String sql = "delete from lop where MaL=? ";
		try {
			PreparedStatement pstm = cn.prepareStatement(sql);
			pstm.setString(1, MaL);
			int res = pstm.executeUpdate();
			if (res>0) {
				System.out.println("Da xoa thanh cong");
			}
		} catch (Exception e) {
			System.out.println("Loi xoa sach "+e.getMessage());
		}
		
	}

	@Override
	public lop[] getLop() {
		getCon();
		String sql = "select * from lop";
		List<lop> dslop = new ArrayList<lop>();
		try {
			Statement stm = cn.createStatement();
			ResultSet res = stm.executeQuery(sql);
			while (res.next()) {
				lop clas = new lop();
				clas.setMaLop(res.getString(1));
				clas.setTenLop(res.getString(2));
				clas.setKhoa(res.getString(3));
				dslop.add(clas);
				}
			cn.close();
		} catch (Exception e) {
			System.out.println("test"+e.getMessage());
		}

		return dslop.toArray(new lop[0]);
	}

	@Override
	public boolean exist(String MaL) {
		String sql = "SELECT MaL FROM Lop WHERE MaL = ?";
        try (
            PreparedStatement pstm = cn.prepareStatement(sql)) {
            pstm.setString(1, MaL);
            ResultSet rs = pstm.executeQuery();
            return rs.next();
        } catch (Exception e) {
            return false;
        }
	}
}
