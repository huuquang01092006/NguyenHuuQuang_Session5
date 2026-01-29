import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] MSSV = new String[100];
        int choice = 0;
        int current = 0;
        String regex = "^B\\d{7}$";
        do {
            System.out.print("""
                    ============ MENU ===========
                    1. Hiển thị
                    2. Thêm mới
                    3. Cập nhật
                    4. Xóa
                    5. Tìm kiếm
                    6. Thoát
                    =============================
                    
                    Nhập lựa chọn của bạn: 
                    """);
            choice = input.nextInt();
            switch (choice) {
                case 1:
                    if(current == 0){
                        System.out.println("Danh sách rỗng!");
                    }else{

                        System.out.println("========= Danh Sách Mã Sinh Viên =========");
                        for (int i = 0; i < current; i++) {
                            System.out.println(MSSV[i]);
                        }
                        System.out.println("==========================================");
                    }
                    break;
                case 2:
                    String newMssv;

                    do {
                        System.out.println("Nhập mã sinh viên mới: ");
                        newMssv = input.next();
                        if (newMssv.matches(regex)) {
                            MSSV[current] = newMssv;
                            System.out.println("MSSV hợp lệ! Thêm thành công");
                            current++;
                            break;
                        } else {
                            System.out.println("Sai định dạng!");
                        }
                    }while (true);
                    break;
                case 3:
                    System.out.println("Nhập vị trí MSSV cần sửa");
                    int index = input.nextInt();
                    if (index < 0 || index >= current) {
                        System.out.println("MSSV không tồn tại!");
                    }else {
                        do {
                            System.out.println("Nhập lại mã sinh viên: ");
                            newMssv = input.next();
                            if (newMssv.matches(regex)) {
                                MSSV[index] = newMssv;
                                System.out.println("MSSV hợp lệ! Sửa thành công");
                                break;
                            } else {
                                System.out.println("Sai định dạng!");
                            }
                        }while (true);
                    }
                    break;
                case 4:
                    System.out.println("Nhập MSSV cần xóa: ");
                    String deleteMssv = input.next();
                    int pos = -1;

                    for (int i = 0; i < current; i++) {
                        if (MSSV[i].equals(deleteMssv)) {
                            pos = i;
                            break;
                        }
                    }

                    if (pos == -1) {
                        System.out.println("MSSV không tồn tại!");
                    } else {
                        for (int i = pos; i < current - 1; i++) {
                            MSSV[i] = MSSV[i + 1];
                        }
                        current--;
                        System.out.println("Xóa thành công MSSV: " + deleteMssv);
                    }
                    break;

                case 5: break;
                case 6:
                    System.out.println("Thoát chương trình");
                    break;
                default:
                    System.out.println("Nhập không hợp lệ");

            }
        }while(choice != 6);
    }
}
