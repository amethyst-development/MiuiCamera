package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes3.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public enum BoundType {
    OPEN(false),
    CLOSED(true);

    final boolean inclusive;

    BoundType(boolean z4) {
        this.inclusive = z4;
    }

    public static BoundType forBoolean(boolean z4) {
        return z4 ? CLOSED : OPEN;
    }
}
