package J7;

import android.database.Cursor;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.miui.camerainfra.cloudconfig.data.cache.disk.CloudConfigDatabase_Impl;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CloudConfigDatabase_Impl f4043a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f4044c;
    public final d d;

    public e(CloudConfigDatabase_Impl cloudConfigDatabase_Impl) {
        this.f4043a = cloudConfigDatabase_Impl;
        this.b = new b(cloudConfigDatabase_Impl);
        this.f4044c = new c(cloudConfigDatabase_Impl);
        this.d = new d(cloudConfigDatabase_Impl);
    }

    @Override // J7.a
    public final ArrayList a(String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM cloudConfigCache WHERE moduleKey = ?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        CloudConfigDatabase_Impl cloudConfigDatabase_Impl = this.f4043a;
        cloudConfigDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(cloudConfigDatabase_Impl, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ruleId");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "version");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "moduleKey");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, TtmlNode.ATTR_ID);
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                I7.a aVar = new I7.a(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.getLong(columnIndexOrThrow2));
                aVar.e = cursorQuery.getLong(columnIndexOrThrow5);
                String string = cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6);
                l.f(string, "<set-?>");
                aVar.f3732f = string;
                arrayList.add(aVar);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // J7.a
    public final ArrayList b() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM cloudConfigCache", 0);
        CloudConfigDatabase_Impl cloudConfigDatabase_Impl = this.f4043a;
        cloudConfigDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(cloudConfigDatabase_Impl, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ruleId");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "version");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "moduleKey");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, TtmlNode.ATTR_ID);
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                I7.a aVar = new I7.a(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.getLong(columnIndexOrThrow2));
                aVar.e = cursorQuery.getLong(columnIndexOrThrow5);
                String string = cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6);
                l.f(string, "<set-?>");
                aVar.f3732f = string;
                arrayList.add(aVar);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // J7.a
    public final List<Long> c(I7.a... aVarArr) {
        CloudConfigDatabase_Impl cloudConfigDatabase_Impl = this.f4043a;
        cloudConfigDatabase_Impl.assertNotSuspendingTransaction();
        cloudConfigDatabase_Impl.beginTransaction();
        try {
            List<Long> listInsertAndReturnIdsList = this.b.insertAndReturnIdsList(aVarArr);
            cloudConfigDatabase_Impl.setTransactionSuccessful();
            return listInsertAndReturnIdsList;
        } finally {
            cloudConfigDatabase_Impl.endTransaction();
        }
    }

    @Override // J7.a
    public final void d(String str) {
        CloudConfigDatabase_Impl cloudConfigDatabase_Impl = this.f4043a;
        cloudConfigDatabase_Impl.assertNotSuspendingTransaction();
        d dVar = this.d;
        SupportSQLiteStatement supportSQLiteStatementAcquire = dVar.acquire();
        if (str == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, str);
        }
        cloudConfigDatabase_Impl.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            cloudConfigDatabase_Impl.setTransactionSuccessful();
        } finally {
            cloudConfigDatabase_Impl.endTransaction();
            dVar.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // J7.a
    public final void delete(String str) {
        CloudConfigDatabase_Impl cloudConfigDatabase_Impl = this.f4043a;
        cloudConfigDatabase_Impl.assertNotSuspendingTransaction();
        c cVar = this.f4044c;
        SupportSQLiteStatement supportSQLiteStatementAcquire = cVar.acquire();
        if (str == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, str);
        }
        cloudConfigDatabase_Impl.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            cloudConfigDatabase_Impl.setTransactionSuccessful();
        } finally {
            cloudConfigDatabase_Impl.endTransaction();
            cVar.release(supportSQLiteStatementAcquire);
        }
    }
}
