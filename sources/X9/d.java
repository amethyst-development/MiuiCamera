package X9;

import A.C0594m2;
import X9.a;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.Set;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements X9.a<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f10099a;

    public static final class a implements a.InterfaceC0137a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SharedPreferences.Editor f10100a;

        public a(SharedPreferences.Editor editor) {
            this.f10100a = editor;
        }

        @Override // X9.a.InterfaceC0137a
        public final a.InterfaceC0137a a(Object value, String key) {
            l.f(key, "key");
            l.f(value, "value");
            boolean z4 = value instanceof Integer;
            SharedPreferences.Editor editor = this.f10100a;
            if (z4) {
                editor.putInt(key, ((Number) value).intValue());
            } else if (value instanceof Long) {
                editor.putLong(key, ((Number) value).longValue());
            } else if (value instanceof Float) {
                editor.putFloat(key, ((Number) value).floatValue());
            } else if (value instanceof Boolean) {
                editor.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value instanceof String) {
                editor.putString(key, (String) value);
            } else {
                if (!(value instanceof Set)) {
                    throw new IllegalArgumentException(C0594m2.e(value, "Unsupport value type: "));
                }
                editor.putStringSet(key, (Set) value);
            }
            return this;
        }

        @Override // X9.a.InterfaceC0137a
        public final void apply() {
            this.f10100a.apply();
        }
    }

    public d(Context context, String prefName, int i10) {
        l.f(context, "context");
        l.f(prefName, "prefName");
        this.f10099a = context.getSharedPreferences(prefName, i10);
    }

    @Override // X9.a
    public final Object a(Object obj, String key) {
        l.f(key, "key");
        Object obj2 = this.f10099a.getAll().get(key);
        return obj2 != null ? obj2 : obj;
    }

    @Override // X9.a
    public final void b(String key, Object value) {
        l.f(key, "key");
        l.f(value, "value");
        a aVar = (a) edit();
        aVar.a(value, key);
        aVar.apply();
    }

    @Override // X9.a
    public final void clear() {
        a aVar = (a) edit();
        aVar.f10100a.clear();
        aVar.apply();
    }

    @Override // X9.a
    public final boolean contains(String key) {
        l.f(key, "key");
        return this.f10099a.contains(key);
    }

    @Override // X9.a
    public final a.InterfaceC0137a<String> edit() {
        SharedPreferences.Editor editorEdit = this.f10099a.edit();
        l.e(editorEdit, "edit(...)");
        return new a(editorEdit);
    }

    @Override // X9.a
    public final void remove(String key) {
        l.f(key, "key");
        a aVar = (a) edit();
        aVar.f10100a.remove(key);
        aVar.apply();
    }
}
