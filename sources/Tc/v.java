package Tc;

import A.C0644w3;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.mimoji.common.bean.MimojiItem;
import h0.AbstractC2668c;
import java.util.HashMap;
import java.util.Stack;
import miuix.appcompat.app.ProgressDialog;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends AbstractC2668c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8603a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u f8604c;
    public boolean d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8606g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8609j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8610k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f8611l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8612m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ProgressDialog f8613n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public l f8614o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f8615p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f8616q;
    public int e = 100;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8605f = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap<Integer, MimojiItem> f8607h = new HashMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Stack<Integer> f8608i = new Stack<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f8617r = TtmlNode.TAG_HEAD;

    public final MimojiItem a(Integer num) {
        return this.f8607h.get(num);
    }

    @Override // h0.AbstractC2668c
    @JacocoForceIgnore
    public final boolean achieveEndOfCycle() {
        return false;
    }

    public final int b(int i10) {
        Stack<Integer> stack = this.f8608i;
        if (i10 == 0 && !stack.empty()) {
            return stack.peek().intValue();
        }
        if (stack.size() <= i10) {
            if (stack.isEmpty()) {
                stack.push(0);
            }
            return stack.peek().intValue();
        }
        for (int i11 = 1; i11 <= i10; i11++) {
            stack.pop();
        }
        return stack.peek().intValue();
    }

    public final boolean c() {
        return b(0) == 3;
    }

    public final boolean d() {
        return b(0) == 4;
    }

    public final boolean e() {
        return b(0) == 5;
    }

    public final boolean f() {
        return b(0) == 2;
    }

    public final boolean g() {
        return b(0) <= 2 && this.f8606g != 4;
    }

    public final void h(int i10) {
        Log.d("MIMOJI_MimojiProcessing", C0644w3.i("setMimojiActionState: ", i10), new Object[0]);
        this.f8606g = i10;
    }

    public final void i(MimojiItem mimojiItem, Integer num) {
        this.f8607h.put(num, mimojiItem);
    }

    public final void j(int i10) {
        if (i10 <= 2) {
            this.f8610k = i10;
        }
        Stack<Integer> stack = this.f8608i;
        if (stack.empty() || stack.peek().intValue() != i10) {
            if (stack.size() >= 5) {
                stack.remove(0);
            }
            stack.push(Integer.valueOf(i10));
        }
    }

    public final void reset() {
        this.f8608i.clear();
        this.f8607h.clear();
        this.f8606g = 0;
        this.e = 100;
        this.f8605f = 0;
        this.f8603a = false;
        this.b = false;
        this.f8609j = false;
        this.d = false;
        this.f8610k = 0;
        this.f8617r = TtmlNode.TAG_HEAD;
        this.f8616q = false;
    }

    @Override // h0.AbstractC2668c
    @JacocoForceIgnore
    public final void rollbackData() {
        Log.d("MIMOJI_MimojiProcessing", "rollbackData: ", new Object[0]);
    }
}
