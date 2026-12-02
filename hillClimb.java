//
public class hillClimb {

    static final String[] names = { "BC", "AB", "SK", "MB", "ON", "QC", "NB", "NS", "PEI", "NL", "NU", "NT", "YT" };

    // main loop
    // decides which successor to pick
    // decide when to stop (two situations, could be good or bad)
    // Do we keep a running total of the action cost along the way.
    public static char[] hillClimbSearch(int[][] matrix, char[] state, char[] colours) {
        System.out.println("Hill Climb Start");
        char[] current = state.clone();

        // While current state is not a goal state
        while (!isGoal(matrix, current)) {
            // Get the successors
            char[][] nextCycle = successors(current, colours);

            // Set the lowest score to our current score
            int lowest = heuristic(matrix, current);
            char[] best = new char[state.length];
            // Find the one with the lowest score
            for (int i = 0; i < nextCycle.length; i++) {
                int nextCycleScore = heuristic(matrix, nextCycle[i]);

                if (nextCycleScore < lowest) {
                    best = nextCycle[i];
                    lowest = nextCycleScore;
                }
            }

            if (lowest == heuristic(matrix, current)) {
                // No goal found, plateau, break early.
                break;
            } else
                // Loop again with the new best state
                current = best;
        }

        if (heuristic(matrix, current) == 0) {
            System.out.println("Solution Was Found!");
            return current;
        } else {
            System.out.println("Solution Was Not Found...so sorry");
            System.out.println("Number of regions that share the same colour is: " + heuristic(matrix, current));
            return current;
        }
    }

    public static char[][] successors(char[] state, char[] colours) {
        char[][] result = new char[state.length * (colours.length - 1)][state.length];
        // use a counter to keep track of where we are in the result[]
        int counter = 0;
        // loop through each province
        for (int i = 0; i < state.length; i++) {
            char currentColour = state[i];
            // for each of the four colours
            for (int j = 0; j < colours.length; j++) {
                if (colours[j] == currentColour) {
                    continue;
                } else {
                    // clone the state before we change it
                    char[] newState = state.clone();
                    // change one province to a new colour and return that state
                    newState[i] = colours[j];
                    result[counter] = newState;
                    counter++;
                }
            }
        }
        return result;
    }

    public static boolean isGoal(int[][] matrix, char[] state) {
        return (heuristic(matrix, state) == 0);
    }

    // Returns the number of adjacent regions that share the same colour
    public static int heuristic(int[][] matrix, char[] state) {
        int matrixLength = matrix[0].length;
        int count = 0;
        for (int i = 0; i < matrixLength; i++) {
            for (int j = i + 1; j < matrixLength; j++) {
                if (matrix[i][j] == 1) {
                    // System.out.println("New Neighbour for: " + i + ": " + j);
                    if (state[i] == state[j]) {
                        count++;
                        // System.out.println("Matching colour found, count increased: " + count);
                    }
                }
            }
        }
        return count;
    }

    public static boolean isAllowed(char colour, char[] finalColours) {
        for (char c : finalColours) {
            if (c == colour) {
                return true;
            }
        }
        return false;
    }

    public static int cost(char[] state) {
        int total = 0;
        for (int i = 0; i < state.length; i++) {
            total += costConversion(state[i]);
        }
        return total;
    }

    public static int costConversion(char colour) {
        switch (colour) {
            case 'r':
                return 2;
            case 'b':
                return 1;
            case 'o':
                return 3;
            case 'j':
                return 5;
            default:
                throw new IllegalArgumentException("This input is not allowed: " + colour);
        }
    }

    public static void stateToString(char[] state) {
        System.out.println("{");
        for (int i = 0; i <= state.length - 1; i++) {
            if (i < state.length - 1) {
                System.out.println("Province: " + names[i] + " colour: " + state[i] + ", ");

            } else {
                System.out.println("Province: " + names[i] + " colour: " + state[i]);
            }
        }
        System.out.println("}");
        System.out.println("");
    }

    public static void main(String[] args) {
        if (args.length > 0) {
            try {
                int k = Integer.parseInt(args[0]);

                if (k > 4 || k <= 0) {
                    System.out.println("K must be between 1 and 4");
                    return;
                }

                int[][] adjacencyMatrix = {
                        // BCAB.SK.MB.ON.QC.NB.NS.PE.NL.NU.NT.YT
                        { 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1 }, // BC
                        { 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0 }, // AB
                        { 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0 }, // SK
                        { 0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 1, 0, 0 }, // MB
                        { 0, 0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0 }, // ON
                        { 0, 0, 0, 0, 1, 1, 1, 0, 0, 1, 0, 0, 0 }, // QC
                        { 0, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0 }, // NB
                        { 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0, 0 }, // NS
                        { 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0, 0 }, // PEI
                        { 0, 0, 0, 0, 0, 1, 0, 0, 0, 1, 0, 0, 0 }, // NL
                        { 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 1, 1, 0 }, // NU
                        { 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1 }, // NT
                        { 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1 } // YT
                };
                // BC AB SK MB ON QC NB NS PEI NL NU NT YT
                char[] initialState = { 'b', 'o', 'o', 'o', 'r', 'r', 'j', 'j', 'j', 'j', 'j', 'j', 'j' };

                char[] colours = { 'b', 'o', 'r', 'j' };
                char[] finalColours = new char[k];

                for (int i = 0; i < k; i++) {
                    finalColours[i] = colours[i];
                }

                char[] readyState = initialState.clone();
                for (int i = 0; i < initialState.length; i++) {
                    if (!isAllowed(readyState[i], finalColours)) {
                        readyState[i] = finalColours[0];
                    }
                }

                char[] finalState = hillClimbSearch(adjacencyMatrix, readyState, finalColours);
                stateToString(finalState);
                System.out.println("Cost is: " + cost(finalState));

            } catch (NumberFormatException nfe) {
                System.out.println("Please enter an integer value for k.");
            }
        } else {
            System.out.println("Usage: java hillClimb k (enter a value for k)");
        }

    }
}
