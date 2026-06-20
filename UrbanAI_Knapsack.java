import java.util.*;

class Project {
    String name;
    int cost;    // weight
    int benefit; // value

    Project(String name, int cost, int benefit) {
        this.name = name;
        this.cost = cost;
        this.benefit = benefit;
    }
}

public class UrbanAI_Knapsack {

    /**
     * Solves 0/1 knapsack using DP and returns the selected projects and max benefit.
     */
    public static int knapsack(Project[] projects, int budget, List<Project> selected) {
        int n = projects.length;
        int[][] dp = new int[n + 1][budget + 1];

        // Build DP table
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= budget; w++) {
                if (projects[i - 1].cost <= w) {
                    dp[i][w] = Math.max(dp[i - 1][w],
                            dp[i - 1][w - projects[i - 1].cost] + projects[i - 1].benefit);
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        // Backtrack to find selected projects
        int w = budget;
        for (int i = n; i > 0 && w > 0; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                selected.add(projects[i - 1]);
                w -= projects[i - 1].cost;
            }
        }
        return dp[n][budget];
    }

    public static void main(String[] args) {
        // Sample smart city projects: (name, cost in M$, benefit in M$)
        Project[] projects = {
            new Project("Smart Traffic Lights", 3, 5),
            new Project("Solar Panels on Govt. Buildings", 4, 7),
            new Project("Public Wi-Fi Hotspots", 2, 4),
            new Project("EV Charging Stations", 5, 9),
            new Project("Smart Waste Management", 3, 6),
            new Project("Intelligent Street Lighting", 4, 5),
            new Project("Water Leak Detection Sensors", 2, 3)
        };

        int budget = 15; // total budget in million dollars

        List<Project> selected = new ArrayList<>();
        int maxBenefit = knapsack(projects, budget, selected);

        System.out.println("\\n=== UrbanAI - Smart City Infrastructure Optimization (0/1 Knapsack) ===");
        System.out.println("Total Budget: " + budget + " million dollars\\n");
        System.out.println("Selected Projects (Optimal Set):");
        int totalCost = 0;
        for (Project p : selected) {
            System.out.println("  - " + p.name + " | Cost: " + p.cost + "M$ | Benefit: " + p.benefit + "M$");
            totalCost += p.cost;
        }
        System.out.println("\\nTotal Cost  : " + totalCost + "M$");
        System.out.println("Total Benefit: " + maxBenefit + "M$");
    }
}
