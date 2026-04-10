package com.xiaomi.onetrack.api;

import com.xiaomi.onetrack.Configuration;

/* JADX INFO: loaded from: classes6.dex */
public class ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f19760a = 1;
    private static final int b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f19761c = 4;
    private static final int d = 8;
    private static final int e = 16;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    public static int a(Configuration configuration) {
        if (configuration == null) {
            return 0;
        }
        boolean zIsGAIDEnable = configuration.isGAIDEnable();
        ?? r02 = zIsGAIDEnable;
        if (configuration.isIMSIEnable()) {
            r02 = (zIsGAIDEnable ? 1 : 0) | 2;
        }
        ?? r03 = r02;
        if (configuration.isIMEIEnable()) {
            r03 = (r02 == true ? 1 : 0) | 4;
        }
        ?? r04 = r03;
        if (configuration.isExceptionCatcherEnable()) {
            r04 = (r03 == true ? 1 : 0) | 8;
        }
        return configuration.isOverrideMiuiRegionSetting() ? r04 | 16 : r04;
    }
}
