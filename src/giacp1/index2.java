package giacp1;
import java.util.InputMismatchException;
import java.util.Scanner;

public class index2 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        printTitle();

        while (true) {
            printSection("NHẬP DỮ LIỆU CẦN TÍNH");

            double LNSTCTM = inputDouble(sc, "▶ Nhập LNSTCTM:");
            double KLCPDNY = inputDouble(sc, "▶ Nhập KLCP đang niêm yết:");
            double EPScb = LNSTCTM / KLCPDNY;
            printResult("EPScb (Lợi nhuận trên mỗi cổ phiếu cơ bản)", EPScb);

            double EPSpl = inputDouble(sc, "▶ Nhập EPSpl:");
            printResult("EPSpl (Lãi quy giảm trên mỗi cổ phiếu)", EPSpl);

            double TGCP = inputDouble(sc, "▶ Nhập thị giá cổ phiếu:");
            double P_E = TGCP / EPSpl;
            printResult("P/E (Hệ số giá trên lợi nhuận 1 cổ phiếu)", P_E);

            double DTNCT = inputDouble(sc, "▶ Nhập DTNCT (Doanh thu năm gần nhất):");
            double DTNTD = inputDouble(sc, "▶ Nhập DTNTD (Doanh thu năm trước đó):");
            double ptTangtruong = ((DTNCT - DTNTD)/DTNTD) * 100;
            printResult("% Tăng trưởng doanh thu", ptTangtruong);

            double PEG = P_E / ptTangtruong;
            printResult("PEG (P/E chia tăng trưởng)", PEG);
            System.out.println(PEG >= 1 ? "✅ PEG >= 1: Tốt\n" : "⚠️ PEG < 1: Không tốt\n");

            double BVPS = inputDouble(sc, "▶ Nhập giá trị sổ sách công ty (BVPS):");
            double P_B = TGCP / BVPS;
            printResult("P/B (Giá cổ phiếu so với giá trị sổ sách)", P_B);
            System.out.println("* ℹ️ P/B hợp lý từ 1~3. Quá cao có thể định giá đắt.\n");

            double TTSDN = inputDouble(sc, "▶ Nhập tổng tài sản doanh nghiệp:");
            double ROA = (LNSTCTM / TTSDN) * 100;
            printResult("ROA (Tỷ suất lợi nhuận trên tài sản)", ROA);
            System.out.println(ROA > 10 ? "✅ ROA > 10%: Tốt\n" : "⚠️ ROA < 10%: Kém\n");

            double VCCSH = inputDouble(sc, "▶ Nhập vốn chủ sở hữu:");
            double ROE = (LNSTCTM / VCCSH) * 100;
            printResult("ROE (Tỷ suất lợi nhuận trên vốn chủ sở hữu)", ROE);
            System.out.println((ROE >= 10) ? "✅ ROE 10% ~ 15%: Tốt\n" : "⚠️ ROE thấp hơn 10% ~ 15%: Không tốt\n");

            double ROS = (LNSTCTM / DTNCT) * 100;
            printResult("ROS (Lợi nhuận trên doanh thu)", ROS);

            double tongno = inputDouble(sc, "▶ Nhập tổng nợ công ty:");
            double DAR = 100 * (tongno / TTSDN);
            printResult("DAR (Tỷ lệ nợ trên tổng tài sản)", DAR);
            System.out.println("* ℹ️ Nợ càng thấp càng tốt, công ty tự chủ cao.\n");

            double nonganhan = inputDouble(sc, "▶ Nhập nợ ngắn hạn:");
            double nodaihan = tongno - nonganhan;
            printResult("Nợ dài hạn", nodaihan);

            double ROIC = (LNSTCTM / (VCCSH + nodaihan)) * 100;
            printResult("ROIC (Lợi nhuận thực tế trên vốn kinh doanh)", ROIC);

            printLine();
            System.out.println("Bạn có muốn tiếp tục?");
            System.out.println("👉 1. Có     👉 0. Không (Thoát chương trình)");
            int choice = inputInt(sc);
            if (choice == 0) {
                System.out.println("\n🎯 Kết thúc chương trình. Cảm ơn bạn đã sử dụng!");
                break;
            }
        }

        sc.close();
    }

    // Hàm nhập số thực an toàn
    public static double inputDouble(Scanner sc, String message) {
        while (true) {
            try {
                System.out.println(message);
                return sc.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("❌ Sai định dạng! Nhập số bằng dấu '.' (ví dụ: 12345.67)");
                sc.next(); // clear lỗi
            }
        }
    }

    // Hàm nhập số nguyên an toàn
    public static int inputInt(Scanner sc) {
        while (true) {
            try {
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("❌ Sai định dạng! Nhập số nguyên 0 hoặc 1.");
                sc.next(); // clear lỗi
            }
        }
    }

    // Hàm in kết quả đẹp
    public static void printResult(String label, double value) {
        System.out.printf("🔹 %s: %.2f%n", label, value);
    }

    // Hàm in tiêu đề chương trình
    public static void printTitle() {
        System.out.println("========================================");
        System.out.println("     📈 CHƯƠNG TRÌNH TÍNH CHỈ SỐ CỔ PHIẾU 📈");
        System.out.println("========================================");
    }

    // Hàm in phân nhóm
    public static void printSection(String title) {
        System.out.println("\n🔻 " + title);
        printLine();
    }

    // Hàm in đường gạch ngang
    public static void printLine() {
        System.out.println("----------------------------------------");
    }
}
