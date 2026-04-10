package ij;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ExceptionNoMessage"})
public final class b implements Cursor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CursorWindow f22811a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22812c;

    public b(CursorWindow cursorWindow) {
        this.f22811a = cursorWindow;
        this.f22812c = cursorWindow.getNumRows();
    }

    @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final void copyStringToBuffer(int i10, CharArrayBuffer charArrayBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final void deactivate() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final byte[] getBlob(int i10) {
        return this.f22811a.getBlob(this.b, i10);
    }

    @Override // android.database.Cursor
    public final int getColumnCount() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final int getColumnIndex(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final int getColumnIndexOrThrow(String str) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final String getColumnName(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final String[] getColumnNames() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final int getCount() {
        return this.f22811a.getNumRows();
    }

    @Override // android.database.Cursor
    public final double getDouble(int i10) {
        return this.f22811a.getDouble(this.b, i10);
    }

    @Override // android.database.Cursor
    public final Bundle getExtras() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final float getFloat(int i10) {
        return this.f22811a.getFloat(this.b, i10);
    }

    @Override // android.database.Cursor
    public final int getInt(int i10) {
        return this.f22811a.getInt(this.b, i10);
    }

    @Override // android.database.Cursor
    public final long getLong(int i10) {
        return this.f22811a.getLong(this.b, i10);
    }

    @Override // android.database.Cursor
    public final Uri getNotificationUri() {
        return null;
    }

    @Override // android.database.Cursor
    public final int getPosition() {
        return this.b;
    }

    @Override // android.database.Cursor
    public final short getShort(int i10) {
        return this.f22811a.getShort(this.b, i10);
    }

    @Override // android.database.Cursor
    public final String getString(int i10) {
        return this.f22811a.getString(this.b, i10);
    }

    @Override // android.database.Cursor
    public final int getType(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final boolean getWantsAllOnMoveCalls() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final boolean isAfterLast() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final boolean isBeforeFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final boolean isClosed() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final boolean isFirst() {
        return this.b == 0;
    }

    @Override // android.database.Cursor
    public final boolean isLast() {
        return this.b == this.f22812c - 1;
    }

    @Override // android.database.Cursor
    public final boolean isNull(int i10) {
        return this.f22811a.isNull(this.b, i10);
    }

    @Override // android.database.Cursor
    public final boolean move(int i10) {
        return moveToPosition(this.b + i10);
    }

    @Override // android.database.Cursor
    public final boolean moveToFirst() {
        this.b = 0;
        return this.f22812c > 0;
    }

    @Override // android.database.Cursor
    public final boolean moveToLast() {
        int i10 = this.f22812c;
        if (i10 <= 0) {
            return false;
        }
        this.b = i10 - 1;
        return true;
    }

    @Override // android.database.Cursor
    public final boolean moveToNext() {
        int i10 = this.b;
        if (i10 >= this.f22812c - 1) {
            return false;
        }
        this.b = i10 + 1;
        return true;
    }

    @Override // android.database.Cursor
    public final boolean moveToPosition(int i10) {
        if (i10 < 0 || i10 >= this.f22812c) {
            return false;
        }
        this.b = i10;
        return true;
    }

    @Override // android.database.Cursor
    public final boolean moveToPrevious() {
        int i10 = this.b;
        if (i10 <= 0) {
            return false;
        }
        this.b = i10 - 1;
        return true;
    }

    @Override // android.database.Cursor
    public final void registerContentObserver(ContentObserver contentObserver) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final void registerDataSetObserver(DataSetObserver dataSetObserver) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final boolean requery() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final Bundle respond(Bundle bundle) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final void setExtras(Bundle bundle) {
    }

    @Override // android.database.Cursor
    public final void setNotificationUri(ContentResolver contentResolver, Uri uri) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final void unregisterContentObserver(ContentObserver contentObserver) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        throw new UnsupportedOperationException();
    }
}
