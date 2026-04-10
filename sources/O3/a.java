package O3;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import b0.W0;
import com.android.camera.data.data.h;
import e0.q;
import f0.s0;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ExceptionNoMessage"})
public final class a implements SharedPreferences {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f5967a = new a();

    /* JADX INFO: renamed from: O3.a$a, reason: collision with other inner class name */
    public class SharedPreferencesEditorC0080a implements SharedPreferences.Editor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public q f5968a;
        public W0 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public s0 f5969c;

        @Override // android.content.SharedPreferences.Editor
        public final void apply() {
            this.f5968a.b();
            this.b.b();
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor clear() {
            this.f5968a.c();
            this.b.c();
            this.f5969c.c();
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final boolean commit() {
            return this.f5968a.d() && this.b.d();
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putBoolean(String str, boolean z4) {
            if (h.i0(str)) {
                this.b.m(str, z4);
            } else if (h.a1(str)) {
                this.f5969c.m(str, z4);
            } else {
                this.f5968a.m(str, z4);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putFloat(String str, float f10) {
            if (h.i0(str)) {
                this.b.n(f10, str);
            } else if (h.a1(str)) {
                this.f5969c.n(f10, str);
            } else {
                this.f5968a.n(f10, str);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putInt(String str, int i10) {
            if (h.i0(str)) {
                this.b.o(i10, str);
            } else if (h.a1(str)) {
                this.f5969c.o(i10, str);
            } else {
                this.f5968a.o(i10, str);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putLong(String str, long j10) {
            if (h.i0(str)) {
                this.b.p(j10, str);
            } else if (h.a1(str)) {
                this.f5969c.p(j10, str);
            } else {
                this.f5968a.p(j10, str);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putString(String str, String str2) {
            if (h.i0(str)) {
                this.b.q(str, str2);
            } else if (h.a1(str)) {
                this.f5969c.q(str, str2);
            } else {
                this.f5968a.q(str, str2);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            throw new UnsupportedOperationException();
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor remove(String str) {
            this.f5968a.r(str);
            this.b.r(str);
            this.f5969c.r(str);
            return this;
        }
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        return h.i0(str) ? Z.a.a().e(str) : h.a1(str) ? Z.a.i().e(str) : Z.a.f().e(str);
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        SharedPreferencesEditorC0080a sharedPreferencesEditorC0080a = new SharedPreferencesEditorC0080a();
        q qVarF = Z.a.f();
        qVarF.f();
        sharedPreferencesEditorC0080a.f5968a = qVarF;
        W0 w0A = Z.a.a();
        w0A.f();
        sharedPreferencesEditorC0080a.b = w0A;
        s0 s0VarI = Z.a.i();
        s0VarI.f();
        sharedPreferencesEditorC0080a.f5969c = s0VarI;
        return sharedPreferencesEditorC0080a;
    }

    @Override // android.content.SharedPreferences
    public final Map<String, ?> getAll() {
        return null;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z4) {
        return h.i0(str) ? Z.a.a().g(str, z4) : h.a1(str) ? Z.a.i().g(str, z4) : Z.a.f().g(str, z4);
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f10) {
        return h.i0(str) ? Z.a.a().h(str, f10) : h.a1(str) ? Z.a.i().h(str, f10) : Z.a.f().h(str, f10);
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i10) {
        return h.i0(str) ? Z.a.b().i(str, i10) : h.a1(str) ? Z.a.i().i(str, i10) : Z.a.f().i(str, i10);
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j10) {
        return h.i0(str) ? Z.a.a().j(str, j10) : h.a1(str) ? Z.a.i().j(str, j10) : Z.a.f().j(str, j10);
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        return h.i0(str) ? Z.a.a().l(str, str2) : h.a1(str) ? Z.a.i().l(str, str2) : Z.a.f().l(str, str2);
    }

    @Override // android.content.SharedPreferences
    public final Set<String> getStringSet(String str, Set<String> set) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }
}
