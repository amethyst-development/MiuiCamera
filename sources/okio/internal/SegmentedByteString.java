package okio.internal;

import A.B2;
import Jg.i;
import K2.j;
import Mf.f;
import We.s;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.xiaomi.onetrack.api.a;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.q;
import okio.Buffer;
import okio.ByteString;
import okio.C3118SegmentedByteString;
import okio.Segment;

/* JADX INFO: renamed from: okio.internal.-SegmentedByteString, reason: invalid class name */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n\u001a7\u0010\u000f\u001a\u00020\r*\u00020\u00072\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\u000bH\u0080\bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001aD\u0010\u000f\u001a\u00020\r*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\u000bH\u0082\b¢\u0006\u0004\b\u000f\u0010\u0013\u001a$\u0010\u0015\u001a\u00020\u0014*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001c\u0010\u0018\u001a\u00020\u0017*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0014\u0010\u001a\u001a\u00020\u0001*\u00020\u0007H\u0080\b¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0014\u0010\u001c\u001a\u00020\f*\u00020\u0007H\u0080\b¢\u0006\u0004\b\u001c\u0010\u001d\u001a,\u0010\"\u001a\u00020\r*\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\"\u0010#\u001a4\u0010'\u001a\u00020&*\u00020\u00072\u0006\u0010 \u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b'\u0010(\u001a4\u0010'\u001a\u00020&*\u00020\u00072\u0006\u0010 \u001a\u00020\u00012\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b'\u0010)\u001a4\u0010,\u001a\u00020\r*\u00020\u00072\u0006\u0010 \u001a\u00020\u00012\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b,\u0010-\u001a\u001e\u0010/\u001a\u00020&*\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010.H\u0080\b¢\u0006\u0004\b/\u00100\u001a\u0014\u00101\u001a\u00020\u0001*\u00020\u0007H\u0080\b¢\u0006\u0004\b1\u0010\u001b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00062"}, d2 = {"", "", "value", "fromIndex", "toIndex", "binarySearch", "([IIII)I", "Lokio/SegmentedByteString;", "pos", "segment", "(Lokio/SegmentedByteString;I)I", "Lkotlin/Function3;", "", "LWe/s;", a.f19720a, "forEachSegment", "(Lokio/SegmentedByteString;Llf/q;)V", "beginIndex", "endIndex", "(Lokio/SegmentedByteString;IILlf/q;)V", "Lokio/ByteString;", "commonSubstring", "(Lokio/SegmentedByteString;II)Lokio/ByteString;", "", "commonInternalGet", "(Lokio/SegmentedByteString;I)B", "commonGetSize", "(Lokio/SegmentedByteString;)I", "commonToByteArray", "(Lokio/SegmentedByteString;)[B", "Lokio/Buffer;", "buffer", "offset", "byteCount", "commonWrite", "(Lokio/SegmentedByteString;Lokio/Buffer;II)V", "other", "otherOffset", "", "commonRangeEquals", "(Lokio/SegmentedByteString;ILokio/ByteString;II)Z", "(Lokio/SegmentedByteString;I[BII)Z", TypedValues.AttributesType.S_TARGET, "targetOffset", "commonCopyInto", "(Lokio/SegmentedByteString;I[BII)V", "", "commonEquals", "(Lokio/SegmentedByteString;Ljava/lang/Object;)Z", "commonHashCode", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class SegmentedByteString {
    public static final int binarySearch(int[] iArr, int i10, int i11, int i12) {
        l.f(iArr, "<this>");
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int i15 = iArr[i14];
            if (i15 < i10) {
                i11 = i14 + 1;
            } else {
                if (i15 <= i10) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return (-i11) - 1;
    }

    public static final void commonCopyInto(C3118SegmentedByteString c3118SegmentedByteString, int i10, byte[] target, int i11, int i12) {
        l.f(c3118SegmentedByteString, "<this>");
        l.f(target, "target");
        long j10 = i12;
        okio.SegmentedByteString.checkOffsetAndCount(c3118SegmentedByteString.size(), i10, j10);
        okio.SegmentedByteString.checkOffsetAndCount(target.length, i11, j10);
        int i13 = i12 + i10;
        int iSegment = segment(c3118SegmentedByteString, i10);
        while (i10 < i13) {
            int i14 = iSegment == 0 ? 0 : c3118SegmentedByteString.getDirectory()[iSegment - 1];
            int i15 = c3118SegmentedByteString.getDirectory()[iSegment] - i14;
            int i16 = c3118SegmentedByteString.getDirectory()[c3118SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i13, i15 + i14) - i10;
            int i17 = (i10 - i14) + i16;
            i.e(c3118SegmentedByteString.getSegments()[iSegment], target, i11, i17, i17 + iMin);
            i11 += iMin;
            i10 += iMin;
            iSegment++;
        }
    }

    public static final boolean commonEquals(C3118SegmentedByteString c3118SegmentedByteString, Object obj) {
        l.f(c3118SegmentedByteString, "<this>");
        if (obj == c3118SegmentedByteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == c3118SegmentedByteString.size() && c3118SegmentedByteString.rangeEquals(0, byteString, 0, c3118SegmentedByteString.size())) {
                return true;
            }
        }
        return false;
    }

    public static final int commonGetSize(C3118SegmentedByteString c3118SegmentedByteString) {
        l.f(c3118SegmentedByteString, "<this>");
        return c3118SegmentedByteString.getDirectory()[c3118SegmentedByteString.getSegments().length - 1];
    }

    public static final int commonHashCode(C3118SegmentedByteString c3118SegmentedByteString) {
        l.f(c3118SegmentedByteString, "<this>");
        int hashCode = c3118SegmentedByteString.getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int length = c3118SegmentedByteString.getSegments().length;
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i10 < length) {
            int i13 = c3118SegmentedByteString.getDirectory()[length + i10];
            int i14 = c3118SegmentedByteString.getDirectory()[i10];
            byte[] bArr = c3118SegmentedByteString.getSegments()[i10];
            int i15 = (i14 - i12) + i13;
            while (i13 < i15) {
                i11 = (i11 * 31) + bArr[i13];
                i13++;
            }
            i10++;
            i12 = i14;
        }
        c3118SegmentedByteString.setHashCode$okio(i11);
        return i11;
    }

    public static final byte commonInternalGet(C3118SegmentedByteString c3118SegmentedByteString, int i10) {
        l.f(c3118SegmentedByteString, "<this>");
        okio.SegmentedByteString.checkOffsetAndCount(c3118SegmentedByteString.getDirectory()[c3118SegmentedByteString.getSegments().length - 1], i10, 1L);
        int iSegment = segment(c3118SegmentedByteString, i10);
        return c3118SegmentedByteString.getSegments()[iSegment][(i10 - (iSegment == 0 ? 0 : c3118SegmentedByteString.getDirectory()[iSegment - 1])) + c3118SegmentedByteString.getDirectory()[c3118SegmentedByteString.getSegments().length + iSegment]];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean commonRangeEquals(C3118SegmentedByteString c3118SegmentedByteString, int i10, ByteString other, int i11, int i12) {
        l.f(c3118SegmentedByteString, "<this>");
        l.f(other, "other");
        if (i10 < 0 || i10 > c3118SegmentedByteString.size() - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iSegment = segment(c3118SegmentedByteString, i10);
        while (i10 < i13) {
            int i14 = iSegment == 0 ? 0 : c3118SegmentedByteString.getDirectory()[iSegment - 1];
            int i15 = c3118SegmentedByteString.getDirectory()[iSegment] - i14;
            int i16 = c3118SegmentedByteString.getDirectory()[c3118SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!other.rangeEquals(i11, c3118SegmentedByteString.getSegments()[iSegment], (i10 - i14) + i16, iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iSegment++;
        }
        return true;
    }

    public static final ByteString commonSubstring(C3118SegmentedByteString c3118SegmentedByteString, int i10, int i11) {
        l.f(c3118SegmentedByteString, "<this>");
        int iResolveDefaultParameter = okio.SegmentedByteString.resolveDefaultParameter(c3118SegmentedByteString, i11);
        if (i10 < 0) {
            throw new IllegalArgumentException(j.g(i10, "beginIndex=", " < 0").toString());
        }
        if (iResolveDefaultParameter > c3118SegmentedByteString.size()) {
            StringBuilder sbG = f.g(iResolveDefaultParameter, "endIndex=", " > length(");
            sbG.append(c3118SegmentedByteString.size());
            sbG.append(')');
            throw new IllegalArgumentException(sbG.toString().toString());
        }
        int i12 = iResolveDefaultParameter - i10;
        if (i12 < 0) {
            throw new IllegalArgumentException(B2.e(iResolveDefaultParameter, i10, "endIndex=", " < beginIndex=").toString());
        }
        if (i10 == 0 && iResolveDefaultParameter == c3118SegmentedByteString.size()) {
            return c3118SegmentedByteString;
        }
        if (i10 == iResolveDefaultParameter) {
            return ByteString.EMPTY;
        }
        int iSegment = segment(c3118SegmentedByteString, i10);
        int iSegment2 = segment(c3118SegmentedByteString, iResolveDefaultParameter - 1);
        byte[][] bArr = (byte[][]) i.h(iSegment, iSegment2 + 1, c3118SegmentedByteString.getSegments());
        int[] iArr = new int[bArr.length * 2];
        if (iSegment <= iSegment2) {
            int i13 = iSegment;
            int i14 = 0;
            while (true) {
                iArr[i14] = Math.min(c3118SegmentedByteString.getDirectory()[i13] - i10, i12);
                int i15 = i14 + 1;
                iArr[i14 + bArr.length] = c3118SegmentedByteString.getDirectory()[c3118SegmentedByteString.getSegments().length + i13];
                if (i13 == iSegment2) {
                    break;
                }
                i13++;
                i14 = i15;
            }
        }
        int i16 = iSegment != 0 ? c3118SegmentedByteString.getDirectory()[iSegment - 1] : 0;
        int length = bArr.length;
        iArr[length] = (i10 - i16) + iArr[length];
        return new C3118SegmentedByteString(bArr, iArr);
    }

    public static final byte[] commonToByteArray(C3118SegmentedByteString c3118SegmentedByteString) {
        l.f(c3118SegmentedByteString, "<this>");
        byte[] bArr = new byte[c3118SegmentedByteString.size()];
        int length = c3118SegmentedByteString.getSegments().length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int i13 = c3118SegmentedByteString.getDirectory()[length + i10];
            int i14 = c3118SegmentedByteString.getDirectory()[i10];
            int i15 = i14 - i11;
            i.e(c3118SegmentedByteString.getSegments()[i10], bArr, i12, i13, i13 + i15);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    public static final void commonWrite(C3118SegmentedByteString c3118SegmentedByteString, Buffer buffer, int i10, int i11) {
        l.f(c3118SegmentedByteString, "<this>");
        l.f(buffer, "buffer");
        int i12 = i10 + i11;
        int iSegment = segment(c3118SegmentedByteString, i10);
        while (i10 < i12) {
            int i13 = iSegment == 0 ? 0 : c3118SegmentedByteString.getDirectory()[iSegment - 1];
            int i14 = c3118SegmentedByteString.getDirectory()[iSegment] - i13;
            int i15 = c3118SegmentedByteString.getDirectory()[c3118SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i12, i14 + i13) - i10;
            int i16 = (i10 - i13) + i15;
            Segment segment = new Segment(c3118SegmentedByteString.getSegments()[iSegment], i16, i16 + iMin, true, false);
            Segment segment2 = buffer.head;
            if (segment2 == null) {
                segment.prev = segment;
                segment.next = segment;
                buffer.head = segment;
            } else {
                l.c(segment2);
                Segment segment3 = segment2.prev;
                l.c(segment3);
                segment3.push(segment);
            }
            i10 += iMin;
            iSegment++;
        }
        buffer.setSize$okio(buffer.size() + ((long) i11));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void forEachSegment(C3118SegmentedByteString c3118SegmentedByteString, q<? super byte[], ? super Integer, ? super Integer, s> action) {
        l.f(c3118SegmentedByteString, "<this>");
        l.f(action, "action");
        int length = c3118SegmentedByteString.getSegments().length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = c3118SegmentedByteString.getDirectory()[length + i10];
            int i13 = c3118SegmentedByteString.getDirectory()[i10];
            action.invoke(c3118SegmentedByteString.getSegments()[i10], Integer.valueOf(i12), Integer.valueOf(i13 - i11));
            i10++;
            i11 = i13;
        }
    }

    public static final int segment(C3118SegmentedByteString c3118SegmentedByteString, int i10) {
        l.f(c3118SegmentedByteString, "<this>");
        int iBinarySearch = binarySearch(c3118SegmentedByteString.getDirectory(), i10 + 1, 0, c3118SegmentedByteString.getSegments().length);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    private static final void forEachSegment(C3118SegmentedByteString c3118SegmentedByteString, int i10, int i11, q<? super byte[], ? super Integer, ? super Integer, s> qVar) {
        int iSegment = segment(c3118SegmentedByteString, i10);
        while (i10 < i11) {
            int i12 = iSegment == 0 ? 0 : c3118SegmentedByteString.getDirectory()[iSegment - 1];
            int i13 = c3118SegmentedByteString.getDirectory()[iSegment] - i12;
            int i14 = c3118SegmentedByteString.getDirectory()[c3118SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i11, i13 + i12) - i10;
            qVar.invoke(c3118SegmentedByteString.getSegments()[iSegment], Integer.valueOf((i10 - i12) + i14), Integer.valueOf(iMin));
            i10 += iMin;
            iSegment++;
        }
    }

    public static final boolean commonRangeEquals(C3118SegmentedByteString c3118SegmentedByteString, int i10, byte[] other, int i11, int i12) {
        l.f(c3118SegmentedByteString, "<this>");
        l.f(other, "other");
        if (i10 < 0 || i10 > c3118SegmentedByteString.size() - i12 || i11 < 0 || i11 > other.length - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iSegment = segment(c3118SegmentedByteString, i10);
        while (i10 < i13) {
            int i14 = iSegment == 0 ? 0 : c3118SegmentedByteString.getDirectory()[iSegment - 1];
            int i15 = c3118SegmentedByteString.getDirectory()[iSegment] - i14;
            int i16 = c3118SegmentedByteString.getDirectory()[c3118SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!okio.SegmentedByteString.arrayRangeEquals(c3118SegmentedByteString.getSegments()[iSegment], (i10 - i14) + i16, other, i11, iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iSegment++;
        }
        return true;
    }
}
