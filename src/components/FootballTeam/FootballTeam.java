package components.FootballTeam;

/**
 * A football team with a roster of players.
 */
public interface FootballTeam extends FootballTeamKernel {

    /**
     * Reports whether the roster contains a player with the given name.
     *
     * @param name
     *            the name to match
     * @return whether a player with that name is on the roster
     */
    boolean hasPlayer(String name);

    /**
     * @param name
     *            name of player to find
     * @return player with the given name, or null if no such player exists
     */
    Player findPlayer(String name);

    /**
     * @param number
     *            jersey number of player to find
     * @return player with the given jersey number, or null if no such player
     *         exists
     */
    Player findPlayer(int number);
}
