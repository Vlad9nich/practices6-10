import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.Map;

public class CollectionDemo {
    public static void main(String[] args) {
        List<String> studentsList = new ArrayList<>();
        studentsList.add("Анна");
        studentsList.add("Иван");
        studentsList.add("Мария");
        studentsList.add("Пётр");
        studentsList.add("Иван");
        System.out.println("Список студентов (с дубликатами): " + studentsList);

        Set<String> uniqueStudents = new HashSet<>(studentsList);
        System.out.println("Уникальные студенты: " + uniqueStudents);

        Map<String, Integer> grades = new HashMap<>();
        grades.put("Анна", 95);
        grades.put("Иван", 82);
        grades.put("Мария", 78);
        grades.put("Пётр", 90);

        System.out.println("Оценки студентов:");
        for (Map.Entry<String, Integer> entry : grades.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }
}