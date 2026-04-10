package Wb;

import A.N;
import Eg.E0;
import V1.A;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Vector;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9863a;
    public c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HandlerThread f9864c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public pb.c f9865a;
        public long b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f9866c;
        public String d;
        public E0 e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public E0 f9867f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public E0 f9868g;

        @JacocoForceIgnore
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("time=");
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(this.b);
            sb2.append(String.format(Locale.ENGLISH, "%tm-%td %tH:%tM:%tS.%tL", calendar, calendar, calendar, calendar, calendar, calendar));
            sb2.append(" processed=");
            E0 e02 = this.e;
            sb2.append(e02 == null ? "<null>" : e02.j());
            sb2.append(" org=");
            E0 e03 = this.f9867f;
            sb2.append(e03 == null ? "<null>" : e03.j());
            sb2.append(" dest=");
            E0 e04 = this.f9868g;
            sb2.append(e04 != null ? e04.j() : "<null>");
            sb2.append(" what=");
            pb.c cVar = this.f9865a;
            String strL = cVar != null ? cVar.l(this.f9866c) : "";
            if (TextUtils.isEmpty(strL)) {
                sb2.append(this.f9866c);
                sb2.append("(0x");
                A.j(sb2, ")", this.f9866c);
            } else {
                sb2.append(strL);
            }
            if (!TextUtils.isEmpty(this.d)) {
                sb2.append(" ");
                sb2.append(this.d);
            }
            return sb2.toString();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Vector<a> f9869a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f9870c;
    }

    public static class c extends Handler {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final Object f9871q = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f9872a;
        public boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b f9873c;
        public boolean d;
        public C0131c[] e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f9874f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public C0131c[] f9875g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f9876h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public a f9877i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public b f9878j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public pb.c f9879k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public HashMap<E0, C0131c> f9880l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public E0 f9881m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public E0 f9882n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f9883o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public ArrayList<Message> f9884p;

        public class a extends E0 {
            public a() {
            }

            @Override // Eg.E0
            public final boolean n(Message message) {
                c.this.f9879k.getClass();
                return true;
            }
        }

        public class b extends E0 {
        }

        /* JADX INFO: renamed from: Wb.e$c$c, reason: collision with other inner class name */
        public class C0131c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public E0 f9886a;
            public C0131c b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f9887c;

            public final String toString() {
                StringBuilder sb2 = new StringBuilder("state=");
                sb2.append(this.f9886a.j());
                sb2.append(",active=");
                sb2.append(this.f9887c);
                sb2.append(",parent=");
                C0131c c0131c = this.b;
                sb2.append(c0131c == null ? "null" : c0131c.f9886a.j());
                return sb2.toString();
            }
        }

        public final C0131c a(E0 e02, E0 e03) {
            if (this.b) {
                pb.c cVar = this.f9879k;
                StringBuilder sb2 = new StringBuilder("addStateInternal: E state=");
                sb2.append(e02.j());
                sb2.append(",parent=");
                sb2.append(e03 == null ? "" : e03.j());
                cVar.c(sb2.toString());
            }
            HashMap<E0, C0131c> map = this.f9880l;
            C0131c c0131cA = null;
            if (e03 != null) {
                C0131c c0131c = map.get(e03);
                c0131cA = c0131c == null ? a(e03, null) : c0131c;
            }
            C0131c c0131c2 = map.get(e02);
            if (c0131c2 == null) {
                c0131c2 = new C0131c();
                map.put(e02, c0131c2);
            }
            C0131c c0131c3 = c0131c2.b;
            if (c0131c3 != null && c0131c3 != c0131cA) {
                throw new RuntimeException("state already added");
            }
            c0131c2.f9886a = e02;
            c0131c2.b = c0131cA;
            c0131c2.f9887c = false;
            if (this.b) {
                this.f9879k.c("addStateInternal: X stateInfo: " + c0131c2);
            }
            return c0131c2;
        }

        public final void b(int i10) {
            pb.c cVar;
            int i11 = i10;
            while (true) {
                int i12 = this.f9874f;
                if (i11 > i12) {
                    this.f9883o = false;
                    return;
                }
                if (i10 == i12) {
                    this.f9883o = false;
                }
                if (this.b && (cVar = this.f9879k) != null) {
                    cVar.c("invokeEnterMethods: " + this.e[i11].f9886a.j());
                }
                this.e[i11].f9886a.g();
                this.e[i11].f9887c = true;
                i11++;
            }
        }

        public final int c() {
            int i10 = this.f9874f + 1;
            int i11 = i10;
            for (int i12 = this.f9876h - 1; i12 >= 0; i12--) {
                if (this.b) {
                    this.f9879k.c("moveTempStackToStateStack: i=" + i12 + ",j=" + i11);
                }
                this.e[i11] = this.f9875g[i12];
                i11++;
            }
            this.f9874f = i11 - 1;
            if (this.b) {
                pb.c cVar = this.f9879k;
                StringBuilder sb2 = new StringBuilder("moveTempStackToStateStack: X mStateStackTop=");
                androidx.concurrent.futures.a.h(sb2, this.f9874f, ",startingIndex=", i10, ",Top=");
                sb2.append(this.e[this.f9874f].f9886a.j());
                cVar.c(sb2.toString());
            }
            return i10;
        }

        public final void d(E0 e02) {
            if (this.f9883o) {
                Log.e(this.f9879k.f9863a, "transitionTo called while transition already in progress to " + this.f9882n + ", new target state=" + e02, new Object[0]);
            }
            this.f9882n = e02;
            if (this.b) {
                this.f9879k.c("transitionTo: destState=" + this.f9882n.j());
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x00f5  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00f7  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x00fb A[DONT_GENERATE] */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void handleMessage(Message message) {
            pb.c cVar;
            pb.c cVar2;
            pb.c cVar3;
            pb.c cVar4;
            C0131c c0131c;
            int i10;
            if (this.f9872a) {
                return;
            }
            pb.c cVar5 = this.f9879k;
            if (cVar5 != null) {
                int i11 = message.what;
            }
            if (this.b && cVar5 != null) {
                cVar5.c("handleMessage: E msg.what=" + this.f9879k.l(message.what));
            }
            if (this.d || (i10 = message.what) == -1) {
                C0131c c0131c2 = this.e[this.f9874f];
                if (this.b && (cVar3 = this.f9879k) != null) {
                    cVar3.c("processMsg: " + c0131c2.f9886a.j());
                }
                if (message.what == -1 && message.obj == f9871q) {
                    d(this.f9878j);
                } else {
                    while (true) {
                        if (c0131c2 == null || c0131c2.f9886a.n(message)) {
                            break;
                        }
                        c0131c2 = c0131c2.b;
                        if (c0131c2 != null || (cVar2 = this.f9879k) == null) {
                            if (this.b && (cVar = this.f9879k) != null) {
                                cVar.c("processMsg: " + c0131c2.f9886a.j());
                            }
                        } else if (cVar2.b.b) {
                            Log.e(cVar2.f9863a, " - unhandledMessage: msg.what=" + message.what, new Object[0]);
                        }
                    }
                }
                E0 e02 = c0131c2 != null ? c0131c2.f9886a : null;
                E0 e03 = this.e[this.f9874f].f9886a;
                this.f9879k.getClass();
                boolean z4 = message.obj == f9871q;
                synchronized (this.f9873c) {
                }
                if (z4) {
                    b bVar = this.f9873c;
                    pb.c cVar6 = this.f9879k;
                    cVar6.getClass();
                    E0 e04 = this.f9882n;
                    synchronized (bVar) {
                        try {
                            if (bVar.f9869a.size() < bVar.b) {
                                Vector<a> vector = bVar.f9869a;
                                a aVar = new a();
                                aVar.f9865a = cVar6;
                                aVar.b = System.currentTimeMillis();
                                aVar.f9866c = message != null ? message.what : 0;
                                aVar.d = "";
                                aVar.e = e02;
                                aVar.f9867f = e03;
                                aVar.f9868g = e04;
                                vector.add(aVar);
                            } else {
                                a aVar2 = bVar.f9869a.get(bVar.f9870c);
                                int i12 = bVar.f9870c + 1;
                                bVar.f9870c = i12;
                                if (i12 >= bVar.b) {
                                    bVar.f9870c = 0;
                                }
                                aVar2.f9865a = cVar6;
                                aVar2.b = System.currentTimeMillis();
                                aVar2.f9866c = message != null ? message.what : 0;
                                aVar2.d = "";
                                aVar2.e = e02;
                                aVar2.f9867f = e03;
                                aVar2.f9868g = e04;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                E0 e05 = this.f9882n;
                if (e05 != null) {
                    while (true) {
                        if (this.b) {
                            this.f9879k.c("handleMessage: new destination call exit/enter");
                        }
                        this.f9876h = 0;
                        C0131c c0131c3 = this.f9880l.get(e05);
                        do {
                            C0131c[] c0131cArr = this.f9875g;
                            int i13 = this.f9876h;
                            this.f9876h = i13 + 1;
                            c0131cArr[i13] = c0131c3;
                            c0131c3 = c0131c3.b;
                            if (c0131c3 == null) {
                                break;
                            }
                        } while (!c0131c3.f9887c);
                        if (this.b) {
                            this.f9879k.c("setupTempStateStackWithStatesToEnter: X mTempStateStackCount=" + this.f9876h + ",curStateInfo: " + c0131c3);
                        }
                        this.f9883o = true;
                        while (true) {
                            int i14 = this.f9874f;
                            if (i14 < 0 || (c0131c = this.e[i14]) == c0131c3) {
                                break;
                            }
                            E0 e06 = c0131c.f9886a;
                            if (this.b) {
                                this.f9879k.c("invokeExitMethods: " + e06.j());
                            }
                            e06.getClass();
                            C0131c[] c0131cArr2 = this.e;
                            int i15 = this.f9874f;
                            c0131cArr2[i15].f9887c = false;
                            this.f9874f = i15 - 1;
                        }
                        b(c());
                        ArrayList<Message> arrayList = this.f9884p;
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            Message message2 = arrayList.get(size);
                            if (this.b) {
                                this.f9879k.c("moveDeferredMessageAtFrontOfQueue; what=" + message2.what);
                            }
                            sendMessageAtFrontOfQueue(message2);
                        }
                        arrayList.clear();
                        E0 e07 = this.f9882n;
                        if (e05 == e07) {
                            break;
                        } else {
                            e05 = e07;
                        }
                    }
                    this.f9882n = null;
                }
                if (e05 != null) {
                    if (e05 == this.f9878j) {
                        this.f9879k.d();
                        if (this.f9879k.f9864c != null) {
                            getLooper().quit();
                            this.f9879k.f9864c = null;
                        }
                        this.f9879k.b = null;
                        this.f9879k = null;
                        b bVar2 = this.f9873c;
                        synchronized (bVar2) {
                            bVar2.f9869a.clear();
                        }
                        this.e = null;
                        this.f9875g = null;
                        this.f9880l.clear();
                        this.f9881m = null;
                        this.f9882n = null;
                        this.f9884p.clear();
                        this.f9872a = true;
                    } else if (e05 == this.f9877i) {
                        this.f9879k.getClass();
                    }
                }
                if (!this.b || (cVar4 = this.f9879k) == null) {
                    return;
                }
                cVar4.c("handleMessage: X");
                return;
            }
            if (i10 != -2 || message.obj != f9871q) {
                throw new RuntimeException("StateMachine.handleMessage: The start method not called, received msg: " + message);
            }
            this.d = true;
            b(0);
            E0 e032 = this.e[this.f9874f].f9886a;
            this.f9879k.getClass();
            if (message.obj == f9871q) {
            }
            synchronized (this.f9873c) {
            }
        }
    }

    public final void a(E0 e02, E0 e03) {
        c cVar = this.b;
        Object obj = c.f9871q;
        cVar.a(e02, e03);
    }

    public final void b(Message message) {
        c cVar = this.b;
        if (cVar.b) {
            cVar.f9879k.c("deferMessage: msg=" + message.what);
        }
        Message messageObtainMessage = cVar.obtainMessage();
        messageObtainMessage.copyFrom(message);
        cVar.f9884p.add(messageObtainMessage);
    }

    public final void c(String str) {
        Log.d(this.f9863a, str, new Object[0]);
    }

    public void d() {
        throw null;
    }

    public final void e(int i10) {
        c cVar = this.b;
        if (cVar == null) {
            return;
        }
        cVar.sendMessage(Message.obtain(cVar, i10));
    }

    public final void f(int i10, int i11) {
        c cVar = this.b;
        if (cVar == null) {
            return;
        }
        cVar.sendMessage(Message.obtain(cVar, i10, i11, 0));
    }

    public final void g(E0 e02) {
        c cVar = this.b;
        if (cVar.b) {
            cVar.f9879k.c("setInitialState: initialState=" + e02.j());
        }
        cVar.f9881m = e02;
    }

    public final void h() {
        b bVar = this.b.f9873c;
        synchronized (bVar) {
            bVar.b = 100;
            bVar.f9870c = 0;
            bVar.f9869a.clear();
        }
    }

    public void i() {
        c cVar = this.b;
        if (cVar == null) {
            return;
        }
        if (cVar.b) {
            cVar.f9879k.c("completeConstruction: E");
        }
        HashMap<E0, c.C0131c> map = cVar.f9880l;
        int i10 = 0;
        int i11 = 0;
        for (c.C0131c c0131c : map.values()) {
            int i12 = 0;
            while (c0131c != null) {
                c0131c = c0131c.b;
                i12++;
            }
            if (i11 < i12) {
                i11 = i12;
            }
        }
        if (cVar.b) {
            cVar.f9879k.c("completeConstruction: maxDepth=" + i11);
        }
        cVar.e = new c.C0131c[i11];
        cVar.f9875g = new c.C0131c[i11];
        if (cVar.b) {
            cVar.f9879k.c("setupInitialStateStack: E mInitialState=" + cVar.f9881m.j());
        }
        c.C0131c c0131c2 = map.get(cVar.f9881m);
        while (true) {
            cVar.f9876h = i10;
            if (c0131c2 == null) {
                break;
            }
            c.C0131c[] c0131cArr = cVar.f9875g;
            int i13 = cVar.f9876h;
            c0131cArr[i13] = c0131c2;
            c0131c2 = c0131c2.b;
            i10 = i13 + 1;
        }
        cVar.f9874f = -1;
        cVar.c();
        cVar.sendMessageAtFrontOfQueue(cVar.obtainMessage(-2, c.f9871q));
        if (cVar.b) {
            cVar.f9879k.c("completeConstruction: X");
        }
    }

    public final void j(E0 e02) {
        c cVar = this.b;
        Object obj = c.f9871q;
        cVar.d(e02);
    }

    @JacocoForceIgnore
    public final String toString() {
        String str;
        String strJ = "(null)";
        try {
            str = this.f9863a;
            try {
                c cVar = this.b;
                int i10 = cVar.f9874f;
                E0 e02 = i10 < 0 ? null : cVar.e[i10].f9886a;
                if (e02 != null) {
                    strJ = e02.j();
                }
            } catch (ArrayIndexOutOfBoundsException | NullPointerException unused) {
            }
        } catch (ArrayIndexOutOfBoundsException | NullPointerException unused2) {
            str = "(null)";
        }
        return N.g("name=", str, " state=", strJ);
    }
}
