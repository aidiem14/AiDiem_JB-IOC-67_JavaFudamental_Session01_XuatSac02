package XuatSac02;
import java.util.Scanner;

public class TinhQuangDuongDiDuoc {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        //Nhập vận tốc
        System.out.print("Vận tốc (Không nhỏ hơn 0) = ");
        int vanToc = sc.nextInt();

        //Nhập thời gian
        System.out.print("Thời gian (Không nhỏ hơn 0) = ");
        float thoiGian = sc.nextFloat();

        //Tính quãng đường đi được
        float quangDuong = vanToc * thoiGian;

        //In ra kết quả
        System.out.printf("Quãng đường = %.0f (km)", quangDuong);

        sc.close();
    }
}
