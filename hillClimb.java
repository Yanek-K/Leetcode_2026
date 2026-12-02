/*
 *
 * hillClimb.java
 * 
 * Assignment 3
 * Comp 3711 - Applied Artificial Intelligence
 *
 * Student Name: Yanek Keshavjee
 * Student Number: T00678947
 *
 * A search program that uses hill-climbing search to find 
 * the best colouring for adjacent regions in a map with k colours.
 *
 */
public class hillClimb {

    static final String[] names = { "BC", "AB", "SK", "MB", "ON", "QC", "NB", "NS", "PEI", "NL", "NU", "NT", "YT" };

    /**
     * Performs the hill-climb search
     * 
     * @param matrix  The neighbour matrix array, built using the map of a country
     *                or region.
     * @param state   The state (or colour) of each region in a map.
     * @param colours All available colours to use to colour the map.
     * @return An array of colours that represents the final state of
     *         colourings for various regions of a map.
     */
    public static char[] hillClimbSearch(int[][] matrix, char[] state, char[] colours) {
        System.out.println("Hill Climb Start");
        char[] current = state.clone();

        // While current state is not a goal state
        while (!isGoal(matrix, current)) {
            // Get the successors (array of all possible colourings for each region)
            char[][] nextCycle = successors(current, colours);

            // Set the lowest score to the score of our current state
            int lowest = heuristic(matrix, current);
            char[] best = new char[state.length];

            // Find the next state with the lowest score
            for (int i = 0; i < nextCycle.length; i++) {
                int nextCycleScore = heuristic(matrix, nextCycle[i]);

                if (nextCycleScore < lowest) {
                    best = nextCycle[i];
                    lowest = nextCycleScore;
                }
            }

            if (lowest == heuristic(matrix, current)) {
                // No goal found, plateau, or local minimum, so break early.
                break;
            } else
                // Loop again with the new best state.
                // Try to find a better score
                current = best;
        }

        // If the heuristic is matched (no regions adjacent are the same colour), return
        // success
        if (heuristic(matrix, current) == 0) {
            System.out.println("Solution Was Found!");
            return current;
        } else {
            System.out.println("Solution Was Not Found...so sorry");
            System.out.println("Number of regions that share the same colour is: " + heuristic(matrix, current));
            return current;
        }
    }

    /**
     * Creates an array of arrays of successor states that represent all of the next
     * possible colourings
     * of a map based on the current state.
     * 
     * @param state   The state (or colour) of each region in a map.
     * @param colours All available colours to use to colour the map
     * @return A char[][] of all possible successor states
     */
    public static char[][] successors(char[] state, char[] colours) {
        char[][] result = new char[state.length * (colours.length - 1)][state.length];
        // use a counter to keep track of where we are in the result[]
        int counter = 0;

        // loop through each province to change its colour
        for (int i = 0; i < state.length; i++) {
            char currentColour = state[i];
            // for each of the available colours, if we can
            // use it, create a new successor state with that colour for that region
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
        // return the complete list of all possible successor states.
        return result;
    }

    /**
     * Returns true if the current state is a goal state
     * 
     * @param matrix The neighbour matrix array, built using the map of a country
     *               or region.
     * @param state  The state (or colour) of each region in a map.
     * @return True if the current state is a goal state
     */
    public static boolean isGoal(int[][] matrix, char[] state) {
        return (heuristic(matrix, state) == 0);
    }

    /**
     * Returns the number of adjacent regions that share the same colour.
     * 
     * @param matrix The neighbour matrix array, built using the map of a country
     *               or region.
     * @param state  The state (or colour) of each region in a map.
     * @return int number of adjacent regions that share the same colour
     */
    public static int heuristic(int[][] matrix, char[] state) {
        int matrixLength = matrix[0].length;
        int count = 0;
        for (int i = 0; i < matrixLength; i++) {
            for (int j = i + 1; j < matrixLength; j++) {
                if (matrix[i][j] == 1) {
                    if (state[i] == state[j]) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    /**
     * A helper function used to check that a colour is one of the allowed colours
     * 
     * @param colour       The colour we are checking to see if it is allowed
     * @param finalColours The colours that are currently allowed
     * @return True if the colour is allowed
     */
    public static boolean isAllowed(char colour, char[] finalColours) {
        for (char c : finalColours) {
            if (c == colour) {
                return true;
            }
        }
        return false;
    }

    /**
     * A helper function used to calculate the total cost of a state
     * 
     * @param state The state (or colour) of each region in a map.
     * @return int cost of the current state
     */
    public static int cost(char[] state) {
        int total = 0;
        for (int i = 0; i < state.length; i++) {
            total += costConversion(state[i]);
        }
        return total;
    }

    /**
     * A helper function used to convert a colour into a cost
     * 
     * @param colour A colour
     * @return int cost of the colour
     */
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

    /**
     * A helper function used to print out the state
     * 
     * @param state The state (or colour) of each region in a map.
     */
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
        // Get user input for k (number of colours to use)
        if (args.length > 0) {
            try {
                int k = Integer.parseInt(args[0]);

                // Validate user input
                if (k > 4 || k <= 0) {
                    System.out.println("K must be between 1 and 4");
                    return;
                }

                // The current map we are using
                // (Canada and its Provinces and Territories in this case).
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
                // The starting state, or colouring of each region
                // BC AB SK MB ON QC NB NS PEI NL NU NT YT
                char[] initialState = { 'b', 'o', 'o', 'o', 'r', 'r', 'j', 'j', 'j', 'j', 'j', 'j', 'j' };

                // All colours
                char[] colours = { 'b', 'o', 'r', 'j' };
                char[] finalColours = new char[k];

                // Create an array of available colours after user has selected k.
                for (int i = 0; i < k; i++) {
                    finalColours[i] = colours[i];
                }

                // Create a clone of the initial state and make sure it has only k colours
                char[] readyState = initialState.clone();
                for (int i = 0; i < initialState.length; i++) {
                    if (!isAllowed(readyState[i], finalColours)) {
                        readyState[i] = finalColours[0];
                    }
                }

                // Perform the hill climb search
                char[] finalState = hillClimbSearch(adjacencyMatrix, readyState, finalColours);

                // Print the final state
                stateToString(finalState);

                // Print the final cost
                System.out.println("Cost is: " + cost(finalState));

                // Catch and Print any errors from the user
            } catch (NumberFormatException nfe) {
                System.out.println("Please enter an integer value for k.");
            }
        } else {
            System.out.println("Usage: java hillClimb k (enter a value for k)");
        }

    }
}
