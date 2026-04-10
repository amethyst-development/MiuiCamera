package Td;

import android.opengl.GLES20;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends Ud.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8624c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8625f;

    @Override // Ud.b
    public final a a() {
        return new a();
    }

    @Override // Ud.b
    public final void b() {
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f8792a, "aPosition");
        this.e = iGlGetAttribLocation;
        Ud.a.a(iGlGetAttribLocation, "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.f8792a, "aTextureCoord");
        this.f8625f = iGlGetAttribLocation2;
        Ud.a.a(iGlGetAttribLocation2, "aTextureCoord");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f8792a, "uMVPMatrix");
        this.f8624c = iGlGetUniformLocation;
        Ud.a.a(iGlGetUniformLocation, "uMVPMatrix");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.f8792a, "uTexMatrix");
        this.d = iGlGetUniformLocation2;
        Ud.a.a(iGlGetUniformLocation2, "uTexMatrix");
    }
}
