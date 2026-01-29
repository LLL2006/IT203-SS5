import java.util.Scanner;

public class ThucHanh {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] mssvArray = new String[100];
        int count = 0;
        String regex = "B\\d{7}";
        int choice;
        do {
            System.out.println("""
              \n+------------ MENU ------------+
              | 1. Hiển thị                  |
              | 2. Thêm mới                  |
              | 3. Cập nhật                  |
              | 4. Xóa                       |
              | 5. Tìm kiếm                  |
              | 6. Thoát                     |
              +------------------------------+
                """);
            System.out.print("Nhập lựa chọn của bạn : ");

            while (!sc.hasNextInt()) {
                System.out.print("Vui lòng nhập số: ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine(); // Chống trôi lệnh

            switch (choice) {
                case 1:
                    if(count == 0) {
                        System.out.print("Danh sách hiện đang rỗng");
                    } else {
                        System.out.println("--- DANH SÁCH MSSV ---");
                        for (int i = 0; i < count; i++) {
                            System.out.printf("%d. %s\n", (i + 1), mssvArray[i]);
                        }
                    }
                    break;

                case 2:
                    if(count > 100) {
                        System.out.println("Danh sách đã đầy (tối đa 100)");
                    } else {
                        while(true) {
                            System.out.print("Nhập MSSV mới (Ví dụ: B2101234): ");
                            String s = sc.nextLine();
                            if(s.matches(regex)) {
                                mssvArray[count++] = s;
                                System.out.println("Thêm mới thành công");
                                break;
                            }
                            System.out.println("Sai định dạng! Yêu cầu nhập lại");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Nhập vị trí cần sửa (1 - " + count + "):");
                    int indexEdit = sc.nextInt() - 1;
                    sc.nextLine();
                    if(indexEdit >= 0 && indexEdit < count) {
                        while(true) {
                            System.out.print("Nhập MSSV cập nhật (Ví dụ: B2101234): ");
                            String sEdit = sc.nextLine();
                            if(sEdit.matches(regex)) {
                                mssvArray[indexEdit] = sEdit;
                                System.out.print("Cập nhật thành công");
                                break;
                            }
                            System.out.println("Sai định dạng! Yêu cầu nhập lại");
                        }
                    } else {
                        System.out.print("Vị trí không tồn tại trong mảng");
                    }
                    break;

                case 4:
                    System.out.print("Nhập MSSV cần xóa: ");
                    String sDelete = sc.nextLine();
                    int foundIndex = -1;
                    for (int i = 0; i < count; i++) {
                        if(mssvArray[i].equals(sDelete)) {
                            foundIndex = i;
                            break;
                        }
                    }
                    if (foundIndex != -1) {
                        for (int i = foundIndex; i < count - 1; i++) {
                            mssvArray[i] = mssvArray[i + 1];
                        }
                        mssvArray[count - 1] = null;
                        count--;
                        System.out.println("Đã xóa MSSV thành công");
                    } else {
                        System.out.println("Không tìm thấy MSSV này");
                    }
                    break;

                case 5:
                    System.out.print("Nhập chuỗi ký tự cần tìm: ");
                    String keyword = sc.nextLine().toLowerCase();
                    System.out.println("--- KẾT QUẢ TÌM KIẾM ---");
                    boolean found = false;
                    for (int i = 0; i < count; i++) {
                        if (mssvArray[i].toLowerCase().contains(keyword)) {
                            System.out.println(mssvArray[i]);
                            found = true;
                        }
                    }
                    if (!found) System.out.println("Không tìm thấy sinh viên nào");
                    break;

                case 6:
                    System.out.println("Đã thoát");
                    break;
                default:
                    System.out.println("Lựa chọn không phù hợp");
            }
        } while (choice != 6);
    }
}

