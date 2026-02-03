import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

/**
 * Using an unweighted path, this program will show that Team 1 is better than Team 2 if it can trace a shortest path
 * to team 2 if Team 1 beat a team that eventually beat Team 2. If no path is found, it will state that there is no proof.
 * @author Nicholas Webb
 * @version 2024-03-15
 */
public class Exercise14_21 {

    /**
     * Default entry point to create the Graph from the file, and asks for user input to call printShortestPath.
     * @param args Not used
     */
    public static void main(String[] args) {
        String team1;
        String team2;
        Graph g = new Graph();
        Scanner input = new Scanner(System.in);

        Scanner graphFile = null;
        try {
            graphFile = new Scanner(new FileReader("nfl2020.txt"));

            String[] line;
            while (graphFile.hasNextLine()) {
                line = graphFile.nextLine().trim().split("\\s");
                String teamOne = line[1];
                String teamTwo = line[3];
                int teamOneScore = Integer.parseInt(line[2]);
                int teamTwoScore = Integer.parseInt(line[4]);

                if (teamOneScore > teamTwoScore) {
                    g.addEdge(teamOne, teamTwo, 1);
                } else {
                    g.addEdge(teamTwo, teamOne, 1);
                }
            }
        } catch (IOException e) {
            System.err.println("Issue with loading nfl2020.txt.");
        } finally {
            if (graphFile != null) graphFile.close();
        }

        System.out.println("Teams: ");
        g.vertexMap.forEach((key, value) -> { 
            System.out.print(String.format(key + " "));
            });
        System.out.print("\n\n");

        do {
            System.out.print("Input First Team that you think is better: ");
            team1 = input.nextLine().trim().toUpperCase();
        } while (!g.vertexMap.containsKey(team1));
        System.out.print("\n");

        do {
            System.out.print("Input Second Team that you think is worse: ");
            team2 = input.nextLine().trim().toUpperCase();
        } while (!g.vertexMap.containsKey(team2));
        System.out.print("\n");

        input.close();

        g.printShortestPath(team1, team2);
    }

    
}