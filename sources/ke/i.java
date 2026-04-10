package ke;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.xiaomi.okdownload.core.breakpoint.BreakpointStoreOnSQLite;
import ie.C2772a;
import java.io.IOException;
import le.EnumC2904a;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final k f23338a = new k(this);

    @NonNull
    public final BreakpointStoreOnSQLite b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final e f23339c;

    @NonNull
    public final f d;

    public i(@NonNull BreakpointStoreOnSQLite breakpointStoreOnSQLite) {
        this.b = breakpointStoreOnSQLite;
        this.d = breakpointStoreOnSQLite.b;
        this.f23339c = breakpointStoreOnSQLite.f19581a;
    }

    @Override // ke.g
    @Nullable
    public final String a(String str) {
        return this.b.b.a(str);
    }

    @Override // ke.g
    public final boolean b(int i10) {
        return this.b.b(i10);
    }

    @Override // ke.g
    public final void c(int i10, @NonNull EnumC2904a enumC2904a, @Nullable IOException iOException) {
        this.d.c(i10, enumC2904a, iOException);
        EnumC2904a enumC2904a2 = EnumC2904a.f23875a;
        k kVar = this.f23338a;
        if (enumC2904a == enumC2904a2) {
            j jVar = kVar.f23342a;
            jVar.f23340a.removeMessages(i10);
            Handler handler = jVar.f23340a;
            Message messageObtainMessage = handler.obtainMessage(-3);
            messageObtainMessage.arg1 = i10;
            handler.sendMessage(messageObtainMessage);
            return;
        }
        j jVar2 = kVar.f23342a;
        Handler handler2 = jVar2.f23340a;
        Handler handler3 = jVar2.f23340a;
        handler2.removeMessages(i10);
        try {
            if (!jVar2.b.contains(Integer.valueOf(i10))) {
                handler3.sendEmptyMessage(i10);
            }
        } finally {
            Message messageObtainMessage2 = handler3.obtainMessage(-2);
            messageObtainMessage2.arg1 = i10;
            handler3.sendMessage(messageObtainMessage2);
        }
    }

    @Override // ke.g
    public final boolean d() {
        return false;
    }

    @Override // ke.g
    public final void e(@NonNull c cVar, int i10, long j10) throws IOException {
        if (this.f23338a.f23342a.b.contains(Integer.valueOf(cVar.f23324a))) {
            this.b.e(cVar, i10, j10);
        } else {
            this.d.e(cVar, i10, j10);
        }
    }

    @Override // ke.g
    @Nullable
    public final c f(@NonNull C2772a c2772a, @NonNull c cVar) {
        return this.b.b.f(c2772a, cVar);
    }

    @Override // ke.g
    public final boolean g(int i10) {
        return this.b.b.g(i10);
    }

    @Override // ke.g
    @Nullable
    public final c get(int i10) {
        return this.b.b.get(i10);
    }

    @Override // ke.g
    public final void h(int i10) {
        this.b.h(i10);
        k kVar = this.f23338a;
        j jVar = kVar.f23342a;
        jVar.f23340a.removeMessages(i10);
        jVar.f23340a.sendEmptyMessageDelayed(i10, kVar.b);
    }

    @Override // ke.g
    @NonNull
    public final c i(@NonNull C2772a c2772a) throws IOException {
        return !this.f23338a.f23342a.b.contains(Integer.valueOf(c2772a.b)) ? this.d.i(c2772a) : this.b.i(c2772a);
    }

    @Override // ke.g
    public final int j(@NonNull C2772a c2772a) {
        return this.b.b.j(c2772a);
    }

    @Override // ke.g
    public final boolean k(@NonNull c cVar) throws IOException {
        return !this.f23338a.f23342a.b.contains(Integer.valueOf(cVar.f23324a)) ? this.d.k(cVar) : this.b.k(cVar);
    }

    @Override // ke.g
    public final boolean l(int i10) {
        return this.b.l(i10);
    }

    public final void m(int i10) throws IOException {
        this.f23339c.b(i10);
        c cVar = this.d.get(i10);
        if (cVar == null || cVar.f23326f.f27257a == null || cVar.e() <= 0) {
            return;
        }
        this.f23339c.a(cVar);
    }

    @Override // ke.g
    public final void remove(int i10) {
        this.d.remove(i10);
        j jVar = this.f23338a.f23342a;
        jVar.f23340a.removeMessages(i10);
        Handler handler = jVar.f23340a;
        Message messageObtainMessage = handler.obtainMessage(-3);
        messageObtainMessage.arg1 = i10;
        handler.sendMessage(messageObtainMessage);
    }
}
