package O5;

import android.opengl.GLES20;
import com.android.camera.effect.renders.C1473b;
import com.android.camera.effect.renders.o;
import com.android.camera.effect.renders.s;
import f6.C2336a;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends C2336a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f5990l;

    public d(int i10) {
        this.f5990l = i10;
        switch (i10) {
            case 1:
                this.f21995a = new o(this);
                o oVar = new o(this);
                this.b = oVar;
                oVar.a(new s(this));
                this.b.a(new C1473b(this));
                this.b.a(new com.android.camera.effect.renders.h(this));
                e();
                this.f22002k = false;
                break;
        }
    }

    @Override // f6.C2336a, f6.InterfaceC2342g
    public void b(Q0.b bVar) {
        switch (this.f5990l) {
            case 1:
                this.b.draw(bVar);
                break;
            default:
                super.b(bVar);
                break;
        }
    }

    @Override // f6.InterfaceC2342g
    public void c() {
        switch (this.f5990l) {
            case 1:
                o oVar = this.b;
                int i10 = P0.d.f6467j;
                if (oVar.f(i10) == null) {
                    this.b.a(this.f21995a.f(i10));
                }
                break;
        }
    }

    @Override // f6.C2336a
    public void e() {
        switch (this.f5990l) {
            case 1:
                super.e();
                GLES20.glEnable(3024);
                GLES20.glLineWidth(1.0f);
                break;
            default:
                super.e();
                break;
        }
    }

    public final void h() {
        switch (this.f5990l) {
            case 0:
                this.f21995a.deleteBuffer();
                this.b.deleteBuffer();
                this.f21995a.destroy();
                this.b.destroy();
                break;
            default:
                this.f21995a.destroy();
                this.b.destroy();
                break;
        }
    }
}
