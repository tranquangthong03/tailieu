public class Sach extends TaiLieu {
    private String tenTacGia_141;
    private int soTrang_141;

    public Sach(String ma_141, String nxb_141, int soBan_141, String tenTacGia_141, int soTrang_141) {
        super(ma_141, nxb_141, soBan_141);
        this.tenTacGia_141 = tenTacGia_141;
        this.soTrang_141 = soTrang_141;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.printf("Tác giả: %s, Số trang: %d%n", tenTacGia_141, soTrang_141);
    }
}
