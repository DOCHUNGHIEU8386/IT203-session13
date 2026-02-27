import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class bai3 {

    public static void main(String[] args) {

        List<Integer> internalDeptPatients = Arrays.asList(101, 102, 105);
        List<Integer> surgicalDeptPatients = Arrays.asList(102, 105, 108);

        System.out.println("=== TEST CASE 1: Integer IDs ===");
        System.out.println("Khoa Nội: " + internalDeptPatients);
        System.out.println("Khoa Ngoại: " + surgicalDeptPatients);

        List<Integer> commonIntegerPatients = findCommonPatients(internalDeptPatients, surgicalDeptPatients);
        System.out.println("Bệnh nhân khám cả hai khoa: " + commonIntegerPatients);

        List<String> internalDeptHealthIns = Arrays.asList("DN01", "DN02", "DN03");
        List<String> surgicalDeptHealthIns = Arrays.asList("DN02", "DN04");

        System.out.println("\n=== TEST CASE 2: String Health Insurance Codes ===");
        System.out.println("Khoa Nội: " + internalDeptHealthIns);
        System.out.println("Khoa Ngoại: " + surgicalDeptHealthIns);

        List<String> commonStringPatients = findCommonPatients(internalDeptHealthIns, surgicalDeptHealthIns);
        System.out.println("Bệnh nhân khám cả hai khoa: " + commonStringPatients);
    }

    public static <T> List<T> findCommonPatients(List<T> listA, List<T> listB) {
        List<T> commonPatients = new ArrayList<>();

        for (T patient : listA) {
            if (listB.contains(patient)) {
                if (!commonPatients.contains(patient)) {
                    commonPatients.add(patient);
                }
            }
        }

        return commonPatients;
    }

    public static <T> List<T> findCommonPatientsV2(List<T> listA, List<T> listB) {
        List<T> commonPatients = new ArrayList<>(listA);

        commonPatients.retainAll(listB);

        return commonPatients;
    }

    public static <T> List<T> findCommonPatientsV3(List<T> listA, List<T> listB) {
        return listA.stream()
                .filter(listB::contains)
                .distinct()
                .toList();
    }
}