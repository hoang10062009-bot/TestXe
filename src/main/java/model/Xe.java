package model;

public class Xe {
    private String maXe;
    private String tenXe;
    private String hangXe;
    private int namSanXuat;
    private float giaBan;   // đơn vị: triệu đồng

    public Xe() {
    }

    public Xe(String maXe, String tenXe, String hangXe, int namSanXuat, float giaBan) {
        this.maXe = maXe;
        this.tenXe = tenXe;
        this.hangXe = hangXe;
        this.namSanXuat = namSanXuat;
        this.giaBan = giaBan;
    }

    public String getMaXe() { return maXe; }
    public void setMaXe(String maXe) { this.maXe = maXe; }
    public String getTenXe() { return tenXe; }
    public void setTenXe(String tenXe) { this.tenXe = tenXe; }
    public String getHangXe() { return hangXe; }
    public void setHangXe(String hangXe) { this.hangXe = hangXe; }
    public int getNamSanXuat() { return namSanXuat; }
    public void setNamSanXuat(int namSanXuat) { this.namSanXuat = namSanXuat; }
    public float getGiaBan() { return giaBan; }
    public void setGiaBan(float giaBan) { this.giaBan = giaBan; }
}
