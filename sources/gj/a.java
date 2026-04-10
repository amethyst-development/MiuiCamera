package gj;

import A.X;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends SQLiteOpenHelper {
    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        Log.i("greenDAO", "Creating tables for schema version 9", new Object[0]);
        sQLiteDatabase.execSQL("CREATE TABLE \"tasks\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT UNIQUE,\"start_time\" INTEGER,\"media_store_id\" INTEGER,\"media_path\" TEXT,\"progress_status\" INTEGER NOT NULL,\"progress_percentage\" INTEGER NOT NULL,\"jpeg_rotation\" INTEGER NOT NULL,\"no_gaussian\" INTEGER NOT NULL,\"application_id\" TEXT,\"thumbnail_path\" TEXT,\"size\" INTEGER,\"mime_type\" TEXT,\"date_taken\" INTEGER,\"width\" INTEGER,\"height\" INTEGER,\"bucket_id\" TEXT,\"progress_anim_type\" INTEGER,\"capture_timestamp\" INTEGER,\"final_image_received\" INTEGER,\"mivi_bg_service_id\" INTEGER);");
        sQLiteDatabase.execSQL("CREATE TABLE \"inner_tasks\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT UNIQUE ,\"media_path\" TEXT,\"start_time\" INTEGER NOT NULL ,\"application_id\" TEXT);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS \"tasks\"");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS \"inner_tasks\"");
        Log.i("greenDAO", "Creating tables for schema version 9", new Object[0]);
        sQLiteDatabase.execSQL("CREATE TABLE \"tasks\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT UNIQUE,\"start_time\" INTEGER,\"media_store_id\" INTEGER,\"media_path\" TEXT,\"progress_status\" INTEGER NOT NULL,\"progress_percentage\" INTEGER NOT NULL,\"jpeg_rotation\" INTEGER NOT NULL,\"no_gaussian\" INTEGER NOT NULL,\"application_id\" TEXT,\"thumbnail_path\" TEXT,\"size\" INTEGER,\"mime_type\" TEXT,\"date_taken\" INTEGER,\"width\" INTEGER,\"height\" INTEGER,\"bucket_id\" TEXT,\"progress_anim_type\" INTEGER,\"capture_timestamp\" INTEGER,\"final_image_received\" INTEGER,\"mivi_bg_service_id\" INTEGER);");
        sQLiteDatabase.execSQL("CREATE TABLE \"inner_tasks\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT UNIQUE ,\"media_path\" TEXT,\"start_time\" INTEGER NOT NULL ,\"application_id\" TEXT);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        Log.i("greenDAO", X.g(i10, i11, "Upgrading schema from version ", " to ", " by dropping all tables"), new Object[0]);
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS \"tasks\"");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS \"inner_tasks\"");
        Log.i("greenDAO", "Creating tables for schema version 9", new Object[0]);
        sQLiteDatabase.execSQL("CREATE TABLE \"tasks\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT UNIQUE,\"start_time\" INTEGER,\"media_store_id\" INTEGER,\"media_path\" TEXT,\"progress_status\" INTEGER NOT NULL,\"progress_percentage\" INTEGER NOT NULL,\"jpeg_rotation\" INTEGER NOT NULL,\"no_gaussian\" INTEGER NOT NULL,\"application_id\" TEXT,\"thumbnail_path\" TEXT,\"size\" INTEGER,\"mime_type\" TEXT,\"date_taken\" INTEGER,\"width\" INTEGER,\"height\" INTEGER,\"bucket_id\" TEXT,\"progress_anim_type\" INTEGER,\"capture_timestamp\" INTEGER,\"final_image_received\" INTEGER,\"mivi_bg_service_id\" INTEGER);");
        sQLiteDatabase.execSQL("CREATE TABLE \"inner_tasks\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT UNIQUE ,\"media_path\" TEXT,\"start_time\" INTEGER NOT NULL ,\"application_id\" TEXT);");
    }
}
