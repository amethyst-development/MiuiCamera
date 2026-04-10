package com.android.camera.module;

import V3.InterfaceC1087o0;
import android.graphics.Point;
import android.net.Uri;
import android.os.Parcelable;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.ui.DragLayout;
import g5.InterfaceC2632a;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class E implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15582a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15583c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ E(Object obj, Parcelable parcelable, int i10) {
        this.f15582a = i10;
        this.b = obj;
        this.f15583c = parcelable;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: g5.a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.android.camera.fragment.BaseFragment, com.android.camera.ui.DragLayout$c] */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f15582a) {
            case 0:
                FilmDreamModule.lambda$onNewUriArrived$6((String) this.b, (Uri) this.f15583c, (V3.O) obj);
                break;
            case 1:
                ((CosmeticMirrorModule) this.b).lambda$onDoubleTap$1((Point) this.f15583c, (InterfaceC1087o0) obj);
                break;
            default:
                ((InterfaceC2632a) obj).E2((String) this.b, (BaseFragment) this.f15583c);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.android.camera.ui.DragLayout$c */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ E(String str, DragLayout.c cVar) {
        this.f15582a = 2;
        this.b = str;
        this.f15583c = (BaseFragment) cVar;
    }
}
