package K7;

import android.content.Context;
import androidx.room.Room;
import com.miui.camerainfra.cloudconfig.data.cache.disk.CloudConfigDatabase;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends Lambda implements InterfaceC2906a<J7.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f4258a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar) {
        super(0);
        this.f4258a = aVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final J7.a invoke() {
        CloudConfigDatabase cloudConfigDatabase = CloudConfigDatabase.f18060a;
        Context context = this.f4258a.f4257a;
        if (CloudConfigDatabase.f18060a == null) {
            Context applicationContext = context.getApplicationContext();
            l.e(applicationContext, "context.applicationContext");
            CloudConfigDatabase.f18060a = (CloudConfigDatabase) Room.databaseBuilder(applicationContext, CloudConfigDatabase.class, "CloudConfig.db").build();
        }
        CloudConfigDatabase cloudConfigDatabase2 = CloudConfigDatabase.f18060a;
        l.c(cloudConfigDatabase2);
        return cloudConfigDatabase2.a();
    }
}
