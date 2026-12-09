package components.FootballTeam;

/**
 * Secondary implementation of {@code FootballTeam}.
 */
public abstract class FootballTeamSecondary implements FootballTeam {

    @Override
    public final boolean hasPlayer(String name) {
        assert name != null : "Violation of: name is not null";
        boolean hasPlayer = false;

        for (int i = 0; i < this.size(); i++) {
            if (this.playerAt(i).getName().equals(name)) {
                hasPlayer = true;
                break;
            }
        }
        return hasPlayer;
    }

    @Override
    public final Player findPlayer(String name) {
        assert name != null : "Violation of: name is not null";
        Player player = null;

        for (int i = 0; i < this.size(); i++) {
            if (this.playerAt(i).getName().equals(name)) {
                player = this.playerAt(i);
                break;
            }
        }
        return player;
    }

    @Override
    public final Player findPlayer(int number) {
        assert number >= 0 : "Violation of: number >= 0";
        Player player = null;

        for (int i = 0; i < this.size(); i++) {
            if (this.playerAt(i).getNumber() == number) {
                player = this.playerAt(i);
                break;
            }
        }
        return player;
    }

    @Override
    public final boolean equals(Object obj) {
        if (!(obj instanceof FootballTeam)) {
            return false;
        }

        FootballTeam other = (FootballTeam) obj;
        if (this.size() != other.size()) {
            return false;
        }

        for (int i = 0; i < this.size(); i++) {
            if (!this.playerAt(i).equals(other.playerAt(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final int hashCode() {
        int hash = 0;
        for (int i = 0; i < this.size(); i++) {
            hash += this.findPlayer(i).hashCode();
        }
        return hash;
    }

    @Override
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.size(); i++) {
            sb.append(this.playerAt(i));
            if (i < this.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}
