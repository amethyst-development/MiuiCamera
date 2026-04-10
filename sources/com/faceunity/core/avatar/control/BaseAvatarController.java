package com.faceunity.core.avatar.control;

import Cg.p;
import We.f;
import We.s;
import Xe.m;
import Xe.u;
import com.faceunity.core.avatar.business.AvatarDataConverter;
import com.faceunity.core.avatar.entity.FUACompareData;
import com.faceunity.core.avatar.entity.FUASceneData;
import com.faceunity.core.bundle.FUBundleManager;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUCustomTexture;
import com.faceunity.core.entity.FUEmotionBundleData;
import com.faceunity.core.entity.FULogicNodeEnum;
import com.faceunity.core.entity.FUSceneCustomTextureBundleData;
import com.faceunity.core.listener.OnExecuteListener;
import com.faceunity.core.schedule.FUThreadSchedule;
import com.faceunity.core.support.FUSDKController;
import com.faceunity.toolbox.utils.FULogger;
import com.faceunity.toolbox.utils.FUVerifyUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xiaomi.onetrack.api.al;
import com.xiaomi.onetrack.h.b.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import lf.l;
import mf.InterfaceC2980a;
import mf.InterfaceC2981b;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 Á\u00012\u00020\u0001:\u0002Á\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\tH\u0004¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0012\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u001c\u0010\u0016J'\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u001f\u0010 J'\u0010%\u001a\u00020\u00062\b\b\u0002\u0010\"\u001a\u00020!2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060#H\u0004¢\u0006\u0004\b%\u0010&J'\u0010'\u001a\u00020\u00062\b\b\u0002\u0010\"\u001a\u00020!2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060#H\u0004¢\u0006\u0004\b'\u0010&J5\u0010*\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020(2\b\b\u0002\u0010\"\u001a\u00020!2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060)H\u0004¢\u0006\u0004\b*\u0010+J+\u0010,\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020(2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060)H\u0004¢\u0006\u0004\b,\u0010-J5\u0010.\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020(2\b\b\u0002\u0010\"\u001a\u00020!2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060)H\u0004¢\u0006\u0004\b.\u0010+J+\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020(2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060)H\u0004¢\u0006\u0004\b0\u0010-J5\u00101\u001a\u00020\u00062\u0006\u0010/\u001a\u00020(2\b\b\u0002\u0010\"\u001a\u00020!2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060)H\u0004¢\u0006\u0004\b1\u0010+J5\u00102\u001a\u00020\u00062\u0006\u0010/\u001a\u00020(2\b\b\u0002\u0010\"\u001a\u00020!2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060)H\u0004¢\u0006\u0004\b2\u0010+J\u001d\u00103\u001a\u00020\u00062\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060#H\u0004¢\u0006\u0004\b3\u00104J\u001d\u00105\u001a\u00020\u00062\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060#H\u0004¢\u0006\u0004\b5\u00104J!\u0010:\u001a\u00020\u00062\u0006\u00107\u001a\u0002062\n\b\u0002\u00109\u001a\u0004\u0018\u000108¢\u0006\u0004\b:\u0010;J%\u0010>\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040=H\u0004¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020\u00062\u0006\u0010A\u001a\u00020@H\u0004¢\u0006\u0004\bB\u0010CJ\u001d\u0010B\u001a\u00020\u00062\f\u0010A\u001a\b\u0012\u0004\u0012\u00020@0=H\u0004¢\u0006\u0004\bB\u0010DJ\u001f\u0010E\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010A\u001a\u00020@H\u0004¢\u0006\u0004\bE\u0010FJ+\u0010G\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010@2\b\u0010\u001e\u001a\u0004\u0018\u00010@H\u0004¢\u0006\u0004\bG\u0010HJ\u001f\u0010I\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010A\u001a\u00020@H\u0004¢\u0006\u0004\bI\u0010FJ%\u0010J\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040=H\u0004¢\u0006\u0004\bJ\u0010?J;\u0010M\u001a\u00020\u00062\u0006\u0010/\u001a\u00020(2\u0006\u0010<\u001a\u00020\r2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020@0=2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020@0=H\u0004¢\u0006\u0004\bM\u0010NJ\u001f\u0010O\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\r2\u0006\u0010A\u001a\u00020@H\u0004¢\u0006\u0004\bO\u0010FJ\u001d\u0010Q\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\r2\u0006\u0010P\u001a\u00020\r¢\u0006\u0004\bQ\u0010RJ5\u0010W\u001a\u00020\u00062\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r0S2\u0006\u0010U\u001a\u00020\t2\b\b\u0002\u0010V\u001a\u00020\rH\u0004¢\u0006\u0004\bW\u0010XJ\u000f\u0010Z\u001a\u00020\u0006H\u0000¢\u0006\u0004\bY\u0010\u0003J/\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\r2\u0016\u0010]\u001a\u0012\u0012\u0004\u0012\u00020\u00040[j\b\u0012\u0004\u0012\u00020\u0004`\\H\u0002¢\u0006\u0004\b\u0015\u0010^J%\u0010_\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020(2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060#H\u0002¢\u0006\u0004\b_\u0010`J%\u0010a\u001a\u00020\u00062\u0006\u0010/\u001a\u00020(2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060#H\u0002¢\u0006\u0004\ba\u0010`J%\u0010c\u001a\u00020\u00062\u0006\u0010b\u001a\u00020(2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060#H\u0002¢\u0006\u0004\bc\u0010`J\u0017\u0010d\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\bd\u0010eJ\u0017\u0010>\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b>\u0010eJ\u0017\u0010f\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\bf\u0010eJ\u0093\u0001\u0010f\u001a\u00020\u00062\u0006\u0010/\u001a\u00020(2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020@0=2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020@0=2\u0016\u0010i\u001a\u0012\u0012\u0004\u0012\u00020\u00040gj\b\u0012\u0004\u0012\u00020\u0004`h2\u0016\u0010j\u001a\u0012\u0012\u0004\u0012\u00020@0gj\b\u0012\u0004\u0012\u00020@`h2\u0016\u0010k\u001a\u0012\u0012\u0004\u0012\u00020\u00040gj\b\u0012\u0004\u0012\u00020\u0004`h2\u0016\u0010l\u001a\u0012\u0012\u0004\u0012\u00020@0gj\b\u0012\u0004\u0012\u00020@`hH\u0002¢\u0006\u0004\bf\u0010mJ\u0017\u0010n\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\bn\u0010eJ\u0017\u0010o\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\bo\u0010eJ\u0017\u0010p\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\bp\u0010eJ\u0017\u0010q\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\bq\u0010eJ\u0017\u0010r\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\br\u0010eJ\u001f\u0010q\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bq\u0010FJ\u0017\u0010s\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\bs\u0010eJ\u0017\u0010t\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\bt\u0010eJ\u0017\u0010u\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\bu\u0010eJ\u0017\u0010v\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\bv\u0010eJ\u0017\u0010w\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\bw\u0010eJ\u0017\u0010E\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\bE\u0010eJ\u0017\u0010x\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\bx\u0010eJ\u0017\u0010y\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\by\u0010eJ\u0017\u0010z\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\bz\u0010eJ\u0017\u0010J\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\bJ\u0010eJ\u0017\u0010{\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b{\u0010eJG\u0010n\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\r2\u0016\u0010|\u001a\u0012\u0012\u0004\u0012\u00020\u00040gj\b\u0012\u0004\u0012\u00020\u0004`h2\u0016\u0010}\u001a\u0012\u0012\u0004\u0012\u00020@0gj\b\u0012\u0004\u0012\u00020@`hH\u0002¢\u0006\u0004\bn\u0010~JG\u0010\u007f\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\r2\u0016\u0010i\u001a\u0012\u0012\u0004\u0012\u00020\u00040gj\b\u0012\u0004\u0012\u00020\u0004`h2\u0016\u0010|\u001a\u0012\u0012\u0004\u0012\u00020@0gj\b\u0012\u0004\u0012\u00020@`hH\u0002¢\u0006\u0004\b\u007f\u0010~J!\u0010\u0080\u0001\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\r2\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0005\b\u0080\u0001\u0010FJ\u0019\u0010\u0081\u0001\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0005\b\u0081\u0001\u0010eJ\u0019\u0010\u0082\u0001\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0005\b\u0082\u0001\u0010eJ\u0019\u0010\u0083\u0001\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0005\b\u0083\u0001\u0010eJ7\u0010\u0084\u0001\u001a\u00020\u00062\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r0S2\u0006\u0010U\u001a\u00020\t2\b\b\u0002\u0010V\u001a\u00020\rH\u0002¢\u0006\u0005\b\u0084\u0001\u0010XJ.\u0010\u0085\u0001\u001a\u00020\r2\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r0S2\u0006\u0010U\u001a\u00020\tH\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0011\u0010\u0087\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u0087\u0001\u0010\u0003R!\u0010\u008d\u0001\u001a\u00030\u0088\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R!\u0010\u0092\u0001\u001a\u00030\u008e\u00018DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b\u008f\u0001\u0010\u008a\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R!\u0010\u0097\u0001\u001a\u00030\u0093\u00018DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u008a\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R)\u0010\u0098\u0001\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R+\u0010\u009e\u0001\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r0S8\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001R#\u0010¢\u0001\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r0S8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010\u009f\u0001R+\u0010£\u0001\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\r0S8\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b£\u0001\u0010\u009f\u0001\u001a\u0006\b¤\u0001\u0010¡\u0001R'\u0010¥\u0001\u001a\u0012\u0012\u0004\u0012\u00020(0gj\b\u0012\u0004\u0012\u00020(`h8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R+\u0010§\u0001\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\r0S8\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b§\u0001\u0010\u009f\u0001\u001a\u0006\b¨\u0001\u0010¡\u0001R'\u0010©\u0001\u001a\u0012\u0012\u0004\u0012\u00020(0gj\b\u0012\u0004\u0012\u00020(`h8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010¦\u0001R)\u0010ª\u0001\u001a\u00020(8\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R=\u0010²\u0001\u001a \u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r0°\u0001j\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r`±\u00018\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b²\u0001\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001R=\u0010¶\u0001\u001a \u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0°\u0001j\u000f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r`±\u00018\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b¶\u0001\u0010³\u0001\u001a\u0006\b·\u0001\u0010µ\u0001R*\u0010¸\u0001\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001\"\u0005\b¼\u0001\u0010\fR7\u0010½\u0001\u001a \u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020@0°\u0001j\u000f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020@`±\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010³\u0001R\u0018\u0010¿\u0001\u001a\u00030¾\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001¨\u0006Â\u0001"}, d2 = {"Lcom/faceunity/core/avatar/control/BaseAvatarController;", "", "<init>", "()V", "Lcom/faceunity/core/entity/FUBundleData;", "bundleData", "LWe/s;", "loadControllerBundle", "(Lcom/faceunity/core/entity/FUBundleData;)V", "", "directory", "loadBinaryShaderProgramDirectory", "(Ljava/lang/String;)V", "", "loadBundleAndReference", "(Lcom/faceunity/core/entity/FUBundleData;)I", al.f19770I, "destroyBundle", "createBundle", "sceneId", "bundle", "addSceneBundle", "(ILcom/faceunity/core/entity/FUBundleData;)V", "handle", "Lcom/faceunity/core/entity/FUSceneCustomTextureBundleData;", "applySetCustomTexture$lib_core_release", "(IILcom/faceunity/core/entity/FUSceneCustomTextureBundleData;)V", "applySetCustomTexture", "removeSceneBundle", "oldBundle", "newBundle", "replaceSceneBundle", "(ILcom/faceunity/core/entity/FUBundleData;Lcom/faceunity/core/entity/FUBundleData;)V", "", "needBackgroundThread", "Lkotlin/Function0;", "unit", "doActionAdapter", "(ZLlf/a;)V", "doActionBackgroundGL", "", "Lkotlin/Function1;", "doSceneActionAdapter", "(JZLlf/l;)V", "doSceneActionGL", "(JLlf/l;)V", "doSceneActionBackgroundGL", "avatarId", "doAvatarActionGL", "doAvatarActionBackgroundGL", "doAvatarActionAdapter", "doBackgroundAction", "(Llf/a;)V", "doGLThreadAction", "Lcom/faceunity/core/avatar/entity/FUACompareData;", "compareData", "Lcom/faceunity/core/listener/OnExecuteListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "applyCompData", "(Lcom/faceunity/core/avatar/entity/FUACompareData;Lcom/faceunity/core/listener/OnExecuteListener;)V", "instanceId", "", "applyUnbindAvatarBundle", "(ILjava/util/List;)V", "Lcom/faceunity/core/entity/FUAnimationBundleData;", "animationData", "applyCreateAnimationBundle", "(Lcom/faceunity/core/entity/FUAnimationBundleData;)V", "(Ljava/util/List;)V", "applyBindSceneAnimation", "(ILcom/faceunity/core/entity/FUAnimationBundleData;)V", "applyReplaceSceneAnimation", "(ILcom/faceunity/core/entity/FUAnimationBundleData;Lcom/faceunity/core/entity/FUAnimationBundleData;)V", "applyPlayCameraAnimation", "applyBindAvatarBundle", "oldAnimations", "newAnimations", "applyReplaceAvatarAnimation", "(JILjava/util/List;Ljava/util/List;)V", "applyPlayAvatarAnimation", "nodeIndex", "switchLogicNode", "(II)V", "Ljava/util/concurrent/ConcurrentHashMap;", "cacheMap", "key", a.f20280h, "removeReferenceCount", "(Ljava/util/concurrent/ConcurrentHashMap;Ljava/lang/String;I)V", "release$lib_core_release", "release", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "bundleList", "(ILjava/util/ArrayList;)V", "doSceneActionBackground", "(JLlf/a;)V", "doAvatarActionBackground", "dataTime", "doCompareDataGL", "applyCreateBundle", "(Lcom/faceunity/core/avatar/entity/FUACompareData;)V", "applyCompareInstanceAnimations", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "bindAnimations", "bindAnimationsParam", "unbindAnimations", "unbindAnimationsParam", "(JLjava/util/List;Ljava/util/List;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/HashSet;)V", "applyUnbindInstanceAnimation", "applyRemoveAvatar", "applyUnbindSceneBundle", "applyUnbindSceneAnimation", "applyRemoveSceneConfig", "applyRemoveScene", "applyAddScene", "applyAddSceneConfig", "applyScenePriorityParams", "applyBindSceneBundle", "applySceneParams", "applyAddAvatar", "applyAvatarPriorityParams", "applyBindAvatarAnimation", "animations", "animationParams", "(ILjava/util/HashSet;Ljava/util/HashSet;)V", "applyBindInstanceAnimation", "removeDefaultAnimationCache", "applyAvatarParams", "applyDestroyBundle", "updateCacheSet", "addReferenceCount", "getReferenceCount", "(Ljava/util/concurrent/ConcurrentHashMap;Ljava/lang/String;)I", "releaseControllerSource", "Lcom/faceunity/core/schedule/FUThreadSchedule;", "mFUAvatarThreadSchedule$delegate", "LWe/f;", "getMFUAvatarThreadSchedule", "()Lcom/faceunity/core/schedule/FUThreadSchedule;", "mFUAvatarThreadSchedule", "Lcom/faceunity/core/avatar/business/AvatarDataConverter;", "mFUAvatarDataConverter$delegate", "getMFUAvatarDataConverter", "()Lcom/faceunity/core/avatar/business/AvatarDataConverter;", "mFUAvatarDataConverter", "Lcom/faceunity/core/bundle/FUBundleManager;", "mBundleManager$delegate", "getMBundleManager", "()Lcom/faceunity/core/bundle/FUBundleManager;", "mBundleManager", "mControllerBundleHandle", "I", "getMControllerBundleHandle", "()I", "setMControllerBundleHandle", "(I)V", "mHandleReferenceCountMap", "Ljava/util/concurrent/ConcurrentHashMap;", "getMHandleReferenceCountMap", "()Ljava/util/concurrent/ConcurrentHashMap;", "mAvatarAnimationReferenceCountMap", "mSceneIdMap", "getMSceneIdMap", "mSceneBackgroundSet", "Ljava/util/HashSet;", "mAvatarIdMap", "getMAvatarIdMap", "mAvatarBackgroundSet", "mAvatarControllerTime", "J", "getMAvatarControllerTime", "()J", "setMAvatarControllerTime", "(J)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "mAvatarTestSceneMap", "Ljava/util/HashMap;", "getMAvatarTestSceneMap", "()Ljava/util/HashMap;", "mAvatarTestInstanceMap", "getMAvatarTestInstanceMap", "mProgramBinaryDirectory", "Ljava/lang/String;", "getMProgramBinaryDirectory$lib_core_release", "()Ljava/lang/String;", "setMProgramBinaryDirectory$lib_core_release", "mCurrentDefaultAnimationMap", "Ljava/util/concurrent/locks/ReentrantLock;", "mReferenceLock", "Ljava/util/concurrent/locks/ReentrantLock;", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public class BaseAvatarController {
    public static final String TAG = "KIT_FUAvatarController";
    public static final String priorityItemsKey = "head/";
    private volatile String mProgramBinaryDirectory;

    /* JADX INFO: renamed from: mFUAvatarThreadSchedule$delegate, reason: from kotlin metadata */
    private final f mFUAvatarThreadSchedule = Ag.a.w(BaseAvatarController$mFUAvatarThreadSchedule$2.INSTANCE);

    /* JADX INFO: renamed from: mFUAvatarDataConverter$delegate, reason: from kotlin metadata */
    private final f mFUAvatarDataConverter = Ag.a.w(BaseAvatarController$mFUAvatarDataConverter$2.INSTANCE);

    /* JADX INFO: renamed from: mBundleManager$delegate, reason: from kotlin metadata */
    private final f mBundleManager = Ag.a.w(BaseAvatarController$mBundleManager$2.INSTANCE);
    private volatile int mControllerBundleHandle = -1;
    private final ConcurrentHashMap<String, Integer> mHandleReferenceCountMap = new ConcurrentHashMap<>(16);
    private final ConcurrentHashMap<String, Integer> mAvatarAnimationReferenceCountMap = new ConcurrentHashMap<>(16);
    private final ConcurrentHashMap<Long, Integer> mSceneIdMap = new ConcurrentHashMap<>(16);
    private final HashSet<Long> mSceneBackgroundSet = new HashSet<>();
    private final ConcurrentHashMap<Long, Integer> mAvatarIdMap = new ConcurrentHashMap<>(16);
    private final HashSet<Long> mAvatarBackgroundSet = new HashSet<>();
    private volatile long mAvatarControllerTime = System.currentTimeMillis();
    private final HashMap<String, Integer> mAvatarTestSceneMap = new HashMap<>();
    private final HashMap<Integer, Integer> mAvatarTestInstanceMap = new HashMap<>();
    private volatile HashMap<Integer, FUAnimationBundleData> mCurrentDefaultAnimationMap = new HashMap<>();
    private final ReentrantLock mReferenceLock = new ReentrantLock(true);

    /* JADX INFO: renamed from: com.faceunity.core.avatar.control.BaseAvatarController$applyCompData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class AnonymousClass1 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ FUACompareData $compareData;
        final /* synthetic */ OnExecuteListener $listener;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FUACompareData fUACompareData, OnExecuteListener onExecuteListener) {
            super(0);
            this.$compareData = fUACompareData;
            this.$listener = onExecuteListener;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public /* bridge */ /* synthetic */ s invoke() {
            invoke2();
            return s.f9920a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Possible override for method lf.a.invoke()Ljava/lang/Object; */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BaseAvatarController.this.applyUnbindAvatarBundle(this.$compareData);
            BaseAvatarController.this.applyCompareInstanceAnimations(this.$compareData);
            BaseAvatarController.this.applyUnbindInstanceAnimation(this.$compareData);
            BaseAvatarController.this.applyRemoveAvatar(this.$compareData);
            BaseAvatarController.this.applyUnbindSceneBundle(this.$compareData);
            BaseAvatarController.this.applyUnbindSceneAnimation(this.$compareData);
            BaseAvatarController.this.applyRemoveSceneConfig(this.$compareData);
            BaseAvatarController.this.applyRemoveScene(this.$compareData);
            BaseAvatarController.this.applyAddScene(this.$compareData);
            BaseAvatarController.this.applyAddSceneConfig(this.$compareData);
            BaseAvatarController.this.applyScenePriorityParams(this.$compareData);
            BaseAvatarController.this.applyBindSceneBundle(this.$compareData);
            BaseAvatarController.this.applyBindSceneAnimation(this.$compareData);
            BaseAvatarController.this.applySceneParams(this.$compareData);
            BaseAvatarController.this.applyAddAvatar(this.$compareData);
            BaseAvatarController.this.applyAvatarPriorityParams(this.$compareData);
            BaseAvatarController.this.applyBindAvatarBundle(this.$compareData);
            BaseAvatarController.this.applyBindAvatarAnimation(this.$compareData);
            BaseAvatarController.this.applyAvatarParams(this.$compareData);
            BaseAvatarController.this.applyDestroyBundle(this.$compareData);
            OnExecuteListener onExecuteListener = this.$listener;
            if (onExecuteListener != null) {
                onExecuteListener.onCompleted();
            }
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.control.BaseAvatarController$doActionBackgroundGL$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18481 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ InterfaceC2906a $unit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18481(InterfaceC2906a interfaceC2906a) {
            super(0);
            this.$unit = interfaceC2906a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public /* bridge */ /* synthetic */ s invoke() {
            invoke2();
            return s.f9920a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Possible override for method lf.a.invoke()Ljava/lang/Object; */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BaseAvatarController.this.getMFUAvatarThreadSchedule().queueGLEvent(this.$unit);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.control.BaseAvatarController$doAvatarActionAdapter$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18491 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ l $unit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18491(l lVar) {
            super(0);
            this.$unit = lVar;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public /* bridge */ /* synthetic */ s invoke() {
            invoke2();
            return s.f9920a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Possible override for method lf.a.invoke()Ljava/lang/Object; */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.$unit.invoke(0);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.control.BaseAvatarController$doAvatarActionBackground$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18501 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ long $avatarId;
        final /* synthetic */ InterfaceC2906a $unit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18501(long j10, InterfaceC2906a interfaceC2906a) {
            super(0);
            this.$avatarId = j10;
            this.$unit = interfaceC2906a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public /* bridge */ /* synthetic */ s invoke() {
            invoke2();
            return s.f9920a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Possible override for method lf.a.invoke()Ljava/lang/Object; */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (BaseAvatarController.this.mAvatarBackgroundSet.contains(Long.valueOf(this.$avatarId))) {
                this.$unit.invoke();
                return;
            }
            FULogger.w(BaseAvatarController.TAG, "doAvatarActionBackground failed  avatarBackgroundSet not contains avatarId:" + this.$avatarId);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.control.BaseAvatarController$doAvatarActionBackgroundGL$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18511 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ long $avatarId;
        final /* synthetic */ l $unit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18511(long j10, l lVar) {
            super(0);
            this.$avatarId = j10;
            this.$unit = lVar;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public /* bridge */ /* synthetic */ s invoke() {
            invoke2();
            return s.f9920a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Possible override for method lf.a.invoke()Ljava/lang/Object; */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (BaseAvatarController.this.mAvatarBackgroundSet.contains(Long.valueOf(this.$avatarId))) {
                BaseAvatarController.this.doAvatarActionGL(this.$avatarId, this.$unit);
                return;
            }
            FULogger.w(BaseAvatarController.TAG, "doAvatarActionBackgroundGL failed  avatarBackgroundSet not contains avatarId:" + this.$avatarId);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.control.BaseAvatarController$doAvatarActionGL$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18521 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ long $avatarId;
        final /* synthetic */ l $unit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18521(long j10, l lVar) {
            super(0);
            this.$avatarId = j10;
            this.$unit = lVar;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public /* bridge */ /* synthetic */ s invoke() {
            invoke2();
            return s.f9920a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Possible override for method lf.a.invoke()Ljava/lang/Object; */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Integer num = BaseAvatarController.this.getMAvatarIdMap().get(Long.valueOf(this.$avatarId));
            if (num != null) {
                this.$unit.invoke(Integer.valueOf(num.intValue()));
                return;
            }
            FULogger.w(BaseAvatarController.TAG, "doAvatarActionGL failed  avatarId:" + this.$avatarId + "    id:" + num);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.control.BaseAvatarController$doCompareDataGL$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18531 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ long $dataTime;
        final /* synthetic */ InterfaceC2906a $unit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18531(long j10, InterfaceC2906a interfaceC2906a) {
            super(0);
            this.$dataTime = j10;
            this.$unit = interfaceC2906a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public /* bridge */ /* synthetic */ s invoke() {
            invoke2();
            return s.f9920a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Possible override for method lf.a.invoke()Ljava/lang/Object; */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.$dataTime >= BaseAvatarController.this.getMAvatarControllerTime()) {
                this.$unit.invoke();
                return;
            }
            FULogger.w(BaseAvatarController.TAG, "doSceneKitActionGL failed   dataTime:" + this.$dataTime + "    mAvatarControllerTime:" + BaseAvatarController.this.getMAvatarControllerTime());
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.control.BaseAvatarController$doSceneActionAdapter$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18541 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ l $unit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18541(l lVar) {
            super(0);
            this.$unit = lVar;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public /* bridge */ /* synthetic */ s invoke() {
            invoke2();
            return s.f9920a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Possible override for method lf.a.invoke()Ljava/lang/Object; */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.$unit.invoke(0);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.control.BaseAvatarController$doSceneActionBackground$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18551 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ long $sceneId;
        final /* synthetic */ InterfaceC2906a $unit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18551(long j10, InterfaceC2906a interfaceC2906a) {
            super(0);
            this.$sceneId = j10;
            this.$unit = interfaceC2906a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public /* bridge */ /* synthetic */ s invoke() {
            invoke2();
            return s.f9920a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Possible override for method lf.a.invoke()Ljava/lang/Object; */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (BaseAvatarController.this.mSceneBackgroundSet.contains(Long.valueOf(this.$sceneId))) {
                this.$unit.invoke();
                return;
            }
            FULogger.w(BaseAvatarController.TAG, "doSceneActionBackground failed  sceneBackgroundSet not contains sceneId:" + this.$sceneId);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.control.BaseAvatarController$doSceneActionBackgroundGL$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18561 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ long $sceneId;
        final /* synthetic */ l $unit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18561(long j10, l lVar) {
            super(0);
            this.$sceneId = j10;
            this.$unit = lVar;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public /* bridge */ /* synthetic */ s invoke() {
            invoke2();
            return s.f9920a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Possible override for method lf.a.invoke()Ljava/lang/Object; */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (BaseAvatarController.this.mSceneBackgroundSet.contains(Long.valueOf(this.$sceneId))) {
                BaseAvatarController.this.doSceneActionGL(this.$sceneId, this.$unit);
                return;
            }
            FULogger.w(BaseAvatarController.TAG, "doSceneActionBackgroundGL failed  sceneBackgroundSet not contains sceneId:" + this.$sceneId);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.control.BaseAvatarController$doSceneActionGL$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18571 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ long $sceneId;
        final /* synthetic */ l $unit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18571(long j10, l lVar) {
            super(0);
            this.$sceneId = j10;
            this.$unit = lVar;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public /* bridge */ /* synthetic */ s invoke() {
            invoke2();
            return s.f9920a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Possible override for method lf.a.invoke()Ljava/lang/Object; */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Integer num = BaseAvatarController.this.getMSceneIdMap().get(Long.valueOf(this.$sceneId));
            if (num != null) {
                this.$unit.invoke(Integer.valueOf(num.intValue()));
                return;
            }
            FULogger.w(BaseAvatarController.TAG, "doSceneActionGL failed  sceneId:" + this.$sceneId + "    id:" + num);
        }
    }

    private final void addReferenceCount(ConcurrentHashMap<String, Integer> cacheMap, String key, int count) {
        this.mReferenceLock.lock();
        Integer num = cacheMap.get(key);
        cacheMap.put(key, Integer.valueOf((num != null ? num.intValue() : 0) + count));
        this.mReferenceLock.unlock();
    }

    public static /* synthetic */ void addReferenceCount$default(BaseAvatarController baseAvatarController, ConcurrentHashMap concurrentHashMap, String str, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addReferenceCount");
        }
        if ((i11 & 4) != 0) {
            i10 = 1;
        }
        baseAvatarController.addReferenceCount(concurrentHashMap, str, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyAddAvatar(FUACompareData compareData) {
        for (Map.Entry<Long, ArrayList<Long>> entry : compareData.getSceneBindAvatarMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            ArrayList<Long> value = entry.getValue();
            Integer num = this.mSceneIdMap.get(Long.valueOf(jLongValue));
            if (num != null) {
                Iterator<T> it = value.iterator();
                while (it.hasNext()) {
                    long jLongValue2 = ((Number) it.next()).longValue();
                    int iCreateInstance = FUSDKController.INSTANCE.createInstance(num.intValue());
                    if (iCreateInstance > 0) {
                        this.mAvatarIdMap.put(Long.valueOf(jLongValue2), Integer.valueOf(iCreateInstance));
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyAddScene(FUACompareData compareData) {
        for (FUASceneData fUASceneData : compareData.getSceneAddList()) {
            int iCreateScene = FUSDKController.INSTANCE.createScene();
            if (iCreateScene > 0) {
                this.mSceneIdMap.put(Long.valueOf(fUASceneData.getId()), Integer.valueOf(iCreateScene));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyAddSceneConfig(FUACompareData compareData) {
        int bundleHandle;
        for (Map.Entry<Long, FUBundleData> entry : compareData.getSceneBindConfigMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            FUBundleData value = entry.getValue();
            Integer num = this.mSceneIdMap.get(Long.valueOf(jLongValue));
            if (num != null && (bundleHandle = getMBundleManager().getBundleHandle(value.getPath())) > 0) {
                FUSDKController.INSTANCE.bindItemsToScene(num.intValue(), new int[]{bundleHandle});
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyAvatarParams(FUACompareData compareData) {
        for (Map.Entry<Long, LinkedHashMap<String, InterfaceC2906a<s>>> entry : compareData.getAvatarParamsMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            LinkedHashMap<String, InterfaceC2906a<s>> value = entry.getValue();
            if (this.mAvatarIdMap.get(Long.valueOf(jLongValue)) != null) {
                Iterator<Map.Entry<String, InterfaceC2906a<s>>> it = value.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().invoke();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyAvatarPriorityParams(FUACompareData compareData) {
        for (Map.Entry<Long, LinkedHashMap<String, InterfaceC2906a<s>>> entry : compareData.getAvatarPriorityParamsMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            LinkedHashMap<String, InterfaceC2906a<s>> value = entry.getValue();
            if (this.mAvatarIdMap.get(Long.valueOf(jLongValue)) != null) {
                Iterator<Map.Entry<String, InterfaceC2906a<s>>> it = value.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().invoke();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyBindAvatarAnimation(FUACompareData compareData) {
        for (Map.Entry<Long, HashSet<FUAnimationBundleData>> entry : compareData.getAvatarBindAnimationParamsExecuteMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            HashSet<FUAnimationBundleData> value = entry.getValue();
            Integer num = this.mAvatarIdMap.get(Long.valueOf(jLongValue));
            if (num != null) {
                HashSet<FUBundleData> hashSet = compareData.getAvatarBindAnimationExecuteMap().get(Long.valueOf(jLongValue));
                if (hashSet == null) {
                    hashSet = new HashSet<>();
                }
                applyBindInstanceAnimation(num.intValue(), hashSet, value);
            }
        }
        for (Map.Entry<Long, FUAnimationBundleData> entry2 : compareData.getAvatarAnimationPlayMap().entrySet()) {
            long jLongValue2 = entry2.getKey().longValue();
            FUAnimationBundleData value2 = entry2.getValue();
            Integer num2 = this.mAvatarIdMap.get(Long.valueOf(jLongValue2));
            if (num2 != null) {
                applyPlayAvatarAnimation(num2.intValue(), value2);
            }
        }
        for (Map.Entry<Long, FUEmotionBundleData> entry3 : compareData.getAvatarEmotionPlayMap().entrySet()) {
            long jLongValue3 = entry3.getKey().longValue();
            FUEmotionBundleData value3 = entry3.getValue();
            Integer num3 = this.mAvatarIdMap.get(Long.valueOf(jLongValue3));
            if (num3 != null) {
                applyPlayAvatarAnimation(num3.intValue(), value3);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final void applyBindAvatarBundle(FUACompareData compareData) {
        for (Map.Entry<Long, LinkedHashMap<String, FUBundleData>> entry : compareData.getAvatarBindHandleMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            LinkedHashMap<String, FUBundleData> value = entry.getValue();
            Integer num = this.mAvatarIdMap.get(Long.valueOf(jLongValue));
            if (num != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<Map.Entry<String, FUBundleData>> it = value.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getValue());
                }
                applyBindAvatarBundle(num.intValue(), arrayList);
            }
        }
    }

    private final void applyBindInstanceAnimation(int instanceId, HashSet<FUBundleData> bindAnimations, HashSet<FUAnimationBundleData> animations) {
        int bundleHandle;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = bindAnimations.iterator();
        while (it.hasNext()) {
            int bundleHandle2 = getMBundleManager().getBundleHandle(((FUBundleData) it.next()).getPath());
            if (bundleHandle2 > 0) {
                arrayList.add(Integer.valueOf(bundleHandle2));
            }
        }
        if (!arrayList.isEmpty()) {
            FUSDKController.INSTANCE.bindItemsToInstance(instanceId, u.r0(arrayList));
        }
        for (FUAnimationBundleData fUAnimationBundleData : animations) {
            if (!fUAnimationBundleData.isDefaultNode() && !fUAnimationBundleData.isHeadNode() && (bundleHandle = getMBundleManager().getBundleHandle(fUAnimationBundleData.getPath())) > 0) {
                Boolean internalLerp = fUAnimationBundleData.getInternalLerp();
                if (internalLerp != null) {
                    FUSDKController.INSTANCE.setInstanceAnimationLogicNodeParam(instanceId, bundleHandle, fUAnimationBundleData.getNodeName(), "internalLerp", internalLerp.booleanValue());
                }
                if (fUAnimationBundleData.isSupportRandom()) {
                    FUSDKController fUSDKController = FUSDKController.INSTANCE;
                    fUSDKController.setInstanceAnimationLogicNodeParam(instanceId, bundleHandle, fUAnimationBundleData.getNodeName(), "randomProbability", fUAnimationBundleData.getProbability());
                    fUSDKController.setInstanceAnimationLogicNodeParam(instanceId, bundleHandle, fUAnimationBundleData.getNodeName(), "randomRepeatable", fUAnimationBundleData.getRepeatable());
                }
                if (fUAnimationBundleData.isSupportRandomGroup()) {
                    Integer randomGroupIndex = fUAnimationBundleData.getRandomGroupIndex();
                    if (randomGroupIndex != null) {
                        FUSDKController.INSTANCE.setInstanceAnimationLogicNodeParam(instanceId, bundleHandle, fUAnimationBundleData.getNodeName(), "randomGroupIndex", randomGroupIndex.intValue());
                    }
                    Boolean randomGroupRepeatable = fUAnimationBundleData.getRandomGroupRepeatable();
                    if (randomGroupRepeatable != null) {
                        FUSDKController.INSTANCE.setInstanceAnimationLogicNodeParam(instanceId, bundleHandle, fUAnimationBundleData.getNodeName(), "randomGroupRepeatable", randomGroupRepeatable.booleanValue());
                    }
                    String randomGroupMark = fUAnimationBundleData.getRandomGroupMark();
                    if (randomGroupMark != null) {
                        FUSDKController.INSTANCE.setInstanceAnimationLogicNodeParam(instanceId, bundleHandle, fUAnimationBundleData.getNodeName(), "randomGroupMark", randomGroupMark);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyBindSceneBundle(FUACompareData compareData) {
        for (Map.Entry<Long, LinkedHashMap<String, FUBundleData>> entry : compareData.getSceneBindHandleMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            LinkedHashMap<String, FUBundleData> value = entry.getValue();
            Integer num = this.mSceneIdMap.get(Long.valueOf(jLongValue));
            if (num != null) {
                ArrayList arrayList = new ArrayList();
                HashMap map = new HashMap();
                for (Map.Entry<String, FUBundleData> entry2 : value.entrySet()) {
                    String key = entry2.getKey();
                    FUBundleData value2 = entry2.getValue();
                    int bundleHandle = getMBundleManager().getBundleHandle(key);
                    if (bundleHandle > 0) {
                        arrayList.add(Integer.valueOf(bundleHandle));
                        if (value2 instanceof FUSceneCustomTextureBundleData) {
                            map.put(Integer.valueOf(bundleHandle), value2);
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    FUSDKController.INSTANCE.bindItemsToScene(num.intValue(), u.r0(arrayList));
                }
                for (Map.Entry entry3 : map.entrySet()) {
                    applySetCustomTexture$lib_core_release(num.intValue(), ((Number) entry3.getKey()).intValue(), (FUSceneCustomTextureBundleData) entry3.getValue());
                }
            }
        }
    }

    public static /* synthetic */ void applyCompData$default(BaseAvatarController baseAvatarController, FUACompareData fUACompareData, OnExecuteListener onExecuteListener, int i10, Object obj) throws InterruptedException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyCompData");
        }
        if ((i10 & 2) != 0) {
            onExecuteListener = null;
        }
        baseAvatarController.applyCompData(fUACompareData, onExecuteListener);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final void applyCompareInstanceAnimations(FUACompareData compareData) {
        for (Map.Entry<Long, ArrayList<FUAnimationBundleData>> entry : compareData.getAvatarBindAnimationMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            ArrayList<FUAnimationBundleData> value = entry.getValue();
            HashSet<FUBundleData> hashSet = new HashSet<>();
            HashSet<FUAnimationBundleData> hashSet2 = new HashSet<>();
            for (FUAnimationBundleData fUAnimationBundleData : value) {
                ArrayList<FUBundleData> arrayList = new ArrayList<>();
                ArrayList<FUAnimationBundleData> arrayList2 = new ArrayList<>();
                getMFUAvatarDataConverter().converterAnimationData(fUAnimationBundleData, arrayList, arrayList2);
                arrayList.addAll(arrayList2);
                hashSet2.addAll(arrayList2);
                for (FUBundleData fUBundleData : arrayList) {
                    if (getReferenceCount(this.mAvatarAnimationReferenceCountMap, jLongValue + NameUtil.USCORE + fUBundleData.getPath()) == 0) {
                        hashSet.add(fUBundleData);
                    }
                    addReferenceCount$default(this, this.mAvatarAnimationReferenceCountMap, jLongValue + NameUtil.USCORE + fUBundleData.getPath(), 0, 4, null);
                }
            }
            compareData.getAvatarBindAnimationParamsExecuteMap().put(Long.valueOf(jLongValue), hashSet2);
            compareData.getAvatarBindAnimationExecuteMap().put(Long.valueOf(jLongValue), hashSet);
        }
        for (Map.Entry<Long, ArrayList<FUAnimationBundleData>> entry2 : compareData.getAvatarUnbindAnimationMap().entrySet()) {
            long jLongValue2 = entry2.getKey().longValue();
            ArrayList<FUAnimationBundleData> value2 = entry2.getValue();
            HashSet<FUBundleData> hashSet3 = new HashSet<>();
            HashSet<FUAnimationBundleData> hashSet4 = new HashSet<>();
            for (FUAnimationBundleData fUAnimationBundleData2 : value2) {
                ArrayList<FUBundleData> arrayList3 = new ArrayList<>();
                ArrayList<FUAnimationBundleData> arrayList4 = new ArrayList<>();
                getMFUAvatarDataConverter().converterAnimationData(fUAnimationBundleData2, arrayList3, arrayList4);
                arrayList3.addAll(arrayList4);
                hashSet4.addAll(arrayList4);
                for (FUBundleData fUBundleData2 : arrayList3) {
                    removeReferenceCount$default(this, this.mAvatarAnimationReferenceCountMap, jLongValue2 + NameUtil.USCORE + fUBundleData2.getPath(), 0, 4, null);
                    removeReferenceCount$default(this, this.mHandleReferenceCountMap, fUBundleData2.getPath(), 0, 4, null);
                    if (getReferenceCount(this.mAvatarAnimationReferenceCountMap, jLongValue2 + NameUtil.USCORE + fUBundleData2.getPath()) == 0) {
                        hashSet3.add(fUBundleData2);
                    }
                }
            }
            compareData.getAvatarUnbindAnimationParamsExecuteMap().put(Long.valueOf(jLongValue2), hashSet4);
            compareData.getAvatarUnbindAnimationExecuteMap().put(Long.valueOf(jLongValue2), hashSet3);
        }
    }

    private final void applyCreateBundle(FUACompareData compareData) throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(compareData.getBundleAddMap().size());
        Iterator<Map.Entry<FUBundleData, Integer>> it = compareData.getBundleAddMap().entrySet().iterator();
        while (it.hasNext()) {
            getMFUAvatarThreadSchedule().queueThreadPoolEvent(new BaseAvatarController$applyCreateBundle$$inlined$forEach$lambda$1(it.next().getKey(), this, countDownLatch));
        }
        countDownLatch.await();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyDestroyBundle(FUACompareData compareData) {
        int bundleHandle;
        Iterator<Map.Entry<FUBundleData, Integer>> it = compareData.getBundleRemoveMap().entrySet().iterator();
        while (it.hasNext()) {
            FUBundleData key = it.next().getKey();
            if (!this.mHandleReferenceCountMap.containsKey(key.getPath()) && (bundleHandle = getMBundleManager().getBundleHandle(key.getPath())) > 0) {
                getMBundleManager().destroyBundle(bundleHandle);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyRemoveAvatar(FUACompareData compareData) {
        for (Map.Entry<Long, ArrayList<Long>> entry : compareData.getSceneUnbindAvatarMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            ArrayList<Long> value = entry.getValue();
            if (this.mSceneIdMap.containsKey(Long.valueOf(jLongValue))) {
                Iterator<T> it = value.iterator();
                while (it.hasNext()) {
                    long jLongValue2 = ((Number) it.next()).longValue();
                    Integer num = this.mAvatarIdMap.get(Long.valueOf(jLongValue2));
                    if (num != null) {
                        FUSDKController.INSTANCE.destroyInstance(num.intValue());
                        this.mAvatarIdMap.remove(Long.valueOf(jLongValue2));
                    }
                }
            }
        }
        for (Map.Entry<Long, Long> entry2 : compareData.getSceneReplaceAvatarMap().entrySet()) {
            long jLongValue3 = entry2.getKey().longValue();
            long jLongValue4 = entry2.getValue().longValue();
            Integer num2 = this.mAvatarIdMap.get(Long.valueOf(jLongValue3));
            if (num2 != null) {
                this.mAvatarIdMap.put(Long.valueOf(jLongValue4), num2);
                this.mAvatarIdMap.remove(Long.valueOf(jLongValue3));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyRemoveScene(FUACompareData compareData) {
        for (FUASceneData fUASceneData : compareData.getSceneRemoveList()) {
            Integer num = this.mSceneIdMap.get(Long.valueOf(fUASceneData.getId()));
            if (num != null) {
                FUSDKController.INSTANCE.destroyScene(num.intValue());
                this.mSceneIdMap.remove(Long.valueOf(fUASceneData.getId()));
            }
        }
        for (Map.Entry<Long, Long> entry : compareData.getSceneReplaceMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            long jLongValue2 = entry.getValue().longValue();
            Integer num2 = this.mSceneIdMap.get(Long.valueOf(jLongValue));
            if (num2 != null) {
                this.mSceneIdMap.put(Long.valueOf(jLongValue2), num2);
                this.mSceneIdMap.remove(Long.valueOf(jLongValue));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyRemoveSceneConfig(FUACompareData compareData) {
        for (Map.Entry<Long, FUBundleData> entry : compareData.getSceneUnbindConfigMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            FUBundleData value = entry.getValue();
            Integer num = this.mSceneIdMap.get(Long.valueOf(jLongValue));
            if (num != null) {
                int bundleHandle = getMBundleManager().getBundleHandle(value.getPath());
                removeReferenceCount$default(this, this.mHandleReferenceCountMap, value.getPath(), 0, 4, null);
                if (bundleHandle > 0) {
                    FUSDKController.INSTANCE.unbindItemsFromScene(num.intValue(), new int[]{bundleHandle});
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applySceneParams(FUACompareData compareData) {
        for (Map.Entry<Long, LinkedHashMap<String, InterfaceC2906a<s>>> entry : compareData.getSceneParamsMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            LinkedHashMap<String, InterfaceC2906a<s>> value = entry.getValue();
            if (this.mSceneIdMap.get(Long.valueOf(jLongValue)) != null) {
                Iterator<Map.Entry<String, InterfaceC2906a<s>>> it = value.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().invoke();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyScenePriorityParams(FUACompareData compareData) {
        for (Map.Entry<Long, LinkedHashMap<String, InterfaceC2906a<s>>> entry : compareData.getScenePriorityParamsMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            LinkedHashMap<String, InterfaceC2906a<s>> value = entry.getValue();
            if (this.mSceneIdMap.get(Long.valueOf(jLongValue)) != null) {
                Iterator<Map.Entry<String, InterfaceC2906a<s>>> it = value.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().invoke();
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final void applyUnbindAvatarBundle(FUACompareData compareData) {
        for (Map.Entry<Long, LinkedHashMap<String, FUBundleData>> entry : compareData.getAvatarUnbindHandleMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            LinkedHashMap<String, FUBundleData> value = entry.getValue();
            Integer num = this.mAvatarIdMap.get(Long.valueOf(jLongValue));
            if (num != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<Map.Entry<String, FUBundleData>> it = value.entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    int bundleHandle = getMBundleManager().getBundleHandle(key);
                    removeReferenceCount$default(this, this.mHandleReferenceCountMap, key, 0, 4, null);
                    if (bundleHandle > 0) {
                        arrayList.add(Integer.valueOf(bundleHandle));
                    }
                }
                if (!arrayList.isEmpty()) {
                    FUSDKController.INSTANCE.unbindItemsFromInstance(num.intValue(), u.r0(arrayList));
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final void applyUnbindInstanceAnimation(FUACompareData compareData) {
        for (Map.Entry<Long, HashSet<FUAnimationBundleData>> entry : compareData.getAvatarUnbindAnimationParamsExecuteMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            HashSet<FUAnimationBundleData> value = entry.getValue();
            Integer num = this.mAvatarIdMap.get(Long.valueOf(jLongValue));
            if (num != null) {
                HashSet<FUBundleData> hashSet = compareData.getAvatarUnbindAnimationExecuteMap().get(Long.valueOf(jLongValue));
                if (hashSet == null) {
                    hashSet = new HashSet<>();
                }
                applyUnbindInstanceAnimation(num.intValue(), hashSet, value);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final void applyUnbindSceneAnimation(FUACompareData compareData) {
        for (Map.Entry<Long, ArrayList<FUAnimationBundleData>> entry : compareData.getSceneUnbindAnimationMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            ArrayList<FUAnimationBundleData> value = entry.getValue();
            Integer num = this.mSceneIdMap.get(Long.valueOf(jLongValue));
            if (num != null) {
                Iterator<T> it = value.iterator();
                while (it.hasNext()) {
                    applyUnbindSceneAnimation(num.intValue(), (FUAnimationBundleData) it.next());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyUnbindSceneBundle(FUACompareData compareData) {
        for (Map.Entry<Long, LinkedHashMap<String, FUBundleData>> entry : compareData.getSceneUnbindHandleMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            LinkedHashMap<String, FUBundleData> value = entry.getValue();
            Integer num = this.mSceneIdMap.get(Long.valueOf(jLongValue));
            if (num != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<Map.Entry<String, FUBundleData>> it = value.entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    int bundleHandle = getMBundleManager().getBundleHandle(key);
                    removeReferenceCount$default(this, this.mHandleReferenceCountMap, key, 0, 4, null);
                    if (bundleHandle > 0) {
                        arrayList.add(Integer.valueOf(bundleHandle));
                    }
                }
                if (!arrayList.isEmpty()) {
                    FUSDKController.INSTANCE.unbindItemsFromScene(num.intValue(), u.r0(arrayList));
                }
            }
        }
    }

    public static /* synthetic */ void doActionAdapter$default(BaseAvatarController baseAvatarController, boolean z4, InterfaceC2906a interfaceC2906a, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doActionAdapter");
        }
        if ((i10 & 1) != 0) {
            z4 = true;
        }
        baseAvatarController.doActionAdapter(z4, interfaceC2906a);
    }

    public static /* synthetic */ void doActionBackgroundGL$default(BaseAvatarController baseAvatarController, boolean z4, InterfaceC2906a interfaceC2906a, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doActionBackgroundGL");
        }
        if ((i10 & 1) != 0) {
            z4 = true;
        }
        baseAvatarController.doActionBackgroundGL(z4, interfaceC2906a);
    }

    public static /* synthetic */ void doAvatarActionAdapter$default(BaseAvatarController baseAvatarController, long j10, boolean z4, l lVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doAvatarActionAdapter");
        }
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        baseAvatarController.doAvatarActionAdapter(j10, z4, lVar);
    }

    private final void doAvatarActionBackground(long avatarId, InterfaceC2906a<s> unit) {
        doBackgroundAction(new C18501(avatarId, unit));
    }

    public static /* synthetic */ void doAvatarActionBackgroundGL$default(BaseAvatarController baseAvatarController, long j10, boolean z4, l lVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doAvatarActionBackgroundGL");
        }
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        baseAvatarController.doAvatarActionBackgroundGL(j10, z4, lVar);
    }

    private final void doCompareDataGL(long dataTime, InterfaceC2906a<s> unit) {
        doGLThreadAction(new C18531(dataTime, unit));
    }

    public static /* synthetic */ void doSceneActionAdapter$default(BaseAvatarController baseAvatarController, long j10, boolean z4, l lVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doSceneActionAdapter");
        }
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        baseAvatarController.doSceneActionAdapter(j10, z4, lVar);
    }

    private final void doSceneActionBackground(long sceneId, InterfaceC2906a<s> unit) {
        doBackgroundAction(new C18551(sceneId, unit));
    }

    public static /* synthetic */ void doSceneActionBackgroundGL$default(BaseAvatarController baseAvatarController, long j10, boolean z4, l lVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doSceneActionBackgroundGL");
        }
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        baseAvatarController.doSceneActionBackgroundGL(j10, z4, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FUThreadSchedule getMFUAvatarThreadSchedule() {
        return (FUThreadSchedule) this.mFUAvatarThreadSchedule.getValue();
    }

    private final int getReferenceCount(ConcurrentHashMap<String, Integer> cacheMap, String key) {
        this.mReferenceLock.lock();
        Integer num = cacheMap.get(key);
        if (num == null) {
            num = 0;
        }
        int iIntValue = num.intValue();
        this.mReferenceLock.unlock();
        return iIntValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void releaseControllerSource() {
        if (this.mControllerBundleHandle > 0) {
            Iterator<Map.Entry<Long, Integer>> it = this.mAvatarIdMap.entrySet().iterator();
            while (it.hasNext()) {
                FUSDKController.INSTANCE.destroyInstance(it.next().getValue().intValue());
            }
            this.mAvatarIdMap.clear();
            Iterator<Map.Entry<Integer, Integer>> it2 = this.mAvatarTestInstanceMap.entrySet().iterator();
            while (it2.hasNext()) {
                FUSDKController.INSTANCE.destroyInstance(it2.next().getValue().intValue());
            }
            this.mAvatarTestInstanceMap.clear();
            this.mAvatarBackgroundSet.clear();
            Iterator<Map.Entry<Long, Integer>> it3 = this.mSceneIdMap.entrySet().iterator();
            while (it3.hasNext()) {
                FUSDKController.INSTANCE.destroyScene(it3.next().getValue().intValue());
            }
            this.mSceneIdMap.clear();
            Iterator<Map.Entry<String, Integer>> it4 = this.mAvatarTestSceneMap.entrySet().iterator();
            while (it4.hasNext()) {
                FUSDKController.INSTANCE.destroyScene(it4.next().getValue().intValue());
            }
            this.mAvatarTestSceneMap.clear();
            this.mSceneBackgroundSet.clear();
            HashMap map = new HashMap(this.mHandleReferenceCountMap);
            this.mHandleReferenceCountMap.clear();
            this.mAvatarAnimationReferenceCountMap.clear();
            Iterator it5 = map.entrySet().iterator();
            while (it5.hasNext()) {
                String path = (String) ((Map.Entry) it5.next()).getKey();
                FUBundleManager mBundleManager = getMBundleManager();
                kotlin.jvm.internal.l.e(path, "path");
                mBundleManager.destroyBundle(path);
            }
            getMBundleManager().unbindAndDestroyControllerBundle(this.mControllerBundleHandle);
            this.mControllerBundleHandle = -1;
        }
    }

    private final void removeDefaultAnimationCache(int instanceId, FUAnimationBundleData animationData) {
        FUAnimationBundleData fUAnimationBundleData = this.mCurrentDefaultAnimationMap.get(Integer.valueOf(instanceId));
        if (fUAnimationBundleData == null || !fUAnimationBundleData.isEqual(animationData)) {
            return;
        }
        this.mCurrentDefaultAnimationMap.remove(Integer.valueOf(instanceId));
    }

    public static /* synthetic */ void removeReferenceCount$default(BaseAvatarController baseAvatarController, ConcurrentHashMap concurrentHashMap, String str, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeReferenceCount");
        }
        if ((i11 & 4) != 0) {
            i10 = 1;
        }
        baseAvatarController.removeReferenceCount(concurrentHashMap, str, i10);
    }

    private final void updateCacheSet(FUACompareData compareData) {
        Iterator<T> it = compareData.getSceneRemoveList().iterator();
        while (it.hasNext()) {
            this.mSceneBackgroundSet.remove(Long.valueOf(((FUASceneData) it.next()).getId()));
        }
        Iterator<T> it2 = compareData.getSceneAddList().iterator();
        while (it2.hasNext()) {
            this.mSceneBackgroundSet.add(Long.valueOf(((FUASceneData) it2.next()).getId()));
        }
        for (Map.Entry<Long, Long> entry : compareData.getSceneReplaceMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            long jLongValue2 = entry.getValue().longValue();
            this.mSceneBackgroundSet.remove(Long.valueOf(jLongValue));
            this.mSceneBackgroundSet.add(Long.valueOf(jLongValue2));
        }
        Iterator<Map.Entry<Long, ArrayList<Long>>> it3 = compareData.getSceneUnbindAvatarMap().entrySet().iterator();
        while (it3.hasNext()) {
            Iterator<T> it4 = it3.next().getValue().iterator();
            while (it4.hasNext()) {
                this.mAvatarBackgroundSet.remove(Long.valueOf(((Number) it4.next()).longValue()));
            }
        }
        Iterator<Map.Entry<Long, ArrayList<Long>>> it5 = compareData.getSceneBindAvatarMap().entrySet().iterator();
        while (it5.hasNext()) {
            Iterator<T> it6 = it5.next().getValue().iterator();
            while (it6.hasNext()) {
                this.mAvatarBackgroundSet.add(Long.valueOf(((Number) it6.next()).longValue()));
            }
        }
        for (Map.Entry<Long, Long> entry2 : compareData.getSceneReplaceAvatarMap().entrySet()) {
            long jLongValue3 = entry2.getKey().longValue();
            long jLongValue4 = entry2.getValue().longValue();
            this.mAvatarBackgroundSet.remove(Long.valueOf(jLongValue3));
            this.mAvatarBackgroundSet.add(Long.valueOf(jLongValue4));
        }
        for (Map.Entry<FUBundleData, Integer> entry3 : compareData.getBundleAddMap().entrySet()) {
            FUBundleData key = entry3.getKey();
            addReferenceCount(this.mHandleReferenceCountMap, key.getPath(), entry3.getValue().intValue());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void addSceneBundle(int sceneId, FUBundleData bundle) {
        kotlin.jvm.internal.l.f(bundle, "bundle");
        ArrayList<FUBundleData> arrayList = new ArrayList<>();
        arrayList.add(bundle);
        addSceneBundle(sceneId, arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void applyBindSceneAnimation(int sceneId, FUAnimationBundleData animationData) {
        kotlin.jvm.internal.l.f(animationData, "animationData");
        int bundleHandle = getMBundleManager().getBundleHandle(animationData.getPath());
        if (bundleHandle > 0) {
            FUSDKController.INSTANCE.bindItemsToScene(sceneId, new int[]{bundleHandle});
            applyPlayCameraAnimation(sceneId, animationData);
        }
    }

    public final void applyCompData(FUACompareData compareData, OnExecuteListener listener) throws InterruptedException {
        kotlin.jvm.internal.l.f(compareData, "compareData");
        updateCacheSet(compareData);
        applyCreateBundle(compareData);
        doCompareDataGL(compareData.getDataTime(), new AnonymousClass1(compareData, listener));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void applyCreateAnimationBundle(FUAnimationBundleData animationData) {
        kotlin.jvm.internal.l.f(animationData, "animationData");
        applyCreateAnimationBundle(m.x(animationData));
    }

    public final void applyPlayAvatarAnimation(int instanceId, FUAnimationBundleData animationData) {
        kotlin.jvm.internal.l.f(animationData, "animationData");
        if (animationData.isDefaultNode()) {
            switchLogicNode(instanceId, FULogicNodeEnum.DEFAULT.ordinal());
            this.mCurrentDefaultAnimationMap.put(Integer.valueOf(instanceId), animationData);
        } else if (animationData.isHeadNode()) {
            FUSDKController.INSTANCE.setInstanceAnimationGraphParam(instanceId, "HeadAnimActive", true);
        }
        ArrayList<FUAnimationBundleData> arrayList = new ArrayList<>();
        ArrayList<FUBundleData> arrayList2 = new ArrayList<>();
        getMFUAvatarDataConverter().converterAnimationData(animationData, arrayList2, arrayList);
        FUSDKController.INSTANCE.setInstanceAnimationGraphParam(instanceId, "ItemAnimActive", true ^ arrayList2.isEmpty());
        for (FUAnimationBundleData fUAnimationBundleData : arrayList) {
            int bundleHandle = getMBundleManager().getBundleHandle(fUAnimationBundleData.getPath());
            if (bundleHandle > 0) {
                FUSDKController fUSDKController = FUSDKController.INSTANCE;
                fUSDKController.setInstanceAnimationLogicNodeParam(instanceId, bundleHandle, fUAnimationBundleData.getNodeName(), "nextAnimHandle", bundleHandle);
                fUSDKController.setInstanceAnimationLogicNodeParam(instanceId, bundleHandle, fUAnimationBundleData.getNodeName(), "nextAnimLoop", fUAnimationBundleData.getRepeatable());
                Boolean internalLerp = fUAnimationBundleData.getInternalLerp();
                if (internalLerp != null) {
                    fUSDKController.setInstanceAnimationLogicNodeParam(instanceId, bundleHandle, fUAnimationBundleData.getNodeName(), "internalLerp", internalLerp.booleanValue());
                }
            }
        }
    }

    public final void applyPlayCameraAnimation(int sceneId, FUAnimationBundleData animationData) {
        kotlin.jvm.internal.l.f(animationData, "animationData");
        int bundleHandle = getMBundleManager().getBundleHandle(animationData.getPath());
        if (bundleHandle > 0) {
            FUSDKController fUSDKController = FUSDKController.INSTANCE;
            fUSDKController.setCameraAnimationLogicNodeParam(sceneId, bundleHandle, animationData.getNodeName(), "nextAnimHandle", bundleHandle);
            fUSDKController.setCameraAnimationLogicNodeParam(sceneId, bundleHandle, animationData.getNodeName(), "nextAnimLoop", animationData.getRepeatable());
            Boolean internalLerp = animationData.getInternalLerp();
            if (internalLerp != null) {
                fUSDKController.setCameraAnimationLogicNodeParam(sceneId, bundleHandle, animationData.getNodeName(), "internalLerp", internalLerp.booleanValue());
            }
        }
    }

    public final void applyReplaceAvatarAnimation(long avatarId, int instanceId, List<? extends FUAnimationBundleData> oldAnimations, List<? extends FUAnimationBundleData> newAnimations) {
        kotlin.jvm.internal.l.f(oldAnimations, "oldAnimations");
        kotlin.jvm.internal.l.f(newAnimations, "newAnimations");
        HashSet<FUAnimationBundleData> hashSet = new HashSet<>();
        HashSet<FUBundleData> hashSet2 = new HashSet<>();
        HashSet<FUAnimationBundleData> hashSet3 = new HashSet<>();
        HashSet<FUBundleData> hashSet4 = new HashSet<>();
        applyCompareInstanceAnimations(avatarId, oldAnimations, newAnimations, hashSet2, hashSet, hashSet4, hashSet3);
        applyUnbindInstanceAnimation(instanceId, hashSet4, hashSet3);
        applyBindInstanceAnimation(instanceId, hashSet2, hashSet);
        Iterator<T> it = hashSet4.iterator();
        while (it.hasNext()) {
            destroyBundle(((FUBundleData) it.next()).getPath());
        }
    }

    public final void applyReplaceSceneAnimation(int sceneId, FUAnimationBundleData oldBundle, FUAnimationBundleData newBundle) {
        if (oldBundle != null) {
            applyUnbindSceneAnimation(sceneId, oldBundle);
        }
        if (newBundle != null) {
            applyBindSceneAnimation(sceneId, newBundle);
        }
        if (oldBundle != null) {
            destroyBundle(oldBundle.getPath());
        }
    }

    public final void applySetCustomTexture$lib_core_release(int sceneId, int handle, FUSceneCustomTextureBundleData bundle) {
        kotlin.jvm.internal.l.f(bundle, "bundle");
        FUCustomTexture texture = bundle.getTexture();
        if (texture != null) {
            FUSDKController fUSDKController = FUSDKController.INSTANCE;
            fUSDKController.setBackgroundTextureParams(sceneId, handle, texture.getXSize(), texture.getYSize(), texture.getXOffset(), texture.getYOffset(), bundle.getIsForeground(), bundle.getMode().getType());
            if (texture.getTextureId() > 0) {
                fUSDKController.setBackgroundTextureId(sceneId, handle, texture.getTextureId(), texture.getWidth(), texture.getHeight());
                return;
            }
            if (texture.getTextureId() == 0) {
                fUSDKController.setBackgroundTextureId(sceneId, handle, texture.getTextureId(), texture.getWidth(), texture.getHeight());
            }
            byte[] imageData = texture.getImageData();
            if (imageData != null) {
                fUSDKController.setBackgroundTexture(sceneId, handle, imageData, texture.getWidth(), texture.getHeight());
            }
        }
    }

    public final int createBundle(FUBundleData bundleData) {
        kotlin.jvm.internal.l.f(bundleData, "bundleData");
        return getMBundleManager().loadBundle(bundleData);
    }

    public final void destroyBundle(String path) {
        int bundleHandle;
        kotlin.jvm.internal.l.f(path, "path");
        if (this.mHandleReferenceCountMap.containsKey(path) || (bundleHandle = getMBundleManager().getBundleHandle(path)) <= 0) {
            return;
        }
        getMBundleManager().destroyBundle(bundleHandle);
    }

    public final void doActionAdapter(boolean needBackgroundThread, InterfaceC2906a<s> unit) {
        kotlin.jvm.internal.l.f(unit, "unit");
        if (needBackgroundThread) {
            getMFUAvatarThreadSchedule().queueBackgroundEvent(unit);
        } else {
            getMFUAvatarThreadSchedule().queueGLEvent(unit);
        }
    }

    public final void doActionBackgroundGL(boolean needBackgroundThread, InterfaceC2906a<s> unit) {
        kotlin.jvm.internal.l.f(unit, "unit");
        if (needBackgroundThread) {
            doBackgroundAction(new C18481(unit));
        } else {
            getMFUAvatarThreadSchedule().queueGLEvent(unit);
        }
    }

    public final void doAvatarActionAdapter(long avatarId, boolean needBackgroundThread, l<? super Integer, s> unit) {
        kotlin.jvm.internal.l.f(unit, "unit");
        if (needBackgroundThread) {
            doAvatarActionBackground(avatarId, new C18491(unit));
        } else {
            doAvatarActionGL(avatarId, unit);
        }
    }

    public final void doAvatarActionBackgroundGL(long avatarId, boolean needBackgroundThread, l<? super Integer, s> unit) {
        kotlin.jvm.internal.l.f(unit, "unit");
        if (needBackgroundThread) {
            doBackgroundAction(new C18511(avatarId, unit));
        } else {
            doAvatarActionGL(avatarId, unit);
        }
    }

    public final void doAvatarActionGL(long avatarId, l<? super Integer, s> unit) {
        kotlin.jvm.internal.l.f(unit, "unit");
        doGLThreadAction(new C18521(avatarId, unit));
    }

    public final void doBackgroundAction(InterfaceC2906a<s> unit) {
        kotlin.jvm.internal.l.f(unit, "unit");
        getMFUAvatarThreadSchedule().queueBackgroundEvent(unit);
    }

    public final void doGLThreadAction(InterfaceC2906a<s> unit) {
        kotlin.jvm.internal.l.f(unit, "unit");
        getMFUAvatarThreadSchedule().queueGLEvent(unit);
    }

    public final void doSceneActionAdapter(long sceneId, boolean needBackgroundThread, l<? super Integer, s> unit) {
        kotlin.jvm.internal.l.f(unit, "unit");
        if (needBackgroundThread) {
            doSceneActionBackground(sceneId, new C18541(unit));
        } else {
            doSceneActionGL(sceneId, unit);
        }
    }

    public final void doSceneActionBackgroundGL(long sceneId, boolean needBackgroundThread, l<? super Integer, s> unit) {
        kotlin.jvm.internal.l.f(unit, "unit");
        if (needBackgroundThread) {
            doBackgroundAction(new C18561(sceneId, unit));
        } else {
            doSceneActionGL(sceneId, unit);
        }
    }

    public final void doSceneActionGL(long sceneId, l<? super Integer, s> unit) {
        kotlin.jvm.internal.l.f(unit, "unit");
        doGLThreadAction(new C18571(sceneId, unit));
    }

    public final long getMAvatarControllerTime() {
        return this.mAvatarControllerTime;
    }

    public final ConcurrentHashMap<Long, Integer> getMAvatarIdMap() {
        return this.mAvatarIdMap;
    }

    public final HashMap<Integer, Integer> getMAvatarTestInstanceMap() {
        return this.mAvatarTestInstanceMap;
    }

    public final HashMap<String, Integer> getMAvatarTestSceneMap() {
        return this.mAvatarTestSceneMap;
    }

    public final FUBundleManager getMBundleManager() {
        return (FUBundleManager) this.mBundleManager.getValue();
    }

    public final int getMControllerBundleHandle() {
        return this.mControllerBundleHandle;
    }

    public final AvatarDataConverter getMFUAvatarDataConverter() {
        return (AvatarDataConverter) this.mFUAvatarDataConverter.getValue();
    }

    public final ConcurrentHashMap<String, Integer> getMHandleReferenceCountMap() {
        return this.mHandleReferenceCountMap;
    }

    /* JADX INFO: renamed from: getMProgramBinaryDirectory$lib_core_release, reason: from getter */
    public final String getMProgramBinaryDirectory() {
        return this.mProgramBinaryDirectory;
    }

    public final ConcurrentHashMap<Long, Integer> getMSceneIdMap() {
        return this.mSceneIdMap;
    }

    public final void loadBinaryShaderProgramDirectory(String directory) {
        if (FUVerifyUtils.isBlank(directory)) {
            FUSDKController.INSTANCE.enableBinaryShaderProgram(false);
            return;
        }
        FUSDKController fUSDKController = FUSDKController.INSTANCE;
        fUSDKController.enableBinaryShaderProgram(true);
        kotlin.jvm.internal.l.c(directory);
        fUSDKController.setBinaryShaderProgramDirectory(directory);
    }

    public final int loadBundleAndReference(FUBundleData bundleData) {
        kotlin.jvm.internal.l.f(bundleData, "bundleData");
        int iCreateBundle = createBundle(bundleData);
        addReferenceCount$default(this, this.mHandleReferenceCountMap, bundleData.getPath(), 0, 4, null);
        return iCreateBundle;
    }

    public final void loadControllerBundle(FUBundleData bundleData) {
        kotlin.jvm.internal.l.f(bundleData, "bundleData");
        int iCreateBundle = createBundle(bundleData);
        if (iCreateBundle > 0) {
            getMBundleManager().bindControllerBundle(iCreateBundle, false);
            this.mControllerBundleHandle = iCreateBundle;
            loadBinaryShaderProgramDirectory(this.mProgramBinaryDirectory);
        } else {
            getMBundleManager().unbindAndDestroyControllerBundle(this.mControllerBundleHandle);
            this.mControllerBundleHandle = -1;
            StringBuilder sbG = Mf.f.g(iCreateBundle, "loadControllerBundle failed handle:", "  path:");
            sbG.append(bundleData.getPath());
            FULogger.e(TAG, sbG.toString());
        }
    }

    public final void release$lib_core_release() {
        this.mAvatarControllerTime = System.currentTimeMillis();
        if (this.mControllerBundleHandle <= 0) {
            return;
        }
        if (!getMFUAvatarThreadSchedule().isBackgroundThreadStart()) {
            releaseControllerSource();
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        doBackgroundAction(new BaseAvatarController$release$1(this, countDownLatch));
        countDownLatch.await();
        getMFUAvatarThreadSchedule().releaseThread();
    }

    public final void removeReferenceCount(ConcurrentHashMap<String, Integer> cacheMap, String key, int count) {
        kotlin.jvm.internal.l.f(cacheMap, "cacheMap");
        kotlin.jvm.internal.l.f(key, "key");
        this.mReferenceLock.lock();
        Integer num = cacheMap.get(key);
        if (num != null) {
            if (kotlin.jvm.internal.l.h(num.intValue(), count) > 0) {
                cacheMap.put(key, Integer.valueOf(num.intValue() - count));
            } else {
                cacheMap.remove(key);
            }
        }
        this.mReferenceLock.unlock();
    }

    public final void removeSceneBundle(int sceneId, FUBundleData bundle) {
        kotlin.jvm.internal.l.f(bundle, "bundle");
        int bundleHandle = getMBundleManager().getBundleHandle(bundle.getPath());
        removeReferenceCount$default(this, this.mHandleReferenceCountMap, bundle.getPath(), 0, 4, null);
        if (bundleHandle > 0) {
            FUSDKController.INSTANCE.unbindItemsFromScene(sceneId, new int[]{bundleHandle});
        }
        destroyBundle(bundle.getPath());
    }

    public final void replaceSceneBundle(int sceneId, FUBundleData oldBundle, FUBundleData newBundle) {
        kotlin.jvm.internal.l.f(oldBundle, "oldBundle");
        kotlin.jvm.internal.l.f(newBundle, "newBundle");
        int bundleHandle = getMBundleManager().getBundleHandle(oldBundle.getPath());
        if (bundleHandle > 0) {
            removeReferenceCount$default(this, this.mHandleReferenceCountMap, oldBundle.getPath(), 0, 4, null);
            FUSDKController.INSTANCE.unbindItemsFromScene(sceneId, new int[]{bundleHandle});
        }
        int bundleHandle2 = getMBundleManager().getBundleHandle(newBundle.getPath());
        if (bundleHandle2 > 0) {
            FUSDKController.INSTANCE.bindItemsToScene(sceneId, new int[]{bundleHandle2});
            if (newBundle instanceof FUSceneCustomTextureBundleData) {
                applySetCustomTexture$lib_core_release(sceneId, bundleHandle2, (FUSceneCustomTextureBundleData) newBundle);
            }
            destroyBundle(oldBundle.getPath());
        }
    }

    public final void setMAvatarControllerTime(long j10) {
        this.mAvatarControllerTime = j10;
    }

    public final void setMControllerBundleHandle(int i10) {
        this.mControllerBundleHandle = i10;
    }

    public final void setMProgramBinaryDirectory$lib_core_release(String str) {
        this.mProgramBinaryDirectory = str;
    }

    public final void switchLogicNode(int instanceId, int nodeIndex) {
        FUSDKController fUSDKController = FUSDKController.INSTANCE;
        fUSDKController.setInstanceAnimationGraphParam(instanceId, "BaseBlendNodeActiveIndex", nodeIndex);
        FUAnimationBundleData fUAnimationBundleData = this.mCurrentDefaultAnimationMap.get(Integer.valueOf(instanceId));
        if (fUAnimationBundleData != null) {
            ArrayList<FUBundleData> arrayList = new ArrayList<>();
            getMFUAvatarDataConverter().converterAnimationData(fUAnimationBundleData, arrayList, new ArrayList<>());
            fUSDKController.setInstanceAnimationGraphParam(instanceId, "ItemAnimActive", nodeIndex == 0 && !arrayList.isEmpty());
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                int bundleHandle = getMBundleManager().getBundleHandle(((FUBundleData) it.next()).getPath());
                if (bundleHandle > 0) {
                    FUSDKController.INSTANCE.enableInstanceSingleMeshVisible(instanceId, bundleHandle, nodeIndex == 0);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void applyCreateAnimationBundle(List<? extends FUAnimationBundleData> animationData) {
        kotlin.jvm.internal.l.f(animationData, "animationData");
        HashSet hashSet = new HashSet();
        for (FUAnimationBundleData fUAnimationBundleData : animationData) {
            ArrayList<FUBundleData> arrayList = new ArrayList<>();
            ArrayList<FUAnimationBundleData> arrayList2 = new ArrayList<>();
            getMFUAvatarDataConverter().converterAnimationData(fUAnimationBundleData, arrayList, arrayList2);
            arrayList.addAll(arrayList2);
            for (FUBundleData fUBundleData : arrayList) {
                hashSet.add(fUBundleData);
                addReferenceCount$default(this, this.mHandleReferenceCountMap, fUBundleData.getPath(), 0, 4, null);
            }
        }
        CountDownLatch countDownLatch = new CountDownLatch(hashSet.size());
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            getMFUAvatarThreadSchedule().queueThreadPoolEvent(new BaseAvatarController$applyCreateAnimationBundle$$inlined$forEach$lambda$1((FUBundleData) it.next(), this, countDownLatch));
        }
        countDownLatch.await();
    }

    private final void addSceneBundle(int sceneId, ArrayList<FUBundleData> bundleList) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (FUBundleData fUBundleData : bundleList) {
            int bundleHandle = getMBundleManager().getBundleHandle(fUBundleData.getPath());
            if (bundleHandle > 0) {
                arrayList.add(Integer.valueOf(bundleHandle));
                if (fUBundleData instanceof FUSceneCustomTextureBundleData) {
                    map.put(Integer.valueOf(bundleHandle), fUBundleData);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            FUSDKController.INSTANCE.bindItemsToScene(sceneId, u.r0(arrayList));
        }
        for (Map.Entry entry : map.entrySet()) {
            applySetCustomTexture$lib_core_release(sceneId, ((Number) entry.getKey()).intValue(), (FUSceneCustomTextureBundleData) entry.getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyBindSceneAnimation(FUACompareData compareData) {
        for (Map.Entry<Long, ArrayList<FUAnimationBundleData>> entry : compareData.getSceneBindAnimationMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            ArrayList<FUAnimationBundleData> value = entry.getValue();
            Integer num = this.mSceneIdMap.get(Long.valueOf(jLongValue));
            if (num != null) {
                Iterator<T> it = value.iterator();
                while (it.hasNext()) {
                    applyBindSceneAnimation(num.intValue(), (FUAnimationBundleData) it.next());
                }
            }
        }
    }

    private final void applyUnbindInstanceAnimation(int instanceId, HashSet<FUBundleData> animations, HashSet<FUAnimationBundleData> animationParams) {
        Iterator<T> it = animationParams.iterator();
        while (it.hasNext()) {
            removeDefaultAnimationCache(instanceId, (FUAnimationBundleData) it.next());
        }
        ArrayList arrayList = new ArrayList();
        for (FUBundleData fUBundleData : animations) {
            int bundleHandle = getMBundleManager().getBundleHandle(fUBundleData.getPath());
            if (bundleHandle > 0) {
                arrayList.add(Integer.valueOf(bundleHandle));
            }
            if (animationParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
            }
            if ((animationParams instanceof InterfaceC2980a) && !(animationParams instanceof InterfaceC2981b)) {
                H.f(animationParams, "kotlin.collections.MutableCollection");
                throw null;
            }
            animationParams.remove(fUBundleData);
        }
        for (FUAnimationBundleData fUAnimationBundleData : animationParams) {
            int bundleHandle2 = getMBundleManager().getBundleHandle(fUAnimationBundleData.getPath());
            if (bundleHandle2 > 0) {
                FUSDKController.INSTANCE.removeInstanceAnimationLogicNode(instanceId, bundleHandle2, fUAnimationBundleData.getNodeName());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        FUSDKController.INSTANCE.unbindItemsFromInstance(instanceId, u.r0(arrayList));
    }

    private final void applyUnbindSceneAnimation(int sceneId, FUAnimationBundleData animationData) {
        int bundleHandle = getMBundleManager().getBundleHandle(animationData.getPath());
        if (bundleHandle > 0) {
            FUSDKController.INSTANCE.unbindItemsFromScene(sceneId, new int[]{bundleHandle});
        }
        removeReferenceCount$default(this, this.mHandleReferenceCountMap, animationData.getPath(), 0, 4, null);
    }

    public final void applyBindAvatarBundle(int instanceId, List<? extends FUBundleData> bundleData) {
        kotlin.jvm.internal.l.f(bundleData, "bundleData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        for (FUBundleData fUBundleData : bundleData) {
            int bundleHandle = getMBundleManager().getBundleHandle(fUBundleData.getPath());
            if (bundleHandle > 0) {
                if (FUVerifyUtils.isBlank(fUBundleData.getSlot())) {
                    arrayList.add(Integer.valueOf(bundleHandle));
                } else if (p.Q(fUBundleData.getPath(), priorityItemsKey, false)) {
                    arrayList4.add(Integer.valueOf(bundleHandle));
                    String slot = fUBundleData.getSlot();
                    kotlin.jvm.internal.l.c(slot);
                    arrayList5.add(slot);
                } else {
                    arrayList2.add(Integer.valueOf(bundleHandle));
                    String slot2 = fUBundleData.getSlot();
                    kotlin.jvm.internal.l.c(slot2);
                    arrayList3.add(slot2);
                }
            }
        }
        if (!arrayList4.isEmpty()) {
            FUSDKController fUSDKController = FUSDKController.INSTANCE;
            int[] iArrR0 = u.r0(arrayList4);
            Object[] array = arrayList5.toArray(new String[0]);
            if (array != null) {
                fUSDKController.bindItemsWithSlotToInstance(instanceId, iArrR0, (String[]) array);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
        }
        if (!arrayList.isEmpty()) {
            FUSDKController.INSTANCE.bindItemsToInstance(instanceId, u.r0(arrayList));
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        FUSDKController fUSDKController2 = FUSDKController.INSTANCE;
        int[] iArrR02 = u.r0(arrayList2);
        Object[] array2 = arrayList3.toArray(new String[0]);
        if (array2 != null) {
            fUSDKController2.bindItemsWithSlotToInstance(instanceId, iArrR02, (String[]) array2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public final void applyUnbindAvatarBundle(int instanceId, List<? extends FUBundleData> bundleData) {
        kotlin.jvm.internal.l.f(bundleData, "bundleData");
        ArrayList arrayList = new ArrayList();
        List<? extends FUBundleData> list = bundleData;
        for (FUBundleData fUBundleData : list) {
            int bundleHandle = getMBundleManager().getBundleHandle(fUBundleData.getPath());
            removeReferenceCount$default(this, this.mHandleReferenceCountMap, fUBundleData.getPath(), 0, 4, null);
            if (bundleHandle > 0) {
                arrayList.add(Integer.valueOf(bundleHandle));
            }
        }
        if (!arrayList.isEmpty()) {
            FUSDKController.INSTANCE.unbindItemsFromInstance(instanceId, u.r0(arrayList));
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            destroyBundle(((FUBundleData) it.next()).getPath());
        }
    }

    private final void applyCompareInstanceAnimations(long avatarId, List<? extends FUAnimationBundleData> oldAnimations, List<? extends FUAnimationBundleData> newAnimations, HashSet<FUBundleData> bindAnimations, HashSet<FUAnimationBundleData> bindAnimationsParam, HashSet<FUBundleData> unbindAnimations, HashSet<FUAnimationBundleData> unbindAnimationsParam) {
        for (FUAnimationBundleData fUAnimationBundleData : newAnimations) {
            ArrayList<FUBundleData> arrayList = new ArrayList<>();
            ArrayList<FUAnimationBundleData> arrayList2 = new ArrayList<>();
            getMFUAvatarDataConverter().converterAnimationData(fUAnimationBundleData, arrayList, arrayList2);
            arrayList.addAll(arrayList2);
            bindAnimationsParam.addAll(arrayList2);
            for (FUBundleData fUBundleData : arrayList) {
                if (getReferenceCount(this.mAvatarAnimationReferenceCountMap, avatarId + NameUtil.USCORE + fUBundleData.getPath()) == 0) {
                    bindAnimations.add(fUBundleData);
                }
                addReferenceCount$default(this, this.mAvatarAnimationReferenceCountMap, avatarId + NameUtil.USCORE + fUBundleData.getPath(), 0, 4, null);
            }
        }
        for (FUAnimationBundleData fUAnimationBundleData2 : oldAnimations) {
            ArrayList<FUBundleData> arrayList3 = new ArrayList<>();
            ArrayList<FUAnimationBundleData> arrayList4 = new ArrayList<>();
            getMFUAvatarDataConverter().converterAnimationData(fUAnimationBundleData2, arrayList3, arrayList4);
            arrayList3.addAll(arrayList4);
            unbindAnimationsParam.addAll(arrayList4);
            for (FUBundleData fUBundleData2 : arrayList3) {
                removeReferenceCount$default(this, this.mAvatarAnimationReferenceCountMap, avatarId + NameUtil.USCORE + fUBundleData2.getPath(), 0, 4, null);
                removeReferenceCount$default(this, this.mHandleReferenceCountMap, fUBundleData2.getPath(), 0, 4, null);
                if (getReferenceCount(this.mAvatarAnimationReferenceCountMap, avatarId + NameUtil.USCORE + fUBundleData2.getPath()) == 0) {
                    unbindAnimations.add(fUBundleData2);
                }
            }
        }
    }
}
