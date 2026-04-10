package miuix.appcompat.app.floatingactivity.multiapp;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import bi.o;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import miuix.appcompat.app.AppCompatActivity;
import miuix.appcompat.app.floatingactivity.multiapp.MultiAppFloatingActivitySwitcher;
import miuix.appcompat.app.j;
import qh.f;

/* JADX INFO: loaded from: classes6.dex */
public interface b extends IInterface {

    public static abstract class a extends Binder implements b {
        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        /* JADX WARN: Not initialized variable reg: 8, insn: 0x010f: MOVE (r1 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]), block:B:62:0x010f */
        /* JADX WARN: Removed duplicated region for block: B:102:0x0180  */
        /* JADX WARN: Removed duplicated region for block: B:146:0x0131 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:157:0x0145 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:99:0x0163  */
        @Override // android.os.Binder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws Throwable {
            AppCompatActivity appCompatActivity;
            byte[] bArr;
            WeakReference<View> weakReference;
            FileInputStream fileInputStream;
            FileInputStream fileInputStream2;
            if (i10 != 1) {
                if (i10 != 1598968902) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                parcel2.writeString("miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify");
                return true;
            }
            parcel.enforceInterface("miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify");
            int i12 = parcel.readInt();
            Bundle bundle = parcel.readBundle();
            MultiAppFloatingActivitySwitcher.d dVar = (MultiAppFloatingActivitySwitcher.d) this;
            Bundle bundle2 = new Bundle();
            if (i12 != 1) {
                int i13 = 0;
                int i14 = 0;
                z = false;
                boolean z4 = false;
                if (i12 == 2) {
                    MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher = MultiAppFloatingActivitySwitcher.f24664k;
                    if (!MultiAppFloatingActivitySwitcher.h(multiAppFloatingActivitySwitcher.f24669g)) {
                        multiAppFloatingActivitySwitcher.f24669g = System.currentTimeMillis();
                        while (true) {
                            SparseArray<ArrayList<MultiAppFloatingActivitySwitcher.ActivitySpec>> sparseArray = multiAppFloatingActivitySwitcher.b;
                            if (i13 >= sparseArray.size()) {
                                break;
                            }
                            for (MultiAppFloatingActivitySwitcher.ActivitySpec activitySpec : sparseArray.valueAt(i13)) {
                                if (!activitySpec.b && (appCompatActivity = activitySpec.f24676g) != null) {
                                    appCompatActivity.runOnUiThread(new j(appCompatActivity, 1));
                                }
                            }
                            i13++;
                        }
                    }
                } else if (i12 == 3) {
                    MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher2 = MultiAppFloatingActivitySwitcher.f24664k;
                    if (!MultiAppFloatingActivitySwitcher.h(multiAppFloatingActivitySwitcher2.e)) {
                        multiAppFloatingActivitySwitcher2.e = System.currentTimeMillis();
                        int i15 = 0;
                        while (true) {
                            SparseArray<ArrayList<MultiAppFloatingActivitySwitcher.ActivitySpec>> sparseArray2 = multiAppFloatingActivitySwitcher2.b;
                            if (i15 >= sparseArray2.size()) {
                                break;
                            }
                            ArrayList<MultiAppFloatingActivitySwitcher.ActivitySpec> arrayListValueAt = sparseArray2.valueAt(i15);
                            for (int size = arrayListValueAt.size() - 1; size >= 0; size--) {
                                AppCompatActivity appCompatActivity2 = arrayListValueAt.get(size).f24676g;
                                int i16 = arrayListValueAt.get(size).f24673a;
                                int iE = multiAppFloatingActivitySwitcher2.e(arrayListValueAt.get(size).f24677h);
                                if (appCompatActivity2 != null && i16 != iE - 1) {
                                    appCompatActivity2.Ii();
                                }
                            }
                            i15++;
                        }
                    }
                    AppCompatActivity appCompatActivityU0 = dVar.u0();
                    if (appCompatActivityU0 != null) {
                        MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher3 = MultiAppFloatingActivitySwitcher.f24664k;
                        if (multiAppFloatingActivitySwitcher3.f24671i) {
                            multiAppFloatingActivitySwitcher3.f24671i = false;
                            appCompatActivityU0.getApplicationContext().unbindService(multiAppFloatingActivitySwitcher3.f24672j);
                        }
                    }
                } else if (i12 != 5) {
                    Bitmap bitmapCreateBitmap = null;
                    FileInputStream fileInputStream3 = null;
                    bitmapCreateBitmap = null;
                    bitmapCreateBitmap = null;
                    MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher4 = MultiAppFloatingActivitySwitcher.this;
                    switch (i12) {
                        case 8:
                            AppCompatActivity appCompatActivityU02 = dVar.u0();
                            if (bundle != null && appCompatActivityU02 != null) {
                                View viewHi = appCompatActivityU02.Hi();
                                HashMap map = (HashMap) bundle.getSerializable("parcelFile");
                                int i17 = bundle.getInt("parcelFileLength");
                                int i18 = bundle.getInt("key_width");
                                int i19 = bundle.getInt("key_height");
                                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) map.get("parcelFile");
                                if (parcelFileDescriptor != null) {
                                    bArr = new byte[i17];
                                    try {
                                        try {
                                            fileInputStream = new FileInputStream(parcelFileDescriptor.getFileDescriptor());
                                            try {
                                                fileInputStream.read(bArr);
                                                try {
                                                    fileInputStream.close();
                                                } catch (IOException e) {
                                                    Log.w("MemoryFileUtil", "catch close FileInputStream error", e);
                                                }
                                                try {
                                                    parcelFileDescriptor.close();
                                                } catch (IOException e2) {
                                                    Log.w("MemoryFileUtil", "catch close fd error", e2);
                                                }
                                            } catch (Exception e4) {
                                                e = e4;
                                                Log.w("MemoryFileUtil", "catch read from memory error", e);
                                                if (fileInputStream != null) {
                                                    try {
                                                        fileInputStream.close();
                                                    } catch (IOException e7) {
                                                        Log.w("MemoryFileUtil", "catch close FileInputStream error", e7);
                                                    }
                                                    try {
                                                        parcelFileDescriptor.close();
                                                    } catch (IOException e10) {
                                                        Log.w("MemoryFileUtil", "catch close fd error", e10);
                                                    }
                                                }
                                                bArr = null;
                                                break;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            fileInputStream3 = fileInputStream2;
                                            if (fileInputStream3 != null) {
                                                try {
                                                    fileInputStream3.close();
                                                } catch (IOException e11) {
                                                    Log.w("MemoryFileUtil", "catch close FileInputStream error", e11);
                                                }
                                                try {
                                                    parcelFileDescriptor.close();
                                                } catch (IOException e12) {
                                                    Log.w("MemoryFileUtil", "catch close fd error", e12);
                                                }
                                                break;
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e13) {
                                        e = e13;
                                        fileInputStream = null;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        if (fileInputStream3 != null) {
                                        }
                                        throw th;
                                    }
                                    if (bArr == null) {
                                        try {
                                            bitmapCreateBitmap = Bitmap.createBitmap(i18, i19, Bitmap.Config.ARGB_8888);
                                            bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
                                        } catch (IllegalArgumentException e14) {
                                            Log.w("MemoryFileUtil", "catch illegal argument exception", e14);
                                        } catch (OutOfMemoryError e15) {
                                            Log.w("MemoryFileUtil", "catch oom exception", e15);
                                        }
                                    } else {
                                        Log.d("MemoryFileUtil", "getSnapShot with data is null");
                                    }
                                    o oVarA = f.a(viewHi.getContext(), viewHi, bitmapCreateBitmap);
                                    multiAppFloatingActivitySwitcher4.getClass();
                                    weakReference = new WeakReference<>(oVarA);
                                    multiAppFloatingActivitySwitcher4.f24670h = weakReference;
                                    if (weakReference.get() != null) {
                                        ((ViewGroup) viewHi.getParent()).getOverlay().add(multiAppFloatingActivitySwitcher4.f24670h.get());
                                    }
                                    break;
                                } else {
                                    bArr = null;
                                    if (bArr == null) {
                                    }
                                    o oVarA2 = f.a(viewHi.getContext(), viewHi, bitmapCreateBitmap);
                                    multiAppFloatingActivitySwitcher4.getClass();
                                    weakReference = new WeakReference<>(oVarA2);
                                    multiAppFloatingActivitySwitcher4.f24670h = weakReference;
                                    if (weakReference.get() != null) {
                                    }
                                }
                            }
                            break;
                        case 9:
                            AppCompatActivity appCompatActivityU03 = dVar.u0();
                            if (appCompatActivityU03 != null && appCompatActivityU03.isFinishing()) {
                                z4 = true;
                            }
                            bundle2.putBoolean("check_finishing", z4);
                            break;
                        case 10:
                            AppCompatActivity appCompatActivityU04 = dVar.u0();
                            if (appCompatActivityU04 != null) {
                                Handler handler = multiAppFloatingActivitySwitcher4.f24666a;
                                MultiAppFloatingActivitySwitcher.c cVar = new MultiAppFloatingActivitySwitcher.c();
                                cVar.f24683a = null;
                                cVar.f24683a = new WeakReference<>(appCompatActivityU04);
                                handler.postDelayed(cVar, 160L);
                            }
                            break;
                        case 11:
                            MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher5 = MultiAppFloatingActivitySwitcher.f24664k;
                            if (!MultiAppFloatingActivitySwitcher.h(multiAppFloatingActivitySwitcher5.e)) {
                                multiAppFloatingActivitySwitcher5.e = System.currentTimeMillis();
                                while (true) {
                                    SparseArray<ArrayList<MultiAppFloatingActivitySwitcher.ActivitySpec>> sparseArray3 = multiAppFloatingActivitySwitcher5.b;
                                    if (i14 < sparseArray3.size()) {
                                        ArrayList<MultiAppFloatingActivitySwitcher.ActivitySpec> arrayListValueAt2 = sparseArray3.valueAt(i14);
                                        for (int size2 = arrayListValueAt2.size() - 1; size2 >= 0; size2--) {
                                            AppCompatActivity appCompatActivity3 = arrayListValueAt2.get(size2).f24676g;
                                            int i20 = arrayListValueAt2.get(size2).f24673a;
                                            int iE2 = multiAppFloatingActivitySwitcher5.e(arrayListValueAt2.get(size2).f24677h);
                                            if (appCompatActivity3 != null && i20 != iE2 - 1) {
                                                appCompatActivity3.Ii();
                                            }
                                        }
                                        i14++;
                                    }
                                }
                            }
                            break;
                    }
                } else {
                    MultiAppFloatingActivitySwitcher.a(MultiAppFloatingActivitySwitcher.f24664k);
                }
            } else {
                MultiAppFloatingActivitySwitcher.a(MultiAppFloatingActivitySwitcher.f24664k);
            }
            parcel2.writeBundle(bundle2);
            parcel2.writeNoException();
            return true;
        }
    }
}
