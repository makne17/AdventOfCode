import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String instructions = "";
        String waypoints = "roygbv";

        if (scanner.hasNextLine()) {
            instructions = scanner.nextLine();
        }
        
        System.out.println("Part 1: " + part1(instructions, waypoints));
        System.out.println("Part 2: " + part2(instructions, waypoints));
    }

    static long part1(String instructions, String waypoints) {
        long movements = 0;
        int curPos = 0;
        for (char nextWaypoint : instructions.toCharArray()) {
          do {
              curPos = (curPos + 1) % waypoints.length();
              movements++;
          } while (waypoints.charAt(curPos) != nextWaypoint);
        }

        return movements;
    }

    static long part2(String instructions, String waypoints) {        
        int curPos = 0;
        StringBuilder newInstructions = new StringBuilder();
        Map<Character, Integer> counts = new HashMap<>();

        for (char c : instructions.toCharArray()) {
          counts.merge(c, 1, Integer::sum);
        }
        
        for (int i = 0; i < waypoints.length(); i++) {
          char curWaypoint = waypoints.charAt(curPos);
          int count = counts.getOrDefault(curWaypoint, 0);
          newInstructions.append(String.valueOf(curWaypoint).repeat(count));
          curPos = (curPos + waypoints.length() - 1) % waypoints.length();
        }

        return part1(newInstructions.toString(), waypoints);
    }
}
