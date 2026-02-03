import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = null;
        int n;

        do {
            System.out.println("\n===== QUẢN LÝ ĐIỂM SINH VIÊN =====");
            System.out.println("1. Nhập danh sách sinh viên");
            System.out.println("2. Hiển thị danh sách sinh viên");
            System.out.println("3. Tìm kiếm sinh viên theo Học lực");
            System.out.println("4. Sắp xếp theo học lực giảm dần");
            System.out.println("5. Thoát");
            System.out.println("==================================");
            System.out.print("Chọn chức năng: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng sinh viên: ");
                    n = Integer.parseInt(sc.nextLine());
                    students = new Student[n];
                    for (int i = 0; i < n; i++) {
                        System.out.println("Nhập sinh viên thứ " + (i + 1) + ":");
                        String id;

                        do {
                            System.out.print("Nhập ID (SVxxx): ");
                            id = sc.nextLine();
                            if (!id.startsWith("SV") || id.length() != 5)
                                System.out.println("ID không đúng định dạng! Ví dụ: SV001");
                        } while (!id.startsWith("SV") || id.length() != 5);

                        System.out.print("Nhập tên: ");
                        String name = sc.nextLine();
                        System.out.print("Nhập điểm: ");
                        double score = Double.parseDouble(sc.nextLine());

                        students[i] = new Student(id, name, score);
                    }
                    break;

                case 2:
                    if (students == null) {
                        System.out.println("Danh sách trống!");
                    } else {
                        System.out.println("--- DANH SÁCH SINH VIÊN ---");
                        for (Student s : students) {
                            System.out.println(s.toString());
                        }
                    }
                    break;

                case 3:
                    if (students == null) {
                        System.out.println("Danh sách trống!");
                    } else {
                        System.out.print("Nhập học lực cần tìm (Gioi/Kha/Trung Binh): ");
                        String rankSearch = sc.nextLine();
                        boolean found = false;
                        for (Student s : students) {
                            if (s.getRank().equalsIgnoreCase(rankSearch)) {
                                System.out.println(s.toString());
                                found = true;
                            }
                        }
                        if (!found) System.out.println("Không có sinh viên nào hạng " + rankSearch);
                    }
                    break;

                case 4:
                    if (students == null) {
                        System.out.println("Danh sách trống!");
                    } else {
                        // Sắp xếp điểm giảm dần
                        for (int i = 0; i < students.length - 1; i++) {
                            for (int j = 0; j < students.length - 1 - i; j++) {
                                if (students[j].getScore() < students[j + 1].getScore()) {
                                    Student temp = students[j];
                                    students[j] = students[j + 1];
                                    students[j + 1] = temp;
                                }
                            }
                        }
                        System.out.println("Đã sắp xếp danh sách giảm dần theo học lực!");
                    }
                    break;

                case 5:
                    System.out.println("Thoát!");
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (true);
    }
}