import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class bai2 {
    public static void main(String[] args) {
        List<String> medicineList = new ArrayList<>();
        medicineList.add("Paracetamol");
        medicineList.add("Ibuprofen");
        medicineList.add("Panadol");
        medicineList.add("Paracetamol");
        medicineList.add("Aspirin");
        medicineList.add("Ibuprofen");

        System.out.println("Danh sách thuốc ban đầu: " + medicineList);

        List<String> uniqueMedicineList = getUniqueMedicineList(medicineList);

        System.out.println("Danh sách thuốc sau khi loại bỏ trùng lặp và sắp xếp: " + uniqueMedicineList);
    }

    public static List<String> getUniqueMedicineList(List<String> inputList) {
        List<String> uniqueList = new ArrayList<>();

        for (String medicine : inputList) {
            if (!uniqueList.contains(medicine)) {
                uniqueList.add(medicine);
            }
        }

        Collections.sort(uniqueList);

        return uniqueList;
    }
    public static List<String> getUniqueMedicineListUsingStream(List<String> inputList) {
        return inputList.stream()
                .distinct()
                .sorted()
                .toList();
    }
}