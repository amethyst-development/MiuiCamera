package com.xiaomi.camera.cloudfilter.constant;

import Jg.i;
import df.InterfaceC2243a;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\r"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/constant/RenderType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "TYPE_LUT", "TYPE_ALGORITHM", "isSupport", "", "renderType", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RenderType {
    private static final /* synthetic */ InterfaceC2243a $ENTRIES;
    private static final /* synthetic */ RenderType[] $VALUES;
    private final String value;
    public static final RenderType TYPE_LUT = new RenderType("TYPE_LUT", 0, "LUT");
    public static final RenderType TYPE_ALGORITHM = new RenderType("TYPE_ALGORITHM", 1, "ALGORITHM");

    private static final /* synthetic */ RenderType[] $values() {
        return new RenderType[]{TYPE_LUT, TYPE_ALGORITHM};
    }

    static {
        RenderType[] renderTypeArr$values = $values();
        $VALUES = renderTypeArr$values;
        $ENTRIES = i.l(renderTypeArr$values);
    }

    private RenderType(String str, int i10, String str2) {
        this.value = str2;
    }

    public static InterfaceC2243a<RenderType> getEntries() {
        return $ENTRIES;
    }

    public static RenderType valueOf(String str) {
        return (RenderType) Enum.valueOf(RenderType.class, str);
    }

    public static RenderType[] values() {
        return (RenderType[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }

    public final boolean isSupport(String renderType) {
        l.f(renderType, "renderType");
        return renderType.equals(TYPE_LUT.value) || renderType.equals(TYPE_ALGORITHM.value);
    }
}
