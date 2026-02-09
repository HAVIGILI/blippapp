package com.example.blippstore.core;

import android.content.Context;
import android.content.SharedPreferences;

public final class SessionManager {
    private static final String PREFS = "session_prefs";
    private static final String KEY_LOGGED_IN = "logged_in";
    private static final String KEY_NAME = "merchant_name";

    private SessionManager() {}

    public static boolean isLoggedIn(Context context) {
        SharedPreferences sp = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        return sp.getBoolean(KEY_LOGGED_IN, false);
    }

    public static void login(Context context, String merchantName) {
        SharedPreferences sp = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        sp.edit()
                .putBoolean(KEY_LOGGED_IN, true)
                .putString(KEY_NAME, merchantName)
                .apply();
    }

    public static void logout(Context context) {
        SharedPreferences sp = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        sp.edit()
                .putBoolean(KEY_LOGGED_IN, false)
                .remove(KEY_NAME)
                .apply();
    }

    public static String getMerchantName(Context context) {
        SharedPreferences sp = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        return sp.getString(KEY_NAME, null);
    }
}
