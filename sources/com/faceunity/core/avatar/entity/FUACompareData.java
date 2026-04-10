package com.faceunity.core.avatar.entity;

import We.s;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUEmotionBundleData;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR3\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r`\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R3\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r`\u000e8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R'\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR'\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u00178\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR3\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000bj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u000e8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0010\u001a\u0004\b\u001f\u0010\u0012RS\u0010 \u001a>\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00040\u0015j\b\u0012\u0004\u0012\u00020\u0004`\u00170\u000bj\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00040\u0015j\b\u0012\u0004\u0012\u00020\u0004`\u0017`\u000e8\u0006¢\u0006\f\n\u0004\b \u0010\u0010\u001a\u0004\b!\u0010\u0012RS\u0010\"\u001a>\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00040\u0015j\b\u0012\u0004\u0012\u00020\u0004`\u00170\u000bj\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00040\u0015j\b\u0012\u0004\u0012\u00020\u0004`\u0017`\u000e8\u0006¢\u0006\f\n\u0004\b\"\u0010\u0010\u001a\u0004\b#\u0010\u0012R3\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000bj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u000e8\u0006¢\u0006\f\n\u0004\b$\u0010\u0010\u001a\u0004\b%\u0010\u0012R3\u0010&\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f`\u000e8\u0006¢\u0006\f\n\u0004\b&\u0010\u0010\u001a\u0004\b'\u0010\u0012R3\u0010(\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f`\u000e8\u0006¢\u0006\f\n\u0004\b(\u0010\u0010\u001a\u0004\b)\u0010\u0012R3\u0010+\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020*0\u000bj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020*`\u000e8\u0006¢\u0006\f\n\u0004\b+\u0010\u0010\u001a\u0004\b,\u0010\u0012Rk\u0010-\u001aV\u0012\u0004\u0012\u00020\u0004\u0012 \u0012\u001e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\f`\u000e0\u000bj*\u0012\u0004\u0012\u00020\u0004\u0012 \u0012\u001e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\f`\u000e`\u000e8\u0006¢\u0006\f\n\u0004\b-\u0010\u0010\u001a\u0004\b.\u0010\u0012Rk\u0010/\u001aV\u0012\u0004\u0012\u00020\u0004\u0012 \u0012\u001e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\f`\u000e0\u000bj*\u0012\u0004\u0012\u00020\u0004\u0012 \u0012\u001e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\f`\u000e`\u000e8\u0006¢\u0006\f\n\u0004\b/\u0010\u0010\u001a\u0004\b0\u0010\u0012RS\u00102\u001a>\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002010\u0015j\b\u0012\u0004\u0012\u000201`\u00170\u000bj\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002010\u0015j\b\u0012\u0004\u0012\u000201`\u0017`\u000e8\u0006¢\u0006\f\n\u0004\b2\u0010\u0010\u001a\u0004\b3\u0010\u0012RS\u00104\u001a>\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002010\u0015j\b\u0012\u0004\u0012\u000201`\u00170\u000bj\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002010\u0015j\b\u0012\u0004\u0012\u000201`\u0017`\u000e8\u0006¢\u0006\f\n\u0004\b4\u0010\u0010\u001a\u0004\b5\u0010\u0012R\u0083\u0001\u00108\u001an\u0012\u0004\u0012\u00020\u0004\u0012,\u0012*\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u000207060\u000bj\u0014\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020706`\u000e0\u000bj6\u0012\u0004\u0012\u00020\u0004\u0012,\u0012*\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u000207060\u000bj\u0014\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020706`\u000e`\u000e8\u0006¢\u0006\f\n\u0004\b8\u0010\u0010\u001a\u0004\b9\u0010\u0012R\u0083\u0001\u0010:\u001an\u0012\u0004\u0012\u00020\u0004\u0012,\u0012*\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u000207060\u000bj\u0014\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020706`\u000e0\u000bj6\u0012\u0004\u0012\u00020\u0004\u0012,\u0012*\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u000207060\u000bj\u0014\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020706`\u000e`\u000e8\u0006¢\u0006\f\n\u0004\b:\u0010\u0010\u001a\u0004\b;\u0010\u0012Rk\u0010<\u001aV\u0012\u0004\u0012\u00020\u0004\u0012 \u0012\u001e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\f`\u000e0\u000bj*\u0012\u0004\u0012\u00020\u0004\u0012 \u0012\u001e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\f`\u000e`\u000e8\u0006¢\u0006\f\n\u0004\b<\u0010\u0010\u001a\u0004\b=\u0010\u0012Rk\u0010>\u001aV\u0012\u0004\u0012\u00020\u0004\u0012 \u0012\u001e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\f`\u000e0\u000bj*\u0012\u0004\u0012\u00020\u0004\u0012 \u0012\u001e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\f`\u000e`\u000e8\u0006¢\u0006\f\n\u0004\b>\u0010\u0010\u001a\u0004\b?\u0010\u0012RS\u0010@\u001a>\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002010\u0015j\b\u0012\u0004\u0012\u000201`\u00170\u000bj\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002010\u0015j\b\u0012\u0004\u0012\u000201`\u0017`\u000e8\u0006¢\u0006\f\n\u0004\b@\u0010\u0010\u001a\u0004\bA\u0010\u0012RS\u0010B\u001a>\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002010\u0015j\b\u0012\u0004\u0012\u000201`\u00170\u000bj\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002010\u0015j\b\u0012\u0004\u0012\u000201`\u0017`\u000e8\u0006¢\u0006\f\n\u0004\bB\u0010\u0010\u001a\u0004\bC\u0010\u0012R3\u0010D\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002010\u000bj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u000201`\u000e8\u0006¢\u0006\f\n\u0004\bD\u0010\u0010\u001a\u0004\bE\u0010\u0012R3\u0010G\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020F0\u000bj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020F`\u000e8\u0006¢\u0006\f\n\u0004\bG\u0010\u0010\u001a\u0004\bH\u0010\u0012RS\u0010K\u001a>\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f0Ij\b\u0012\u0004\u0012\u00020\f`J0\u000bj\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f0Ij\b\u0012\u0004\u0012\u00020\f`J`\u000e8\u0006¢\u0006\f\n\u0004\bK\u0010\u0010\u001a\u0004\bL\u0010\u0012RS\u0010M\u001a>\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002010Ij\b\u0012\u0004\u0012\u000201`J0\u000bj\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002010Ij\b\u0012\u0004\u0012\u000201`J`\u000e8\u0006¢\u0006\f\n\u0004\bM\u0010\u0010\u001a\u0004\bN\u0010\u0012RS\u0010O\u001a>\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f0Ij\b\u0012\u0004\u0012\u00020\f`J0\u000bj\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f0Ij\b\u0012\u0004\u0012\u00020\f`J`\u000e8\u0006¢\u0006\f\n\u0004\bO\u0010\u0010\u001a\u0004\bP\u0010\u0012RS\u0010Q\u001a>\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002010Ij\b\u0012\u0004\u0012\u000201`J0\u000bj\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002010Ij\b\u0012\u0004\u0012\u000201`J`\u000e8\u0006¢\u0006\f\n\u0004\bQ\u0010\u0010\u001a\u0004\bR\u0010\u0012R\u0083\u0001\u0010S\u001an\u0012\u0004\u0012\u00020\u0004\u0012,\u0012*\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u000207060\u000bj\u0014\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020706`\u000e0\u000bj6\u0012\u0004\u0012\u00020\u0004\u0012,\u0012*\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u000207060\u000bj\u0014\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020706`\u000e`\u000e8\u0006¢\u0006\f\n\u0004\bS\u0010\u0010\u001a\u0004\bT\u0010\u0012R\u0083\u0001\u0010U\u001an\u0012\u0004\u0012\u00020\u0004\u0012,\u0012*\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u000207060\u000bj\u0014\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020706`\u000e0\u000bj6\u0012\u0004\u0012\u00020\u0004\u0012,\u0012*\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u000207060\u000bj\u0014\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020706`\u000e`\u000e8\u0006¢\u0006\f\n\u0004\bU\u0010\u0010\u001a\u0004\bV\u0010\u0012¨\u0006W"}, d2 = {"Lcom/faceunity/core/avatar/entity/FUACompareData;", "", "<init>", "()V", "", "dataTime", "J", "getDataTime", "()J", "setDataTime", "(J)V", "Ljava/util/LinkedHashMap;", "Lcom/faceunity/core/entity/FUBundleData;", "", "Lkotlin/collections/LinkedHashMap;", "bundleRemoveMap", "Ljava/util/LinkedHashMap;", "getBundleRemoveMap", "()Ljava/util/LinkedHashMap;", "bundleAddMap", "getBundleAddMap", "Ljava/util/ArrayList;", "Lcom/faceunity/core/avatar/entity/FUASceneData;", "Lkotlin/collections/ArrayList;", "sceneRemoveList", "Ljava/util/ArrayList;", "getSceneRemoveList", "()Ljava/util/ArrayList;", "sceneAddList", "getSceneAddList", "sceneReplaceMap", "getSceneReplaceMap", "sceneUnbindAvatarMap", "getSceneUnbindAvatarMap", "sceneBindAvatarMap", "getSceneBindAvatarMap", "sceneReplaceAvatarMap", "getSceneReplaceAvatarMap", "sceneBindConfigMap", "getSceneBindConfigMap", "sceneUnbindConfigMap", "getSceneUnbindConfigMap", "", "sceneItemListJsonMap", "getSceneItemListJsonMap", "sceneBindHandleMap", "getSceneBindHandleMap", "sceneUnbindHandleMap", "getSceneUnbindHandleMap", "Lcom/faceunity/core/entity/FUAnimationBundleData;", "sceneBindAnimationMap", "getSceneBindAnimationMap", "sceneUnbindAnimationMap", "getSceneUnbindAnimationMap", "Lkotlin/Function0;", "LWe/s;", "sceneParamsMap", "getSceneParamsMap", "scenePriorityParamsMap", "getScenePriorityParamsMap", "avatarBindHandleMap", "getAvatarBindHandleMap", "avatarUnbindHandleMap", "getAvatarUnbindHandleMap", "avatarBindAnimationMap", "getAvatarBindAnimationMap", "avatarUnbindAnimationMap", "getAvatarUnbindAnimationMap", "avatarAnimationPlayMap", "getAvatarAnimationPlayMap", "Lcom/faceunity/core/entity/FUEmotionBundleData;", "avatarEmotionPlayMap", "getAvatarEmotionPlayMap", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "avatarBindAnimationExecuteMap", "getAvatarBindAnimationExecuteMap", "avatarBindAnimationParamsExecuteMap", "getAvatarBindAnimationParamsExecuteMap", "avatarUnbindAnimationExecuteMap", "getAvatarUnbindAnimationExecuteMap", "avatarUnbindAnimationParamsExecuteMap", "getAvatarUnbindAnimationParamsExecuteMap", "avatarParamsMap", "getAvatarParamsMap", "avatarPriorityParamsMap", "getAvatarPriorityParamsMap", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUACompareData {
    private long dataTime = System.currentTimeMillis();
    private final LinkedHashMap<FUBundleData, Integer> bundleRemoveMap = new LinkedHashMap<>();
    private final LinkedHashMap<FUBundleData, Integer> bundleAddMap = new LinkedHashMap<>();
    private final ArrayList<FUASceneData> sceneRemoveList = new ArrayList<>();
    private final ArrayList<FUASceneData> sceneAddList = new ArrayList<>();
    private final LinkedHashMap<Long, Long> sceneReplaceMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, ArrayList<Long>> sceneUnbindAvatarMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, ArrayList<Long>> sceneBindAvatarMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, Long> sceneReplaceAvatarMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, FUBundleData> sceneBindConfigMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, FUBundleData> sceneUnbindConfigMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, String> sceneItemListJsonMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, LinkedHashMap<String, FUBundleData>> sceneBindHandleMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, LinkedHashMap<String, FUBundleData>> sceneUnbindHandleMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, ArrayList<FUAnimationBundleData>> sceneBindAnimationMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, ArrayList<FUAnimationBundleData>> sceneUnbindAnimationMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, LinkedHashMap<String, InterfaceC2906a<s>>> sceneParamsMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, LinkedHashMap<String, InterfaceC2906a<s>>> scenePriorityParamsMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, LinkedHashMap<String, FUBundleData>> avatarBindHandleMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, LinkedHashMap<String, FUBundleData>> avatarUnbindHandleMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, ArrayList<FUAnimationBundleData>> avatarBindAnimationMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, ArrayList<FUAnimationBundleData>> avatarUnbindAnimationMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, FUAnimationBundleData> avatarAnimationPlayMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, FUEmotionBundleData> avatarEmotionPlayMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, HashSet<FUBundleData>> avatarBindAnimationExecuteMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, HashSet<FUAnimationBundleData>> avatarBindAnimationParamsExecuteMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, HashSet<FUBundleData>> avatarUnbindAnimationExecuteMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, HashSet<FUAnimationBundleData>> avatarUnbindAnimationParamsExecuteMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, LinkedHashMap<String, InterfaceC2906a<s>>> avatarParamsMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, LinkedHashMap<String, InterfaceC2906a<s>>> avatarPriorityParamsMap = new LinkedHashMap<>();

    public final LinkedHashMap<Long, FUAnimationBundleData> getAvatarAnimationPlayMap() {
        return this.avatarAnimationPlayMap;
    }

    public final LinkedHashMap<Long, HashSet<FUBundleData>> getAvatarBindAnimationExecuteMap() {
        return this.avatarBindAnimationExecuteMap;
    }

    public final LinkedHashMap<Long, ArrayList<FUAnimationBundleData>> getAvatarBindAnimationMap() {
        return this.avatarBindAnimationMap;
    }

    public final LinkedHashMap<Long, HashSet<FUAnimationBundleData>> getAvatarBindAnimationParamsExecuteMap() {
        return this.avatarBindAnimationParamsExecuteMap;
    }

    public final LinkedHashMap<Long, LinkedHashMap<String, FUBundleData>> getAvatarBindHandleMap() {
        return this.avatarBindHandleMap;
    }

    public final LinkedHashMap<Long, FUEmotionBundleData> getAvatarEmotionPlayMap() {
        return this.avatarEmotionPlayMap;
    }

    public final LinkedHashMap<Long, LinkedHashMap<String, InterfaceC2906a<s>>> getAvatarParamsMap() {
        return this.avatarParamsMap;
    }

    public final LinkedHashMap<Long, LinkedHashMap<String, InterfaceC2906a<s>>> getAvatarPriorityParamsMap() {
        return this.avatarPriorityParamsMap;
    }

    public final LinkedHashMap<Long, HashSet<FUBundleData>> getAvatarUnbindAnimationExecuteMap() {
        return this.avatarUnbindAnimationExecuteMap;
    }

    public final LinkedHashMap<Long, ArrayList<FUAnimationBundleData>> getAvatarUnbindAnimationMap() {
        return this.avatarUnbindAnimationMap;
    }

    public final LinkedHashMap<Long, HashSet<FUAnimationBundleData>> getAvatarUnbindAnimationParamsExecuteMap() {
        return this.avatarUnbindAnimationParamsExecuteMap;
    }

    public final LinkedHashMap<Long, LinkedHashMap<String, FUBundleData>> getAvatarUnbindHandleMap() {
        return this.avatarUnbindHandleMap;
    }

    public final LinkedHashMap<FUBundleData, Integer> getBundleAddMap() {
        return this.bundleAddMap;
    }

    public final LinkedHashMap<FUBundleData, Integer> getBundleRemoveMap() {
        return this.bundleRemoveMap;
    }

    public final long getDataTime() {
        return this.dataTime;
    }

    public final ArrayList<FUASceneData> getSceneAddList() {
        return this.sceneAddList;
    }

    public final LinkedHashMap<Long, ArrayList<FUAnimationBundleData>> getSceneBindAnimationMap() {
        return this.sceneBindAnimationMap;
    }

    public final LinkedHashMap<Long, ArrayList<Long>> getSceneBindAvatarMap() {
        return this.sceneBindAvatarMap;
    }

    public final LinkedHashMap<Long, FUBundleData> getSceneBindConfigMap() {
        return this.sceneBindConfigMap;
    }

    public final LinkedHashMap<Long, LinkedHashMap<String, FUBundleData>> getSceneBindHandleMap() {
        return this.sceneBindHandleMap;
    }

    public final LinkedHashMap<Long, String> getSceneItemListJsonMap() {
        return this.sceneItemListJsonMap;
    }

    public final LinkedHashMap<Long, LinkedHashMap<String, InterfaceC2906a<s>>> getSceneParamsMap() {
        return this.sceneParamsMap;
    }

    public final LinkedHashMap<Long, LinkedHashMap<String, InterfaceC2906a<s>>> getScenePriorityParamsMap() {
        return this.scenePriorityParamsMap;
    }

    public final ArrayList<FUASceneData> getSceneRemoveList() {
        return this.sceneRemoveList;
    }

    public final LinkedHashMap<Long, Long> getSceneReplaceAvatarMap() {
        return this.sceneReplaceAvatarMap;
    }

    public final LinkedHashMap<Long, Long> getSceneReplaceMap() {
        return this.sceneReplaceMap;
    }

    public final LinkedHashMap<Long, ArrayList<FUAnimationBundleData>> getSceneUnbindAnimationMap() {
        return this.sceneUnbindAnimationMap;
    }

    public final LinkedHashMap<Long, ArrayList<Long>> getSceneUnbindAvatarMap() {
        return this.sceneUnbindAvatarMap;
    }

    public final LinkedHashMap<Long, FUBundleData> getSceneUnbindConfigMap() {
        return this.sceneUnbindConfigMap;
    }

    public final LinkedHashMap<Long, LinkedHashMap<String, FUBundleData>> getSceneUnbindHandleMap() {
        return this.sceneUnbindHandleMap;
    }

    public final void setDataTime(long j10) {
        this.dataTime = j10;
    }
}
