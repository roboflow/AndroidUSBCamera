package com.jiangdg.utils;

import android.app.Application;
import android.util.Log;

/**
 * X Log wrapper
 *
 * @author Created by jiangdg on 2022/7/19
 *
 * Replaced for Roboflow (WHT-695, see ../../../../../../VENDORED.md): upstream
 * routes through com.elvishew:xlog, with an optional file printer. This copy
 * keeps the same public methods and calls android.util.Log directly, so the
 * module needs no xlog dependency and writes no log files. init() does
 * nothing. One of three changes to the vendored code; VENDORED.md lists them.
 *
 * v, d and i are quiet unless asked for: USBMonitor's DEBUG is true and its
 * device check runs every 2 to 5 s for the life of the process, so they would
 * fill logcat. `adb shell setprop log.tag.RfUvc DEBUG` turns them on. w and
 * e always log.
 */
public class XLogWrapper {
    /** The tag whose level turns v, d and i on: `setprop log.tag.RfUvc DEBUG`. */
    private static final String GATE = "RfUvc";

    public static void init(Application application, String folderPath) {
        // Nothing to set up: every call below goes straight to android.util.Log.
    }

    /** Every tag logs INFO and above by default, so the gate is DEBUG: off unless set. */
    private static boolean chatty() {
        return Log.isLoggable(GATE, Log.DEBUG);
    }

    public static void v(String tag, String msg) {
        if (chatty()) Log.v(tag, "" + msg);
    }

    public static void i(String tag, String msg) {
        if (chatty()) Log.i(tag, "" + msg);
    }

    public static void d(String tag, String msg) {
        if (chatty()) Log.d(tag, "" + msg);
    }

    public static void w(String tag, String msg) {
        Log.w(tag, "" + msg);
    }

    public static void w(String tag, String msg, Throwable throwable) {
        Log.w(tag, msg, throwable);
    }

    public static void w(String tag, Throwable throwable) {
        Log.w(tag, "", throwable);
    }

    public static void e(String tag, String msg) {
        Log.e(tag, "" + msg);
    }

    public static void e(String tag, String msg, Throwable throwable) {
        Log.e(tag, "" + msg, throwable);
    }
}
