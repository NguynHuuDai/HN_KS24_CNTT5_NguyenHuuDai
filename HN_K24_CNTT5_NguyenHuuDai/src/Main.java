import java.util.Scanner;
import java.util.regex.Pattern;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] mssvList = new String[100];
        int size = 0;
        String regex = "^B\\d{7}$";
        int choice;
        do{
            System.out.println("\n===== MENU QUẢN LÝ MSSV =====");
            System.out.println("1. Hiển thị danh sách MSSV");
            System.out.println("2. Thêm MSSV mới");
            System.out.println("3. Cập nhật MSSV");
            System.out.println("4. Xóa MSSV");
            System.out.println("5. Tìm kiếm MSSV");
            System.out.println("0. Thoát");
            System.out.print("Nhập lựa chọn: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice){
                case 1:
                    if(size == 0){
                        System.err.println("Danh sách sinh viên hiện chưa có sinh viên nào");
                    }else{
                        for (int i = 0; i < size; i++){
                            System.out.println(mssvList[i]);
                        }
                    }
                    break;
                case 2:
                    if (size >= 100) {
                        System.err.println("Danh sách đã đầy, không thể thêm mới sinh viên");
                        break;
                    }

                    String newMSSV;
                    do {
                        System.out.print("Nhập MSSV mới (B + 7 chữ số): ");
                        newMSSV = sc.nextLine();

                    } while (!Pattern.matches(regex, newMSSV));

                    mssvList[size] = newMSSV;
                    size++;
                    System.out.println("Thêm MSSV thành công");
                    break;
                case 3:
                    if (size == 0) {
                        System.err.println("Danh sách sinh viên hiện chưa có sinh viên nào");
                        break;
                    }

                    System.out.print("Nhập vị trí cần sửa (1 - " + size + "): ");
                    int index = sc.nextInt();
                    sc.nextLine();

                    if (index < 1 || index > size) {
                        System.err.println("Index không hợp lệ");
                        break;
                    }

                    String updateMSSV;
                    do {
                        System.out.print("Nhập MSSV mới: ");
                        updateMSSV = sc.nextLine();
                    } while (!Pattern.matches(regex, updateMSSV));

                    mssvList[index - 1] = updateMSSV;
                    System.out.println("Cập nhật thành công");
                    break;
                case 4:
                    if(size == 0){
                        System.err.println("Danh sách sinh viên hiện chưa có sinh viên nào");
                        break;
                    }
                    System.out.println("Nhập MSSV cần xóa");
                    String deleteMSSV = sc.nextLine();

                    int pos = -1;
                    for (int i = 0; i < size; i++){
                        if (mssvList[i].equals(deleteMSSV)) {
                            pos = i;
                            break;
                        }
                    }
                    if(pos == -1){
                        System.out.println("Không tìm thấy mã sinh viên");
                    }else{
                        for (int i = pos; i < size; i ++){
                            mssvList[i] = mssvList[i + 1];
                        }
                        mssvList[size - 1]= null;
                        size--;
                        System.out.println("Đã xóa mã sinh viên thành cồng");
                    }

                    break;
                case 5:
                    if(size == 0){
                        System.err.println("Danh sách sinh viên hiện chưa có sinh viên nào");
                        break;
                    }
                    int post = -1;
                    System.out.println("Nhập vào mã sinh viên cần tìm kiếm");
                    String searchMSSV = sc.nextLine().toLowerCase();
                    for (int i = 0; i <size; i++){
                        if(mssvList[i].toLowerCase().equals(searchMSSV)){
                            post = i;
                        }
                    }
                    if (post == -1){
                        System.err.println("Không tìm thấy mã sinh viên trong mảng");
                    }else {
                        System.out.println("Mã sinh viên tìm thấy :" + mssvList[post]);
                    }
                    break;

                case 0:
                    System.out.println("Thoát chương trình");
                    break;
                default:
                    System.err.println("Lựa chọn của bạn không hợp lệ vui lòng nhập lại");
                    break;

            }
        }while (choice != 0);
    }
}