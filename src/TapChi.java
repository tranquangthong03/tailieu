public class TapChi extends TaiLieu {
    private int soPhatHanh_141;
    private int thangPhatHanh_141;

    public TapChi(String ma_141, String nxb_141, int soBan_141, int soPhatHanh_141, int thangPhatHanh_141) {
        super(ma_141, nxb_141, soBan_141);
        this.soPhatHanh_141 = soPhatHanh_141;
        this.thangPhatHanh_141 = thangPhatHanh_141;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.printf("Số phát hành: %d, Tháng phát hành: %d%n", soPhatHanh_141, thangPhatHanh_141);
    }
}
