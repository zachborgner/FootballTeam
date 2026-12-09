package components.FootballTeam;

import components.sequence.Sequence;
import components.sequence.Sequence1L;

/**
 * A football roster represented as a sequence of players.
 *
 * @convention no two players on the team have the same name
 * @correspondence this = [players in rep]
 */
public final class FootballTeam1 extends FootballTeamSecondary {

    /**
     * Representation of {@code this}.
     */
    private Sequence<Player> rep;

    /**
     * Initializes a new representation of {@code this}.
     */
    private void createNewRep() {
        this.rep = new Sequence1L<Player>();
    }

    /**
     * Initializes a new FootballTeam1.
     */
    public FootballTeam1() {
        this.createNewRep();
    }

    @Override
    public FootballTeam newInstance() {
        return new FootballTeam1();
    }

    @Override
    public void clear() {
        this.createNewRep();
    }

    @Override
    public void transferFrom(FootballTeam source) {
        assert source instanceof FootballTeam1 : "Violation of: source is of "
                + "dynamic type FootballTeam1";
        assert source != this : "Violation of: source is not this";

        FootballTeam1 localSource = (FootballTeam1) source;
        this.rep = localSource.rep;
        localSource.createNewRep();
    }

    @Override
    public void addPlayer(Player player) {
        assert player != null : "Violation of: player is not null";
        assert !this
                .hasPlayer(player.getName()) : "Violation of: !hasPlayer(name)";

        this.rep.add(0, player);
    }

    @Override
    public Player removePlayer(String name) {
        assert this.hasPlayer(name) : "Violation of: hasPlayer(name)";
        assert name != null : "Violation of: name is not null";
        Player player = null;

        for (int i = 0; i < this.rep.length(); i++) {
            if (this.rep.entry(i).getName().equals(name)) {
                player = this.rep.remove(i);
                break;
            }
        }
        return player;
    }

    @Override
    public Player playerAt(int index) {
        assert index >= 0 : "Violation of: index >= 0";
        assert index < this.size() : "Violation of: index < |this|";

        return this.rep.entry(index);
    }

    @Override
    public int size() {
        return this.rep.length();
    }
}
