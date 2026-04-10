package com.miui.camerainfra.cloudconfig.data.cache.disk;

import I7.a;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Database(entities = {a.class}, version = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/miui/camerainfra/cloudconfig/data/cache/disk/CloudConfigDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "cloud-config-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class CloudConfigDatabase extends RoomDatabase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static CloudConfigDatabase f18060a;

    public abstract J7.a a();
}
