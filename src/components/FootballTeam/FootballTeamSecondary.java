package components.FootballTeam;

/**
 * Represents a football team.
 */
public abstract class FootballTeamSecondary implements FootballTeam {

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
