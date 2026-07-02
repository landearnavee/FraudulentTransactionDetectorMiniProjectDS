package detector;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import model.Transaction;

// Person 4: Detect fraud rings / cycles
public class CycleDetector
{
    public boolean detectCycle(String start, String target, Map<String, List<Transaction>> graph)
    {
        Set<String> visited = new HashSet<>();
        List<String> path = new ArrayList<>();
        boolean hasCycle = dfs(start, target, graph, visited, path);

        if (hasCycle)
        {
            path.add(target); // close the loop
            //System.out.println("🚨 Possible fraud ring detected: " + String.join(" -> ", path));
        }

        return hasCycle;
    }

    private boolean dfs(String curr, String target, Map<String, List<Transaction>> graph,
                        Set<String> visited, List<String> path)
    {
        if (curr.equals(target))
        {
            return true;
        }

        visited.add(curr);

        for (Transaction t : graph.getOrDefault(curr, Collections.emptyList()))
        {
            if (!visited.contains(t.getTo()))
            {
                path.add(curr);

                if (dfs(t.getTo(), target, graph, visited, path))
                {
                    return true;
                }

                path.remove(path.size() - 1); // backtrack
            }
        }
        return false;
    }
}

