package jj;

import A.C0594m2;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Date;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes7.dex */
public interface f {

    public static abstract class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f23120a;

        public a(Object obj) {
            this.f23120a = obj;
        }

        @Override // jj.f
        public final void a(ArrayList arrayList) {
            arrayList.add(this.f23120a);
        }
    }

    public static class b extends a {
        public final fj.d b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f23121c;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(fj.d dVar, Object obj) {
            if (obj != null && obj.getClass().isArray()) {
                throw new fj.c("Illegal value: found array, but simple object required");
            }
            Class<?> cls = dVar.b;
            if (cls == Date.class) {
                if (obj instanceof Date) {
                    obj = Long.valueOf(((Date) obj).getTime());
                } else if (!(obj instanceof Long)) {
                    throw new fj.c(C0594m2.e(obj, "Illegal date value: expected java.util.Date or Long for value "));
                }
            } else if (cls == Boolean.TYPE || cls == Boolean.class) {
                if (obj instanceof Boolean) {
                    obj = Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
                } else if (obj instanceof Number) {
                    int iIntValue = ((Number) obj).intValue();
                    if (iIntValue != 0 && iIntValue != 1) {
                        throw new fj.c(C0594m2.e(obj, "Illegal boolean value: numbers must be 0 or 1, but was "));
                    }
                } else if (obj instanceof String) {
                    String str = (String) obj;
                    if ("TRUE".equalsIgnoreCase(str)) {
                        obj = 1;
                    } else {
                        if (!"FALSE".equalsIgnoreCase(str)) {
                            throw new fj.c(C0594m2.e(obj, "Illegal boolean value: Strings must be \"TRUE\" or \"FALSE\" (case insensitive), but was "));
                        }
                        obj = 0;
                    }
                }
            }
            super(obj);
            this.b = dVar;
            this.f23121c = "=?";
        }

        @Override // jj.f
        public final void b(StringBuilder sb2) {
            int i10 = ij.d.f22817a;
            sb2.append(ExifInterface.GPS_DIRECTION_TRUE);
            sb2.append(NameUtil.PERIOD);
            sb2.append('\"');
            sb2.append(this.b.e);
            sb2.append('\"');
            sb2.append(this.f23121c);
        }
    }

    void a(ArrayList arrayList);

    void b(StringBuilder sb2);
}
