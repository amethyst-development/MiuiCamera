package com.xiaomi.mi_connect_sdk.util;

import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class UUIDUtils {
    private static final String UUID_BASE = "0000%4s-0000-1000-8000-00805f9b34fb";
    public static final String UUID_FORMAT = "0000%04x-0000-1000-8000-00805f9b34fb";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static UUID makeUUID(int i10) {
        return UUID.fromString(String.format(UUID_FORMAT, Integer.valueOf(i10)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static UUID makeUUID(String str) {
        return UUID.fromString(String.format(UUID_BASE, str));
    }
}
