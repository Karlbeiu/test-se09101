import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class StudentManager {
    private final List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        if (findStudentById(student.getId()).isPresent()) {
            System.out.println("Loi: ma sinh vien da ton tai.");
            return;
        }
        students.add(student);
        System.out.println("Da them sinh vien.");
    }

    public Optional<Student> findStudentById(String id) {
        String normalized = id.trim().toLowerCase();
        return students.stream()
                .filter(s -> s.getId().trim().toLowerCase().equals(normalized))
                .findFirst();
    }

    public void updateStudent(String id, String name, int age, String major) {
        Optional<Student> studentOpt = findStudentById(id);
        if (studentOpt.isEmpty()) {
            System.out.println("Khong tim thay sinh vien.");
            return;
        }
        Student student = studentOpt.get();
        student.setName(name);
        student.setAge(age);
        student.setMajor(major);
        System.out.println("Da cap nhat thong tin sinh vien.");
    }

    public void removeStudent(String id) {
        Optional<Student> studentOpt = findStudentById(id);
        if (studentOpt.isEmpty()) {
            System.out.println("Khong tim thay sinh vien.");
            return;
        }
        students.remove(studentOpt.get());
        System.out.println("Da xoa sinh vien.");
    }

    public void listStudents() {
        if (students.isEmpty()) {
            System.out.println("Danh sach sinh vien rong.");
            return;
        }
        students.sort(Comparator.comparing(Student::getId, String.CASE_INSENSITIVE_ORDER));
        System.out.println("--- Danh sach sinh vien ---");
        students.forEach(System.out::println);
    }

    public void searchStudent(String keyword) {
        String key = keyword.trim().toLowerCase();
        List<Student> found = new ArrayList<>();
        for (Student student : students) {
            if (student.getId().toLowerCase().contains(key)
                    || student.getName().toLowerCase().contains(key)
                    || student.getMajor().toLowerCase().contains(key)) {
                found.add(student);
            }
        }
        if (found.isEmpty()) {
            System.out.println("Khong tim thay sinh vien phu hop.");
            return;
        }
        System.out.println("--- Ket qua tim kiem ---");
        found.forEach(System.out::println);
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            printMenu();
            System.out.print("Lua chon cua ban: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> addStudentInteractive(scanner);
                case "2" -> updateStudentInteractive(scanner);
                case "3" -> removeStudentInteractive(scanner);
                case "4" -> listStudents();
                case "5" -> searchStudentInteractive(scanner);
                case "0" -> {
                    System.out.println("Thoat chuong trinh.");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Lua chon khong hop le. Vui long chon lai.");
            }
            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("=== Quan ly sinh vien ===");
        System.out.println("1. Them sinh vien");
        System.out.println("2. Cap nhat thong tin sinh vien");
        System.out.println("3. Xoa sinh vien");
        System.out.println("4. Hien thi danh sach sinh vien");
        System.out.println("5. Tim kiem sinh vien");
        System.out.println("0. Thoat");
    }

    private void addStudentInteractive(Scanner scanner) {
        System.out.print("Nhap ma sinh vien: ");
        String id = scanner.nextLine().trim();
        System.out.print("Nhap ten sinh vien: ");
        String name = scanner.nextLine().trim();
        int age = readInt(scanner, "Nhap tuoi: ");
        System.out.print("Nhap nganh: ");
        String major = scanner.nextLine().trim();
        addStudent(new Student(id, name, age, major));
    }

    private void updateStudentInteractive(Scanner scanner) {
        System.out.print("Nhap ma sinh vien can cap nhat: ");
        String id = scanner.nextLine().trim();
        if (findStudentById(id).isEmpty()) {
            System.out.println("Khong tim thay sinh vien voi ma nay.");
            return;
        }
        System.out.print("Nhap ten moi: ");
        String name = scanner.nextLine().trim();
        int age = readInt(scanner, "Nhap tuoi moi: ");
        System.out.print("Nhap nganh moi: ");
        String major = scanner.nextLine().trim();
        updateStudent(id, name, age, major);
    }

    private void removeStudentInteractive(Scanner scanner) {
        System.out.print("Nhap ma sinh vien can xoa: ");
        String id = scanner.nextLine().trim();
        removeStudent(id);
    }

    private void searchStudentInteractive(Scanner scanner) {
        System.out.print("Nhap tu khoa tim kiem (ma, ten, nganh): ");
        String keyword = scanner.nextLine().trim();
        searchStudent(keyword);
    }

    private int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Gia tri khong hop le. Vui long nhap so nguyen.");
            }
        }
    }
}
