package pb;

import Wb.e;
import Wb.e.c.a;
import android.os.HandlerThread;
import android.os.Looper;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;
import org.apache.poi.hssf.record.BOFRecord;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends e {
    public c(String str) {
        HandlerThread handlerThread = new HandlerThread(str);
        this.f9864c = handlerThread;
        handlerThread.start();
        Looper looper = this.f9864c.getLooper();
        this.f9863a = str;
        e.c cVar = new e.c(looper);
        cVar.f9872a = false;
        cVar.b = false;
        e.b bVar = new e.b();
        bVar.f9869a = new Vector<>();
        bVar.b = 20;
        bVar.f9870c = 0;
        cVar.f9873c = bVar;
        cVar.f9874f = -1;
        e.c.a aVar = cVar.new a();
        cVar.f9877i = aVar;
        e.c.b bVar2 = new e.c.b();
        cVar.f9878j = bVar2;
        cVar.f9880l = new HashMap<>();
        cVar.f9883o = false;
        cVar.f9884p = new ArrayList<>();
        cVar.f9879k = this;
        cVar.a(aVar, null);
        cVar.a(bVar2, null);
        this.b = cVar;
    }

    public abstract int k();

    public final String l(int i10) {
        if (i10 == 512) {
            return "<discovery failure>";
        }
        if (i10 == 513) {
            return "<discovery success>";
        }
        if (i10 == 768) {
            return "<advertising failure>";
        }
        if (i10 == 769) {
            return "<advertising success>";
        }
        if (i10 == 1024) {
            return "<endpoint found>";
        }
        if (i10 == 1025) {
            return "<endpoint lost>";
        }
        if (i10 == 47806) {
            return "<start service>";
        }
        if (i10 == 57005) {
            return "<stop service>";
        }
        switch (i10) {
            case 256:
                return "<start discovery>";
            case 257:
                return "<stop discovery>";
            case 258:
                return "<start advertising>";
            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B4G4R4 /* 259 */:
                return "<stop advertising>";
            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T /* 260 */:
                return "<start connecting>";
            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R5G6B5 /* 261 */:
                return "<start disconnecting>";
            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R5G5B5 /* 262 */:
                return "<send payload>";
            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R4G4B4 /* 263 */:
                return "<accept connection>";
            case 264:
                return "<reject connection>";
            default:
                switch (i10) {
                    case 1280:
                        return "<connection failure>";
                    case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_YUYV /* 1281 */:
                        return "<connection initiated>";
                    case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_YVYU /* 1282 */:
                        return "<connection completed>";
                    case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_UYVY /* 1283 */:
                        return "<connection lost>";
                    default:
                        switch (i10) {
                            case BOFRecord.VERSION /* 1536 */:
                                return "<service bound>";
                            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_I420 /* 1537 */:
                                return "<service unbound>";
                            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_I422V /* 1538 */:
                                return "<service error>";
                            default:
                                return i10 != -2 ? i10 != -1 ? String.valueOf(i10) : "sm quit" : "sm init";
                        }
                }
        }
    }

    public abstract void m();
}
