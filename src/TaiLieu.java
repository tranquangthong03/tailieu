public class TaiLieu {
    private String maTaiLieu_141;
    private String tenNXB_141;
    private int soBanPhatHanh_141;

    public TaiLieu() {}

    public TaiLieu(String maTaiLieu_141, String tenNXB_141, int soBanPhatHanh_141) {
        this.maTaiLieu_141 = maTaiLieu_141;
        this.tenNXB_141 = tenNXB_141;
        this.soBanPhatHanh_141 = soBanPhatHanh_141;
    }

    public String getMaTaiLieu() { return maTaiLieu_141; }
    public void setMaTaiLieu(String maTaiLieu_141) { this.maTaiLieu_141 = maTaiLieu_141; }

    public String getTenNXB() { return tenNXB_141; }
    public void setTenNXB(String tenNXB_141) { this.tenNXB_141 = tenNXB_141; }

    public int getSoBanPhatHanh() { return soBanPhatHanh_141; }
    public void setSoBanPhatHanh(int soBanPhatHanh_141) { this.soBanPhatHanh_141 = soBanPhatHanh_141; }

    public void hienThiThongTin() {
        System.out.printf("Mã: %s, NXB: %s, Số bản phát hành: %d%n",
                maTaiLieu_141, tenNXB_141, soBanPhatHanh_141);
    }
}
