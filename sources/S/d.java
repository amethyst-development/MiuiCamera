package S;

import A.C0542c0;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    public static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f8330a;

        public a(int i10) {
            this.f8330a = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f8330a == ((a) obj).f8330a;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f8330a);
        }

        public final String toString() {
            return C0542c0.k(new StringBuilder("DeviceOrientationState(orientation="), ")", this.f8330a);
        }
    }

    public static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f8331a;

        public b(int i10) {
            this.f8331a = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && this.f8331a == ((b) obj).f8331a;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f8331a);
        }

        public final String toString() {
            return C0542c0.k(new StringBuilder("FoldStateChange(state="), ")", this.f8331a);
        }
    }

    public static final class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f8332a;

        public c(int i10) {
            this.f8332a = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && this.f8332a == ((c) obj).f8332a;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f8332a);
        }

        public final String toString() {
            return C0542c0.k(new StringBuilder("HingeAngleState(angle="), ")", this.f8332a);
        }
    }
}
