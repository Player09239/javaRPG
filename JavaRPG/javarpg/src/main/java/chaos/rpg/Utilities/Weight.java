package chaos.rpg.Utilities;

import dev.mccue.color.terminal.TerminalStyle;

public class Weight {
    public static String bold(String str) {
        String s = TerminalStyle.builder()
            .bold()
            .apply(str);

        return s;
    }
}
