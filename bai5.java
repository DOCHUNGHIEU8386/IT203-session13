import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Objects;
import java.util.Scanner;

class Patient {
    private String id;
    private String fullName;
    private int age;
    private String diagnosis;

    public Patient(String id, String fullName, int age, String diagnosis) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
        this.diagnosis = diagnosis;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public void displayInfo() {
        System.out.printf("| ID : %s | FullName : %s | Age : %d | Diagnosis : %s |\n",
                id, fullName, age, diagnosis);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Patient patient = (Patient) o;
        return Objects.equals(id, patient.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

class PatientComparator implements Comparator<Patient> {
    @Override
    public int compare(Patient p1, Patient p2) {
        // So sánh tuổi giảm dần (người già lên trước)
        int ageCompare = Integer.compare(p2.getAge(), p1.getAge());

        if (ageCompare != 0) {
            return ageCompare;
        }

        return p1.getFullName().compareToIgnoreCase(p2.getFullName());
    }
}

public class bai5 {
    private ArrayList<Patient> patientList;
    private Scanner scanner;

    public bai5() {
        patientList = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public void showMenu() {
        System.out.println("\n=============================================");
        System.out.println("|            QUẢN LÝ HỒ SƠ BỆNH ÁN           |");
        System.out.println("=============================================");
        System.out.println("| 1. Tiếp nhận bệnh nhân                    |");
        System.out.println("| 2. Cập nhật chẩn đoán                     |");
        System.out.println("| 3. Xuất viện                              |");
        System.out.println("| 4. Sắp xếp danh sách bệnh nhân            |");
        System.out.println("| 5. Hiển thị danh sách bệnh nhân           |");
        System.out.println("| 6. Thoát                                  |");
        System.out.println("=============================================");
    }

    private boolean isIdExists(String id) {
        for (Patient patient : patientList) {
            if (patient.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    private Patient findPatientById(String id) {
        for (Patient patient : patientList) {
            if (patient.getId().equals(id)) {
                return patient;
            }
        }
        return null;
    }

    public void addPatient() {
        System.out.println("\n--- TIẾP NHẬN BỆNH NHÂN ---");

        String id;
        do {
            System.out.print("Nhập ID bệnh nhân: ");
            id = scanner.nextLine().trim();

            if (isIdExists(id)) {
                System.out.println("ID đã tồn tại! Vui lòng nhập ID khác.");
            }
        } while (isIdExists(id));

        System.out.print("Nhập tên bệnh nhân: ");
        String fullName = scanner.nextLine().trim();

        System.out.print("Nhập tuổi: ");
        int age = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Nhập chẩn đoán: ");
        String diagnosis = scanner.nextLine().trim();

        Patient patient = new Patient(id, fullName, age, diagnosis);
        patientList.add(patient);

        System.out.println(" Bệnh nhân đã được thêm thành công.");
    }

    public void updateDiagnosis() {
        System.out.println("\n--- CẬP NHẬT CHẨN ĐOÁN ---");

        System.out.print("Nhập ID bệnh nhân để cập nhật chẩn đoán: ");
        String id = scanner.nextLine().trim();

        Patient patient = findPatientById(id);

        if (patient == null) {
            System.out.println(" Không tìm thấy bệnh nhân với ID: " + id);
            return;
        }

        System.out.print("Nhập chẩn đoán mới: ");
        String newDiagnosis = scanner.nextLine().trim();

        patient.setDiagnosis(newDiagnosis);
        System.out.println(" Chẩn đoán đã được cập nhật.");
    }

    public void dischargePatient() {
        System.out.println("\n--- XUẤT VIỆN ---");

        System.out.print("Nhập ID bệnh nhân cần xuất viện: ");
        String id = scanner.nextLine().trim();

        Patient patient = findPatientById(id);

        if (patient == null) {
            System.out.println("Không tìm thấy bệnh nhân với ID: " + id);
            return;
        }

        patientList.remove(patient);
        System.out.println(" Bệnh nhân đã được xuất viện.");
    }

    public void sortPatients() {
        System.out.println("\n--- SẮP XẾP DANH SÁCH BỆNH NHÂN ---");

        if (patientList.isEmpty()) {
            System.out.println("Danh sách bệnh nhân trống.");
            return;
        }

        Collections.sort(patientList, new PatientComparator());

        System.out.println(" Danh sách bệnh nhân đã được sắp xếp.");
        System.out.println("(Theo tuổi giảm dần, nếu bằng tuổi thì theo tên A-Z)");
    }

    // Chức năng 5: Hiển thị danh sách
    public void displayPatients() {
        System.out.println("\n================== DANH SÁCH BỆNH NHÂN ==================");

        if (patientList.isEmpty()) {
            System.out.println("┃                                                    ┃");
            System.out.println("┃          Chưa có bệnh nhân trong danh sách         ┃");
            System.out.println("┃                                                    ┃");
        } else {
            System.out.println("=========================================================");
            for (Patient patient : patientList) {
                patient.displayInfo();
            }
            System.out.println("=========================================================");
            System.out.println("Tổng số bệnh nhân: " + patientList.size());
        }
    }

    private void initSampleData() {
        patientList.add(new Patient("123", "Nguyễn Văn A", 18, "Ngộ độc thực phẩm"));
        patientList.add(new Patient("456", "Nguyễn Văn B", 52, "Ung thư phổi"));
        sortPatients();
    }

    public void run() {
        initSampleData();

        int choice;
        do {
            showMenu();
            System.out.print("Chọn chức năng: ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case 1:
                        addPatient();
                        break;
                    case 2:
                        updateDiagnosis();
                        break;
                    case 3:
                        dischargePatient();
                        break;
                    case 4:
                        sortPatients();
                        break;
                    case 5:
                        displayPatients();
                        break;
                    case 6:
                        System.out.println(" Cảm ơn bạn đã sử dụng chương trình!");
                        break;
                    default:
                        System.out.println(" Chức năng không hợp lệ! Vui lòng chọn từ 1-6.");
                }
            } catch (NumberFormatException e) {
                System.out.println(" Vui lòng nhập số!");
                choice = 0;
            }

        } while (choice != 6);

        scanner.close();
    }

    public static void main(String[] args) {
        bai5 manager = new bai5();
        manager.run();
    }
}