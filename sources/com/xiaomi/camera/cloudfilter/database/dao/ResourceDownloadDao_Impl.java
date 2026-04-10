package com.xiaomi.camera.cloudfilter.database.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.cloudfilter.database.entity.ResourceDownloadInfo;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ResourceDownloadDao_Impl implements ResourceDownloadDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<ResourceDownloadInfo> __insertionAdapterOfResourceDownloadInfo;

    public ResourceDownloadDao_Impl(@NonNull RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfResourceDownloadInfo = new EntityInsertionAdapter<ResourceDownloadInfo>(roomDatabase) { // from class: com.xiaomi.camera.cloudfilter.database.dao.ResourceDownloadDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            @NonNull
            public String createQuery() {
                return "INSERT OR REPLACE INTO `filter_resource_downloads` (`filterId`,`savedPath`,`md5`,`id`) VALUES (?,?,?,nullif(?, 0))";
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: bind(Landroidx/sqlite/db/SupportSQLiteStatement;Ljava/lang/Object;)V */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(@NonNull SupportSQLiteStatement supportSQLiteStatement, @NonNull ResourceDownloadInfo resourceDownloadInfo) {
                supportSQLiteStatement.bindLong(1, resourceDownloadInfo.getFilterId());
                supportSQLiteStatement.bindString(2, resourceDownloadInfo.getSavedPath());
                supportSQLiteStatement.bindString(3, resourceDownloadInfo.getMd5());
                supportSQLiteStatement.bindLong(4, resourceDownloadInfo.getId());
            }
        };
    }

    @NonNull
    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.xiaomi.camera.cloudfilter.database.dao.ResourceDownloadDao
    public ResourceDownloadInfo getDownloadInfo(int i10) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM filter_resource_downloads WHERE filterId=?", 1);
        roomSQLiteQueryAcquire.bindLong(1, i10);
        this.__db.assertNotSuspendingTransaction();
        ResourceDownloadInfo resourceDownloadInfo = null;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "filterId");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "savedPath");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "md5");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, TtmlNode.ATTR_ID);
            if (cursorQuery.moveToFirst()) {
                ResourceDownloadInfo resourceDownloadInfo2 = new ResourceDownloadInfo(cursorQuery.getInt(columnIndexOrThrow), cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getString(columnIndexOrThrow3));
                resourceDownloadInfo2.setId(cursorQuery.getInt(columnIndexOrThrow4));
                resourceDownloadInfo = resourceDownloadInfo2;
            }
            return resourceDownloadInfo;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.xiaomi.camera.cloudfilter.database.dao.ResourceDownloadDao
    public long insert(ResourceDownloadInfo resourceDownloadInfo) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long jInsertAndReturnId = this.__insertionAdapterOfResourceDownloadInfo.insertAndReturnId(resourceDownloadInfo);
            this.__db.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.__db.endTransaction();
        }
    }
}
