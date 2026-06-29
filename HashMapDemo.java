import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {
    public static void main(String[] args) {
        Map<String, Integer> journal = new HashMap<>();
        journal.put("Анна", 95);
        journal.put("Иван", 82);
        journal.put("Мария", 78);
        journal.put("Пётр", 90);
        journal.put("Елена", 88);

        System.out.println("Журнал успеваемости: " + journal);

        String name = "Иван";
        Integer grade = journal.get(name);
        if (grade != null) {
            System.out.println("Оценка студента " + name + ": " + grade);
        } else {
            System.out.println("Студент " + name + " не найден.");
        }

        String checkName = "Иван";
        if (journal.containsKey(checkName)) {
            System.out.println("Студент " + checkName + " есть в журнале.");
        } else {
            System.out.println("Студент " + checkName + " отсутствует.");
        }

        String removeName = "Пётр";
        journal.remove(removeName);
        System.out.println("После удаления " + removeName + ": " + journal);
    }
}