package components.FootballTeam;

import components.standard.Standard;

/**
 * Kernel interface for the FootballTeam type.
 */
public interface FootballTeamKernel extends Standard<FootballTeam> {

    /**
     * Adds a player to the front of {@code this}.
     *
     * @param player
     *            player to add
     * @requires no existing player has the same name
     * @updates {@code this}
     * @ensures hasPlayer(player.getName())
     */
    void addPlayer(Player player);

    /**
     * Removes a player from the team.
     *
     * @param name
     *            name of player to remove
     * @updates {@code this}
     * @requires hasPlayer(name)
     * @ensures !hasPlayer(name)
     * @return the player with the given name
     */
    Player removePlayer(String name);

    /**
     * Returns the player at the given roster index.
     *
     * @param index
     *            the zero-based roster index
     * @return the player at index
     * @requires 0 <= index and index < |this|
     * @ensures playerAt = this[index]
     */
    Player playerAt(int index);

    /**
     * Returns the number of players on the team.
     *
     * @return size of FootballTeam
     * @ensures size = |this|
     */
    int size();
}
