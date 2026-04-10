package n9;

import android.content.SharedPreferences;

/* JADX INFO: renamed from: n9.F, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3013F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f26705a;

    public final void a(String str) {
        Ag.a.l("WmPreference", "saveCurrentWatermarkId: ".concat(str));
        SharedPreferences sharedPreferences = this.f26705a;
        if (sharedPreferences == null) {
            kotlin.jvm.internal.l.n("pref");
            throw null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("current_watermark", str);
        editorEdit.apply();
    }

    public final void b(String list) {
        kotlin.jvm.internal.l.f(list, "list");
        Ag.a.l("WmPreference", "setSupportList: ".concat(list));
        SharedPreferences sharedPreferences = this.f26705a;
        if (sharedPreferences == null) {
            kotlin.jvm.internal.l.n("pref");
            throw null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("supported_watermark_list", list);
        editorEdit.apply();
    }
}
