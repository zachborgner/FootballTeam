package components.FootballTeam;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.FootballTeam.Player.Position;

/**
 * Tests the FootballTeam1 class.
 */
public class FootballTeam1Test {

    /**
     * Tests the constructor of the FootballTeam1 class.
     */
    @Test
    public void testConstructor() {
        FootballTeam team = new FootballTeam1();

        assertEquals(0, team.size());
        assertEquals(false, team.hasPlayer("Jeremiah Smith"));
    }

    /**
     * Tests transferFrom.
     */
    @Test
    public void testTransferFrom() {
        FootballTeam team1 = new FootballTeam1();
        FootballTeam team2 = new FootballTeam1();

        Player player1 = new Player("John", 1, Position.Quarterback);
        Player player2 = new Player("Mike", 2, Position.Runningback);

        team1.addPlayer(player1);
        team1.addPlayer(player2);

        team2.transferFrom(team1);

        assertEquals(0, team1.size());
        assertEquals(2, team2.size());
        assertEquals(player1, team2.findPlayer("John"));
        assertEquals(player2, team2.findPlayer("Mike"));
    }

    /**
     * Tests clearing the team.
     */
    @Test
    public void testClear() {
        FootballTeam team = new FootballTeam1();
        Player player1 = new Player("John", 1, Position.Quarterback);
        Player player2 = new Player("Mike", 2, Position.Runningback);

        team.addPlayer(player1);
        team.addPlayer(player2);

        team.clear();

        assertEquals(0, team.size());
        assertEquals(false, team.hasPlayer("John"));
        assertEquals(false, team.hasPlayer("Mike"));
    }

    /**
     * Tests adding a player to the team.
     */
    @Test
    public void testAddPlayer() {
        FootballTeam team = new FootballTeam1();
        Player player1 = new Player("John", 1, Position.Quarterback);
        Player player2 = new Player("Mike", 2, Position.Runningback);

        team.addPlayer(player1);
        team.addPlayer(player2);

        assertEquals(2, team.size());
        assertEquals(player1, team.findPlayer("John"));
        assertEquals(player2, team.findPlayer("Mike"));
    }

    /**
     * Tests removing a player from the team.
     */
    @Test
    public void testRemovePlayer() {
        FootballTeam team = new FootballTeam1();
        Player player1 = new Player("John", 1, Position.Quarterback);
        Player player2 = new Player("Mike", 2, Position.Runningback);

        team.addPlayer(player1);
        team.addPlayer(player2);

        Player removedPlayer = team.removePlayer("John");
        assertEquals(player1, removedPlayer);
        assertEquals(1, team.size());
        assertEquals(null, team.findPlayer("John"));
    }

    /**
     * Tests getting a player at a specific index.
     */
    @Test
    public void testPlayerAt() {
        FootballTeam team = new FootballTeam1();
        Player player1 = new Player("John", 1, Position.Quarterback);
        Player player2 = new Player("Mike", 2, Position.Runningback);

        team.addPlayer(player1);
        team.addPlayer(player2);

        assertEquals(player1, team.playerAt(1));
        assertEquals(player2, team.playerAt(0));
    }

    /**
     * Tests the equals method.
     */
    @Test
    public void testEquals() {
        FootballTeam team1 = new FootballTeam1();
        FootballTeam team2 = new FootballTeam1();

        Player player1 = new Player("John", 1, Position.Quarterback);
        Player player2 = new Player("Mike", 2, Position.Runningback);

        team1.addPlayer(player1);
        team1.addPlayer(player2);

        team2.addPlayer(player1);
        team2.addPlayer(player2);

        assertEquals(true, team1.equals(team2));
    }
}
