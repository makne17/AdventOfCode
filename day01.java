import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> lines = new ArrayList<>();

        while (scanner.hasNextLine()) {
            lines.add(scanner.nextLine());
        }

        Map<Integer, Integer> counts = new HashMap<>();
        for (String line : lines) {
          counts.merge(Integer.parseInt(line), 1, Integer::sum);
        } 

        System.out.println("Part 1: " + part1(counts));
        System.out.println("Part 2: " + part2(counts));
    }

    static long part1(Map<Integer, Integer> counts) {
        return counts.entrySet().stream()
          .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
          .limit(3)
          .mapToLong(Map.Entry::getKey)
          .reduce(1L, (a, b) -> a * b);
    }

    static long part2(Map<Integer, Integer> counts) {
        return counts.entrySet().stream()
          .sorted(Map.Entry.comparingByValue())
          .limit(3)
          .mapToLong(Map.Entry::getKey)
          .reduce(1L, (a, b) -> a * b);
    }
}
