package components.FootballTeam;

/**
 * Represents a football team.
 */
public abstract class FootballTeamSecondary implements FootballTeam {

    @Override
    public final boolean hasPlayer(String name) {
        assert name != null : "Violation of: name is not null";
        boolean hasPlayer = false;

        for (int i = 0; i < this.size(); i++) {
            if (this.findPlayer(i).getName().equals(name)) {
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
            if (this.findPlayer(i).getName().equals(name)) {
                player = this.findPlayer(i);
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
            if (this.findPlayer(i).getNumber() == number) {
                player = this.findPlayer(i);
                break;
            }
        }
        return player;
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof FootballTeam)) {
            return false;
        }
        FootballTeam ft = (FootballTeam) obj;
        return this.size() == ft.size();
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
            sb.append(this.findPlayer(i).toString());
            if (i < this.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}
