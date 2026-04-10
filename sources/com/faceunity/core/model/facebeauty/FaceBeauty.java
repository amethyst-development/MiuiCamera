package com.faceunity.core.model.facebeauty;

import com.faceunity.core.controller.BaseSingleController;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUFeaturesData;
import com.faceunity.core.model.BaseSingleModel;
import com.faceunity.core.support.FURenderBridge;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000M\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0003\b¤\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\u001d\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\fJ\u001d\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\fJ\u001d\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\fJ\u001d\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0015\u001a\u00020\u0012H\u0010¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\u00020\u00168\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\"R\u0016\u0010$\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u001fR\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010(\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\"R\u0016\u0010)\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u001fR\u0016\u0010*\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u001fR\u0016\u0010+\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010\u001fR\u0016\u0010,\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\u001fR\u0016\u0010-\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010\u001fR\u0016\u0010.\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010\u001fR\u0016\u0010/\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010\u001fR\u0016\u00100\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010\u001fR\u0016\u00101\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010'R\u0016\u00102\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010\u001fR\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010\u001fR\u0016\u00104\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010\u001fR\u0016\u00105\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010\u001fR\u0016\u00106\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010\u001fR\u0016\u00107\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010\u001fR\u0016\u00108\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010\u001dR\u0016\u00109\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010\u001fR\u0016\u0010:\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010\u001fR\u0016\u0010;\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010\u001dR\u0016\u0010<\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010\u001fR\u0016\u0010=\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010\u001fR\u0016\u0010>\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010\u001fR\u0016\u0010?\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010\u001dR\u0016\u0010@\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010\u001fR\u0016\u0010A\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010\u001fR\u0016\u0010B\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010\u001dR\u0016\u0010C\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010\u001fR\u0016\u0010D\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010\u001dR\u0016\u0010E\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010\u001fR\u0016\u0010F\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010\u001dR\u0016\u0010G\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010\u001fR\u0016\u0010H\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010\u001fR\u0016\u0010I\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010\u001fR\u0016\u0010J\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010\u001fR\u0016\u0010K\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010\u001fR\u0016\u0010L\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010\u001fR\u0016\u0010M\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010\u001fR\u0016\u0010N\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010O\u001a\u0004\bP\u0010QR$\u0010V\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010[\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010`\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020 8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R$\u0010c\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020 8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\ba\u0010]\"\u0004\bb\u0010_R$\u0010f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bd\u0010X\"\u0004\be\u0010ZR$\u0010k\u001a\u00020%2\u0006\u0010\u0007\u001a\u00020%8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR$\u0010n\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020 8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bl\u0010]\"\u0004\bm\u0010_R$\u0010q\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bo\u0010X\"\u0004\bp\u0010ZR$\u0010t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\br\u0010X\"\u0004\bs\u0010ZR$\u0010w\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bu\u0010X\"\u0004\bv\u0010ZR$\u0010z\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bx\u0010X\"\u0004\by\u0010ZR$\u0010}\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b{\u0010X\"\u0004\b|\u0010ZR%\u0010\u0080\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b~\u0010X\"\u0004\b\u007f\u0010ZR'\u0010\u0083\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0081\u0001\u0010X\"\u0005\b\u0082\u0001\u0010ZR'\u0010\u0086\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0084\u0001\u0010X\"\u0005\b\u0085\u0001\u0010ZR'\u0010\u0089\u0001\u001a\u00020%2\u0006\u0010\u0007\u001a\u00020%8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0087\u0001\u0010h\"\u0005\b\u0088\u0001\u0010jR'\u0010\u008c\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008a\u0001\u0010X\"\u0005\b\u008b\u0001\u0010ZR'\u0010\u008f\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008d\u0001\u0010X\"\u0005\b\u008e\u0001\u0010ZR'\u0010\u0092\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0090\u0001\u0010X\"\u0005\b\u0091\u0001\u0010ZR'\u0010\u0095\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0093\u0001\u0010X\"\u0005\b\u0094\u0001\u0010ZR'\u0010\u0098\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0096\u0001\u0010X\"\u0005\b\u0097\u0001\u0010ZR&\u0010\u009a\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\r\u001a\u0005\b\u0099\u0001\u0010X\"\u0004\b\u000b\u0010ZR'\u0010\u009d\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u009b\u0001\u0010X\"\u0005\b\u009c\u0001\u0010ZR&\u0010\u009f\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\r\u001a\u0005\b\u009e\u0001\u0010X\"\u0004\b\r\u0010ZR'\u0010¢\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b \u0001\u0010X\"\u0005\b¡\u0001\u0010ZR'\u0010¥\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b£\u0001\u0010X\"\u0005\b¤\u0001\u0010ZR&\u0010§\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\r\u001a\u0005\b¦\u0001\u0010X\"\u0004\b\u000e\u0010ZR'\u0010ª\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¨\u0001\u0010X\"\u0005\b©\u0001\u0010ZR&\u0010¬\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\r\u001a\u0005\b«\u0001\u0010X\"\u0004\b\u000f\u0010ZR&\u0010®\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\r\u001a\u0005\b\u00ad\u0001\u0010X\"\u0004\b\u0010\u0010ZR&\u0010°\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\r\u001a\u0005\b¯\u0001\u0010X\"\u0004\b\u0011\u0010ZR'\u0010³\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b±\u0001\u0010X\"\u0005\b²\u0001\u0010ZR'\u0010¶\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b´\u0001\u0010X\"\u0005\bµ\u0001\u0010ZR'\u0010¹\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b·\u0001\u0010X\"\u0005\b¸\u0001\u0010ZR'\u0010¼\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bº\u0001\u0010X\"\u0005\b»\u0001\u0010ZR'\u0010¿\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b½\u0001\u0010X\"\u0005\b¾\u0001\u0010ZR'\u0010Â\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÀ\u0001\u0010X\"\u0005\bÁ\u0001\u0010ZR'\u0010Å\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÃ\u0001\u0010X\"\u0005\bÄ\u0001\u0010ZR'\u0010È\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÆ\u0001\u0010X\"\u0005\bÇ\u0001\u0010Z¨\u0006É\u0001"}, d2 = {"Lcom/faceunity/core/model/facebeauty/FaceBeauty;", "Lcom/faceunity/core/model/BaseSingleModel;", "Lcom/faceunity/core/entity/FUBundleData;", "controlBundle", "<init>", "(Lcom/faceunity/core/entity/FUBundleData;)V", "", "value", "Lcom/faceunity/core/model/facebeauty/FaceBeautyVersionEnum;", "versionEnum", "LWe/s;", "setCheekNarrowIntensity", "(DLcom/faceunity/core/model/facebeauty/FaceBeautyVersionEnum;)V", "setCheekSmallIntensity", "setEyeEnlargingIntensity", "setForHeadIntensity", "setNoseIntensity", "setMouthIntensity", "Lcom/faceunity/core/entity/FUFeaturesData;", "buildFUFeaturesData$lib_core_release", "()Lcom/faceunity/core/entity/FUFeaturesData;", "buildFUFeaturesData", "Lcom/faceunity/core/controller/BaseSingleController;", "mModelController", "Lcom/faceunity/core/controller/BaseSingleController;", "getMModelController$lib_core_release", "()Lcom/faceunity/core/controller/BaseSingleController;", "", "mFilterName", "Ljava/lang/String;", "mFilterIntensity", "D", "", "mEnableHeavyBlur", "Z", "mEnableSkinDetect", "mNonSkinBlurIntensity", "", "mBlurType", "I", "mEnableBlurUseMask", "mBlurIntensity", "mColorIntensity", "mRedIntensity", "mSharpenIntensity", "mEyeBrightIntensity", "mToothIntensity", "mRemovePouchIntensity", "mRemoveLawPatternIntensity", "mFaceShape", "mFaceShapeIntensity", "mCheekThinningIntensity", "mCheekVIntensity", "mCheekLongIntensity", "mCheekCircleIntensity", "mCheekNarrowIntensity", "mCheekNarrowIntensityKey", "mCheekShortIntensity", "mCheekSmallIntensity", "mCheekSmallIntensityKey", "mCheekBonesIntensity", "mLowerJawIntensity", "mEyeEnlargingIntensity", "mEyeEnlargingIntensityKey", "mChinIntensity", "mForHeadIntensity", "mForHeadIntensityKey", "mNoseIntensity", "mNoseIntensityKey", "mMouthIntensity", "mMouthIntensityKey", "mCanthusIntensity", "mEyeSpaceIntensity", "mEyeRotateIntensity", "mLongNoseIntensity", "mPhiltrumIntensity", "mSmileIntensity", "mEyeCircleIntensity", "mChangeFramesIntensity", "Lcom/faceunity/core/entity/FUBundleData;", "getControlBundle", "()Lcom/faceunity/core/entity/FUBundleData;", "getFilterName", "()Ljava/lang/String;", "setFilterName", "(Ljava/lang/String;)V", "filterName", "getFilterIntensity", "()D", "setFilterIntensity", "(D)V", "filterIntensity", "getEnableHeavyBlur", "()Z", "setEnableHeavyBlur", "(Z)V", "enableHeavyBlur", "getEnableSkinDetect", "setEnableSkinDetect", "enableSkinDetect", "getNonSkinBlurIntensity", "setNonSkinBlurIntensity", "nonSkinBlurIntensity", "getBlurType", "()I", "setBlurType", "(I)V", "blurType", "getEnableBlurUseMask", "setEnableBlurUseMask", "enableBlurUseMask", "getBlurIntensity", "setBlurIntensity", "blurIntensity", "getColorIntensity", "setColorIntensity", "colorIntensity", "getRedIntensity", "setRedIntensity", "redIntensity", "getSharpenIntensity", "setSharpenIntensity", "sharpenIntensity", "getEyeBrightIntensity", "setEyeBrightIntensity", "eyeBrightIntensity", "getToothIntensity", "setToothIntensity", "toothIntensity", "getRemovePouchIntensity", "setRemovePouchIntensity", "removePouchIntensity", "getRemoveLawPatternIntensity", "setRemoveLawPatternIntensity", "removeLawPatternIntensity", "getFaceShape", "setFaceShape", "faceShape", "getFaceShapeIntensity", "setFaceShapeIntensity", "faceShapeIntensity", "getCheekThinningIntensity", "setCheekThinningIntensity", "cheekThinningIntensity", "getCheekVIntensity", "setCheekVIntensity", "cheekVIntensity", "getCheekLongIntensity", "setCheekLongIntensity", "cheekLongIntensity", "getCheekCircleIntensity", "setCheekCircleIntensity", "cheekCircleIntensity", "getCheekNarrowIntensity", "cheekNarrowIntensity", "getCheekShortIntensity", "setCheekShortIntensity", "cheekShortIntensity", "getCheekSmallIntensity", "cheekSmallIntensity", "getCheekBonesIntensity", "setCheekBonesIntensity", "cheekBonesIntensity", "getLowerJawIntensity", "setLowerJawIntensity", "lowerJawIntensity", "getEyeEnlargingIntensity", "eyeEnlargingIntensity", "getChinIntensity", "setChinIntensity", "chinIntensity", "getForHeadIntensity", "forHeadIntensity", "getNoseIntensity", "noseIntensity", "getMouthIntensity", "mouthIntensity", "getCanthusIntensity", "setCanthusIntensity", "canthusIntensity", "getEyeSpaceIntensity", "setEyeSpaceIntensity", "eyeSpaceIntensity", "getEyeRotateIntensity", "setEyeRotateIntensity", "eyeRotateIntensity", "getLongNoseIntensity", "setLongNoseIntensity", "longNoseIntensity", "getPhiltrumIntensity", "setPhiltrumIntensity", "philtrumIntensity", "getSmileIntensity", "setSmileIntensity", "smileIntensity", "getEyeCircleIntensity", "setEyeCircleIntensity", "eyeCircleIntensity", "getChangeFramesIntensity", "setChangeFramesIntensity", "changeFramesIntensity", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FaceBeauty extends BaseSingleModel {
    private final FUBundleData controlBundle;
    private double mBlurIntensity;
    private int mBlurType;
    private double mCanthusIntensity;
    private double mChangeFramesIntensity;
    private double mCheekBonesIntensity;
    private double mCheekCircleIntensity;
    private double mCheekLongIntensity;
    private double mCheekNarrowIntensity;
    private String mCheekNarrowIntensityKey;
    private double mCheekShortIntensity;
    private double mCheekSmallIntensity;
    private String mCheekSmallIntensityKey;
    private double mCheekThinningIntensity;
    private double mCheekVIntensity;
    private double mChinIntensity;
    private double mColorIntensity;
    private boolean mEnableBlurUseMask;
    private boolean mEnableHeavyBlur;
    private boolean mEnableSkinDetect;
    private double mEyeBrightIntensity;
    private double mEyeCircleIntensity;
    private double mEyeEnlargingIntensity;
    private String mEyeEnlargingIntensityKey;
    private double mEyeRotateIntensity;
    private double mEyeSpaceIntensity;
    private int mFaceShape;
    private double mFaceShapeIntensity;
    private double mFilterIntensity;
    private String mFilterName;
    private double mForHeadIntensity;
    private String mForHeadIntensityKey;
    private double mLongNoseIntensity;
    private double mLowerJawIntensity;
    private final BaseSingleController mModelController;
    private double mMouthIntensity;
    private String mMouthIntensityKey;
    private double mNonSkinBlurIntensity;
    private double mNoseIntensity;
    private String mNoseIntensityKey;
    private double mPhiltrumIntensity;
    private double mRedIntensity;
    private double mRemoveLawPatternIntensity;
    private double mRemovePouchIntensity;
    private double mSharpenIntensity;
    private double mSmileIntensity;
    private double mToothIntensity;

    public FaceBeauty(FUBundleData controlBundle) {
        l.f(controlBundle, "controlBundle");
        this.controlBundle = controlBundle;
        this.mModelController = FURenderBridge.INSTANCE.getInstance$lib_core_release().getMFaceBeautyController$lib_core_release();
        this.mFilterName = "origin";
        this.mBlurType = 2;
        this.mFaceShape = 4;
        FaceBeautyParam faceBeautyParam = FaceBeautyParam.INSTANCE;
        HashMap<FaceBeautyVersionEnum, String> cheekNarrowMap$lib_core_release = faceBeautyParam.getCheekNarrowMap$lib_core_release();
        FaceBeautyVersionEnum faceBeautyVersionEnum = FaceBeautyVersionEnum.VERSION_2;
        String str = cheekNarrowMap$lib_core_release.get(faceBeautyVersionEnum);
        l.c(str);
        this.mCheekNarrowIntensityKey = str;
        String str2 = faceBeautyParam.getCheekSmallMap$lib_core_release().get(faceBeautyVersionEnum);
        l.c(str2);
        this.mCheekSmallIntensityKey = str2;
        String str3 = faceBeautyParam.getEyeEnlargingMap$lib_core_release().get(faceBeautyVersionEnum);
        l.c(str3);
        this.mEyeEnlargingIntensityKey = str3;
        String str4 = faceBeautyParam.getForeheadMap$lib_core_release().get(faceBeautyVersionEnum);
        l.c(str4);
        this.mForHeadIntensityKey = str4;
        String str5 = faceBeautyParam.getNoseMap$lib_core_release().get(faceBeautyVersionEnum);
        l.c(str5);
        this.mNoseIntensityKey = str5;
        String str6 = faceBeautyParam.getMouthMap$lib_core_release().get(faceBeautyVersionEnum);
        l.c(str6);
        this.mMouthIntensityKey = str6;
        this.mEyeSpaceIntensity = 0.5d;
        this.mEyeRotateIntensity = 0.5d;
        this.mLongNoseIntensity = 0.5d;
        this.mPhiltrumIntensity = 0.5d;
    }

    @Override // com.faceunity.core.model.BaseSingleModel
    public FUFeaturesData buildFUFeaturesData$lib_core_release() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(FaceBeautyParam.FILTER_NAME, this.mFilterName);
        linkedHashMap.put("filter_level", Double.valueOf(this.mFilterIntensity));
        linkedHashMap.put(FaceBeautyParam.BLUR_INTENSITY, Double.valueOf(this.mBlurIntensity));
        linkedHashMap.put(FaceBeautyParam.HEAVY_BLUR, Double.valueOf(this.mEnableHeavyBlur ? 1.0d : 0.0d));
        linkedHashMap.put(FaceBeautyParam.SKIN_DETECT, Double.valueOf(this.mEnableSkinDetect ? 1.0d : 0.0d));
        linkedHashMap.put(FaceBeautyParam.NON_SKIN_BLUR_SCALE, Double.valueOf(this.mNonSkinBlurIntensity));
        linkedHashMap.put(FaceBeautyParam.BLUR_TYPE, Integer.valueOf(this.mBlurType));
        linkedHashMap.put(FaceBeautyParam.BLUR_USE_MASK, Double.valueOf(this.mEnableBlurUseMask ? 1.0d : 0.0d));
        linkedHashMap.put(FaceBeautyParam.COLOR_INTENSITY, Double.valueOf(this.mColorIntensity));
        linkedHashMap.put(FaceBeautyParam.RED_INTENSITY, Double.valueOf(this.mRedIntensity));
        linkedHashMap.put(FaceBeautyParam.SHARPEN_INTENSITY, Double.valueOf(this.mSharpenIntensity));
        linkedHashMap.put(FaceBeautyParam.EYE_BRIGHT_INTENSITY, Double.valueOf(this.mEyeBrightIntensity));
        linkedHashMap.put(FaceBeautyParam.TOOTH_WHITEN_INTENSITY, Double.valueOf(this.mToothIntensity));
        linkedHashMap.put(FaceBeautyParam.REMOVE_POUCH_INTENSITY, Double.valueOf(this.mRemovePouchIntensity));
        linkedHashMap.put(FaceBeautyParam.REMOVE_NASOLABIAL_FOLDS_INTENSITY, Double.valueOf(this.mRemoveLawPatternIntensity));
        linkedHashMap.put(FaceBeautyParam.FACE_SHAPE, Integer.valueOf(this.mFaceShape));
        linkedHashMap.put(FaceBeautyParam.FACE_SHAPE_INTENSITY, Double.valueOf(this.mFaceShapeIntensity));
        linkedHashMap.put(FaceBeautyParam.CHEEK_THINNING_INTENSITY, Double.valueOf(this.mCheekThinningIntensity));
        linkedHashMap.put(FaceBeautyParam.CHEEK_V_INTENSITY, Double.valueOf(this.mCheekVIntensity));
        linkedHashMap.put(FaceBeautyParam.CHEEK_LONG_INTENSITY, Double.valueOf(this.mCheekLongIntensity));
        linkedHashMap.put(FaceBeautyParam.CHEEK_CIRCLE_INTENSITY, Double.valueOf(this.mCheekCircleIntensity));
        linkedHashMap.put(this.mCheekNarrowIntensityKey, Double.valueOf(this.mCheekNarrowIntensity));
        linkedHashMap.put(FaceBeautyParam.CHEEK_SHORT_INTENSITY, Double.valueOf(this.mCheekShortIntensity));
        linkedHashMap.put(this.mCheekSmallIntensityKey, Double.valueOf(this.mCheekSmallIntensity));
        linkedHashMap.put(FaceBeautyParam.INTENSITY_CHEEKBONES_INTENSITY, Double.valueOf(this.mCheekBonesIntensity));
        linkedHashMap.put(FaceBeautyParam.INTENSITY_LOW_JAW_INTENSITY, Double.valueOf(this.mLowerJawIntensity));
        linkedHashMap.put(this.mEyeEnlargingIntensityKey, Double.valueOf(this.mEyeEnlargingIntensity));
        linkedHashMap.put(FaceBeautyParam.CHIN_INTENSITY, Double.valueOf(this.mChinIntensity));
        linkedHashMap.put(this.mForHeadIntensityKey, Double.valueOf(this.mForHeadIntensity));
        linkedHashMap.put(this.mNoseIntensityKey, Double.valueOf(this.mNoseIntensity));
        linkedHashMap.put(this.mMouthIntensityKey, Double.valueOf(this.mMouthIntensity));
        linkedHashMap.put(FaceBeautyParam.CANTHUS_INTENSITY, Double.valueOf(this.mCanthusIntensity));
        linkedHashMap.put(FaceBeautyParam.EYE_SPACE_INTENSITY, Double.valueOf(this.mEyeSpaceIntensity));
        linkedHashMap.put(FaceBeautyParam.EYE_ROTATE_INTENSITY, Double.valueOf(this.mEyeRotateIntensity));
        linkedHashMap.put(FaceBeautyParam.LONG_NOSE_INTENSITY, Double.valueOf(this.mLongNoseIntensity));
        linkedHashMap.put(FaceBeautyParam.PHILTRUM_INTENSITY, Double.valueOf(this.mPhiltrumIntensity));
        linkedHashMap.put(FaceBeautyParam.SMILE_INTENSITY, Double.valueOf(this.mEyeCircleIntensity));
        linkedHashMap.put(FaceBeautyParam.EYE_CIRCLE_INTENSITY, Double.valueOf(getMEyeCircleIntensity()));
        linkedHashMap.put(FaceBeautyParam.CHANGE_FRAMES, Double.valueOf(getMChangeFramesIntensity()));
        linkedHashMap.put(FaceBeautyParam.EYE_ENLARGING_INTENSITY, Double.valueOf(this.mEyeEnlargingIntensity));
        setHasLoaded$lib_core_release(true);
        return new FUFeaturesData(getMModelId(), this.controlBundle, linkedHashMap, null, null, getMIsEnable$lib_core_release(), 24, null);
    }

    /* JADX INFO: renamed from: getBlurIntensity, reason: from getter */
    public final double getMBlurIntensity() {
        return this.mBlurIntensity;
    }

    /* JADX INFO: renamed from: getBlurType, reason: from getter */
    public final int getMBlurType() {
        return this.mBlurType;
    }

    /* JADX INFO: renamed from: getCanthusIntensity, reason: from getter */
    public final double getMCanthusIntensity() {
        return this.mCanthusIntensity;
    }

    /* JADX INFO: renamed from: getChangeFramesIntensity, reason: from getter */
    public final double getMChangeFramesIntensity() {
        return this.mChangeFramesIntensity;
    }

    /* JADX INFO: renamed from: getCheekBonesIntensity, reason: from getter */
    public final double getMCheekBonesIntensity() {
        return this.mCheekBonesIntensity;
    }

    /* JADX INFO: renamed from: getCheekCircleIntensity, reason: from getter */
    public final double getMCheekCircleIntensity() {
        return this.mCheekCircleIntensity;
    }

    /* JADX INFO: renamed from: getCheekLongIntensity, reason: from getter */
    public final double getMCheekLongIntensity() {
        return this.mCheekLongIntensity;
    }

    /* JADX INFO: renamed from: getCheekNarrowIntensity, reason: from getter */
    public final double getMCheekNarrowIntensity() {
        return this.mCheekNarrowIntensity;
    }

    /* JADX INFO: renamed from: getCheekShortIntensity, reason: from getter */
    public final double getMCheekShortIntensity() {
        return this.mCheekShortIntensity;
    }

    /* JADX INFO: renamed from: getCheekSmallIntensity, reason: from getter */
    public final double getMCheekSmallIntensity() {
        return this.mCheekSmallIntensity;
    }

    /* JADX INFO: renamed from: getCheekThinningIntensity, reason: from getter */
    public final double getMCheekThinningIntensity() {
        return this.mCheekThinningIntensity;
    }

    /* JADX INFO: renamed from: getCheekVIntensity, reason: from getter */
    public final double getMCheekVIntensity() {
        return this.mCheekVIntensity;
    }

    /* JADX INFO: renamed from: getChinIntensity, reason: from getter */
    public final double getMChinIntensity() {
        return this.mChinIntensity;
    }

    /* JADX INFO: renamed from: getColorIntensity, reason: from getter */
    public final double getMColorIntensity() {
        return this.mColorIntensity;
    }

    public final FUBundleData getControlBundle() {
        return this.controlBundle;
    }

    /* JADX INFO: renamed from: getEnableBlurUseMask, reason: from getter */
    public final boolean getMEnableBlurUseMask() {
        return this.mEnableBlurUseMask;
    }

    /* JADX INFO: renamed from: getEnableHeavyBlur, reason: from getter */
    public final boolean getMEnableHeavyBlur() {
        return this.mEnableHeavyBlur;
    }

    /* JADX INFO: renamed from: getEnableSkinDetect, reason: from getter */
    public final boolean getMEnableSkinDetect() {
        return this.mEnableSkinDetect;
    }

    /* JADX INFO: renamed from: getEyeBrightIntensity, reason: from getter */
    public final double getMEyeBrightIntensity() {
        return this.mEyeBrightIntensity;
    }

    /* JADX INFO: renamed from: getEyeCircleIntensity, reason: from getter */
    public final double getMEyeCircleIntensity() {
        return this.mEyeCircleIntensity;
    }

    /* JADX INFO: renamed from: getEyeEnlargingIntensity, reason: from getter */
    public final double getMEyeEnlargingIntensity() {
        return this.mEyeEnlargingIntensity;
    }

    /* JADX INFO: renamed from: getEyeRotateIntensity, reason: from getter */
    public final double getMEyeRotateIntensity() {
        return this.mEyeRotateIntensity;
    }

    /* JADX INFO: renamed from: getEyeSpaceIntensity, reason: from getter */
    public final double getMEyeSpaceIntensity() {
        return this.mEyeSpaceIntensity;
    }

    /* JADX INFO: renamed from: getFaceShape, reason: from getter */
    public final int getMFaceShape() {
        return this.mFaceShape;
    }

    /* JADX INFO: renamed from: getFaceShapeIntensity, reason: from getter */
    public final double getMFaceShapeIntensity() {
        return this.mFaceShapeIntensity;
    }

    /* JADX INFO: renamed from: getFilterIntensity, reason: from getter */
    public final double getMFilterIntensity() {
        return this.mFilterIntensity;
    }

    /* JADX INFO: renamed from: getFilterName, reason: from getter */
    public final String getMFilterName() {
        return this.mFilterName;
    }

    /* JADX INFO: renamed from: getForHeadIntensity, reason: from getter */
    public final double getMForHeadIntensity() {
        return this.mForHeadIntensity;
    }

    /* JADX INFO: renamed from: getLongNoseIntensity, reason: from getter */
    public final double getMLongNoseIntensity() {
        return this.mLongNoseIntensity;
    }

    /* JADX INFO: renamed from: getLowerJawIntensity, reason: from getter */
    public final double getMLowerJawIntensity() {
        return this.mLowerJawIntensity;
    }

    @Override // com.faceunity.core.model.BaseSingleModel
    /* JADX INFO: renamed from: getMModelController$lib_core_release, reason: from getter */
    public BaseSingleController getMModelController() {
        return this.mModelController;
    }

    /* JADX INFO: renamed from: getMouthIntensity, reason: from getter */
    public final double getMMouthIntensity() {
        return this.mMouthIntensity;
    }

    /* JADX INFO: renamed from: getNonSkinBlurIntensity, reason: from getter */
    public final double getMNonSkinBlurIntensity() {
        return this.mNonSkinBlurIntensity;
    }

    /* JADX INFO: renamed from: getNoseIntensity, reason: from getter */
    public final double getMNoseIntensity() {
        return this.mNoseIntensity;
    }

    /* JADX INFO: renamed from: getPhiltrumIntensity, reason: from getter */
    public final double getMPhiltrumIntensity() {
        return this.mPhiltrumIntensity;
    }

    /* JADX INFO: renamed from: getRedIntensity, reason: from getter */
    public final double getMRedIntensity() {
        return this.mRedIntensity;
    }

    /* JADX INFO: renamed from: getRemoveLawPatternIntensity, reason: from getter */
    public final double getMRemoveLawPatternIntensity() {
        return this.mRemoveLawPatternIntensity;
    }

    /* JADX INFO: renamed from: getRemovePouchIntensity, reason: from getter */
    public final double getMRemovePouchIntensity() {
        return this.mRemovePouchIntensity;
    }

    /* JADX INFO: renamed from: getSharpenIntensity, reason: from getter */
    public final double getMSharpenIntensity() {
        return this.mSharpenIntensity;
    }

    /* JADX INFO: renamed from: getSmileIntensity, reason: from getter */
    public final double getMSmileIntensity() {
        return this.mSmileIntensity;
    }

    /* JADX INFO: renamed from: getToothIntensity, reason: from getter */
    public final double getMToothIntensity() {
        return this.mToothIntensity;
    }

    public final void setBlurIntensity(double d) {
        this.mBlurIntensity = d;
        setItemParam(FaceBeautyParam.BLUR_INTENSITY, Double.valueOf(d));
    }

    public final void setBlurType(int i10) {
        this.mBlurType = i10;
        setItemParam(FaceBeautyParam.BLUR_TYPE, Integer.valueOf(i10));
    }

    public final void setCanthusIntensity(double d) {
        this.mCanthusIntensity = d;
        setItemParam(FaceBeautyParam.CANTHUS_INTENSITY, Double.valueOf(d));
    }

    public final void setChangeFramesIntensity(double d) {
        this.mChangeFramesIntensity = d;
        setItemParam(FaceBeautyParam.EYE_CIRCLE_INTENSITY, Double.valueOf(d));
    }

    public final void setCheekBonesIntensity(double d) {
        this.mCheekBonesIntensity = d;
        setItemParam(FaceBeautyParam.INTENSITY_CHEEKBONES_INTENSITY, Double.valueOf(d));
    }

    public final void setCheekCircleIntensity(double d) {
        this.mCheekCircleIntensity = d;
        setItemParam(FaceBeautyParam.CHEEK_CIRCLE_INTENSITY, Double.valueOf(d));
    }

    public final void setCheekLongIntensity(double d) {
        this.mCheekLongIntensity = d;
        setItemParam(FaceBeautyParam.CHEEK_LONG_INTENSITY, Double.valueOf(d));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setCheekNarrowIntensity(double d) {
        this.mCheekNarrowIntensity = d;
        String str = FaceBeautyParam.INSTANCE.getCheekNarrowMap$lib_core_release().get(FaceBeautyVersionEnum.VERSION_2);
        l.c(str);
        String str2 = str;
        this.mCheekNarrowIntensityKey = str2;
        setItemParam(str2, Double.valueOf(d));
    }

    public final void setCheekShortIntensity(double d) {
        this.mCheekShortIntensity = d;
        setItemParam(FaceBeautyParam.CHEEK_SHORT_INTENSITY, Double.valueOf(d));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setCheekSmallIntensity(double d) {
        this.mCheekSmallIntensity = d;
        String str = FaceBeautyParam.INSTANCE.getCheekSmallMap$lib_core_release().get(FaceBeautyVersionEnum.VERSION_2);
        l.c(str);
        String str2 = str;
        this.mCheekSmallIntensityKey = str2;
        setItemParam(str2, Double.valueOf(d));
    }

    public final void setCheekThinningIntensity(double d) {
        this.mCheekThinningIntensity = d;
        setItemParam(FaceBeautyParam.CHEEK_THINNING_INTENSITY, Double.valueOf(d));
    }

    public final void setCheekVIntensity(double d) {
        this.mCheekVIntensity = d;
        setItemParam(FaceBeautyParam.CHEEK_V_INTENSITY, Double.valueOf(d));
    }

    public final void setChinIntensity(double d) {
        this.mChinIntensity = d;
        setItemParam(FaceBeautyParam.CHIN_INTENSITY, Double.valueOf(d));
    }

    public final void setColorIntensity(double d) {
        this.mColorIntensity = d;
        setItemParam(FaceBeautyParam.COLOR_INTENSITY, Double.valueOf(d));
    }

    public final void setEnableBlurUseMask(boolean z4) {
        this.mEnableBlurUseMask = z4;
        setItemParam(FaceBeautyParam.BLUR_USE_MASK, Double.valueOf(z4 ? 1.0d : 0.0d));
    }

    public final void setEnableHeavyBlur(boolean z4) {
        this.mEnableHeavyBlur = z4;
        setItemParam(FaceBeautyParam.HEAVY_BLUR, Double.valueOf(z4 ? 1.0d : 0.0d));
    }

    public final void setEnableSkinDetect(boolean z4) {
        this.mEnableSkinDetect = z4;
        setItemParam(FaceBeautyParam.SKIN_DETECT, Double.valueOf(z4 ? 1.0d : 0.0d));
    }

    public final void setEyeBrightIntensity(double d) {
        this.mEyeBrightIntensity = d;
        setItemParam(FaceBeautyParam.EYE_BRIGHT_INTENSITY, Double.valueOf(d));
    }

    public final void setEyeCircleIntensity(double d) {
        this.mEyeCircleIntensity = d;
        setItemParam(FaceBeautyParam.EYE_CIRCLE_INTENSITY, Double.valueOf(d));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEyeEnlargingIntensity(double d) {
        this.mEyeEnlargingIntensity = d;
        String str = FaceBeautyParam.INSTANCE.getEyeEnlargingMap$lib_core_release().get(FaceBeautyVersionEnum.VERSION_2);
        l.c(str);
        String str2 = str;
        this.mEyeEnlargingIntensityKey = str2;
        setItemParam(str2, Double.valueOf(d));
    }

    public final void setEyeRotateIntensity(double d) {
        this.mEyeRotateIntensity = d;
        setItemParam(FaceBeautyParam.EYE_ROTATE_INTENSITY, Double.valueOf(d));
    }

    public final void setEyeSpaceIntensity(double d) {
        this.mEyeSpaceIntensity = d;
        setItemParam(FaceBeautyParam.EYE_SPACE_INTENSITY, Double.valueOf(d));
    }

    public final void setFaceShape(int i10) {
        this.mFaceShape = i10;
        setItemParam(FaceBeautyParam.FACE_SHAPE, Integer.valueOf(i10));
    }

    public final void setFaceShapeIntensity(double d) {
        this.mFaceShapeIntensity = d;
        setItemParam(FaceBeautyParam.FACE_SHAPE_INTENSITY, Double.valueOf(d));
    }

    public final void setFilterIntensity(double d) {
        this.mFilterIntensity = d;
        setItemParam("filter_level", Double.valueOf(d));
    }

    public final void setFilterName(String value) {
        l.f(value, "value");
        this.mFilterName = value;
        setItemParam(FaceBeautyParam.FILTER_NAME, value);
        setItemParam("filter_level", Double.valueOf(this.mFilterIntensity));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setForHeadIntensity(double d) {
        this.mForHeadIntensity = d;
        String str = FaceBeautyParam.INSTANCE.getForeheadMap$lib_core_release().get(FaceBeautyVersionEnum.VERSION_2);
        l.c(str);
        String str2 = str;
        this.mForHeadIntensityKey = str2;
        setItemParam(str2, Double.valueOf(d));
    }

    public final void setLongNoseIntensity(double d) {
        this.mLongNoseIntensity = d;
        setItemParam(FaceBeautyParam.LONG_NOSE_INTENSITY, Double.valueOf(d));
    }

    public final void setLowerJawIntensity(double d) {
        this.mLowerJawIntensity = d;
        setItemParam(FaceBeautyParam.INTENSITY_LOW_JAW_INTENSITY, Double.valueOf(d));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setMouthIntensity(double d) {
        this.mMouthIntensity = d;
        String str = FaceBeautyParam.INSTANCE.getMouthMap$lib_core_release().get(FaceBeautyVersionEnum.VERSION_2);
        l.c(str);
        String str2 = str;
        this.mMouthIntensityKey = str2;
        setItemParam(str2, Double.valueOf(d));
    }

    public final void setNonSkinBlurIntensity(double d) {
        this.mNonSkinBlurIntensity = d;
        setItemParam(FaceBeautyParam.NON_SKIN_BLUR_SCALE, Double.valueOf(d));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setNoseIntensity(double d) {
        this.mNoseIntensity = d;
        String str = FaceBeautyParam.INSTANCE.getNoseMap$lib_core_release().get(FaceBeautyVersionEnum.VERSION_2);
        l.c(str);
        String str2 = str;
        this.mNoseIntensityKey = str2;
        setItemParam(str2, Double.valueOf(d));
    }

    public final void setPhiltrumIntensity(double d) {
        this.mPhiltrumIntensity = d;
        setItemParam(FaceBeautyParam.PHILTRUM_INTENSITY, Double.valueOf(d));
    }

    public final void setRedIntensity(double d) {
        this.mRedIntensity = d;
        setItemParam(FaceBeautyParam.RED_INTENSITY, Double.valueOf(d));
    }

    public final void setRemoveLawPatternIntensity(double d) {
        this.mRemoveLawPatternIntensity = d;
        setItemParam(FaceBeautyParam.REMOVE_NASOLABIAL_FOLDS_INTENSITY, Double.valueOf(d));
    }

    public final void setRemovePouchIntensity(double d) {
        this.mRemovePouchIntensity = d;
        setItemParam(FaceBeautyParam.REMOVE_POUCH_INTENSITY, Double.valueOf(d));
    }

    public final void setSharpenIntensity(double d) {
        this.mSharpenIntensity = d;
        setItemParam(FaceBeautyParam.SHARPEN_INTENSITY, Double.valueOf(d));
    }

    public final void setSmileIntensity(double d) {
        this.mSmileIntensity = d;
        setItemParam(FaceBeautyParam.SMILE_INTENSITY, Double.valueOf(d));
    }

    public final void setToothIntensity(double d) {
        this.mToothIntensity = d;
        setItemParam(FaceBeautyParam.TOOTH_WHITEN_INTENSITY, Double.valueOf(d));
    }

    public final void setCheekNarrowIntensity(double value, FaceBeautyVersionEnum versionEnum) {
        l.f(versionEnum, "versionEnum");
        this.mCheekNarrowIntensity = value;
        String str = FaceBeautyParam.INSTANCE.getCheekNarrowMap$lib_core_release().get(versionEnum);
        l.c(str);
        String str2 = str;
        this.mCheekNarrowIntensityKey = str2;
        setItemParam(str2, Double.valueOf(value));
    }

    public final void setCheekSmallIntensity(double value, FaceBeautyVersionEnum versionEnum) {
        l.f(versionEnum, "versionEnum");
        this.mCheekSmallIntensity = value;
        String str = FaceBeautyParam.INSTANCE.getCheekSmallMap$lib_core_release().get(versionEnum);
        l.c(str);
        String str2 = str;
        this.mCheekSmallIntensityKey = str2;
        setItemParam(str2, Double.valueOf(value));
    }

    public final void setEyeEnlargingIntensity(double value, FaceBeautyVersionEnum versionEnum) {
        l.f(versionEnum, "versionEnum");
        this.mEyeEnlargingIntensity = value;
        String str = FaceBeautyParam.INSTANCE.getEyeEnlargingMap$lib_core_release().get(versionEnum);
        l.c(str);
        String str2 = str;
        this.mEyeEnlargingIntensityKey = str2;
        setItemParam(str2, Double.valueOf(value));
    }

    public final void setForHeadIntensity(double value, FaceBeautyVersionEnum versionEnum) {
        l.f(versionEnum, "versionEnum");
        this.mForHeadIntensity = value;
        String str = FaceBeautyParam.INSTANCE.getForeheadMap$lib_core_release().get(versionEnum);
        l.c(str);
        String str2 = str;
        this.mForHeadIntensityKey = str2;
        setItemParam(str2, Double.valueOf(value));
    }

    public final void setMouthIntensity(double value, FaceBeautyVersionEnum versionEnum) {
        l.f(versionEnum, "versionEnum");
        this.mMouthIntensity = value;
        String str = FaceBeautyParam.INSTANCE.getMouthMap$lib_core_release().get(versionEnum);
        l.c(str);
        String str2 = str;
        this.mMouthIntensityKey = str2;
        setItemParam(str2, Double.valueOf(value));
    }

    public final void setNoseIntensity(double value, FaceBeautyVersionEnum versionEnum) {
        l.f(versionEnum, "versionEnum");
        this.mNoseIntensity = value;
        String str = FaceBeautyParam.INSTANCE.getNoseMap$lib_core_release().get(versionEnum);
        l.c(str);
        String str2 = str;
        this.mNoseIntensityKey = str2;
        setItemParam(str2, Double.valueOf(value));
    }
}
