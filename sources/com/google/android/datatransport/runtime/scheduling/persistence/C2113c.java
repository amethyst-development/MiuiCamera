package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

/* JADX INFO: renamed from: com.google.android.datatransport.runtime.scheduling.persistence.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2113c implements SQLiteEventStore.Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17531a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.clearDb():void, com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.getTransportContextId(android.database.sqlite.SQLiteDatabase, com.google.android.datatransport.runtime.TransportContext):java.lang.Long] */
    public /* synthetic */ C2113c(int i10) {
        this.f17531a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.n(android.database.sqlite.SQLiteDatabase):java.lang.Object */
    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public final Object apply(Object obj) {
        switch (this.f17531a) {
            case 0:
                return SQLiteEventStore.lambda$getTransportContextId$2((Cursor) obj);
            default:
                return SQLiteEventStore.lambda$clearDb$13((SQLiteDatabase) obj);
        }
    }
}
