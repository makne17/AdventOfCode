import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<List<Integer>> treePosPerRow = new ArrayList<>();     
        List<Set<Integer>> treeLookupPerRow = new ArrayList<>();   
        

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            int x = 0;
            List<Integer> positions = new ArrayList<>();
            for (char c : line.toCharArray()) {
              if (c == '#') {
                  positions.add(x);
              }
              x++;
            }
            treePosPerRow.add(positions);
            treeLookupPerRow.add(new HashSet<>(positions));
        }

       System.out.println("Part 1: " + part1(treePosPerRow, treeLookupPerRow));
    }

    static int part1(List<List<Integer>> treePosPerRow, List<Set<Integer>> treeLookupPerRow) {
      int squareCount = 0;

      for(int row = 0; row < treePosPerRow.size(); row++) {
        var line = treePosPerRow.get(row);
        for(int leftIndex = 0; leftIndex < line.size(); leftIndex++) {
          for(int rightIndex = leftIndex + 1; rightIndex < line.size(); rightIndex++) {
            int leftCorner  = line.get(leftIndex);
            int rightCorner = line.get(rightIndex);
            int sideLength = rightCorner - leftCorner;
            if (row + sideLength >= treePosPerRow.size()) {
              break;
            }
            var bottomLine = treeLookupPerRow.get(row + sideLength);
            if (bottomLine.contains(leftCorner) && bottomLine.contains(rightCorner)) {
              squareCount++;
            }
          }
        }
      }
      return squareCount;
    }
}
