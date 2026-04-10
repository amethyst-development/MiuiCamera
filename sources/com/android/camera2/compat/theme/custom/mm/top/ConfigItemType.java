package com.android.camera2.compat.theme.custom.mm.top;

import df.InterfaceC2243a;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/android/camera2/compat/theme/custom/mm/top/ConfigItemType;", "", "<init>", "(Ljava/lang/String;I)V", "BAR", "MENU", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConfigItemType {
    private static final /* synthetic */ InterfaceC2243a $ENTRIES;
    private static final /* synthetic */ ConfigItemType[] $VALUES;
    public static final ConfigItemType BAR = new ConfigItemType("BAR", 0);
    public static final ConfigItemType MENU = new ConfigItemType("MENU", 1);

    private static final /* synthetic */ ConfigItemType[] $values() {
        return new ConfigItemType[]{BAR, MENU};
    }

    static {
        ConfigItemType[] configItemTypeArr$values = $values();
        $VALUES = configItemTypeArr$values;
        $ENTRIES = Jg.i.l(configItemTypeArr$values);
    }

    private ConfigItemType(String str, int i10) {
    }

    public static InterfaceC2243a<ConfigItemType> getEntries() {
        return $ENTRIES;
    }

    public static ConfigItemType valueOf(String str) {
        return (ConfigItemType) Enum.valueOf(ConfigItemType.class, str);
    }

    public static ConfigItemType[] values() {
        return (ConfigItemType[]) $VALUES.clone();
    }
}
