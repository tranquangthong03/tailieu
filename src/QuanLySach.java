import java.util.ArrayList;
import java.util.Scanner;

public class QuanLySach {
    private ArrayList<TaiLieu> danhSach_141 = new ArrayList<>();

    public void nhapTaiLieu(Scanner sc_141) {
        System.out.println("Chọn loại tài liệu: 1-Sách, 2-Tạp chí, 3-Báo");
        int loai_141 = sc_141.nextInt(); sc_141.nextLine();

        System.out.print("Mã tài liệu: ");
        String ma_141 = sc_141.nextLine();
        System.out.print("Tên NXB: ");
        String nxb_141 = sc_141.nextLine();
        System.out.print("Số bản phát hành: ");
        int soBan_141 = sc_141.nextInt(); sc_141.nextLine();

        switch (loai_141) {
            case 1 -> {
                System.out.print("Tên tác giả: ");
                String tacGia_141 = sc_141.nextLine();
                System.out.print("Số trang: ");
                int soTrang_141 = sc_141.nextInt();
                danhSach_141.add(new Sach(ma_141, nxb_141, soBan_141, tacGia_141, soTrang_141));
            }
            case 2 -> {
                System.out.print("Số phát hành: ");
                int soPH_141 = sc_141.nextInt();
                System.out.print("Tháng phát hành: ");
                int thangPH_141 = sc_141.nextInt();
                danhSach_141.add(new TapChi(ma_141, nxb_141, soBan_141, soPH_141, thangPH_141));
            }
            case 3 -> {
                System.out.print("Ngày phát hành: ");
                String ngayPH_141 = sc_141.nextLine();
                danhSach_141.add(new Bao(ma_141, nxb_141, soBan_141, ngayPH_141));
            }
            default -> System.out.println("❗ Loại tài liệu không hợp lệ!");
        }
    }

    public void timTheoLoai(Class<?> loai_141) {
        for (TaiLieu tl_141 : danhSach_141) {
            if (tl_141.getClass() == loai_141) {
                tl_141.hienThiThongTin();
                System.out.println("-----------------");
            }
        }
    }

    public void timTheoMa(String ma_141) {
        boolean found_141 = false;
        for (TaiLieu tl_141 : danhSach_141) {
            if (tl_141.getMaTaiLieu().equalsIgnoreCase(ma_141)) {
                tl_141.hienThiThongTin();
                found_141 = true;
            }
        }
        if (!found_141) System.out.println("❗ Không tìm thấy tài liệu có mã: " + ma_141);
    }

    public void hienThiTatCa() {
        for (TaiLieu tl_141 : danhSach_141) {
            tl_141.hienThiThongTin();
            System.out.println("-----------------");
        }
    }
}
