package com.android.camera.module.video;

import A.N2;
import V3.X0;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.android.camera.module.VideoBase;
import j3.C2791b;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.jcodec.containers.mp4.boxes.MsrtBox;

/* JADX INFO: loaded from: classes2.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f15823a;
    public final /* synthetic */ VideoBase.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ X0 f15824c;

    public z(List list, VideoBase.e eVar, X0 x02) {
        this.f15823a = list;
        this.b = eVar;
        this.f15824c = x02;
    }

    public final void a(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        List<C2791b.a> list = this.f15823a;
        if (zIsEmpty) {
            Log.e("SubtitleAndVideoTagCont", "video subtitle is empty ", new Object[0]);
        } else {
            Log.e("SubtitleAndVideoTagCont", N2.g("onResult, sub title  ", str), new Object[0]);
            list.add(new C2791b.a("com.xiaomi.support_subtitle", MsrtBox.fourcc(), str.getBytes(StandardCharsets.UTF_8)));
        }
        this.b.a(list);
    }
}
