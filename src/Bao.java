public class Bao extends TaiLieu {
    private String ngayPhatHanh_141;

    public Bao(String ma_141, String nxb_141, int soBan_141, String ngayPhatHanh_141) {
        super(ma_141, nxb_141, soBan_141);
        this.ngayPhatHanh_141 = ngayPhatHanh_141;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Ngày phát hành: " + ngayPhatHanh_141);
    }
}
