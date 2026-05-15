package org.example.logic;
import org.example.core.Priority;
import java.util.HashMap;
import java.util.Map;

public class StatisticsService {
    public static void showStatistics(TaskManager manager) {

        Map<Priority, Integer> map = new HashMap<>();
        manager.getTasks().forEach(t ->
                map.put(t.getPriority(),
                        map.getOrDefault(t.getPriority(), 0) + 1)
        );
        map.forEach((k, v) -> System.out.println(k + ": " + v));
    }
}
