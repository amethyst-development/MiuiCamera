package org.jcodec.containers.mp4.boxes;

import oj.f;

/* JADX INFO: loaded from: classes7.dex */
public class UdtaBox extends NodeBox {
    private static final String FOURCC = "udta";

    public class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f27318a;

        public a(f fVar) {
            this.f27318a = fVar;
        }

        @Override // oj.f
        public final Box a(b bVar) {
            boolean zEquals = bVar.f27322a.equals(MetaBox.fourcc());
            f fVar = this.f27318a;
            if (!zEquals) {
                return fVar.a(bVar);
            }
            UdtaMetaBox udtaMetaBox = new UdtaMetaBox(bVar);
            udtaMetaBox.setFactory(fVar);
            return udtaMetaBox;
        }
    }

    public UdtaBox(b bVar) {
        super(bVar);
    }

    public static UdtaBox createUdtaBox() {
        return new UdtaBox(b.a(0L, fourcc()));
    }

    public static String fourcc() {
        return FOURCC;
    }

    public MetaBox meta() {
        return (MetaBox) NodeBox.findFirst(this, MetaBox.class, MetaBox.fourcc());
    }

    @Override // org.jcodec.containers.mp4.boxes.NodeBox
    public void setFactory(f fVar) {
        this.factory = new a(fVar);
    }
}
