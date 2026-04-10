package androidx.room.migration;

import We.s;
import androidx.sqlite.db.SupportSQLiteDatabase;
import kotlin.Metadata;
import lf.l;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/room/migration/MigrationImpl;", "Landroidx/room/migration/Migration;", "", "startVersion", "endVersion", "Lkotlin/Function1;", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "LWe/s;", "migrateCallback", "<init>", "(IILlf/l;)V", "db", "migrate", "(Landroidx/sqlite/db/SupportSQLiteDatabase;)V", "Llf/l;", "getMigrateCallback", "()Llf/l;", "room-ktx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class MigrationImpl extends Migration {
    private final l<SupportSQLiteDatabase, s> migrateCallback;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: lf.l<? super androidx.sqlite.db.SupportSQLiteDatabase, We.s> */
    /* JADX WARN: Multi-variable type inference failed */
    public MigrationImpl(int i10, int i11, l<? super SupportSQLiteDatabase, s> lVar) {
        super(i10, i11);
        this.migrateCallback = lVar;
    }

    public final l<SupportSQLiteDatabase, s> getMigrateCallback() {
        return this.migrateCallback;
    }

    @Override // androidx.room.migration.Migration
    public void migrate(SupportSQLiteDatabase db2) {
        this.migrateCallback.invoke(db2);
    }
}
