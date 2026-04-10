package bg;

import bg.AbstractC1383h;
import bg.C1382g.a;
import bg.C1384i;
import bg.InterfaceC1391p;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: bg.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1382g<FieldDescriptorType extends a<FieldDescriptorType>> {
    public static final C1382g d = new C1382g(0);
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11516c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1395t f11515a = new C1395t(16);

    /* JADX INFO: renamed from: bg.g$a */
    public interface a<T extends a<T>> extends Comparable<T> {
        AbstractC1383h.a g(InterfaceC1391p.a aVar, InterfaceC1391p interfaceC1391p);

        EnumC1400y getLiteJavaType();

        EnumC1399x getLiteType();

        int getNumber();

        boolean isPacked();

        boolean isRepeated();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C1382g() {
    }

    public static int c(EnumC1399x enumC1399x, Object obj) {
        switch (enumC1399x.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                return 8;
            case 1:
                ((Float) obj).getClass();
                return 4;
            case 2:
                return C1380e.g(((Long) obj).longValue());
            case 3:
                return C1380e.g(((Long) obj).longValue());
            case 4:
                return C1380e.c(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                return 8;
            case 6:
                ((Integer) obj).getClass();
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                return 1;
            case 8:
                try {
                    byte[] bytes = ((String) obj).getBytes("UTF-8");
                    return C1380e.f(bytes.length) + bytes.length;
                } catch (UnsupportedEncodingException e) {
                    throw new RuntimeException("UTF-8 not supported.", e);
                }
            case 9:
                return ((InterfaceC1391p) obj).getSerializedSize();
            case 10:
                if (!(obj instanceof C1386k)) {
                    return C1380e.e((InterfaceC1391p) obj);
                }
                C1386k c1386k = (C1386k) obj;
                c1386k.getClass();
                int serializedSize = c1386k.f11529a.getSerializedSize();
                return C1380e.f(serializedSize) + serializedSize;
            case 11:
                if (obj instanceof AbstractC1378c) {
                    AbstractC1378c abstractC1378c = (AbstractC1378c) obj;
                    return abstractC1378c.size() + C1380e.f(abstractC1378c.size());
                }
                byte[] bArr = (byte[]) obj;
                return C1380e.f(bArr.length) + bArr.length;
            case 12:
                return C1380e.f(((Integer) obj).intValue());
            case 13:
                return obj instanceof C1384i.a ? C1380e.c(((C1384i.a) obj).getNumber()) : C1380e.c(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                return 4;
            case 15:
                ((Long) obj).getClass();
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return C1380e.f((iIntValue >> 31) ^ (iIntValue << 1));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return C1380e.g((jLongValue >> 63) ^ (jLongValue << 1));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int d(a<?> aVar, Object obj) {
        EnumC1399x liteType = aVar.getLiteType();
        int number = aVar.getNumber();
        if (!aVar.isRepeated()) {
            int iH = C1380e.h(number);
            if (liteType == EnumC1399x.e) {
                iH *= 2;
            }
            return c(liteType, obj) + iH;
        }
        int iC = 0;
        if (aVar.isPacked()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iC += c(liteType, it.next());
            }
            return C1380e.f(iC) + C1380e.h(number) + iC;
        }
        for (Object obj2 : (List) obj) {
            int iH2 = C1380e.h(number);
            if (liteType == EnumC1399x.e) {
                iH2 *= 2;
            }
            iC += c(liteType, obj2) + iH2;
        }
        return iC;
    }

    public static boolean f(Map.Entry entry) {
        a aVar = (a) entry.getKey();
        if (aVar.getLiteJavaType() == EnumC1400y.MESSAGE) {
            if (aVar.isRepeated()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((InterfaceC1391p) it.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof InterfaceC1391p)) {
                    if (value instanceof C1386k) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((InterfaceC1391p) value).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static Object i(C1379d c1379d, EnumC1399x enumC1399x) throws IOException {
        switch (enumC1399x.ordinal()) {
            case 0:
                return Double.valueOf(Double.longBitsToDouble(c1379d.j()));
            case 1:
                return Float.valueOf(Float.intBitsToFloat(c1379d.i()));
            case 2:
                return Long.valueOf(c1379d.l());
            case 3:
                return Long.valueOf(c1379d.l());
            case 4:
                return Integer.valueOf(c1379d.k());
            case 5:
                return Long.valueOf(c1379d.j());
            case 6:
                return Integer.valueOf(c1379d.i());
            case 7:
                return Boolean.valueOf(c1379d.l() != 0);
            case 8:
                int iK = c1379d.k();
                int i10 = c1379d.b;
                int i11 = c1379d.d;
                if (iK > i10 - i11 || iK <= 0) {
                    return iK == 0 ? "" : new String(c1379d.h(iK), "UTF-8");
                }
                String str = new String(c1379d.f11505a, i11, iK, "UTF-8");
                c1379d.d += iK;
                return str;
            case 9:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 10:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 11:
                return c1379d.e();
            case 12:
                return Integer.valueOf(c1379d.k());
            case 13:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            case 14:
                return Integer.valueOf(c1379d.i());
            case 15:
                return Long.valueOf(c1379d.j());
            case 16:
                int iK2 = c1379d.k();
                return Integer.valueOf((-(iK2 & 1)) ^ (iK2 >>> 1));
            case 17:
                long jL = c1379d.l();
                return Long.valueOf((-(jL & 1)) ^ (jL >>> 1));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void k(EnumC1399x enumC1399x, Object obj) {
        obj.getClass();
        boolean z4 = true;
        boolean z7 = false;
        switch (enumC1399x.f11558a) {
            case INT:
                z7 = obj instanceof Integer;
                break;
            case LONG:
                z7 = obj instanceof Long;
                break;
            case FLOAT:
                z7 = obj instanceof Float;
                break;
            case DOUBLE:
                z7 = obj instanceof Double;
                break;
            case BOOLEAN:
                z7 = obj instanceof Boolean;
                break;
            case STRING:
                z7 = obj instanceof String;
                break;
            case BYTE_STRING:
                if (!(obj instanceof AbstractC1378c) && !(obj instanceof byte[])) {
                    z4 = false;
                }
                z7 = z4;
                break;
            case ENUM:
                if (!(obj instanceof Integer) && !(obj instanceof C1384i.a)) {
                }
                z7 = z4;
                break;
            case MESSAGE:
                if (!(obj instanceof InterfaceC1391p) && !(obj instanceof C1386k)) {
                }
                z7 = z4;
                break;
        }
        if (!z7) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    public static void l(C1380e c1380e, EnumC1399x enumC1399x, int i10, Object obj) throws IOException {
        if (enumC1399x == EnumC1399x.e) {
            c1380e.x(i10, 3);
            ((InterfaceC1391p) obj).a(c1380e);
            c1380e.x(i10, 4);
            return;
        }
        c1380e.x(i10, enumC1399x.b);
        switch (enumC1399x.ordinal()) {
            case 0:
                double dDoubleValue = ((Double) obj).doubleValue();
                c1380e.getClass();
                c1380e.u(Double.doubleToRawLongBits(dDoubleValue));
                break;
            case 1:
                float fFloatValue = ((Float) obj).floatValue();
                c1380e.getClass();
                c1380e.t(Float.floatToRawIntBits(fFloatValue));
                break;
            case 2:
                c1380e.w(((Long) obj).longValue());
                break;
            case 3:
                c1380e.w(((Long) obj).longValue());
                break;
            case 4:
                c1380e.n(((Integer) obj).intValue());
                break;
            case 5:
                c1380e.u(((Long) obj).longValue());
                break;
            case 6:
                c1380e.t(((Integer) obj).intValue());
                break;
            case 7:
                c1380e.q(((Boolean) obj).booleanValue() ? 1 : 0);
                break;
            case 8:
                c1380e.getClass();
                byte[] bytes = ((String) obj).getBytes("UTF-8");
                c1380e.v(bytes.length);
                c1380e.s(bytes);
                break;
            case 9:
                c1380e.getClass();
                ((InterfaceC1391p) obj).a(c1380e);
                break;
            case 10:
                c1380e.p((InterfaceC1391p) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC1378c)) {
                    byte[] bArr = (byte[]) obj;
                    c1380e.getClass();
                    c1380e.v(bArr.length);
                    c1380e.s(bArr);
                } else {
                    AbstractC1378c abstractC1378c = (AbstractC1378c) obj;
                    c1380e.getClass();
                    c1380e.v(abstractC1378c.size());
                    c1380e.r(abstractC1378c);
                }
                break;
            case 12:
                c1380e.v(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof C1384i.a)) {
                    c1380e.n(((Integer) obj).intValue());
                } else {
                    c1380e.n(((C1384i.a) obj).getNumber());
                }
                break;
            case 14:
                c1380e.t(((Integer) obj).intValue());
                break;
            case 15:
                c1380e.u(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                c1380e.v((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                c1380e.w((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    public final void a(AbstractC1383h.d dVar, Object obj) {
        List arrayList;
        if (!dVar.f11522c) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        k(dVar.b, obj);
        Object objE = e(dVar);
        if (objE == null) {
            arrayList = new ArrayList();
            this.f11515a.f(dVar, arrayList);
        } else {
            arrayList = (List) objE;
        }
        arrayList.add(obj);
    }

    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C1382g<FieldDescriptorType> clone() {
        C1395t c1395t;
        C1382g<FieldDescriptorType> c1382g = new C1382g<>();
        int i10 = 0;
        while (true) {
            c1395t = this.f11515a;
            if (i10 >= c1395t.b.size()) {
                break;
            }
            C1396u<K, V>.b bVar = c1395t.b.get(i10);
            c1382g.j((a) bVar.getKey(), bVar.getValue());
            i10++;
        }
        for (Map.Entry<Object, Object> entry : c1395t.d()) {
            c1382g.j((a) entry.getKey(), entry.getValue());
        }
        c1382g.f11516c = this.f11516c;
        return c1382g;
    }

    public final Object e(FieldDescriptorType fielddescriptortype) {
        Object obj = this.f11515a.get(fielddescriptortype);
        return obj instanceof C1386k ? ((C1386k) obj).a() : obj;
    }

    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object, java.util.List] */
    public final void g() {
        if (this.b) {
            return;
        }
        C1395t c1395t = this.f11515a;
        if (!c1395t.d) {
            for (int i10 = 0; i10 < c1395t.b.size(); i10++) {
                C1396u<K, V>.b bVar = c1395t.b.get(i10);
                if (((a) bVar.getKey()).isRepeated()) {
                    bVar.setValue(Collections.unmodifiableList((List) bVar.getValue()));
                }
            }
            for (Map.Entry<Object, Object> entry : c1395t.d()) {
                if (((a) entry.getKey()).isRepeated()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        if (!c1395t.d) {
            c1395t.f11544c = c1395t.f11544c.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(c1395t.f11544c);
            c1395t.d = true;
        }
        this.b = true;
    }

    public final void h(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof C1386k) {
            value = ((C1386k) value).a();
        }
        boolean zIsRepeated = key.isRepeated();
        C1395t c1395t = this.f11515a;
        if (zIsRepeated) {
            Object objE = e(key);
            if (objE == null) {
                objE = new ArrayList();
            }
            for (Object obj : (List) value) {
                List list = (List) objE;
                if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    obj = bArr2;
                }
                list.add(obj);
            }
            c1395t.f(key, objE);
            return;
        }
        if (key.getLiteJavaType() != EnumC1400y.MESSAGE) {
            if (value instanceof byte[]) {
                byte[] bArr3 = (byte[]) value;
                byte[] bArr4 = new byte[bArr3.length];
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                value = bArr4;
            }
            c1395t.f(key, value);
            return;
        }
        Object objE2 = e(key);
        if (objE2 != null) {
            c1395t.f(key, key.g(((InterfaceC1391p) objE2).toBuilder(), (InterfaceC1391p) value).build());
            return;
        }
        if (value instanceof byte[]) {
            byte[] bArr5 = (byte[]) value;
            byte[] bArr6 = new byte[bArr5.length];
            System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
            value = bArr6;
        }
        c1395t.f(key, value);
    }

    public final void j(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.isRepeated()) {
            k(fielddescriptortype.getLiteType(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                k(fielddescriptortype.getLiteType(), it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof C1386k) {
            this.f11516c = true;
        }
        this.f11515a.f(fielddescriptortype, obj);
    }

    public C1382g(int i10) {
        g();
    }
}
