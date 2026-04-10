package androidx.room.migration;

import We.s;
import androidx.sqlite.db.SupportSQLiteDatabase;
import kotlin.Metadata;
import lf.l;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "startVersion", "endVersion", "Lkotlin/Function1;", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "LWe/s;", "migrate", "Landroidx/room/migration/Migration;", "Migration", "(IILlf/l;)Landroidx/room/migration/Migration;", "room-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MigrationKt {
    public static final Migration Migration(int i10, int i11, l<? super SupportSQLiteDatabase, s> lVar) {
        return new MigrationImpl(i10, i11, lVar);
    }
}
