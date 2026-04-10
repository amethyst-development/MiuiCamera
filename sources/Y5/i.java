package Y5;

import A.C0644w3;
import android.util.Size;
import com.android.camera.log.Log;
import e6.C2260d;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends b {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10256a;
        public final int b;

        public a(int i10, int i11) {
            this.f10256a = i10;
            this.b = i11;
        }
    }

    public static a j(int i10, int i11) {
        int i12 = 1;
        int i13 = 2;
        if (i10 == F3.f.T().A()) {
            return new a(4, i11 != 1 ? i11 != 2 ? i11 != 4 ? i11 != 5 ? 0 : 27 : 18 : 7 : 11);
        }
        int i14 = 3;
        if (i10 == F3.f.T().x()) {
            if (i11 == 1) {
                i12 = 12;
            } else if (i11 == 2) {
                i12 = 8;
            } else if (i11 == 4) {
                i12 = 19;
            } else if (i11 == 5) {
                i12 = 28;
            } else if (i11 == 6) {
                i12 = 31;
            }
            return new a(3, i12);
        }
        if (i10 == F3.f.T().j()) {
            if (i11 == 1) {
                i13 = 13;
            } else if (i11 == 2) {
                i13 = 9;
            } else if (i11 == 4) {
                i13 = 20;
            } else if (i11 == 5) {
                i13 = 29;
            }
            return new a(5, i13);
        }
        if (i10 != F3.f.T().s()) {
            if (i10 == F3.f.T().h() && C3593b.C0436b.f29857a.e.R6()) {
                return new a(2, i11 == 4 ? 22 : 4);
            }
            return null;
        }
        if (i11 == 1) {
            i14 = 14;
        } else if (i11 == 2) {
            i14 = 10;
        } else if (i11 == 4) {
            i14 = 21;
        } else if (i11 == 5) {
            i14 = 30;
        }
        return new a(6, i14);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: P */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // H3.b
    public final boolean a() {
        if (!((c) this.f3289a).d) {
            return false;
        }
        Log.d("ImageReaderHandler", "could sat handle", new Object[0]);
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: P */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0306 A[PHI: r7
      0x0306: PHI (r7v6 android.util.Size) = 
      (r7v1 android.util.Size)
      (r7v3 android.util.Size)
      (r7v3 android.util.Size)
      (r7v3 android.util.Size)
      (r7v3 android.util.Size)
      (r7v1 android.util.Size)
      (r7v1 android.util.Size)
     binds: [B:66:0x0257, B:68:0x02a9, B:70:0x02af, B:72:0x02b3, B:74:0x02ba, B:48:0x01ba, B:42:0x0155] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // H3.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final d c() {
        int[] iArr;
        int i10;
        int i11;
        Size size;
        e eVar;
        int i12;
        int i13;
        Size sizeI;
        Size sizeI2;
        C2260d c2260d;
        a aVarJ;
        int[] iArr2;
        c cVar = (c) this.f3289a;
        int[] iArr3 = cVar.f10240c;
        int i14 = 0;
        if (iArr3 == null || iArr3.length == 0) {
            Log.d("ImageReaderHandler", "could not get physical ids for sat", new Object[0]);
        }
        d dVar = new d();
        int[] iArr4 = cVar.f10240c;
        int length = iArr4.length;
        Size size2 = null;
        int i15 = 0;
        while (i15 < length) {
            int i16 = iArr4[i15];
            Log.d("ImageReaderHandler", C0644w3.i("[SAT] process physical id: ", i16), new Object[i14]);
            int i17 = i16 == F3.f.T().h() ? 1 : i14;
            int i18 = i16 == F3.f.T().x() ? 1 : i14;
            a aVarJ2 = j(i16, i14);
            Size sizeI3 = i(i16, i14);
            if (aVarJ2 == null || sizeI3 == null) {
                iArr = iArr4;
                i10 = length;
                i11 = i14;
                Log.e("ImageReaderHandler", "error happens when config sat handler, could not find index or size", new Object[i11]);
            } else {
                int i19 = i16;
                e eVarG = b.g(i16, aVarJ2.b, sizeI3.getWidth(), sizeI3.getHeight(), 35, cVar.f10241f, 0, aVarJ2.f10256a);
                int i20 = aVarJ2.b;
                dVar.a(i20, eVarG);
                StringBuilder sb2 = new StringBuilder("add spec for: ");
                sb2.append(i20);
                sb2.append(" size: ");
                Size size3 = sizeI3;
                sb2.append(size3);
                Log.d("ImageReaderHandler", sb2.toString(), new Object[0]);
                int[] iArr5 = cVar.f10249n;
                if (iArr5 == null || i17 != 0) {
                    iArr = iArr4;
                    i10 = length;
                    size = size3;
                    eVar = eVarG;
                    i12 = i19;
                    i13 = 1;
                    if (cVar.f10243h == 3 || i17 != 0) {
                        a aVarJ3 = j(i12, 2);
                        sizeI = i(i12, 2);
                        if (sizeI == null || i17 != 0) {
                            if (cVar.e) {
                                Size sizeI4 = i(i12, 4);
                                if (sizeI4 != null && (size2 == null || Hg.g.f(size2, sizeI4) < 0)) {
                                    Log.d("ImageReaderHandler", "need largest single raw", new Object[0]);
                                    size2 = sizeI4;
                                }
                            } else if (cVar.f10242g && (sizeI2 = i(i12, 4)) != null) {
                                a aVarJ4 = j(i12, 4);
                                if (aVarJ4 == null) {
                                    Log.e("ImageReaderHandler", C0644w3.i("null raw index for camera: ", i12), new Object[0]);
                                    i11 = 0;
                                } else {
                                    e eVarG2 = b.g(i12, aVarJ4.b, sizeI2.getWidth(), sizeI2.getHeight(), 32, cVar.f10241f, 0, aVarJ4.f10256a);
                                    dVar.a(aVarJ4.b, eVarG2);
                                    Log.d("ImageReaderHandler", "need multi raw: " + eVarG2.f10252a + " size: " + sizeI2, new Object[0]);
                                }
                            }
                            if (i18 == 0 || (c2260d = cVar.f10239a.f6760x) == null || !c2260d.f21609a || (aVarJ = j(i12, 6)) == null) {
                                i11 = 0;
                            } else {
                                e eVarG3 = b.g(i12, aVarJ.b, c2260d.e.getWidth(), c2260d.e.getHeight(), 35, c2260d.d, 0, aVarJ.f10256a);
                                dVar.a(aVarJ.b, eVarG3);
                                i11 = 0;
                                Log.d("ImageReaderHandler", "need binning sr: " + eVarG3.f10252a + ", size = " + c2260d.e.toString(), new Object[0]);
                            }
                        } else if (aVarJ3 == null) {
                            Log.e("ImageReaderHandler", "fake index null", new Object[0]);
                            i11 = 0;
                        } else {
                            e eVarG4 = b.g(i12, aVarJ3.b, sizeI.getWidth(), sizeI.getHeight(), 35, cVar.f10241f, 0, aVarJ3.f10256a);
                            int i21 = aVarJ3.b;
                            dVar.a(i21, eVarG4);
                            Log.d("ImageReaderHandler", "add fake spec for: " + i21 + " size: " + sizeI, new Object[0]);
                            if (sizeI.equals(size)) {
                                eVarG4.f10253c = false;
                                eVar.b = i21;
                                Log.d("ImageReaderHandler", C0644w3.i("set fake spec for alias", i21), new Object[0]);
                            }
                            if (cVar.e) {
                            }
                            if (i18 == 0) {
                                i11 = 0;
                            }
                        }
                    } else {
                        a aVarJ5 = j(i12, i13);
                        if (aVarJ5 == null) {
                            Log.e("ImageReaderHandler", "tile index null", new Object[0]);
                            i11 = 0;
                        } else {
                            e eVarG5 = b.g(i12, aVarJ5.b, size.getWidth() * 4, size.getHeight(), 35, cVar.f10241f, 0, aVarJ5.f10256a);
                            int i22 = aVarJ5.b;
                            dVar.a(i22, eVarG5);
                            Log.d("ImageReaderHandler", "add hdr spec for: " + i22 + " size: " + size, new Object[0]);
                            a aVarJ32 = j(i12, 2);
                            sizeI = i(i12, 2);
                            if (sizeI == null) {
                                if (cVar.e) {
                                }
                                if (i18 == 0) {
                                }
                            }
                        }
                    }
                } else {
                    int i23 = 0;
                    while (i23 < iArr5.length) {
                        int i24 = i19;
                        if (i24 == iArr5[i23]) {
                            a aVarJ6 = j(i24, 5);
                            if (aVarJ6 != null) {
                                iArr = iArr4;
                                i10 = length;
                                i12 = i24;
                                eVar = eVarG;
                                e eVarG6 = b.g(i24, aVarJ6.b, size3.getWidth(), size3.getHeight(), 35, cVar.f10241f, 0, aVarJ6.f10256a);
                                i13 = 1;
                                eVarG6.d = true;
                                int i25 = aVarJ6.b;
                                dVar.a(i25, eVarG6);
                                StringBuilder sb3 = new StringBuilder("add fusion spec for: ");
                                sb3.append(i25);
                                sb3.append(" size: ");
                                size = size3;
                                sb3.append(size);
                                Log.d("ImageReaderHandler", sb3.toString(), new Object[0]);
                                break;
                            }
                            iArr2 = iArr4;
                            Log.e("ImageReaderHandler", "fusion index null", new Object[0]);
                        } else {
                            iArr2 = iArr4;
                        }
                        i23++;
                        i19 = i24;
                        size3 = size3;
                        iArr4 = iArr2;
                        length = length;
                        eVarG = eVarG;
                    }
                    iArr = iArr4;
                    i10 = length;
                    size = size3;
                    eVar = eVarG;
                    i12 = i19;
                    i13 = 1;
                    if (cVar.f10243h == 3) {
                        a aVarJ322 = j(i12, 2);
                        sizeI = i(i12, 2);
                        if (sizeI == null) {
                        }
                    }
                }
            }
            i15++;
            i14 = i11;
            iArr4 = iArr;
            length = i10;
        }
        d(dVar);
        e(dVar, size2);
        return dVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: P */
    /* JADX WARN: Multi-variable type inference failed */
    public final Size i(int i10, int i11) {
        int iA = F3.f.T().A();
        P p10 = this.f3289a;
        if (i10 == iA) {
            return i11 == 2 ? ((c) p10).f10239a.f6552B : i11 == 4 ? ((c) p10).f10239a.L : ((c) p10).f10239a.f6722p;
        }
        if (i10 == F3.f.T().x()) {
            return i11 == 2 ? ((c) p10).f10239a.f6562D : i11 == 4 ? ((c) p10).f10239a.f6599M : ((c) p10).f10239a.f6727q;
        }
        if (i10 == F3.f.T().j()) {
            return i11 == 2 ? ((c) p10).f10239a.f6572F : i11 == 4 ? ((c) p10).f10239a.f6603N : ((c) p10).f10239a.f6732r;
        }
        if (i10 == F3.f.T().s()) {
            return i11 == 2 ? ((c) p10).f10239a.f6581H : i11 == 4 ? ((c) p10).f10239a.f6607O : ((c) p10).f10239a.f6737s;
        }
        if (i10 == F3.f.T().h() && C3593b.C0436b.f29857a.e.R6()) {
            return i11 == 4 ? ((c) p10).f10239a.f6611P : ((c) p10).f10239a.f6742t;
        }
        return null;
    }
}
