package d9;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: d9.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2230b {
    public static String a(Context context, String str, String str2) {
        return context.getSharedPreferences(str, 0).getString(str2, null);
    }

    public static void b(Context context, String str, String str2, String str3) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
        editorEdit.putString(str2, str3);
        editorEdit.apply();
    }

    public static void c(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
        editorEdit.remove(str2);
        editorEdit.apply();
    }
}
