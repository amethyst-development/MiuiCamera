package ke;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends SQLiteOpenHelper {
    public final void a(@NonNull c cVar) throws IOException {
        int size = cVar.f23327g.size();
        SQLiteDatabase writableDatabase = getWritableDatabase();
        for (int i10 = 0; i10 < size; i10++) {
            C2849a c2849aB = cVar.b(i10);
            int i11 = cVar.f23324a;
            ContentValues contentValues = new ContentValues();
            contentValues.put("breakpoint_id", Integer.valueOf(i11));
            contentValues.put("block_index", Integer.valueOf(i10));
            contentValues.put("start_offset", Long.valueOf(c2849aB.f23320a));
            contentValues.put("content_length", Long.valueOf(c2849aB.b));
            contentValues.put("current_offset", Long.valueOf(c2849aB.f23321c.get()));
            if (writableDatabase.insert("block", null, contentValues) == -1) {
                throw new pe.g("insert block " + c2849aB + " failed!");
            }
        }
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put(TtmlNode.ATTR_ID, Integer.valueOf(cVar.f23324a));
        contentValues2.put("url", cVar.b);
        contentValues2.put("etag", cVar.f23325c);
        contentValues2.put("parent_path", cVar.d.getAbsolutePath());
        contentValues2.put("filename", cVar.f23326f.f27257a);
        contentValues2.put("task_only_parent_path", Integer.valueOf(cVar.f23328h ? 1 : 0));
        contentValues2.put("chunked", Integer.valueOf(cVar.f23329i ? 1 : 0));
        if (writableDatabase.insert("breakpoint", null, contentValues2) != -1) {
            return;
        }
        throw new pe.g("insert info " + cVar + " failed!");
    }

    public final void b(int i10) {
        getWritableDatabase().delete("breakpoint", "id = ?", new String[]{String.valueOf(i10)});
        getWritableDatabase().delete("block", "breakpoint_id = ?", new String[]{String.valueOf(i10)});
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS breakpoint( id INTEGER PRIMARY KEY, url VARCHAR NOT NULL, etag VARCHAR, parent_path VARCHAR NOT NULL, filename VARCHAR, task_only_parent_path TINYINT(1) DEFAULT 0, chunked TINYINT(1) DEFAULT 0)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS block( id INTEGER PRIMARY KEY AUTOINCREMENT, breakpoint_id INTEGER, block_index INTEGER, start_offset INTEGER, content_length INTEGER, current_offset INTEGER)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS okdownloadResponseFilename( url VARCHAR NOT NULL PRIMARY KEY, filename VARCHAR NOT NULL)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS taskFileDirty( id INTEGER PRIMARY KEY)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
        setWriteAheadLoggingEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        if (i10 == 1 && i11 == 2) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS okdownloadResponseFilename( url VARCHAR NOT NULL PRIMARY KEY, filename VARCHAR NOT NULL)");
        }
        if (i10 <= 2) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS taskFileDirty( id INTEGER PRIMARY KEY)");
        }
    }
}
