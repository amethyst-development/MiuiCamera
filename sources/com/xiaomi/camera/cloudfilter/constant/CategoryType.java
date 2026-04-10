package com.xiaomi.camera.cloudfilter.constant;

import Jg.i;
import df.InterfaceC2243a;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/constant/CategoryType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "CINEMATIC_LUT", "STREET_PORTRAIT_STYLE", "FILTER", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CategoryType {
    private static final /* synthetic */ InterfaceC2243a $ENTRIES;
    private static final /* synthetic */ CategoryType[] $VALUES;
    private final int value;
    public static final CategoryType CINEMATIC_LUT = new CategoryType("CINEMATIC_LUT", 0, 1);
    public static final CategoryType STREET_PORTRAIT_STYLE = new CategoryType("STREET_PORTRAIT_STYLE", 1, 2);
    public static final CategoryType FILTER = new CategoryType("FILTER", 2, 3);

    private static final /* synthetic */ CategoryType[] $values() {
        return new CategoryType[]{CINEMATIC_LUT, STREET_PORTRAIT_STYLE, FILTER};
    }

    static {
        CategoryType[] categoryTypeArr$values = $values();
        $VALUES = categoryTypeArr$values;
        $ENTRIES = i.l(categoryTypeArr$values);
    }

    private CategoryType(String str, int i10, int i11) {
        this.value = i11;
    }

    public static InterfaceC2243a<CategoryType> getEntries() {
        return $ENTRIES;
    }

    public static CategoryType valueOf(String str) {
        return (CategoryType) Enum.valueOf(CategoryType.class, str);
    }

    public static CategoryType[] values() {
        return (CategoryType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
