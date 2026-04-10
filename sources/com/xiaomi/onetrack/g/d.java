package com.xiaomi.onetrack.g;

import A.W;
import android.text.TextUtils;
import com.xiaomi.onetrack.api.al;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f20257a = 200;
    public static final int b = 401;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f20258c = 404;
    public int d;
    public JSONArray e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f20259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f20260g;

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (this.d == 200) {
                this.e = jSONObject.optJSONArray("messageIds");
            } else {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR);
                this.f20259f = jSONObjectOptJSONObject.optString(al.f19808o);
                this.f20260g = jSONObjectOptJSONObject.optString("status");
            }
        } catch (Exception unused) {
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("PublishResponse{code=");
        sb2.append(this.d);
        sb2.append(", messageIds=");
        sb2.append(this.e);
        sb2.append(", message='");
        sb2.append(this.f20259f);
        sb2.append("', status='");
        return W.h(sb2, this.f20260g, "'}");
    }
}
