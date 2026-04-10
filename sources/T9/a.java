package T9;

import W9.a;
import android.content.SharedPreferences;
import android.os.UserManager;
import androidx.collection.SimpleArrayMap;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import j6.C2802g;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements a.b, a.InterfaceC0129a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8514a = new Object();
    public SimpleArrayMap<String, Object> b = new SimpleArrayMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f8515c;
    public SharedPreferences.Editor d;

    public final void b() {
        if (isTransient()) {
            throw new RuntimeException("Transient data!");
        }
        synchronized (this.f8514a) {
            try {
                SharedPreferences.Editor editor = this.d;
                if (editor == null) {
                    throw new RuntimeException("Editor null!");
                }
                editor.apply();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final a c() {
        synchronized (this.f8514a) {
            try {
                this.b.clear();
                SharedPreferences.Editor editor = this.d;
                if (editor != null) {
                    editor.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }

    public final boolean d() {
        synchronized (this.f8514a) {
            try {
                SharedPreferences.Editor editor = this.d;
                if (editor == null) {
                    return false;
                }
                return editor.commit();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean e(String str) {
        boolean zContains;
        synchronized (this.f8514a) {
            try {
                zContains = k() != null ? k().contains(str) : false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zContains;
    }

    public final a f() {
        synchronized (this.f8514a) {
            try {
                if (!isTransient() && this.d == null && k() != null) {
                    this.d = k().edit();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }

    public final boolean g(String str, boolean z4) {
        synchronized (this.f8514a) {
            try {
                Boolean boolValueOf = (Boolean) this.b.get(str);
                if (boolValueOf == null && !isTransient() && k() != null) {
                    boolValueOf = Boolean.valueOf(k().getBoolean(str, z4));
                }
                if (boolValueOf != null) {
                    z4 = boolValueOf.booleanValue();
                }
            } finally {
            }
        }
        return z4;
    }

    public final float h(String str, float f10) {
        synchronized (this.f8514a) {
            try {
                Float fValueOf = (Float) this.b.get(str);
                if (fValueOf == null && !isTransient() && k() != null) {
                    fValueOf = Float.valueOf(k().getFloat(str, f10));
                }
                if (fValueOf != null) {
                    f10 = fValueOf.floatValue();
                }
            } finally {
            }
        }
        return f10;
    }

    public final int i(String str, int i10) {
        synchronized (this.f8514a) {
            try {
                Integer numValueOf = (Integer) this.b.get(str);
                if (numValueOf == null && !isTransient() && k() != null) {
                    numValueOf = Integer.valueOf(k().getInt(str, i10));
                }
                if (numValueOf != null) {
                    i10 = numValueOf.intValue();
                }
            } finally {
            }
        }
        return i10;
    }

    public final long j(String str, long j10) {
        synchronized (this.f8514a) {
            try {
                Long lValueOf = (Long) this.b.get(str);
                if (lValueOf == null && !isTransient() && k() != null) {
                    lValueOf = Long.valueOf(k().getLong(str, j10));
                }
                if (lValueOf != null) {
                    j10 = lValueOf.longValue();
                }
            } finally {
            }
        }
        return j10;
    }

    public final SharedPreferences k() {
        SharedPreferences sharedPreferences = this.f8515c;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        C2802g.f23016a.getClass();
        UserManager userManager = (UserManager) C2802g.f23017c.a(C2802g.b[0]);
        boolean zIsUserUnlocked = userManager != null ? userManager.isUserUnlocked() : false;
        if (!zIsUserUnlocked) {
            Log.d("DataItemBase", "getSharedPreferences: isUserUnlocked > false", new Object[0]);
        }
        if (this.f8515c == null && zIsUserUnlocked && !isTransient()) {
            this.f8515c = Global.getApplication().getSharedPreferences(a(), 0);
        }
        return this.f8515c;
    }

    public final String l(String str, String str2) {
        synchronized (this.f8514a) {
            try {
                String string = (String) this.b.get(str);
                if (string == null && !isTransient() && k() != null) {
                    string = k().getString(str, str2);
                }
                if (string != null) {
                    str2 = string;
                }
            } finally {
            }
        }
        return str2;
    }

    public final a m(String str, boolean z4) {
        synchronized (this.f8514a) {
            try {
                this.b.put(str, Boolean.valueOf(z4));
                SharedPreferences.Editor editor = this.d;
                if (editor != null) {
                    editor.putBoolean(str, z4);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }

    public final a n(float f10, String str) {
        synchronized (this.f8514a) {
            try {
                this.b.put(str, Float.valueOf(f10));
                SharedPreferences.Editor editor = this.d;
                if (editor != null) {
                    editor.putFloat(str, f10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }

    public final a o(int i10, String str) {
        synchronized (this.f8514a) {
            try {
                this.b.put(str, Integer.valueOf(i10));
                SharedPreferences.Editor editor = this.d;
                if (editor != null) {
                    editor.putInt(str, i10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }

    public final a p(long j10, String str) {
        synchronized (this.f8514a) {
            try {
                this.b.put(str, Long.valueOf(j10));
                SharedPreferences.Editor editor = this.d;
                if (editor != null) {
                    editor.putLong(str, j10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }

    public final a q(String str, String str2) {
        synchronized (this.f8514a) {
            try {
                this.b.put(str, str2);
                SharedPreferences.Editor editor = this.d;
                if (editor != null) {
                    editor.putString(str, str2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }

    public final a r(String str) {
        synchronized (this.f8514a) {
            try {
                this.b.remove(str);
                SharedPreferences.Editor editor = this.d;
                if (editor != null) {
                    editor.remove(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }
}
