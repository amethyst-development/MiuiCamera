package com.faceunity.toolbox.utils;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/faceunity/toolbox/utils/FURandomUtils;", "", "()V", "fastUUID", "Ljava/util/UUID;", "randomID", "", "lib_toolbox_release"}, k = 1, mv = {1, 1, 15})
public final class FURandomUtils {
    public static final FURandomUtils INSTANCE = new FURandomUtils();

    private FURandomUtils() {
    }

    public final UUID fastUUID() {
        UUID uuidRandomUUID = UUID.randomUUID();
        l.b(uuidRandomUUID, "UUID.randomUUID()");
        return uuidRandomUUID;
    }

    public final String randomID() {
        String string = fastUUID().toString();
        l.b(string, "fastUUID().toString()");
        return string;
    }
}
