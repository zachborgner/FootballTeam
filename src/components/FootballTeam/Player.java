package components.FootballTeam;

/**
 * {@code Player}.
 */
public final class Player {

    /**
     * Player position.
     */
    public enum Position {
        /** Quarterback. */
        Quarterback,
        /** Running Back. */
        Runningback,
        /** Wide Receiver. */
        WideReceiver,
        /** Tight End. */
        TightEnd,
        /** Offensive Line. */
        OffensiveLine,
        /** Defensive Line. */
        DefensiveLine,
        /** Linebacker. */
        Linebacker,
        /** Cornerback. */
        Cornerback,
        /** Safety. */
        Safety,
        /** Kicker. */
        Kicker
    }

    /** The name of the player. */
    private final String name;
    /** The jersey number of the player. */
    private final int number;
    /** The position of the player. */
    private final Position position;

    /**
     * @param name
     *            name of player
     * @param number
     *            jersey number of player
     * @param position
     *            position of player
     */
    public Player(String name, int number, Position position) {
        this.name = name;
        this.number = number;
        this.position = position;
    }

    /**
     * @return name of player
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return jersey number of player
     */
    public int getNumber() {
        return this.number;
    }

    /**
     * @return position of player
     */
    public Position getPosition() {
        return this.position;
    }
}
