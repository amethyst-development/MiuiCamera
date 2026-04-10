package yd;

import Bg.m;
import We.n;
import com.faceunity.core.avatar.model.Avatar;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Avatar f30410a;
    public final n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f30411c;

    public interface a {
        void a();
    }

    public final class b implements Runnable {
        public long b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile boolean f30412a = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f30413c = true;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() throws InterruptedException {
            while (this.f30412a) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
                long j10 = 30;
                if (jCurrentTimeMillis < j10) {
                    Thread.sleep(j10 - jCurrentTimeMillis);
                }
                this.b = System.currentTimeMillis();
                Float animationGraphParamFloat = e.this.f30410a.animationGraph.getAnimationGraphParamFloat("DefaultAnimNodeProgress");
                float fFloatValue = animationGraphParamFloat != null ? animationGraphParamFloat.floatValue() : 0.0f;
                if (((int) fFloatValue) > 0 && this.f30413c) {
                    this.f30413c = false;
                    a aVar = e.this.f30411c;
                    if (aVar != null) {
                        aVar.a();
                    }
                } else if (!this.f30413c && fFloatValue < 1.0f) {
                    this.f30413c = true;
                }
            }
        }
    }

    public e(Avatar avatar) {
        l.f(avatar, "avatar");
        this.f30410a = avatar;
        this.b = Ag.a.w(new m(this, 4));
    }
}
