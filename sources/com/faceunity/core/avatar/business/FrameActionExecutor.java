package com.faceunity.core.avatar.business;

import A.N2;
import V1.A;
import We.f;
import We.h;
import We.s;
import com.faceunity.core.avatar.control.AvatarController;
import com.faceunity.core.avatar.entity.FUACompareData;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.avatar.model.Scene;
import com.faceunity.core.avatar.scene.ProcessorConfig;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.entity.FUAvatarFixModeTransScale;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUColorRGBData;
import com.faceunity.core.entity.FUCoordinate3DData;
import com.faceunity.core.entity.FUEmotionBundleData;
import com.faceunity.core.entity.FULogicNodeSwitchEnum;
import com.faceunity.core.entity.FUSceneCustomTextureBundleData;
import com.faceunity.core.enumeration.FUAIFaceProcessorTypeEnum;
import com.faceunity.core.enumeration.FUAIHumanAvatarFollowModeEnum;
import com.faceunity.core.enumeration.FUAIHumanProcessorTypeEnum;
import com.faceunity.toolbox.utils.FULogger;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.onetrack.b.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bN\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u008c\u00022\u00020\u0001:\u0002\u008c\u0002B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ%\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u0017J\u001d\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0014¢\u0006\u0004\b\u001c\u0010\u0017J\u001d\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u0013J\u001d\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u0013J\u001d\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001f\u0010\u0013J\u001d\u0010 \u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b \u0010\u0013J\u001d\u0010!\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b!\u0010\u0013J\u001d\u0010$\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u001d\u0010&\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b&\u0010\u0013J\u001d\u0010'\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b'\u0010\u0013J%\u0010+\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(¢\u0006\u0004\b+\u0010,J\u001d\u0010/\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u00102\u001a\u0004\u0018\u000101¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u00102\u001a\u0004\u0018\u000101¢\u0006\u0004\b9\u00104J\u001d\u0010:\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b:\u0010\u0013J\u001d\u0010=\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>J\u001d\u0010?\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b?\u0010\u0013J\u001f\u0010@\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u00102\u001a\u0004\u0018\u000101¢\u0006\u0004\b@\u00104J%\u0010D\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020A¢\u0006\u0004\bD\u0010EJ\u0015\u0010F\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\bF\u0010GJ%\u0010J\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010H\u001a\u00020A2\u0006\u0010I\u001a\u00020;¢\u0006\u0004\bJ\u0010KJ%\u0010J\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010H\u001a\u00020A2\u0006\u0010I\u001a\u00020\u0014¢\u0006\u0004\bJ\u0010LJ%\u0010J\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010H\u001a\u00020A2\u0006\u0010I\u001a\u00020\u0010¢\u0006\u0004\bJ\u0010MJ%\u0010J\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010H\u001a\u00020A2\u0006\u0010I\u001a\u00020A¢\u0006\u0004\bJ\u0010EJ\u001f\u0010P\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010O\u001a\u0004\u0018\u00010N¢\u0006\u0004\bP\u0010QJ\u001d\u0010R\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\bR\u0010\u0013J\u001d\u0010T\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010S\u001a\u00020\u0014¢\u0006\u0004\bT\u0010\u0017J\u0015\u0010U\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\bU\u0010GJ\u001d\u0010V\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\bV\u0010\u0013J%\u0010Y\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u00142\u0006\u0010X\u001a\u00020\u0014¢\u0006\u0004\bY\u0010ZJ\u001d\u0010\\\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010[\u001a\u00020\u0014¢\u0006\u0004\b\\\u0010\u0017J\u001d\u0010]\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b]\u0010\u0013J\u001d\u0010^\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b^\u0010\u0013J\u001d\u0010_\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b_\u0010\u0013J\u001d\u0010a\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010`\u001a\u000201¢\u0006\u0004\ba\u0010bJ#\u0010a\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010d\u001a\b\u0012\u0004\u0012\u0002010c¢\u0006\u0004\ba\u0010eJ\u001d\u0010f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010`\u001a\u000201¢\u0006\u0004\bf\u0010bJ)\u0010i\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010g\u001a\u0004\u0018\u0001012\b\u0010h\u001a\u0004\u0018\u000101¢\u0006\u0004\bi\u0010jJ1\u0010i\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010k\u001a\b\u0012\u0004\u0012\u0002010c2\f\u0010l\u001a\b\u0012\u0004\u0012\u0002010c¢\u0006\u0004\bi\u0010mJ%\u0010n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020A¢\u0006\u0004\bn\u0010oJ\u0015\u0010p\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\bp\u0010qJ\u001d\u0010t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010s\u001a\u00020r¢\u0006\u0004\bt\u0010uJ%\u0010v\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010H\u001a\u00020A2\u0006\u0010I\u001a\u00020;¢\u0006\u0004\bv\u0010wJ%\u0010v\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010H\u001a\u00020A2\u0006\u0010I\u001a\u00020\u0014¢\u0006\u0004\bv\u0010xJ%\u0010v\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010H\u001a\u00020A2\u0006\u0010I\u001a\u00020\u0010¢\u0006\u0004\bv\u0010yJ%\u0010v\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010H\u001a\u00020A2\u0006\u0010I\u001a\u00020A¢\u0006\u0004\bv\u0010oJ\u001d\u0010z\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bz\u0010{J\u001d\u0010|\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010O\u001a\u00020N¢\u0006\u0004\b|\u0010{J\u0015\u0010}\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b}\u0010qJ,\u0010\u0080\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010~\u001a\u0004\u0018\u00010N2\b\u0010\u007f\u001a\u0004\u0018\u00010N¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001f\u0010\u0082\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010O\u001a\u00020N¢\u0006\u0005\b\u0082\u0001\u0010{J\"\u0010\u0082\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0084\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b\u0082\u0001\u0010\u0085\u0001J\u0017\u0010\u0086\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0005\b\u0086\u0001\u0010qJ\u0017\u0010\u0087\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0005\b\u0087\u0001\u0010qJ\u0017\u0010\u0088\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0005\b\u0088\u0001\u0010qJ\u0017\u0010\u0089\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0005\b\u0089\u0001\u0010qJ\"\u0010\u008c\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u008b\u0001\u001a\u00030\u008a\u0001¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\"\u0010\u0090\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u008f\u0001\u001a\u00030\u008e\u0001¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J+\u0010\u0090\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u008f\u0001\u001a\u00030\u008e\u00012\u0007\u0010\u0092\u0001\u001a\u00020;¢\u0006\u0006\b\u0090\u0001\u0010\u0093\u0001J!\u0010\u0095\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010\u0094\u0001\u001a\u00020\u0014¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J*\u0010\u0095\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010\u0094\u0001\u001a\u00020\u00142\u0007\u0010\u0092\u0001\u001a\u00020;¢\u0006\u0006\b\u0095\u0001\u0010\u0097\u0001J!\u0010\u0099\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010\u0098\u0001\u001a\u00020\u0014¢\u0006\u0006\b\u0099\u0001\u0010\u0096\u0001J!\u0010\u009a\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010\u0098\u0001\u001a\u00020\u0014¢\u0006\u0006\b\u009a\u0001\u0010\u0096\u0001J \u0010\u009b\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001JN\u0010£\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010\u009d\u0001\u001a\u00020\u00142\u0007\u0010\u009e\u0001\u001a\u00020\u00142\u0007\u0010\u009f\u0001\u001a\u00020\u00142\u0007\u0010 \u0001\u001a\u00020\u00142\u0007\u0010¡\u0001\u001a\u00020\u00142\u0007\u0010¢\u0001\u001a\u00020\u0014¢\u0006\u0006\b£\u0001\u0010¤\u0001J*\u0010§\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010¥\u0001\u001a\u00020\u00142\u0007\u0010¦\u0001\u001a\u00020\u0014¢\u0006\u0006\b§\u0001\u0010¨\u0001JN\u0010\u00ad\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010¥\u0001\u001a\u00020\u00142\u0007\u0010¦\u0001\u001a\u00020\u00142\u0007\u0010©\u0001\u001a\u00020\u00142\u0007\u0010ª\u0001\u001a\u00020\u00142\u0007\u0010«\u0001\u001a\u00020\u00142\u0007\u0010¬\u0001\u001a\u00020\u0014¢\u0006\u0006\b\u00ad\u0001\u0010¤\u0001JE\u0010¯\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010®\u0001\u001a\u00020\u00142\u0007\u0010©\u0001\u001a\u00020\u00142\u0007\u0010ª\u0001\u001a\u00020\u00142\u0007\u0010«\u0001\u001a\u00020\u00142\u0007\u0010¬\u0001\u001a\u00020\u0014¢\u0006\u0006\b¯\u0001\u0010°\u0001J \u0010±\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0006\b±\u0001\u0010\u009c\u0001J!\u0010³\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010²\u0001\u001a\u00020-¢\u0006\u0006\b³\u0001\u0010´\u0001J!\u0010µ\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010²\u0001\u001a\u00020-¢\u0006\u0006\bµ\u0001\u0010´\u0001J!\u0010·\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010¶\u0001\u001a\u00020-¢\u0006\u0006\b·\u0001\u0010´\u0001J*\u0010º\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010¸\u0001\u001a\u00020A2\u0007\u0010¹\u0001\u001a\u000205¢\u0006\u0006\bº\u0001\u0010»\u0001J*\u0010¼\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010¸\u0001\u001a\u00020A2\u0007\u0010¹\u0001\u001a\u000205¢\u0006\u0006\b¼\u0001\u0010»\u0001J)\u0010¾\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010¸\u0001\u001a\u00020A2\u0007\u0010½\u0001\u001a\u00020\u0014¢\u0006\u0005\b¾\u0001\u0010xJ)\u0010À\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010¿\u0001\u001a\u00020A2\u0007\u0010½\u0001\u001a\u00020\u0014¢\u0006\u0005\bÀ\u0001\u0010xJ \u0010Á\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0006\bÁ\u0001\u0010\u009c\u0001J \u0010Â\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0006\bÂ\u0001\u0010\u009c\u0001J#\u0010Ä\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\t\b\u0002\u0010Ã\u0001\u001a\u00020\u0010¢\u0006\u0006\bÄ\u0001\u0010\u009c\u0001J#\u0010Å\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\t\b\u0002\u0010Ã\u0001\u001a\u00020\u0010¢\u0006\u0006\bÅ\u0001\u0010\u009c\u0001J(\u0010Æ\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00102\u001a\u0002012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J \u0010È\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0006\bÈ\u0001\u0010\u009c\u0001J2\u0010Ë\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010[\u001a\u00020\u00142\u0007\u0010É\u0001\u001a\u00020\u00142\u0007\u0010Ê\u0001\u001a\u00020\u0014¢\u0006\u0006\bË\u0001\u0010Ì\u0001J \u0010Í\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0006\bÍ\u0001\u0010\u009c\u0001J)\u0010Î\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010¿\u0001\u001a\u00020A2\u0007\u0010½\u0001\u001a\u00020\u0014¢\u0006\u0005\bÎ\u0001\u0010xJ*\u0010Ñ\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010Ï\u0001\u001a\u00020\u00142\u0007\u0010Ð\u0001\u001a\u00020\u0014¢\u0006\u0006\bÑ\u0001\u0010¨\u0001JN\u0010Ø\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010Ò\u0001\u001a\u00020\u00142\u0007\u0010Ó\u0001\u001a\u00020\u00142\u0007\u0010Ô\u0001\u001a\u00020\u00142\u0007\u0010Õ\u0001\u001a\u00020\u00142\u0007\u0010Ö\u0001\u001a\u00020\u00142\u0007\u0010×\u0001\u001a\u00020\u0014¢\u0006\u0006\bØ\u0001\u0010¤\u0001J!\u0010Ú\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010Ù\u0001\u001a\u00020;¢\u0006\u0006\bÚ\u0001\u0010Û\u0001J \u0010Ü\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0006\bÜ\u0001\u0010\u009c\u0001J\"\u0010ß\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010Þ\u0001\u001a\u00030Ý\u0001¢\u0006\u0006\bß\u0001\u0010à\u0001J\"\u0010ã\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010â\u0001\u001a\u00030á\u0001¢\u0006\u0006\bã\u0001\u0010ä\u0001J\"\u0010ç\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010æ\u0001\u001a\u00030å\u0001¢\u0006\u0006\bç\u0001\u0010è\u0001J\"\u0010ë\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010ê\u0001\u001a\u00030é\u0001¢\u0006\u0006\bë\u0001\u0010ì\u0001J!\u0010î\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010í\u0001\u001a\u00020-¢\u0006\u0006\bî\u0001\u0010´\u0001J \u0010ï\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0006\bï\u0001\u0010\u009c\u0001J \u0010ð\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0006\bð\u0001\u0010\u009c\u0001J!\u0010ñ\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010Ê\u0001\u001a\u00020\u0014¢\u0006\u0006\bñ\u0001\u0010\u0096\u0001JH\u0010÷\u0001\u001a.\u0012\u0004\u0012\u00020A\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\b0õ\u00010ô\u0001j\u0016\u0012\u0004\u0012\u00020A\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\b0õ\u0001`ö\u00012\b\u0010ó\u0001\u001a\u00030ò\u0001H\u0002¢\u0006\u0006\b÷\u0001\u0010ø\u0001JH\u0010ú\u0001\u001a.\u0012\u0004\u0012\u00020A\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\b0õ\u00010ô\u0001j\u0016\u0012\u0004\u0012\u00020A\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\b0õ\u0001`ö\u00012\b\u0010ù\u0001\u001a\u00030ò\u0001H\u0002¢\u0006\u0006\bú\u0001\u0010ø\u0001J!\u0010û\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010O\u001a\u00020NH\u0002¢\u0006\u0005\bû\u0001\u0010{J$\u0010û\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0084\u0001\u001a\u00030\u0083\u0001H\u0002¢\u0006\u0006\bû\u0001\u0010\u0085\u0001R!\u0010\u0081\u0002\u001a\u00030ü\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bý\u0001\u0010þ\u0001\u001a\u0006\bÿ\u0001\u0010\u0080\u0002R!\u0010\u0086\u0002\u001a\u00030\u0082\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0083\u0002\u0010þ\u0001\u001a\u0006\b\u0084\u0002\u0010\u0085\u0002R \u0010\u0088\u0002\u001a\u00030\u0087\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0088\u0002\u0010\u0089\u0002\u001a\u0006\b\u008a\u0002\u0010\u008b\u0002¨\u0006\u008d\u0002"}, d2 = {"Lcom/faceunity/core/avatar/business/FrameActionExecutor;", "", "<init>", "()V", "Lcom/faceunity/core/avatar/model/Scene;", "scene", "Lcom/faceunity/core/avatar/model/Avatar;", "avatar", "LWe/s;", "addAvatar", "(Lcom/faceunity/core/avatar/model/Scene;Lcom/faceunity/core/avatar/model/Avatar;)V", "removeAvatar", "oldAvatar", "newAvatar", "replaceAvatar", "(Lcom/faceunity/core/avatar/model/Scene;Lcom/faceunity/core/avatar/model/Avatar;Lcom/faceunity/core/avatar/model/Avatar;)V", "", "enable", "setSceneCameraEnableRenderCamera", "(Lcom/faceunity/core/avatar/model/Scene;Z)V", "", "fov", "setSceneCameraProjectionMatrixFov", "(Lcom/faceunity/core/avatar/model/Scene;F)V", "setSceneCameraProjectionMatrixOrthoSize", "near", "setSceneCameraProjectionMatrixZnear", "far", "setSceneCameraProjectionMatrixZfar", "setSceneProcessorEnableARModel", "setSceneProcessorEnableHumanProcessor", "setSceneProcessorEnableFaceProcessor", "setSceneProcessorEnableFaceProcessorTransitionWhenLostFace", "setSceneProcessorEnableFaceProcessorTransitionWhenDetectFace", "Lcom/faceunity/core/avatar/scene/ProcessorConfig$TrackScene;", "trackConfig", "setSceneProcessorTrackScene", "(Lcom/faceunity/core/avatar/model/Scene;Lcom/faceunity/core/avatar/scene/ProcessorConfig$TrackScene;)V", "setSceneProcessorEnableDynamicBone", "setSceneProcessorEnableRiggingBVHInputProcessor", "", "bvhHeaderBuffer", "retargetMappingBuffer", "setSceneProcessorRiggingBVHInputProcessorConfig", "(Lcom/faceunity/core/avatar/model/Scene;[B[B)V", "", "motionFrameBuffer", "setSceneProcessorRiggingBVHInputProcessorMotionFrame", "(Lcom/faceunity/core/avatar/model/Scene;[F)V", "Lcom/faceunity/core/entity/FUBundleData;", "bundle", "setSceneBackgroundBundle", "(Lcom/faceunity/core/avatar/model/Scene;Lcom/faceunity/core/entity/FUBundleData;)V", "Lcom/faceunity/core/entity/FUColorRGBData;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "setSceneBackgroundColor", "(Lcom/faceunity/core/avatar/model/Scene;Lcom/faceunity/core/entity/FUColorRGBData;)V", "setSceneForegroundBundle", "setSceneShadowEnableShadow", "", a.d, "setSceneShadowPCFLevel", "(Lcom/faceunity/core/avatar/model/Scene;I)V", "setSceneLightingEnableLowQualityLighting", "setSceneLightingBundle", "", "graphJson", "logicJson", "setSceneAnimationGraphAndLogic", "(Lcom/faceunity/core/avatar/model/Scene;Ljava/lang/String;Ljava/lang/String;)V", "clearSceneAnimationGraphAndLogic", "(Lcom/faceunity/core/avatar/model/Scene;)V", "paramName", "paramValue", "setAnimationGraphParam", "(Lcom/faceunity/core/avatar/model/Scene;Ljava/lang/String;I)V", "(Lcom/faceunity/core/avatar/model/Scene;Ljava/lang/String;F)V", "(Lcom/faceunity/core/avatar/model/Scene;Ljava/lang/String;Z)V", "Lcom/faceunity/core/entity/FUAnimationBundleData;", "animation", "setSceneCameraAnimation", "(Lcom/faceunity/core/avatar/model/Scene;Lcom/faceunity/core/entity/FUAnimationBundleData;)V", "setSceneBusinessConfigEnableSetAnimationTime", "time", "setSceneBusinessConfigAnimationDeltaTime", "setSceneBusinessConfigResetAnimationTime", "setSceneBusinessConfigEnableGroundReflection", "maxTransparency", "maxDistance", "setSceneBusinessConfigGroundReflectionParameters", "(Lcom/faceunity/core/avatar/model/Scene;FF)V", "height", "setSceneBusinessConfigGroundReflectionHeight", "setSceneBusinessConfigEnableHDRRGBA16F", "setSceneBusinessConfigEnableTrigger", "setSceneBusinessConfigEnableRender", "component", "addAvatarComponent", "(Lcom/faceunity/core/avatar/model/Avatar;Lcom/faceunity/core/entity/FUBundleData;)V", "", "components", "(Lcom/faceunity/core/avatar/model/Avatar;Ljava/util/List;)V", "removeAvatarComponent", "oldComponent", "newComponent", "replaceAvatarComponent", "(Lcom/faceunity/core/avatar/model/Avatar;Lcom/faceunity/core/entity/FUBundleData;Lcom/faceunity/core/entity/FUBundleData;)V", "oldComponents", "newComponents", "(Lcom/faceunity/core/avatar/model/Avatar;Ljava/util/List;Ljava/util/List;)V", "setAvatarAnimationGraphAndLogic", "(Lcom/faceunity/core/avatar/model/Avatar;Ljava/lang/String;Ljava/lang/String;)V", "clearAvatarAnimationGraphAndLogic", "(Lcom/faceunity/core/avatar/model/Avatar;)V", "Lcom/faceunity/core/entity/FULogicNodeSwitchEnum;", "logicNode", "switchAvatarAnimationGraphLogicNode", "(Lcom/faceunity/core/avatar/model/Avatar;Lcom/faceunity/core/entity/FULogicNodeSwitchEnum;)V", "setAvatarAnimationGraphParam", "(Lcom/faceunity/core/avatar/model/Avatar;Ljava/lang/String;I)V", "(Lcom/faceunity/core/avatar/model/Avatar;Ljava/lang/String;F)V", "(Lcom/faceunity/core/avatar/model/Avatar;Ljava/lang/String;Z)V", "addAvatarAnimation", "(Lcom/faceunity/core/avatar/model/Avatar;Lcom/faceunity/core/entity/FUAnimationBundleData;)V", "removeAvatarAnimation", "removeAvatarAllAnimations", "oldAnimation", "newAnimation", "replaceAvatarAnimation", "(Lcom/faceunity/core/avatar/model/Avatar;Lcom/faceunity/core/entity/FUAnimationBundleData;Lcom/faceunity/core/entity/FUAnimationBundleData;)V", "playAvatarAnimation", "Lcom/faceunity/core/entity/FUEmotionBundleData;", "emotion", "(Lcom/faceunity/core/avatar/model/Avatar;Lcom/faceunity/core/entity/FUEmotionBundleData;)V", "startAvatarCurrentAnimation", "pauseAvatarCurrentAnimation", "stopAvatarCurrentAnimation", "resetAvatarCurrentAnimation", "", "animArray", "setAvatarAnimationUVAnimArray", "(Lcom/faceunity/core/avatar/model/Avatar;[I)V", "Lcom/faceunity/core/entity/FUCoordinate3DData;", "position", "setAvatarTransFormPosition", "(Lcom/faceunity/core/avatar/model/Avatar;Lcom/faceunity/core/entity/FUCoordinate3DData;)V", "frameCount", "(Lcom/faceunity/core/avatar/model/Avatar;Lcom/faceunity/core/entity/FUCoordinate3DData;I)V", "rotate", "setAvatarTransFormRotate", "(Lcom/faceunity/core/avatar/model/Avatar;F)V", "(Lcom/faceunity/core/avatar/model/Avatar;FI)V", "delta", "setAvatarTransFormScaleDelta", "setAvatarTransFormTranslateDelta", "setAvatarTransFormEnableRotateWithoutAnimationTranslation", "(Lcom/faceunity/core/avatar/model/Avatar;Z)V", "minX", "minY", "minZ", "maxX", "maxY", "maxZ", "setAvatarTransFormTargetPositionRange", "(Lcom/faceunity/core/avatar/model/Avatar;FFFFFF)V", "deltaX", "deltaY", "setAvatarDelatTranslationFromDeltaScreenCoord", "(Lcom/faceunity/core/avatar/model/Avatar;FF)V", "xMinOffset", "yMinOffset", "xMaxOffset", "yMaxOffset", "setAvatarDelatTranslationFromDeltaScreenCoordWithLimit", "value", "setAvatarTranslationZWithLimit", "(Lcom/faceunity/core/avatar/model/Avatar;FFFFF)V", "setAvatarBlendShapeEnableExpressionBlend", "widgetArray", "setAvatarBlendShapeInputBlendShapeWeight", "(Lcom/faceunity/core/avatar/model/Avatar;[F)V", "setAvatarBlendShapeSystemBlendShapeWeight", "expressionArray", "setAvatarBlendShapeInputBlendShape", "name", "color", "setAvatarColor", "(Lcom/faceunity/core/avatar/model/Avatar;Ljava/lang/String;Lcom/faceunity/core/entity/FUColorRGBData;)V", "setAvatarComponentColorByName", "intensity", "setAvatarColorIntensity", "key", "setAvatarDeformation", "setAvatarDynamicBoneEnableModelMatToBone", "setAvatarDynamicBoneEnableTeleportMode", "isImmediate", "setAvatarDynamicBoneRefresh", "setAvatarDynamicBoneReset", "setAvatarDynamicBoneEnableSingleDynamicBone", "(Lcom/faceunity/core/avatar/model/Avatar;Lcom/faceunity/core/entity/FUBundleData;Z)V", "setAvatarEyeFocusToCameraEnable", "distance", "weight", "setAvatarEyeFocusToCameraParams", "(Lcom/faceunity/core/avatar/model/Avatar;FFF)V", "setAvatarFacePupEnable", "setAvatarFacePup", "minRange", "maxRange", "setAvatarProcessorConfigHeadRotationZRange", "minPitchRange", "minYawRange", "minRollRange", "maxPitchRange", "maxYawRange", "maxRollRange", "setAvatarProcessorConfigEyeRotationRange", "faceId", "setAvatarProcessorConfigInstanceFaceProcessorFaceId", "(Lcom/faceunity/core/avatar/model/Avatar;I)V", "setAvatarProcessorConfigInstanceEnableHumanAnimDriver", "Lcom/faceunity/core/enumeration/FUAIHumanProcessorTypeEnum;", "processType", "setAvatarProcessorConfigInstanceHumanProcessorType", "(Lcom/faceunity/core/avatar/model/Avatar;Lcom/faceunity/core/enumeration/FUAIHumanProcessorTypeEnum;)V", "Lcom/faceunity/core/enumeration/FUAIHumanAvatarFollowModeEnum;", "followMode", "setAvatarProcessorConfigInstanceRiggingRetargeterAvatarFollowMode", "(Lcom/faceunity/core/avatar/model/Avatar;Lcom/faceunity/core/enumeration/FUAIHumanAvatarFollowModeEnum;)V", "Lcom/faceunity/core/entity/FUAvatarFixModeTransScale;", "transScale", "setAvatarProcessorConfigInstanceRiggingRetargeterAvatarFixModeTransScale", "(Lcom/faceunity/core/avatar/model/Avatar;Lcom/faceunity/core/entity/FUAvatarFixModeTransScale;)V", "Lcom/faceunity/core/enumeration/FUAIFaceProcessorTypeEnum;", "type", "setAvatarProcessorConfigInstanceFaceProcessorType", "(Lcom/faceunity/core/avatar/model/Avatar;Lcom/faceunity/core/enumeration/FUAIFaceProcessorTypeEnum;)V", "bsData", "setAvatarProcessorConfigFaceProcessorOuterResultPtr", "setAvatarProcessorConfigEnableFaceProcessorRotateByHeadCenter", "setAvatarProcessorConfigEnableInstanceRiggingRetargeterBreathPalm", "setAvatarProcessorConfigInstanceHumanProcessorFaceProcessorRotationWeight", "", "sceneId", "Ljava/util/LinkedHashMap;", "Lkotlin/Function0;", "Lkotlin/collections/LinkedHashMap;", "getSceneParamMap", "(J)Ljava/util/LinkedHashMap;", "avatarId", "getAvatarParamMap", "setAvatarPlayAnimationBundle", "Lcom/faceunity/core/avatar/control/AvatarController;", "mFUAvatarController$delegate", "LWe/f;", "getMFUAvatarController", "()Lcom/faceunity/core/avatar/control/AvatarController;", "mFUAvatarController", "Lcom/faceunity/core/avatar/business/AvatarDataConverter;", "mFUAvatarDataConverter$delegate", "getMFUAvatarDataConverter", "()Lcom/faceunity/core/avatar/business/AvatarDataConverter;", "mFUAvatarDataConverter", "Lcom/faceunity/core/avatar/entity/FUACompareData;", "mFUACompareData", "Lcom/faceunity/core/avatar/entity/FUACompareData;", "getMFUACompareData$lib_core_release", "()Lcom/faceunity/core/avatar/entity/FUACompareData;", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FrameActionExecutor {
    public static final String TAG = "KIT_FUFrameActionExecutor";

    /* JADX INFO: renamed from: mFUAvatarController$delegate, reason: from kotlin metadata */
    private final f mFUAvatarController = Ag.a.w(FrameActionExecutor$mFUAvatarController$2.INSTANCE);

    /* JADX INFO: renamed from: mFUAvatarDataConverter$delegate, reason: from kotlin metadata */
    private final f mFUAvatarDataConverter = Ag.a.w(FrameActionExecutor$mFUAvatarDataConverter$2.INSTANCE);
    private final FUACompareData mFUACompareData = new FUACompareData();

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FULogicNodeSwitchEnum.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[FULogicNodeSwitchEnum.IDLE.ordinal()] = 1;
            iArr[FULogicNodeSwitchEnum.TALK.ordinal()] = 2;
            iArr[FULogicNodeSwitchEnum.LISTEN.ordinal()] = 3;
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$addAvatar$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class AnonymousClass1 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Scene scene, Avatar avatar) {
            super(0);
            this.$scene = scene;
            this.$avatar = avatar;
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
            this.$scene.getMAvatars$lib_core_release().add(this.$avatar);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$clearAvatarAnimationGraphAndLogic$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16491 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16491(Avatar avatar) {
            super(0);
            this.$avatar = avatar;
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
            FrameActionExecutor.this.getMFUAvatarController().clearInstanceAnimationGraphAndLogic(this.$avatar.getMAvatarId(), false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$clearSceneAnimationGraphAndLogic$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16501 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16501(Scene scene) {
            super(0);
            this.$scene = scene;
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
            FrameActionExecutor.this.getMFUAvatarController().clearCameraAnimationGraphAndLogic(this.$scene.getMSceneId(), false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$pauseAvatarCurrentAnimation$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16511 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16511(Avatar avatar) {
            super(0);
            this.$avatar = avatar;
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
            FrameActionExecutor.this.getMFUAvatarController().pauseInstanceAnimation(this.$avatar.getMAvatarId(), false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$removeAvatar$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16521 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16521(Scene scene, Avatar avatar) {
            super(0);
            this.$scene = scene;
            this.$avatar = avatar;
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
            this.$scene.getMAvatars$lib_core_release().remove(this.$avatar);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$removeAvatarAllAnimations$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16531 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16531(Avatar avatar) {
            super(0);
            this.$avatar = avatar;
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
            this.$avatar.animation.getMAnimations$lib_core_release().clear();
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$replaceAvatar$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16541 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $newAvatar;
        final /* synthetic */ Avatar $oldAvatar;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16541(Scene scene, Avatar avatar, Avatar avatar2) {
            super(0);
            this.$scene = scene;
            this.$oldAvatar = avatar;
            this.$newAvatar = avatar2;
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
            this.$scene.getMAvatars$lib_core_release().remove(this.$oldAvatar);
            this.$scene.getMAvatars$lib_core_release().add(this.$newAvatar);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$replaceAvatarComponent$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class AnonymousClass3 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ int[] $array;
        final /* synthetic */ Avatar $avatar;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Avatar avatar, int[] iArr) {
            super(0);
            this.$avatar = avatar;
            this.$array = iArr;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceBodyInvisibleList(this.$avatar.getMAvatarId(), this.$array, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$replaceAvatarComponent$7, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class AnonymousClass7 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ int[] $array;
        final /* synthetic */ Avatar $avatar;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(Avatar avatar, int[] iArr) {
            super(0);
            this.$avatar = avatar;
            this.$array = iArr;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceBodyInvisibleList(this.$avatar.getMAvatarId(), this.$array, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$resetAvatarCurrentAnimation$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16551 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16551(Avatar avatar) {
            super(0);
            this.$avatar = avatar;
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
            FrameActionExecutor.this.getMFUAvatarController().resetInstanceAnimation(this.$avatar.getMAvatarId(), false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAnimationGraphParam$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16561 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ String $paramName;
        final /* synthetic */ int $paramValue;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16561(Scene scene, String str, int i10) {
            super(0);
            this.$scene = scene;
            this.$paramName = str;
            this.$paramValue = i10;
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
            FrameActionExecutor.this.getMFUAvatarController().setCameraAnimationGraphParam(this.$scene.getMSceneId(), this.$paramName, this.$paramValue, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAnimationGraphParam$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class AnonymousClass2 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ String $paramName;
        final /* synthetic */ float $paramValue;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Scene scene, String str, float f10) {
            super(0);
            this.$scene = scene;
            this.$paramName = str;
            this.$paramValue = f10;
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
            FrameActionExecutor.this.getMFUAvatarController().setCameraAnimationGraphParam(this.$scene.getMSceneId(), this.$paramName, this.$paramValue, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAnimationGraphParam$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16573 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ String $paramName;
        final /* synthetic */ boolean $paramValue;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16573(Scene scene, String str, boolean z4) {
            super(0);
            this.$scene = scene;
            this.$paramName = str;
            this.$paramValue = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().setCameraAnimationGraphParam(this.$scene.getMSceneId(), this.$paramName, this.$paramValue, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAnimationGraphParam$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class AnonymousClass4 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ String $paramName;
        final /* synthetic */ String $paramValue;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Scene scene, String str, String str2) {
            super(0);
            this.$scene = scene;
            this.$paramName = str;
            this.$paramValue = str2;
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
            FrameActionExecutor.this.getMFUAvatarController().setCameraAnimationGraphParam(this.$scene.getMSceneId(), this.$paramName, this.$paramValue, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarAnimationGraphAndLogic$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16581 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ String $graphJson;
        final /* synthetic */ String $logicJson;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16581(Avatar avatar, String str, String str2) {
            super(0);
            this.$avatar = avatar;
            this.$graphJson = str;
            this.$logicJson = str2;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceAnimationGraphAndLogic(this.$avatar.getMAvatarId(), this.$graphJson, this.$logicJson, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarAnimationGraphParam$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16591 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ String $paramName;
        final /* synthetic */ int $paramValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16591(Avatar avatar, String str, int i10) {
            super(0);
            this.$avatar = avatar;
            this.$paramName = str;
            this.$paramValue = i10;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceAnimationGraphParam(this.$avatar.getMAvatarId(), this.$paramName, this.$paramValue, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarAnimationGraphParam$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16602 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ String $paramName;
        final /* synthetic */ float $paramValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16602(Avatar avatar, String str, float f10) {
            super(0);
            this.$avatar = avatar;
            this.$paramName = str;
            this.$paramValue = f10;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceAnimationGraphParam(this.$avatar.getMAvatarId(), this.$paramName, this.$paramValue, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarAnimationGraphParam$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16613 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ String $paramName;
        final /* synthetic */ boolean $paramValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16613(Avatar avatar, String str, boolean z4) {
            super(0);
            this.$avatar = avatar;
            this.$paramName = str;
            this.$paramValue = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceAnimationGraphParam(this.$avatar.getMAvatarId(), this.$paramName, this.$paramValue, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarAnimationGraphParam$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16624 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ String $paramName;
        final /* synthetic */ String $paramValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16624(Avatar avatar, String str, String str2) {
            super(0);
            this.$avatar = avatar;
            this.$paramName = str;
            this.$paramValue = str2;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceAnimationGraphParam(this.$avatar.getMAvatarId(), this.$paramName, this.$paramValue, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarAnimationUVAnimArray$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16631 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ int[] $animArray;
        final /* synthetic */ Avatar $avatar;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16631(Avatar avatar, int[] iArr) {
            super(0);
            this.$avatar = avatar;
            this.$animArray = iArr;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceUVAnimArray(this.$avatar.getMAvatarId(), this.$animArray, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarBlendShapeEnableExpressionBlend$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16641 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ boolean $enable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16641(Avatar avatar, boolean z4) {
            super(0);
            this.$avatar = avatar;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableInstanceExpressionBlend(this.$avatar.getMAvatarId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarBlendShapeInputBlendShape$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16651 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ float[] $expressionArray;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16651(Avatar avatar, float[] fArr) {
            super(0);
            this.$avatar = avatar;
            this.$expressionArray = fArr;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceBlendExpression(this.$avatar.getMAvatarId(), this.$expressionArray, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarBlendShapeInputBlendShapeWeight$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16661 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ float[] $widgetArray;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16661(Avatar avatar, float[] fArr) {
            super(0);
            this.$avatar = avatar;
            this.$widgetArray = fArr;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceExpressionWeight0(this.$avatar.getMAvatarId(), this.$widgetArray, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarBlendShapeSystemBlendShapeWeight$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16671 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ float[] $widgetArray;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16671(Avatar avatar, float[] fArr) {
            super(0);
            this.$avatar = avatar;
            this.$widgetArray = fArr;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceExpressionWeight1(this.$avatar.getMAvatarId(), this.$widgetArray, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarColor$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16681 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ FUColorRGBData $color;
        final /* synthetic */ String $name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16681(Avatar avatar, String str, FUColorRGBData fUColorRGBData) {
            super(0);
            this.$avatar = avatar;
            this.$name = str;
            this.$color = fUColorRGBData;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceColor(this.$avatar.getMAvatarId(), this.$name, this.$color, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarColorIntensity$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16691 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ float $intensity;
        final /* synthetic */ String $name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16691(Avatar avatar, String str, float f10) {
            super(0);
            this.$avatar = avatar;
            this.$name = str;
            this.$intensity = f10;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceColorIntensity(this.$avatar.getMAvatarId(), this.$name, this.$intensity, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarDeformation$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16701 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ float $intensity;
        final /* synthetic */ String $key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16701(Avatar avatar, String str, float f10) {
            super(0);
            this.$avatar = avatar;
            this.$key = str;
            this.$intensity = f10;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceDeformation(this.$avatar.getMAvatarId(), this.$key, this.$intensity, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarDelatTranslationFromDeltaScreenCoord$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16711 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ float $deltaX;
        final /* synthetic */ float $deltaY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16711(Avatar avatar, float f10, float f11) {
            super(0);
            this.$avatar = avatar;
            this.$deltaX = f10;
            this.$deltaY = f11;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceDelatTranslationFromDeltaScreenCoord(this.$avatar.getMAvatarId(), this.$deltaX, this.$deltaY, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarDelatTranslationFromDeltaScreenCoordWithLimit$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16721 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ float $deltaX;
        final /* synthetic */ float $deltaY;
        final /* synthetic */ float $xMaxOffset;
        final /* synthetic */ float $xMinOffset;
        final /* synthetic */ float $yMaxOffset;
        final /* synthetic */ float $yMinOffset;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16721(Avatar avatar, float f10, float f11, float f12, float f13, float f14, float f15) {
            super(0);
            this.$avatar = avatar;
            this.$deltaX = f10;
            this.$deltaY = f11;
            this.$xMinOffset = f12;
            this.$yMinOffset = f13;
            this.$xMaxOffset = f14;
            this.$yMaxOffset = f15;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceDelatTranslationFromDeltaScreenCoordWithLimit(this.$avatar.getMAvatarId(), this.$deltaX, this.$deltaY, this.$xMinOffset, this.$yMinOffset, this.$xMaxOffset, this.$yMaxOffset, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarDynamicBoneEnableModelMatToBone$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16731 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ boolean $enable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16731(Avatar avatar, boolean z4) {
            super(0);
            this.$avatar = avatar;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableInstanceModelMatToBone(this.$avatar.getMAvatarId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarDynamicBoneEnableSingleDynamicBone$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16741 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ FUBundleData $bundle;
        final /* synthetic */ boolean $enable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16741(Avatar avatar, FUBundleData fUBundleData, boolean z4) {
            super(0);
            this.$avatar = avatar;
            this.$bundle = fUBundleData;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableInstanceSingleDynamicBone(this.$avatar.getMAvatarId(), this.$bundle, this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarDynamicBoneEnableTeleportMode$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16751 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ boolean $enable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16751(Avatar avatar, boolean z4) {
            super(0);
            this.$avatar = avatar;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableInstanceDynamicBoneTeleportMode(this.$avatar.getMAvatarId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarDynamicBoneRefresh$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16761 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ boolean $isImmediate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16761(Avatar avatar, boolean z4) {
            super(0);
            this.$avatar = avatar;
            this.$isImmediate = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().refreshInstanceDynamicBone(this.$avatar.getMAvatarId(), this.$isImmediate, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarDynamicBoneReset$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16771 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ boolean $isImmediate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16771(Avatar avatar, boolean z4) {
            super(0);
            this.$avatar = avatar;
            this.$isImmediate = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().resetInstanceDynamicBone(this.$avatar.getMAvatarId(), this.$isImmediate, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarEyeFocusToCameraEnable$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16781 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ boolean $enable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16781(Avatar avatar, boolean z4) {
            super(0);
            this.$avatar = avatar;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableInstanceFocusEyeToCamera(this.$avatar.getMAvatarId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarEyeFocusToCameraParams$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16791 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ float $distance;
        final /* synthetic */ float $height;
        final /* synthetic */ float $weight;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16791(Avatar avatar, float f10, float f11, float f12) {
            super(0);
            this.$avatar = avatar;
            this.$height = f10;
            this.$distance = f11;
            this.$weight = f12;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceFocusEyeToCameraParams(this.$avatar.getMAvatarId(), this.$height, this.$distance, this.$weight, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarFacePup$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16801 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ float $intensity;
        final /* synthetic */ String $key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16801(Avatar avatar, String str, float f10) {
            super(0);
            this.$avatar = avatar;
            this.$key = str;
            this.$intensity = f10;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceFacePup(this.$avatar.getMAvatarId(), this.$key, this.$intensity, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarFacePupEnable$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16811 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ boolean $enable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16811(Avatar avatar, boolean z4) {
            super(0);
            this.$avatar = avatar;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableInstanceFaceUpMode(this.$avatar.getMAvatarId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarProcessorConfigEnableFaceProcessorRotateByHeadCenter$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16821 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ boolean $enable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16821(Avatar avatar, boolean z4) {
            super(0);
            this.$avatar = avatar;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableInstanceFaceProcessorRotateByHeadCenter(this.$avatar.getMAvatarId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarProcessorConfigEnableInstanceRiggingRetargeterBreathPalm$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16831 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ boolean $enable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16831(Avatar avatar, boolean z4) {
            super(0);
            this.$avatar = avatar;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableInstanceRiggingRetargeterBreathPalm(this.$avatar.getMAvatarId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarProcessorConfigEyeRotationRange$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16841 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ float $maxPitchRange;
        final /* synthetic */ float $maxRollRange;
        final /* synthetic */ float $maxYawRange;
        final /* synthetic */ float $minPitchRange;
        final /* synthetic */ float $minRollRange;
        final /* synthetic */ float $minYawRange;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16841(Avatar avatar, float f10, float f11, float f12, float f13, float f14, float f15) {
            super(0);
            this.$avatar = avatar;
            this.$minPitchRange = f10;
            this.$minYawRange = f11;
            this.$minRollRange = f12;
            this.$maxPitchRange = f13;
            this.$maxYawRange = f14;
            this.$maxRollRange = f15;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceEyeRotationRange(this.$avatar.getMAvatarId(), this.$minPitchRange, this.$minYawRange, this.$minRollRange, this.$maxPitchRange, this.$maxYawRange, this.$maxRollRange, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarProcessorConfigFaceProcessorOuterResultPtr$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16851 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ float[] $bsData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16851(Avatar avatar, float[] fArr) {
            super(0);
            this.$avatar = avatar;
            this.$bsData = fArr;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceFaceProcessorOuterResultPtr(this.$avatar.getMAvatarId(), this.$bsData, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarProcessorConfigHeadRotationZRange$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16861 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ float $maxRange;
        final /* synthetic */ float $minRange;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16861(Avatar avatar, float f10, float f11) {
            super(0);
            this.$avatar = avatar;
            this.$minRange = f10;
            this.$maxRange = f11;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceHeadRotationZRange(this.$avatar.getMAvatarId(), this.$minRange, this.$maxRange, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarProcessorConfigInstanceEnableHumanAnimDriver$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16871 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ boolean $enable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16871(Avatar avatar, boolean z4) {
            super(0);
            this.$avatar = avatar;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceEnableHumanAnimDriver(this.$avatar.getMAvatarId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarProcessorConfigInstanceFaceProcessorFaceId$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16881 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ int $faceId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16881(Avatar avatar, int i10) {
            super(0);
            this.$avatar = avatar;
            this.$faceId = i10;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceFaceProcessorFaceId(this.$avatar.getMAvatarId(), this.$faceId, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarProcessorConfigInstanceFaceProcessorType$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16891 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ FUAIFaceProcessorTypeEnum $type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16891(Avatar avatar, FUAIFaceProcessorTypeEnum fUAIFaceProcessorTypeEnum) {
            super(0);
            this.$avatar = avatar;
            this.$type = fUAIFaceProcessorTypeEnum;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceFaceProcessorType(this.$avatar.getMAvatarId(), this.$type, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarProcessorConfigInstanceHumanProcessorFaceProcessorRotationWeight$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16901 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ float $weight;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16901(Avatar avatar, float f10) {
            super(0);
            this.$avatar = avatar;
            this.$weight = f10;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceHumanProcessorFaceProcessorRotationWeight(this.$avatar.getMAvatarId(), this.$weight, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarProcessorConfigInstanceHumanProcessorType$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16911 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ FUAIHumanProcessorTypeEnum $processType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16911(Avatar avatar, FUAIHumanProcessorTypeEnum fUAIHumanProcessorTypeEnum) {
            super(0);
            this.$avatar = avatar;
            this.$processType = fUAIHumanProcessorTypeEnum;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceHumanProcessorType(this.$avatar.getMAvatarId(), this.$processType, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarProcessorConfigInstanceRiggingRetargeterAvatarFixModeTransScale$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16921 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ FUAvatarFixModeTransScale $transScale;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16921(Avatar avatar, FUAvatarFixModeTransScale fUAvatarFixModeTransScale) {
            super(0);
            this.$avatar = avatar;
            this.$transScale = fUAvatarFixModeTransScale;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceRiggingRetargeterAvatarFixModeTransScale(this.$avatar.getMAvatarId(), this.$transScale, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarProcessorConfigInstanceRiggingRetargeterAvatarFollowMode$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16931 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ FUAIHumanAvatarFollowModeEnum $followMode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16931(Avatar avatar, FUAIHumanAvatarFollowModeEnum fUAIHumanAvatarFollowModeEnum) {
            super(0);
            this.$avatar = avatar;
            this.$followMode = fUAIHumanAvatarFollowModeEnum;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceRiggingRetargeterAvatarFollowMode(this.$avatar.getMAvatarId(), this.$followMode, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarTransFormEnableRotateWithoutAnimationTranslation$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16941 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ boolean $enable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16941(Avatar avatar, boolean z4) {
            super(0);
            this.$avatar = avatar;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableInstanceRotateWithoutAnimationTranslation(this.$avatar.getMAvatarId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarTransFormPosition$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16951 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ FUCoordinate3DData $position;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16951(Avatar avatar, FUCoordinate3DData fUCoordinate3DData) {
            super(0);
            this.$avatar = avatar;
            this.$position = fUCoordinate3DData;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceTargetPosition(this.$avatar.getMAvatarId(), this.$position, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarTransFormPosition$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16962 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ int $frameCount;
        final /* synthetic */ FUCoordinate3DData $position;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16962(Avatar avatar, FUCoordinate3DData fUCoordinate3DData, int i10) {
            super(0);
            this.$avatar = avatar;
            this.$position = fUCoordinate3DData;
            this.$frameCount = i10;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceTargetPositionGradually(this.$avatar.getMAvatarId(), this.$position, this.$frameCount, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarTransFormRotate$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16971 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ float $rotate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16971(Avatar avatar, float f10) {
            super(0);
            this.$avatar = avatar;
            this.$rotate = f10;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceTargetAngle(this.$avatar.getMAvatarId(), this.$rotate, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarTransFormRotate$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16982 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ int $frameCount;
        final /* synthetic */ float $rotate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16982(Avatar avatar, float f10, int i10) {
            super(0);
            this.$avatar = avatar;
            this.$rotate = f10;
            this.$frameCount = i10;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceTargetAngleGradually(this.$avatar.getMAvatarId(), this.$rotate, this.$frameCount, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarTransFormScaleDelta$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16991 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ float $delta;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16991(Avatar avatar, float f10) {
            super(0);
            this.$avatar = avatar;
            this.$delta = f10;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceScaleDelta(this.$avatar.getMAvatarId(), this.$delta, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarTransFormTargetPositionRange$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17001 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ float $maxX;
        final /* synthetic */ float $maxY;
        final /* synthetic */ float $maxZ;
        final /* synthetic */ float $minX;
        final /* synthetic */ float $minY;
        final /* synthetic */ float $minZ;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17001(Avatar avatar, float f10, float f11, float f12, float f13, float f14, float f15) {
            super(0);
            this.$avatar = avatar;
            this.$minX = f10;
            this.$minY = f11;
            this.$minZ = f12;
            this.$maxX = f13;
            this.$maxY = f14;
            this.$maxZ = f15;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceTargetPositionRange(this.$avatar.getMAvatarId(), this.$minX, this.$minY, this.$minZ, this.$maxX, this.$maxY, this.$maxZ, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarTransFormTranslateDelta$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17011 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ float $delta;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17011(Avatar avatar, float f10) {
            super(0);
            this.$avatar = avatar;
            this.$delta = f10;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceTranslateDelta(this.$avatar.getMAvatarId(), this.$delta, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setAvatarTranslationZWithLimit$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17021 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;
        final /* synthetic */ float $value;
        final /* synthetic */ float $xMaxOffset;
        final /* synthetic */ float $xMinOffset;
        final /* synthetic */ float $yMaxOffset;
        final /* synthetic */ float $yMinOffset;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17021(Avatar avatar, float f10, float f11, float f12, float f13, float f14) {
            super(0);
            this.$avatar = avatar;
            this.$value = f10;
            this.$xMinOffset = f11;
            this.$yMinOffset = f12;
            this.$xMaxOffset = f13;
            this.$yMaxOffset = f14;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceTranslationZWithLimit(this.$avatar.getMAvatarId(), this.$value, this.$xMinOffset, this.$yMinOffset, this.$xMaxOffset, this.$yMaxOffset, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneAnimationGraphAndLogic$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17031 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ String $graphJson;
        final /* synthetic */ String $logicJson;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17031(Scene scene, String str, String str2) {
            super(0);
            this.$scene = scene;
            this.$graphJson = str;
            this.$logicJson = str2;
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
            FrameActionExecutor.this.getMFUAvatarController().setCameraAnimationGraphAndLogic(this.$scene.getMSceneId(), this.$graphJson, this.$logicJson, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneBackgroundColor$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17041 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17041(Scene scene) {
            super(0);
            this.$scene = scene;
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
            FrameActionExecutor.this.getMFUAvatarController().enableBackgroundColor(this.$scene.getMSceneId(), true, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneBackgroundColor$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17052 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ FUColorRGBData $backgroundColor;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17052(Scene scene, FUColorRGBData fUColorRGBData) {
            super(0);
            this.$scene = scene;
            this.$backgroundColor = fUColorRGBData;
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
            FrameActionExecutor.this.getMFUAvatarController().setBackgroundColor(this.$scene.getMSceneId(), this.$backgroundColor, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneBackgroundColor$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17063 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17063(Scene scene) {
            super(0);
            this.$scene = scene;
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
            FrameActionExecutor.this.getMFUAvatarController().enableBackgroundColor(this.$scene.getMSceneId(), false, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneBusinessConfigAnimationDeltaTime$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17071 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Scene $scene;
        final /* synthetic */ float $time;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17071(Scene scene, float f10) {
            super(0);
            this.$scene = scene;
            this.$time = f10;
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
            FrameActionExecutor.this.getMFUAvatarController().setAnimationDeltaTime(this.$scene.getMSceneId(), this.$time, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneBusinessConfigEnableGroundReflection$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17081 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ boolean $enable;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17081(Scene scene, boolean z4) {
            super(0);
            this.$scene = scene;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableGroundReflection(this.$scene.getMSceneId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneBusinessConfigEnableHDRRGBA16F$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17091 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ boolean $enable;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17091(Scene scene, boolean z4) {
            super(0);
            this.$scene = scene;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableHDRRGBA16F(this.$scene.getMSceneId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneBusinessConfigEnableRender$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17101 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ boolean $enable;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17101(Scene scene, boolean z4) {
            super(0);
            this.$scene = scene;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableRender(this.$scene.getMSceneId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneBusinessConfigEnableSetAnimationTime$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17111 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ boolean $enable;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17111(Scene scene, boolean z4) {
            super(0);
            this.$scene = scene;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableSetAnimationTime(this.$scene.getMSceneId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneBusinessConfigEnableTrigger$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17121 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ boolean $enable;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17121(Scene scene, boolean z4) {
            super(0);
            this.$scene = scene;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableTrigger(this.$scene.getMSceneId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneBusinessConfigGroundReflectionHeight$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17131 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ float $height;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17131(Scene scene, float f10) {
            super(0);
            this.$scene = scene;
            this.$height = f10;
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
            FrameActionExecutor.this.getMFUAvatarController().setGroundReflectionHeight(this.$scene.getMSceneId(), this.$height, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneBusinessConfigGroundReflectionParameters$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17141 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ float $maxDistance;
        final /* synthetic */ float $maxTransparency;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17141(Scene scene, float f10, float f11) {
            super(0);
            this.$scene = scene;
            this.$maxTransparency = f10;
            this.$maxDistance = f11;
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
            FrameActionExecutor.this.getMFUAvatarController().setGroundReflectionParameters(this.$scene.getMSceneId(), this.$maxTransparency, this.$maxDistance, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneBusinessConfigResetAnimationTime$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17151 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17151(Scene scene) {
            super(0);
            this.$scene = scene;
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
            FrameActionExecutor.this.getMFUAvatarController().resetAnimationTime(this.$scene.getMSceneId(), false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneCameraEnableRenderCamera$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17161 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ boolean $enable;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17161(Scene scene, boolean z4) {
            super(0);
            this.$scene = scene;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableRenderCamera(this.$scene.getMSceneId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneCameraProjectionMatrixFov$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17171 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ float $fov;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17171(Scene scene, float f10) {
            super(0);
            this.$scene = scene;
            this.$fov = f10;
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
            FrameActionExecutor.this.getMFUAvatarController().setProjectionMatrixFov(this.$scene.getMSceneId(), this.$fov, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneCameraProjectionMatrixOrthoSize$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17181 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ float $fov;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17181(Scene scene, float f10) {
            super(0);
            this.$scene = scene;
            this.$fov = f10;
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
            FrameActionExecutor.this.getMFUAvatarController().setProjectionMatrixOrthoSize(this.$scene.getMSceneId(), this.$fov, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneCameraProjectionMatrixZfar$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17191 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ float $far;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17191(Scene scene, float f10) {
            super(0);
            this.$scene = scene;
            this.$far = f10;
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
            FrameActionExecutor.this.getMFUAvatarController().setProjectionMatrixZfar(this.$scene.getMSceneId(), this.$far, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneCameraProjectionMatrixZnear$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17201 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ float $near;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17201(Scene scene, float f10) {
            super(0);
            this.$scene = scene;
            this.$near = f10;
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
            FrameActionExecutor.this.getMFUAvatarController().setProjectionMatrixZnear(this.$scene.getMSceneId(), this.$near, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneLightingEnableLowQualityLighting$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17211 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ boolean $enable;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17211(Scene scene, boolean z4) {
            super(0);
            this.$scene = scene;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableLowQualityLighting(this.$scene.getMSceneId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneProcessorEnableARModel$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17221 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ boolean $enable;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17221(Scene scene, boolean z4) {
            super(0);
            this.$scene = scene;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableARMode(this.$scene.getMSceneId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneProcessorEnableDynamicBone$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17231 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ boolean $enable;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17231(Scene scene, boolean z4) {
            super(0);
            this.$scene = scene;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableDynamicBone(this.$scene.getMSceneId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneProcessorEnableFaceProcessor$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17241 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ boolean $enable;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17241(Scene scene, boolean z4) {
            super(0);
            this.$scene = scene;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableFaceProcessor(this.$scene.getMSceneId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneProcessorEnableFaceProcessorTransitionWhenDetectFace$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17251 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ boolean $enable;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17251(Scene scene, boolean z4) {
            super(0);
            this.$scene = scene;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableFaceProcessorTransitionWhenDetectFace(this.$scene.getMSceneId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneProcessorEnableFaceProcessorTransitionWhenLostFace$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17261 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ boolean $enable;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17261(Scene scene, boolean z4) {
            super(0);
            this.$scene = scene;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableFaceProcessorTransitionWhenLostFace(this.$scene.getMSceneId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneProcessorEnableHumanProcessor$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17271 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ boolean $enable;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17271(Scene scene, boolean z4) {
            super(0);
            this.$scene = scene;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableHumanProcessor(this.$scene.getMSceneId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneProcessorEnableRiggingBVHInputProcessor$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17281 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ boolean $enable;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17281(Scene scene, boolean z4) {
            super(0);
            this.$scene = scene;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableRiggingBVHInputProcessor(this.$scene.getMSceneId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneProcessorRiggingBVHInputProcessorConfig$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17291 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ byte[] $bvhHeaderBuffer;
        final /* synthetic */ byte[] $retargetMappingBuffer;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17291(Scene scene, byte[] bArr, byte[] bArr2) {
            super(0);
            this.$scene = scene;
            this.$bvhHeaderBuffer = bArr;
            this.$retargetMappingBuffer = bArr2;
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
            FrameActionExecutor.this.getMFUAvatarController().setRiggingBVHInputProcessorConfig(this.$scene.getMSceneId(), this.$bvhHeaderBuffer, this.$retargetMappingBuffer, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneProcessorRiggingBVHInputProcessorMotionFrame$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17301 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ float[] $motionFrameBuffer;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17301(Scene scene, float[] fArr) {
            super(0);
            this.$scene = scene;
            this.$motionFrameBuffer = fArr;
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
            FrameActionExecutor.this.getMFUAvatarController().setRiggingBVHInputProcessorMotionFrame(this.$scene.getMSceneId(), this.$motionFrameBuffer, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneProcessorTrackScene$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17311 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Scene $scene;
        final /* synthetic */ ProcessorConfig.TrackScene $trackConfig;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17311(Scene scene, ProcessorConfig.TrackScene trackScene) {
            super(0);
            this.$scene = scene;
            this.$trackConfig = trackScene;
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
            FrameActionExecutor.this.getMFUAvatarController().humanProcessorSet3DScene(this.$scene.getMSceneId(), this.$trackConfig == ProcessorConfig.TrackScene.SCENE_FULL, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneShadowEnableShadow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17321 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ boolean $enable;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17321(Scene scene, boolean z4) {
            super(0);
            this.$scene = scene;
            this.$enable = z4;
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
            FrameActionExecutor.this.getMFUAvatarController().enableShadow(this.$scene.getMSceneId(), this.$enable, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$setSceneShadowPCFLevel$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17331 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ int $level;
        final /* synthetic */ Scene $scene;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17331(Scene scene, int i10) {
            super(0);
            this.$scene = scene;
            this.$level = i10;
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
            FrameActionExecutor.this.getMFUAvatarController().setInstanceShadowPCFLevel(this.$scene.getMSceneId(), this.$level, false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$startAvatarCurrentAnimation$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17341 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17341(Avatar avatar) {
            super(0);
            this.$avatar = avatar;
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
            FrameActionExecutor.this.getMFUAvatarController().startInstanceAnimation(this.$avatar.getMAvatarId(), false);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.business.FrameActionExecutor$stopAvatarCurrentAnimation$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C17351 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ Avatar $avatar;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17351(Avatar avatar) {
            super(0);
            this.$avatar = avatar;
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
            FrameActionExecutor.this.getMFUAvatarController().stopInstanceAnimation(this.$avatar.getMAvatarId(), false);
        }
    }

    private final LinkedHashMap<String, InterfaceC2906a<s>> getAvatarParamMap(long avatarId) {
        LinkedHashMap<String, InterfaceC2906a<s>> linkedHashMap = this.mFUACompareData.getAvatarParamsMap().get(Long.valueOf(avatarId));
        if (linkedHashMap != null) {
            return linkedHashMap;
        }
        LinkedHashMap<String, InterfaceC2906a<s>> linkedHashMap2 = new LinkedHashMap<>();
        this.mFUACompareData.getAvatarParamsMap().put(Long.valueOf(avatarId), linkedHashMap2);
        return linkedHashMap2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AvatarController getMFUAvatarController() {
        return (AvatarController) this.mFUAvatarController.getValue();
    }

    private final AvatarDataConverter getMFUAvatarDataConverter() {
        return (AvatarDataConverter) this.mFUAvatarDataConverter.getValue();
    }

    private final LinkedHashMap<String, InterfaceC2906a<s>> getSceneParamMap(long sceneId) {
        LinkedHashMap<String, InterfaceC2906a<s>> linkedHashMap = this.mFUACompareData.getSceneParamsMap().get(Long.valueOf(sceneId));
        if (linkedHashMap != null) {
            return linkedHashMap;
        }
        LinkedHashMap<String, InterfaceC2906a<s>> linkedHashMap2 = new LinkedHashMap<>();
        this.mFUACompareData.getSceneParamsMap().put(Long.valueOf(sceneId), linkedHashMap2);
        return linkedHashMap2;
    }

    public static /* synthetic */ void setAvatarDynamicBoneRefresh$default(FrameActionExecutor frameActionExecutor, Avatar avatar, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        frameActionExecutor.setAvatarDynamicBoneRefresh(avatar, z4);
    }

    public static /* synthetic */ void setAvatarDynamicBoneReset$default(FrameActionExecutor frameActionExecutor, Avatar avatar, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        frameActionExecutor.setAvatarDynamicBoneReset(avatar, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void setAvatarPlayAnimationBundle(Avatar avatar, FUAnimationBundleData animation) {
        if (avatar.getHasLoaded()) {
            this.mFUACompareData.getAvatarAnimationPlayMap().put(Long.valueOf(avatar.getMAvatarId()), animation);
        }
    }

    public final void addAvatar(Scene scene, Avatar avatar) {
        l.f(scene, "scene");
        l.f(avatar, "avatar");
        if (scene.containsAvatar(avatar)) {
            FULogger.w(TAG, "has loaded this Avatar");
            return;
        }
        scene.reentrantLock$lib_core_release(new AnonymousClass1(scene, avatar));
        if (scene.getHasLoaded()) {
            getMFUAvatarDataConverter().converterAddAvatar(scene.getMSceneId(), avatar.buildFUAAvatarData$lib_core_release(), this.mFUACompareData);
        }
    }

    public final void addAvatarAnimation(Avatar avatar, FUAnimationBundleData animation) {
        l.f(avatar, "avatar");
        l.f(animation, "animation");
        replaceAvatarAnimation(avatar, null, animation);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void addAvatarComponent(Avatar avatar, FUBundleData component) {
        l.f(avatar, "avatar");
        l.f(component, "component");
        replaceAvatarComponent(avatar, (FUBundleData) null, component);
    }

    public final void clearAvatarAnimationGraphAndLogic(Avatar avatar) {
        l.f(avatar, "avatar");
        avatar.animationGraph.setMGraphJson$lib_core_release(null);
        avatar.animationGraph.setMLogicJson$lib_core_release(null);
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_clearInstanceAnimationGraphAndLogic"), new C16491(avatar));
        }
    }

    public final void clearSceneAnimationGraphAndLogic(Scene scene) {
        l.f(scene, "scene");
        scene.cameraAnimationGraph.setMGraphJson$lib_core_release(null);
        scene.cameraAnimationGraph.setMLogicJson$lib_core_release(null);
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_clearCameraAnimationGraphAndLogic"), new C16501(scene));
        }
    }

    /* JADX INFO: renamed from: getMFUACompareData$lib_core_release, reason: from getter */
    public final FUACompareData getMFUACompareData() {
        return this.mFUACompareData;
    }

    public final void pauseAvatarCurrentAnimation(Avatar avatar) {
        l.f(avatar, "avatar");
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_pauseInstanceAnimation"), new C16511(avatar));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void playAvatarAnimation(Avatar avatar, FUAnimationBundleData animation) {
        l.f(avatar, "avatar");
        l.f(animation, "animation");
        if (!animation.isDefaultNode()) {
            FULogger.w(TAG, "playAnimation failed  animation is not DefaultNode   animation:" + animation.getPath());
            return;
        }
        FUAnimationBundleData fUAnimationBundleDataContainsAnimation = avatar.animation.containsAnimation(animation);
        if (fUAnimationBundleDataContainsAnimation != null) {
            avatar.animation.setMCurrentAnimation$lib_core_release(fUAnimationBundleDataContainsAnimation);
            setAvatarPlayAnimationBundle(avatar, fUAnimationBundleDataContainsAnimation);
        } else {
            avatar.animation.setMCurrentAnimation$lib_core_release(animation);
            replaceAvatarAnimation(avatar, null, animation);
            setAvatarPlayAnimationBundle(avatar, animation);
        }
    }

    public final void removeAvatar(Scene scene, Avatar avatar) {
        l.f(scene, "scene");
        l.f(avatar, "avatar");
        if (!scene.containsAvatar(avatar)) {
            FULogger.w(TAG, "has not loaded this Avatar");
            return;
        }
        scene.reentrantLock$lib_core_release(new C16521(scene, avatar));
        if (scene.getHasLoaded()) {
            getMFUAvatarDataConverter().converterRemoveAvatar(scene.getMSceneId(), avatar.buildFUAAvatarData$lib_core_release(), this.mFUACompareData);
        }
    }

    public final void removeAvatarAllAnimations(Avatar avatar) {
        l.f(avatar, "avatar");
        ArrayList<FUAnimationBundleData> animations = avatar.animation.getAnimations();
        avatar.animation.reentrantLock$lib_core_release(new C16531(avatar));
        if (avatar.getHasLoaded()) {
            Iterator<T> it = animations.iterator();
            while (it.hasNext()) {
                getMFUAvatarDataConverter().converterReplaceAvatarAnimationBundle(avatar.getMAvatarId(), (FUAnimationBundleData) it.next(), null, this.mFUACompareData);
            }
        }
    }

    public final void removeAvatarAnimation(Avatar avatar, FUAnimationBundleData animation) {
        l.f(avatar, "avatar");
        l.f(animation, "animation");
        replaceAvatarAnimation(avatar, animation, null);
    }

    public final void removeAvatarComponent(Avatar avatar, FUBundleData component) {
        l.f(avatar, "avatar");
        l.f(component, "component");
        replaceAvatarComponent(avatar, component, (FUBundleData) null);
    }

    public final void replaceAvatar(Scene scene, Avatar oldAvatar, Avatar newAvatar) {
        l.f(scene, "scene");
        l.f(oldAvatar, "oldAvatar");
        l.f(newAvatar, "newAvatar");
        if (oldAvatar.equals(newAvatar)) {
            FULogger.w(TAG, "oldAvatar and newAvatar  is same");
            return;
        }
        if (!scene.containsAvatar(oldAvatar)) {
            FULogger.w(Scene.TAG, "has not loaded this Avatar");
            addAvatar(scene, newAvatar);
            return;
        }
        if (scene.containsAvatar(newAvatar)) {
            FULogger.w(Scene.TAG, "same newAvatar  already exists");
            removeAvatar(scene, oldAvatar);
        }
        scene.reentrantLock$lib_core_release(new C16541(scene, oldAvatar, newAvatar));
        if (scene.getHasLoaded()) {
            getMFUAvatarDataConverter().converterReplaceAvatar(oldAvatar.buildFUAAvatarData$lib_core_release(), newAvatar.buildFUAAvatarData$lib_core_release(), this.mFUACompareData);
        }
    }

    public final void replaceAvatarAnimation(Avatar avatar, FUAnimationBundleData oldAnimation, FUAnimationBundleData newAnimation) {
        l.f(avatar, "avatar");
        if (l.a(oldAnimation, newAnimation) || !(oldAnimation == null || newAnimation == null || !oldAnimation.isEqual(newAnimation))) {
            FULogger.w(TAG, "oldAnimation and newAnimation is same");
            return;
        }
        FUAnimationBundleData fUAnimationBundleDataContainsAnimation = oldAnimation != null ? avatar.animation.containsAnimation(oldAnimation) : null;
        if (fUAnimationBundleDataContainsAnimation != null) {
            avatar.animation.reentrantLock$lib_core_release(new FrameActionExecutor$replaceAvatarAnimation$$inlined$let$lambda$1(fUAnimationBundleDataContainsAnimation, avatar, newAnimation, fUAnimationBundleDataContainsAnimation));
        }
        if (newAnimation != null) {
            avatar.animation.reentrantLock$lib_core_release(new FrameActionExecutor$replaceAvatarAnimation$$inlined$let$lambda$2(newAnimation, avatar));
        }
        if (avatar.getHasLoaded()) {
            getMFUAvatarDataConverter().converterReplaceAvatarAnimationBundle(avatar.getMAvatarId(), fUAnimationBundleDataContainsAnimation, newAnimation, this.mFUACompareData);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void replaceAvatarComponent(Avatar avatar, FUBundleData oldComponent, FUBundleData newComponent) {
        l.f(avatar, "avatar");
        if (l.a(oldComponent, newComponent) || !(oldComponent == null || newComponent == null || !oldComponent.isEqual(newComponent))) {
            FULogger.w(TAG, "oldComponent and newComponent is same");
            return;
        }
        FUBundleData componentByPath = oldComponent != null ? avatar.getComponentByPath(oldComponent.getPath()) : null;
        if (componentByPath != null) {
            avatar.reentrantLock$lib_core_release(new FrameActionExecutor$replaceAvatarComponent$$inlined$let$lambda$1(componentByPath, avatar));
        }
        if (newComponent != null) {
            avatar.reentrantLock$lib_core_release(new FrameActionExecutor$replaceAvatarComponent$$inlined$let$lambda$2(newComponent, avatar));
        }
        if (avatar.getHasLoaded()) {
            getMFUAvatarDataConverter().converterReplaceAvatarBundle(avatar.getMAvatarId(), componentByPath, newComponent, this.mFUACompareData);
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceBodyInvisibleList"), new AnonymousClass3(avatar, avatar.getComponentInvisibleList$lib_core_release()));
        }
    }

    public final void resetAvatarCurrentAnimation(Avatar avatar) {
        l.f(avatar, "avatar");
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_resetInstanceAnimation"), new C16551(avatar));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setAnimationGraphParam(Scene scene, String paramName, int paramValue) {
        l.f(scene, "scene");
        l.f(paramName, "paramName");
        scene.cameraAnimationGraph.getMGraphParamsMap$lib_core_release().put(paramName, Integer.valueOf(paramValue));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(scene.getMSceneId() + "_setCameraAnimationGraphParam_" + paramName, new C16561(scene, paramName, paramValue));
        }
    }

    public final void setAvatarAnimationGraphAndLogic(Avatar avatar, String graphJson, String logicJson) {
        l.f(avatar, "avatar");
        l.f(graphJson, "graphJson");
        l.f(logicJson, "logicJson");
        avatar.animationGraph.setMGraphJson$lib_core_release(graphJson);
        avatar.animationGraph.setMLogicJson$lib_core_release(logicJson);
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceAnimationGraphAndLogic"), new C16581(avatar, graphJson, logicJson));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setAvatarAnimationGraphParam(Avatar avatar, String paramName, int paramValue) {
        l.f(avatar, "avatar");
        l.f(paramName, "paramName");
        if (paramName.equals("BaseBlendNodeActiveIndex")) {
            avatar.animationGraph.setMCurrentLogicIndex$lib_core_release(paramValue);
        }
        avatar.animationGraph.getMGraphParamsMap$lib_core_release().put(paramName, Integer.valueOf(paramValue));
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(avatar.getMAvatarId() + "_setInstanceAnimationGraphParam_" + paramName, new C16591(avatar, paramName, paramValue));
        }
    }

    public final void setAvatarAnimationUVAnimArray(Avatar avatar, int[] animArray) {
        l.f(avatar, "avatar");
        l.f(animArray, "animArray");
        avatar.animation.setMUVAnimArray$lib_core_release(animArray);
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceUVAnimArray"), new C16631(avatar, animArray));
        }
    }

    public final void setAvatarBlendShapeEnableExpressionBlend(Avatar avatar, boolean enable) {
        l.f(avatar, "avatar");
        avatar.blendShape.setMEnableExpressionBlend$lib_core_release(Boolean.valueOf(enable));
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_enableInstanceExpressionBlend"), new C16641(avatar, enable));
        }
    }

    public final void setAvatarBlendShapeInputBlendShape(Avatar avatar, float[] expressionArray) {
        l.f(avatar, "avatar");
        l.f(expressionArray, "expressionArray");
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceBlendExpression"), new C16651(avatar, expressionArray));
        }
    }

    public final void setAvatarBlendShapeInputBlendShapeWeight(Avatar avatar, float[] widgetArray) {
        l.f(avatar, "avatar");
        l.f(widgetArray, "widgetArray");
        avatar.blendShape.setMInputBlendShapeWeight$lib_core_release(widgetArray);
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceExpressionWeight0"), new C16661(avatar, widgetArray));
        }
    }

    public final void setAvatarBlendShapeSystemBlendShapeWeight(Avatar avatar, float[] widgetArray) {
        l.f(avatar, "avatar");
        l.f(widgetArray, "widgetArray");
        avatar.blendShape.setMSystemBlendShapeWeight$lib_core_release(widgetArray);
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceExpressionWeight1"), new C16671(avatar, widgetArray));
        }
    }

    public final void setAvatarColor(Avatar avatar, String name, FUColorRGBData color) {
        l.f(avatar, "avatar");
        l.f(name, "name");
        l.f(color, "color");
        avatar.color.getMColorCache$lib_core_release().put(name, color);
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(avatar.getMAvatarId() + "_setInstanceColor_" + name, new C16681(avatar, name, color));
        }
    }

    public final void setAvatarColorIntensity(Avatar avatar, String name, float intensity) {
        l.f(avatar, "avatar");
        l.f(name, "name");
        avatar.color.getMColorIntensityCache$lib_core_release().put(name, Float.valueOf(intensity));
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(avatar.getMAvatarId() + "_setInstanceColorIntensity_" + name, new C16691(avatar, name, intensity));
        }
    }

    public final void setAvatarComponentColorByName(Avatar avatar, String name, FUColorRGBData color) {
        l.f(avatar, "avatar");
        l.f(name, "name");
        l.f(color, "color");
        FUBundleData component = avatar.getComponent(name);
        if (component != null) {
            avatar.color.getMComponentColorCache$lib_core_release().put(component, color);
            if (avatar.getHasLoaded()) {
                getAvatarParamMap(avatar.getMAvatarId()).put(avatar.getMAvatarId() + "_setInstanceFaceBeautyColor_" + name, new FrameActionExecutor$setAvatarComponentColorByName$$inlined$let$lambda$1(component, this, color, avatar, name));
            }
        }
    }

    public final void setAvatarDeformation(Avatar avatar, String key, float intensity) {
        l.f(avatar, "avatar");
        l.f(key, "key");
        avatar.deformation.getMDeformationCache$lib_core_release().put(key, Float.valueOf(intensity));
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(avatar.getMAvatarId() + "_setInstanceDeformation_" + key, new C16701(avatar, key, intensity));
        }
    }

    public final void setAvatarDelatTranslationFromDeltaScreenCoord(Avatar avatar, float deltaX, float deltaY) {
        l.f(avatar, "avatar");
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceDelatTranslationFromDeltaScreenCoord"), new C16711(avatar, deltaX, deltaY));
        }
    }

    public final void setAvatarDelatTranslationFromDeltaScreenCoordWithLimit(Avatar avatar, float deltaX, float deltaY, float xMinOffset, float yMinOffset, float xMaxOffset, float yMaxOffset) {
        l.f(avatar, "avatar");
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceDelatTranslationFromDeltaScreenCoordWithLimit"), new C16721(avatar, deltaX, deltaY, xMinOffset, yMinOffset, xMaxOffset, yMaxOffset));
        }
    }

    public final void setAvatarDynamicBoneEnableModelMatToBone(Avatar avatar, boolean enable) {
        l.f(avatar, "avatar");
        avatar.dynamicBone.setMEnableModelMatToBone$lib_core_release(Boolean.valueOf(enable));
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_enableInstanceModelMatToBone"), new C16731(avatar, enable));
        }
    }

    public final void setAvatarDynamicBoneEnableSingleDynamicBone(Avatar avatar, FUBundleData bundle, boolean enable) {
        l.f(avatar, "avatar");
        l.f(bundle, "bundle");
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_enableInstanceSingleDynamicBone"), new C16741(avatar, bundle, enable));
        }
    }

    public final void setAvatarDynamicBoneEnableTeleportMode(Avatar avatar, boolean enable) {
        l.f(avatar, "avatar");
        avatar.dynamicBone.setMEnableTeleportMode$lib_core_release(Boolean.valueOf(enable));
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_enableInstanceDynamicBoneTeleportMode"), new C16751(avatar, enable));
        }
    }

    public final void setAvatarDynamicBoneRefresh(Avatar avatar, boolean isImmediate) {
        l.f(avatar, "avatar");
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_refreshInstanceDynamicBone"), new C16761(avatar, isImmediate));
        }
    }

    public final void setAvatarDynamicBoneReset(Avatar avatar, boolean isImmediate) {
        l.f(avatar, "avatar");
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_resetInstanceDynamicBone"), new C16771(avatar, isImmediate));
        }
    }

    public final void setAvatarEyeFocusToCameraEnable(Avatar avatar, boolean enable) {
        l.f(avatar, "avatar");
        avatar.eyeFocusToCamera.setMEnableEyeFocusToCamera$lib_core_release(Boolean.valueOf(enable));
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_enableInstanceFocusEyeToCamera"), new C16781(avatar, enable));
        }
    }

    public final void setAvatarEyeFocusToCameraParams(Avatar avatar, float height, float distance, float weight) {
        l.f(avatar, "avatar");
        avatar.eyeFocusToCamera.setMHeight$lib_core_release(Float.valueOf(height));
        avatar.eyeFocusToCamera.setMDistance$lib_core_release(Float.valueOf(distance));
        avatar.eyeFocusToCamera.setMWeight$lib_core_release(Float.valueOf(weight));
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceFocusEyeToCameraParams"), new C16791(avatar, height, distance, weight));
        }
    }

    public final void setAvatarFacePup(Avatar avatar, String key, float intensity) {
        l.f(avatar, "avatar");
        l.f(key, "key");
        avatar.facePup.getMFacePupCache$lib_core_release().put(key, Float.valueOf(intensity));
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(avatar.getMAvatarId() + "_setInstanceFacePup_" + key, new C16801(avatar, key, intensity));
        }
    }

    public final void setAvatarFacePupEnable(Avatar avatar, boolean enable) {
        l.f(avatar, "avatar");
        avatar.facePup.setMEnableFacePup$lib_core_release(Boolean.valueOf(enable));
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_enableInstanceFaceUpMode"), new C16811(avatar, enable));
        }
    }

    public final void setAvatarProcessorConfigEnableFaceProcessorRotateByHeadCenter(Avatar avatar, boolean enable) {
        l.f(avatar, "avatar");
        avatar.processorConfig.setMEnableFaceProcessorRotateByHeadCenter$lib_core_release(Boolean.valueOf(enable));
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_enableInstanceFaceProcessorRotateByHeadCenter"), new C16821(avatar, enable));
        }
    }

    public final void setAvatarProcessorConfigEnableInstanceRiggingRetargeterBreathPalm(Avatar avatar, boolean enable) {
        l.f(avatar, "avatar");
        avatar.processorConfig.setMEnableInstanceRiggingRetargeterBreathPalm$lib_core_release(Boolean.valueOf(enable));
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_enableInstanceRiggingRetargeterBreathPalm"), new C16831(avatar, enable));
        }
    }

    public final void setAvatarProcessorConfigEyeRotationRange(Avatar avatar, float minPitchRange, float minYawRange, float minRollRange, float maxPitchRange, float maxYawRange, float maxRollRange) {
        l.f(avatar, "avatar");
        avatar.processorConfig.setMEyeRotationRange$lib_core_release(new float[]{minPitchRange, minYawRange, minRollRange, maxPitchRange, maxYawRange, maxRollRange});
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceEyeRotationRange"), new C16841(avatar, minPitchRange, minYawRange, minRollRange, maxPitchRange, maxYawRange, maxRollRange));
        }
    }

    public final void setAvatarProcessorConfigFaceProcessorOuterResultPtr(Avatar avatar, float[] bsData) {
        l.f(avatar, "avatar");
        l.f(bsData, "bsData");
        avatar.processorConfig.setMFaceProcessorOuterResultPtr$lib_core_release(bsData);
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceFaceProcessorOuterResultPtr"), new C16851(avatar, bsData));
        }
    }

    public final void setAvatarProcessorConfigHeadRotationZRange(Avatar avatar, float minRange, float maxRange) {
        l.f(avatar, "avatar");
        avatar.processorConfig.setMHeadRotationZRange$lib_core_release(new float[]{minRange, maxRange});
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceHeadRotationZRange"), new C16861(avatar, minRange, maxRange));
        }
    }

    public final void setAvatarProcessorConfigInstanceEnableHumanAnimDriver(Avatar avatar, boolean enable) {
        l.f(avatar, "avatar");
        avatar.processorConfig.setMInstanceEnableHumanAnimDriver$lib_core_release(Boolean.valueOf(enable));
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceEnableHumanAnimDriver"), new C16871(avatar, enable));
        }
    }

    public final void setAvatarProcessorConfigInstanceFaceProcessorFaceId(Avatar avatar, int faceId) {
        l.f(avatar, "avatar");
        avatar.processorConfig.setMInstanceFaceProcessorFaceId$lib_core_release(Integer.valueOf(faceId));
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceFaceProcessorFaceId"), new C16881(avatar, faceId));
        }
    }

    public final void setAvatarProcessorConfigInstanceFaceProcessorType(Avatar avatar, FUAIFaceProcessorTypeEnum type) {
        l.f(avatar, "avatar");
        l.f(type, "type");
        avatar.processorConfig.setMFaceProcessorType$lib_core_release(type);
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceFaceProcessorType"), new C16891(avatar, type));
        }
    }

    public final void setAvatarProcessorConfigInstanceHumanProcessorFaceProcessorRotationWeight(Avatar avatar, float weight) {
        l.f(avatar, "avatar");
        avatar.processorConfig.setMInstanceHumanProcessorFaceProcessorRotationWeight$lib_core_release(Float.valueOf(weight));
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceHumanProcessorFaceProcessorRotationWeight"), new C16901(avatar, weight));
        }
    }

    public final void setAvatarProcessorConfigInstanceHumanProcessorType(Avatar avatar, FUAIHumanProcessorTypeEnum processType) {
        l.f(avatar, "avatar");
        l.f(processType, "processType");
        avatar.processorConfig.setMFUAIHumanProcessorTypeEnum$lib_core_release(processType);
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceHumanProcessorType"), new C16911(avatar, processType));
        }
    }

    public final void setAvatarProcessorConfigInstanceRiggingRetargeterAvatarFixModeTransScale(Avatar avatar, FUAvatarFixModeTransScale transScale) {
        l.f(avatar, "avatar");
        l.f(transScale, "transScale");
        avatar.processorConfig.setMFUAvatarFixModeTransScale$lib_core_release(transScale);
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceRiggingRetargeterAvatarFixModeTransScale"), new C16921(avatar, transScale));
        }
    }

    public final void setAvatarProcessorConfigInstanceRiggingRetargeterAvatarFollowMode(Avatar avatar, FUAIHumanAvatarFollowModeEnum followMode) {
        l.f(avatar, "avatar");
        l.f(followMode, "followMode");
        avatar.processorConfig.setMFUAIHumanAvatarFollowModeEnum$lib_core_release(followMode);
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceRiggingRetargeterAvatarFollowMode"), new C16931(avatar, followMode));
        }
    }

    public final void setAvatarTransFormEnableRotateWithoutAnimationTranslation(Avatar avatar, boolean enable) {
        l.f(avatar, "avatar");
        avatar.transForm.setMEnableInstanceRotateWithoutAnimationTranslation$lib_core_release(Boolean.valueOf(enable));
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_enableInstanceRotateWithoutAnimationTranslation"), new C16941(avatar, enable));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setAvatarTransFormPosition(Avatar avatar, FUCoordinate3DData position) {
        l.f(avatar, "avatar");
        l.f(position, "position");
        avatar.transForm.setMPosition$lib_core_release(position);
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceTargetPosition"), new C16951(avatar, position));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setAvatarTransFormRotate(Avatar avatar, float rotate) {
        l.f(avatar, "avatar");
        avatar.transForm.setMRotate$lib_core_release(rotate);
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceTargetAngle"), new C16971(avatar, rotate));
        }
    }

    public final void setAvatarTransFormScaleDelta(Avatar avatar, float delta) {
        l.f(avatar, "avatar");
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceScaleDelta"), new C16991(avatar, delta));
        }
    }

    public final void setAvatarTransFormTargetPositionRange(Avatar avatar, float minX, float minY, float minZ, float maxX, float maxY, float maxZ) {
        l.f(avatar, "avatar");
        avatar.transForm.setMPositionRangeMinX$lib_core_release(Float.valueOf(minX));
        avatar.transForm.setMPositionRangeMinY$lib_core_release(Float.valueOf(minY));
        avatar.transForm.setMPositionRangeMinZ$lib_core_release(Float.valueOf(minZ));
        avatar.transForm.setMPositionRangeMaxX$lib_core_release(Float.valueOf(maxX));
        avatar.transForm.setMPositionRangeMaxY$lib_core_release(Float.valueOf(maxY));
        avatar.transForm.setMPositionRangeMaxZ$lib_core_release(Float.valueOf(maxZ));
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceTargetPositionRange"), new C17001(avatar, minX, minY, minZ, maxX, maxY, maxZ));
        }
    }

    public final void setAvatarTransFormTranslateDelta(Avatar avatar, float delta) {
        l.f(avatar, "avatar");
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceTranslateDelta"), new C17011(avatar, delta));
        }
    }

    public final void setAvatarTranslationZWithLimit(Avatar avatar, float value, float xMinOffset, float yMinOffset, float xMaxOffset, float yMaxOffset) {
        l.f(avatar, "avatar");
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceTranslationZWithLimit"), new C17021(avatar, value, xMinOffset, yMinOffset, xMaxOffset, yMaxOffset));
        }
    }

    public final void setSceneAnimationGraphAndLogic(Scene scene, String graphJson, String logicJson) {
        l.f(scene, "scene");
        l.f(graphJson, "graphJson");
        l.f(logicJson, "logicJson");
        scene.cameraAnimationGraph.setMGraphJson$lib_core_release(graphJson);
        scene.cameraAnimationGraph.setMLogicJson$lib_core_release(logicJson);
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_setCameraAnimationGraphAndLogic"), new C17031(scene, graphJson, logicJson));
        }
    }

    public final void setSceneBackgroundBundle(Scene scene, FUBundleData bundle) {
        l.f(scene, "scene");
        FUBundleData mBackgroundBundle$lib_core_release = scene.getMBackgroundBundle$lib_core_release();
        if (l.a(mBackgroundBundle$lib_core_release, bundle) || !(mBackgroundBundle$lib_core_release == null || bundle == null || !mBackgroundBundle$lib_core_release.isEqual(bundle))) {
            FULogger.w(TAG, "has loaded this bundle");
            return;
        }
        if (mBackgroundBundle$lib_core_release instanceof FUSceneCustomTextureBundleData) {
            ((FUSceneCustomTextureBundleData) mBackgroundBundle$lib_core_release).setMSceneId$lib_core_release(-1L);
        }
        if (bundle instanceof FUSceneCustomTextureBundleData) {
            FUSceneCustomTextureBundleData fUSceneCustomTextureBundleData = (FUSceneCustomTextureBundleData) bundle;
            fUSceneCustomTextureBundleData.setMSceneId$lib_core_release(scene.getMSceneId());
            fUSceneCustomTextureBundleData.setForeground$lib_core_release(true);
        }
        scene.setMBackgroundBundle$lib_core_release(bundle);
        if (scene.getHasLoaded()) {
            getMFUAvatarDataConverter().converterReplaceSceneBundle(scene.getMSceneId(), mBackgroundBundle$lib_core_release, bundle, this.mFUACompareData);
        }
    }

    public final void setSceneBackgroundColor(Scene scene, FUColorRGBData backgroundColor) {
        l.f(scene, "scene");
        scene.setMBackgroundColor$lib_core_release(backgroundColor);
        if (scene.getHasLoaded()) {
            LinkedHashMap<String, InterfaceC2906a<s>> sceneParamMap = getSceneParamMap(scene.getMSceneId());
            if (backgroundColor == null) {
                sceneParamMap.put(A.e(scene, new StringBuilder(), "_enableBackgroundColor"), new C17063(scene));
            } else {
                sceneParamMap.put(A.e(scene, new StringBuilder(), "_enableBackgroundColor"), new C17041(scene));
                sceneParamMap.put(A.e(scene, new StringBuilder(), "_setBackgroundColor"), new C17052(scene, backgroundColor));
            }
        }
    }

    public final void setSceneBusinessConfigAnimationDeltaTime(Scene scene, float time) {
        l.f(scene, "scene");
        scene.businessSupport.setMAnimationDeltaTime$lib_core_release(Float.valueOf(time));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_setAnimationDeltaTime"), new C17071(scene, time));
        }
    }

    public final void setSceneBusinessConfigEnableGroundReflection(Scene scene, boolean enable) {
        l.f(scene, "scene");
        scene.businessSupport.setMEnableGroundReflection$lib_core_release(Boolean.valueOf(enable));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_enableGroundReflection"), new C17081(scene, enable));
        }
    }

    public final void setSceneBusinessConfigEnableHDRRGBA16F(Scene scene, boolean enable) {
        l.f(scene, "scene");
        scene.businessSupport.setMEnableHDRRGBA16F$lib_core_release(Boolean.valueOf(enable));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_enableHDRRGBA16F"), new C17091(scene, enable));
        }
    }

    public final void setSceneBusinessConfigEnableRender(Scene scene, boolean enable) {
        l.f(scene, "scene");
        scene.businessSupport.setMEnableRender$lib_core_release(Boolean.valueOf(enable));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_enableRender"), new C17101(scene, enable));
        }
    }

    public final void setSceneBusinessConfigEnableSetAnimationTime(Scene scene, boolean enable) {
        l.f(scene, "scene");
        scene.businessSupport.setMEnableSetAnimationTime$lib_core_release(Boolean.valueOf(enable));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_enableSetAnimationTime"), new C17111(scene, enable));
        }
    }

    public final void setSceneBusinessConfigEnableTrigger(Scene scene, boolean enable) {
        l.f(scene, "scene");
        scene.businessSupport.setMEnableTrigger$lib_core_release(Boolean.valueOf(enable));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_enableTrigger"), new C17121(scene, enable));
        }
    }

    public final void setSceneBusinessConfigGroundReflectionHeight(Scene scene, float height) {
        l.f(scene, "scene");
        scene.businessSupport.setMGroundReflectionHeight$lib_core_release(Float.valueOf(height));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_setGroundReflectionHeight"), new C17131(scene, height));
        }
    }

    public final void setSceneBusinessConfigGroundReflectionParameters(Scene scene, float maxTransparency, float maxDistance) {
        l.f(scene, "scene");
        scene.businessSupport.setMGroundReflectionMaxTransparency$lib_core_release(Float.valueOf(maxTransparency));
        scene.businessSupport.setMGroundReflectionMaxDistance$lib_core_release(Float.valueOf(maxDistance));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_setGroundReflectionParameters"), new C17141(scene, maxTransparency, maxDistance));
        }
    }

    public final void setSceneBusinessConfigResetAnimationTime(Scene scene) {
        l.f(scene, "scene");
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_resetAnimationTime"), new C17151(scene));
        }
    }

    public final void setSceneCameraAnimation(Scene scene, FUAnimationBundleData animation) {
        l.f(scene, "scene");
        FUAnimationBundleData mAnimationBundleData$lib_core_release = scene.cameraAnimation.getMAnimationBundleData$lib_core_release();
        if (l.a(mAnimationBundleData$lib_core_release, animation) || !(animation == null || mAnimationBundleData$lib_core_release == null || !l.a(animation.getPath(), mAnimationBundleData$lib_core_release.getPath()))) {
            FULogger.w(TAG, "animation has same set");
            return;
        }
        scene.cameraAnimation.setMAnimationBundleData$lib_core_release(animation);
        if (scene.getHasLoaded()) {
            getMFUAvatarDataConverter().converterReplaceSceneAnimationBundle(scene.getMSceneId(), mAnimationBundleData$lib_core_release, animation, this.mFUACompareData);
        }
    }

    public final void setSceneCameraEnableRenderCamera(Scene scene, boolean enable) {
        l.f(scene, "scene");
        scene.camera.setMEnableRenderCamera$lib_core_release(Boolean.valueOf(enable));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_enableRenderCamera"), new C17161(scene, enable));
        }
    }

    public final void setSceneCameraProjectionMatrixFov(Scene scene, float fov) {
        l.f(scene, "scene");
        scene.camera.setMRenderFov$lib_core_release(Float.valueOf(fov));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_setProjectionMatrixFov"), new C17171(scene, fov));
        }
    }

    public final void setSceneCameraProjectionMatrixOrthoSize(Scene scene, float fov) {
        l.f(scene, "scene");
        scene.camera.setMRenderOrthSize$lib_core_release(Float.valueOf(fov));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_setProjectionMatrixOrthoSize"), new C17181(scene, fov));
        }
    }

    public final void setSceneCameraProjectionMatrixZfar(Scene scene, float far) {
        l.f(scene, "scene");
        scene.camera.setMZFar$lib_core_release(Float.valueOf(far));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_setProjectionMatrixZfar"), new C17191(scene, far));
        }
    }

    public final void setSceneCameraProjectionMatrixZnear(Scene scene, float near) {
        l.f(scene, "scene");
        scene.camera.setMZNear$lib_core_release(Float.valueOf(near));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_setProjectionMatrixZnear"), new C17201(scene, near));
        }
    }

    public final void setSceneForegroundBundle(Scene scene, FUBundleData bundle) {
        l.f(scene, "scene");
        FUBundleData mForegroundBundle$lib_core_release = scene.getMForegroundBundle$lib_core_release();
        if (l.a(mForegroundBundle$lib_core_release, bundle) || !(mForegroundBundle$lib_core_release == null || bundle == null || !mForegroundBundle$lib_core_release.isEqual(bundle))) {
            FULogger.w(TAG, "has loaded this bundle");
            return;
        }
        if (mForegroundBundle$lib_core_release instanceof FUSceneCustomTextureBundleData) {
            ((FUSceneCustomTextureBundleData) mForegroundBundle$lib_core_release).setMSceneId$lib_core_release(-1L);
        }
        if (bundle instanceof FUSceneCustomTextureBundleData) {
            FUSceneCustomTextureBundleData fUSceneCustomTextureBundleData = (FUSceneCustomTextureBundleData) bundle;
            fUSceneCustomTextureBundleData.setMSceneId$lib_core_release(scene.getMSceneId());
            fUSceneCustomTextureBundleData.setForeground$lib_core_release(false);
        }
        scene.setMForegroundBundle$lib_core_release(bundle);
        if (scene.getHasLoaded()) {
            getMFUAvatarDataConverter().converterReplaceSceneBundle(scene.getMSceneId(), mForegroundBundle$lib_core_release, bundle, this.mFUACompareData);
        }
    }

    public final void setSceneLightingBundle(Scene scene, FUBundleData bundle) {
        l.f(scene, "scene");
        FUBundleData mLightingBundle$lib_core_release = scene.getMLightingBundle$lib_core_release();
        if (l.a(mLightingBundle$lib_core_release, bundle) || !(mLightingBundle$lib_core_release == null || bundle == null || !mLightingBundle$lib_core_release.isEqual(bundle))) {
            FULogger.w(TAG, "has loaded this bundle");
            return;
        }
        scene.setMLightingBundle$lib_core_release(bundle);
        if (scene.getHasLoaded()) {
            getMFUAvatarDataConverter().converterReplaceSceneBundle(scene.getMSceneId(), mLightingBundle$lib_core_release, bundle, this.mFUACompareData);
        }
    }

    public final void setSceneLightingEnableLowQualityLighting(Scene scene, boolean enable) {
        l.f(scene, "scene");
        scene.setMEnableLowQualityLighting$lib_core_release(Boolean.valueOf(enable));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_enableLowQualityLighting"), new C17211(scene, enable));
        }
    }

    public final void setSceneProcessorEnableARModel(Scene scene, boolean enable) {
        l.f(scene, "scene");
        scene.processorConfig.setMEnableARModel$lib_core_release(Boolean.valueOf(enable));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_enableARMode"), new C17221(scene, enable));
        }
    }

    public final void setSceneProcessorEnableDynamicBone(Scene scene, boolean enable) {
        l.f(scene, "scene");
        scene.processorConfig.setMEnableDynamicBone$lib_core_release(Boolean.valueOf(enable));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_enableDynamicBone"), new C17231(scene, enable));
        }
    }

    public final void setSceneProcessorEnableFaceProcessor(Scene scene, boolean enable) {
        l.f(scene, "scene");
        scene.processorConfig.setMEnableFaceProcessor$lib_core_release(Boolean.valueOf(enable));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_enableFaceProcessor"), new C17241(scene, enable));
        }
    }

    public final void setSceneProcessorEnableFaceProcessorTransitionWhenDetectFace(Scene scene, boolean enable) {
        l.f(scene, "scene");
        scene.processorConfig.setMEnableFaceProcessorTransitionWhenDetectFace$lib_core_release(Boolean.valueOf(enable));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_enableFaceProcessorTransitionWhenDetectFace"), new C17251(scene, enable));
        }
    }

    public final void setSceneProcessorEnableFaceProcessorTransitionWhenLostFace(Scene scene, boolean enable) {
        l.f(scene, "scene");
        scene.processorConfig.setMEnableFaceProcessorTransitionWhenLostFace$lib_core_release(Boolean.valueOf(enable));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_enableFaceProcessorTransitionWhenLostFace"), new C17261(scene, enable));
        }
    }

    public final void setSceneProcessorEnableHumanProcessor(Scene scene, boolean enable) {
        l.f(scene, "scene");
        scene.processorConfig.setMEnableHumanProcessor$lib_core_release(Boolean.valueOf(enable));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_enableHumanProcessor"), new C17271(scene, enable));
        }
    }

    public final void setSceneProcessorEnableRiggingBVHInputProcessor(Scene scene, boolean enable) {
        l.f(scene, "scene");
        scene.processorConfig.setMEnableRiggingBVHInputProcessor$lib_core_release(Boolean.valueOf(enable));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_enableRiggingBVHInputProcessor"), new C17281(scene, enable));
        }
    }

    public final void setSceneProcessorRiggingBVHInputProcessorConfig(Scene scene, byte[] bvhHeaderBuffer, byte[] retargetMappingBuffer) {
        l.f(scene, "scene");
        l.f(bvhHeaderBuffer, "bvhHeaderBuffer");
        l.f(retargetMappingBuffer, "retargetMappingBuffer");
        scene.processorConfig.setMBvhHeaderBuffer$lib_core_release(bvhHeaderBuffer);
        scene.processorConfig.setMRetargetMappingBuffer$lib_core_release(retargetMappingBuffer);
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_setRiggingBVHInputProcessorConfig"), new C17291(scene, bvhHeaderBuffer, retargetMappingBuffer));
        }
    }

    public final void setSceneProcessorRiggingBVHInputProcessorMotionFrame(Scene scene, float[] motionFrameBuffer) {
        l.f(scene, "scene");
        l.f(motionFrameBuffer, "motionFrameBuffer");
        scene.processorConfig.setMMotionFrameBuffer$lib_core_release(motionFrameBuffer);
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_setRiggingBVHInputProcessorMotionFrame"), new C17301(scene, motionFrameBuffer));
        }
    }

    public final void setSceneProcessorTrackScene(Scene scene, ProcessorConfig.TrackScene trackConfig) {
        l.f(scene, "scene");
        l.f(trackConfig, "trackConfig");
        scene.processorConfig.setMTrackScene$lib_core_release(trackConfig);
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_humanProcessorSet3DScene"), new C17311(scene, trackConfig));
        }
    }

    public final void setSceneShadowEnableShadow(Scene scene, boolean enable) {
        l.f(scene, "scene");
        scene.setMEnableShadow$lib_core_release(Boolean.valueOf(enable));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_enableShadow"), new C17321(scene, enable));
        }
    }

    public final void setSceneShadowPCFLevel(Scene scene, int level) {
        l.f(scene, "scene");
        scene.setMShadowPCFLevel$lib_core_release(Integer.valueOf(level));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(A.e(scene, new StringBuilder(), "_setInstanceShadowPCFLevel"), new C17331(scene, level));
        }
    }

    public final void startAvatarCurrentAnimation(Avatar avatar) {
        l.f(avatar, "avatar");
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_startInstanceAnimation"), new C17341(avatar));
        }
    }

    public final void stopAvatarCurrentAnimation(Avatar avatar) {
        l.f(avatar, "avatar");
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_stopInstanceAnimation"), new C17351(avatar));
        }
    }

    public final void switchAvatarAnimationGraphLogicNode(Avatar avatar, FULogicNodeSwitchEnum logicNode) {
        l.f(avatar, "avatar");
        l.f(logicNode, "logicNode");
        int i10 = WhenMappings.$EnumSwitchMapping$0[logicNode.ordinal()];
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                i11 = 3;
                if (i10 != 3) {
                    throw new h();
                }
            }
        }
        setAvatarAnimationGraphParam(avatar, "BaseBlendNodeActiveIndex", i11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void addAvatarComponent(Avatar avatar, List<? extends FUBundleData> components) {
        l.f(avatar, "avatar");
        l.f(components, "components");
        Iterator<T> it = components.iterator();
        while (it.hasNext()) {
            addAvatarComponent(avatar, (FUBundleData) it.next());
        }
    }

    private final void setAvatarPlayAnimationBundle(Avatar avatar, FUEmotionBundleData emotion) {
        if (avatar.getHasLoaded()) {
            this.mFUACompareData.getAvatarEmotionPlayMap().put(Long.valueOf(avatar.getMAvatarId()), emotion);
        }
    }

    public final void setAnimationGraphParam(Scene scene, String paramName, float paramValue) {
        l.f(scene, "scene");
        l.f(paramName, "paramName");
        scene.cameraAnimationGraph.getMGraphParamsMap$lib_core_release().put(paramName, Float.valueOf(paramValue));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(scene.getMSceneId() + "_setCameraAnimationGraphParam_" + paramName, new AnonymousClass2(scene, paramName, paramValue));
        }
    }

    public final void setAvatarAnimationGraphParam(Avatar avatar, String paramName, float paramValue) {
        l.f(avatar, "avatar");
        l.f(paramName, "paramName");
        avatar.animationGraph.getMGraphParamsMap$lib_core_release().put(paramName, Float.valueOf(paramValue));
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(avatar.getMAvatarId() + "_setInstanceAnimationGraphParam_" + paramName, new C16602(avatar, paramName, paramValue));
        }
    }

    public final void playAvatarAnimation(Avatar avatar, FUEmotionBundleData emotion) {
        l.f(avatar, "avatar");
        l.f(emotion, "emotion");
        FUEmotionBundleData fUEmotionBundleDataContainsAnimation = avatar.animation.containsAnimation(emotion);
        if (fUEmotionBundleDataContainsAnimation == null) {
            avatar.animation.setMCurrentEmotion$lib_core_release(emotion);
            replaceAvatarAnimation(avatar, null, emotion);
            setAvatarPlayAnimationBundle(avatar, emotion);
        } else {
            avatar.animation.setMCurrentEmotion$lib_core_release(fUEmotionBundleDataContainsAnimation);
            setAvatarPlayAnimationBundle(avatar, fUEmotionBundleDataContainsAnimation);
        }
    }

    public final void setAnimationGraphParam(Scene scene, String paramName, boolean paramValue) {
        l.f(scene, "scene");
        l.f(paramName, "paramName");
        scene.cameraAnimationGraph.getMGraphParamsMap$lib_core_release().put(paramName, Boolean.valueOf(paramValue));
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(scene.getMSceneId() + "_setCameraAnimationGraphParam_" + paramName, new C16573(scene, paramName, paramValue));
        }
    }

    public final void setAvatarAnimationGraphParam(Avatar avatar, String paramName, boolean paramValue) {
        l.f(avatar, "avatar");
        l.f(paramName, "paramName");
        avatar.animationGraph.getMGraphParamsMap$lib_core_release().put(paramName, Boolean.valueOf(paramValue));
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(avatar.getMAvatarId() + "_setInstanceAnimationGraphParam_" + paramName, new C16613(avatar, paramName, paramValue));
        }
    }

    public final void setAvatarTransFormPosition(Avatar avatar, FUCoordinate3DData position, int frameCount) {
        l.f(avatar, "avatar");
        l.f(position, "position");
        avatar.transForm.setMPosition$lib_core_release(position);
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceTargetPosition"), new C16962(avatar, position, frameCount));
        }
    }

    public final void setAvatarTransFormRotate(Avatar avatar, float rotate, int frameCount) {
        l.f(avatar, "avatar");
        avatar.transForm.setMRotate$lib_core_release(rotate);
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceTargetAngle"), new C16982(avatar, rotate, frameCount));
        }
    }

    public final void setAnimationGraphParam(Scene scene, String paramName, String paramValue) {
        l.f(scene, "scene");
        l.f(paramName, "paramName");
        l.f(paramValue, "paramValue");
        scene.cameraAnimationGraph.getMGraphParamsMap$lib_core_release().put(paramName, paramValue);
        if (scene.getHasLoaded()) {
            getSceneParamMap(scene.getMSceneId()).put(scene.getMSceneId() + "_setCameraAnimationGraphParam_" + paramName, new AnonymousClass4(scene, paramName, paramValue));
        }
    }

    public final void setAvatarAnimationGraphParam(Avatar avatar, String paramName, String paramValue) {
        l.f(avatar, "avatar");
        l.f(paramName, "paramName");
        l.f(paramValue, "paramValue");
        avatar.animationGraph.getMGraphParamsMap$lib_core_release().put(paramName, paramValue);
        if (avatar.getHasLoaded()) {
            getAvatarParamMap(avatar.getMAvatarId()).put(avatar.getMAvatarId() + "_setInstanceAnimationGraphParam_" + paramName, new C16624(avatar, paramName, paramValue));
        }
    }

    public final void replaceAvatarComponent(Avatar avatar, List<? extends FUBundleData> oldComponents, List<? extends FUBundleData> newComponents) {
        l.f(avatar, "avatar");
        l.f(oldComponents, "oldComponents");
        l.f(newComponents, "newComponents");
        ArrayList arrayList = new ArrayList(oldComponents);
        ArrayList arrayList2 = new ArrayList(newComponents);
        ArrayList arrayList3 = new ArrayList();
        for (FUBundleData fUBundleData : newComponents) {
            for (FUBundleData fUBundleData2 : oldComponents) {
                if (fUBundleData.isEqual(fUBundleData2)) {
                    arrayList2.remove(fUBundleData);
                    arrayList.remove(fUBundleData2);
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            FUBundleData componentByPath = avatar.getComponentByPath(((FUBundleData) it.next()).getPath());
            if (componentByPath != null) {
                arrayList3.add(componentByPath);
                avatar.reentrantLock$lib_core_release(new FrameActionExecutor$replaceAvatarComponent$$inlined$forEach$lambda$1(componentByPath, avatar, arrayList3));
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            avatar.reentrantLock$lib_core_release(new FrameActionExecutor$replaceAvatarComponent$$inlined$forEach$lambda$2((FUBundleData) it2.next(), avatar));
        }
        if (avatar.getHasLoaded()) {
            getMFUAvatarDataConverter().converterReplaceAvatarBundle(avatar.getMAvatarId(), arrayList3, arrayList2, this.mFUACompareData);
            getAvatarParamMap(avatar.getMAvatarId()).put(N2.e(avatar, new StringBuilder(), "_setInstanceBodyInvisibleList"), new AnonymousClass7(avatar, avatar.getComponentInvisibleList$lib_core_release()));
        }
    }
}
