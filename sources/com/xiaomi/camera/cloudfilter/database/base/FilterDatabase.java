package com.xiaomi.camera.cloudfilter.database.base;

import Ag.a;
import J9.g;
import We.f;
import android.app.Application;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.cloudfilter.database.dao.ResourceDownloadDao;
import com.xiaomi.camera.cloudfilter.database.entity.ResourceDownloadInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@Database(entities = {ResourceDownloadInfo.class}, version = 3)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/database/base/FilterDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "resourceDownloadDao", "Lcom/xiaomi/camera/cloudfilter/database/dao/ResourceDownloadDao;", "Companion", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class FilterDatabase extends RoomDatabase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final FilterDatabase$Companion$MIGRATION_2_3$1 MIGRATION_2_3 = new Migration() { // from class: com.xiaomi.camera.cloudfilter.database.base.FilterDatabase$Companion$MIGRATION_2_3$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) {
            l.f(database, "database");
            database.execSQL("CREATE TABLE `filter_resource_downloads` (`id` INTEGER NOT NULL, `filterId` INTEGER NOT NULL, `savedPath` TEXT NOT NULL, `md5` TEXT NOT NULL, PRIMARY KEY(`id`))");
        }
    };
    private static final f<FilterDatabase> instance$delegate = a.w(new g(7));

    @Metadata(d1 = {"\u0000\u001b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u001b\u0010\u0007\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/database/base/FilterDatabase$Companion;", "", "<init>", "()V", "MIGRATION_2_3", "com/xiaomi/camera/cloudfilter/database/base/FilterDatabase$Companion$MIGRATION_2_3$1", "Lcom/xiaomi/camera/cloudfilter/database/base/FilterDatabase$Companion$MIGRATION_2_3$1;", "instance", "Lcom/xiaomi/camera/cloudfilter/database/base/FilterDatabase;", "getInstance", "()Lcom/xiaomi/camera/cloudfilter/database/base/FilterDatabase;", "instance$delegate", "Lkotlin/Lazy;", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.xiaomi.camera.cloudfilter.database.base.FilterDatabase.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FilterDatabase getInstance() {
            return (FilterDatabase) FilterDatabase.instance$delegate.getValue();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FilterDatabase instance_delegate$lambda$0() {
        Application application = Global.getApplication();
        l.e(application, "getApplication(...)");
        return (FilterDatabase) Room.databaseBuilder(application, FilterDatabase.class, "camera_filter").addMigrations(MIGRATION_2_3).build();
    }

    public abstract ResourceDownloadDao resourceDownloadDao();
}
