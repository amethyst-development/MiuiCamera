package com.android.camera.fragment.watermark.wmSettingV2.custom;

import A.b4;
import Bg.e;
import Bg.q;
import Bg.w;
import Cg.p;
import Eg.J;
import G4.a;
import J2.c;
import We.s;
import android.text.TextUtils;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.xiaomi.cam.watermark.b;
import hf.C2713k;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import n9.C3012E;
import n9.I;
import xc.C3634a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\u0005H\u0014J\n\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0014J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0014J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005H\u0014J\b\u0010\u0012\u001a\u00020\u0010H\u0014J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nH\u0002J\b\u0010\u0017\u001a\u00020\u0015H\u0014J\u0010\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0005H\u0014J\b\u0010\u001a\u001a\u00020\nH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/custom/WmCustomTextActivity;", "Lcom/android/camera/fragment/watermark/wmSettingV2/custom/WmCustomEditActivity;", "<init>", "()V", "folder", "", "fileName", "needUpperCapContent", "", "getTitleText", "", "getStoredHistoryList", "getInitialEditContent", "save", "text", "updateHistory", "", "editText", "clearHistory", "getCustomWords", "getCustomInputFilter", "Landroid/text/InputFilter;", "maxLen", "getInputFilter", "getTextLength", "content", "getMaxLength", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WmCustomTextActivity extends WmCustomEditActivity {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f15174u = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f15175s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f15176t;

    public WmCustomTextActivity() {
        b bVarA = C3012E.f26691a.a();
        this.f15175s = (bVarA != null ? bVarA.f18246a : null) + "/userData/resource";
        this.f15176t = "custom_text";
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // com.android.camera.fragment.watermark.wmSettingV2.custom.WmCustomEditActivity
    public final void Ji() {
        LinkedList linkedList = this.e;
        linkedList.clear();
        this.f15161g.submitList(linkedList);
        Ni();
        File file = new File(this.f15175s, this.f15176t);
        if (!file.exists()) {
            return;
        }
        try {
            FileWriter fileWriter = new FileWriter(file, false);
            try {
                s sVar = s.f9920a;
                J.b(fileWriter, null);
            } finally {
            }
        } catch (IOException e) {
            Log.d("WmCustomTextActivity", "clearHistory->clear file data fail: " + e, new Object[0]);
        }
    }

    @Override // com.android.camera.fragment.watermark.wmSettingV2.custom.WmCustomEditActivity
    public final String Ki() {
        I i10;
        I i11;
        if (this.f15162h == null) {
            b bVarA = C3012E.f26691a.a();
            if (bVarA == null || (i11 = bVarA.f18248f) == null) {
                return null;
            }
            return i11.c();
        }
        b bVarA2 = C3012E.f26691a.a();
        if (bVarA2 == null || (i10 = bVarA2.f18248f) == null) {
            return null;
        }
        String mixId = this.f15162h;
        l.e(mixId, "mixId");
        return i10.n(mixId);
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // com.android.camera.fragment.watermark.wmSettingV2.custom.WmCustomEditActivity
    public final String Li() {
        ArrayList arrayList = new ArrayList();
        File file = new File(this.f15175s, this.f15176t);
        if (file.exists()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    e.a aVar = new e.a(w.E(w.I(q.y(new C2713k(bufferedReader)), new J2.b(0)), new c(0)));
                    while (aVar.hasNext()) {
                        arrayList.add((String) aVar.next());
                    }
                    s sVar = s.f9920a;
                    J.b(bufferedReader, null);
                } finally {
                }
            } catch (IOException e) {
                Log.d("WmCustomTextActivity", "getStoredHistoryList->BufferedReader error: " + e, new Object[0]);
            }
        }
        String json = this.f15160f.toJson(arrayList);
        l.e(json, "toJson(...)");
        return json;
    }

    @Override // com.android.camera.fragment.watermark.wmSettingV2.custom.WmCustomEditActivity
    public final String Mi(String str) {
        C3634a c3634a;
        String string = p.n0(str).toString();
        if (TextUtils.isEmpty(string)) {
            string = "";
        }
        if (p.n0(string).toString().length() == 0) {
            C3012E c3012e = C3012E.f26691a;
            b bVarA = c3012e.a();
            l.c(bVarA);
            if (!bVarA.E()) {
                if (this.f15162h == null) {
                    b bVarA2 = c3012e.a();
                    l.c(bVarA2);
                    String strC = bVarA2.f18248f.c();
                    l.c(strC);
                    if (strC.length() == 0) {
                        return string;
                    }
                    b bVarA3 = c3012e.a();
                    l.c(bVarA3);
                    b bVarA4 = c3012e.a();
                    l.c(bVarA4);
                    bVarA3.M(this, bVarA4.f18248f.c());
                } else {
                    b bVarA5 = c3012e.a();
                    l.c(bVarA5);
                    String mixId = this.f15162h;
                    l.e(mixId, "mixId");
                    if (bVarA5.f18248f.n(mixId).length() == 0) {
                        return string;
                    }
                    b bVarA6 = c3012e.a();
                    l.c(bVarA6);
                    String mixId2 = this.f15162h;
                    l.e(mixId2, "mixId");
                    b bVarA7 = c3012e.a();
                    l.c(bVarA7);
                    String mixId3 = this.f15162h;
                    l.e(mixId3, "mixId");
                    bVarA6.S(this, mixId2, bVarA7.f18248f.n(mixId3));
                }
                b4.c(this, R.string.gjz, false);
            } else if (this.f15162h == null) {
                b bVarA8 = c3012e.a();
                l.c(bVarA8);
                bVarA8.M(this, "");
            } else {
                b bVarA9 = c3012e.a();
                l.c(bVarA9);
                String mixId4 = this.f15162h;
                l.e(mixId4, "mixId");
                bVarA9.S(this, mixId4, "");
            }
        } else if (this.f15162h == null) {
            b bVarA10 = C3012E.f26691a.a();
            l.c(bVarA10);
            bVarA10.M(this, string);
        } else {
            b bVarA11 = C3012E.f26691a.a();
            l.c(bVarA11);
            String mixId5 = this.f15162h;
            l.e(mixId5, "mixId");
            bVarA11.S(this, mixId5, string);
        }
        b bVarA12 = C3012E.f26691a.a();
        if (bVarA12 != null && (c3634a = bVarA12.l().f28812c) != null) {
            a.h(string.length() > 0 ? "customize_true" : "customize_none", c3634a.a());
        }
        return string;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[GOTO]}, finally: {[GOTO, THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Incorrect finally slice size: {[GOTO] complete}, expected: {[GOTO, THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX WARN: Finally extract failed */
    @Override // com.android.camera.fragment.watermark.wmSettingV2.custom.WmCustomEditActivity
    public final void Oi(String editText) {
        BufferedReader bufferedReader;
        l.f(editText, "editText");
        if (TextUtils.isEmpty(editText)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        File file = new File(this.f15175s, this.f15176t);
        if (file.exists()) {
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
            } catch (IOException e) {
                Log.d("WmCustomTextActivity", "updateHistory->BufferedReader error: " + e, new Object[0]);
            }
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    String string = p.n0(line).toString();
                    if (string != null && string.length() > 0) {
                        arrayList.add(string);
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        J.b(bufferedReader, th2);
                        throw th3;
                    }
                }
                Log.d("WmCustomTextActivity", "updateHistory->BufferedReader error: " + e, new Object[0]);
            }
            s sVar = s.f9920a;
            J.b(bufferedReader, null);
        }
        arrayList.remove(editText);
        arrayList.add(0, editText);
        int size = arrayList.size();
        List listSubList = arrayList;
        if (size > 10) {
            listSubList = arrayList.subList(0, 10);
        }
        if (file.getParentFile() == null) {
            return;
        }
        try {
            File parentFile = file.getParentFile();
            l.c(parentFile);
            if (!parentFile.exists()) {
                File parentFile2 = file.getParentFile();
                l.c(parentFile2);
                parentFile2.mkdirs();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
            try {
                Iterator it = listSubList.iterator();
                while (it.hasNext()) {
                    bufferedWriter.write((String) it.next());
                    bufferedWriter.newLine();
                }
                s sVar2 = s.f9920a;
                J.b(bufferedWriter, null);
            } finally {
            }
        } catch (IOException e2) {
            Log.d("WmCustomTextActivity", "updateHistory->BufferedWriter error: " + e2, new Object[0]);
        }
    }
}
