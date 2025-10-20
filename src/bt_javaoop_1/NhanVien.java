package bt_javaoop_1;

public class NhanVien {
// - Tạo class NhanVien và các biến, hàm cho phù hợp để lưu lại thông tin nhân viên cơ bản (họ tên, tuổi,...)
// - Tạo class ThongTin để gọi lại thông tin nhân viên từ class NhanVien trên
    private String maNhanVien;
    private String tenNhanVien;
    private int tuoi;
    private String chucVu;
    private String phongBan;

    public NhanVien(String maNhanVien, String tenNhanVien, int tuoi, String chucVu, String phongBan){
        this.maNhanVien = maNhanVien;
        this.tenNhanVien = tenNhanVien;
        this.tuoi = tuoi;
        this.chucVu = chucVu;
        this.phongBan = phongBan;
    }

    public void showInfo(){
        System.out.println("Mã nhân viên: "+maNhanVien);
        System.out.println("Tên nhân viên: "+tenNhanVien);
        System.out.println("Tuoi: "+tuoi);
        System.out.println("Chuc Vu: "+chucVu);
        System.out.println("Phong Ban: "+phongBan);
    }

}
