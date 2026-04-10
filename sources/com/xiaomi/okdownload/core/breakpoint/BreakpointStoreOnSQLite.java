package com.xiaomi.okdownload.core.breakpoint;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import ie.C2772a;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import ke.C2849a;
import ke.b;
import ke.c;
import ke.d;
import ke.e;
import ke.f;
import ke.g;
import ke.i;
import le.EnumC2904a;

/* JADX INFO: loaded from: classes6.dex */
public class BreakpointStoreOnSQLite implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f19581a;
    public final f b;

    /* JADX DEBUG: Another duplicated slice has different insns count: {[IF]}, finally: {[IF, INVOKE] complete} */
    public BreakpointStoreOnSQLite(Context context) throws Throwable {
        Cursor cursorRawQuery;
        int i10;
        Cursor cursorRawQuery2 = null;
        e eVar = new e(context.getApplicationContext(), "okdownload-breakpoint.db", null, 3);
        this.f19581a = eVar;
        SQLiteDatabase writableDatabase = eVar.getWritableDatabase();
        ArrayList<d> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            Cursor cursorRawQuery3 = writableDatabase.rawQuery("SELECT * FROM breakpoint", null);
            while (cursorRawQuery3.moveToNext()) {
                try {
                    arrayList.add(new d(cursorRawQuery3));
                } catch (Throwable th2) {
                    th = th2;
                    cursorRawQuery = null;
                }
            }
            cursorRawQuery = writableDatabase.rawQuery("SELECT * FROM block", null);
            while (cursorRawQuery.moveToNext()) {
                try {
                    arrayList2.add(new b(cursorRawQuery));
                } catch (Throwable th3) {
                    th = th3;
                    cursorRawQuery2 = cursorRawQuery3;
                    if (cursorRawQuery2 != null) {
                        cursorRawQuery2.close();
                    }
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    throw th;
                }
            }
            cursorRawQuery3.close();
            cursorRawQuery.close();
            SparseArray sparseArray = new SparseArray();
            for (d dVar : arrayList) {
                dVar.getClass();
                c cVar = new c(dVar.f23330a, dVar.b, new File(dVar.d), dVar.e, dVar.f23332f);
                cVar.f23325c = dVar.f23331c;
                cVar.f23329i = dVar.f23333g;
                Iterator it = arrayList2.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    i10 = cVar.f23324a;
                    if (zHasNext) {
                        b bVar = (b) it.next();
                        if (bVar.f23322a == i10) {
                            cVar.f23327g.add(new C2849a(bVar.b, bVar.f23323c, bVar.d));
                            it.remove();
                        }
                    }
                }
                sparseArray.put(i10, cVar);
            }
            e eVar2 = this.f19581a;
            eVar2.getClass();
            ArrayList arrayList3 = new ArrayList();
            try {
                Cursor cursorRawQuery4 = eVar2.getWritableDatabase().rawQuery("SELECT * FROM taskFileDirty", null);
                while (cursorRawQuery4.moveToNext()) {
                    try {
                        arrayList3.add(Integer.valueOf(cursorRawQuery4.getInt(cursorRawQuery4.getColumnIndex(TtmlNode.ATTR_ID))));
                    } catch (Throwable th4) {
                        th = th4;
                        cursorRawQuery2 = cursorRawQuery4;
                        throw th;
                    }
                }
                cursorRawQuery4.close();
                SQLiteDatabase writableDatabase2 = this.f19581a.getWritableDatabase();
                HashMap map = new HashMap();
                try {
                    cursorRawQuery2 = writableDatabase2.rawQuery("SELECT * FROM okdownloadResponseFilename", null);
                    while (cursorRawQuery2.moveToNext()) {
                        map.put(cursorRawQuery2.getString(cursorRawQuery2.getColumnIndex("url")), cursorRawQuery2.getString(cursorRawQuery2.getColumnIndex("filename")));
                    }
                    cursorRawQuery2.close();
                    this.b = new f(sparseArray, arrayList3, map);
                } finally {
                    if (cursorRawQuery2 != null) {
                        cursorRawQuery2.close();
                    }
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            cursorRawQuery = null;
        }
    }

    @Override // ke.g
    @Nullable
    public final String a(String str) {
        return this.b.a(str);
    }

    @Override // ke.g
    public final boolean b(int i10) {
        if (!this.b.b(i10)) {
            return false;
        }
        SQLiteDatabase writableDatabase = this.f19581a.getWritableDatabase();
        ContentValues contentValues = new ContentValues(1);
        contentValues.put(TtmlNode.ATTR_ID, Integer.valueOf(i10));
        writableDatabase.insert("taskFileDirty", null, contentValues);
        return true;
    }

    @Override // ke.g
    public final void c(int i10, @NonNull EnumC2904a enumC2904a, @Nullable IOException iOException) {
        this.b.c(i10, enumC2904a, iOException);
        if (enumC2904a == EnumC2904a.f23875a) {
            this.f19581a.b(i10);
        }
    }

    @NonNull
    public g createRemitSelf() {
        return new i(this);
    }

    @Override // ke.g
    public final boolean d() {
        return false;
    }

    @Override // ke.g
    public final void e(@NonNull c cVar, int i10, long j10) throws IOException {
        this.b.e(cVar, i10, j10);
        long j11 = cVar.b(i10).f23321c.get();
        e eVar = this.f19581a;
        eVar.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("current_offset", Long.valueOf(j11));
        eVar.getWritableDatabase().update("block", contentValues, "breakpoint_id = ? AND block_index = ?", new String[]{Integer.toString(cVar.f23324a), Integer.toString(i10)});
    }

    @Override // ke.g
    @Nullable
    public final c f(@NonNull C2772a c2772a, @NonNull c cVar) {
        return this.b.f(c2772a, cVar);
    }

    @Override // ke.g
    public final boolean g(int i10) {
        return this.b.g(i10);
    }

    @Override // ke.g
    @Nullable
    public final c get(int i10) {
        return this.b.get(i10);
    }

    @Override // ke.g
    public final void h(int i10) {
        this.b.getClass();
    }

    @Override // ke.g
    @NonNull
    public final c i(@NonNull C2772a c2772a) throws IOException {
        c cVarI = this.b.i(c2772a);
        this.f19581a.a(cVarI);
        return cVarI;
    }

    @Override // ke.g
    public final int j(@NonNull C2772a c2772a) {
        return this.b.j(c2772a);
    }

    @Override // ke.g
    public final boolean k(@NonNull c cVar) throws Throwable {
        Cursor cursorRawQuery;
        boolean zK = this.b.k(cVar);
        e eVar = this.f19581a;
        SQLiteDatabase writableDatabase = eVar.getWritableDatabase();
        writableDatabase.beginTransaction();
        Cursor cursor = null;
        try {
            Cursor cursorRawQuery2 = eVar.getWritableDatabase().rawQuery("SELECT id FROM breakpoint WHERE id = ? LIMIT 1", new String[]{Integer.toString(cVar.f23324a)});
            try {
                if (cursorRawQuery2.moveToNext()) {
                    eVar.b(cVar.f23324a);
                    eVar.a(cVar);
                    writableDatabase.setTransactionSuccessful();
                }
                cursorRawQuery2.close();
                writableDatabase.endTransaction();
                String str = cVar.f23326f.f27257a;
                cVar.toString();
                if (cVar.f23328h && str != null) {
                    e eVar2 = this.f19581a;
                    String str2 = cVar.b;
                    SQLiteDatabase writableDatabase2 = eVar2.getWritableDatabase();
                    ContentValues contentValues = new ContentValues(2);
                    contentValues.put("url", str2);
                    contentValues.put("filename", str);
                    synchronized (str2.intern()) {
                        try {
                            try {
                                cursorRawQuery = writableDatabase2.rawQuery("SELECT filename FROM okdownloadResponseFilename WHERE url = ?", new String[]{str2});
                            } finally {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        try {
                            if (!cursorRawQuery.moveToFirst()) {
                                writableDatabase2.insert("okdownloadResponseFilename", null, contentValues);
                            } else if (!str.equals(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("filename")))) {
                                writableDatabase2.replace("okdownloadResponseFilename", null, contentValues);
                            }
                            cursorRawQuery.close();
                        } catch (Throwable th3) {
                            th = th3;
                            cursor = cursorRawQuery;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                }
                return zK;
            } catch (Throwable th4) {
                th = th4;
                cursor = cursorRawQuery2;
                if (cursor != null) {
                    cursor.close();
                }
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    @Override // ke.g
    public final boolean l(int i10) {
        if (!this.b.l(i10)) {
            return false;
        }
        this.f19581a.getWritableDatabase().delete("taskFileDirty", "id = ?", new String[]{String.valueOf(i10)});
        return true;
    }

    @Override // ke.g
    public final void remove(int i10) {
        this.b.remove(i10);
        this.f19581a.b(i10);
    }
}
