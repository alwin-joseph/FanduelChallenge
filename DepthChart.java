package FanduelChallenge;
import java.util.*;


public class DepthChart {

    private final Map<String, List<Player>> chart = new HashMap<>();

    /**
     * Adds a player at a specific position and depth.
     */
    public void addPlayerToDepthChart(String position, Player player, int position_depth) {
        List<Player> players = chart.computeIfAbsent(position, k -> new ArrayList<>());

        if (position_depth < 0 || position_depth > players.size()) {
            throw new IndexOutOfBoundsException(
                "position_depth " + position_depth + " is out of range for position " + position
                + " (current size: " + players.size() + ")"
            );
        }
        players.add(position_depth, player);
    }

    /**
     * Adds a player to the end of the depth chart for the given position
     */
    public void addPlayerToDepthChart(String position, Player player) {
        List<Player> players = chart.computeIfAbsent(position, k -> new ArrayList<>());
        players.add(player);
    }


    /**
     * Removes a player at given position.
     */
    public Optional<Player> removePlayerFromDepthChart(String position, Player player) {
        List<Player> players = chart.get(position);

        if (players == null || !players.contains(player)) {
            System.out.println(player + " is not listed at position " + position);
            return Optional.empty();
        }

        players.remove(player);
        return Optional.of(player);
    }

    /**
     * Returns all players ranked below the given player at the given position.
     */
    public List<Player> getBackups(String position, Player player) {
        List<Player> players = chart.get(position);

        if (players == null) {
            return Collections.emptyList();
        }

        int index = players.indexOf(player);

        if (index == -1 || index == players.size() - 1) {
            // no backups
            return Collections.emptyList();
        }

        // subList view wrapped in new ArrayList
        return Collections.unmodifiableList(new ArrayList<>(players.subList(index + 1, players.size())));
    }

    /**
     * Prints all positions and players in the depth chart.
     */
    public void getFullDepthChart() {
        if (chart.isEmpty()) {
            System.out.println("Depth chart is empty.");
            return;
        }

        for (Map.Entry<String, List<Player>> entry : chart.entrySet()) {
            String position = entry.getKey();
            List<Player> players = entry.getValue();

            // Format player string eg: (#12 Tom Brady)
            StringJoiner sj = new StringJoiner(", ");
            for (Player p : players) {
                sj.add("(" + p + ")");
            }

            System.out.println(position + ": " + sj);
        }
    }

}