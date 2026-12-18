package app.noam.extension.chesscom.settings;

import android.content.Context;

public final class Strings {
    private Strings() {}

    public static String s(Context c, String key, Object... args) {
        int id = c.getResources().getIdentifier(key, "string", c.getPackageName());
        return id == 0 ? key : c.getString(id, args);
    }
}
