import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        QuanLySach qls_141 = new QuanLySach();
        Scanner sc_141 = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhập tài liệu mới");
            System.out.println("2. Hiển thị tất cả tài liệu");
            System.out.println("3. Tìm kiếm theo loại");
            System.out.println("4. Tìm kiếm theo mã");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng: ");

            int chon_141 = sc_141.nextInt();
            sc_141.nextLine();

            switch (chon_141) {
                case 1 -> qls_141.nhapTaiLieu(sc_141);
                case 2 -> qls_141.hienThiTatCa();
                case 3 -> {
                    System.out.println("Chọn loại: 1-Sách, 2-Tạp chí, 3-Báo");
                    int loai_141 = sc_141.nextInt();
                    switch (loai_141) {
                        case 1 -> qls_141.timTheoLoai(Sach.class);
                        case 2 -> qls_141.timTheoLoai(TapChi.class);
                        case 3 -> qls_141.timTheoLoai(Bao.class);
                        default -> System.out.println("❗ Loại không hợp lệ!");
                    }
                }
                case 4 -> {
                    System.out.print("Nhập mã tài liệu cần tìm: ");
                    String maTim_141 = sc_141.nextLine();
                    qls_141.timTheoMa(maTim_141);
                }
                case 5 -> {
                    System.out.println("Thoát chương trình.");
                    sc_141.close();
                    return;
                }
                default -> System.out.println("❗ Lựa chọn không hợp lệ!");
            }
        }
    }
}
