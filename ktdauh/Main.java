package Main;
import ktdauh.Student;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Student[] students;
    static int n = 0;

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== QUẢN LÝ ĐIỂM SINH VIÊN =====");
            System.out.println("1. Nhập danh sách sinh viên");
            System.out.println("2. Hiển thị danh sách sinh viên");
            System.out.println("3. Tìm kiếm sinh viên theo Học lực");
            System.out.println("4. Sắp xếp theo học lực giảm dần");
            System.out.println("5. Thoát");
            System.out.println("==================================");
            System.out.print("Chọn chức năng: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    inputStudents();
                    break;
                case 2:
                    showStudents();
                    break;
                case 3:
                    searchByRank();
                    break;
                case 4:
                    sortByScoreDesc();
                    System.out.println(" Đã sắp xếp xong!");
                    break;
                case 5:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println(" Chọn sai chức năng!");
            }
        } while (choice != 5);
    }

    static void inputStudents() {
        System.out.print("Nhập số lượng sinh viên: ");
        n = sc.nextInt();
        sc.nextLine();

        students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("👉 Nhập sinh viên thứ " + (i + 1));
            Student st = new Student();

            while (true) {
                System.out.print("Mã SV: ");
                String id = sc.nextLine();
                if (id.matches("^SV\\d{3}$")) {
                    st.setId(id);
                    break;
                } else {
                    System.out.println(" Sai định dạng (VD: SV001)");
                }
            }

            System.out.print("Họ tên: ");
            st.setName(sc.nextLine());

            System.out.print("Điểm TB: ");
            st.setScore(sc.nextDouble());
            sc.nextLine();

            students[i] = st;
        }
    }

    static void showStudents() {
        if (students == null || n == 0) {
            System.out.println(" Danh sách trống!");
            return;
        }
        for (Student st : students) {
            System.out.println(st);
        }
    }

    static void searchByRank() {
        System.out.print("Nhập học lực cần tìm (Gioi/Kha/Trung Binh): ");
        String rank = sc.nextLine();

        boolean found = false;
        for (Student st : students) {
            if (st.getRank().equalsIgnoreCase(rank)) {
                System.out.println(st);
                found = true;
            }
        }

        if (!found) {
            System.out.println(" Không tìm thấy sinh viên phù hợp!");
        }
    }

    static void sortByScoreDesc() {
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (students[i].getScore() < students[j].getScore()) {
                    Student temp = students[i];
                    students[i] = students[j];
                    students[j] = temp;
                }
            }
        }
    }
}
