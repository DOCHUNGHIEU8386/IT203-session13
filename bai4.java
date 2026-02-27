import java.util.LinkedList;

public class bai4 {
    private final LinkedList<String> patientQueue;

    public bai4() {
        patientQueue = new LinkedList<>();
    }

    public void patientCheckIn(String name) {
        patientQueue.addLast(name);
        System.out.println("Benh nhan " + name + " da duoc check-in (hang doi thuong)");
    }

    public void emergencyCheckIn(String name) {
        patientQueue.addFirst(name);
        System.out.println("*** CA CAP CUU KHAN CAP: Benh nhan " + name + " duoc uu tien len dau hang doi ***");
    }

    public void treatPatient() {
        if (patientQueue.isEmpty()) {
            System.out.println("Khong con benh nhan trong hang doi.");
            return;
        }

        String patient = patientQueue.removeFirst();
        System.out.println("Dang cap cuu: " + patient);
    }

    public boolean isEmpty() {
        return patientQueue.isEmpty();
    }

    public int getWaitingCount() {
        return patientQueue.size();
    }

    public void displayQueue() {
        System.out.println("Hang doi hien tai: " + patientQueue);
    }

    public static void main(String[] args) {
        bai4 phongCapCuu = new bai4();

        System.out.println("=== BAI 4: MO PHONG PHONG CAP CUU ===\n");

        phongCapCuu.patientCheckIn("A");
        phongCapCuu.displayQueue();
        System.out.println();

        phongCapCuu.patientCheckIn("B");
        phongCapCuu.displayQueue();
        System.out.println();

        phongCapCuu.emergencyCheckIn("C");
        phongCapCuu.displayQueue();
        System.out.println();

        System.out.println("=== BAC SI BAT DAU CHUA TRI ===\n");

        phongCapCuu.treatPatient();
        phongCapCuu.displayQueue();
        System.out.println();

        phongCapCuu.treatPatient();
        phongCapCuu.displayQueue();
        System.out.println();

        phongCapCuu.treatPatient();
        phongCapCuu.displayQueue();

        System.out.println("\nKet thuc ca truc. Con benh nhan khong? " +
                (phongCapCuu.isEmpty() ? "Het roi!" : "Con " + phongCapCuu.getWaitingCount()));
    }
}