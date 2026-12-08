package components.FootballTeam;

import components.sequence.Sequence;
import components.sequence.Sequence1L;

/**
 * {@code FootballTeam1}.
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
        assert source != null : "Violation of: source is not null";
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

        for (int i = 0; i < this.rep.length(); i++) {
            if (this.rep.entry(i).getName().equals(name)) {
                return this.rep.remove(i);
            }
        }
        return null;
    }

    @Override
    public boolean hasPlayer(String name) {
        boolean contains = false;
        for (int i = 0; i < this.rep.length(); i++) {
            if (this.rep.entry(i).getName().equals(name)) {
                contains = true;
            }
        }
        return contains;
    }

    @Override
    public int size() {
        return this.rep.length();
    }

    @Override
    public Player findPlayer(String name) {
        assert name != null : "Violation of: name is not null";
        Player player = null;
        for (int i = 0; i < this.rep.length(); i++) {
            if (this.rep.entry(i).getName().equals(name)) {
                player = this.rep.entry(i);
            }
        }
        return player;
    }

    @Override
    public Player findPlayer(int number) {
        assert number >= 0 : "Violation of: number >= 0";
        Player player = null;
        for (int i = 0; i < this.rep.length(); i++) {
            if (this.rep.entry(i).getNumber() == number) {
                player = this.rep.entry(i);
            }
        }
        return player;
    }
}
