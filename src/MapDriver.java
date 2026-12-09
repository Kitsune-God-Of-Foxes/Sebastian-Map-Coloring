import java.util.Scanner;
public class MapDriver {
    public static Node find(Node current, String name) {
        // TODO 2: Return the named reachable Node, or null.
        
        int i = 0;
        current.setVisited(true);
            if (current.getName().equals(name)){
                return current;
            }
            while (i < current.getNeighborCount()){
            if (current.getNeighbor(i).getName().equals(name)){
                current.getNeighbor(i).setVisited(true);
                return current.getNeighbor(i);
                
            }
            i += 1;
            }
            String name2 = null;
            while (i < current.getNeighborCount()){
            if (current.getNeighbor(i).isVisited() == false)
            {
                current.getNeighbor(i).setVisited(true);
                name2 = find(current.getNeighbor(i), name).getName();
                if (name.equals(name2)){
                    return current.getNeighbor(i);
                }
            }
            else{
                i += 1;
            }
            }
            
            
        
        return null;
    }

    public static void clearVisited(Node current) {
        // TODO 3: Clear search visit marks throughout the graph, starting from current.
    int i = 0;
    while (i < current.getNeighborCount()){
        if (current.getNeighbor(i).isVisited()){
            clearVisited(current.getNeighbor(i));
            current.getNeighbor(i).setVisited(false);
        }
        i += 1;
    }
    }

    public static Node build(MAP map) {
        Node start = null;
        while (map.hasNext()) {
            Scanner scanner = new Scanner(map.next());

            String firstName = scanner.next();
            scanner.next();
            String secondName = scanner.next();
            scanner.close();
            // TODO 4: Connect both regions, using one Node object per region.
            Node first = null;
            Node second = null;

            if (start == null) start = first;
        }
        return start;
    }

    public static void printColors(Node current) {
        // TODO 5: Use recursion to print each region once: name: color -> neighbors.
    }

    /** Supplied driver. Complete only the numbered TODOs above and in Solver.java. */
    public static void main(String[] args) {
        try {
            if (args.length != 2 || (!args[0].equals("build") && !args[0].equals("four")))
                throw new IllegalArgumentException("Usage: ./run.sh build|four maps/practice.txt");
            MAP map = new MAP(args[1]);
            Node start = build(map);
            boolean solved = true;
            if (args[0].equals("four")) solved = Solver.fourColor(start);
            clearVisited(start);
            printColors(start);
            clearVisited(start);
            if (!solved) System.err.println("Solver returned false.");
        } catch (StackOverflowError ex) {
            fail("A recursive method did not stop. Check base cases and visit marks.");
        } catch (Exception ex) {
            fail(ex.getMessage());
        }
    }
    private static void fail(String message) {
        System.err.println("STOPPED: " + message);
        System.err.println("Fix the problem, then run again.");
        System.exit(1);
    }
}
