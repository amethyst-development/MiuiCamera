package com.faceunity.toolbox.utils;

import java.text.SimpleDateFormat;
import java.util.GregorianCalendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/faceunity/toolbox/utils/FUDateUtils;", "", "()V", "getDateTimeString", "", "lib_toolbox_release"}, k = 1, mv = {1, 1, 15})
public final class FUDateUtils {
    public static final FUDateUtils INSTANCE = new FUDateUtils();

    private FUDateUtils() {
    }

    public static final String getDateTimeString() {
        String str = new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new GregorianCalendar().getTime());
        l.b(str, "SimpleDateFormat(\"yyyyMM…cale.US).format(now.time)");
        return str;
    }
}
