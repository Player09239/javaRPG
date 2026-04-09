package chaos.rpg.Utilities;

public class Bar {
    public static String coloredBar(int current, int max) {
        double pct = (current * 100.0) / max;
        int totalBars = 50;
        int filled = (int) Math.round((pct / 100.0) * totalBars);

        String bar = "█".repeat(filled) + " ".repeat(totalBars - filled);

        if (pct >= 75) {
            return Color.green((int)pct + "% [" + bar + "]");
        } else if (pct >= 40) {
            return Color.yellow((int)pct + "% [" + bar + "]");
        } else if (pct >= 20) {
            return Color.orange((int)pct + "% [" + bar + "]");
        } else {
            return Color.red((int)pct + "% [" + bar + "]");
        }
    }

    public static String barify(int current, int max) {
        double pct = (current * 100.0) / max;
        int totalBars = 50;
        int filled = (int) Math.round((pct / 100.0) * totalBars);

        String bar = "█".repeat(filled) + " ".repeat(totalBars - filled);

        return (int)pct + "% [" + bar + "]";
    }
}
