package ke;

import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Handler f23340a;

    @NonNull
    public final HashSet b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final i f23341c;

    public j(@NonNull i iVar) {
        this.f23341c = iVar;
        HandlerThread handlerThread = new HandlerThread("OkDownload RemitHandoverToDB");
        handlerThread.start();
        this.f23340a = new Handler(handlerThread.getLooper(), this);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        i iVar = this.f23341c;
        HashSet hashSet = this.b;
        e eVar = iVar.f23339c;
        if (i10 == -3) {
            int i11 = message.arg1;
            hashSet.remove(Integer.valueOf(i11));
            eVar.b(i11);
            return true;
        }
        if (i10 == -2) {
            hashSet.remove(Integer.valueOf(message.arg1));
            return true;
        }
        if (i10 == -1) {
            List list = (List) message.obj;
            hashSet.removeAll(list);
            Objects.toString(list);
            return true;
        }
        if (i10 != 0) {
            try {
                iVar.m(i10);
                hashSet.add(Integer.valueOf(i10));
                return true;
            } catch (IOException unused) {
                return true;
            }
        }
        List list2 = (List) message.obj;
        try {
            SQLiteDatabase writableDatabase = eVar.getWritableDatabase();
            writableDatabase.beginTransaction();
            try {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    iVar.m(((Integer) it.next()).intValue());
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
                hashSet.addAll(list2);
                list2.toString();
                return true;
            } catch (Throwable th2) {
                writableDatabase.endTransaction();
                throw th2;
            }
        } catch (IOException unused2) {
            Objects.toString(list2);
            return true;
        }
    }
}
