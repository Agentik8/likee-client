# Likee DEX analysis report

Java files scanned: 21827
Files with auth/email/birthday matches: 307

## DEX inputs

- /tmp/likee-dex/classes10.dex
- /tmp/likee-dex/classes11.dex
- /tmp/likee-dex/classes12.dex
- /tmp/likee-dex/classes13.dex
- /tmp/likee-dex/classes14.dex
- /tmp/likee-dex/classes15.dex
- /tmp/likee-dex/classes16.dex
- /tmp/likee-dex/classes17.dex
- /tmp/likee-dex/classes18.dex
- /tmp/likee-dex/classes19.dex
- /tmp/likee-dex/classes20.dex
- /tmp/likee-dex/classes21.dex
- /tmp/likee-dex/classes22.dex
- /tmp/likee-dex/classes23.dex
- /tmp/likee-dex/classes24.dex
- /tmp/likee-dex/classes25.dex
- /tmp/likee-dex/classes26.dex
- /tmp/likee-dex/classes27.dex
- /tmp/likee-dex/classes28.dex
- /tmp/likee-dex/classes29.dex
- /tmp/likee-dex/classes30.dex
- /tmp/likee-dex/classes31.dex
- /tmp/likee-dex/classes32.dex
- /tmp/likee-dex/classes34.dex
- /tmp/likee-dex/classes35.dex
- /tmp/likee-dex/classes36.dex
- /tmp/likee-dex/classes37.dex
- /tmp/likee-dex/classes4.dex
- /tmp/likee-dex/classes41.dex
- /tmp/likee-dex/classes5.dex
- /tmp/likee-dex/classes9.dex

## Matching source excerpts

### `com/bytedance/creativex/mediaimport/repository/internal/cursor/AbstractMediaCursorParser.java`

...
253:             /* renamed from: invoke, reason: collision with other method in class */
254:             public /* bridge */ /* synthetic */ Object m55559invoke() {
255:                 return Integer.valueOf(invoke());
256:             }
257:         });
258:         this.f632i = x.y(new Function0<Integer>() { // from class: com.bytedance.creativex.mediaimport.repository.internal.cursor.AbstractMediaCursorParser$rootPathLength$2
259:             public final int invoke() {
260:                 StringBuilder sb = new StringBuilder();
261:                 File externalStorageDirectory = Environment.getExternalStorageDirectory();
262:                 Intrinsics.checkNotNullExpressionValue(externalStorageDirectory, "Environment.getExternalStorageDirectory()");
263:                 sb.append(externalStorageDirectory.getPath());
264:                 sb.append(File.separator);

### `com/bytedance/creativex/mediaimport/repository/internal/main/MediaItemInternal.java`

...
96:         this.prebuiltUri = uri;
97:         this.tags = new ArrayList();
98:     }
99: 
100:     public /* synthetic */ MediaItemInternal(u4g u4gVar, MediaType mediaType, long j, long j2, String str, int i, int i2, long j3, long j4, String str2, String str3, String str4, String str5, String str6, int i3, Uri uri, int i4, DefaultConstructorMarker defaultConstructorMarker) {
101:         this(u4gVar, mediaType, (i4 & 4) != 0 ? 0L : j, (i4 & 8) != 0 ? 0L : j2, (i4 & 16) != 0 ? "" : str, i, i2, (i4 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? 0L : j3, (i4 & 256) != 0 ? 0L : j4, (i4 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? null : str2, (i4 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? null : str3, (i4 & 2048) != 0 ? null : str4, (i4 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? null : str5, (i4 & 8192) != 0 ? null : str6, (i4 & 16384) != 0 ? -1 : i3
102:     }
103: 
104:     private final Uri component16() {
105:         return this.prebuiltUri;
106:     }
107: 
108:     private final String component5() {
109:         return this.pathBeforeQ;
110:     }
111: 
112:     public static /* synthetic */ MediaItemInternal copy$default(MediaItemInternal mediaItemInternal, u4g u4gVar, MediaType mediaType, long j, long j2, String str, int i, int i2, long j3, long j4, String str2, String str3, String str4, String str5, String str6, int i3, Uri uri, int i4, Object obj) {
113:         return mediaItemInternal.copy((i4 & 1) != 0 ? mediaItemInternal.getSourceType() : u4gVar, (i4 & 2) != 0 ? mediaItemInternal.getType() : mediaType, (i4 & 4) != 0 ? mediaItemInternal.getDate() : j, (i4 & 8) != 0 ? mediaItemInternal.getId() : j2, (i4 & 16) != 0 ? mediaItemInternal.pathBeforeQ : str, (i4 & 32) != 0 ? mediaItemInternal.getWidth() : i, (i4 & 64) != 0 ? mediaItemInternal.getHeight() : i2, (i4 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? mediaItemInternal.getSize() : j3
114:     }
115: 
116:     @Override // com.bytedance.creativex.mediaimport.repository.api.IMediaItem
117:     public void addTags(@NotNull List<String> list) {
118:         Intrinsics.checkNotNullParameter(list, "tags");
119:         getTags().addAll(list);

### `com/bytedance/creativex/mediaimport/view/internal/base/BaseMediaSelectListView.java`

...
369:         }
370: 
371:         /* JADX WARN: Illegal instructions before constructor call */
372:         public /* synthetic */ C0199w(int i, int i2, boolean z, boolean z2, boolean z3, int i3, boolean z4, float f, float f2, int i4, boolean z5, boolean z6, Function1 function1, RecyclerView.n nVar, Function1 function12, double d, float f3, float f4, RecyclerView.f fVar, lqa lqaVar, mqa mqaVar, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, Function1 function13, Function1 function14, boolean z12, boolean z13, boolean z14, Function1 function15, Function1 function16, Function2 fun
373:             int i7 = (i5 & 1) != 0 ? 4 : i;
374:             this(i7, (i5 & 2) != 0 ? i7 : i2, (i5 & 4) != 0 ? true : z, (i5 & 8) != 0 ? true : z2, (i5 & 16) != 0 ? false : z3, (i5 & 32) != 0 ? 20 : i3, (i5 & 64) != 0 ? false : z4, (i5 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? 1.0f : f, (i5 & 256) != 0 ? 0.0f : f2, (i5 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? 0 : i4, (i5 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? false : z5, (i5 & 2048) != 0 ? false : z6, (i5 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? null : f
375:         }
376: 
377:         /* renamed from: A */
378:         public final int m842A() {
379:             return this.f857z;
380:         }

### `com/bytedance/ies/nle/editor_jni/NLEEditorJniJNI.java`

...
3989: 
3990:     public static final native void NLETrack_setVolume(long j, NLETrack nLETrack, float f);
3991: 
3992:     public static final native long NLETrack_split(long j, NLETrack nLETrack, long j2);
3993: 
3994:     public static final native long NLETrack_splitGetBackSlotPair(long j, NLETrack nLETrack, long j2);
3995: 
3996:     public static final native long NLETrack_splitInSpecificSlot(long j, NLETrack nLETrack, long j2, long j3, NLETrackSlot nLETrackSlot);
3997: 
3998:     public static final native long NLETrack_splitSegCurvePointInSlot(long j, NLETrack nLETrack, long j2, long j3, NLETrackSlot nLETrackSlot);
3999: 
4000:     public static final native long NLETrack_splitSeqCurvePointInSlot(long j, NLETrack nLETrack, long j2, long j3, NLETrackSlot nLETrackSlot);

### `com/bytedance/ies/nle/editor_jni/NLETrack.java`

...
313:             return null;
314:         }
315:         return new NLETrackSlot(jNLETrack_split, true);
316:     }
317: 
318:     public PairSlotSlot splitGetBackSlotPair(long j) {
319:         return new PairSlotSlot(NLEEditorJniJNI.NLETrack_splitGetBackSlotPair(this.swigCPtr, this, j), true);
320:     }
321: 
322:     public PairSlotSlot splitInSpecificSlot(long j, NLETrackSlot nLETrackSlot) {
323:         return new PairSlotSlot(NLEEditorJniJNI.NLETrack_splitInSpecificSlot(this.swigCPtr, this, j, NLETrackSlot.getCPtr(nLETrackSlot), nLETrackSlot), true);
324:     }
325: 

### `com/bytedance/ies/nle/mediapublic/util/MediaUtils.java`

...
334:                         int i11 = videoFileInfo.bitrate;
335:                         int i12 = videoFileInfo.fps;
336:                         int i13 = videoFileInfo.codec;
337:                         int i14 = videoFileInfo.duration;
338:                         String videoEncodeTypeByID = VEUtils.getVideoEncodeTypeByID(i13);
339:                         Intrinsics.checkNotNullExpressionValue(videoEncodeTypeByID, "VEUtils.getVideoEncodeTypeByID(veInfo.codec)");
340:                         videoMetaDataInfo = new VideoMetaDataInfo(str, i7, i8, i9, i10, i11, i12, i13, i14, videoEncodeTypeByID);
341:                     }
342:                 }
343:                 REAL_VIDEO_INFO_CACHE.put(str, videoMetaDataInfo);
344:             }
345:         } catch (Throwable th2) {

### `com/bytedance/ies/nle/mediapublic/util/MediaUtilsKt.java`

...
17: /* loaded from: /tmp/likee-dex/classes21.dex */
18: public final class MediaUtilsKt {
19:     @NotNull
20:     public static final VideoMetaDataInfo ignoreAngle(@NotNull VideoMetaDataInfo videoMetaDataInfo) {
21:         Intrinsics.checkNotNullParameter(videoMetaDataInfo, "$this$ignoreAngle");
22:         return (videoMetaDataInfo.getRotation() == 90 || videoMetaDataInfo.getRotation() == 270) ? videoMetaDataInfo.copy((TEDefine.TEFilterAjustmentType.INTENSITY_TYPE_ADJUSTMENT_COLOR_FADE & 1) != 0 ? videoMetaDataInfo.path : null, (TEDefine.TEFilterAjustmentType.INTENSITY_TYPE_ADJUSTMENT_COLOR_FADE & 2) != 0 ? videoMetaDataInfo.width : videoMetaDataInfo.getHeight(), (TEDefine.TEFilterAjustmentType.INTENSITY_TYPE_ADJUSTMENT_COLOR_FADE & 4) != 0 ? videoMetaDataInfo.height : videoMetaDataInfo.ge
23:     }
24: 
25:     public static final int imagePixelCount(@Nullable String str) {
26:         if (TextUtils.isEmpty(str) || !new File(str).exists()) {
27:             return 0;
28:         }

### `com/bytedance/ies/nle/mediapublic/util/NLE2VEUtilsKt.java`

...
282:         return nLEClipAlgorithmParam;
283:     }
284: 
285:     @NotNull
286:     public static final NLE_ENCODE_BITRATE_MODE toNLEEncodeBitrateMode(@NotNull VEVideoEncodeSettings.ENCODE_BITRATE_MODE encode_bitrate_mode) {
287:         Intrinsics.checkNotNullParameter(encode_bitrate_mode, "$this$toNLEEncodeBitrateMode");
288:         int i = WhenMappings.$EnumSwitchMapping$8[encode_bitrate_mode.ordinal()];
289:         return i != 1 ? i != 2 ? i != 3 ? i != 4 ? NLE_ENCODE_BITRATE_MODE.ENCODE_BITRATE_ABR : NLE_ENCODE_BITRATE_MODE.ENCODE_BITRATE_VBR : NLE_ENCODE_BITRATE_MODE.ENCODE_BITRATE_QP : NLE_ENCODE_BITRATE_MODE.ENCODE_BITRATE_CRF : NLE_ENCODE_BITRATE_MODE.ENCODE_BITRATE_ABR;
290:     }
291: 
292:     @NotNull
293:     public static final NLE_ENCODE_PRESET toNLEEncodePreset(@NotNull VEVideoEncodeSettings.ENCODE_PRESET encode_preset) {
294:         Intrinsics.checkNotNullParameter(encode_preset, "$this$toNLEEncodePreset");
295:         switch (WhenMappings.$EnumSwitchMapping$11[encode_preset.ordinal()]) {
296:             case 1:
297:                 return NLE_ENCODE_PRESET.ENCODE_LEVEL_FAST;
298:             case 2:
299:                 return NLE_ENCODE_PRESET.ENCODE_LEVEL_FASTER;
300:             case 3:
...
318:         }
319:     }
320: 
321:     @NotNull
322:     public static final NLE_ENCODE_PRESET toNLEEncodePreset(@NotNull VEVideoEncodePreset vEVideoEncodePreset) {
323:         Intrinsics.checkNotNullParameter(vEVideoEncodePreset, "$this$toNLEEncodePreset");
324:         switch (WhenMappings.$EnumSwitchMapping$10[vEVideoEncodePreset.ordinal()]) {
325:             case 1:
326:                 return NLE_ENCODE_PRESET.ENCODE_LEVEL_FAST;
327:             case 2:
328:                 return NLE_ENCODE_PRESET.ENCODE_LEVEL_FASTER;
329:             case 3:
...
347:         }
348:     }
349: 
350:     @NotNull
351:     public static final NLE_ENCODE_STANDARD toNLEEncodeStandard(@NotNull VEVideoEncodeSettings.ENCODE_STANDARD encode_standard) {
352:         Intrinsics.checkNotNullParameter(encode_standard, "$this$toNLEEncodeStandard");
353:         int i = WhenMappings.$EnumSwitchMapping$4[encode_standard.ordinal()];
354:         return i != 1 ? i != 2 ? i != 3 ? NLE_ENCODE_STANDARD.ENCODE_STANDARD_H264 : NLE_ENCODE_STANDARD.ENCODE_STANDARD_MPEG4 : NLE_ENCODE_STANDARD.ENCODE_STANDARD_ByteVC1 : NLE_ENCODE_STANDARD.ENCODE_STANDARD_H264;
355:     }
356: 
357:     @NotNull
358:     public static final NLE_GET_FRAME_FLAGS toNLEGetFrameFlags(@NotNull VEEditor.GET_FRAMES_FLAGS get_frames_flags) throws Exception {
...
477:         return 180.0f;
478:     }
479: 
480:     @NotNull
481:     public static final NLEVideoCompileEncodeSettings toNLEVideoCompileEncodeSettings(@NotNull VEVideoCompileEncodeSettings vEVideoCompileEncodeSettings) {
482:         Intrinsics.checkNotNullParameter(vEVideoCompileEncodeSettings, "$this$toNLEVideoCompileEncodeSettings");
483:         NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettings = new NLEVideoCompileEncodeSettings();
484:         nLEVideoCompileEncodeSettings.setUseHWEncoder(vEVideoCompileEncodeSettings.useHWEncoder);
485:         nLEVideoCompileEncodeSettings.setEnableHwBufferEncode(vEVideoCompileEncodeSettings.enableHwBufferEncode);
486:         nLEVideoCompileEncodeSettings.setIsSupportHWEncoder(vEVideoCompileEncodeSettings.isSupportHWEncoder);
487:         VEVideoHWEncodeSettings vEVideoHWEncodeSettings = vEVideoCompileEncodeSettings.mHWEncodeSetting;
488:         Intrinsics.checkNotNullExpressionValue(vEVideoHWEncodeSettings, "mHWEncodeSetting");
489:         nLEVideoCompileEncodeSettings.setMHWEncodeSetting(toNLEVideoHWEncodeSettings(vEVideoHWEncodeSettings));
490:         VEVideoSWEncodeSettings vEVideoSWEncodeSettings = vEVideoCompileEncodeSettings.mSWEncodeSetting;
491:         Intrinsics.checkNotNullExpressionValue(vEVideoSWEncodeSettings, "mSWEncodeSetting");
492:         nLEVideoCompileEncodeSettings.setMSWEncodeSetting(toNLEVideoSWEncodeSettings(vEVideoSWEncodeSettings));
493:         return nLEVideoCompileEncodeSettings;
494:     }
495: 
496:     @NotNull
497:     public static final NLE_ENCODE_PROFILE toNLEVideoEncodeProfile(@NotNull VEVideoEncodeSettings.ENCODE_PROFILE encode_profile) {
498:         Intrinsics.checkNotNullParameter(encode_profile, "$this$toNLEVideoEncodeProfile");
499:         int i = WhenMappings.$EnumSwitchMapping$6[encode_profile.ordinal()];
500:         return i != 1 ? i != 2 ? i != 3 ? i != 4 ? NLE_ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN : NLE_ENCODE_PROFILE.ENCODE_PROFILE_MAIN : NLE_ENCODE_PROFILE.ENCODE_PROFILE_HIGH : NLE_ENCODE_PROFILE.ENCODE_PROFILE_BASELINE : NLE_ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN;
501:     }
502: 
503:     @NotNull
504:     public static final NLE_ENCODE_PROFILE toNLEVideoEncodeProfile(@NotNull VEVideoEncodeProfile vEVideoEncodeProfile) {
505:         Intrinsics.checkNotNullParameter(vEVideoEncodeProfile, "$this$toNLEVideoEncodeProfile");
506:         int i = WhenMappings.$EnumSwitchMapping$5[vEVideoEncodeProfile.ordinal()];
507:         return i != 1 ? i != 2 ? i != 3 ? i != 4 ? NLE_ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN : NLE_ENCODE_PROFILE.ENCODE_PROFILE_MAIN : NLE_ENCODE_PROFILE.ENCODE_PROFILE_HIGH : NLE_ENCODE_PROFILE.ENCODE_PROFILE_BASELINE : NLE_ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN;
508:     }
509: 
510:     @NotNull
511:     public static final VEVideoEncodeSettings.ENCODE_PROFILE toNLEVideoEncodeProfile(@NotNull NLE_ENCODE_PROFILE nle_encode_profile) {
512:         Intrinsics.checkNotNullParameter(nle_encode_profile, "$this$toNLEVideoEncodeProfile");
513:         int i = WhenMappings.$EnumSwitchMapping$7[nle_encode_profile.ordinal()];
514:         return i != 1 ? i != 2 ? i != 3 ? i != 4 ? VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN : VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_MAIN : VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_HIGH : VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_BASELINE : VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN;
515:     }
516: 
517:     /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
518:     @NotNull
519:     /*
520:         Code decompiled incorrectly, please refer to instructions dump.
521:     */
522:     public static final NLEVideoEncodeSettings toNLEVideoEncodeSettings(@NotNull VEVideoEncodeSettings vEVideoEncodeSettings) {
523:         NLE_COMPILE_TYPE nle_compile_type;
524:         Intrinsics.checkNotNullParameter(vEVideoEncodeSettings, "$this$toNLEVideoEncodeSettings");
525:         NLEVideoEncodeSettings nLEVideoEncodeSettings = new NLEVideoEncodeSettings();
526:         VEVideoEncodeSettings.COMPILE_TYPE compile_type = vEVideoEncodeSettings.compileType;
527:         if (compile_type != null) {
528:             switch (WhenMappings.$EnumSwitchMapping$16[compile_type.ordinal()]) {
529:                 case 1:
530:                     nle_compile_type = NLE_COMPILE_TYPE.COMPILE_TYPE_MP4;
...
584:             Intrinsics.checkNotNullExpressionValue(watermarkParam, "watermarkParam");
585:             nLEVideoEncodeSettings.setMWatermarkParam(toNLEWatermarkParam(watermarkParam));
586:         }
587:         if (vEVideoEncodeSettings.getWatermarkCompileEncodeSetting() != null) {
588:             VEVideoCompileEncodeSettings watermarkCompileEncodeSetting = vEVideoEncodeSettings.getWatermarkCompileEncodeSetting();
589:             Intrinsics.checkNotNullExpressionValue(watermarkCompileEncodeSetting, "watermarkCompileEncodeSetting");
590:             nLEVideoEncodeSettings.setMVideoWatermarkCompileEncodeSetting(toNLEVideoCompileEncodeSettings(watermarkCompileEncodeSetting));
591:         }
592:         if (vEVideoEncodeSettings.getVideoCompileEncodeSetting() != null) {
593:             VEVideoCompileEncodeSettings videoCompileEncodeSetting = vEVideoEncodeSettings.getVideoCompileEncodeSetting();
594:             Intrinsics.checkNotNullExpressionValue(videoCompileEncodeSetting, "videoCompileEncodeSetting");
595:             nLEVideoEncodeSettings.setMVideoCompileEncodeSetting(toNLEVideoCompileEncodeSettings(videoCompileEncodeSetting));
596:         }
597:         nLEVideoEncodeSettings.setMOptRemuxWithCopy(vEVideoEncodeSettings.isOptRemuxWithCopy());
598:         if (vEVideoEncodeSettings.getDescription() != null) {
599:             nLEVideoEncodeSettings.setMDescription(vEVideoEncodeSettings.getDescription());
600:         }
...
624:         return nLEVideoEncodeSettings;
625:     }
626: 
627:     @NotNull
628:     public static final NLEVideoHWEncodeSettings toNLEVideoHWEncodeSettings(@NotNull VEVideoHWEncodeSettings vEVideoHWEncodeSettings) {
629:         Intrinsics.checkNotNullParameter(vEVideoHWEncodeSettings, "$this$toNLEVideoHWEncodeSettings");
630:         NLEVideoHWEncodeSettings nLEVideoHWEncodeSettings = new NLEVideoHWEncodeSettings();
631:         nLEVideoHWEncodeSettings.setMBitrate(vEVideoHWEncodeSettings.mBitrate);
632:         nLEVideoHWEncodeSettings.setMProfile(toNLEVideoEncodeProfile(VEVideoEncodeProfile.values()[vEVideoHWEncodeSettings.mProfile]));
633:         nLEVideoHWEncodeSettings.setMHp_bitrate_ratio((float) vEVideoHWEncodeSettings.mHp_bitrate_ratio);
634:         nLEVideoHWEncodeSettings.setMFullHd_bitrate_ratio((float) vEVideoHWEncodeSettings.mFullHd_bitrate_ratio);
635:         nLEVideoHWEncodeSettings.setMSd_bitrate_ratio((float) vEVideoHWEncodeSettings.mSd_bitrate_ratio);
...
661:         return nLEVideoInvisibleWatermark;
662:     }
663: 
664:     @NotNull
665:     public static final NLEVideoSWEncodeSettings toNLEVideoSWEncodeSettings(@NotNull VEVideoSWEncodeSettings vEVideoSWEncodeSettings) {
666:         Intrinsics.checkNotNullParameter(vEVideoSWEncodeSettings, "$this$toNLEVideoSWEncodeSettings");
667:         NLEVideoSWEncodeSettings nLEVideoSWEncodeSettings = new NLEVideoSWEncodeSettings();
668:         nLEVideoSWEncodeSettings.setMCrf(vEVideoSWEncodeSettings.mCrf);
669:         nLEVideoSWEncodeSettings.setMQPOffset(vEVideoSWEncodeSettings.mQPOffset);
670:         nLEVideoSWEncodeSettings.setMBps(vEVideoSWEncodeSettings.mBps);
671:         nLEVideoSWEncodeSettings.setMBitrateMode(toNLEEncodeBitrateMode(VEVideoEncodeSettings.ENCODE_BITRATE_MODE.values()[vEVideoSWEncodeSettings.mBitrateMode]));
672:         nLEVideoSWEncodeSettings.setMPreset(toNLEEncodePreset(VEVideoEncodePreset.values()[vEVideoSWEncodeSettings.mPreset]));
...
767:         return nLEWatermarkParam;
768:     }
769: 
770:     @NotNull
771:     public static final VEVideoEncodeSettings.ENCODE_BITRATE_MODE toVEBitrateMode(@NotNull NLE_ENCODE_BITRATE_MODE nle_encode_bitrate_mode) {
772:         Intrinsics.checkNotNullParameter(nle_encode_bitrate_mode, "$this$toVEBitrateMode");
773:         int i = WhenMappings.$EnumSwitchMapping$9[nle_encode_bitrate_mode.ordinal()];
774:         return i != 1 ? i != 2 ? i != 3 ? i != 4 ? VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_ABR : VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_VBR : VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_QP : VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_CRF : VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_ABR;
775:     }
776: 
777:     @NotNull
778:     public static final VEClipAlgorithmParam toVEClipAlgorithmParam(@NotNull NLEClipAlgorithmParam nLEClipAlgorithmParam) {
...
787:         return vEClipAlgorithmParam;
788:     }
789: 
790:     @NotNull
791:     public static final VEVideoEncodeSettings.ENCODE_STANDARD toVEEncodeStandard(@NotNull NLE_ENCODE_STANDARD nle_encode_standard) {
792:         Intrinsics.checkNotNullParameter(nle_encode_standard, "$this$toVEEncodeStandard");
793:         int i = WhenMappings.$EnumSwitchMapping$3[nle_encode_standard.ordinal()];
794:         return i != 1 ? i != 2 ? i != 3 ? VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_H264 : VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_MPEG4 : VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_ByteVC1 : VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_H264;
795:     }
796: 
797:     @NotNull
798:     public static final VEEditor.GET_FRAMES_FLAGS toVEGetFrameFlags(@NotNull NLE_GET_FRAME_FLAGS nle_get_frame_flags) {
...
896:         return 0;
897:     }
898: 
899:     @NotNull
900:     public static final VEVideoEncodePreset toVEVideoEncodePreset(@NotNull NLE_ENCODE_PRESET nle_encode_preset) {
901:         Intrinsics.checkNotNullParameter(nle_encode_preset, "$this$toVEVideoEncodePreset");
902:         switch (WhenMappings.$EnumSwitchMapping$12[nle_encode_preset.ordinal()]) {
903:             case 1:
904:                 return VEVideoEncodePreset.ENCODE_LEVEL_FAST;
905:             case 2:
906:                 return VEVideoEncodePreset.ENCODE_LEVEL_FASTER;
907:             case 3:
...
931:     /*
932:         Code decompiled incorrectly, please refer to instructions dump.
933:     */
934:     public static final VEVideoEncodeSettings toVEVideoEncodeSettings(@NotNull NLEVideoEncodeSettings nLEVideoEncodeSettings, @Nullable PlayerScene playerScene) throws JSONException {
935:         VEVideoEncodeSettings.COMPILE_TYPE compile_type;
936:         Intrinsics.checkNotNullParameter(nLEVideoEncodeSettings, "$this$toVEVideoEncodeSettings");
937:         VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
938:         NLE_COMPILE_TYPE compileType = nLEVideoEncodeSettings.getCompileType();
939:         if (compileType != null) {
940:             switch (WhenMappings.$EnumSwitchMapping$17[compileType.ordinal()]) {
941:                 case 1:
942:                     compile_type = VEVideoEncodeSettings.COMPILE_TYPE.COMPILE_TYPE_MP4;
...
989:         VEVideoEncodeSettings.Builder gopSize = watermarkVideoRes.setVideoBitrateMode(toVEBitrateMode(bitrateMode2)).setFps(nLEVideoEncodeSettings.getFps()).setGopSize(nLEVideoEncodeSettings.getGopSize());
990:         NLE_ENCODE_PRESET swPreset = nLEVideoEncodeSettings.getSwPreset();
991:         Intrinsics.checkNotNullExpressionValue(swPreset, "swPreset");
992:         VEVideoEncodeSettings.Builder encodePreset = gopSize.setEncodePreset(toVEVideoEncodeSettingsPreset(swPreset));
993:         NLE_ENCODE_STANDARD encodeStandard = nLEVideoEncodeSettings.getEncodeStandard();
994:         Intrinsics.checkNotNullExpressionValue(encodeStandard, "encodeStandard");
995:         VEVideoEncodeSettings.Builder encodeStandard2 = encodePreset.setEncodeStandard(toVEEncodeStandard(encodeStandard));
996:         NLE_ENCODE_PROFILE encodeProfile = nLEVideoEncodeSettings.getEncodeProfile();
997:         Intrinsics.checkNotNullExpressionValue(encodeProfile, "encodeProfile");
998:         VEVideoEncodeSettings.Builder enableRemuxVideoForShoot = encodeStandard2.setEncodeProfile(toNLEVideoEncodeProfile(encodeProfile)).setSwMaxrate(nLEVideoEncodeSettings.getSwMaxrate()).setSupportHwEnc(nLEVideoEncodeSettings.getIsSupportHWEncoder()).setHwBufferEnc(nLEVideoEncodeSettings.getEnableHwBufferEncode()).setEnableRemuxVideoForByteVC(nLEVideoEncodeSettings.getEnableByteVCRemuxVideo()).setEnableRemuxVideo(nLEVideoEncodeSettings.getEnableRemuxVideo()).setEnableRemuxVideoForRotation(nLE
999:         NLEWatermarkParam mWatermarkParam = nLEVideoEncodeSettings.getMWatermarkParam();
1000:         Intrinsics.checkNotNullExpressionValue(mWatermarkParam, "mWatermarkParam");
1001:         VEVideoEncodeSettings.Builder resolutionAlignment = enableRemuxVideoForShoot.setWatermarkParam(toVEWatermarkParam(mWatermarkParam)).opRemuxWithCopying(nLEVideoEncodeSettings.getMOptRemuxWithCopy()).setMetaDescription(nLEVideoEncodeSettings.getMDescription()).setMetaComment(nLEVideoEncodeSettings.getMComment()).setCompileSoftInfo(nLEVideoEncodeSettings.getMCompileSoftInfo()).enableRecordingMp4(nLEVideoEncodeSettings.getMRecordingMp4()).enableReEncodeOpt(nLEVideoEncodeSettings.getMReEncode
1002:         VecInt mKeyFramePoints = nLEVideoEncodeSettings.getMKeyFramePoints();
1003:         Intrinsics.checkNotNullExpressionValue(mKeyFramePoints, "mKeyFramePoints");
1004:         VEVideoEncodeSettings vEVideoEncodeSettingsBuild = resolutionAlignment.setKeyFramePoints(CollectionsKt.E0(mKeyFramePoints)).setExternalSettings(nLEVideoEncodeSettings.getExternalSettingsJsonStr()).setEnableAvInterLeave(nLEVideoEncodeSettings.getEnableAvInterleave()).enableHdr10BitEncode(nLEVideoEncodeSettings.getEnableHdr10BitEncode()).setVideoInvisibleWatermarkSettings(toVEVideoInvisibleWatermark(nLEVideoEncodeSettings.getMVideoInvisibleWatermark())).build();
1005:         Intrinsics.checkNotNullExpressionValue(vEVideoEncodeSettingsBuild, "it");
1006:         vEVideoEncodeSettingsBuild.setEnableRemuxVideoRes(nLEVideoEncodeSettings.getEnableRemuxVideoRes());
1007:         vEVideoEncodeSettingsBuild.setEnableInterLeave(nLEVideoEncodeSettings.getEnableInterLeave());
1008:         vEVideoEncodeSettingsBuild.setImageCompileQuality(nLEVideoEncodeSettings.getImageQuality());
1009:         Intrinsics.checkNotNullExpressionValue(vEVideoEncodeSettingsBuild, "VEVideoEncodeSettings.Bu…= imageQuality\n\n        }");
1010:         return vEVideoEncodeSettingsBuild;
1011:     }
1012: 
1013:     public static /* synthetic */ VEVideoEncodeSettings toVEVideoEncodeSettings$default(NLEVideoEncodeSettings nLEVideoEncodeSettings, PlayerScene playerScene, int i, Object obj) {
1014:         if ((i & 1) != 0) {
1015:             playerScene = null;
...
1017:         return toVEVideoEncodeSettings(nLEVideoEncodeSettings, playerScene);
1018:     }
1019: 
1020:     @NotNull
1021:     public static final VEVideoEncodeSettings.ENCODE_PRESET toVEVideoEncodeSettingsPreset(@NotNull NLE_ENCODE_PRESET nle_encode_preset) {
1022:         Intrinsics.checkNotNullParameter(nle_encode_preset, "$this$toVEVideoEncodeSettingsPreset");
1023:         switch (WhenMappings.$EnumSwitchMapping$13[nle_encode_preset.ordinal()]) {
1024:             case 1:
1025:                 return VEVideoEncodeSettings.ENCODE_PRESET.ENCODE_LEVEL_FAST;
1026:             case 2:
1027:                 return VEVideoEncodeSettings.ENCODE_PRESET.ENCODE_LEVEL_FASTER;
1028:             case 3:

### `com/bytedance/ies/nle/mediapublic/util/VideoMetaDataInfo.java`

...
77:         this(null, 0, 0, 0, 0, 0, 0, 0, 0, null, 1023, null);
78:     }
79: 
80:     public VideoMetaDataInfo(@NotNull String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, @NotNull String str2) {
81:         Intrinsics.checkNotNullParameter(str, MAP_KEY_PATH);
82:         Intrinsics.checkNotNullParameter(str2, "codecInfo");
83:         this.path = str;
84:         this.width = i;
85:         this.height = i2;
86:         this.rotation = i3;
87:         this.duration = i4;
88:         this.bitrate = i5;
...
156:     }
157: 
158:     @NotNull
159:     public final VideoMetaDataInfo copy(@NotNull String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, @NotNull String str2) {
160:         Intrinsics.checkNotNullParameter(str, MAP_KEY_PATH);
161:         Intrinsics.checkNotNullParameter(str2, "codecInfo");
162:         return new VideoMetaDataInfo(str, i, i2, i3, i4, i5, i6, i7, i8, str2);
163:     }
164: 
165:     public boolean equals(@Nullable Object obj) {
166:         if (this == obj) {
167:             return true;

### `com/bytedance/ies/nleeditor/NLEExtKt.java`

...
34: 
35:     @NotNull
36:     public static final String IS_SCENE_CANVAS_DMT = "IS_SCENE_CANVAS_DMT";
37: 
38:     public static final int absHashCode(@NotNull String str) {
39:         Intrinsics.checkParameterIsNotNull(str, "$this$absHashCode");
40:         return Math.abs(str.hashCode());
41:     }
42: 
43:     @Nullable
44:     public static final NLESegmentVideo findNLESegmentVideoByCropFilterIndex(@NotNull NLEModel nLEModel, int i) {
45:         NLESegmentVideo nLESegmentVideo;
...
185:         }
186:         return null;
187:     }
188: 
189:     @Nullable
190:     public static final Pair<NLETrack, NLETrackSlot> findNLETrackSlotPair(@NotNull NLEModel nLEModel, int i) {
191:         Intrinsics.checkParameterIsNotNull(nLEModel, "workingModel");
192:         VecNLETrackSPtr tracks = nLEModel.getTracks();
193:         Intrinsics.checkExpressionValueIsNotNull(tracks, "workingModel.tracks");
194:         for (NLETrack nLETrack : tracks) {
195:             Intrinsics.checkExpressionValueIsNotNull(nLETrack, "track");
196:             VecNLETrackSlotSPtr slots = nLETrack.getSlots();
...
206:         }
207:         return null;
208:     }
209: 
210:     @Nullable
211:     public static final Pair<NLETrack, NLETrackSlot> findNLETrackSlotPair(@NotNull NLEModel nLEModel, @NotNull String str) {
212:         Intrinsics.checkParameterIsNotNull(nLEModel, "workingModel");
213:         Intrinsics.checkParameterIsNotNull(str, "slotName");
214:         VecNLETrackSPtr tracks = nLEModel.getTracks();
215:         Intrinsics.checkExpressionValueIsNotNull(tracks, "workingModel.tracks");
216:         for (NLETrack nLETrack : tracks) {
217:             Intrinsics.checkExpressionValueIsNotNull(nLETrack, "track");
...
226:         }
227:         return null;
228:     }
229: 
230:     @Nullable
231:     public static final Pair<NLETrack, NLETrackSlot> findNLETrackSlotPair2(@NotNull NLEModel nLEModel, @NotNull String str) {
232:         Intrinsics.checkParameterIsNotNull(nLEModel, "workingModel");
233:         Intrinsics.checkParameterIsNotNull(str, "uuid");
234:         VecNLETrackSPtr tracks = nLEModel.getTracks();
235:         Intrinsics.checkExpressionValueIsNotNull(tracks, "workingModel.tracks");
236:         for (NLETrack nLETrack : tracks) {
237:             Intrinsics.checkExpressionValueIsNotNull(nLETrack, "track");

### `com/facebook/AuthenticationTokenClaims.java`

...
78: 
79:     @NotNull
80:     public static final String JSON_KEY_USER_AGE_RANGE = "user_age_range";
81: 
82:     @NotNull
83:     public static final String JSON_KEY_USER_BIRTHDAY = "user_birthday";
84: 
85:     @NotNull
86:     public static final String JSON_KEY_USER_FRIENDS = "user_friends";
87: 
88:     @NotNull
89:     public static final String JSON_KEY_USER_GENDER = "user_gender";
...
135: 
136:     @Nullable
137:     private final Map<String, Integer> userAgeRange;
138: 
139:     @Nullable
140:     private final String userBirthday;
141: 
142:     @Nullable
143:     private final Set<String> userFriends;
144: 
145:     @Nullable
146:     private final String userGender;
...
192:             String strM1259y3 = m1259y(AuthenticationTokenClaims.JSON_KEY_MIDDLE_NAME, jSONObject);
193:             String strM1259y4 = m1259y(AuthenticationTokenClaims.JSON_KEY_FAMILY_NAME, jSONObject);
194:             String strM1259y5 = m1259y("email", jSONObject);
195:             String strM1259y6 = m1259y(AuthenticationTokenClaims.JSON_KEY_PICTURE, jSONObject);
196:             JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(AuthenticationTokenClaims.JSON_KEY_USER_FRIENDS);
197:             String strM1259y7 = m1259y(AuthenticationTokenClaims.JSON_KEY_USER_BIRTHDAY, jSONObject);
198:             JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AuthenticationTokenClaims.JSON_KEY_USER_AGE_RANGE);
199:             JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(AuthenticationTokenClaims.JSON_KEY_USER_HOMETOWN);
200:             JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(AuthenticationTokenClaims.JSON_KEY_USER_LOCATION);
201:             String strM1259y8 = m1259y(AuthenticationTokenClaims.JSON_KEY_USER_GENDER, jSONObject);
202:             String strM1259y9 = m1259y(AuthenticationTokenClaims.JSON_KEY_USER_LINK, jSONObject);
203:             Intrinsics.checkNotNullExpressionValue(string, AuthenticationTokenClaims.JSON_KEY_JIT);
...
248:         this.familyName = parcel.readString();
249:         this.email = parcel.readString();
250:         this.picture = parcel.readString();
251:         ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
252:         this.userFriends = arrayListCreateStringArrayList != null ? DesugarCollections.unmodifiableSet(new HashSet(arrayListCreateStringArrayList)) : null;
253:         this.userBirthday = parcel.readString();
254:         HashMap hashMap = parcel.readHashMap(IntCompanionObject.INSTANCE.getClass().getClassLoader());
255:         hashMap = hashMap instanceof HashMap ? hashMap : null;
256:         this.userAgeRange = hashMap != null ? DesugarCollections.unmodifiableMap(hashMap) : null;
257:         HashMap hashMap2 = parcel.readHashMap(StringCompanionObject.INSTANCE.getClass().getClassLoader());
258:         hashMap2 = hashMap2 instanceof HashMap ? hashMap2 : null;
259:         this.userHometown = hashMap2 != null ? DesugarCollections.unmodifiableMap(hashMap2) : null;
...
264:         this.userLink = parcel.readString();
265:     }
266: 
267:     public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2) throws JSONException {
268:         Set<String> setUnmodifiableSet;
269:         Intrinsics.checkNotNullParameter(str, "encodedClaims");
270:         Intrinsics.checkNotNullParameter(str2, "expectedNonce");
271:         C0715c1.m2060x(str, "encodedClaims");
272:         byte[] bArrDecode = Base64.decode(str, 8);
273:         Intrinsics.checkNotNullExpressionValue(bArrDecode, "decodedBytes");
274:         JSONObject jSONObject = new JSONObject(new String(bArrDecode, Charsets.UTF_8));
275:         if (!isValidClaims(jSONObject, str2)) {
276:             throw new IllegalArgumentException("Invalid claims");
277:         }
278:         String string = jSONObject.getString(JSON_KEY_JIT);
279:         Intrinsics.checkNotNullExpressionValue(string, "jsonObj.getString(JSON_KEY_JIT)");
...
323:             }
324:             setUnmodifiableSet = DesugarCollections.unmodifiableSet(hashSet);
325:         }
326:         this.userFriends = setUnmodifiableSet;
327:         Companion.getClass();
328:         this.userBirthday = C0521y.m1259y(JSON_KEY_USER_BIRTHDAY, jSONObject);
329:         JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(JSON_KEY_USER_AGE_RANGE);
330:         this.userAgeRange = jSONObjectOptJSONObject == null ? null : DesugarCollections.unmodifiableMap(C0712b1.m2019d(jSONObjectOptJSONObject));
331:         JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(JSON_KEY_USER_HOMETOWN);
332:         this.userHometown = jSONObjectOptJSONObject2 == null ? null : DesugarCollections.unmodifiableMap(C0712b1.m2020e(jSONObjectOptJSONObject2));
333:         JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(JSON_KEY_USER_LOCATION);
334:         this.userLocation = jSONObjectOptJSONObject3 != null ? DesugarCollections.unmodifiableMap(C0712b1.m2020e(jSONObjectOptJSONObject3)) : null;
...
503:         this.middleName = str8;
504:         this.familyName = str9;
505:         this.email = str10;
506:         this.picture = str11;
507:         this.userFriends = collection != null ? DesugarCollections.unmodifiableSet(new HashSet(collection)) : null;
508:         this.userBirthday = str12;
509:         this.userAgeRange = map != null ? DesugarCollections.unmodifiableMap(new HashMap(map)) : null;
510:         this.userHometown = map2 != null ? DesugarCollections.unmodifiableMap(new HashMap(map2)) : null;
511:         this.userLocation = map3 != null ? DesugarCollections.unmodifiableMap(new HashMap(map3)) : null;
512:         this.userGender = str13;
513:         this.userLink = str14;
514:     }
515: 
516:     public /* synthetic */ AuthenticationTokenClaims(String str, String str2, String str3, String str4, long j, long j2, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Collection collection, String str12, Map map, Map map2, Map map3, String str13, String str14, int i, DefaultConstructorMarker defaultConstructorMarker) {
517:         this(str, str2, str3, str4, j, j2, str5, (i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? null : str6, (i & 256) != 0 ? null : str7, (i & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? null : str8, (i & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? null : str9, (i & 2048) != 0 ? null : str10, (i & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? null : str11, (i & 8192) != 0 ? null : collection, (i & 16384) != 0 ? null : str12, (32768 & i) != 0 ? null : map, (65536 & i) != 0 ? n
518:     }
519: 
520:     @NotNull
521:     public static final AuthenticationTokenClaims createFromJSONObject$facebook_core_release(@NotNull JSONObject jSONObject) throws JSONException {
522:         Companion.getClass();
523:         return C0521y.m1260z(jSONObject);
...
583:         }
584:         if (!(obj instanceof AuthenticationTokenClaims)) {
585:             return false;
586:         }
587:         AuthenticationTokenClaims authenticationTokenClaims = (AuthenticationTokenClaims) obj;
588:         return Intrinsics.areEqual(this.jti, authenticationTokenClaims.jti) && Intrinsics.areEqual(this.iss, authenticationTokenClaims.iss) && Intrinsics.areEqual(this.aud, authenticationTokenClaims.aud) && Intrinsics.areEqual(this.nonce, authenticationTokenClaims.nonce) && this.exp == authenticationTokenClaims.exp && this.iat == authenticationTokenClaims.iat && Intrinsics.areEqual(this.sub, authenticationTokenClaims.sub) && Intrinsics.areEqual(this.name, authenticationTokenClaims.name) && Intri
589:     }
590: 
591:     @NotNull
592:     public final String getAud() {
593:         return this.aud;
594:     }
...
655:     public final Map<String, Integer> getUserAgeRange() {
656:         return this.userAgeRange;
657:     }
658: 
659:     @Nullable
660:     public final String getUserBirthday() {
661:         return this.userBirthday;
662:     }
663: 
664:     @Nullable
665:     public final Set<String> getUserFriends() {
666:         return this.userFriends;
667:     }
...
704:         int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
705:         String str6 = this.picture;
706:         int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
707:         Set<String> set = this.userFriends;
708:         int iHashCode7 = (iHashCode6 + (set == null ? 0 : set.hashCode())) * 31;
709:         String str7 = this.userBirthday;
710:         int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
711:         Map<String, Integer> map = this.userAgeRange;
712:         int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
713:         Map<String, String> map2 = this.userHometown;
714:         int iHashCode10 = (iHashCode9 + (map2 == null ? 0 : map2.hashCode())) * 31;
715:         Map<String, String> map3 = this.userLocation;
...
729:             throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
730:         }
731:         byte[] bytes = string.getBytes(charset);
732:         Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
733:         String strEncodeToString = Base64.encodeToString(bytes, 8);
734:         Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(claimsJsonString.toByteArray(), Base64.URL_SAFE)");
735:         return strEncodeToString;
736:     }
737: 
738:     @VisibleForTesting(otherwise = 2)
739:     @NotNull
740:     public final JSONObject toJSONObject$facebook_core_release() throws JSONException {
...
774:             jSONObject.put(JSON_KEY_PICTURE, str7);
775:         }
776:         if (this.userFriends != null) {
777:             jSONObject.put(JSON_KEY_USER_FRIENDS, new JSONArray((Collection) this.userFriends));
778:         }
779:         String str8 = this.userBirthday;
780:         if (str8 != null) {
781:             jSONObject.put(JSON_KEY_USER_BIRTHDAY, str8);
782:         }
783:         if (this.userAgeRange != null) {
784:             jSONObject.put(JSON_KEY_USER_AGE_RANGE, new JSONObject(this.userAgeRange));
785:         }
786:         if (this.userHometown != null) {
787:             jSONObject.put(JSON_KEY_USER_HOMETOWN, new JSONObject(this.userHometown));
...
826:         if (this.userFriends == null) {
827:             parcel.writeStringList(null);
828:         } else {
829:             parcel.writeStringList(new ArrayList(this.userFriends));
830:         }
831:         parcel.writeString(this.userBirthday);
832:         parcel.writeMap(this.userAgeRange);
833:         parcel.writeMap(this.userHometown);
834:         parcel.writeMap(this.userLocation);
835:         parcel.writeString(this.userGender);
836:         parcel.writeString(this.userLink);
837:     }

### `com/facebook/AuthenticationTokenHeader.java`

...
68:         C0715c1.m2057u(string3, "kid");
69:         this.kid = string3;
70:     }
71: 
72:     public AuthenticationTokenHeader(@NotNull String str) throws JSONException {
73:         Intrinsics.checkNotNullParameter(str, "encodedHeaderString");
74:         if (!isValidHeader(str)) {
75:             throw new IllegalArgumentException("Invalid Header");
76:         }
77:         byte[] bArrDecode = Base64.decode(str, 0);
78:         Intrinsics.checkNotNullExpressionValue(bArrDecode, "decodedBytes");
79:         JSONObject jSONObject = new JSONObject(new String(bArrDecode, Charsets.UTF_8));
80:         String string = jSONObject.getString("alg");
81:         Intrinsics.checkNotNullExpressionValue(string, "jsonObj.getString(\"alg\")");
82:         this.alg = string;
83:         String string2 = jSONObject.getString(ClientData.KEY_TYPE);
84:         Intrinsics.checkNotNullExpressionValue(string2, "jsonObj.getString(\"typ\")");
...
112:     }
113: 
114:     private final boolean isValidHeader(String str) {
115:         C0715c1.m2060x(str, "encodedHeaderString");
116:         byte[] bArrDecode = Base64.decode(str, 0);
117:         Intrinsics.checkNotNullExpressionValue(bArrDecode, "decodedBytes");
118:         try {
119:             JSONObject jSONObject = new JSONObject(new String(bArrDecode, Charsets.UTF_8));
120:             String strOptString = jSONObject.optString("alg");
121:             Intrinsics.checkNotNullExpressionValue(strOptString, "alg");
122:             boolean z = strOptString.length() > 0 && Intrinsics.areEqual(strOptString, "RS256");
123:             String strOptString2 = jSONObject.optString("kid");
...
175:             throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
176:         }
177:         byte[] bytes = string.getBytes(charset);
178:         Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
179:         String strEncodeToString = Base64.encodeToString(bytes, 0);
180:         Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(claimsJsonString.toByteArray(), Base64.DEFAULT)");
181:         return strEncodeToString;
182:     }
183: 
184:     @NotNull
185:     public final JSONObject toJSONObject$facebook_core_release() throws JSONException {
186:         JSONObject jSONObject = new JSONObject();

### `com/facebook/FacebookDialogException.java`

...
41: 
42:     @Override // com.facebook.FacebookException, java.lang.Throwable
43:     @NotNull
44:     public String toString() {
45:         String str = "{FacebookDialogException: errorCode: " + this.errorCode + ", message: " + getMessage() + ", url: " + this.failingUrl + "}";
46:         Intrinsics.checkNotNullExpressionValue(str, "StringBuilder()\n        .append(\"{FacebookDialogException: \")\n        .append(\"errorCode: \")\n        .append(errorCode)\n        .append(\", message: \")\n        .append(message)\n        .append(\", url: \")\n        .append(failingUrl)\n        .append(\"}\")\n        .toString()");
47:         return str;
48:     }
49: }

### `com/facebook/FacebookRequestError.java`

...
385:     }
386: 
387:     @NotNull
388:     public String toString() {
389:         String str = "{HttpStatus: " + this.requestStatusCode + ", errorCode: " + this.errorCode + ", subErrorCode: " + this.subErrorCode + ", errorType: " + this.errorType + ", errorMessage: " + getErrorMessage() + "}";
390:         Intrinsics.checkNotNullExpressionValue(str, "StringBuilder(\"{HttpStatus: \")\n        .append(requestStatusCode)\n        .append(\", errorCode: \")\n        .append(errorCode)\n        .append(\", subErrorCode: \")\n        .append(subErrorCode)\n        .append(\", errorType: \")\n        .append(errorType)\n        .append(\", errorMessage: \")\n        .append(errorMessage)\n        .append(\"}\")\n        .toString()");
391:         return str;
392:     }
393: 
394:     @Override // android.os.Parcelable
395:     public void writeToParcel(@NotNull Parcel parcel, int i) {
396:         Intrinsics.checkNotNullParameter(parcel, "out");

### `com/facebook/FacebookServiceException.java`

...
37: 
38:     @Override // com.facebook.FacebookException, java.lang.Throwable
39:     @NotNull
40:     public String toString() {
41:         String str = "{FacebookServiceException: httpResponseCode: " + this.requestError.getRequestStatusCode() + ", facebookErrorCode: " + this.requestError.getErrorCode() + ", facebookErrorType: " + this.requestError.getErrorType() + ", message: " + this.requestError.getErrorMessage() + "}";
42:         Intrinsics.checkNotNullExpressionValue(str, "StringBuilder()\n        .append(\"{FacebookServiceException: \")\n        .append(\"httpResponseCode: \")\n        .append(requestError.requestStatusCode)\n        .append(\", facebookErrorCode: \")\n        .append(requestError.errorCode)\n        .append(\", facebookErrorType: \")\n        .append(requestError.errorType)\n        .append(\", message: \")\n        .append(requestError.errorMessage)\n        .append(\"}\")\n        .toString(
43:         return str;
44:     }
45: }

### `com/facebook/GraphRequest.java`

...
458:             if (z) {
459:                 StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
460:                 Locale locale = Locale.US;
461:                 Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
462:                 String strEncode = URLEncoder.encode(pt4.m48321y(objArrCopyOf, objArrCopyOf.length, locale, str, "java.lang.String.format(locale, format, *args)"), "UTF-8");
463:                 Intrinsics.checkNotNullExpressionValue(strEncode, "encode(String.format(Locale.US, format, *args), \"UTF-8\")");
464:                 byte[] bytes = strEncode.getBytes(Charsets.UTF_8);
465:                 Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
466:                 outputStream.write(bytes);
467:                 return;
468:             }
469:             if (this.f1408x) {

### `com/facebook/GraphResponse.java`

...
250:         sbZ.append(this.f1417y);
251:         sbZ.append(", error: ");
252:         sbZ.append(this.f1416x);
253:         sbZ.append("}");
254:         String string = sbZ.toString();
255:         Intrinsics.checkNotNullExpressionValue(string, "StringBuilder()\n        .append(\"{Response: \")\n        .append(\" responseCode: \")\n        .append(responseCode)\n        .append(\", graphObject: \")\n        .append(graphObject)\n        .append(\", error: \")\n        .append(error)\n        .append(\"}\")\n        .toString()");
256:         return string;
257:     }
258: 
259:     @Nullable
260:     /* renamed from: w */
261:     public final JSONObject m1341w() {

### `com/facebook/appevents/integrity/ProtectedModeManager.java`

...
35:     /* renamed from: x */
36:     @NotNull
37:     private static final kqd f1499x = x.y(new Function0<HashSet<String>>() { // from class: com.facebook.appevents.integrity.ProtectedModeManager$defaultStandardParameterNames$2
38:         @NotNull
39:         public final HashSet<String> invoke() {
40:             return f0.z(new String[]{"_currency", "_valueToSum", "fb_availability", "fb_body_style", "fb_checkin_date", "fb_checkout_date", "fb_city", "fb_condition_of_vehicle", "fb_content_ids", "fb_content_type", "fb_contents", "fb_country", "fb_currency", "fb_delivery_category", "fb_departing_arrival_date", "fb_departing_departure_date", "fb_destination_airport", "fb_destination_ids", "fb_dma_code", "fb_drivetrain", "fb_exterior_color", "fb_fuel_type", "fb_hotel_score", "fb_interior_color", "
41:         }
42:     });
43: 
44:     private ProtectedModeManager() {
45:     }
46: 

### `com/facebook/internal/C0713c.java`

...
10: /* loaded from: /tmp/likee-dex/classes4.dex */
11: public final class C0713c extends in<Intent, Pair<Integer, Intent>> {
12:     /* renamed from: x */
13:     public final Object m2042x(int i, Intent intent) {
14:         Pair pairCreate = Pair.create(Integer.valueOf(i), intent);
15:         Intrinsics.checkNotNullExpressionValue(pairCreate, "create(resultCode, intent)");
16:         return pairCreate;
17:     }
18: 
19:     /* renamed from: z */
20:     public final Intent m2043z(Context context, Object obj) {
21:         Intent intent = (Intent) obj;

### `com/facebook/login/C0811f.java`

...
74:     }
75: 
76:     public C0811f(@Nullable Collection<String> collection, @NotNull String str, @NotNull String str2) {
77:         boolean z2;
78:         Intrinsics.checkNotNullParameter(str, AuthenticationTokenClaims.JSON_KEY_NONCE);
79:         Intrinsics.checkNotNullParameter(str2, "codeVerifier");
80:         boolean z3 = false;
81:         if (str == null || str.length() == 0) {
82:             z2 = false;
83:         } else {
84:             z2 = !(StringsKt.I(str, ' ', 0, false, 6) >= 0);
85:         }

### `com/facebook/login/C0821p.java`

...
22:     }
23: 
24:     @NotNull
25:     /* renamed from: z */
26:     public static final String m2359z(@NotNull String str, @NotNull CodeChallengeMethod codeChallengeMethod) throws FacebookException, NoSuchAlgorithmException {
27:         Intrinsics.checkNotNullParameter(str, "codeVerifier");
28:         Intrinsics.checkNotNullParameter(codeChallengeMethod, "codeChallengeMethod");
29:         if (!m2358y(str)) {
30:             throw new FacebookException("Invalid Code Verifier.");
31:         }
32:         if (codeChallengeMethod == CodeChallengeMethod.PLAIN) {
33:             return str;
34:         }
...
36:             byte[] bytes = str.getBytes(Charsets.x);
37:             Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
38:             MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
39:             messageDigest.update(bytes, 0, bytes.length);
40:             String strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
41:             Intrinsics.checkNotNullExpressionValue(strEncodeToString, "{\n      // try to generate challenge with S256\n      val bytes: ByteArray = codeVerifier.toByteArray(Charsets.US_ASCII)\n      val messageDigest = MessageDigest.getInstance(\"SHA-256\")\n      messageDigest.update(bytes, 0, bytes.size)\n      val digest = messageDigest.digest()\n\n      Base64.encodeToString(digest, Base64.URL_SAFE or Base64.NO_PADDING or Base64.NO_WRAP)\n    }");
42:             return strEncodeToString;
43:         } catch (Exception e) {
44:             throw new FacebookException(e);
45:         }
46:     }
47: }

### `com/facebook/login/LoginClient.java`

...
264:             this.codeChallenge = str6;
265:             this.codeChallengeMethod = codeChallengeMethod;
266:         }
267: 
268:         public /* synthetic */ Request(LoginBehavior loginBehavior, Set set, DefaultAudience defaultAudience, String str, String str2, String str3, LoginTargetApp loginTargetApp, String str4, String str5, String str6, CodeChallengeMethod codeChallengeMethod, int i, DefaultConstructorMarker defaultConstructorMarker) {
269:             this(loginBehavior, set, defaultAudience, str, str2, str3, (i & 64) != 0 ? LoginTargetApp.FACEBOOK : loginTargetApp, (i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? null : str4, (i & 256) != 0 ? null : str5, (i & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? null : str6, (i & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? null : codeChallengeMethod);
270:         }
271: 
272:         @Override // android.os.Parcelable
273:         public int describeContents() {
274:             return 0;
275:         }
...
561:         public /* synthetic */ Result(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
562:             this(parcel);
563:         }
564: 
565:         public Result(@Nullable Request request, @NotNull Code code, @Nullable AccessToken accessToken, @Nullable AuthenticationToken authenticationToken, @Nullable String str, @Nullable String str2) {
566:             Intrinsics.checkNotNullParameter(code, Performance.TOOL_PERFORMANCE_CODE);
567:             this.request = request;
568:             this.token = accessToken;
569:             this.authenticationToken = authenticationToken;
570:             this.errorMessage = str;
571:             this.code = code;
572:             this.errorCode = str2;
573:         }
574: 
575:         /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
576:         public Result(@Nullable Request request, @NotNull Code code, @Nullable AccessToken accessToken, @Nullable String str, @Nullable String str2) {
577:             this(request, code, accessToken, null, str, str2);
578:             Intrinsics.checkNotNullParameter(code, Performance.TOOL_PERFORMANCE_CODE);
579:         }
580: 
581:         @NotNull
582:         public static final Result createCancelResult(@Nullable Request request, @Nullable String str) {
583:             Companion.getClass();
584:             return C0790y.m2298z(request, str);

### `com/facebook/login/LoginMethodHandler.java`

...
80:                 throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
81:             }
82:             String[] strArr = (String[]) array;
83:             if (strArr.length == 2) {
84:                 byte[] bArrDecode = Base64.decode(strArr[1], 0);
85:                 Intrinsics.checkNotNullExpressionValue(bArrDecode, "data");
86:                 String string = new JSONObject(new String(bArrDecode, Charsets.UTF_8)).getString("user_id");
87:                 Intrinsics.checkNotNullExpressionValue(string, "jsonObject.getString(\"user_id\")");
88:                 return string;
89:             }
90:             throw new FacebookException(LoginMethodHandler.NO_USER_ID_ERROR_MESSAGE);
91:         }
...
337:             String redirectUrl = getRedirectUrl();
338:             String codeVerifier = request.getCodeVerifier();
339:             if (codeVerifier == null) {
340:                 codeVerifier = "";
341:             }
342:             Intrinsics.checkNotNullParameter(string, "authorizationCode");
343:             Intrinsics.checkNotNullParameter(redirectUrl, "redirectUri");
344:             Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
345:             Bundle bundle2 = new Bundle();
346:             bundle2.putString(Performance.TOOL_PERFORMANCE_CODE, string);
347:             bundle2.putString("client_id", bh7.m38649v());
348:             bundle2.putString("redirect_uri", redirectUrl);
349:             bundle2.putString("code_verifier", codeVerifier);
350:             GraphRequest.f1393e.getClass();

### `com/google/android/exoplayer2/drm/C0995b.java`

...
1: package com.google.android.exoplayer2.drm;
2: 
3: import android.media.DeniedByServerException;
4: import android.media.NotProvisionedException;
5: import androidx.annotation.DoNotInline;
6: import androidx.annotation.Nullable;
7: import androidx.annotation.RequiresApi;
8: 
9: @RequiresApi(18)
10: /* renamed from: com.google.android.exoplayer2.drm.b */
11: /* loaded from: /tmp/likee-dex/classes4.dex */
12: final class C0995b {
13:     @DoNotInline
14:     /* renamed from: y */
15:     public static boolean m3061y(@Nullable Throwable th) {
16:         return th instanceof NotProvisionedException;
17:     }
18: 
19:     @DoNotInline
20:     /* renamed from: z */
21:     public static boolean m3062z(@Nullable Throwable th) {
22:         return th instanceof DeniedByServerException;

### `com/google/android/exoplayer2/drm/C1002i.java`

...
4: import android.media.DeniedByServerException;
5: import android.media.MediaCrypto;
6: import android.media.MediaCryptoException;
7: import android.media.MediaDrm;
8: import android.media.MediaDrmException;
9: import android.media.NotProvisionedException;
10: import android.media.UnsupportedSchemeException;
11: import android.media.metrics.LogSessionId;
12: import android.text.TextUtils;
13: import androidx.annotation.DoNotInline;
14: import androidx.annotation.Nullable;
15: import androidx.annotation.RequiresApi;
...
168:     @SuppressLint({"WrongConstant"})
169:     /* renamed from: f */
170:     /*
171:         Code decompiled incorrectly, please refer to instructions dump.
172:     */
173:     public final InterfaceC1000g.y mo3071f(byte[] bArr, @Nullable List<DrmInitData.SchemeData> list, int i, @Nullable HashMap<String, String> map) throws NotProvisionedException {
174:         DrmInitData.SchemeData schemeDataCopyWithData;
175:         byte[] bArr2;
176:         String str;
177:         int i2;
178:         UUID uuid = this.f3062z;
179:         if (list != null) {
...
342:     }
343: 
344:     @Override // com.google.android.exoplayer2.drm.InterfaceC1000g
345:     @Nullable
346:     /* renamed from: u */
347:     public final byte[] mo3074u(byte[] bArr, byte[] bArr2) throws JSONException, DeniedByServerException, NotProvisionedException {
348:         if (jb2.f46326x.equals(this.f3062z) && xmq.f60677z < 27) {
349:             try {
350:                 JSONObject jSONObject = new JSONObject(xmq.m53881j(bArr2));
351:                 StringBuilder sb = new StringBuilder("{\"keys\":[");
352:                 JSONArray jSONArray = jSONObject.getJSONArray("keys");
353:                 for (int i = 0; i < jSONArray.length(); i++) {

### `com/google/android/exoplayer2/drm/DefaultDrmSession.java`

...
1: package com.google.android.exoplayer2.drm;
2: 
3: import android.annotation.SuppressLint;
4: import android.media.NotProvisionedException;
5: import android.os.Handler;
6: import android.os.HandlerThread;
7: import android.os.Looper;
8: import android.os.Message;
9: import android.os.SystemClock;
10: import android.util.Pair;
...
347:         }
348:     }
349: 
350:     /* renamed from: d */
351:     private void m3009d(Exception exc, boolean z) {
352:         if (exc instanceof NotProvisionedException) {
353:             ((DefaultDrmSessionManager.C0986u) this.f2998x).m3050w(this);
354:         } else {
355:             m3008c(z ? 1 : 2, exc);
356:         }
357:     }
358: 
...
372:             while (it.hasNext()) {
373:                 it.next().m3102v(3);
374:             }
375:             this.f2991o.getClass();
376:             return true;
377:         } catch (NotProvisionedException unused) {
378:             ((DefaultDrmSessionManager.C0986u) this.f2998x).m3050w(this);
379:             return false;
380:         } catch (Exception e) {
381:             m3008c(1, e);
382:             return false;
383:         }

### `com/google/android/exoplayer2/drm/InterfaceC1000g.java`

...
1: package com.google.android.exoplayer2.drm;
2: 
3: import android.media.DeniedByServerException;
4: import android.media.MediaCryptoException;
5: import android.media.MediaDrmException;
6: import android.media.NotProvisionedException;
7: import androidx.annotation.Nullable;
8: import com.google.android.exoplayer2.drm.DrmInitData;
9: import com.p012ss.android.ugc.tools.view.widget.adapter.ViewTypeContract;
10: import java.util.HashMap;
11: import java.util.List;
12: import java.util.Map;
...
115: 
116:     /* renamed from: e */
117:     void mo3070e(byte[] bArr);
118: 
119:     /* renamed from: f */
120:     y mo3071f(byte[] bArr, @Nullable List<DrmInitData.SchemeData> list, int i, @Nullable HashMap<String, String> map) throws NotProvisionedException;
121: 
122:     /* renamed from: g */
123:     void mo3072g(byte[] bArr, tek tekVar);
124: 
125:     /* renamed from: h */
126:     void mo3073h(@Nullable x xVar);
127: 
128:     void release();
129: 
130:     @Nullable
131:     /* renamed from: u */
132:     byte[] mo3074u(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException;
133: 
134:     /* renamed from: v */
135:     void mo3075v(byte[] bArr, byte[] bArr2);
136: 
137:     /* renamed from: w */
138:     byte[] mo3076w() throws MediaDrmException;

### `com/google/android/exoplayer2/upstream/C1236w.java`

...
23: 
24:     @Override // com.google.android.exoplayer2.upstream.InterfaceC1235v
25:     /* renamed from: y */
26:     public final long mo4256y(InterfaceC1235v.z zVar) {
27:         IOException iOException = zVar.f4642z;
28:         if ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource$CleartextNotPermittedException) || (iOException instanceof Loader.UnexpectedLoaderException) || DataSourceException.isCausedByPositionOutOfRange(iOException)) {
29:             return -9223372036854775807L;
30:         }
31:         return Math.min((zVar.f4641y - 1) * 1000, 5000);
32:     }
33: 
34:     @Override // com.google.android.exoplayer2.upstream.InterfaceC1235v

### `com/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException.java`

...
65:     }
66: 
67:     public static HttpDataSource$HttpDataSourceException createForIOException(final IOException iOException, final dl4 dl4Var, int i) {
68:         String message = iOException.getMessage();
69:         int i2 = iOException instanceof SocketTimeoutException ? PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT : iOException instanceof InterruptedIOException ? 1004 : (message == null || !d7s.a(message).matches("cleartext.*not permitted.*")) ? PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED : PlaybackException.ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED;
70:         return i2 == 2007 ? new HttpDataSource$HttpDataSourceException(iOException, dl4Var) { // from class: com.google.android.exoplayer2.upstream.HttpDataSource$CleartextNotPermittedException
71:         } : new HttpDataSource$HttpDataSourceException(iOException, dl4Var, i2, i);
72:     }
73: }

### `com/google/android/gms/auth/account/WorkAccount.java`

...
12:     @NonNull
13:     public static final Api<Api.ApiOptions.NoOptions> API;
14: 
15:     @NonNull
16:     @Deprecated
17:     public static final WorkAccountApi WorkAccountApi;
18:     private static final Api.ClientKey zza;
19:     private static final Api.AbstractClientBuilder zzb;
20: 
21:     static {
22:         Api.ClientKey clientKey = new Api.ClientKey();
23:         zza = clientKey;
24:         zzf zzfVar = new zzf();
25:         zzb = zzfVar;
26:         API = new Api<>("WorkAccount.API", zzfVar, clientKey);
27:         WorkAccountApi = new zzal();
28:     }
29: 
30:     private WorkAccount() {
31:     }
32: 
33:     @NonNull

### `com/google/android/gms/auth/account/WorkAccountApi.java`

...
6: import com.google.android.gms.common.api.PendingResult;
7: import com.google.android.gms.common.api.Result;
8: 
9: @Deprecated
10: /* loaded from: /tmp/likee-dex/classes4.dex */
11: public interface WorkAccountApi {
12: 
13:     @Deprecated
14:     public interface AddAccountResult extends Result {
15:         @NonNull
16:         Account getAccount();
17:     }

### `com/google/android/gms/auth/account/WorkAccountClient.java`

...
10: import com.google.android.gms.internal.auth.zzal;
11: import com.google.android.gms.tasks.Task;
12: 
13: /* loaded from: /tmp/likee-dex/classes4.dex */
14: public class WorkAccountClient extends GoogleApi<Api.ApiOptions.NoOptions> {
15:     private final WorkAccountApi zza;
16: 
17:     WorkAccountClient(@NonNull Activity activity) {
18:         super(activity, WorkAccount.API, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
19:         this.zza = new zzal();
20:     }
21: 

### `com/google/android/gms/auth/account/zzg.java`

...
1: package com.google.android.gms.auth.account;
2: 
3: import com.google.android.gms.auth.account.WorkAccountApi;
4: import com.google.android.gms.common.api.Result;
5: import com.google.android.gms.common.internal.PendingResultUtil;
6: 
7: /* loaded from: /tmp/likee-dex/classes4.dex */
8: final class zzg implements PendingResultUtil.ResultConverter {
9:     zzg(WorkAccountClient workAccountClient) {
10:     }
11: 
12:     @Override // com.google.android.gms.common.internal.PendingResultUtil.ResultConverter
13:     public final /* synthetic */ Object convert(Result result) {
14:         return ((WorkAccountApi.AddAccountResult) result).getAccount();
15:     }
16: }

### `com/google/android/gms/auth/api/identity/SaveAccountLinkingTokenRequest.java`

...
56:         private int zbf;
57: 
58:         @NonNull
59:         public SaveAccountLinkingTokenRequest build() {
60:             Preconditions.checkArgument(this.zba != null, "Consent PendingIntent cannot be null");
61:             Preconditions.checkArgument(SaveAccountLinkingTokenRequest.TOKEN_TYPE_AUTH_CODE.equals(this.zbb), "Invalid tokenType");
62:             Preconditions.checkArgument(!TextUtils.isEmpty(this.zbc), "serviceId cannot be null or empty");
63:             Preconditions.checkArgument(this.zbd != null, "scopes cannot be null");
64:             return new SaveAccountLinkingTokenRequest(this.zba, this.zbb, this.zbc, this.zbd, this.zbe, this.zbf);
65:         }
66: 
67:         @NonNull

### `com/google/android/gms/auth/api/proxy/ProxyRequest.java`

...
101:         public Builder setHttpMethod(int i) {
102:             boolean z = false;
103:             if (i >= 0 && i <= ProxyRequest.LAST_CODE) {
104:                 z = true;
105:             }
106:             Preconditions.checkArgument(z, "Unrecognized http method code.");
107:             this.zzb = i;
108:             return this;
109:         }
110: 
111:         @NonNull
112:         public Builder setTimeoutMillis(long j) {

### `com/google/android/gms/auth/api/signin/GoogleSignIn.java`

...
114:         GoogleSignInOptions.Builder builder = new GoogleSignInOptions.Builder();
115:         if (scopeArr.length > 0) {
116:             builder.requestScopes(scopeArr[0], scopeArr);
117:         }
118:         if (googleSignInAccount != null && !TextUtils.isEmpty(googleSignInAccount.getEmail())) {
119:             builder.setAccountName((String) Preconditions.checkNotNull(googleSignInAccount.getEmail()));
120:         }
121:         return new GoogleSignInClient(activity, builder.build()).getSignInIntent();
122:     }
123: 
124:     @NonNull
125:     private static Scope[] zbb(@Nullable List list) {

### `com/google/android/gms/auth/api/signin/SignInAccount.java`

...
30:     private final GoogleSignInAccount zbc;
31: 
32:     @SafeParcelable.Constructor
33:     SignInAccount(@SafeParcelable.Param(m4484id = 4) String str, @SafeParcelable.Param(m4484id = 7) GoogleSignInAccount googleSignInAccount, @SafeParcelable.Param(m4484id = 8) String str2) {
34:         this.zbc = googleSignInAccount;
35:         this.zba = Preconditions.checkNotEmpty(str, "8.3 and 8.4 SDKs require non-null email");
36:         this.zbb = Preconditions.checkNotEmpty(str2, "8.3 and 8.4 SDKs require non-null userId");
37:     }
38: 
39:     @Override // android.os.Parcelable
40:     public final void writeToParcel(@NonNull Parcel parcel, int i) {
41:         String str = this.zba;

### `com/google/android/gms/common/api/PendingResults.java`

...
20:     }
21: 
22:     @NonNull
23:     public static <R extends Result> PendingResult<R> canceledPendingResult(@NonNull R r2) {
24:         Preconditions.checkNotNull(r2, "Result must not be null");
25:         Preconditions.checkArgument(r2.getStatus().getStatusCode() == 16, "Status code must be CommonStatusCodes.CANCELED");
26:         zaf zafVar = new zaf(r2);
27:         zafVar.cancel();
28:         return zafVar;
29:     }
30: 
31:     @NonNull
32:     @KeepForSdk
33:     public static <R extends Result> PendingResult<R> immediateFailedResult(@NonNull R r2, @NonNull GoogleApiClient googleApiClient) {
34:         Preconditions.checkNotNull(r2, "Result must not be null");
35:         Preconditions.checkArgument(!r2.getStatus().isSuccess(), "Status code must not be SUCCESS");
36:         zag zagVar = new zag(googleApiClient, r2);
37:         zagVar.setResult(r2);
38:         return zagVar;
39:     }
40: 
41:     @NonNull

### `com/google/android/gms/common/internal/ClientIdentity.java`

...
25:     @KeepForSdk
26:     @SafeParcelable.Field(defaultValueUnchecked = TEDefine.FACE_BEAUTY_NULL, m4483id = 2)
27:     public final String packageName;
28: 
29:     @KeepForSdk
30:     @SafeParcelable.Field(defaultValueUnchecked = MakeCommonException.ERROR_CODE_OTHER, m4483id = 1)
31:     public final int uid;
32: 
33:     @SafeParcelable.Constructor
34:     public ClientIdentity(@SafeParcelable.Param(m4484id = 1) int i, @Nullable @SafeParcelable.Param(m4484id = 2) String str) {
35:         this.uid = i;
36:         this.packageName = str;

### `com/google/android/gms/common/internal/safeparcel/SafeParcelable.java`

...
13:         @NonNull
14:         String creator();
15: 
16:         boolean creatorIsFinal() default true;
17: 
18:         boolean doNotParcelTypeDefaultValues() default false;
19: 
20:         boolean validate() default false;
21:     }
22: 
23:     public @interface Constructor {
24:     }

### `com/google/android/gms/common/server/response/FastSafeParcelableJsonResponse.java`

...
56:     @KeepForSdk
57:     public int hashCode() {
58:         int iHashCode = 0;
59:         for (FastJsonResponse.Field<?, ?> field : getFieldMappings().values()) {
60:             if (isFieldSet(field)) {
61:                 iHashCode = (iHashCode * 31) + Preconditions.checkNotNull(getFieldValue(field)).hashCode();
62:             }
63:         }
64:         return iHashCode;
65:     }
66: 
67:     @Override // com.google.android.gms.common.server.response.FastJsonResponse

### `com/google/android/gms/common/util/PlatformVersion.java`

...
129:     @KeepForSdk
130:     public static boolean isAtLeastT() {
131:         return Build.VERSION.SDK_INT >= 33;
132:     }
133: 
134:     @ChecksSdkIntAtLeast(api = 33, codename = "UpsideDownCake")
135:     @KeepForSdk
136:     public static boolean isAtLeastU() {
137:         if (isAtLeastT()) {
138:             return c82.x();
139:         }
140:         return false;
141:     }
142: 
143:     @ChecksSdkIntAtLeast(api = 34, codename = "VanillaIceCream")
144:     @KeepForSdk
145:     public static boolean isAtLeastV() {
146:         if (isAtLeastU()) {
147:             return c82.w();
148:         }
149:         return false;

### `com/google/android/gms/fido/fido2/api/common/UserVerificationMethods.java`

...
7:     public static final int USER_VERIFY_FACEPRINT = 16;
8:     public static final int USER_VERIFY_FINGERPRINT = 2;
9:     public static final int USER_VERIFY_HANDPRINT = 256;
10:     public static final int USER_VERIFY_LOCATION = 32;
11:     public static final int USER_VERIFY_NONE = 512;
12:     public static final int USER_VERIFY_PASSCODE = 4;
13:     public static final int USER_VERIFY_PATTERN = 128;
14:     public static final int USER_VERIFY_PRESENCE = 1;
15:     public static final int USER_VERIFY_VOICEPRINT = 8;
16: 
17:     private UserVerificationMethods() {
18:     }

### `com/google/android/gms/fido/u2f/api/common/ErrorResponseData.java`

...
42:         this.zza = ErrorCode.toErrorCode(i);
43:         this.zzb = str;
44:     }
45: 
46:     public ErrorResponseData(@NonNull ErrorCode errorCode) {
47:         this.zza = (ErrorCode) Preconditions.checkNotNull(errorCode);
48:         this.zzb = null;
49:     }
50: 
51:     public ErrorResponseData(@NonNull ErrorCode errorCode, @NonNull String str) {
52:         this.zza = (ErrorCode) Preconditions.checkNotNull(errorCode);
53:         this.zzb = str;
54:     }
55: 
56:     public boolean equals(@Nullable Object obj) {
57:         if (!(obj instanceof ErrorResponseData)) {
58:             return false;

### `com/google/android/gms/internal/auth/zzai.java`

...
1: package com.google.android.gms.internal.auth;
2: 
3: import android.accounts.Account;
4: import androidx.annotation.Nullable;
5: import com.google.android.gms.auth.account.WorkAccountApi;
6: import com.google.android.gms.common.api.Status;
7: 
8: /* loaded from: /tmp/likee-dex/classes4.dex */
9: final class zzai implements WorkAccountApi.AddAccountResult {
10:     private static final Account zza = new Account("DUMMY_NAME", "com.google");
11:     private final Status zzb;
12:     private final Account zzc;
13: 
14:     public zzai(Status status, @Nullable Account account) {
15:         this.zzb = status;
16:         this.zzc = account == null ? zza : account;
17:     }
18: 
19:     @Override // com.google.android.gms.auth.account.WorkAccountApi.AddAccountResult
20:     public final Account getAccount() {
21:         return this.zzc;
22:     }
23: 
24:     @Override // com.google.android.gms.common.api.Result
25:     public final Status getStatus() {

### `com/google/android/gms/internal/auth/zzal.java`

...
1: package com.google.android.gms.internal.auth;
2: 
3: import android.accounts.Account;
4: import com.google.android.gms.auth.account.WorkAccount;
5: import com.google.android.gms.auth.account.WorkAccountApi;
6: import com.google.android.gms.common.api.GoogleApiClient;
7: import com.google.android.gms.common.api.PendingResult;
8: import com.google.android.gms.common.api.Result;
9: import com.google.android.gms.common.api.Status;
10: 
11: /* loaded from: /tmp/likee-dex/classes4.dex */
12: public final class zzal implements WorkAccountApi {
13:     private static final Status zza = new Status(13);
14: 
15:     @Override // com.google.android.gms.auth.account.WorkAccountApi
16:     public final PendingResult<WorkAccountApi.AddAccountResult> addWorkAccount(GoogleApiClient googleApiClient, String str) {
17:         return googleApiClient.execute(new zzae(this, WorkAccount.API, googleApiClient, str));
18:     }
19: 
20:     @Override // com.google.android.gms.auth.account.WorkAccountApi
21:     public final PendingResult<Result> removeWorkAccount(GoogleApiClient googleApiClient, Account account) {
22:         return googleApiClient.execute(new zzag(this, WorkAccount.API, googleApiClient, account));
23:     }
24: 
25:     @Override // com.google.android.gms.auth.account.WorkAccountApi
26:     public final void setWorkAuthenticatorEnabled(GoogleApiClient googleApiClient, boolean z) {
27:         setWorkAuthenticatorEnabledWithResult(googleApiClient, z);
28:     }
29: 
30:     @Override // com.google.android.gms.auth.account.WorkAccountApi
31:     public final PendingResult<Result> setWorkAuthenticatorEnabledWithResult(GoogleApiClient googleApiClient, boolean z) {
32:         return googleApiClient.execute(new zzac(this, WorkAccount.API, googleApiClient, z));
33:     }
34: }

### `com/google/android/gms/internal/auth/zzby.java`

...
63:     GPLUS_INVALID_CHAR("GPlusInvalidChar"),
64:     GPLUS_INTERSTITIAL("GPlusInterstitial"),
65:     GPLUS_PROFILE_ERROR("ProfileUpgradeError"),
66:     AUTH_SECURITY_ERROR("AuthSecurityError"),
67:     AUTH_BINDING_ERROR("AuthBindingError"),
68:     ACCOUNT_NOT_PRESENT("AccountNotPresent"),
69:     APP_SUSPENDED("AppSuspended");
70: 
71:     private final String zzak;
72: 
73:     zzby(String str) {
74:         this.zzak = str;

### `com/google/android/gms/internal/measurement/zzgn.java`

...
163:         Code decompiled incorrectly, please refer to instructions dump.
164:     */
165:     public final T zza() {
166:         T tZzb;
167:         if (!this.zzl) {
168:             gh6.i("Attempt to access PhenotypeFlag not via codegen. All new PhenotypeFlags must be accessed through codegen APIs. If you believe you are seeing this error by mistake, you can add your flag to the exemption list located at //java/com/google/android/libraries/phenotype/client/lockdown/flags.textproto. Send the addition CL to ph-reviews@. See go/phenotype-android-codegen for information about generated code. See go/ph-lockdown for more information about this error.", zze.zza(this.zz
169:         }
170:         int i = zzf.get();
171:         if (this.zzj < i) {
172:             synchronized (this) {
173:                 try {
174:                     if (this.zzj < i) {

### `com/google/android/gms/location/LocationAvailability.java`

...
27: 
28:     @SafeParcelable.Field(defaultValueUnchecked = "LocationAvailability.STATUS_UNKNOWN", m4483id = 2)
29:     @Deprecated
30:     int zzb;
31: 
32:     @SafeParcelable.Field(defaultValueUnchecked = MakeCommonException.ERROR_CODE_OTHER, m4483id = 3)
33:     long zzc;
34: 
35:     @SafeParcelable.Field(defaultValueUnchecked = "LocationAvailability.STATUS_UNSUCCESSFUL", m4483id = 4)
36:     int zzd;
37: 
38:     @SafeParcelable.Field(m4483id = 5)

### `com/google/android/gms/measurement/internal/zzgm.java`

...
41:     @VisibleForTesting
42:     final boolean zza() throws IllegalStateException {
43:         try {
44:             PackageManagerWrapper packageManagerWrapperPackageManager = Wrappers.packageManager(this.zza.zza());
45:             if (packageManagerWrapperPackageManager != null) {
46:                 return packageManagerWrapperPackageManager.getPackageInfo("com.android.vending", UserVerificationMethods.USER_VERIFY_PATTERN).versionCode >= 80837300;
47:             }
48:             this.zza.zzj().zzp().zza("Failed to get PackageManager for Install Referrer Play Store compatibility check");
49:             return false;
50:         } catch (Exception e) {
51:             this.zza.zzj().zzp().zza("Failed to retrieve Play Store version for Install Referrer", e);
52:             return false;

### `com/google/common/base/Predicates.java`

...
233:         <T> xmk<T> withNarrowedType() {
234:             return this;
235:         }
236:     }
237: 
238:     private static class NotPredicate<T> implements xmk<T>, Serializable {
239:         private static final long serialVersionUID = 0;
240:         final xmk<T> predicate;
241: 
242:         NotPredicate(xmk<T> xmkVar) {
243:             xmkVar.getClass();
244:             this.predicate = xmkVar;
245:         }
246: 
247:         @Override // video.like.xmk
248:         public boolean apply(T t) {
249:             return !this.predicate.apply(t);
250:         }
251: 
252:         @Override // video.like.xmk
253:         public boolean equals(Object obj) {
254:             if (obj instanceof NotPredicate) {
255:                 return this.predicate.equals(((NotPredicate) obj).predicate);
256:             }
257:             return false;
258:         }
259: 
260:         public int hashCode() {
261:             return ~this.predicate.hashCode();
...
383:         }
384:     }
385: 
386:     /* renamed from: a */
387:     public static <T> xmk<T> m5877a(xmk<T> xmkVar) {
388:         return new NotPredicate(xmkVar);
389:     }
390: 
391:     /* renamed from: u */
392:     public static <T> xmk<T> m5878u(Collection<? extends T> collection) {
393:         return new InPredicate(collection);
394:     }

### `com/google/common/hash/ChecksumHashFunction.java`

...
37: 
38:         @Override // video.like.vs9
39:         /* renamed from: v */
40:         public final HashCode mo6389v() {
41:             long value = this.f7449y.getValue();
42:             return ChecksumHashFunction.this.bits == 32 ? HashCode.fromInt((int) value) : HashCode.fromLong(value);
43:         }
44:     }
45: 
46:     ChecksumHashFunction(InterfaceC2081v<? extends Checksum> interfaceC2081v, int i, String str) {
47:         interfaceC2081v.getClass();
48:         this.checksumSupplier = interfaceC2081v;

### `com/google/firebase/remoteconfig/internal/C2452u.java`

...
184:                 int i = this.f8350x;
185:                 if (i > 0) {
186:                     this.f8350x = i - 1;
187:                     this.f8347u.schedule(new z(), j, TimeUnit.MILLISECONDS);
188:                 } else if (!this.f8348v) {
189:                     m7677f(new FirebaseRemoteConfigClientException("Unable to connect to the server. Check your connection and try again.", FirebaseRemoteConfigException.Code.CONFIG_UPDATE_STREAM_ERROR));
190:                 }
191:             }
192:         } catch (Throwable th) {
193:             throw th;
194:         }
195:     }

### `com/google/protobuf/C2668d.java`

...
72:             }
73:         }
74:     }
75: 
76:     private C2668d(CodedOutputStream codedOutputStream) {
77:         CodedOutputStream codedOutputStream2 = (CodedOutputStream) Internal.checkNotNull(codedOutputStream, "output");
78:         this.output = codedOutputStream2;
79:         codedOutputStream2.wrapper = this;
80:     }
81: 
82:     public static C2668d forCodedOutput(CodedOutputStream codedOutputStream) {
83:         C2668d c2668d = codedOutputStream.wrapper;

### `com/p007o/zzz/imchat/chat/viewholder/ShareLiveViewHolderV2.java`

...
1073:         if (bGLiveShareMessage3 == null) {
1074:             return;
1075:         }
1076:         gva gvaVarV2 = gva.v(104);
1077:         gvaVarV2.k(shareLiveViewHolderV2.f9125B);
1078:         gvaVarV2.with("source", Integer.valueOf(gva.w())).with("to_uid", Integer.valueOf((int) ((BigoMessage) bGLiveShareMessage3).chatId)).with("directional_msgid", Integer.valueOf((int) (((BigoMessage) bGLiveShareMessage3).sendSeq >> 32))).with("is_bot", Boolean.valueOf(ClickUtilsExtKt.m8432u(bGLiveShareMessage3))).with("is_multi_game_share", BGLiveShareMessage.isMultiGameLiveShareMsg(shareLiveViewHolderV2.f9125B) ? "1" : MakeCommonException.ERROR_CODE_OTHER).with("multi_game_type", Integer.va
1079:     }
1080: 
1081:     @Override // video.like.dab
1082:     /* renamed from: a */
1083:     public final void mo8407a(@Nullable CountDownTimer countDownTimer) {
1084:         this.f9126C = countDownTimer;

### `com/p007o/zzz/imchat/groupchat/invite/p010vm/GroupInviteFriendsViewModelImpl$inviteFriends$1.java`

...
94:                 if (this.this$0.mo9022e() == 4) {
95:                     likeBaseReporterWith.with("create_source", new Integer(this.this$0.mo9034v8()));
96:                 }
97:                 likeBaseReporterWith.report();
98:             } else {
99:                 hrp.x("GroupInviteFriendsViewModel", "inviteFriends " + ((GroupChatInvitation.GroupChatInvitationRes) yVar.z()).getSendFailUidsList() + " error " + ((GroupChatInvitation.GroupChatInvitationRes) yVar.z()).getResCode());
100:                 if (this.$uids.size() == 1 || (sendFailUidsList = ((GroupChatInvitation.GroupChatInvitationRes) yVar.z()).getSendFailUidsList()) == null || sendFailUidsList.isEmpty()) {
101:                     this.this$0.m9023e9(new AbstractC3111z.a(this.$uids, this.$name));
102:                 } else {
103:                     ArrayList arrayList = new ArrayList();
104:                     ArrayList arrayList2 = new ArrayList();
105:                     List<Uid> list2 = this.$uids;

### `com/p007o/zzz/imchat/inbox/C3277w.java`

...
253:             }
254:             wb2.y yVar = (wb2) objZ;
255:             pyr.z().d("TAG", "");
256:             if (yVar instanceof wb2.z) {
257:                 pyr.z().e("VideoStatusLet", "fetchPrivateAccountContentStatus error");
258:             } else if ((yVar instanceof wb2.y) && ((GetFavoriteVideoList.CheckUnseePriAccountPostResponse) yVar.z()).getResCode() == 0) {
259:                 Map unseeStatusMap = ((GetFavoriteVideoList.CheckUnseePriAccountPostResponse) yVar.z()).getUnseeStatusMap();
260:                 Intrinsics.checkNotNullExpressionValue(unseeStatusMap, "getUnseeStatusMap(...)");
261:                 for (Map.Entry entry : unseeStatusMap.entrySet()) {
262:                     Long l = (Long) entry.getKey();
263:                     Boolean bool = (Boolean) entry.getValue();
264:                     HashMap<Long, Boolean> map = f10330x;

### `com/p007o/zzz/imchat/picture/picloader/PicFileLoader.java`

...
165:         @Override // video.like.hob
166:         @Nullable
167:         /* renamed from: z */
168:         public final f43 mo1751z(@NotNull nz6 nz6Var, int i, @NotNull vdl vdlVar, @NotNull eob eobVar) {
169:             Bitmap bitmapU;
170:             Intrinsics.checkNotNullParameter(nz6Var, "encodedImage");
171:             Intrinsics.checkNotNullParameter(vdlVar, "qualityInfo");
172:             Intrinsics.checkNotNullParameter(eobVar, "options");
173:             try {
174:                 bitmapU = u02.u(nz6Var, this.f10444z, this.f10443y);
175:             } catch (Throwable th) {
176:                 tjf.x("PicFileLoader", "AllPicImageDecode decode err: " + th.getMessage());

### `com/p012ss/android/medialib/MediaCodecUtils.java`

...
13:     private static final int AVCLevel62 = 524288;
14:     private static final int AVCProfileConstrainedBaseline = 65536;
15:     private static final int AVCProfileConstrainedHigh = 524288;
16:     private static final int AVCLevel6 = 131072;
17:     private static final int AVCLevel61 = 262144;
18:     private static final AVCLevel[] AVCLevels = {new AVCLevel(UserVerificationMethods.USER_VERIFY_PATTERN, 20250, 4000), new AVCLevel(256, 40500, KevaImpl.PrivateConstants.REPORT_VALUE_SIZE_THRESHOLD), new AVCLevel(UserVerificationMethods.USER_VERIFY_NONE, 108000, 14000), new AVCLevel(UserVerificationMethods.USER_VERIFY_ALL, 216000, 20000), new AVCLevel(2048, 245760, 20000), new AVCLevel(CodedOutputStream.DEFAULT_BUFFER_SIZE, 245760, 50000), new AVCLevel(8192, 522240, 50000), new AVCLevel(16384,
19: 
20:     private static class AVCLevel {
21:         int maxBitrate;
22:         int maxBlocksPerSecond;
23:         int mediaCodecLevel;
24: 

### `com/p012ss/android/ttve/mediacodec/MediaCodecUtils.java`

...
15:     private static final int AVCLevel62 = 524288;
16:     private static final int AVCProfileConstrainedBaseline = 65536;
17:     private static final int AVCProfileConstrainedHigh = 524288;
18:     private static final int AVCLevel6 = 131072;
19:     private static final int AVCLevel61 = 262144;
20:     private static final AVCLevel[] AVCLevels = {new AVCLevel(UserVerificationMethods.USER_VERIFY_PATTERN, 20250, 4000), new AVCLevel(256, 40500, KevaImpl.PrivateConstants.REPORT_VALUE_SIZE_THRESHOLD), new AVCLevel(UserVerificationMethods.USER_VERIFY_NONE, 108000, 14000), new AVCLevel(UserVerificationMethods.USER_VERIFY_ALL, 216000, 20000), new AVCLevel(2048, 245760, 20000), new AVCLevel(CodedOutputStream.DEFAULT_BUFFER_SIZE, 245760, 50000), new AVCLevel(8192, 522240, 50000), new AVCLevel(16384,
21: 
22:     private static class AVCLevel {
23:         int maxBitrate;
24:         int maxBlocksPerSecond;
25:         int mediaCodecLevel;
26: 

### `com/p012ss/android/ttve/mediacodec/TEAvcEncoder.java`

...
1421:         this.m_lastCodecData = codecDataPoll;
1422:         if (codecDataPoll != null) {
1423:             length = codecDataPoll.data.length;
1424:             this.mPicSendCount++;
1425:         }
1426:         VELogUtil.m9832d(TAG, "HW_ENCODE AVCQueue = " + this.AVCQueue.size() + ", mPicSendCount = " + this.mPicSendCount + ", mPicBufferCount = " + this.mPicBufferCount + ", mPicEncodeCount = " + this.mPicEncodeCount);
1427:         return length;
1428:     }
1429: 
1430:     /* JADX WARN: Code restructure failed: missing block: B:198:0x058a, code lost:
1431:     
1432:         if (r30.configByte != null) goto L205;
...
1910:                 length = codecDataPoll.data.length;
1911:                 this.mPicSendCount++;
1912:             } else {
1913:                 length = 0;
1914:             }
1915:             VELogUtil.m9832d(TAG, "HW_ENCODE AVCQueue = " + this.AVCQueue.size() + ", mPicSendCount = " + this.mPicSendCount + ", mPicBufferCount = " + this.mPicBufferCount + ", mPicEncodeCount = " + this.mPicEncodeCount);
1916:             return length;
1917:         } catch (Exception e5) {
1918:             VELogUtil.m9835e(TAG, VELogUtil.formatLog(TAG, "drainOutputBuffer exception:" + e5.getMessage(), new VELogUtil.LogData[0]));
1919:             return VEResult.TER_MEDIA_CODEC_DEQUEUE_OUTPUT_BUFFER_EXCEPTION;
1920:         }
1921:     }
...
2138:     public void releaseEncoder() throws JSONException {
2139:         TEMonitor.perfLong(0, TEMonitorNewKeys.TE_RECORD_IS_STOP_BEFORE_EXTRA_DATA, this.configByte == null ? 1L : 0L);
2140:         StringBuilder sb = new StringBuilder("TE_RECORD_IS_STOP_BEFORE_EXTRA_DATA: ");
2141:         sb.append(this.configByte == null);
2142:         VELogUtil.m9837i(TAG, sb.toString());
2143:         VELogUtil.m9837i(TAG, "HW_ENCODE AVCQueue = " + this.AVCQueue.size() + ", mPicSendCount = " + this.mPicSendCount + ", mPicBufferCount = " + this.mPicBufferCount + ", mPicEncodeCount = " + this.mPicEncodeCount);
2144:         VELogUtil.m9832d(TAG, "HW_ENCODE releaseEncoder");
2145:         stopEncoder();
2146:         reportEncInfo();
2147:         VELogUtil.m9837i(TAG, "releaseEncoder");
2148:         if (this.mSmartCodec != null) {
2149:             VELogUtil.m9835e(TAG, "release SmartCodec");

### `com/p012ss/android/ttve/mediacodec/TEMediaCodecResourceManager.java`

...
53:                 return true;
54:             }
55:             int i5 = sUsedCodecBlocksSize;
56:             int i6 = i * i2 * i3;
57:             if (i5 + i6 > i4) {
58:                 VELogUtil.m9832d(TAG, "checkCanFastImport is false, sUsedCodecBlocksSize: " + sUsedCodecBlocksSize + ", width: " + i + ", height: " + i2 + ", fps: " + i3);
59:                 return false;
60:             }
61:             if (i5 > 0) {
62:                 int i7 = sSafeLimitSize;
63:                 if (i4 - i7 > 0 && i5 + i6 > i4 - i7) {
64:                     VELogUtil.m9832d(TAG, "checkCanFastImport is false, sUsedCodecBlocksSize: " + sUsedCodecBlocksSize + ", width: " + i + ", height: " + i2 + ", fps: " + i3);
65:                     return false;
66:                 }
67:             }
68:             VELogUtil.m9832d(TAG, "checkCanFastImport is true");
69:             return true;
70:         } catch (Throwable th) {

### `com/p012ss/android/ttve/nativePort/TERecorderInterface.java`

...
149: 
150:     private native int nativeSetSubSurface(long j, Surface surface, int i, int i2);
151: 
152:     private native void nativeSetWaterMark(long j, Bitmap bitmap, int i, int i2, int i3, int i4, int i5, int i6);
153: 
154:     private native int nativeStartFollowingShotPreview(long j);
155: 
156:     private native int nativeStartPrePlay(long j);
157: 
158:     private native int nativeStartPreview(long j, Surface surface);
159: 
160:     private native int nativeStartRecord(long j, float f);
161: 
162:     private native int nativeStartRender(long j);
163: 
164:     private native void nativeStopFollowShowRender(long j, boolean z);
165: 
166:     private native int nativeStopFollowingShotPreview(long j);
167: 
168:     private native int nativeStopPrePlay(long j);
169: 
170:     private native int nativeStopPreview(long j, long j2);
171: 
172:     private native int nativeStopPreviewParallel(long j);
...
536:             return;
537:         }
538:         nativeSetWaterMark(j, vEWatermarkParam.waterMarkBitmap, vEWatermarkParam.width, vEWatermarkParam.height, vEWatermarkParam.xOffset, vEWatermarkParam.yOffset, vEWatermarkParam.position.ordinal(), vEWatermarkParam.rotation);
539:     }
540: 
541:     public int startFollowingShotPreview() {
542:         long j = this.mHandle;
543:         if (j == 0) {
544:             return -112;
545:         }
546:         return nativeStartFollowingShotPreview(j);
547:     }
548: 
549:     public int startPrePlay() {
550:         return nativeStartPrePlay(this.mHandle);
551:     }
552: 
...
568:             return;
569:         }
570:         nativeStopFollowShowRender(j, z);
571:     }
572: 
573:     public void stopFollowingShotPreview() {
574:         long j = this.mHandle;
575:         if (j == 0) {
576:             return;
577:         }
578:         nativeStopFollowingShotPreview(j);
579:     }
580: 
581:     public int stopPrePlay() {
582:         return nativeStopPrePlay(this.mHandle);
583:     }
584: 

### `com/p012ss/android/ugc/aweme/mediachoose/VideoCheckInfo.java`

...
48:         if ((i2 & 8) != 0) {
49:             str2 = videoCheckInfo.fileSuffix;
50:         }
51:         String str5 = str2;
52:         if ((i2 & 16) != 0) {
53:             i = videoCheckInfo.errorCode;
54:         }
55:         int i3 = i;
56:         if ((i2 & 32) != 0) {
57:             str3 = videoCheckInfo.errorMsg;
58:         }
59:         return videoCheckInfo.copy(z, str4, j2, str5, i3, str3);
...
100:         }
101:         if (!(obj instanceof VideoCheckInfo)) {
102:             return false;
103:         }
104:         VideoCheckInfo videoCheckInfo = (VideoCheckInfo) obj;
105:         return this.success == videoCheckInfo.success && Intrinsics.areEqual(this.checkerType, videoCheckInfo.checkerType) && this.costTime == videoCheckInfo.costTime && Intrinsics.areEqual(this.fileSuffix, videoCheckInfo.fileSuffix) && this.errorCode == videoCheckInfo.errorCode && Intrinsics.areEqual(this.errorMsg, videoCheckInfo.errorMsg);
106:     }
107: 
108:     /* JADX WARN: Multi-variable type inference failed */
109:     /* JADX WARN: Type inference failed for: r0v1, types: [int] */
110:     /* JADX WARN: Type inference failed for: r0v12 */
111:     /* JADX WARN: Type inference failed for: r0v13 */
...
126:         return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
127:     }
128: 
129:     @NotNull
130:     public String toString() {
131:         return "VideoCheckInfo(success=" + this.success + ", checkerType=" + this.checkerType + ", costTime=" + this.costTime + ", fileSuffix=" + this.fileSuffix + ", errorCode=" + this.errorCode + ", errorMsg=" + this.errorMsg + ")";
132:     }
133: }

### `com/p012ss/android/vesdk/TERecorder.java`

...
708:         } catch (NumberFormatException unused) {
709:             return null;
710:         }
711:     }
712: 
713:     private void _checkForceOutputSize(VEVideoEncodeSettings vEVideoEncodeSettings) {
714:         synchronized (this.mFuncLock) {
715:             try {
716:                 TEFuncProxy tEFuncProxy = this.mFuncProxy;
717:                 if (tEFuncProxy != null && (tEFuncProxy instanceof TEDuetV2Proxy)) {
718:                     VESize outputSize = ((TEDuetV2Proxy) tEFuncProxy).getOutputSize();
719:                     if (outputSize.isValid()) {
...
840:     private void changeVideoOutputSizeViaInner(int i, int i2) throws JSONException {
841:         int nAlign = TEUtils.getNAlign(i, 16, true);
842:         int nAlign2 = TEUtils.getNAlign(i2, 16, true);
843:         VEVideoEncodeSettings vEVideoEncodeSettingsBuild = new VEVideoEncodeSettings.Builder(1, this.mVideoEncodeSettings).setVideoRes(nAlign, nAlign2).build();
844:         this.mVideoEncodeSettings = vEVideoEncodeSettingsBuild;
845:         _checkForceOutputSize(vEVideoEncodeSettingsBuild);
846:         this.mRecorder.changeVideoEncodeSettings(this.mVideoEncodeSettings);
847:         VELogUtil.m9837i(TAG, "changeVideoOutputSizeViaInner: width=" + nAlign + ", height=" + nAlign2);
848:     }
849: 
850:     private void checkDisplaySettings(VEDisplaySettings vEDisplaySettings) {
851:         if (VEConfigCenter.getInstance().getValue(VEConfigKeys.KEY_ENABLE_RECORD_CANVAS_SIZE_OPT, false).booleanValue()) {
...
1871:     }
1872: 
1873:     @Override // com.p012ss.android.vesdk.TERecorderBase
1874:     public void changeVideoEncodeSettings(VEVideoEncodeSettings vEVideoEncodeSettings) {
1875:         this.mVideoEncodeSettings = vEVideoEncodeSettings;
1876:         _checkForceOutputSize(vEVideoEncodeSettings);
1877:         this.mRecorder.changeVideoEncodeSettings(vEVideoEncodeSettings);
1878:     }
1879: 
1880:     @Override // com.p012ss.android.vesdk.TERecorderBase
1881:     public void changeVideoOutputSize(int i, int i2) throws JSONException {
1882:         VELogUtil.m9837i(TAG, "changeOutputVideoSize: width=" + i + ", height=" + i2);
...
1889:                 return;
1890:             }
1891:         }
1892:         VEVideoEncodeSettings vEVideoEncodeSettingsBuild = new VEVideoEncodeSettings.Builder(1, this.mVideoEncodeSettings).setVideoRes(i, i2).build();
1893:         this.mVideoEncodeSettings = vEVideoEncodeSettingsBuild;
1894:         _checkForceOutputSize(vEVideoEncodeSettingsBuild);
1895:         this.mRecorder.changeVideoEncodeSettings(this.mVideoEncodeSettings);
1896:     }
1897: 
1898:     @Override // com.p012ss.android.vesdk.TERecorderBase
1899:     public int[] checkComposerNodeExclusion(String str, String str2) {
1900:         return this.mEffect.checkComposerNodeExclusion(str, str2);
...
5508:             _startCameraPreview(this.mCameraPreview, true);
5509:         }
5510:     }
5511: 
5512:     @Override // com.p012ss.android.vesdk.TERecorderBase
5513:     public int startFollowingShotPreview() {
5514:         return this.mRecorder.startFollowingShotPreview();
5515:     }
5516: 
5517:     @Override // com.p012ss.android.vesdk.TERecorderBase
5518:     public int startPlayTrack(int i, int i2) {
5519:         return this.mRecorder.setPlayTrackStatus(i, i2, 0, -1L, false);
5520:     }
...
5720:     public void stopFollowShowRender(boolean z) {
5721:         this.mRecorder.stopFollowShowRender(z);
5722:     }
5723: 
5724:     @Override // com.p012ss.android.vesdk.TERecorderBase
5725:     public void stopFollowingShotPreview() {
5726:         this.mRecorder.stopFollowingShotPreview();
5727:     }
5728: 
5729:     @Override // com.p012ss.android.vesdk.TERecorderBase
5730:     public int stopPrePlay(VEListener.VECallListener vECallListener) {
5731:         this.mCanSetBgm = true;
5732:         return stopPrePlay(vECallListener, new VEPrePlayStopParams.Builder().setSync(false).build());

### `com/p012ss/android/vesdk/TERecorderBase.java`

...
1582:     }
1583: 
1584:     public void startCameraPreview(ICameraPreview iCameraPreview, boolean z) {
1585:     }
1586: 
1587:     public int startFollowingShotPreview() {
1588:         return 0;
1589:     }
1590: 
1591:     public void startMediaRecord(@NonNull String str, @NonNull ICameraCapture iCameraCapture) throws IOException {
1592:     }
1593: 
...
1651:     }
1652: 
1653:     public void stopFollowShowRender(boolean z) {
1654:     }
1655: 
1656:     public void stopFollowingShotPreview() {
1657:     }
1658: 
1659:     public void stopMediaRecord(@NonNull ICameraCapture iCameraCapture) {
1660:     }
1661: 
1662:     public int stopPrePlay(VEListener.VECallListener vECallListener) {

### `com/p012ss/android/vesdk/VEConfigCenter.java`

...
355:         addConfig(VEConfigKeys.KEY_GBU_TRACE_INFO, new ValuePkt(dataType3, 0, configType, "vesdk gbu pipeline trace info"));
356:         addConfig(VEConfigKeys.KEY_ENABLE_COMPILE_TIMEOUT_DIAGNOSIS, new ValuePkt(dataType2, bool, configType, "compile timeout diagnosis"));
357:         addConfig(VEConfigKeys.KEY_ENABLE_REFACTOR_AUDIO, new ValuePkt(dataType2, bool, configType, "enable audio refactor"));
358:         addConfig(VEConfigKeys.KEY_PRIVACY_ERROR_ACTION, new ValuePkt(dataType3, 2, configType, VEConfigKeys.KEY_PRIVACY_ERROR_ACTION));
359:         addConfig(VEConfigKeys.KEY_PRIVACY_ERROR_CHECK_INTERVAL, new ValuePkt(dataType3, 1000, configType, VEConfigKeys.KEY_PRIVACY_ERROR_CHECK_INTERVAL));
360:         addConfig(VEConfigKeys.KEY_PRIVACY_ERROR_CHECK_THRESHOLD, new ValuePkt(dataType3, Integer.valueOf(AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS), configType, VEConfigKeys.KEY_PRIVACY_ERROR_CHECK_THRESHOLD));
361:         addConfig(VEConfigKeys.KEY_ENABLE_OES_TEXTURE_SHOT_SCREEN, new ValuePkt(dataType2, bool, configType, "enable 2d texture shot screen"));
362:         addConfig(VEConfigKeys.KEY_ENABLE_HWDECODE_PLAYBACK_DROPFRAME_OPT, new ValuePkt(dataType2, bool, configType, "hwdecode playback dropframe opt"));
363:         addConfig(VEConfigKeys.KEY_ENABLE_UPLOAD_VIRTURAL_MEM_SIZE, new ValuePkt(dataType2, bool, configType, "enable upload virtual mem size"));
364:         addConfig(VEConfigKeys.KEY_ENABLE_MPEG24VP89_HWDECODER, new ValuePkt(dataType2, bool, configType, "enable mpeg24 vp89 hwdecoder"));
365:         addConfig(VEConfigKeys.KEY_ENABLE_IMAGE_ALGORITHM_REUSE_AND_OPT_FOR_AMAZING, new ValuePkt(dataType2, bool, configType, "imageAlgorithm Reuse and optForAmazing"));
366:         addConfig(VEConfigKeys.KEY_BYTEVC1_10BIT_HWENCODER_TIMEOUT, new ValuePkt(dataType3, Integer.valueOf(KevaImpl.PrivateConstants.REPORT_VALUE_SIZE_THRESHOLD), configType, "byteVC1 10bit hardware encoder timeout params"));

### `com/p012ss/android/vesdk/VEEditor.java`

...
3739:         vEEditor.miFrameCount = i;
3740:         return i;
3741:     }
3742: 
3743:     private void addCopyright() throws NoSuchAlgorithmException {
3744:         String strGenerateMd5Checkcode = DigestUtils.generateMd5Checkcode(Build.MODEL.toLowerCase());
3745:         VELogUtil.m9842w(TAG, "addCopyright... ");
3746:         this.mVideoEditor.addMetaData("copyright", strGenerateMd5Checkcode);
3747:     }
3748: 
3749:     private String addFileInfoCache(String str) {
3750:         synchronized (this) {
3751:             try {
3752:                 if (TextUtils.isEmpty(str)) {
...
4253:                 jSONObject.put("aTrimOut", iArr4 != null ? Arrays.toString(iArr4) : "");
4254:                 jSONObject.put("videoSpeed", fArr != null ? Arrays.toString(fArr) : "");
4255:                 jSONObject.put("audioSpeed", fArr2 != null ? Arrays.toString(fArr2) : "");
4256:                 jSONObject.put("rotate", rotate_degreeArr != null ? Arrays.toString(rotate_degreeArr) : "");
4257:                 jSONObject.put("videoOutRes", video_ratio.name());
4258:                 jSONObject.put("cacheCheckTime", MakeCommonException.ERROR_CODE_OTHER);
4259:                 jSONObject.put("createSceneTime", "" + (System.currentTimeMillis() - this.mlInitTimeMS));
4260:                 StringBuilder sb = new StringBuilder("");
4261:                 sb.append(this.miCacheHitCount / (this.miCacheMissCount + r7));
4262:                 jSONObject.put("hitRate", sb.toString());
4263:                 jSONObject.put(ApplogUtils.VESDK_EVENT_RESULT_CODE_KEY, iInitVideoEditor2);
4264:                 ApplogUtils.onEvent(ApplogUtils.VESDK_EVENT_EDITOR_INIT_VIDEO, jSONObject, ApplogUtils.EVENT_TYPE_BUSINESS);
...
6374:                 jSONObject.put("aTrimOut", "");
6375:                 jSONObject.put("videoSpeed", "");
6376:                 jSONObject.put("audioSpeed", "");
6377:                 jSONObject.put("rotate", "");
6378:                 jSONObject.put("videoOutRes", video_ratio.name());
6379:                 jSONObject.put("cacheCheckTime", MakeCommonException.ERROR_CODE_OTHER);
6380:                 jSONObject.put("createSceneTime", "" + (System.currentTimeMillis() - this.mlInitTimeMS));
6381:                 StringBuilder sb = new StringBuilder("");
6382:                 sb.append(this.miCacheHitCount / (this.miCacheMissCount + r6));
6383:                 jSONObject.put("hitRate", sb.toString());
6384:                 jSONObject.put(ApplogUtils.VESDK_EVENT_RESULT_CODE_KEY, iInitVideoEditor);
6385:                 ApplogUtils.onEvent(ApplogUtils.VESDK_EVENT_EDITOR_INIT_VIDEO, jSONObject, ApplogUtils.EVENT_TYPE_BUSINESS);

### `com/p012ss/android/vesdk/VERecorder.java`

...
3413: 
3414:     public void startCameraPreview(ICameraPreview iCameraPreview, boolean z) {
3415:         this.mRecorder.startCameraPreview(iCameraPreview, z);
3416:     }
3417: 
3418:     public int startFollowingShotPreview() {
3419:         return this.mRecorder.startFollowingShotPreview();
3420:     }
3421: 
3422:     public void startMediaRecord(@NonNull String str, @NonNull ICameraCapture iCameraCapture) throws IOException {
3423:         this.mRecorder.startMediaRecord(str, iCameraCapture);
3424:     }
3425: 
...
3555: 
3556:     public void stopFollowShowRender(boolean z) {
3557:         this.mRecorder.stopFollowShowRender(z);
3558:     }
3559: 
3560:     public void stopFollowingShotPreview() {
3561:         this.mRecorder.stopFollowingShotPreview();
3562:     }
3563: 
3564:     @RequiresApi(api = 18)
3565:     public void stopMediaRecord(ICameraCapture iCameraCapture) {
3566:         this.mRecorder.stopMediaRecord(iCameraCapture);
3567:     }

### `com/p012ss/android/vesdk/utils/DigestUtils.java`

...
17:             return false;
18:         }
19:         return (str2.substring(0, 12) + md5Hex(str2.substring(0, 12) + str).substring(12, 32)).equals(str2);
20:     }
21: 
22:     public static String generateMd5Checkcode(String str) throws NoSuchAlgorithmException {
23:         String strMd5Hex = md5Hex(System.currentTimeMillis() + "");
24:         return strMd5Hex.substring(0, 12) + md5Hex(strMd5Hex.substring(0, 12) + str).substring(12, 32);
25:     }
26: 
27:     public static byte[] hexStringToBytes(String str) throws IllegalArgumentException {
28:         if (str == null || str.length() % 2 == 1) {

### `com/p012ss/ugc/android/editor/track/control/MultiTrackController.java`

...
70: import video.like.msp;
71: import video.like.mtp;
72: import video.like.nk8;
73: import video.like.ntp;
74: import video.like.oho;
75: import video.like.otp;
76: import video.like.pl5;
77: import video.like.ptp;
78: import video.like.pv4;
79: import video.like.smm;
80: import video.like.ueh;
81: import video.like.vom;
...
907:                 }
908:                 this.this$0.m9941k().refreshUI();
909:             }
910:         }, 1));
911:         g gVarM48349gk = ptpVar.m48349gk();
912:         final Function1<otp, Unit> function1 = new Function1<otp, Unit>() { // from class: com.ss.ugc.android.editor.track.control.MultiTrackController$initObserve$2
913:             {
914:                 super(1);
915:             }
916: 
917:             public /* bridge */ /* synthetic */ Object invoke(Object obj) {
918:                 invoke((otp) obj);
919:                 return Unit.z;
920:             }
921: 
922:             public final void invoke(otp otpVar) {
923:                 jkf jkfVar = jkf.f46658z;
924:                 MultiTrackController.m9927e(this.this$0);
925:                 jkf.m44297z("MultiTrackController", "maxTimeState changed: " + otpVar);
926:                 this.this$0.m9941k().setTimeState(otpVar.m47533y(), otpVar.m47534z());
927:                 this.this$0.m9941k().tryRefreshLimitBg(otpVar.m47533y() / ((long) 1000));
928:                 long jM47533y = otpVar.m47533y() - otpVar.m47534z();
929:                 C3915y c3915y = this.this$0.f10751u;
930:                 if (c3915y == null) {
931:                     Intrinsics.throwUninitializedPropertyAccessException("mainTrackController");
932:                     c3915y = null;
933:                 }
934:                 c3915y.m9992w(jM47533y);
...
1010:                     if (dropFrameRequest3 != null) {
1011:                         dropFrameRequest3.m10414u(listM40529y);
1012:                     }
1013:                     TrackPanel trackPanelM9941k = multiTrackController.m9941k();
1014:                     MultiTrackController.C3913z c3913z = multiTrackController.f10745j;
1015:                     otp otpVar = (otp) multiTrackController.m9942l().m48349gk().getValue();
1016:                     trackPanelM9941k.setDropTrack(listM40529y, c3913z, otpVar != null ? otpVar.m47533y() : 0L);
1017:                     multiTrackController.f10752v.m10302Yj(false);
1018:                 }
1019:             }
1020:         };
1021:         uehVarM48346dk.observe(fragmentActivity, new g1i() { // from class: video.like.f5h
1022:             public final void onChanged(Object obj) {

### `com/p012ss/ugc/android/editor/track/utils/MediaUtil.java`

...
346:                         int i14 = iArr[6];
347:                         int i15 = iArr[7];
348:                         int i16 = iArr[8];
349:                         int i17 = iArr[3];
350:                         String videoEncodeTypeByID = VEUtils.getVideoEncodeTypeByID(i16);
351:                         Intrinsics.checkNotNullExpressionValue(videoEncodeTypeByID, "getVideoEncodeTypeByID(...)");
352:                         g8rVar = new g8r(str, i, i2, i11, i3, i12, i13, i14, i15, i16, i17, videoEncodeTypeByID, iArr[9]);
353:                     }
354:                 }
355:                 f11308y.put(str, g8rVar);
356:             }
357:         } finally {

### `com/volcengine/auth/api/EOAuthErrCode.java`

...
24:     public static final EOAuthErrCode EO_AUTH_SUBFILE_INVALID = new EOAuthErrCode("EO_AUTH_SUBFILE_INVALID", 7, 7);
25:     public static final EOAuthErrCode EO_AUTH_ID_NOT_MATCH = new EOAuthErrCode("EO_AUTH_ID_NOT_MATCH", 8, 8);
26:     public static final EOAuthErrCode EO_AUTH_NO_FUNC = new EOAuthErrCode("EO_AUTH_NO_FUNC", 9, 9);
27:     public static final EOAuthErrCode EO_AUTH_NETWORK_ERROR = new EOAuthErrCode("EO_AUTH_NETWORK_ERROR", 10, 10);
28:     public static final EOAuthErrCode EO_AUTH_GET_AUTHMSG_ERROR = new EOAuthErrCode("EO_AUTH_GET_AUTHMSG_ERROR", 11, 11);
29:     public static final EOAuthErrCode EO_AUTH_MD5_CHECK_FAILED = new EOAuthErrCode("EO_AUTH_MD5_CHECK_FAILED", 12, 12);
30:     public static final EOAuthErrCode EO_AUTH_DL_FILE_ERR = new EOAuthErrCode("EO_AUTH_DL_FILE_ERR", 13, 13);
31:     public static final EOAuthErrCode EO_AUTH_UNKNOWN = new EOAuthErrCode("EO_AUTH_UNKNOWN", 14, 14);
32:     public static final EOAuthErrCode EO_AUTH_PARSE_EXCEPTION = new EOAuthErrCode("EO_AUTH_PARSE_EXCEPTION", 15, KevaImpl.PrivateConstants.REPORT_VALUE_SIZE_THRESHOLD);
33: 
34:     private static final /* synthetic */ EOAuthErrCode[] $values() {
35:         return new EOAuthErrCode[]{EO_SUCCESS, EO_AUTH_CONFIG_INCORRECT, EO_AUTH_FILE_NOT_FOUND, EO_AUTH_FILE_TYPE_INCORRECT, EO_AUTH_FILE_VERSION_NOT_SUPPORT, EO_AUTH_FILE_CONTENT_INCOMPLETE, EO_AUTH_EXPIRED, EO_AUTH_SUBFILE_INVALID, EO_AUTH_ID_NOT_MATCH, EO_AUTH_NO_FUNC, EO_AUTH_NETWORK_ERROR, EO_AUTH_GET_AUTHMSG_ERROR, EO_AUTH_MD5_CHECK_FAILED, EO_AUTH_DL_FILE_ERR, EO_AUTH_UNKNOWN, EO_AUTH_PARSE_EXCEPTION};

### `com/volcengine/auth/core/EOAuthManager.java`

...
164:         /* renamed from: z */
165:         @NotNull
166:         private final EOAuthErrCode f11785z;
167: 
168:         public C4036z(@NotNull EOAuthErrCode eOAuthErrCode, @NotNull String str) {
169:             Intrinsics.checkNotNullParameter(eOAuthErrCode, "errCode");
170:             Intrinsics.checkNotNullParameter(str, LikeErrorReporter.MSG);
171:             this.f11785z = eOAuthErrCode;
172:             this.f11784y = str;
173:         }
174: 
175:         public final boolean equals(@Nullable Object obj) {

### `com/volcengine/easyeditor/impl/C4070y.java`

...
31: /* loaded from: /tmp/likee-dex/classes21.dex */
32: public final class C4070y extends go1 implements sxa {
33:     @Override // video.like.sxa
34:     /* renamed from: R */
35:     public final void mo10643R(@NotNull ch6 ch6Var) {
36:         Intrinsics.checkNotNullParameter(ch6Var, "encoderLisenter");
37:         m42149w1().getMediaRuntimeApi().setEncoderListener(ch6Var);
38:     }
39: 
40:     /* renamed from: T0 */
41:     public final void m10644T0(@NotNull final String str, @Nullable final Long l, int i, int i2, @Nullable final Function2 function2) {
42:         Intrinsics.checkNotNullParameter(str, "savePath");

### `com/volcengine/easyeditor/impl/ImportImpl.java`

...
95:         return (NLETrack) this.f11848v.getValue();
96:     }
97: 
98:     /* renamed from: B1 */
99:     private final ArrayList m10637B1(long j, ArrayList arrayList) {
100:         NLETrackSlot nLETrackSlotPrevious;
101:         nz0 nz0VarM49832v;
102:         bdb bdbVarM10593I;
103:         bdb bdbVarM10593I2;
104:         jkf jkfVar = jkf.f46658z;
105:         jkf.m44295x(m42150x1(), "importMedias begin......");
106:         NLEModel model = m42148v1().getModel();
...
118:         VecNLETrackSlotSPtr sortedSlots2 = m10636A1().getSortedSlots();
119:         Intrinsics.checkNotNullExpressionValue(sortedSlots2, "getSortedSlots(...)");
120:         ListIterator<NLETrackSlot> listIterator = sortedSlots2.listIterator(sortedSlots2.size());
121:         while (true) {
122:             if (!listIterator.hasPrevious()) {
123:                 nLETrackSlotPrevious = null;
124:                 break;
125:             }
126:             nLETrackSlotPrevious = listIterator.previous();
127:             if (nLETrackSlotPrevious.getEndTime() <= j) {
128:                 break;
129:             }
130:         }
131:         NLETrackSlot nLETrackSlot2 = nLETrackSlotPrevious;
132:         Iterator it = arrayList.iterator();
133:         long endTime = j;
134:         while (it.hasNext()) {
135:             Object next = it.next();
136:             int i2 = i + 1;
137:             if (i < 0) {

### `com/volcengine/effectone/editorui/draft/controller/impl/DefaultDraftController$realSaveDraft$2.java`

...
226:                     editorDraftItem3 = editorDraftItem2;
227:                     objectRef3 = objectRef2;
228:                     objectRef2 = objectRef3;
229:                     editorDraftItem2 = editorDraftItem3;
230:                 }
231:                 LikeBaseReporter.getInstance(UserVerificationMethods.USER_VERIFY_PATTERN, f86.class).with("session", y.g(CukaieConstants.KEYS.KEY_SESSION_ID)).with("eo_scene", "editor save").with("eo_result", !Intrinsics.areEqual(editorDraftItem2, objectRef2.element) ? "1" : MakeCommonException.ERROR_CODE_OTHER).report();
232:                 return Boolean.valueOf(!Intrinsics.areEqual(editorDraftItem2, objectRef2.element));
233:             }
234:             DefaultDraftController defaultDraftController = this.this$0;
235:             String uuid = ((EditorDraftItem) objectRef.element).getUuid();
236:             this.L$0 = objectRef;
237:             this.L$1 = editorDraftItem;
...
250:                 editorDraftItem3 = (EditorDraftItem) this.L$1;
251:                 objectRef3 = (Ref.ObjectRef) this.L$0;
252:                 u.y(obj);
253:                 objectRef2 = objectRef3;
254:                 editorDraftItem2 = editorDraftItem3;
255:                 LikeBaseReporter.getInstance(UserVerificationMethods.USER_VERIFY_PATTERN, f86.class).with("session", y.g(CukaieConstants.KEYS.KEY_SESSION_ID)).with("eo_scene", "editor save").with("eo_result", !Intrinsics.areEqual(editorDraftItem2, objectRef2.element) ? "1" : MakeCommonException.ERROR_CODE_OTHER).report();
256:                 return Boolean.valueOf(!Intrinsics.areEqual(editorDraftItem2, objectRef2.element));
257:             }
258:             editorDraftItem2 = (EditorDraftItem) this.L$1;
259:             objectRef2 = (Ref.ObjectRef) this.L$0;
260:             u.y(obj);
261:             objM10911y = obj;
...
274:         editorDraftItem92.setDirPath(absolutePath2);
275:         ((EditorDraftItem) objectRef2.element).setSavedToLocal(true);
276:         DefaultDraftController.m10912z(this.this$0).m10942v((EditorDraftItem) objectRef2.element);
277:         if (!StringsKt.L(((EditorDraftItem) objectRef2.element).getAiMagicTaskId())) {
278:         }
279:         LikeBaseReporter.getInstance(UserVerificationMethods.USER_VERIFY_PATTERN, f86.class).with("session", y.g(CukaieConstants.KEYS.KEY_SESSION_ID)).with("eo_scene", "editor save").with("eo_result", !Intrinsics.areEqual(editorDraftItem2, objectRef2.element) ? "1" : MakeCommonException.ERROR_CODE_OTHER).report();
280:         return Boolean.valueOf(!Intrinsics.areEqual(editorDraftItem2, objectRef2.element));
281:     }
282: }

### `com/volcengine/effectone/editorui/external/EOExportManager.java`

...
251:         this.eoExporter.m11111j(str, th6Var, rhaVar);
252:     }
253: 
254:     public final void exportVideoWithNleSetting(@NotNull String str, @NotNull NLEVideoEncodeSettings nLEVideoEncodeSettings, @Nullable rha rhaVar) {
255:         Intrinsics.checkNotNullParameter(str, "outputPath");
256:         Intrinsics.checkNotNullParameter(nLEVideoEncodeSettings, "nleVideoEncodeSettings");
257:         this.eoExporter.m11112k(str, nLEVideoEncodeSettings, rhaVar);
258:     }
259: 
260:     @Nullable
261:     public final EOExportModel getEOExportModel() {
262:         return this.eoExporter.m11115n();

### `com/volcengine/effectone/editorui/external/impl/EOExportManagerImpl.java`

...
801:         sxa mediaRuntimeApi;
802:         EditorManager editorManager;
803:         Unit unit;
804:         INLEMediaRuntime mediaRuntimeApi2;
805:         Intrinsics.checkNotNullParameter(str, "outputPath");
806:         Intrinsics.checkNotNullParameter(nLEVideoEncodeSettings, "nleVideoEncodeSettings");
807:         jkf jkfVar = jkf.f46658z;
808:         jkf.m44297z("EOEditorManagerImpl", "export bps is " + nLEVideoEncodeSettings.getBps());
809:         File file = new File(str);
810:         if (file.exists()) {
811:             boolean zCanWrite = file.canWrite();
812:             boolean z = !zCanWrite;

### `com/volcengine/effectone/editorui/sticker/album/CropImageActivityNew.java`

...
115:                     if (cropImageView3 == null) {
116:                         Intrinsics.throwUninitializedPropertyAccessException("cropImageView");
117:                     } else {
118:                         cropImageView = cropImageView3;
119:                     }
120:                     Intrinsics.checkNotNull(bitmapDecodeStream);
121:                     cropImageView.setImageBitmap(bitmapDecodeStream);
122:                 } catch (Throwable th) {
123:                     th = th;
124:                     inputStream = inputStreamOpenInputStream;
125:                     try {
126:                         jkf jkfVar = jkf.f46658z;

### `com/volcengine/effectone/resource/data/EOResourceItem.java`

...
96:         this.requirements = list2;
97:         this.resourceUrl = str12;
98:     }
99: 
100:     public /* synthetic */ EOResourceItem(String str, long j, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, int i2, List list, Map map, Map map2, List list2, String str12, int i3, DefaultConstructorMarker defaultConstructorMarker) {
101:         this((i3 & 1) != 0 ? null : str, j, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? null : str3, (i3 & 16) != 0 ? "" : str4, (i3 & 32) != 0 ? null : str5, (i3 & 64) != 0 ? "" : str6, (i3 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? "" : str7, (i3 & 256) != 0 ? null : str8, (i3 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? null : str9, (i3 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? null : str10, (i3 & 2048) != 0 ? null : str11, (i3 & CodedOutputStream.DEFAULT_BUFFER_SIZE) 
102:     }
103: 
104:     @Nullable
105:     public final String component1() {
106:         return this.arKey;
107:     }

### `com/volcengine/effectone/resource/data/ResResourceItem.java`

...
124:         this.requirements = list2;
125:         this.resourceUrl = str11;
126:     }
127: 
128:     public /* synthetic */ ResResourceItem(String str, String str2, Map map, String str3, String str4, Map map2, String str5, String str6, String str7, String str8, String str9, String str10, Map map3, int i, int i2, List list, Map map4, Map map5, List list2, String str11, int i3, DefaultConstructorMarker defaultConstructorMarker) {
129:         this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? null : map, (i3 & 8) != 0 ? null : str3, (i3 & 16) != 0 ? null : str4, (i3 & 32) != 0 ? null : map2, (i3 & 64) != 0 ? null : str5, (i3 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? null : str6, (i3 & 256) != 0 ? null : str7, (i3 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? null : str8, (i3 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? null : str9, (i3 & 2048) != 0 ? null : str10, (i3 & CodedOutp
130:     }
131: 
132:     @Nullable
133:     public final String component1() {
134:         return this.arKey;
135:     }

### `com/volcengine/p015ck/album/base/AlbumConfig.java`

...
77:         this.confirmTextResId = i3;
78:         this.finishClazz = cls;
79:     }
80: 
81:     public /* synthetic */ AlbumConfig(String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, int i, int i2, long j, long j2, boolean z9, int i3, Class cls, int i4, DefaultConstructorMarker defaultConstructorMarker) {
82:         this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? false : z, (i4 & 4) != 0 ? false : z2, (i4 & 8) != 0 ? false : z3, (i4 & 16) != 0 ? true : z4, (i4 & 32) != 0 ? true : z5, (i4 & 64) != 0 ? false : z6, (i4 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? true : z7, (i4 & 256) != 0 ? true : z8, (i4 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? 35 : i, (i4 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? 1 : i2, (i4 & 2048) != 0 ? 0L : j, (i4 & CodedOutputStream.DEFAULT_BUFFER_SIZE
83:     }
84: 
85:     @NotNull
86:     public final String component1() {
87:         return this.hintText;
88:     }

### `io/reactivex/internal/operators/parallel/ParallelReduceFull$ParallelReduceFullMainSubscriber.java`

...
10: import video.like.rio;
11: 
12: /* loaded from: /tmp/likee-dex/classes21.dex */
13: final class ParallelReduceFull$ParallelReduceFullMainSubscriber<T> extends DeferredScalarSubscription<T> {
14:     private static final long serialVersionUID = -5370107872170712765L;
15:     final AtomicReference<ParallelReduceFull$SlotPair<T>> current;
16:     final AtomicReference<Throwable> error;
17:     final or1<T, T, T> reducer;
18:     final AtomicInteger remaining;
19:     final ParallelReduceFull$ParallelReduceFullInnerSubscriber<T>[] subscribers;
20: 
21:     ParallelReduceFull$ParallelReduceFullMainSubscriber(rio<? super T> rioVar, int i, or1<T, T, T> or1Var) {
...
30:         this.subscribers = parallelReduceFull$ParallelReduceFullInnerSubscriberArr;
31:         this.reducer = or1Var;
32:         this.remaining.lazySet(i);
33:     }
34: 
35:     ParallelReduceFull$SlotPair<T> addValue(T t) {
36:         ParallelReduceFull$SlotPair<T> parallelReduceFull$SlotPair;
37:         int iTryAcquireSlot;
38:         while (true) {
39:             parallelReduceFull$SlotPair = this.current.get();
40:             if (parallelReduceFull$SlotPair == null) {
41:                 ParallelReduceFull$SlotPair<T> parallelReduceFull$SlotPair2 = new ParallelReduceFull$SlotPair<>();
42:                 AtomicReference<ParallelReduceFull$SlotPair<T>> atomicReference = this.current;
43:                 while (!atomicReference.compareAndSet(null, parallelReduceFull$SlotPair2)) {
44:                     if (atomicReference.get() != null) {
45:                         break;
46:                     }
47:                 }
48:                 parallelReduceFull$SlotPair = parallelReduceFull$SlotPair2;
49:             }
50:             iTryAcquireSlot = parallelReduceFull$SlotPair.tryAcquireSlot();
51:             if (iTryAcquireSlot >= 0) {
52:                 break;
53:             }
54:             AtomicReference<ParallelReduceFull$SlotPair<T>> atomicReference2 = this.current;
55:             while (!atomicReference2.compareAndSet(parallelReduceFull$SlotPair, null) && atomicReference2.get() == parallelReduceFull$SlotPair) {
56:             }
57:         }
58:         if (iTryAcquireSlot == 0) {
59:             parallelReduceFull$SlotPair.first = t;
60:         } else {
61:             parallelReduceFull$SlotPair.second = t;
62:         }
63:         if (!parallelReduceFull$SlotPair.releaseSlot()) {
64:             return null;
65:         }
66:         AtomicReference<ParallelReduceFull$SlotPair<T>> atomicReference3 = this.current;
67:         while (!atomicReference3.compareAndSet(parallelReduceFull$SlotPair, null) && atomicReference3.get() == parallelReduceFull$SlotPair) {
68:         }
69:         return parallelReduceFull$SlotPair;
70:     }
71: 
72:     @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, io.reactivex.internal.subscriptions.BasicIntQueueSubscription, video.like.zio
73:     public void cancel() {
74:         for (ParallelReduceFull$ParallelReduceFullInnerSubscriber<T> parallelReduceFull$ParallelReduceFullInnerSubscriber : this.subscribers) {
75:             parallelReduceFull$ParallelReduceFullInnerSubscriber.cancel();
...
77:     }
78: 
79:     void innerComplete(T t) {
80:         if (t != null) {
81:             while (true) {
82:                 ParallelReduceFull$SlotPair<T> parallelReduceFull$SlotPairAddValue = addValue(t);
83:                 if (parallelReduceFull$SlotPairAddValue == null) {
84:                     break;
85:                 }
86:                 try {
87:                     t = this.reducer.apply(parallelReduceFull$SlotPairAddValue.first, parallelReduceFull$SlotPairAddValue.second);
88:                     c0i.m39014x(t, "The reducer returned a null value");
89:                 } catch (Throwable th) {
90:                     kel.m44782w(th);
91:                     innerError(th);
92:                     return;
93:                 }
94:             }
95:         }
96:         if (this.remaining.decrementAndGet() == 0) {
97:             ParallelReduceFull$SlotPair<T> parallelReduceFull$SlotPair = this.current.get();
98:             this.current.lazySet(null);
99:             if (parallelReduceFull$SlotPair != null) {
100:                 complete(parallelReduceFull$SlotPair.first);
101:             } else {
102:                 this.downstream.onComplete();
103:             }
104:         }
105:     }
106: 

### `io/reactivex/internal/operators/parallel/ParallelReduceFull$SlotPair.java`

...
1: package io.reactivex.internal.operators.parallel;
2: 
3: import java.util.concurrent.atomic.AtomicInteger;
4: 
5: /* loaded from: /tmp/likee-dex/classes21.dex */
6: final class ParallelReduceFull$SlotPair<T> extends AtomicInteger {
7:     private static final long serialVersionUID = 473971317683868662L;
8:     T first;
9:     final AtomicInteger releaseIndex = new AtomicInteger();
10:     T second;
11: 
12:     ParallelReduceFull$SlotPair() {
13:     }
14: 
15:     boolean releaseSlot() {
16:         return this.releaseIndex.incrementAndGet() == 2;
17:     }
18: 

### `p023s/p024b/p025p/ProfileMoreDialog.java`

...
711:         if (mg5Var23 == null) {
712:             Intrinsics.throwUninitializedPropertyAccessException("binding");
713:             mg5Var23 = null;
714:         }
715:         ConstraintLayout constraintLayout15 = mg5Var23.u;
716:         Intrinsics.checkNotNullExpressionValue(constraintLayout15, "layoutQrCode");
717:         constraintLayout15.setOnClickListener(new ViewOnClickListenerC5616b(constraintLayout15, 200L, this));
718:         mg5 mg5Var24 = this.binding;
719:         if (mg5Var24 == null) {
720:             Intrinsics.throwUninitializedPropertyAccessException("binding");
721:         } else {
722:             mg5Var2 = mg5Var24;

### `p023s/p024b/p025p/decoration/UserDecorationRepository$checkVideoPropsSwitch$1.java`

...
80:                 }
81:                 u.y(obj);
82:                 yVar = (wb2) obj;
83:                 if (!(yVar instanceof wb2.y)) {
84:                     wb2.y yVar2 = yVar;
85:                     if (((UserDecoration.CheckVideoPropsSwitchRes) yVar2.z()).getRescode() == 0) {
86:                         if (((UserDecoration.CheckVideoPropsSwitchRes) yVar2.z()).getFuncOpen() != 1 && ((UserDecoration.CheckVideoPropsSwitchRes) yVar2.z()).getHasProps() != 1) {
87:                             z = false;
88:                         }
89:                         C10764z.m29933x().f29549C9.m40688a(z);
90:                         hrp.u("UserDecorationRepository", "CheckVideoPropsSwitchReq resCode=" + ((UserDecoration.CheckVideoPropsSwitchRes) yVar2.z()).getRescode() + ", funcOpen:" + ((UserDecoration.CheckVideoPropsSwitchRes) yVar2.z()).getFuncOpen() + ", hasProps:" + ((UserDecoration.CheckVideoPropsSwitchRes) yVar2.z()).getHasProps());
91:                     } else {
92:                         hrp.x("UserDecorationRepository", "CheckVideoPropsSwitchReq failed! resCode = " + ((UserDecoration.CheckVideoPropsSwitchRes) yVar2.z()).getRescode());
93:                     }
94:                 } else if (yVar instanceof wb2.z) {
95:                     hrp.x("UserDecorationRepository", "CheckVideoPropsSwitchReq failed! res = " + ((wb2.z) yVar).z());
96:                 } else {
97:                     int i2 = xc3.z;
98:                 }

### `p023s/p024b/p025p/decoration/like/ProfileBackgroundLikeViewModel$sendBackgroundLikeProto$1.java`

...
147:                 str = "sendBackgroundLikeProto CResult Error: ";
148:                 result = obj;
149:             }
150:             wb2.y yVar = (wb2) result;
151:             if (yVar instanceof wb2.y) {
152:                 hrp.z("ProfileBackgroundLikeViewModel", "sendBackgroundLikeProto CResult Success: " + ((UserShieldKeywords.SetBackgroundLikeResponse) yVar.z()).getRescode());
153:                 if (((UserShieldKeywords.SetBackgroundLikeResponse) yVar.z()).getRescode() == 0) {
154:                     final ProfileBackgroundLikeViewModel profileBackgroundLikeViewModel2 = this.this$0;
155:                     if (i == 0) {
156:                         z = false;
157:                     }
158:                     qdp.w(new Runnable() { // from class: s.b.p.decoration.like.x

### `p023s/p024b/p025p/decoration/preview/ProfileBackgroundPreviewViewModel$tryToUseBackground$1.java`

...
123:                 }
124:                 u.y(obj);
125:             }
126:             wb2.y yVar = (wb2) obj;
127:             if (yVar instanceof wb2.y) {
128:                 hrp.z("ProfileBackgroundPreviewViewModel", "sendBackgroundLikeProto CResult Success: " + ((UserDbgwBasePb.SetUserDressupResponse) yVar.z()).getRescode());
129:                 ProfileBackgroundPreviewViewModel profileBackgroundPreviewViewModel2 = this.this$0;
130:                 profileBackgroundPreviewViewModel2.emit(profileBackgroundPreviewViewModel2.m14436Yj(), new Integer(((UserDbgwBasePb.SetUserDressupResponse) yVar.z()).getRescode()));
131:             } else if (yVar instanceof wb2.z) {
132:                 hrp.z("ProfileBackgroundPreviewViewModel", "sendBackgroundLikeProto CResult Error: " + ((wb2.z) yVar).z());
133:             } else {
134:                 hrp.z("ProfileBackgroundPreviewViewModel", "sendBackgroundLikeProto CResult Error: unknown");

### `p023s/p024b/p025p/header/ProfileHeaderViewComponent.java`

...
1862:         });
1863:         this.f16194R = kotlin.x.y(new Function0<String>() { // from class: s.b.p.header.ProfileHeaderViewComponent$country$2
1864:             @NotNull
1865:             public final String invoke() {
1866:                 String strG = Utils.g(gn0.w());
1867:                 Intrinsics.checkNotNullExpressionValue(strG, "getCountryCode(...)");
1868:                 String upperCase = strG.toUpperCase(Locale.ROOT);
1869:                 Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
1870:                 return upperCase;
1871:             }
1872:         });
1873:         this.f16198V = -1;
...
1936:         boolean zM14446Da = m14446Da();
1937:         View view2 = xlrVarM53851w.f60625T;
1938:         ImageView imageView = xlrVarM53851w.f60635l;
1939:         boolean zY1 = false;
1940:         if (zM14446Da) {
1941:             Intrinsics.checkNotNullExpressionValue(imageView, "icQrCode");
1942:             imageView.setVisibility(0);
1943:             Intrinsics.checkNotNullExpressionValue(view2, "vQrcodeDivider");
1944:             view2.setVisibility(0);
1945:             imageView.setOnClickListener(companionProxyClickListener);
1946:             view2.setOnClickListener(companionProxyClickListener);
1947:         } else {
1948:             Intrinsics.checkNotNullExpressionValue(imageView, "icQrCode");
1949:             imageView.setVisibility(8);
1950:             Intrinsics.checkNotNullExpressionValue(view2, "vQrcodeDivider");
1951:             view2.setVisibility(8);
1952:         }
1953:         this.f16215l = xlrVarM53851w;
1954:         yYAvatarView.getYYAvatar().setOnClickListener((CompanionProxyClickListener) kqdVarY.getValue());
1955:         Drawable drawableV = oqh.v(2131236722);
1956:         if (Build.VERSION.SDK_INT >= 23) {

### `p023s/p024b/p025p/header/ProfileLiveHeaderViewComponent.java`

...
1845:         });
1846:         this.f16261L = kotlin.x.y(new Function0<String>() { // from class: s.b.p.header.ProfileLiveHeaderViewComponent$country$2
1847:             @NotNull
1848:             public final String invoke() {
1849:                 String strG = Utils.g(gn0.w());
1850:                 Intrinsics.checkNotNullExpressionValue(strG, "getCountryCode(...)");
1851:                 String upperCase = strG.toUpperCase(Locale.ROOT);
1852:                 Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
1853:                 return upperCase;
1854:             }
1855:         });
1856:         this.f16266Q = kotlin.x.y(new Function0<mbm>() { // from class: s.b.p.header.ProfileLiveHeaderViewComponent$richIdentificationPullVm$2
...
1895:             }
1896:         });
1897:         boolean zY1 = false;
1898:         if (m14649za()) {
1899:             ImageView imageView = ylrVarM54445w.f61620p;
1900:             Intrinsics.checkNotNullExpressionValue(imageView, "icQrCode");
1901:             imageView.setVisibility(0);
1902:             ImageView imageView2 = ylrVarM54445w.f61620p;
1903:             Intrinsics.checkNotNullExpressionValue(imageView2, "icQrCode");
1904:             imageView2.setVisibility(0);
1905:             View view2 = ylrVarM54445w.f61606K;
1906:             Intrinsics.checkNotNullExpressionValue(view2, "vQrcodeDivider");
1907:             view2.setVisibility(0);
1908:             ylrVarM54445w.f61620p.setOnClickListener(companionProxyClickListener);
1909:             ylrVarM54445w.f61606K.setOnClickListener(companionProxyClickListener);
1910:         } else {
1911:             ImageView imageView3 = ylrVarM54445w.f61620p;
1912:             Intrinsics.checkNotNullExpressionValue(imageView3, "icQrCode");
1913:             imageView3.setVisibility(8);
1914:             View view3 = ylrVarM54445w.f61606K;
1915:             Intrinsics.checkNotNullExpressionValue(view3, "vQrcodeDivider");
1916:             view3.setVisibility(8);
1917:         }
1918:         LikeAutoResizeTextViewCompat likeAutoResizeTextViewCompat = ylrVarM54445w.f61604I;
1919:         Intrinsics.checkNotNullExpressionValue(likeAutoResizeTextViewCompat, "tvSubname");
1920:         omr.x(likeAutoResizeTextViewCompat);
1921:         ylrVarM54445w.f61604I.setMinTextSize(9);

### `p023s/p024b/p025p/page/BaseProfilePageView.java`

...
1110:         }
1111:     }
1112: 
1113:     /* renamed from: g0 */
1114:     public final void m14884g0(@NotNull String str) {
1115:         Intrinsics.checkNotNullParameter(MakeCommonException.ERROR_CODE_OTHER, VEEditor.MVConsts.TYPE_TEXT);
1116:         w4b w4bVar = this.f16450g;
1117:         if (w4bVar != null) {
1118:             ((ProfilePanelHeaderViewComponent) w4bVar).m14715Y0(MakeCommonException.ERROR_CODE_OTHER);
1119:         }
1120:     }
1121: 
...
1127:         }
1128:     }
1129: 
1130:     /* renamed from: h0 */
1131:     public final void m14886h0(@NotNull String str) {
1132:         Intrinsics.checkNotNullParameter(MakeCommonException.ERROR_CODE_OTHER, VEEditor.MVConsts.TYPE_TEXT);
1133:         w4b w4bVar = this.f16450g;
1134:         if (w4bVar != null) {
1135:             ((ProfilePanelHeaderViewComponent) w4bVar).m14716Z0(MakeCommonException.ERROR_CODE_OTHER);
1136:         }
1137:     }
1138: 

### `p023s/p024b/p025p/page/UserProfilePage.java`

...
311:                 try {
312:                     yk3.O(userInfoStruct.getName());
313:                     yk3.N(userInfoStruct.middleHeadUrl);
314:                     yk3.H(userInfoStruct.bigHeadUrl);
315:                     yk3.I(userInfoStruct.bigoId);
316:                     int i2 = userInfoStruct.interestBirthYear;
317:                     dhb dhbVarG = vbs.G();
318:                     if (dhbVarG != null) {
319:                         try {
320:                             dhbVarG.p9(i2);
321:                         } catch (RemoteException unused) {
322:                         }

### `p023s/p026f/p027s/subscribe/SubscribeRepository.java`

...
452:         zVarNewBuilder.w(c14688x2.m52680z());
453:         zVarNewBuilder.f(c14688x2.m52674a());
454:         zVarNewBuilder.a(c14688x2.m52677w());
455:         zVarNewBuilder.d(c14688x2.m52675u());
456:         String strEncodeToString = Base64.encodeToString(tc0.y(yk3.B().toString()), 2);
457:         Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
458:         String strX = a2b.x(yk3.e());
459:         Intrinsics.checkNotNullExpressionValue(strX, "getIpString(...)");
460:         String strU = yk3.u();
461:         if (strU == null) {
462:             strU = "";
463:         }

### `p023s/p026f/p027s/subscribe/SubscribeViewModel$preOrder$1$1.java`

...
55:         }
56: 
57:         @Override // video.like.q2k
58:         /* renamed from: z */
59:         public final void mo15280z(@NotNull String str) {
60:             Intrinsics.checkNotNullParameter(str, "bizCode");
61:             hrp.u("SubscribeViewModel", "paymentFlow success bizCode = ".concat(str));
62:             SubscribeViewModel subscribeViewModel = this.f16796z;
63:             subscribeViewModel.emit(subscribeViewModel.f16739B, Boolean.TRUE);
64:         }
65:     }
66: 

### `p023s/p026f/p027s/unsubscribe/viewmodel/UnsubscribeDiamondViewModel$doUnsubscribe$1.java`

...
43:     Object L$2;
44:     Object L$3;
45:     int label;
46:     final /* synthetic */ C6040v this$0;
47: 
48:     @SourceDebugExtension({"SMAP\nProtoSourceExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProtoSourceExt.kt\nsg/bigo/kt/common/ProtoSourceExtKt$ensureSendSuspendWithErrorCode$2$2\n*L\n1#1,315:1\n*E\n"})
49:     /* renamed from: s.f.s.unsubscribe.viewmodel.UnsubscribeDiamondViewModel$doUnsubscribe$1$z */
50:     public static final class C6038z extends y5m<rni> {
51:         final /* synthetic */ String $TAG;
52:         final /* synthetic */ oh2 $continuation;
53:         final /* synthetic */ k5b $request;
54: 
...
120:             final String str = "ProtoSourceExt";
121:             this.L$3 = "ProtoSourceExt";
122:             this.label = 1;
123:             c cVar = new c(z.x(this), 1);
124:             cVar.initCancellability();
125:             cVar.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: s.f.s.unsubscribe.viewmodel.UnsubscribeDiamondViewModel$doUnsubscribe$1$invokeSuspend$$inlined$ensureSendSuspendWithErrorCode$default$1
126:                 /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
127:                 {
128:                     super(1);
129:                 }
130: 
131:                 public /* bridge */ /* synthetic */ Object invoke(Object obj2) {

### `p048x/p049m/p050a/sendpanel/C15175v.java`

...
11:     }
12: 
13:     /* renamed from: u */
14:     public final void m55521u(int i) {
15:         SendStarPanelViewModelImpl.f62983i.getClass();
16:         tjf.x(SendStarPanelViewModelImpl.f62984j, "OnAddFollowFailed, failCode = " + i);
17:     }
18: 
19:     /* renamed from: v */
20:     public final void m55522v() {
21:     }
22: }

### `p048x/p049m/p050a/sendpanel/SplRankDisplayViewModelImpl$onAction$1.java`

...
74:         if (yVar instanceof wb2.z) {
75:             tjf.x("SendStarPanelViewModelImpl", "FetchRankInfo error");
76:         } else if (yVar instanceof wb2.y) {
77:             wb2.y yVar2 = yVar;
78:             if (((SuperLike.GetPostRecvSuperlikeRankResponse) yVar2.z()).getResCode() != 0) {
79:                 tjf.x("SendStarPanelViewModelImpl", "FetchRankInfo success, but resCode = " + ((SuperLike.GetPostRecvSuperlikeRankResponse) yVar2.z()).getResCode());
80:                 return Unit.z;
81:             }
82:             SplRankDisplayViewModelImpl splRankDisplayViewModelImpl = this.this$0;
83:             splRankDisplayViewModelImpl.emit(splRankDisplayViewModelImpl.m55427ak(), new Long(((SuperLike.GetPostRecvSuperlikeRankResponse) yVar2.z()).getTotalUserCount()));
84:             List userInfosList = ((SuperLike.GetPostRecvSuperlikeRankResponse) yVar2.z()).getUserInfosList();
85:             List list = userInfosList;

### `sg/bigo/flashcall/AbstractC6161z.java`

...
160:         @NotNull
161:         private final String f17118z;
162: 
163:         /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
164:         public y(@NotNull String str, short s2, @Nullable PhoneCallLogData phoneCallLogData) {
165:             super("CheckPinCodeAndSetPwd", null);
166:             Intrinsics.checkNotNullParameter(str, "pin");
167:             this.f17118z = str;
168:             this.f17117y = s2;
169:             this.f17116x = phoneCallLogData;
170:         }
171: 

### `sg/bigo/flashcall/C6147a.java`

...
35:     }
36: 
37:     /* renamed from: Wc */
38:     public final void m15646Wc(int i, boolean z, @Nullable String str, @Nullable String str2, @Nullable Map map) throws RemoteException {
39:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f17075z;
40:         hrp.x("FlashCallVerifyViewModelImpl", "checkPinCodeForLogin fail, error=" + i + ",data=" + str + ",params.opType=" + flashCallVerifyViewModelImpl.m15645yk().getOpType());
41:         flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m15631nk(), new uw2(i, str, z, this.f17074y, this.f17073x));
42:         enf enfVarY = enf.y();
43:         enfVarY.o("flashcall_fail", String.valueOf(i));
44:         enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - flashCallVerifyViewModelImpl.m15633pk()));
45:         enfVarY.w(441);
46:     }
...
53:     /* renamed from: f4 */
54:     public final void m15647f4(@Nullable Map<Object, Object> map) throws RemoteException {
55:         int iA;
56:         long jCurrentTimeMillis = System.currentTimeMillis();
57:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f17075z;
58:         enf.y().a(2, flashCallVerifyViewModelImpl.m15645yk().getOpType().toCodeVerificationSrc(), (jCurrentTimeMillis - flashCallVerifyViewModelImpl.m15633pk()) / 1000);
59:         enf enfVarY = enf.y();
60:         enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - flashCallVerifyViewModelImpl.m15633pk()));
61:         enfVarY.w(440);
62:         try {
63:             iA = yk3.A();
64:             try {
...
67:             } catch (YYServiceUnboundException unused) {
68:             }
69:         } catch (YYServiceUnboundException unused2) {
70:             iA = 0;
71:         }
72:         hrp.u("FlashCallVerifyViewModelImpl", "checkPinCodeForLogin onOpSuccess, cur uid:" + iA);
73:         sg.bigo.sdk.blivestat.u.H().a0(rrp.w(), "phone");
74:         FlashCallVerifyViewModelImpl.m15606ak(flashCallVerifyViewModelImpl);
75:         sg.bigo.live.login.b.J(false);
76:         sg.bigo.live.login.b.E("7", (PinCodeType) null);
77:     }
78: 

### `sg/bigo/flashcall/C6148b.java`

...
25:     }
26: 
27:     public final void onOpFailed(int i) throws RemoteException {
28:         hrp.x("FlashCallVerifyViewModelImpl", "checkVideoCommunityEntrance onOpFailed");
29:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f17076z;
30:         if (flashCallVerifyViewModelImpl.m15645yk().getOpType() == LoginOperationType.OPERATION_LOGIN_PIN_CODE) {
31:             flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m15632ok(), Unit.z);
32:         }
33:     }
34: 
35:     /* renamed from: w */
36:     public final void m15649w() {
37:         hrp.u("FlashCallVerifyViewModelImpl", "checkVideoCommunityEntrance onOpSuccess");
38:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f17076z;
39:         if (flashCallVerifyViewModelImpl.m15645yk().getOpType() == LoginOperationType.OPERATION_LOGIN_PIN_CODE) {
40:             flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m15632ok(), Unit.z);
41:         }
42:     }
43: }

### `sg/bigo/flashcall/C6149c.java`

...
38:     }
39: 
40:     /* renamed from: Wc */
41:     public final void m15650Wc(int i, boolean z, @Nullable String str, @Nullable String str2, @Nullable Map map) throws RemoteException {
42:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f17080z;
43:         hrp.x("FlashCallVerifyViewModelImpl", "doCheckPinCodeAndSetPwd fail, reason=" + i + ",data=" + str + ",params.opType=" + flashCallVerifyViewModelImpl.m15645yk() + ".opType");
44:         flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m15628lk(), new sw2(i, str, z, this.f17079y, this.f17078x, this.f17077w));
45:         enf enfVarY = enf.y();
46:         enfVarY.o("flashcall_fail", String.valueOf(i));
47:         enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - flashCallVerifyViewModelImpl.m15633pk()));
48:         enfVarY.w(441);
49:     }
...
54:     }
55: 
56:     /* renamed from: f4 */
57:     public final void m15651f4(@Nullable Map<Object, Object> map) throws RemoteException {
58:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f17080z;
59:         hrp.u("FlashCallVerifyViewModelImpl", "doCheckPinCodeAndSetPwd onOpSuccess");
60:         sg.bigo.live.login.b.J(false);
61:         try {
62:             rrp.w();
63:             flashCallVerifyViewModelImpl.m15645yk().getServerPhoneNum();
64:             yk3.M();
65:             yk3.P(flashCallVerifyViewModelImpl.m15645yk().getServerPhoneNum());
66:         } catch (YYServiceUnboundException unused) {
67:         }
68:         enf.y().a(2, flashCallVerifyViewModelImpl.m15645yk().getOpType().toCodeVerificationSrc(), (System.currentTimeMillis() - flashCallVerifyViewModelImpl.m15633pk()) / 1000);
69:         enf enfVarY = enf.y();
70:         enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - flashCallVerifyViewModelImpl.m15633pk()));
71:         enfVarY.w(440);
72:         FlashCallVerifyViewModelImpl.m15606ak(flashCallVerifyViewModelImpl);
73:         sg.bigo.sdk.blivestat.u.H().a0(rrp.w(), "phone");
74:         flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m15629mk(), new tw2(this.f17079y, this.f17078x));

### `sg/bigo/flashcall/C6150d.java`

...
32:     /* renamed from: Da */
33:     public final void m15653Da(int i, @Nullable byte[] bArr, @Nullable byte[] bArr2, @Nullable String str) throws RemoteException {
34:         hrp.x("FlashCallVerifyViewModelImpl", "checkPinForRegister fail, reason=" + i);
35:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f17083z;
36:         flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m15639uk(), new axl(i));
37:         enf.y().a(3, flashCallVerifyViewModelImpl.m15645yk().getOpType().toCodeVerificationSrc(), 0L);
38:         enf enfVarY = enf.y();
39:         enfVarY.o("flashcall_fail", String.valueOf(i));
40:         enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - flashCallVerifyViewModelImpl.m15633pk()));
41:         enfVarY.w(441);
42:     }
43: 
44:     /* renamed from: Na */
45:     public final void m15654Na(@Nullable byte[] bArr, @Nullable byte[] bArr2) throws RemoteException {
46:         hrp.u("FlashCallVerifyViewModelImpl", "register phone and login by pin success");
47:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f17083z;
48:         flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m15641vk(), new bxl(this.f17082y, bArr, bArr2, this.f17081x));
49:         enf.y().a(2, flashCallVerifyViewModelImpl.m15645yk().getOpType().toCodeVerificationSrc(), (System.currentTimeMillis() - flashCallVerifyViewModelImpl.m15633pk()) / 1000);
50:         enf enfVarY = enf.y();
51:         enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - flashCallVerifyViewModelImpl.m15633pk()));
52:         enfVarY.w(440);
53:     }
54: 
55:     @Nullable

### `sg/bigo/flashcall/C6151e.java`

...
46:         if (i == 2 || i == 11 || i == 13) {
47:             FlashCallVerifyViewModelImpl.m15613hk(flashCallVerifyViewModelImpl, "6");
48:             return;
49:         }
50:         if (i != 422) {
51:             FlashCallVerifyViewModelImpl.m15613hk(flashCallVerifyViewModelImpl, MakeCommonException.ERROR_CODE_OTHER);
52:             return;
53:         }
54:         enf enfVarY2 = enf.y();
55:         flashCallVerifyViewModelImpl.m15645yk().getPurePhone();
56:         Country country = flashCallVerifyViewModelImpl.m15645yk().getCountry();
57:         String str = country != null ? country.prefix : null;
...
67:         return null;
68:     }
69: 
70:     /* renamed from: c2 */
71:     public final void m15656c2(@Nullable String str, int i, long j, @Nullable String str2, @Nullable String str3, int i2, long j2, @Nullable String str4, @Nullable Map<Object, Object> map) throws RemoteException {
72:         hrp.u("FlashCallVerifyViewModelImpl", "getFlashCallNumber success, SMS template:" + str + ", c_code:" + i + " flashcallPrefix:" + str3 + " requiredPincodeType:" + i2);
73:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f17085z;
74:         if (flashCallVerifyViewModelImpl.m15645yk().isSignUp()) {
75:             FlashCallVerifyViewModelImpl.m15613hk(flashCallVerifyViewModelImpl, "1");
76:         }
77:         long j3 = this.f17084y;
78:         if (str3 != null && str3.length() != 0) {
79:             FlashCallVerifyViewModelImpl.m15612gk(flashCallVerifyViewModelImpl, j3);
80:             flashCallVerifyViewModelImpl.m15617zk(j3, str3);
81:             flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m15635rk(), Unit.z);
82:             return;
83:         }
84:         hrp.x("FlashCallVerifyViewModelImpl", "get pin code success, but flashcallPrefix is null:" + str3);
85:         flashCallVerifyViewModelImpl.m15619Bk(flashCallVerifyViewModelImpl.m15638sk() + 1);
86:         enf enfVarY = enf.y();
87:         enfVarY.o("is_sim_number_equal_call", String.valueOf(flashCallVerifyViewModelImpl.m15604Ak()));
88:         enfVarY.o("flashcall_fail", MakeCommonException.ERROR_CODE_OTHER);
89:         enfVarY.o("get_pin_count", String.valueOf(flashCallVerifyViewModelImpl.m15638sk()));
90:         enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - j3));

### `sg/bigo/flashcall/C6158w.java`

...
31:         public static final /* synthetic */ int[] f17102z;
32: 
33:         static {
34:             int[] iArr = new int[LoginOperationType.values().length];
35:             try {
36:                 iArr[LoginOperationType.OPERATION_VERIFY_PIN_CODE_ONLY.ordinal()] = 1;
37:             } catch (NoSuchFieldError unused) {
38:             }
39:             try {
40:                 iArr[LoginOperationType.VERIFY_SET_PASSWORD_PIN_CODE.ordinal()] = 2;
41:             } catch (NoSuchFieldError unused2) {
42:             }
43:             try {
44:                 iArr[LoginOperationType.VERIFY_RESET_PWD_BY_CODE.ordinal()] = 3;
45:             } catch (NoSuchFieldError unused3) {
46:             }
47:             try {
48:                 iArr[LoginOperationType.SECURITY_VERIFY_BY_CODE.ordinal()] = 4;
49:             } catch (NoSuchFieldError unused4) {
50:             }
51:             try {
52:                 iArr[LoginOperationType.UNKNOWN.ordinal()] = 5;
53:             } catch (NoSuchFieldError unused5) {
54:             }

### `sg/bigo/flashcall/FlashCallVerifyComponent.java`

...
150:             FlashCallVerifyComponent.this.m15591N0().S0();
151:             VerifyOverTimesDialog.z zVar = VerifyOverTimesDialog.Companion;
152:             int iM50064z = s29Var.m50064z();
153:             PinCodeType pinCodeType = PinCodeType.FLASH_CALL;
154:             zVar.getClass();
155:             if (VerifyOverTimesDialog.z.z(iM50064z, pinCodeType)) {
156:                 FragmentManager fragmentManagerM15594Q0 = FlashCallVerifyComponent.this.m15594Q0();
157:                 int codeVerificationSrc = FlashCallVerifyComponent.this.m15592O0().getOpType().toCodeVerificationSrc();
158:                 int iM50064z2 = s29Var.m50064z();
159:                 final FlashCallVerifyComponent flashCallVerifyComponent = FlashCallVerifyComponent.this;
160:                 VerifyOverTimesDialog.z.y(fragmentManagerM15594Q0, codeVerificationSrc, iM50064z2, new Function0<Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.3.1
161:                     {
162:                         super(0);
163:                     }
164: 
165:                     public /* bridge */ /* synthetic */ Object invoke() {
166:                         m57033invoke();
...
189:             if (s29Var.m50064z() == 525 && s29Var.m50063y() == PinCodeType.PIN_CODE.getValue()) {
190:                 TextView textView2 = FlashCallVerifyComponent.this.m15588K0().f42809u;
191:                 Intrinsics.checkNotNullExpressionValue(textView2, "tvTryOtherMethod");
192:                 textView2.setVisibility(0);
193:                 FlashCallVerifyComponent.this.m15591N0().S0();
194:                 LoginHelperKt.a((Function0) null, FlashCallVerifyComponent.this.m15591N0(), FlashCallVerifyComponent.this.m15592O0(), pinCodeType);
195:                 return;
196:             }
197:             if (s29Var.m50064z() != 522) {
198:                 CompatBaseActivity<?> compatBaseActivityM15591N0 = FlashCallVerifyComponent.this.m15591N0();
199:                 String strZ = p6m.z(s29Var.m50064z(), rrp.w());
200:                 final FlashCallVerifyComponent flashCallVerifyComponent2 = FlashCallVerifyComponent.this;
...
252:         }
253: 
254:         /* renamed from: z */
255:         public final void m15603z() {
256:             FlashCallVerifyComponent flashCallVerifyComponent = FlashCallVerifyComponent.this;
257:             if (flashCallVerifyComponent.m15592O0().getOpType() == LoginOperationType.OPERATION_VERIFY_LOGIN_PIN_CODE || flashCallVerifyComponent.m15592O0().getOpType() == LoginOperationType.OPERATION_FORGET_PW) {
258:                 InterfaceC6154u interfaceC6154uM15595R0 = flashCallVerifyComponent.m15595R0();
259:                 sw2 sw2Var = this.f17054y;
260:                 interfaceC6154uM15595R0.e9(new AbstractC6161z.y(sw2Var.m50640w(), (short) 64, sw2Var.m50643z()));
261:             }
262:         }
263:     }
...
341:     public static final void m15587J0(FlashCallVerifyComponent flashCallVerifyComponent, String str, byte[] bArr, byte[] bArr2, PhoneCallLogData phoneCallLogData) {
342:         flashCallVerifyComponent.getClass();
343:         UserRegisterInfo userRegisterInfo = new UserRegisterInfo();
344:         PhoneVerifyParams phoneVerifyParams = flashCallVerifyComponent.f17039c;
345:         userRegisterInfo.phoneNo = phoneVerifyParams.getServerPhoneNum();
346:         userRegisterInfo.countryCode = phoneVerifyParams.getCountry().code;
347:         userRegisterInfo.pinCode = str;
348:         userRegisterInfo.tempCookie = bArr;
349:         userRegisterInfo.tempSalt = bArr2;
350:         userRegisterInfo.forceRegister = 0;
351:         userRegisterInfo.gender = "2";
352:         userRegisterInfo.company = null;
...
413: 
414:     /* renamed from: S0 */
415:     public final void m15596S0(@NotNull sw2 sw2Var) {
416:         Intrinsics.checkNotNullParameter(sw2Var, "data");
417:         PhoneVerifyParams phoneVerifyParams = this.f17039c;
418:         if (phoneVerifyParams.getOpType() == LoginOperationType.OPERATION_VERIFY_LOGIN_PIN_CODE || phoneVerifyParams.getOpType() == LoginOperationType.OPERATION_FORGET_PW) {
419:             sg.bigo.live.login.b.D("7", (PinCodeType) null);
420:         }
421:         enf.y().a(3, phoneVerifyParams.getOpType().toCodeVerificationSrc(), 0L);
422:         if (sw2Var.m50639v() == 426) {
423:             AccountDeletingDialog.z zVar = AccountDeletingDialog.Companion;
424:             String strM50642y = sw2Var.m50642y();
425:             C6142y c6142y = new C6142y(sw2Var);
426:             zVar.getClass();
427:             AccountDeletingDialog.z.z(this.f17040d, strM50642y, "2", c6142y);
...
455:                     slfVar.m50377i(String.valueOf(sf3Var.m50261e()));
456:                     slfVar.m50376h(sf3Var.m50265w());
457:                     slfVar.m50375g(new C6141x());
458:                     slfVar.m50383z().show(context);
459:                 } else {
460:                     tjf.x("USER_COMPLAIN", "checkPinCodeForLogin : parseJson success : " + sf3Var);
461:                     pkp.w(p6m.z(i, rrp.w()), 1);
462:                 }
463:             } catch (Exception unused) {
464:                 tjf.x("USER_COMPLAIN", "checkPinCodeForLogin : parseJson fail");
465:                 pkp.w(p6m.z(i, rrp.w()), 1);
466:             }
467:         } else if (i == 426) {
468:             AccountDeletingDialog.z zVar = AccountDeletingDialog.Companion;
469:             C6140w c6140w = new C6140w(str2, phoneCallLogData);
470:             zVar.getClass();
...
476:         } else {
477:             pkp.w(p6m.z(i, rrp.w()), 1);
478:         }
479:         if (i == 13 && Utils.L(rrp.w())) {
480:             Bundle bundle = new Bundle();
481:             bundle.putString("EXTRA", "FlashCallVerifyComponent:checkPinCodeForLogin");
482:             sg.bigo.core.eventbus.z.y().w(bundle, "video.like.action.REPORT_NETWORK_STATISTIC");
483:         }
484:         sg.bigo.live.login.b.G();
485:         if (i == 524) {
486:             m15599V0();
487:         }
...
670:                     pkp.w(p6m.z(exlVar.m40865y(), FlashCallVerifyComponent.this.m15591N0()), 1);
671:                 }
672:                 FlashCallVerifyComponent.this.m15599V0();
673:                 if (exlVar.m40865y() == 13 && Utils.L(rrp.w())) {
674:                     Bundle bundle = new Bundle();
675:                     bundle.putString("EXTRA", "PinCodeVerifyActivityV2:registerPhoneAndLoginWithPinCode");
676:                     sg.bigo.core.eventbus.z.y().w(bundle, "video.like.action.REPORT_NETWORK_STATISTIC");
677:                 }
678:             }
679:         });
680:         interfaceC6154u.mo15618Bj().w(y0(), new Function1<uw2, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.8
681: 
...
771:                 public static final /* synthetic */ int[] f17045z;
772: 
773:                 static {
774:                     int[] iArr = new int[LoginOperationType.values().length];
775:                     try {
776:                         iArr[LoginOperationType.OPERATION_VERIFY_LOGIN_PIN_CODE.ordinal()] = 1;
777:                     } catch (NoSuchFieldError unused) {
778:                     }
779:                     try {
780:                         iArr[LoginOperationType.OPERATION_FORGET_PW.ordinal()] = 2;
781:                     } catch (NoSuchFieldError unused2) {
782:                     }
...
793:                 return Unit.z;
794:             }
795: 
796:             public final void invoke(@NotNull tw2 tw2Var) {
797:                 Intrinsics.checkNotNullParameter(tw2Var, "it");
798:                 if (FlashCallVerifyComponent.this.m15592O0().getOpType() != LoginOperationType.OPERATION_VERIFY_LOGIN_PIN_CODE && FlashCallVerifyComponent.this.m15592O0().getOpType() != LoginOperationType.OPERATION_FORGET_PW) {
799:                     hrp.x("FlashCallVerifyComponent", "doCheckPinCodeAndSetPwd error unknown OpType:" + FlashCallVerifyComponent.this.m15592O0().getOpType());
800:                     FlashCallVerifyComponent.this.m15591N0().finish();
801:                     return;
802:                 }
803:                 sg.bigo.live.login.b.E("7", (PinCodeType) null);
804:                 int i = z.f17045z[FlashCallVerifyComponent.this.m15592O0().getOpType().ordinal()];
805:                 int i2 = i != 1 ? i != 2 ? 1 : 14 : 7;
...
833:                 public final void onCompleted() {
834:                 }
835: 
836:                 public final void onError(@NotNull Throwable th) {
837:                     Intrinsics.checkNotNullParameter(th, "e");
838:                     tjf.x("FlashCallVerifyComponent", "checkPinCode onOpFailed onError");
839:                     this.f17047z.m15596S0(this.f17046y);
840:                 }
841: 
842:                 public final void onSubscribe(@NotNull yio yioVar) {
843:                     Intrinsics.checkNotNullParameter(yioVar, "d");
844:                 }

### `sg/bigo/flashcall/FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1.java`

...
6: import kotlin.coroutines.jvm.internal.ContinuationImpl;
7: import org.jetbrains.annotations.NotNull;
8: import org.jetbrains.annotations.Nullable;
9: import video.like.gn4;
10: 
11: @gn4(c = "sg.bigo.flashcall.FlashCallVerifyViewModelImpl", f = "FlashCallVerifyViewModel.kt", l = {606}, m = "checkPinCodeForLogin")
12: @Metadata
13: /* loaded from: /tmp/likee-dex/classes28.dex */
14: final class FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1 extends ContinuationImpl {
15:     Object L$0;
16:     Object L$1;
17:     Object L$2;
18:     short S$0;
19:     int label;
20:     /* synthetic */ Object result;
21:     final /* synthetic */ FlashCallVerifyViewModelImpl this$0;
22: 
23:     /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
24:     FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, Continuation<? super FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1> continuation) {
25:         super(continuation);
26:         this.this$0 = flashCallVerifyViewModelImpl;
27:     }
28: 
29:     @Nullable
30:     public final Object invokeSuspend(@NotNull Object obj) {

### `sg/bigo/flashcall/FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.java`

...
6: import kotlin.coroutines.jvm.internal.ContinuationImpl;
7: import org.jetbrains.annotations.NotNull;
8: import org.jetbrains.annotations.Nullable;
9: import video.like.gn4;
10: 
11: @gn4(c = "sg.bigo.flashcall.FlashCallVerifyViewModelImpl", f = "FlashCallVerifyViewModel.kt", l = {671}, m = "doCheckPinCodeAndSetPwd")
12: @Metadata
13: /* loaded from: /tmp/likee-dex/classes28.dex */
14: final class FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1 extends ContinuationImpl {
15:     Object L$0;
16:     Object L$1;
17:     Object L$2;
18:     short S$0;
19:     int label;
20:     /* synthetic */ Object result;
21:     final /* synthetic */ FlashCallVerifyViewModelImpl this$0;
22: 
23:     /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
24:     FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, Continuation<? super FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1> continuation) {
25:         super(continuation);
26:         this.this$0 = flashCallVerifyViewModelImpl;
27:     }
28: 
29:     @Nullable
30:     public final Object invokeSuspend(@NotNull Object obj) {

### `sg/bigo/flashcall/FlashCallVerifyViewModelImpl$doRegCheckPinCode$1.java`

...
6: import kotlin.coroutines.jvm.internal.ContinuationImpl;
7: import org.jetbrains.annotations.NotNull;
8: import org.jetbrains.annotations.Nullable;
9: import video.like.gn4;
10: 
11: @gn4(c = "sg.bigo.flashcall.FlashCallVerifyViewModelImpl", f = "FlashCallVerifyViewModel.kt", l = {475}, m = "doRegCheckPinCode")
12: @Metadata
13: /* loaded from: /tmp/likee-dex/classes28.dex */
14: final class FlashCallVerifyViewModelImpl$doRegCheckPinCode$1 extends ContinuationImpl {
15:     Object L$0;
16:     Object L$1;
17:     Object L$2;
18:     int label;
19:     /* synthetic */ Object result;
20:     final /* synthetic */ FlashCallVerifyViewModelImpl this$0;
21: 
22:     /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
23:     FlashCallVerifyViewModelImpl$doRegCheckPinCode$1(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, Continuation<? super FlashCallVerifyViewModelImpl$doRegCheckPinCode$1> continuation) {
24:         super(continuation);
25:         this.this$0 = flashCallVerifyViewModelImpl;
26:     }
27: 
28:     @Nullable
29:     public final Object invokeSuspend(@NotNull Object obj) {

### `sg/bigo/flashcall/FlashCallVerifyViewModelImpl.java`

...
126:         public static final /* synthetic */ int[] f17072z;
127: 
128:         static {
129:             int[] iArr = new int[LoginOperationType.values().length];
130:             try {
131:                 iArr[LoginOperationType.OPERATION_VERIFY_PIN_CODE_ONLY.ordinal()] = 1;
132:             } catch (NoSuchFieldError unused) {
133:             }
134:             try {
135:                 iArr[LoginOperationType.OPERATION_FORGET_PW.ordinal()] = 2;
136:             } catch (NoSuchFieldError unused2) {
137:             }
138:             try {
139:                 iArr[LoginOperationType.OPERATION_LOGIN_PIN_CODE.ordinal()] = 3;
140:             } catch (NoSuchFieldError unused3) {
141:             }
142:             try {
143:                 iArr[LoginOperationType.OPERATION_VERIFY_LOGIN_PIN_CODE.ordinal()] = 4;
144:             } catch (NoSuchFieldError unused4) {
145:             }
146:             try {
147:                 iArr[LoginOperationType.OPERATION_VERIFY_SIGN_UP_PIN_CODE.ordinal()] = 5;
148:             } catch (NoSuchFieldError unused5) {
149:             }
150:             f17072z = iArr;
151:         }
152:     }
153: 
...
221:             number = "";
222:         }
223:         enfVarY.o("call_log_number", number);
224:         PhoneVerifyParams phoneVerifyParams = flashCallVerifyViewModelImpl.f17071y;
225:         enfVarY.o("mobile_num", String.valueOf(phoneVerifyParams.getServerPhoneNum()));
226:         enfVarY.o("code_verification_src", String.valueOf(phoneVerifyParams.getOpType().toCodeVerificationSrc()));
227:         enfVarY.w(447);
228:         hrp.u("FlashCallVerifyViewModelImpl", "handleGotCalledNextStep endCallData:" + c6155z + ", callLog:" + phoneCallLogData);
229:         if (c6155z.m15672x() || phoneCallLogData != null) {
230:             InterfaceC6154u.z.m15661x("");
231:             InterfaceC6154u.z.m15660w(0L);
232:             if (c6155z.m15672x()) {
...
286:     /* renamed from: ik */
287:     /*
288:         Code decompiled incorrectly, please refer to instructions dump.
289:     */
290:     public final Object m15614ik(String str, short s2, PhoneCallLogData phoneCallLogData, ContinuationImpl continuationImpl) {
291:         FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1 flashCallVerifyViewModelImpl$checkPinCodeForLogin$1;
292:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl;
293:         if (continuationImpl instanceof FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1) {
294:             flashCallVerifyViewModelImpl$checkPinCodeForLogin$1 = (FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1) continuationImpl;
295:             int i = flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.label;
296:             if ((i & ViewTypeContract.ITEM_VIEW_TYPE_FOOTER) != 0) {
297:                 flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.label = i - ViewTypeContract.ITEM_VIEW_TYPE_FOOTER;
298:             } else {
299:                 flashCallVerifyViewModelImpl$checkPinCodeForLogin$1 = new FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1(this, continuationImpl);
300:             }
301:         }
302:         Object obj = flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.result;
303:         CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
304:         int i2 = flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.label;
305:         if (i2 == 0) {
306:             kotlin.u.y(obj);
307:             hrp.u("FlashCallVerifyViewModelImpl", "checkPinCodeForLogin pin:" + str);
308:             x.z zVar = m.x.common.utils.network.x.z;
309:             flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.L$0 = this;
310:             flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.L$1 = str;
311:             flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.L$2 = phoneCallLogData;
312:             flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.S$0 = s2;
313:             flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.label = 1;
314:             zVar.getClass();
315:             if (x.z.y(flashCallVerifyViewModelImpl$checkPinCodeForLogin$1) == coroutineSingletons) {
316:                 return coroutineSingletons;
317:             }
318:             flashCallVerifyViewModelImpl = this;
319:         } else {
320:             if (i2 != 1) {
321:                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
322:             }
323:             s2 = flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.S$0;
324:             phoneCallLogData = (PhoneCallLogData) flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.L$2;
325:             str = (String) flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.L$1;
326:             flashCallVerifyViewModelImpl = (FlashCallVerifyViewModelImpl) flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.L$0;
327:             kotlin.u.y(obj);
328:         }
329:         long serverPhoneNum = flashCallVerifyViewModelImpl.f17071y.getServerPhoneNum();
330:         byte[] bytes = str.getBytes(Charsets.UTF_8);
331:         Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
332:         s23.w(serverPhoneNum, bytes, s2, PinCodeType.FLASH_CALL.getValue(), phoneCallLogData != null ? phoneCallLogData.getCallLogType() : PhoneCallLogData.CallLogType.UNKNOWN.getValue(), phoneCallLogData != null ? (int) phoneCallLogData.getDuration() : 0, true, new C6147a(flashCallVerifyViewModelImpl, str, phoneCallLogData));
...
338:     /* renamed from: jk */
339:     /*
340:         Code decompiled incorrectly, please refer to instructions dump.
341:     */
342:     public final Object m15615jk(String str, short s2, PhoneCallLogData phoneCallLogData, ContinuationImpl continuationImpl) {
343:         FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1 flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1;
344:         short s3;
345:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl;
346:         PhoneCallLogData phoneCallLogData2;
347:         String str2 = str;
348:         if (continuationImpl instanceof FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1) {
349:             flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1 = (FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1) continuationImpl;
350:             int i = flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.label;
351:             if ((i & ViewTypeContract.ITEM_VIEW_TYPE_FOOTER) != 0) {
352:                 flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.label = i - ViewTypeContract.ITEM_VIEW_TYPE_FOOTER;
353:             } else {
354:                 flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1 = new FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1(this, continuationImpl);
355:             }
356:         }
357:         Object obj = flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.result;
358:         CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
359:         int i2 = flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.label;
360:         if (i2 == 0) {
361:             kotlin.u.y(obj);
362:             hrp.u("FlashCallVerifyViewModelImpl", "doCheckPinCodeAndSetPwd pin:" + str2);
363:             x.z zVar = m.x.common.utils.network.x.z;
364:             flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.L$0 = this;
365:             flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.L$1 = str2;
366:             flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.L$2 = phoneCallLogData;
367:             s3 = s2;
368:             flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.S$0 = s3;
369:             flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.label = 1;
370:             zVar.getClass();
371:             if (x.z.y(flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1) == coroutineSingletons) {
372:                 return coroutineSingletons;
373:             }
374:             flashCallVerifyViewModelImpl = this;
375:             phoneCallLogData2 = phoneCallLogData;
376:         } else {
377:             if (i2 != 1) {
378:                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
379:             }
380:             short s4 = flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.S$0;
381:             phoneCallLogData2 = (PhoneCallLogData) flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.L$2;
382:             String str3 = (String) flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.L$1;
383:             flashCallVerifyViewModelImpl = (FlashCallVerifyViewModelImpl) flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.L$0;
384:             kotlin.u.y(obj);
385:             s3 = s4;
386:             str2 = str3;
387:         }
388:         byte bZ = i9k.z(flashCallVerifyViewModelImpl.f17071y.getReportType());
389:         boolean z = bZ == 3;
...
484:                 }
485:                 if (phoneVerifyParams.getReportType() != -1) {
486:                     reportType = phoneVerifyParams.getReportType();
487:                 }
488:                 byte b = reportType;
489:                 hrp.u("FlashCallVerifyViewModelImpl", "getFlashCallNumber LbsLet.getPinCode");
490:                 ktd.v(b, PinCodeType.FLASH_CALL.getValue(), phoneVerifyParams.getServerPhoneNum(), new C6151e(this, jCurrentTimeMillis), false, false);
491:                 return;
492:             } catch (YYServiceUnboundException unused) {
493:                 return;
494:             }
495:         }
...
499:             HashMap<String, String> mapM15691x = aVar.m15691x();
500:             PhoneCallLogData phoneCallLogDataM15692y = aVar.m15692y();
501:             hrp.u("FlashCallVerifyViewModelImpl", "performRegWithPinReq");
502:             long j = userRegisterInfoM15690w.phoneNo;
503:             String str = userRegisterInfoM15690w.pinCode;
504:             Intrinsics.checkNotNullExpressionValue(str, "pinCode");
505:             byte[] bytes = str.getBytes(Charsets.UTF_8);
506:             Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
507:             s23.e(j, bytes, userRegisterInfoM15690w.forceRegister == 1, mapM15691x, userRegisterInfoM15690w.inviteCode, PinCodeType.FLASH_CALL.getValue(), phoneCallLogDataM15692y != null ? phoneCallLogDataM15692y.getCallLogType() : PhoneCallLogData.CallLogType.UNKNOWN.getValue(), phoneCallLogDataM15692y != null ? (int) phoneCallLogDataM15692y.getDuration() : 0, new C6153g(userRegisterInfoM15690w, this, phoneCallLogDataM15692y));
508:             return;
509:         }
510:         if (lhVar instanceof AbstractC6161z.u) {
...
576:     /* renamed from: kk */
577:     /*
578:         Code decompiled incorrectly, please refer to instructions dump.
579:     */
580:     public final Object m15627kk(@NotNull String str, @Nullable PhoneCallLogData phoneCallLogData, @NotNull ContinuationImpl continuationImpl) {
581:         FlashCallVerifyViewModelImpl$doRegCheckPinCode$1 flashCallVerifyViewModelImpl$doRegCheckPinCode$1;
582:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl;
583:         String str2;
584:         PhoneCallLogData phoneCallLogData2;
585:         if (continuationImpl instanceof FlashCallVerifyViewModelImpl$doRegCheckPinCode$1) {
586:             flashCallVerifyViewModelImpl$doRegCheckPinCode$1 = (FlashCallVerifyViewModelImpl$doRegCheckPinCode$1) continuationImpl;
587:             int i = flashCallVerifyViewModelImpl$doRegCheckPinCode$1.label;
588:             if ((i & ViewTypeContract.ITEM_VIEW_TYPE_FOOTER) != 0) {
589:                 flashCallVerifyViewModelImpl$doRegCheckPinCode$1.label = i - ViewTypeContract.ITEM_VIEW_TYPE_FOOTER;
590:             } else {
591:                 flashCallVerifyViewModelImpl$doRegCheckPinCode$1 = new FlashCallVerifyViewModelImpl$doRegCheckPinCode$1(this, continuationImpl);
592:             }
593:         }
594:         Object obj = flashCallVerifyViewModelImpl$doRegCheckPinCode$1.result;
595:         CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
596:         int i2 = flashCallVerifyViewModelImpl$doRegCheckPinCode$1.label;
597:         if (i2 == 0) {
598:             kotlin.u.y(obj);
599:             hrp.u("FlashCallVerifyViewModelImpl", "doRegCheckPinCode pinCodeStr:" + str);
600:             x.z zVar = m.x.common.utils.network.x.z;
601:             flashCallVerifyViewModelImpl$doRegCheckPinCode$1.L$0 = this;
602:             flashCallVerifyViewModelImpl$doRegCheckPinCode$1.L$1 = str;
603:             flashCallVerifyViewModelImpl$doRegCheckPinCode$1.L$2 = phoneCallLogData;
604:             flashCallVerifyViewModelImpl$doRegCheckPinCode$1.label = 1;
605:             zVar.getClass();
606:             if (x.z.y(flashCallVerifyViewModelImpl$doRegCheckPinCode$1) == coroutineSingletons) {
607:                 return coroutineSingletons;
608:             }
609:             flashCallVerifyViewModelImpl = this;
610:             str2 = str;
611:             phoneCallLogData2 = phoneCallLogData;
612:         } else {
613:             if (i2 != 1) {
614:                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
615:             }
616:             phoneCallLogData2 = (PhoneCallLogData) flashCallVerifyViewModelImpl$doRegCheckPinCode$1.L$2;
617:             String str3 = (String) flashCallVerifyViewModelImpl$doRegCheckPinCode$1.L$1;
618:             flashCallVerifyViewModelImpl = (FlashCallVerifyViewModelImpl) flashCallVerifyViewModelImpl$doRegCheckPinCode$1.L$0;
619:             kotlin.u.y(obj);
620:             str2 = str3;
621:         }
622:         try {
623:             PhoneVerifyParams phoneVerifyParams = flashCallVerifyViewModelImpl.f17071y;
624:             ktd.y(MakeCommonException.ERROR_CODE_OTHER, phoneVerifyParams.getServerPhoneNum(), 0, phoneVerifyParams.getReportType() == -1 ? (byte) 1 : phoneVerifyParams.getReportType(), PinCodeType.FLASH_CALL.getValue(), str2, phoneCallLogData2 != null ? phoneCallLogData2.getCallLogType() : PhoneCallLogData.CallLogType.UNKNOWN.getValue(), phoneCallLogData2 != null ? (int) phoneCallLogData2.getDuration() : 0, new C6150d(flashCallVerifyViewModelImpl, str2, phoneCallLogData2));
625:         } catch (YYServiceUnboundException unused) {
626:         }
627:         return Unit.z;
628:     }
629: 
630:     @NotNull

### `sg/bigo/like/agesignals/C6167y.java`

...
39:         hrp.x("AgeSignalsManager", "checkAgeSignals failed, use debug:" + this.f17127z.getFirst() + ", " + exc);
40:         String message = exc.getMessage();
41:         if (message == null || (listB0 = StringsKt.b0(message, new String[]{":"}, 0, 6)) == null || (str = (String) CollectionsKt.Q(listB0)) == null || (string = StringsKt.u0(str).toString()) == null) {
42:             string = "";
43:         }
44:         Intrinsics.checkNotNullParameter(string, Performance.TOOL_PERFORMANCE_CODE);
45:         LikeBaseReporter likeBaseReporter = LikeBaseReporter.getInstance(3, C14533tx.class);
46:         Intrinsics.checkNotNullExpressionValue(likeBaseReporter, "getInstance(...)");
47:         likeBaseReporter.with("failed_code", string);
48:         likeBaseReporter.report();
49:         Result.z zVar = Result.Companion;
50:         this.f17126y.resumeWith(Result.constructor-impl(Boolean.FALSE));

### `sg/bigo/like/aimagic/album/viewmodel/thunk/C6200y.java`

...
174:             Collection collection2 = (List) aIMagicAlbumApplyMediaThunk$checkUploadedImage$1.L$0;
175:             u.y(objM15887z);
176:             collection = collection2;
177:         }
178:         wb2.y yVar = (wb2) objM15887z;
179:         if ((yVar instanceof wb2.y) && ((AICheckImage.CheckImageResponse) yVar.z()).getResCode() == 0) {
180:             return Boolean.TRUE;
181:         }
182:         tjf.x("AIMagicAlbum", "checkImage failed " + yVar + ", images:" + collection);
183:         return Boolean.FALSE;
184:     }
185: 

### `sg/bigo/like/produce/aitext/component/template/bean/LocalCoverTitleInfo.java`

...
68:         this.version = i9;
69:         this.otherVal = map;
70:     }
71: 
72:     public /* synthetic */ LocalCoverTitleInfo(int i, String str, String str2, String str3, int i2, int i3, String str4, int i4, int i5, int i6, int i7, String str5, String str6, int i8, int i9, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
73:         this((i10 & 1) != 0 ? 0 : i, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? 0 : i2, (i10 & 32) != 0 ? 0 : i3, (i10 & 64) != 0 ? null : str4, (i10 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? 0 : i4, (i10 & 256) != 0 ? 0 : i5, (i10 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? 0 : i6, (i10 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? 0 : i7, (i10 & 2048) != 0 ? null : str5, (i10 & CodedOutputStream.DEFAULT_BUFF
74:     }
75: 
76:     public final int component1() {
77:         return this.coverTitleId;
78:     }
79: 

### `sg/bigo/like/produce/data/source/remote/UnifiedEffectRemoteDataSource.java`

...
153:         dr6Var.m40156d(1);
154:         int i3 = gn0.u;
155:         int i4 = hbs.d;
156:         dr6Var.m40157u(fvj.a());
157:         String strZ = v4d.z(v4d.w());
158:         Intrinsics.checkNotNullExpressionValue(strZ, "getServerLanguageCode(...)");
159:         dr6Var.m40154b(strZ);
160:         String strO = Utils.o(gn0.w(), false);
161:         Intrinsics.checkNotNullExpressionValue(strO, "getLocationCountryCode(...)");
162:         dr6Var.m40153a(strO);
163:         dr6Var.m40155c(r.a(new Pair[]{new Pair("tag", xtk.h)}));
164:         return dr6Var;
165:     }
166: 
167:     /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */

### `sg/bigo/like/produce/slice/control/ControlViewComp.java`

...
580:             @Override // android.content.DialogInterface.OnDismissListener
581:             public final void onDismiss(DialogInterface dialogInterface) {
582:                 z zVar = zVarX0;
583:                 Intrinsics.checkNotNullParameter(zVar, "$manager");
584:                 ControlViewComp.C6733y c6733y2 = c6733y;
585:                 Intrinsics.checkNotNullParameter(c6733y2, "$onTranscodeListener");
586:                 zVar.d3(c6733y2);
587:             }
588:         });
589:         transcodeProgressDialog.show();
590:         return true;
591:     }

### `sg/bigo/like/produce/slice/timeline/data/TimelineData.java`

...
121:         this.thumbLayoutBound = rectF4;
122:         this.bitmapDrawBound = rect2;
123:     }
124: 
125:     public /* synthetic */ TimelineData(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, long j3, long j4, long j5, float f, RectF rectF, RectF rectF2, RectF rectF3, Rect rect, TransitionData transitionData, TransitionData transitionData2, boolean z, int i7, boolean z2, String str, int i8, DefaultConstructorMarker defaultConstructorMarker) {
126:         this(i, i2, i3, i4, (i8 & 16) != 0 ? 0 : i5, (i8 & 32) != 0 ? 0 : i6, (i8 & 64) != 0 ? 0L : j, (i8 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? 0L : j2, (i8 & 256) != 0 ? 0L : j3, (i8 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? 0L : j4, (i8 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? 0L : j5, (i8 & 2048) != 0 ? 0.5f : f, (i8 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? new RectF() : rectF, (i8 & 8192) != 0 ? new RectF() : rectF2, (i8 & 16384) != 0 ? new RectF() :
127:     }
128: 
129:     /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
130:     public TimelineData(@NotNull Parcel parcel) {
131:         this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readFloat(), null, null, null, null, null, null, parcel.readByte() == 1, parcel.readInt(), parcel.readByte() == 1, parcel.readString(), 258048, null);
132:         Intrinsics.checkNotNullParameter(parcel, "parcel");

### `sg/bigo/likee/moment/struct/PostInfoStruct.java`

...
505:         this.contentType = s3;
506:         this.videoStruct = videoStruct;
507:     }
508: 
509:     public /* synthetic */ PostInfoStruct(int i, short s2, long j, long j2, int i2, int i3, List list, String str, String str2, String str3, String str4, int i4, int i5, List list2, int i6, String str5, String str6, int i7, int i8, int i9, int i10, String str7, BaseMomentTopicInfo baseMomentTopicInfo, int i11, List list3, VideoDetailDataSource.DetailData detailData, long j3, LiveStruct liveStruct, short s3, VideoStruct videoStruct, int i12, DefaultConstructorMarker defaultConstructorMarker) {
510:         this((i12 & 1) != 0 ? 0 : i, (i12 & 2) != 0 ? (short) 0 : s2, (i12 & 4) != 0 ? 0L : j, (i12 & 8) != 0 ? 0L : j2, (i12 & 16) != 0 ? 0 : i2, (i12 & 32) != 0 ? 0 : i3, (i12 & 64) != 0 ? new ArrayList() : list, (i12 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? null : str, (i12 & 256) != 0 ? null : str2, (i12 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? null : str3, (i12 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? null : str4, (i12 & 2048) != 0 ? 0 : i4, (i12 & CodedOutpu
511:     }
512: 
513:     public final int component1() {
514:         return this.privacyLevel;
515:     }
516: 

### `sg/bigo/live/model/component/card/model/UserCardViewModel$fetchUserInfos$1.java`

...
152:         String string2;
153:         ueh<pfq> uehVarM19789nk = userCardViewModel.m19789nk();
154:         long jLongValue = uid.longValue();
155:         String str = userInfoStruct != null ? userInfoStruct.gender : null;
156:         String str2 = Intrinsics.areEqual(str, "1") ? "F" : Intrinsics.areEqual(str, MakeCommonException.ERROR_CODE_OTHER) ? "M" : "N";
157:         int iA = userInfoStruct != null ? fkq.a(userInfoStruct.interestAge, userInfoStruct.birthday) : -1;
158:         String str3 = (userInfoStruct == null || (string2 = Integer.valueOf(userInfoStruct.wealthLevel).toString()) == null) ? "" : string2;
159:         AbstractC9645x.z zVar = abstractC9645x instanceof AbstractC9645x.z ? (AbstractC9645x.z) abstractC9645x : null;
160:         String str4 = (zVar == null || (string = Integer.valueOf(zVar.m27180w()).toString()) == null) ? "" : string;
161:         int i = 0;
162:         if (jsiVar == null) {
163:             iU = 0;

### `sg/bigo/live/model/component/chat/holder/EnterCardMsgHolder.java`

...
228:                     i = Integer.parseInt(str);
229:                 }
230:             } catch (Exception unused) {
231:             }
232:         }
233:         Object obj2 = oafVar.r0.get("birthday");
234:         return fkq.a(i, obj2 instanceof String ? (String) obj2 : null);
235:     }
236: 
237:     @Override // video.like.eea
238:     /* renamed from: B */
239:     public final void mo20070B(@Nullable oaf oafVar, @Nullable j5i j5iVar, int i) throws NumberFormatException {

### `sg/bigo/live/model/component/gift/GiftSendManager.java`

...
227:         }
228: 
229:         @Override // video.like.q91.InterfaceC14196x
230:         /* renamed from: N1 */
231:         public final void mo20252N1() {
232:             hrp.u("GiftSendManager", "send parcel fail resCode:13");
233:             pkp.z(2131887440, 0);
234:         }
235:     }
236: 
237:     /* renamed from: sg.bigo.live.model.component.gift.GiftSendManager$u */
238:     public static final class C7182u extends t0b.z {
...
255:             }
256:             GiftSendManager.m20229B9(this.f20752z, this.f20751y, new a89(i, i2, str, map));
257:         }
258: 
259:         public final void onFail(int i) throws RemoteException {
260:             hrp.u("GiftSendManager", "send gift fail resCode:" + i);
261:             GiftSendManager.m20229B9(this.f20752z, this.f20751y, new a89(i, 0, null, null));
262:         }
263:     }
264: 
265:     /* renamed from: sg.bigo.live.model.component.gift.GiftSendManager$v */
266:     public static final class C7183v implements C10386z.w {
...
277:         }
278: 
279:         @Override // sg.bigo.live.model.live.theme.vote.C10386z.w
280:         public final void onFail(int i, @Nullable String str) {
281:             GiftSendManager.m20229B9(this.f20754z, this.f20753y, new a89(i, 0, str, null));
282:             hrp.u("GiftSendManager", "send gift and vote fail resCode:" + i);
283:         }
284: 
285:         @Override // sg.bigo.live.model.live.theme.vote.C10386z.w
286:         public final void onSuccess() {
287:             GiftSendManager.m20229B9(this.f20754z, this.f20753y, new a89(VEResult.TER_MEDIA_CODEC_DEC_ENDLESS_LOOPER, 0, null, null));
288:             hrp.u("GiftSendManager", "send gift and vote success");
289:         }
290:     }
291: 
292:     /* renamed from: sg.bigo.live.model.component.gift.GiftSendManager$w */
293:     public static final class C7184w extends pua.z {
...
702:                         pkp.z(2131889238, 0);
703:                         break;
704:                     }
705:                 case 501:
706:                 case 505:
707:                     tjf.x("GiftSendManager", "giveGift fail resCode=" + a89Var.m37773z() + "; information=" + a89Var.m37772y());
708:                     pkp.z(2131887891, 0);
709:                     break;
710:                 case 502:
711:                     pkp.z(2131887892, 0);
712:                     GiftUtils.m29114j(((eaa) ((AbstractComponent) giftSendManager).v).getActivity(), new yp3(giftSendManager));
713:                     break;
...
805:                         C8992d.m25077x((eaa) ahbVar, zAreEqual);
806:                         break;
807:                     }
808:                     break;
809:                 case 504:
810:                     tjf.x("GiftSendManager", "send fail resCode=" + a89Var.m37773z() + "; information=" + a89Var.m37772y());
811:                     if (giftSendParams.getGift().moneyType != 1) {
812:                         pkp.w(c8m.d(2131887895), 0);
813:                         break;
814:                     } else {
815:                         kotlinx.coroutines.a.x(noa.m46865x(giftSendManager.f20733c), (CoroutineContext) null, (CoroutineStart) null, new GiftSendManager$showTipsOfFrozen$1(giftSendManager, null), 3);
816:                         break;
817:                     }
818:                 case 506:
819:                     o24.y(a89Var.m37773z(), "send fail resCode=", "; information=discount gift verify fail", "GiftSendManager");
820:                     qh3 component = ((eaa) ((AbstractComponent) giftSendManager).v).getComponent();
821:                     hha hhaVar2 = component != null ? (hha) component.z(hha.class) : null;
822:                     if (hhaVar2 != null) {
823:                         hhaVar2.mo23710i2();
824:                     }
825:                     pkp.z(2131887891, 0);
...
830:                 case 508:
831:                     pkp.z(2131887893, 0);
832:                     GiftUtils.m29114j(((eaa) ((AbstractComponent) giftSendManager).v).getActivity(), new zp3(giftSendManager));
833:                     break;
834:                 case 509:
835:                     o24.y(a89Var.m37773z(), "send fail resCode=", "; information=test user cannot send gift to normal user", "GiftSendManager");
836:                     pkp.w("测试白名单送礼限制", 0);
837:                     break;
838:                 case 510:
839:                     tjf.x("GiftSendManager", "send fail resCode=" + a89Var.m37773z() + "; information= " + new Function0<String>() { // from class: sg.bigo.live.model.component.gift.GiftSendManager$handleGiveGiftResult$1$9
840:                         {
841:                             super(0);
842:                         }
843: 
844:                         @Nullable
845:                         public final String invoke() {
...
847:                         }
848:                     });
849:                     pkp.z(2131890444, 0);
850:                     break;
851:                 case 511:
852:                     tjf.x("GiftSendManager", "send fail resCode=" + a89Var.m37773z() + "; info= " + new Function0<String>() { // from class: sg.bigo.live.model.component.gift.GiftSendManager$handleGiveGiftResult$1$10
853:                         {
854:                             super(0);
855:                         }
856: 
857:                         @NotNull
858:                         public final String invoke() {
...
861:                         }
862:                     });
863:                     pkp.z(2131887891, 0);
864:                     break;
865:                 default:
866:                     tjf.x("GiftSendManager", "giveGift fail resCode=" + a89Var.m37773z() + "; information=" + a89Var.m37772y());
867:                     pkp.z(2131887891, 0);
868:                     break;
869:             }
870:         } else {
871:             new SVIPFailedDialog().show(((eaa) ((AbstractComponent) giftSendManager).v).getActivity());
872:         }
...
882:             y79.m54247y(giftSendParams, a89Var);
883:         }
884:         int iM37770w = a89Var.m37770w();
885:         int iM37773z2 = a89Var.m37773z();
886:         VGiftInfoBean gift3 = giftSendParams.getGift();
887:         StringBuilder sbM53283y = wq4.m53283y("send gift res seqId: ", iM37770w, "resCode:", iM37773z2, ", gift =");
888:         sbM53283y.append(gift3);
889:         hrp.u("GiftSendManager", sbM53283y.toString());
890:     }
891: 
892:     /* renamed from: G9 */
893:     private static void m20234G9(int i, String str, UserVitemInfo userVitemInfo) {
...
1002:         tcfVar.with("entrance", Integer.valueOf(uye.f57898y));
1003:         tcfVar.with("tab_pos", Integer.valueOf(uye.f57894u));
1004:         tcfVar.with("current_list", Integer.valueOf(uye.m52055w()));
1005:         tcfVar.with("current_pos", Integer.valueOf(uye.f57889a));
1006:         tcfVar.with("live_type", Integer.valueOf(uye.f57891c));
1007:         tcfVar.with("is_all", (giftSendParams != null ? giftSendParams.getGiftSource() : null) == GiftSource.GiftPanelWholeMic ? "1" : MakeCommonException.ERROR_CODE_OTHER);
1008:         if (t9b.c().isThemeLive()) {
1009:             tcfVar.with("getgift_UID", Integer.valueOf(i4));
1010:         }
1011:         if (num != null && num.intValue() != -1) {
1012:             tcfVar.with("is_second_tab", "1");
1013:             tcfVar.with("gift_parent_tab_id", num);

### `sg/bigo/live/model/component/gift/GiftSendParams.java`

...
117:         this.otherMap = map;
118:         this.localOtherMap = map2;
119:     }
120: 
121:     public /* synthetic */ GiftSendParams(VGiftInfoBean vGiftInfoBean, int i, int i2, GiftSource giftSource, int i3, String str, String str2, GiftTab giftTab, Integer num, int i4, int i5, boolean z, boolean z2, ISendGiftCallback iSendGiftCallback, GiftSendParamsRoomInfo giftSendParamsRoomInfo, GiftSendParamsRoomStats giftSendParamsRoomStats, GiftType giftType, Map map, Map map2, int i6, DefaultConstructorMarker defaultConstructorMarker) {
122:         this(vGiftInfoBean, i, i2, giftSource, i3, str, str2, (i6 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? null : giftTab, (i6 & 256) != 0 ? null : num, (i6 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? vGiftInfoBean.price : i4, (i6 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? 0 : i5, (i6 & 2048) != 0 ? false : z, (i6 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? false : z2, (i6 & 8192) != 0 ? null : iSendGiftCallback, (i6 & 16384) != 0 ? new GiftSendParamsRoomInfo(0, 0,
123:     }
124: 
125:     @NotNull
126:     public final VGiftInfoBean component1() {
127:         return this.gift;
128:     }
...
345:         GiftTab giftTab = this.giftTab;
346:         int iHashCode4 = (iHashCode3 + (giftTab == null ? 0 : giftTab.hashCode())) * 31;
347:         Integer num = this.giftParentTabId;
348:         int iHashCode5 = (((((((((iHashCode4 + (num == null ? 0 : num.hashCode())) * 31) + this.giftPrice) * 31) + this.giftSceneType) * 31) + (this.comboLogic ? 1231 : 1237)) * 31) + (this.comboViewCustomLoc ? 1231 : 1237)) * 31;
349:         ISendGiftCallback iSendGiftCallback = this.callback;
350:         return this.localOtherMap.hashCode() + ((this.otherMap.hashCode() + ((this.giftSendType.hashCode() + ((this.giftSendRoomStat.hashCode() + ((this.giftSendRoomInfo.hashCode() + ((iHashCode5 + (iSendGiftCallback != null ? iSendGiftCallback.hashCode() : 0)) * 31)) * 31)) * 31)) * 31)) * 31);
351:     }
352: 
353:     public final boolean isCheckRedPayMode() {
354:         int i = this.gift.moneyType;
355:         if (i == 16 || i == 17 || Intrinsics.areEqual(this.localOtherMap.get(LOCAL_KEY_TARGET_VM_TYPE), "2")) {
356:             return true;

### `sg/bigo/live/model/component/gift/bean/BeanGiftABConfig.java`

...
267:     public final GuideSend getGuideSend() {
268:         return this.guideSend;
269:     }
270: 
271:     public int hashCode() {
272:         return this.guideSend.hashCode() + (this.guideFeature.hashCode() * 31);
273:     }
274: 
275:     @NotNull
276:     public String toString() {
277:         return "BeanGiftABConfig(guideFeature=" + this.guideFeature + ", guideSend=" + this.guideSend + ")";
278:     }

### `sg/bigo/live/model/component/gift/gifthotspot/C7257z.java`

...
230:         Object objZ = liveGiftHotSpotRepo$fetchHotSpot$1.result;
231:         CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
232:         int i2 = liveGiftHotSpotRepo$fetchHotSpot$1.label;
233:         if (i2 == 0) {
234:             u.y(objZ);
235:             HeadlineGiftOuterClass.GetHotPageListReq.z zVarNewBuilder = HeadlineGiftOuterClass.GetHotPageListReq.newBuilder();
236:             zVarNewBuilder.x(s1l.v().u());
237:             zVarNewBuilder.z();
238:             zVarNewBuilder.y(t9b.c().newOwnerUid().longValue());
239:             final HeadlineGiftOuterClass.GetHotPageListReq getHotPageListReqBuild = zVarNewBuilder.build();
240:             Intrinsics.checkNotNullExpressionValue(s1l.v(), "getInstance(...)");
241:             Intrinsics.checkNotNull(getHotPageListReqBuild);
242:             final String str = "welog.headline_gift/HeadlineGift/RpcGetHotPageList";
243:             liveGiftHotSpotRepo$fetchHotSpot$1.L$0 = "welog.headline_gift/HeadlineGift/RpcGetHotPageList";
244:             liveGiftHotSpotRepo$fetchHotSpot$1.L$1 = getHotPageListReqBuild;
245:             liveGiftHotSpotRepo$fetchHotSpot$1.label = 1;
246:             final fmm fmmVar = new fmm(kotlin.coroutines.intrinsics.z.x(liveGiftHotSpotRepo$fetchHotSpot$1));
247:             if (vbs.L() != null) {
248:                 ProtocolTool.z.getClass();
249:                 ProtocalBufferSeqIdDetectorKt.y(getHotPageListReqBuild);
250:                 new Function0<Boolean>() { // from class: sg.bigo.live.model.component.gift.gifthotspot.LiveGiftHotSpotRepo$fetchHotSpot$$inlined$ensureSendProtoBufCoroutine$1
251:                     /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
252:                     {
253:                         super(0);
254:                     }
255: 
256:                     @NotNull
257:                     /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
258:                     public final Boolean m57861invoke() {
259:                         qtd qtdVarL = vbs.L();
260:                         final String str2 = str;
261:                         GeneratedMessageLite generatedMessageLite = getHotPageListReqBuild;
262:                         final Continuation continuation = fmmVar;
263:                         return Boolean.valueOf(qtdVarL.t(str2, generatedMessageLite, new PBRequestCallback<HeadlineGiftOuterClass.GetHotPageListRes>() { // from class: sg.bigo.live.model.component.gift.gifthotspot.LiveGiftHotSpotRepo$fetchHotSpot$$inlined$ensureSendProtoBufCoroutine$1.1
264:                             public void onError(int i3) {
265:                                 Continuation continuation2 = continuation;
266:                                 Result.z zVar = Result.Companion;
267:                                 continuation2.resumeWith(Result.constructor-impl(new wb2.z(new Exception(yh4.x(i3, "error code ")))));
268:                             }
269: 
270:                             public void onResponse(HeadlineGiftOuterClass.GetHotPageListRes getHotPageListRes) {
271:                                 ProtocolTool.z.getClass();
272:                                 Continuation continuation2 = continuation;
273:                                 Result.z zVar = Result.Companion;
274:                                 C0591l.m1463v(getHotPageListRes, continuation2);
275:                             }
276:                         }));
277:                     }
278:                 }.invoke();
279:             } else {
280:                 Result.z zVar = Result.Companion;
...
294:             u.y(objZ);
295:         }
296:         wb2.y yVar = (wb2) objZ;
297:         wb2.y yVar2 = yVar instanceof wb2.y ? yVar : null;
298:         if (yVar2 != null) {
299:             return (HeadlineGiftOuterClass.GetHotPageListRes) yVar2.z();
300:         }
301:         return null;
302:     }
303: }

### `sg/bigo/live/model/component/gift/gifthotspot/LiveGiftHotSpotBanner.java`

...
382:         CompatBaseActivity compatBaseActivityV = gn0.v();
383:         CompatBaseActivity compatBaseActivity = compatBaseActivityV instanceof CompatBaseActivity ? compatBaseActivityV : null;
384:         if (compatBaseActivity == null) {
385:             return;
386:         }
387:         r.y(compatBaseActivity, (q.y) null).z(LiveGiftHotSpotViewModel.class).m20523ok(livePushGiftHotSpot.copy((4063231 & 1) != 0 ? livePushGiftHotSpot.fromUid : 0L, (4063231 & 2) != 0 ? livePushGiftHotSpot.fromAvatar : null, (4063231 & 4) != 0 ? livePushGiftHotSpot.fromNick : null, (4063231 & 8) != 0 ? livePushGiftHotSpot.toUid : 0L, (4063231 & 16) != 0 ? livePushGiftHotSpot.toAvatar : null, (4063231 & 32) != 0 ? livePushGiftHotSpot.toNick : null, (4063231 & 64) != 0 ? livePushGiftHotSpot.room
388:         m20482u(625, livePushGiftHotSpot);
389:     }
390: 
391:     /* renamed from: b */
392:     public final void m20488b() {
393:         ValueAnimator valueAnimator = this.f20947y;

### `sg/bigo/live/model/component/gift/gifthotspot/LiveGiftHotSpotComponent.java`

...
228:         return (LiveGiftHotSpotViewModel) this.f20959c.getValue();
229:     }
230: 
231:     /* JADX INFO: Access modifiers changed from: private */
232:     /* renamed from: G9 */
233:     public final void m20497G9(HeadlineGiftOuterClass.HotPageItem hotPageItem, HeadlineGiftOuterClass.HotPageItem hotPageItem2) {
234:         YYAvatar yYAvatar;
235:         ConstraintLayout constraintLayout;
236:         YYAvatar yYAvatar2;
237:         YYAvatar yYAvatar3;
238:         YYAvatar yYAvatar4;
239:         LiveGiftHotSpotBanner liveGiftHotSpotBannerA;
...
248:                 return;
249:             }
250:             liveGiftHotSpotBannerA.m20488b();
251:             return;
252:         }
253:         String fromAvatar = hotPageItem != null ? hotPageItem.getFromAvatar() : null;
254:         if (fromAvatar == null || fromAvatar.length() <= 0) {
255:             udd uddVar2 = this.f20961f;
256:             ConstraintLayout constraintLayout2 = uddVar2 != null ? uddVar2.v : null;
257:             if (constraintLayout2 != null) {
258:                 constraintLayout2.setVisibility(0);
259:             }
...
280:             udd uddVar7 = this.f20961f;
281:             if (uddVar7 != null && (yYAvatar4 = uddVar7.x) != null) {
282:                 j34.z(fromAvatar, yYAvatar4);
283:             }
284:         }
285:         String fromAvatar2 = hotPageItem2 != null ? hotPageItem2.getFromAvatar() : null;
286:         if (fromAvatar2 == null || fromAvatar2.length() <= 0) {
287:             udd uddVar8 = this.f20961f;
288:             constraintLayout = uddVar8 != null ? uddVar8.w : null;
289:             if (constraintLayout != null) {
290:                 constraintLayout.setVisibility(8);
291:             }
...
366:                 }
367:             }
368:         }
369:         if (!this.f20964i) {
370:             this.f20964i = true;
371:             m20496F9().m20527sk().observe(this, new C7239y(new Function1<HeadlineGiftOuterClass.HotPageItem, Unit>() { // from class: sg.bigo.live.model.component.gift.gifthotspot.LiveGiftHotSpotComponent$initObserver$1
372:                 {
373:                     super(1);
374:                 }
375: 
376:                 public /* bridge */ /* synthetic */ Object invoke(Object obj) {
377:                     invoke((HeadlineGiftOuterClass.HotPageItem) obj);
378:                     return Unit.z;
379:                 }
380: 
381:                 public final void invoke(@Nullable HeadlineGiftOuterClass.HotPageItem hotPageItem) {
382:                     LiveGiftHotSpotComponent liveGiftHotSpotComponent = this.this$0;
383:                     liveGiftHotSpotComponent.m20497G9(hotPageItem, (HeadlineGiftOuterClass.HotPageItem) liveGiftHotSpotComponent.m20496F9().m20528tk().getValue());
384:                 }
385:             }));
386:             m20496F9().m20528tk().observe(this, new C7239y(new Function1<HeadlineGiftOuterClass.HotPageItem, Unit>() { // from class: sg.bigo.live.model.component.gift.gifthotspot.LiveGiftHotSpotComponent$initObserver$2
387:                 {
388:                     super(1);
389:                 }
390: 
391:                 public /* bridge */ /* synthetic */ Object invoke(Object obj) {
392:                     invoke((HeadlineGiftOuterClass.HotPageItem) obj);
393:                     return Unit.z;
394:                 }
395: 
396:                 public final void invoke(@Nullable HeadlineGiftOuterClass.HotPageItem hotPageItem) {
397:                     LiveGiftHotSpotComponent liveGiftHotSpotComponent = this.this$0;
398:                     liveGiftHotSpotComponent.m20497G9((HeadlineGiftOuterClass.HotPageItem) liveGiftHotSpotComponent.m20496F9().m20527sk().getValue(), hotPageItem);
399:                 }
400:             }));
401:             ((MultiGameViewModel) this.f20960d.getValue()).m26802sk().observe(this, new C7239y(new Function1<Boolean, Unit>() { // from class: sg.bigo.live.model.component.gift.gifthotspot.LiveGiftHotSpotComponent$initObserver$3
402:                 {
403:                     super(1);
404:                 }
...
409:                 }
410: 
411:                 public final void invoke(Boolean bool) {
412:                     if (LiveGiftHotSpotComponent.m20491A9(this.this$0)) {
413:                         LiveGiftHotSpotComponent liveGiftHotSpotComponent = this.this$0;
414:                         liveGiftHotSpotComponent.m20497G9((HeadlineGiftOuterClass.HotPageItem) liveGiftHotSpotComponent.m20496F9().m20527sk().getValue(), (HeadlineGiftOuterClass.HotPageItem) this.this$0.m20496F9().m20528tk().getValue());
415:                     }
416:                 }
417:             }));
418:             m20496F9().m20531xk().w(this, new Function1<LivePushGiftHotSpot, Unit>() { // from class: sg.bigo.live.model.component.gift.gifthotspot.LiveGiftHotSpotComponent$initObserver$4
419: 
420:                 @gn4(c = "sg.bigo.live.model.component.gift.gifthotspot.LiveGiftHotSpotComponent$initObserver$4$2", f = "LiveGiftHotSpotComponent.kt", l = {TECameraResult.Info.TEE_CAMERA_TAKE_PICTURE}, m = "invokeSuspend")
...
671:             if (layoutParams2 != null) {
672:                 layoutParams2.addRule(17, viewMo40514s1.getId());
673:                 layoutParams2.addRule(6, viewMo40514s1.getId());
674:                 layoutParams2.setMarginStart(zl5.x(5));
675:                 odp.u(new s90(2, this, layoutParams2));
676:                 m20497G9((HeadlineGiftOuterClass.HotPageItem) m20496F9().m20527sk().getValue(), (HeadlineGiftOuterClass.HotPageItem) m20496F9().m20528tk().getValue());
677:             }
678:         }
679:         m20496F9().m20524pk();
680:         m20496F9().m20522Bk();
681:     }
682: 

### `sg/bigo/live/model/component/gift/gifthotspot/LiveGiftHotSpotViewModel$fetchHotSpot$2.java`

...
42:     }
43: 
44:     /* JADX WARN: Multi-variable type inference failed */
45:     @Nullable
46:     public final Object invokeSuspend(@NotNull Object obj) {
47:         HeadlineGiftOuterClass.HotPageItem top1;
48:         List hotPageListList;
49:         CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
50:         int i = this.label;
51:         if (i == 0) {
52:             u.y(obj);
53:             C7257z c7257z = C7257z.f20995z;
54:             this.label = 1;
...
60:             if (i != 1) {
61:                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
62:             }
63:             u.y(obj);
64:         }
65:         HeadlineGiftOuterClass.GetHotPageListRes getHotPageListRes = (HeadlineGiftOuterClass.GetHotPageListRes) obj;
66:         HeadlineGiftOuterClass.HotPageItem hotPageItem = null;
67:         this.this$0.f20984x = getHotPageListRes != null ? getHotPageListRes.getRate() : null;
68:         if (getHotPageListRes == null || (top1 = getHotPageListRes.getTop1()) == null || top1.getCountDownS() <= 0) {
69:             top1 = null;
70:         }
71:         LiveGiftHotSpotViewModel liveGiftHotSpotViewModel = this.this$0;
72:         ueh uehVar = liveGiftHotSpotViewModel.f20983w;
73:         if (getHotPageListRes != null && (hotPageListList = getHotPageListRes.getHotPageListList()) != null) {
74:             for (Object obj2 : hotPageListList) {
75:                 HeadlineGiftOuterClass.HotPageItem hotPageItem2 = (HeadlineGiftOuterClass.HotPageItem) obj2;
76:                 if (top1 == null || hotPageItem2.getMsgId() != top1.getMsgId()) {
77:                     hotPageItem = obj2;
78:                     break;
79:                 }
80:             }
81:             hotPageItem = hotPageItem;
82:         }
83:         liveGiftHotSpotViewModel.emit(uehVar, hotPageItem);
84:         LiveGiftHotSpotViewModel liveGiftHotSpotViewModel2 = this.this$0;
85:         liveGiftHotSpotViewModel2.emit(liveGiftHotSpotViewModel2.f20981u, top1);
86:         this.this$0.m20506Dk();
87:         this.this$0.f20978n.clear();
88:         return Unit.z;
89:     }

### `sg/bigo/live/model/component/gift/gifthotspot/LiveGiftHotSpotViewModel$startCountDown$2.java`

...
56:                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
57:             }
58:             u.y(obj);
59:         }
60:         LiveGiftHotSpotViewModel liveGiftHotSpotViewModel = this.this$0;
61:         liveGiftHotSpotViewModel.m20505Ck((HeadlineGiftOuterClass.HotPageItem) liveGiftHotSpotViewModel.f20983w.getValue(), (HeadlineGiftOuterClass.HotPageItem) this.this$0.f20981u.getValue());
62:         LiveGiftHotSpotViewModel liveGiftHotSpotViewModel2 = this.this$0;
63:         liveGiftHotSpotViewModel2.emit(liveGiftHotSpotViewModel2.f20981u, null);
64:         this.this$0.m20519nk();
65:         return Unit.z;
66:     }
67: }

### `sg/bigo/live/model/component/gift/gifthotspot/LiveGiftHotSpotViewModel.java`

...
115:     @NotNull
116:     private final o9f f20980p;
117: 
118:     /* renamed from: u */
119:     @NotNull
120:     private final ueh<HeadlineGiftOuterClass.HotPageItem> f20981u;
121: 
122:     /* renamed from: v */
123:     @NotNull
124:     private final ueh f20982v;
125: 
126:     /* renamed from: w */
127:     @NotNull
128:     private final ueh<HeadlineGiftOuterClass.HotPageItem> f20983w;
129: 
130:     /* renamed from: x */
131:     @Nullable
132:     private HeadlineGiftOuterClass.HotNewsNotifyRate f20984x = HeadlineGiftOuterClass.HotNewsNotifyRate.newBuilder().build();
133: 
134:     @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenComparator$1\n+ 2 LiveGiftHotSpotViewModel.kt\nsg/bigo/live/model/component/gift/gifthotspot/LiveGiftHotSpotViewModel\n*L\n1#1,328:1\n91#2,18:329\n*E\n"})
...
219:     static {
220:         new C7246z(null);
221:     }
222: 
223:     public LiveGiftHotSpotViewModel() {
224:         ueh<HeadlineGiftOuterClass.HotPageItem> uehVar = new ueh<>();
225:         this.f20983w = uehVar;
226:         Intrinsics.checkNotNullParameter(uehVar, "<this>");
227:         this.f20982v = uehVar;
228:         ueh<HeadlineGiftOuterClass.HotPageItem> uehVar2 = new ueh<>();
229:         this.f20981u = uehVar2;
230:         Intrinsics.checkNotNullParameter(uehVar2, "<this>");
231:         this.f20967b = uehVar2;
232:         w<LivePushGiftHotSpot> wVar = new w<>();
233:         this.f20968c = wVar;
234:         Intrinsics.checkNotNullParameter(wVar, "<this>");
...
255:         iaf.z(o9fVar);
256:     }
257: 
258:     /* JADX INFO: Access modifiers changed from: private */
259:     /* renamed from: Ck */
260:     public final void m20505Ck(HeadlineGiftOuterClass.HotPageItem hotPageItem, HeadlineGiftOuterClass.HotPageItem hotPageItem2) {
261:         if (hotPageItem2 == null) {
262:             return;
263:         }
264:         if (hotPageItem == null || hotPageItem2.getMsgId() > hotPageItem.getMsgId()) {
265:             PriorityQueue<Parcelable> priorityQueue = this.f20978n;
266:             ArrayList arrayList = new ArrayList();
267:             Iterator<Parcelable> it = priorityQueue.iterator();
268:             while (it.hasNext()) {
269:                 Parcelable next = it.next();
270:                 if (next instanceof LivePushGiftHotSpot) {
...
274:             if (!arrayList.isEmpty()) {
275:                 Iterator it2 = arrayList.iterator();
276:                 while (it2.hasNext()) {
277:                     if (!((LivePushGiftHotSpot) it2.next()).isTop1HotSpot()) {
278:                         LivePushGiftHotSpot.Companion.getClass();
279:                         Intrinsics.checkNotNullParameter(hotPageItem2, "item");
280:                         long msgId = hotPageItem2.getMsgId();
281:                         long fromUid = hotPageItem2.getFromUid();
282:                         String fromAvatar = hotPageItem2.getFromAvatar();
283:                         String fromNick = hotPageItem2.getFromNick();
284:                         long toUid = hotPageItem2.getToUid();
285:                         String toNick = hotPageItem2.getToNick();
286:                         priorityQueue.add(new LivePushGiftHotSpot(fromUid, fromAvatar, fromNick, toUid, hotPageItem2.getToAvatar(), toNick, hotPageItem2.getRoomId(), hotPageItem2.getRoomOwnerUid(), hotPageItem2.getGiftId(), hotPageItem2.getGiftName(), hotPageItem2.getGiftIcon(), 0, 0, hotPageItem2.getLevel(), 0, hotPageItem2.getIsFromMystery() == 1, msgId, 0, hotPageItem2.getGiftOrderId(), hotPageItem2.getRoomType(), 1, 0, 153600, null));
287:                         return;
288:                     }
289:                 }
290:             }
291:             emit(this.f20983w, hotPageItem2);
292:         }
293:     }
294: 
295:     /* JADX INFO: Access modifiers changed from: private */
296:     /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
297:     /* renamed from: Dk */
...
302:         int top1Cd;
303:         JobSupport jobSupport = this.f20979o;
304:         if (jobSupport != null) {
305:             jobSupport.a((CancellationException) null);
306:         }
307:         ueh<HeadlineGiftOuterClass.HotPageItem> uehVar = this.f20981u;
308:         HeadlineGiftOuterClass.HotPageItem hotPageItem = (HeadlineGiftOuterClass.HotPageItem) uehVar.getValue();
309:         if (hotPageItem == null) {
310:             top1Cd = 0;
311:         } else {
312:             if (hotPageItem.getTop1Cd() <= 0) {
313:                 hotPageItem = null;
314:             }
315:             if (hotPageItem != null) {
316:                 top1Cd = hotPageItem.getTop1Cd();
317:             }
318:         }
319:         if (top1Cd > 0) {
320:             this.f20979o = a.x(getViewModelScope(), (CoroutineContext) null, (CoroutineStart) null, new LiveGiftHotSpotViewModel$startCountDown$2(top1Cd, this, null), 3);
321:         } else {
322:             emit(uehVar, (Object) null);
...
326:     /* renamed from: ik */
327:     public static final void m20514ik(LiveGiftHotSpotViewModel liveGiftHotSpotViewModel, LivePushGiftHotSpot livePushGiftHotSpot) {
328:         if (livePushGiftHotSpot != null) {
329:             liveGiftHotSpotViewModel.getClass();
330:             if (livePushGiftHotSpot.isTop1HotSpot()) {
331:                 HeadlineGiftOuterClass.HotPageItem hotPageItem = (HeadlineGiftOuterClass.HotPageItem) liveGiftHotSpotViewModel.f20983w.getValue();
332:                 ueh<HeadlineGiftOuterClass.HotPageItem> uehVar = liveGiftHotSpotViewModel.f20981u;
333:                 liveGiftHotSpotViewModel.m20505Ck(hotPageItem, (HeadlineGiftOuterClass.HotPageItem) uehVar.getValue());
334:                 liveGiftHotSpotViewModel.emit(uehVar, livePushGiftHotSpot.toHotPageItem());
335:                 liveGiftHotSpotViewModel.m20506Dk();
336:             }
337:             liveGiftHotSpotViewModel.f20978n.add(livePushGiftHotSpot);
338:             liveGiftHotSpotViewModel.emit(liveGiftHotSpotViewModel.f20974j, livePushGiftHotSpot);
339:         }
340:         liveGiftHotSpotViewModel.m20519nk();
...
372:                 return;
373:             }
374:             LivePushGiftHotSpot livePushGiftHotSpot = parcelablePoll instanceof LivePushGiftHotSpot ? (LivePushGiftHotSpot) parcelablePoll : null;
375:             if (livePushGiftHotSpot != null) {
376:                 if (!livePushGiftHotSpot.isTop1HotSpot()) {
377:                     emit(this.f20983w, livePushGiftHotSpot.toHotPageItem());
378:                 }
379:                 if (livePushGiftHotSpot.isHotSpotCanShowBanner()) {
380:                     if (livePushGiftHotSpot.getFromUid() != x.w()) {
381:                         String strMo47440v = C10764z.m29909A().f41041V6.mo47440v();
382:                         long jCurrentTimeMillis = System.currentTimeMillis();
383:                         try {

### `sg/bigo/live/model/component/gift/gifthotspot/LivePushGiftHotSpot.java`

...
159:         this.isTopOne = i8;
160:         this.topOneCountDownS = i9;
161:     }
162: 
163:     public /* synthetic */ LivePushGiftHotSpot(long j, String str, String str2, long j2, String str3, String str4, long j3, long j4, int i, String str5, String str6, int i2, int i3, int i4, int i5, boolean z, long j5, int i6, String str7, int i7, int i8, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
164:         this((i10 & 1) != 0 ? 0L : j, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? 0L : j2, (i10 & 16) != 0 ? "" : str3, (i10 & 32) != 0 ? "" : str4, (i10 & 64) != 0 ? 0L : j3, (i10 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? 0L : j4, (i10 & 256) != 0 ? 0 : i, (i10 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? "" : str5, (i10 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? "" : str6, (i10 & 2048) != 0 ? 0 : i2, (i10 & CodedOutputStream.DEFAULT_BUFFER_S
165:     }
166: 
167:     public final long component1() {
168:         return this.fromUid;
169:     }
170: 
...
421:     public final int isTopOne() {
422:         return this.isTopOne;
423:     }
424: 
425:     @NotNull
426:     public final HeadlineGiftOuterClass.HotPageItem toHotPageItem() {
427:         HeadlineGiftOuterClass.HotPageItem.z zVarNewBuilder = HeadlineGiftOuterClass.HotPageItem.newBuilder();
428:         zVarNewBuilder.d(this.msgId);
429:         zVarNewBuilder.x(this.fromUid);
430:         String str = this.fromAvatar;
431:         if (str == null) {
432:             str = "";
433:         }
...
461:         zVarNewBuilder.c(this.level);
462:         zVarNewBuilder.b(this.isFromMystery ? 1 : 0);
463:         zVarNewBuilder.a(this.giftOrderId);
464:         zVarNewBuilder.j(this.roomType);
465:         zVarNewBuilder.n(this.topOneCountDownS);
466:         HeadlineGiftOuterClass.HotPageItem hotPageItemBuild = zVarNewBuilder.build();
467:         Intrinsics.checkNotNullExpressionValue(hotPageItemBuild, "build(...)");
468:         return hotPageItemBuild;
469:     }
470: 
471:     @NotNull
472:     public String toString() {
473:         long j = this.fromUid;
474:         String str = this.fromAvatar;

### `sg/bigo/live/model/component/gift/gifthotspot/LivePushSendGiftRankChange.java`

...
117:         this.msgId = j5;
118:         this.msgId = System.nanoTime();
119:     }
120: 
121:     public /* synthetic */ LivePushSendGiftRankChange(long j, String str, String str2, int i, int i2, String str3, long j2, String str4, String str5, int i3, long j3, String str6, String str7, long j4, long j5, int i4, DefaultConstructorMarker defaultConstructorMarker) {
122:         this((i4 & 1) != 0 ? 0L : j, (i4 & 2) != 0 ? "" : str, (i4 & 4) != 0 ? "" : str2, (i4 & 8) != 0 ? 0 : i, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? "" : str3, (i4 & 64) != 0 ? 0L : j2, (i4 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? "" : str4, (i4 & 256) != 0 ? "" : str5, (i4 & UserVerificationMethods.USER_VERIFY_NONE) == 0 ? i3 : 0, (i4 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? 0L : j3, (i4 & 2048) != 0 ? "" : str6, (i4 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? ""
123:     }
124: 
125:     public final long component1() {
126:         return this.fromUid;
127:     }
128: 

### `sg/bigo/live/model/component/gift/giftpanel/content/MedalPushData.java`

...
96:         this.vmType = i4;
97:         this.vmValue = j5;
98:     }
99: 
100:     public /* synthetic */ MedalPushData(int i, long j, int i2, int i3, String str, String str2, String str3, String str4, long j2, long j3, long j4, int i4, long j5, int i5, DefaultConstructorMarker defaultConstructorMarker) {
101:         this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0L : j, (i5 & 4) != 0 ? 0 : i2, (i5 & 8) != 0 ? 0 : i3, (i5 & 16) != 0 ? "" : str, (i5 & 32) != 0 ? "" : str2, (i5 & 64) != 0 ? "" : str3, (i5 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? "" : str4, j2, j3, j4, (i5 & 2048) != 0 ? 0 : i4, (i5 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? 0L : j5);
102:     }
103: 
104:     public final int component1() {
105:         return this.type;
106:     }
107: 

### `sg/bigo/live/model/component/gift/headline/LiveHeadlineData.java`

...
409:         return this.totalBean;
410:     }
411: 
412:     public int hashCode() {
413:         long j = this.roomId;
414:         int iHashCode = (this.senderUid.hashCode() + ((this.ownerUid.hashCode() + (((int) (j ^ (j >>> 32))) * 31)) * 31)) * 31;
415:         String str = this.senderName;
416:         int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
417:         String str2 = this.toName;
418:         int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
419:         String str3 = this.senderIcon;
420:         int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;

### `sg/bigo/live/model/component/luckybox/dialog/LuckyBoxAnimDialog.java`

...
987:                 blmVar.h(bitmap, str);
988:                 unit = Unit.z;
989:             }
990:             if (unit == null) {
991:                 Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(c8m.c(), 2131235265);
992:                 Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
993:                 blmVar.h(bitmapDecodeResource, str);
994:             }
995:         }
996:     }
997: 
998:     private final void setBottomHint(blm blmVar, int i, boolean z) {

### `sg/bigo/live/model/component/notifyAnim/AbstractC8015f.java`

...
496:                 this.f23080m = str6;
497:                 this.f23081n = str7;
498:             }
499: 
500:             public /* synthetic */ u(String str, String str2, int i, boolean z, int i2, String str3, String str4, int i3, ghe gheVar, MysticalIntent mysticalIntent, String str5, int i4, String str6, String str7, int i5, DefaultConstructorMarker defaultConstructorMarker) {
501:                 this(str, str2, i, z, i2, str3, str4, i3, gheVar, (i5 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? null : mysticalIntent, (i5 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? null : str5, (i5 & 2048) != 0 ? 0 : i4, (i5 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? null : str6, (i5 & 8192) != 0 ? null : str7);
502:             }
503: 
504:             @Nullable
505:             /* renamed from: a */
506:             public final String m22519a() {
507:                 return this.f23080m;

### `sg/bigo/live/model/component/notifyAnim/LiveNotifyHourRankTopPanel.java`

...
81:             blm blmVar = new blm();
82:             if (bitmap != null) {
83:                 blmVar.h(bitmap, "user1");
84:             } else {
85:                 Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(c8m.c(), 2131232387);
86:                 Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
87:                 blmVar.h(bitmapDecodeResource, "user1");
88:             }
89:             String strD = c8m.d(2131890133);
90:             TextPaint textPaint = new TextPaint();
91:             textPaint.setColor(Color.parseColor("#fffefa91"));
92:             textPaint.setTextSize(32.0f);

### `sg/bigo/live/model/component/notifyAnim/PkEndAnimView.java`

...
144:                 blmVar.i(strM22477z, LuckyBoxAnimDialog.SVGA_KEY_AVATAR_HOUR);
145:                 unit = Unit.z;
146:             }
147:             if (unit == null) {
148:                 Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(c8m.c(), 2131232387);
149:                 Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
150:                 blmVar.h(bitmapDecodeResource, LuckyBoxAnimDialog.SVGA_KEY_AVATAR_HOUR);
151:             }
152:             C7999z c7999z2 = pkEndAnimView.f22991A;
153:             String str = "";
154:             if (c7999z2 == null || (strM22475x = c7999z2.m22475x()) == null) {
155:                 string = "";

### `sg/bigo/live/model/component/notifyAnim/fansgrouptopenter/FansGroupTopEnterAnimPanel.java`

...
119:             } else {
120:                 unit = null;
121:             }
122:             if (unit == null) {
123:                 Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(c8m.c(), 2131235265);
124:                 Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
125:                 blmVar.h(bitmapDecodeResource, LuckyBoxAnimDialog.SVGA_KEY_AVATAR_HOUR);
126:             }
127:             if (zVar.mo22508x() != null) {
128:                 blmVar.j(this.f23118y, this.f23117x.f23113d, "username");
129:             }
130:             return blmVar;

### `sg/bigo/live/model/component/printer/LivePrinterViewModel.java`

...
255:         emit(uehVar, mwe.m46416z(mweVar, i4, i2, str));
256:     }
257: 
258:     /* renamed from: gk */
259:     public final void m22625gk(@NotNull String str) {
260:         Intrinsics.checkNotNullParameter(str, Performance.TOOL_PERFORMANCE_CODE);
261:         m44759Yj(this.f23191f, str);
262:     }
263: 
264:     /* renamed from: hk */
265:     public final void m22626hk(int i) {
266:         m44759Yj(this.f23189c, Integer.valueOf(i));

### `sg/bigo/live/model/component/printer/dialog/LivePrinterOwnerChangeTypeDialog.java`

...
123:             Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
124:         } else {
125:             ufdVar2 = ufdVar3;
126:         }
127:         AppCompatImageView appCompatImageView2 = ufdVar2.w;
128:         Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "ivCode");
129:         appCompatImageView2.setVisibility(i == 0 ? 0 : 8);
130:     }
131: 
132:     /* JADX INFO: Access modifiers changed from: private */
133:     public final LivePrinterViewModel getVm() {
134:         return (LivePrinterViewModel) this.vm$delegate.getValue();

### `sg/bigo/live/model/dialog/transcode/DataSaveModeSettingDialog.java`

...
135:             int childCount = getContainer().getChildCount();
136:             for (int i = 0; i < childCount; i++) {
137:                 if (getContainer().getChildAt(i) instanceof DataSaveModeItemView) {
138:                     int iX = ogn.x(this.uid64);
139:                     Object childAt = getContainer().getChildAt(i);
140:                     Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type sg.bigo.live.model.dialog.transcode.DataSaveModeItemView");
141:                     if (iX != ((DataSaveModeItemView) childAt).getResolutionMode()) {
142:                         Object childAt2 = getContainer().getChildAt(i);
143:                         Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type sg.bigo.live.model.dialog.transcode.DataSaveModeItemView");
144:                         ((DataSaveModeItemView) childAt2).setResolutionSelect(false);
145:                     }
146:                 }
147:             }
148:             MediaSdkManager mediaSdkManagerE = t9b.e();
149:             if (mediaSdkManagerE != null) {

### `sg/bigo/live/model/dialog/transcode/TranscodeTipsDialog.java`

...
86:         };
87:     }
88: 
89:     /* JADX INFO: Access modifiers changed from: private */
90:     public static final void onDialogCreated$lambda$4$lambda$3(TranscodeTipsDialog transcodeTipsDialog, View view) {
91:         Intrinsics.checkNotNullParameter(transcodeTipsDialog, "this$0");
92:         ua5 ua5Var = transcodeTipsDialog.listener;
93:         if (ua5Var != null) {
94:             ua5Var.mo39974z();
95:         }
96:         int i = transcodeTipsDialog.btnMode;
97:         if (i == 1) {
...
113:         transcodeTipsDialog.dismiss();
114:     }
115: 
116:     /* JADX INFO: Access modifiers changed from: private */
117:     public static final void timeDismissTask$lambda$0(TranscodeTipsDialog transcodeTipsDialog) {
118:         Intrinsics.checkNotNullParameter(transcodeTipsDialog, "this$0");
119:         if (transcodeTipsDialog.isShow()) {
120:             transcodeTipsDialog.dismiss();
121:         }
122:     }
123: 
124:     @Override // video.like.dua

### `sg/bigo/live/model/live/LiveVideoAudienceActivity.java`

...
1837:         String stringExtra6 = getIntent().getStringExtra("exposed_uid");
1838:         int intExtra2 = getIntent().getIntExtra("is_female", 0);
1839:         int intExtra3 = getIntent().getIntExtra("female_num", 0);
1840:         int intExtra4 = getIntent().getIntExtra("lives_label", -1);
1841:         int i11 = C10423w.f28689z;
1842:         Intrinsics.checkNotNullParameter(strValueOf, "currentTranscodeMode");
1843:         LikeBaseReporter likeBaseReporterWith = p44.y(z ? 1 : 2, LikeBaseReporter.getInstance(2, tcf.class).with("live_country", rdm.m49354a().m49380g()).with("live_type", Integer.valueOf(uye.f57891c)).with("entrance", Integer.valueOf(uye.f57898y)).with("tab_pos", Integer.valueOf(uye.f57894u)).with("current_list", Integer.valueOf(uye.m52055w())).with("current_pos", Integer.valueOf(uye.f57889a)).with("entrance_pos", Integer.valueOf(uye.f57890b)).with("switch_enter", Integer.valueOf(uye.f57895v)).
1844:         if (stringExtra3 != null) {
1845:             likeBaseReporterWith.with("first_label", stringExtra3);
1846:         }
1847:         if (stringExtra4 != null) {
1848:             likeBaseReporterWith.with("second_label", stringExtra4);

### `sg/bigo/live/model/live/contribution/ContributionDialog.java`

...
101:     private SmoothScrollLinearLayout mPanel1Root;
102:     private SmoothScrollLinearLayout mPanel2Root;
103:     private ViewStub mPanel2VS;
104:     private SmoothScrollLinearLayout mPanel3Root;
105:     private ViewStub mPanel3VS;
106:     private View mRootPanelContent;
107:     private View mRootView;
108:     private int mUid;
109:     protected eaa mWrapper;
110:     private final Handler mUIHandler = new Handler(Looper.getMainLooper());
111:     private final View.OnClickListener headerOnClickListener = new kt3(this, 0);
112: 
...
201:         }
202: 
203:         @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
204:         public final void onGlobalLayout() {
205:             ContributionDialog contributionDialog = ContributionDialog.this;
206:             if (contributionDialog.mRootPanelContent.getHeight() != 0) {
207:                 contributionDialog.updateBGView(contributionDialog.mRootPanelContent.getHeight());
208:                 contributionDialog.mRootPanelContent.getViewTreeObserver().removeOnGlobalLayoutListener(this);
209:             }
210:         }
211:     }
212: 
213:     public ContributionDialog() {
214:     }
...
662:     }
663: 
664:     @Override // sg.bigo.live.model.live.basedlg.AvoidLeakDialog
665:     public void dismiss() {
666:         super.dismiss();
667:         C8325z.f23914v.m23511z().m23508e(ContributionDialog.class, this.mRootPanelContent);
668:     }
669: 
670:     @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
671:     public boolean onBackPress() {
672:         View view = this.mCurrPanel;
673:         SmoothScrollLinearLayout smoothScrollLinearLayout = this.mPanel3Root;
...
699:         this.mPanel1Root = (SmoothScrollLinearLayout) this.mRootView.findViewById(2131362920);
700:         this.mPanel2VS = (ViewStub) this.mRootView.findViewById(2131362928);
701:         this.mPanel3VS = (ViewStub) this.mRootView.findViewById(2131362929);
702:         SmoothScrollLinearLayout smoothScrollLinearLayout = this.mPanel1Root;
703:         this.mCurrPanel = smoothScrollLinearLayout;
704:         this.mRootPanelContent = smoothScrollLinearLayout.findViewById(2131366858);
705:         initRankView(this.mPanel1Root, this.mFocusedUid);
706:         tga tgaVar = (tga) this.mWrapper.getComponent().z(tga.class);
707:         if (tgaVar != null) {
708:             AppExecutors.g().a(TaskType.BACKGROUND, new lj((DailyRankComponent) tgaVar, 3));
709:         }
710:         final int i = 0;
...
720:                 }
721:             }
722:         });
723:         r.z(this, (q.y) null).z(TabSvipInContributeDialogVm.class).m23636gk().observe(this, new pt3(this, 0));
724:         s9.z(this.mWrapper, (q.y) null, iy0.class).m43819dk().v(this, new qt3(this, 0));
725:         this.mRootPanelContent.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC8357z());
726:         int i2 = this.mFirstInitTab;
727:         if (i2 < 1 || i2 > 4) {
728:             i2 = 1;
729:         }
730:         findViewById(2131362920).findViewById(2131370235).setCurrentItem((t9b.c().isGameForeverRoom() ? 4 : i2) - 1);
731:     }
...
746:         eaa eaaVar = this.mWrapper;
747:         if (eaaVar == null || eaaVar.getActivity().m1()) {
748:             return;
749:         }
750:         show(this.mWrapper.getActivity());
751:         C8325z.f23914v.m23511z().m23509f(ContributionDialog.class, this.mRootPanelContent, 0, findViewById(2131366046) == null);
752:     }
753: 
754:     @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
755:     protected String tag() {
756:         return TAG;
757:     }

### `sg/bigo/live/model/live/discountgift/DiscountGiftViewModel.java`

...
234:         discountGiftViewModel.getClass();
235:         if (t9b.c().isMyRoom()) {
236:             return;
237:         }
238:         final String strG = Utils.g(gn0.w());
239:         Intrinsics.checkNotNullExpressionValue(strG, "getCountryCode(...)");
240:         final String strW = v4d.w();
241:         Intrinsics.checkNotNullExpressionValue(strW, "getCurrentLanguageCode(...)");
242:         discountGiftViewModel.f24112w.getClass();
243:         Intrinsics.checkNotNullParameter(strG, "countryReq");
244:         Intrinsics.checkNotNullParameter(strW, "langReq");
245:         q0i q0iVarX = q0i.x(new q0i.z() { // from class: video.like.hj5
246:             public final void call(Object obj) {
247:                 String str = strG;
...
552:     }
553: 
554:     /* renamed from: ok */
555:     public final void m23733ok() {
556:         final String strG = Utils.g(gn0.w());
557:         Intrinsics.checkNotNullExpressionValue(strG, "getCountryCode(...)");
558:         final String strW = v4d.w();
559:         Intrinsics.checkNotNullExpressionValue(strW, "getCurrentLanguageCode(...)");
560:         this.f24112w.getClass();
561:         Intrinsics.checkNotNullParameter(strG, "countryReq");
562:         Intrinsics.checkNotNullParameter(strW, "langReq");
563:         q0i q0iVarX = q0i.x(new q0i.z() { // from class: video.like.fj5
564:             public final void call(Object obj) {
565:                 String str = strG;

### `sg/bigo/live/model/live/emoji/paid/PayEmojiRepoWithType.java`

...
502: 
503:     @NotNull
504:     /* renamed from: x */
505:     public final ArrayList m24016x(@NotNull String str) {
506:         String strM54097c;
507:         Intrinsics.checkNotNullParameter(str, "countryCode");
508:         Collection<xpq> collectionValues = this.f24370w.values();
509:         ArrayList arrayList = new ArrayList();
510:         for (Object obj : collectionValues) {
511:             xpq xpqVar = (xpq) obj;
512:             String strM53948d = xpqVar.m53948d();
513:             if (strM53948d != null && strM53948d.length() > 0 && (strM54097c = xpqVar.m53949e().m54097c()) != null && strM54097c.length() > 0 && (xpqVar.m53949e().m54107x().contains("GEN") || xpqVar.m53949e().m54107x().contains(str))) {

### `sg/bigo/live/model/live/end/LiveEndOwnerFragment.java`

...
131:     private ViewSwitcher mSwitcher;
132:     private sh8 normalBinding;
133:     private RelativeLayout rLayoutError;
134:     private TextView tvError;
135: 
136:     private void checkShowEndCodeTipsDialog(@NonNull rfe rfeVar) {
137:         if (rfeVar.m49440z() == 33) {
138:             LiveOwnerEndNotCaptureTooLongDlg.show((Activity) getActivity());
139:         }
140:     }
141: 
142:     public static Bundle genArgs(String str, int i, int i2, int i3, long j, long j2, rfe rfeVar, @NonNull qge qgeVar) {
...
587:         }));
588:         LiveEndBeanRefreshComp liveEndBeanRefreshComp = this.mLiveEndBeanRefreshComp;
589:         if (liveEndBeanRefreshComp != null) {
590:             liveEndBeanRefreshComp.m24057G0(Uid.from(rfeVar.m49434a()), j, qgeVar.m48752y());
591:         }
592:         checkShowEndCodeTipsDialog(rfeVar);
593:     }
594: 
595:     public boolean isCurLiveEndInfoPage() {
596:         ViewSwitcher viewSwitcher = this.mSwitcher;
597:         return viewSwitcher != null && viewSwitcher.getDisplayedChild() == 1;
598:     }

### `sg/bigo/live/model/live/end/LiveEndViewFragment.java`

...
362:                     switch (objArr2) {
363:                         case 0:
364:                             LiveEndViewFragment.setupCommonView$lambda$5$lambda$4((LiveEndViewFragment) profileEditLocationViewComponent, view);
365:                             break;
366:                         case 1:
367:                             PinCodeVerifyActivity.z zVar = PinCodeVerifyActivity.y0;
368:                             PinCodeVerifyActivity pinCodeVerifyActivity = (PinCodeVerifyActivity) profileEditLocationViewComponent;
369:                             Intrinsics.checkNotNullParameter(pinCodeVerifyActivity, "this$0");
370:                             pinCodeVerifyActivity.getClass();
371:                             pinCodeVerifyActivity.Oi(0, 2131894477, 2131893504, 2131893237, new jhh(pinCodeVerifyActivity, 3));
372:                             break;
373:                         default:
374:                             ProfileEditLocationViewComponent.M0(profileEditLocationViewComponent);
375:                             break;
376:                     }
377:                 }

### `sg/bigo/live/model/live/family/CheckInViewModel$queryCheckIn$1.java`

...
223:                     if (a.v(gVarV, c86342, this) == coroutineSingletons) {
224:                         return coroutineSingletons;
225:                     }
226:                 }
227:             } else {
228:                 b35.m38356z(tuiVar.m51251b(), "PCS_GetFamilyCheckInRes rescode error: ", "CheckInViewModel");
229:             }
230:         } else if (yVar instanceof wb2.z) {
231:             hrp.d("CheckInViewModel", "PCS_GetFamilyCheckInRes error: " + yVar);
232:         }
233:         return Unit.z;
234:     }

### `sg/bigo/live/model/live/list/Live1v1MatchPuller.java`

...
197:             } catch (Exception e) {
198:                 tjf.x("Live1v1MatchListRoomItem", "error:  " + e.getStackTrace());
199:             }
200:             if (charSequence == null || charSequence.length() <= 0) {
201:                 CharSequence charSequence3 = (CharSequence) liveRoomRecomInfo.getOthers().get("interest_age");
202:                 if ((charSequence3 == null || charSequence3.length() <= 0) && ((charSequence2 = (CharSequence) liveRoomRecomInfo.getOthers().get("birthday")) == null || charSequence2.length() <= 0)) {
203:                     iA = 0;
204:                 } else {
205:                     String str4 = (String) liveRoomRecomInfo.getOthers().get("interest_age");
206:                     int i = str4 != null ? Integer.parseInt(str4) : 0;
207:                     String str5 = (String) liveRoomRecomInfo.getOthers().get("birthday");
208:                     if (str5 == null) {
209:                         str5 = "";
210:                     }
211:                     iA = fkq.a(i, str5);
212:                 }
213:             } else {
214:                 String str6 = (String) liveRoomRecomInfo.getOthers().get("interest_year");
215:                 if (str6 == null) {
216:                     str6 = "";
217:                 }
218:                 iA = UserInfoStruct.birthYearToAge(Integer.parseInt(str6));
219:             }
220:             live1v1MatchListRoomItem.setAge(iA);
221:             String str7 = (String) liveRoomRecomInfo.getOthers().get("location");
222:             if (str7 != null && str7.length() > 0) {
223:                 try {
224:                     live1v1MatchListRoomItem.setCity(new JSONObject(str7).optString("city"));

### `sg/bigo/live/model/live/livesquare/LiveDrawerComponent.java`

...
321:                     try {
322:                         ArrayList arrayList = new ArrayList(1);
323:                         arrayList.add(319);
324:                         HashMap map = new HashMap(2);
325:                         String strF = yk3.f();
326:                         Intrinsics.checkNotNullExpressionValue(strF, "getCountryCode(...)");
327:                         map.put("country_code", strF);
328:                         String strC = yk3.c();
329:                         if (strC == null) {
330:                             strC = "";
331:                         }
332:                         map.put("gender", strC);

### `sg/bigo/live/model/live/magicprop/magicshop/LiveMagicPropShopViewModel.java`

...
193:         boolean z2 = ((Number) othVar2.getValue()).intValue() == 2;
194:         ArrayList arrayList2 = new ArrayList();
195:         Iterator it = arrayList.iterator();
196:         while (it.hasNext()) {
197:             LiveMagicPropItemData liveMagicPropItemData = (LiveMagicPropItemData) it.next();
198:             LiveMagicPropItemData liveMagicPropItemDataCopy = (!z || liveMagicPropItemData.isDiamondsProp()) ? liveMagicPropItemData.copy((65535 & 1) != 0 ? liveMagicPropItemData.isDiamondsProp : false, (65535 & 2) != 0 ? liveMagicPropItemData.f25820id : null, (65535 & 4) != 0 ? liveMagicPropItemData.rank : 0, (65535 & 8) != 0 ? liveMagicPropItemData.diamondPrice : 0L, (65535 & 16) != 0 ? liveMagicPropItemData.duration : 0, (65535 & 32) != 0 ? liveMagicPropItemData.name : null, (65535 & 64) != 0
199:             if (liveMagicPropItemDataCopy != null) {
200:                 arrayList2.add(liveMagicPropItemDataCopy);
201:             }
202:         }
203:         listBuilder.addAll(arrayList2);
204:         Unit unit = Unit.z;

### `sg/bigo/live/model/live/magicprop/protocol/C9216z.java`

...
185:         aziVar2.m38238a(str2);
186:         aziVar2.m38239b(i4);
187:         aziVar2.m38240c(i3);
188:         Map<String, String> mapM38247x = aziVar2.m38247x();
189:         String strO = Utils.o(gn0.w(), false);
190:         Intrinsics.checkNotNullExpressionValue(strO, "getLocationCountryCode(...)");
191:         mapM38247x.put("country", strO);
192:         s1l s1lVarV = s1l.v();
193:         Intrinsics.checkNotNullExpressionValue(s1lVarV, "getInstance(...)");
194:         n1l n1lVarZ = r1l.z();
195:         liveMagicPropLet$loadMagicPropList$1.L$0 = c9216z;
196:         liveMagicPropLet$loadMagicPropList$1.L$1 = aziVar3;
...
198:         liveMagicPropLet$loadMagicPropList$1.L$3 = n1lVarZ;
199:         liveMagicPropLet$loadMagicPropList$1.L$4 = "ProtoSourceExt";
200:         liveMagicPropLet$loadMagicPropList$1.label = 2;
201:         c cVar = new c(kotlin.coroutines.intrinsics.z.x(liveMagicPropLet$loadMagicPropList$1), 1);
202:         cVar.initCancellability();
203:         cVar.invokeOnCancellation(new ProtoSourceExtKt.ensureSendSuspendWithErrorCode.2.1("ProtoSourceExt", aziVar3, (Integer) null, s1lVarV));
204:         if (s1lVarV.w(aziVar3, new ape(cVar, "ProtoSourceExt", aziVar3), n1lVarZ)) {
205:             protoErrorException = null;
206:         } else {
207:             tjf.x("ProtoSourceExt", "ProtoSourceHelper cannot send req now");
208:             protoErrorException = null;
209:             r1l.y(cVar, new wb2.z(new ProtoErrorException(3, (String) null, 2, (DefaultConstructorMarker) null)));
...
259:                 liveMagicPropLet$loadMagicBanner$1.L$2 = n1lVarZ;
260:                 liveMagicPropLet$loadMagicBanner$1.L$3 = "ProtoSourceExt";
261:                 liveMagicPropLet$loadMagicBanner$1.label = 1;
262:                 c cVar = new c(kotlin.coroutines.intrinsics.z.x(liveMagicPropLet$loadMagicBanner$1), 1);
263:                 cVar.initCancellability();
264:                 cVar.invokeOnCancellation(new ProtoSourceExtKt.ensureSendSuspendWithErrorCode.2.1("ProtoSourceExt", uyiVar, (Integer) null, s1lVarV));
265:                 if (!s1lVarV.w(uyiVar, new zoe(cVar, "ProtoSourceExt", uyiVar), n1lVarZ)) {
266:                     tjf.x("ProtoSourceExt", "ProtoSourceHelper cannot send req now");
267:                     r1l.y(cVar, new wb2.z(new ProtoErrorException(3, (String) null, 2, (DefaultConstructorMarker) null)));
268:                 }
269:                 result = cVar.getResult();
270:                 if (result == coroutineSingletons) {
...
428:         liveMagicPropLet$buyMagicProp$1.L$2 = n1lVarZ;
429:         liveMagicPropLet$buyMagicProp$1.L$3 = "ProtoSourceExt";
430:         liveMagicPropLet$buyMagicProp$1.label = 2;
431:         c cVar = new c(kotlin.coroutines.intrinsics.z.x(liveMagicPropLet$buyMagicProp$1), 1);
432:         cVar.initCancellability();
433:         cVar.invokeOnCancellation(new ProtoSourceExtKt.ensureSendSuspendWithErrorCode.2.1("ProtoSourceExt", hkiVar3, (Integer) null, s1lVarV));
434:         if (s1lVarV.w(hkiVar3, new yoe(cVar, "ProtoSourceExt", hkiVar3), n1lVarZ)) {
435:             protoErrorException = null;
436:         } else {
437:             tjf.x("ProtoSourceExt", "ProtoSourceHelper cannot send req now");
438:             protoErrorException = null;
439:             r1l.y(cVar, new wb2.z(new ProtoErrorException(3, (String) null, 2, (DefaultConstructorMarker) null)));

### `sg/bigo/live/model/live/multichat/MultiChatComponent.java`

...
1227:                         });
1228:                         multiChatAudienceDialog.setOwnerUid(t9b.c().ownerUid());
1229:                         multiChatAudienceDialog.setFrom(i);
1230:                         multiChatAudienceDialog.setToMicNum(i2);
1231:                         ueh<zog> uehVarM28430kk = m26448N9().m28430kk();
1232:                         multiChatAudienceDialog.setNotPermission((uehVarM28430kk == null || (zogVar = (zog) uehVarM28430kk.getValue()) == null) ? false : zogVar.m55108v());
1233:                         String strM28427hk = m26448N9().m28427hk();
1234:                         if (strM28427hk == null) {
1235:                             strM28427hk = "";
1236:                         }
1237:                         multiChatAudienceDialog.setNotPermissionStr(strM28427hk);
1238:                         m26448N9().m28424ek();
1239:                         this.f26450r = multiChatAudienceDialog;
1240:                         multiChatAudienceDialog.show(activity);
1241:                         if (t9b.c().isMultiLive()) {
1242:                             LikeBaseReporter.getInstance(TECameraResult.Info.TET_CAMERA_FPS_RANGE, tcf.class).reportWithCommonData();
1243:                         } else {
...
1742:             }
1743: 
1744:             public final void invoke(zog zogVar) {
1745:                 MultiChatAudienceDialog multiChatAudienceDialogM26445H9 = this.this$0.m26445H9();
1746:                 if (multiChatAudienceDialogM26445H9 != null) {
1747:                     multiChatAudienceDialogM26445H9.setNotPermission(zogVar != null ? zogVar.m55108v() : false);
1748:                 }
1749:                 MultiChatAudienceDialog multiChatAudienceDialogM26445H92 = this.this$0.m26445H9();
1750:                 if (multiChatAudienceDialogM26445H92 != null) {
1751:                     String strM28427hk = this.this$0.m26448N9().m28427hk();
1752:                     if (strM28427hk == null) {
1753:                         strM28427hk = "";
1754:                     }
1755:                     multiChatAudienceDialogM26445H92.setNotPermissionStr(strM28427hk);
1756:                 }
1757:                 boolean zV1 = t9b.x().v1(t9b.c().selfUid());
1758:                 MultiChatAudienceDialog multiChatAudienceDialogM26445H93 = this.this$0.m26445H9();
1759:                 if (multiChatAudienceDialogM26445H93 != null) {
1760:                     multiChatAudienceDialogM26445H93.refreshJoinBtnVisible(zV1);
1761:                 }

### `sg/bigo/live/model/live/multichat/multichatdialog/audience/MultiChatAudienceDialog.java`

...
104:     private int from;
105: 
106:     @NotNull
107:     private final ArrayList<String> infoColList;
108:     private boolean isLoading;
109:     private boolean isNotPermission;
110: 
111:     @NotNull
112:     private final kqd ivAudioJoin$delegate;
113: 
114:     @NotNull
115:     private final kqd ivVideoJoin$delegate;
...
164:     @NotNull
165:     private ArrayList<Integer> waitList;
166:     private int toMicNum = -1;
167: 
168:     @NotNull
169:     private String isNotPermissionStr = "";
170: 
171:     /* renamed from: sg.bigo.live.model.live.multichat.multichatdialog.audience.MultiChatAudienceDialog$w */
172:     public static final class C9415w extends RecyclerView.m {
173:         C9415w() {
174:         }
175: 
...
1216: 
1217:     public final boolean isLoading$bigovlog_gpUserRelease() {
1218:         return this.isLoading;
1219:     }
1220: 
1221:     public final boolean isNotPermission() {
1222:         return this.isNotPermission;
1223:     }
1224: 
1225:     @NotNull
1226:     public final String isNotPermissionStr() {
1227:         return this.isNotPermissionStr;
1228:     }
1229: 
1230:     public final boolean isValid() {
1231:         return (isDetached() || getHost() == null) ? false : true;
1232:     }
1233: 
...
1263:         if (this.adapter.getItemCount() > 0) {
1264:             TextView tvEmptyBackground = getTvEmptyBackground();
1265:             if (tvEmptyBackground != null) {
1266:                 tvEmptyBackground.setVisibility(4);
1267:             }
1268:             if (this.isNotPermission) {
1269:                 TextView tvMainContentNotice2 = getTvMainContentNotice();
1270:                 if (tvMainContentNotice2 != null) {
1271:                     tvMainContentNotice2.setVisibility(0);
1272:                 }
1273:             } else {
1274:                 TextView tvMainContentNotice3 = getTvMainContentNotice();
...
1339:                     btnView3.setVisibility(0);
1340:                 }
1341:             } else {
1342:                 TextView btnView4 = getBtnView();
1343:                 if (btnView4 != null) {
1344:                     btnView4.setVisibility(this.isNotPermission ? 8 : 0);
1345:                 }
1346:             }
1347:         } else if (sessionStateC.isNormalExceptThemeLive()) {
1348:             if (z) {
1349:                 LinearLayout llAudioJoin2 = getLlAudioJoin();
1350:                 if (llAudioJoin2 != null) {
...
1363:                     ivAudioJoin.setVisibility(8);
1364:                 }
1365:             } else {
1366:                 LinearLayout llAudioJoin3 = getLlAudioJoin();
1367:                 if (llAudioJoin3 != null) {
1368:                     llAudioJoin3.setVisibility(this.isNotPermission ? 8 : 0);
1369:                 }
1370:                 LinearLayout llVideoJoin3 = getLlVideoJoin();
1371:                 if (llVideoJoin3 != null) {
1372:                     llVideoJoin3.setVisibility(this.isNotPermission ? 8 : 0);
1373:                 }
1374:                 TextView btnView6 = getBtnView();
1375:                 if (btnView6 != null) {
1376:                     btnView6.setVisibility(this.isNotPermission ? 8 : 4);
1377:                 }
1378:                 ImageView ivAudioJoin2 = getIvAudioJoin();
1379:                 if (ivAudioJoin2 != null) {
1380:                     ivAudioJoin2.setVisibility(0);
1381:                 }
1382:             }
1383:         }
1384:         TextView tvEmptyBackground = getTvEmptyBackground();
1385:         if (tvEmptyBackground != null) {
1386:             if (this.isNotPermission) {
1387:                 strD = this.isNotPermissionStr;
1388:             } else {
1389:                 strD = c8m.d(2131892997);
1390:                 Intrinsics.checkNotNullExpressionValue(strD, "getString(this)");
1391:             }
1392:             tvEmptyBackground.setText(strD);
1393:         }
1394:         TextView tvMainContentNotice = getTvMainContentNotice();
1395:         if (tvMainContentNotice == null) {
1396:             return;
1397:         }
1398:         tvMainContentNotice.setText(this.isNotPermission ? this.isNotPermissionStr : "");
1399:     }
1400: 
1401:     public final void setFrom(int i) {
1402:         this.from = i;
1403:     }
1404: 
1405:     public final void setLoading$bigovlog_gpUserRelease(boolean z) {
1406:         this.isLoading = z;
1407:     }
1408: 
1409:     public final void setNotPermission(boolean z) {
1410:         this.isNotPermission = z;
1411:     }
1412: 
1413:     public final void setNotPermissionStr(@NotNull String str) {
1414:         Intrinsics.checkNotNullParameter(str, "<set-?>");
1415:         this.isNotPermissionStr = str;
1416:     }
1417: 
1418:     public final void setOwnerUid(int i) {
1419:         this.ownerUid = i;
1420:     }
1421: 

### `sg/bigo/live/model/live/multichat/multichatdialog/owner/MultiChatOwnerDialogNew.java`

...
1755:                         case 1:
1756:                             hbn.f((hbn) this, view);
1757:                             break;
1758:                         default:
1759:                             TranscodeProgressDialog transcodeProgressDialog = (TranscodeProgressDialog) this;
1760:                             Intrinsics.checkNotNullParameter(transcodeProgressDialog, "this$0");
1761:                             transcodeProgressDialog.cancel();
1762:                             break;
1763:                     }
1764:                 }
1765:             });
1766:             getTvTab1().setOnClickListener(new View.OnClickListener() { // from class: video.like.nxg

### `sg/bigo/live/model/live/multigame/baishun/C9531x.java`

...
131:         Intrinsics.checkNotNull(json);
132:         zVar.getClass();
133:         s7n.z(sp9.class).g(str10, q4m.z.y(khgVarY, json), r.d(new Pair[]{new Pair("Content-Type", "application/json"), new Pair("token", str15)}), new C9533z(cVar));
134:         result = cVar.getResult();
135:         if (result == coroutineSingletons) {
136:             Intrinsics.checkNotNullParameter(authCodeGetter$getAuthCodeFromServer$1, "frame");
137:         }
138:         return result == coroutineSingletons ? coroutineSingletons : result;
139:     }
140: 
141:     /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
142:     @Nullable

### `sg/bigo/live/model/live/ownergrade/dialog/BroadcastPrivilegeDialog.java`

...
741:                             blmVar.i(str, LuckyBoxAnimDialog.SVGA_KEY_AVATAR);
742:                             unit = Unit.z;
743:                         }
744:                         if (unit == null) {
745:                             Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(c8m.c(), 2131232387);
746:                             Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
747:                             blmVar.h(bitmapDecodeResource, LuckyBoxAnimDialog.SVGA_KEY_AVATAR);
748:                         }
749:                         return blmVar;
750:                     }
751:                 }
752: 

### `sg/bigo/live/model/live/p035pk/VSManager.java`

...
441:                 VSHelper vSHelperM27280z = VSHelper.C9679z.m27280z();
442:                 vSHelperM27280z.getClass();
443:                 try {
444:                     HashMap map2 = new HashMap(2);
445:                     String strF = yk3.f();
446:                     Intrinsics.checkNotNullExpressionValue(strF, "getCountryCode(...)");
447:                     map2.put("country_code", strF);
448:                     String strW = v4d.w();
449:                     Intrinsics.checkNotNullExpressionValue(strW, "getCurrentLanguageCode(...)");
450:                     map2.put("lang", strW);
451:                     sg.bigo.live.manager.video.x.D(CollectionsKt.h(new Integer[]{323}), map2, new C9687a(vSHelperM27280z));
452:                     break;
453:                 } catch (YYServiceUnboundException unused) {
454:                     return;
455:                 }

### `sg/bigo/live/model/live/p035pk/line/views/LineVSBoard.java`

...
587:             } else {
588:                 unit = null;
589:             }
590:             if (unit == null) {
591:                 Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(c8m.c(), 2131235265);
592:                 Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
593:                 blmVar.h(bitmapDecodeResource, "key");
594:             }
595:             return blmVar;
596:         }
597:     }
598: 

### `sg/bigo/live/model/live/p035pk/line/views/LiveVSInviteDialogParam.java`

...
101:         this.invitePkWithLiveParam = invitePkWithLiveParam;
102:         this.invitePkFromMatchLineParam = invitePkFromMatchLineParam;
103:     }
104: 
105:     public /* synthetic */ LiveVSInviteDialogParam(LiveVSInviteDialogSource liveVSInviteDialogSource, boolean z, long j, String str, String str2, String str3, boolean z2, String str4, int i, MatchBattlePkParam matchBattlePkParam, InvitePkWithoutLiveParam invitePkWithoutLiveParam, InvitePkWithLiveParam invitePkWithLiveParam, InvitePkFromMatchLineParam invitePkFromMatchLineParam, int i2, DefaultConstructorMarker defaultConstructorMarker) {
106:         this((i2 & 1) != 0 ? DEFAULT_SOURCE : liveVSInviteDialogSource, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? 0L : j, (i2 & 8) != 0 ? "" : str, (i2 & 16) == 0 ? str2 : "", (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? false : z2, (i2 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? null : str4, (i2 & 256) == 0 ? i : 0, (i2 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? null : matchBattlePkParam, (i2 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? null : invitePkWithoutLiveParam,
107:     }
108: 
109:     @NotNull
110:     public static final LiveVSInviteDialogParam toLiveVSInviteDialogParam(@NotNull PCS_PKPeerInviteNfy pCS_PKPeerInviteNfy) {
111:         Companion.getClass();
112:         Intrinsics.checkNotNullParameter(pCS_PKPeerInviteNfy, "<this>");

### `sg/bigo/live/model/live/p035pk/line/views/LiveVSInviteDialogV2.java`

...
882:             if (liveVSInviteDialogParam != null) {
883:                 String name = userInfoStruct.getName();
884:                 Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
885:                 String str2 = userInfoStruct.headUrl;
886:                 Intrinsics.checkNotNullExpressionValue(str2, "headUrl");
887:                 liveVSInviteDialogParamCopy = liveVSInviteDialogParam.copy((8167 & 1) != 0 ? liveVSInviteDialogParam.source : null, (8167 & 2) != 0 ? liveVSInviteDialogParam.isCrazyDay : false, (8167 & 4) != 0 ? liveVSInviteDialogParam.fromUid : 0L, (8167 & 8) != 0 ? liveVSInviteDialogParam.fromNickname : name, (8167 & 16) != 0 ? liveVSInviteDialogParam.fromAvatar : str2, (8167 & 32) != 0 ? liveVSInviteDialogParam.level : null, (8167 & 64) != 0 ? liveVSInviteDialogParam.frozen : false, (8167 & U
888:             } else {
889:                 liveVSInviteDialogParamCopy = null;
890:             }
891:             this.mParam = liveVSInviteDialogParamCopy;
892:         }
893:         LiveVSInviteDialogParam liveVSInviteDialogParam2 = this.mParam;

### `sg/bigo/live/model/live/share/ShareQuickGuideComponentKt$initShareConf$1.java`

...
85:         ArrayList arrayList = new ArrayList();
86:         ft1.x(348, arrayList);
87:         try {
88:             HashMap map = new HashMap();
89:             String strF = yk3.f();
90:             Intrinsics.checkNotNullExpressionValue(strF, "getCountryCode(...)");
91:             map.put("country_code", strF);
92:             sg.bigo.live.manager.video.x.D(arrayList, map, new C10149z());
93:         } catch (YYServiceUnboundException unused) {
94:         }
95:         return Unit.z;
96:     }

### `sg/bigo/live/pay/googlebilling/GooglePayBillingManager$recoverPurchaseAndVerifyOrder$2.java`

...
206:                     }
207:                     AbstractC10634z.z zVar2 = (AbstractC10634z.z) abstractC10634z;
208:                     str22 = str22;
209:                     str23 = str23;
210:                     str24 = str24;
211:                     hrp.x("GoogleBilling#Manager", "recoverPurchaseAndVerifyOrder -->create fail resCode=" + zVar2.m29705u() + ", message=" + zVar2.m29703a());
212:                     gfhVar = this.this$0.f29250i;
213:                     GooglePayBillingManager googlePayBillingManager5 = this.this$0;
214:                     ProductDetails productDetails3 = this.$productDetails;
215:                     this.L$0 = abstractC10634z;
216:                     this.L$1 = gfhVar;
217:                     this.L$2 = googlePayBillingManager5;
...
356:                         str24 = str24;
357:                         purchase = this.$purchase;
358:                         str25 = str25;
359:                         str26 = str26;
360:                         str27 = str27;
361:                         hrp.u("GoogleBilling#Manager", "recoverPurchaseAndVerifyOrder -->verifyOrder fail resCode=" + zVar4.m29705u());
362:                         gfhVar2 = googlePayBillingManager7.f29250i;
363:                         this.L$0 = abstractC10634z;
364:                         this.L$1 = abstractC10634z4;
365:                         this.L$2 = googlePayBillingManager7;
366:                         this.L$3 = purchase;
367:                         this.L$4 = zVar4;

### `sg/bigo/live/produce/altas/preview/AtlasEditActivity.java`

...
514:                 invoke((PublishErrorCode) obj);
515:                 return Unit.z;
516:             }
517: 
518:             public final void invoke(@NotNull PublishErrorCode publishErrorCode) {
519:                 Intrinsics.checkNotNullParameter(publishErrorCode, "it");
520:                 int i3 = C10766z.f30227z[publishErrorCode.ordinal()];
521:                 if (i3 == 1) {
522:                     pkp.w(oqh.a(2131886574, new Object[0]), 0);
523:                 } else {
524:                     if (i3 != 2) {
525:                         return;

### `sg/bigo/live/produce/edit/music/viewmodel/AbstractC10935y.java`

...
278:         @NotNull
279:         private final MusicPanelState f30808z;
280: 
281:         /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
282:         public u(@NotNull MusicPanelState musicPanelState) {
283:             super("ChangeRootPanelState(" + musicPanelState + ")", null);
284:             Intrinsics.checkNotNullParameter(musicPanelState, "panelState");
285:             this.f30808z = musicPanelState;
286:         }
287: 
288:         @NotNull
289:         /* renamed from: y */

### `sg/bigo/live/produce/publish/QuickPublishUtils$doPublishAtlas$2.java`

...
20:         invoke((PublishErrorCode) obj);
21:         return Unit.z;
22:     }
23: 
24:     public final void invoke(@NotNull PublishErrorCode publishErrorCode) {
25:         Intrinsics.checkNotNullParameter(publishErrorCode, "it");
26:     }
27: }

### `sg/bigo/live/produce/publish/QuickPublishUtils$publishAtlas$3.java`

...
20:         invoke((PublishErrorCode) obj);
21:         return Unit.z;
22:     }
23: 
24:     public final void invoke(@NotNull PublishErrorCode publishErrorCode) {
25:         Intrinsics.checkNotNullParameter(publishErrorCode, "it");
26:     }
27: }

### `sg/bigo/live/produce/publish/addlink/C11057z.java`

...
121:         }
122:         wb2.y yVar = (wb2) result;
123:         if (yVar instanceof wb2.y) {
124:             if (((sli) yVar.z()).y == 0) {
125:                 linkCheckResult = LinkCheckResult.CHECK_PASSED;
126:                 linkCheckResult.setResCode(1);
127:             } else {
128:                 linkCheckResult = LinkCheckResult.CHECK_FAILED;
129:                 linkCheckResult.setResCode(2);
130:             }
131:         } else {
132:             if (!(yVar instanceof wb2.z)) {
133:                 throw new NoWhenBranchMatchedException();
134:             }
135:             linkCheckResult = LinkCheckResult.NETWORK_UNAVAILABLE;
...
291:         wb2.y yVar = (wb2) result;
292:         if (yVar instanceof wb2.y) {
293:             wb2.y yVar2 = yVar;
294:             if (((hmi) yVar2.z()).m42871x() == 0) {
295:                 linkCheckResult = LinkCheckResult.CHECK_PASSED;
296:                 linkCheckResult.setResCode(((hmi) yVar2.z()).m42871x());
297:             } else {
298:                 linkCheckResult = LinkCheckResult.CHECK_FAILED;
299:                 linkCheckResult.setResCode(((hmi) yVar2.z()).m42871x());
300:             }
301:         } else {
302:             if (!(yVar instanceof wb2.z)) {
303:                 throw new NoWhenBranchMatchedException();
304:             }
305:             linkCheckResult = LinkCheckResult.NETWORK_UNAVAILABLE;

### `sg/bigo/live/produce/publish/addlink/PersonalAddLinkViewComp.java`

...
459:                 Intrinsics.checkNotNullExpressionValue(textView2, "tvEditTitleLength");
460:                 textView2.setVisibility(linkCheckStatus == linkCheckStatus2 ? 4 : 0);
461:                 if (linkCheckStatus == LinkCheckStatus.PASSED || linkCheckStatus == LinkCheckStatus.FAILED) {
462:                     sg.bigo.live.bigostat.info.shortvideo.y yVarC = sg.bigo.live.bigostat.info.shortvideo.y.c(795);
463:                     yVarC.r(Integer.valueOf(this.this$0.m31151O0().m31162ek()), "link_type");
464:                     yVarC.r(Integer.valueOf(linkCheckStatus.getResCode()), "abnormal_reason");
465:                     yVarC.k();
466:                 }
467:             }
468:         });
469:         pde.w(this, m31151O0().m31168kk(), new Function1<LinkCheckStatus, Unit>() { // from class: sg.bigo.live.produce.publish.addlink.PersonalAddLinkViewComp$initVM$2
470:             {
...
501:                 Intrinsics.checkNotNullExpressionValue(imageView, "ivClearUrl");
502:                 imageView.setVisibility(linkCheckStatus == LinkCheckStatus.INPUT_EMPTY ? 4 : 0);
503:                 if (linkCheckStatus == LinkCheckStatus.PASSED || linkCheckStatus == LinkCheckStatus.FAILED) {
504:                     sg.bigo.live.bigostat.info.shortvideo.y yVarC = sg.bigo.live.bigostat.info.shortvideo.y.c(796);
505:                     yVarC.r(Integer.valueOf(this.this$0.m31151O0().m31162ek()), "link_type");
506:                     yVarC.r(Integer.valueOf(linkCheckStatus.getResCode()), "abnormal_reason");
507:                     yVarC.k();
508:                 }
509:             }
510:         });
511:         pde.w(this, v.v(m31151O0().m31167jk(), m31151O0().m31168kk(), new Function2<LinkCheckStatus, LinkCheckStatus, Boolean>() { // from class: sg.bigo.live.produce.publish.addlink.PersonalAddLinkViewComp$initVM$3
512:             {

### `sg/bigo/live/produce/publish/addlink/PublishAddLinkViewModel$onTitleInput$1.java`

...
101:         }
102:         LinkCheckResult linkCheckResult = (LinkCheckResult) obj;
103:         int i2 = C11050z.f31328z[linkCheckResult.ordinal()];
104:         if (i2 == 1) {
105:             linkCheckStatus = LinkCheckStatus.PASSED;
106:             linkCheckStatus.setResCode(linkCheckResult.getResCode());
107:         } else {
108:             if (i2 != 2) {
109:                 if (i2 == 3) {
110:                     linkCheckStatus2 = LinkCheckStatus.NETWORK_UNAVAILABLE;
111:                 } else {
112:                     if (i2 != 4) {
...
116:                 }
117:                 othVar.postValue(linkCheckStatus2);
118:                 return Unit.z;
119:             }
120:             linkCheckStatus = LinkCheckStatus.FAILED;
121:             linkCheckStatus.setResCode(linkCheckResult.getResCode());
122:         }
123:         linkCheckStatus2 = linkCheckStatus;
124:         othVar.postValue(linkCheckStatus2);
125:         return Unit.z;
126:     }
127: }

### `sg/bigo/live/produce/publish/addlink/PublishAddLinkViewModel$onUrlFinalCheck$1.java`

...
102:         }
103:         LinkCheckResult linkCheckResult = (LinkCheckResult) obj;
104:         int i2 = C11051z.f31329z[linkCheckResult.ordinal()];
105:         if (i2 == 1) {
106:             linkCheckStatus = LinkCheckStatus.PASSED;
107:             linkCheckStatus.setResCode(linkCheckResult.getResCode());
108:         } else {
109:             if (i2 != 2) {
110:                 if (i2 == 3) {
111:                     linkCheckStatus2 = LinkCheckStatus.NETWORK_UNAVAILABLE;
112:                 } else {
113:                     if (i2 != 4) {
...
120:                     this.this$0.f31323v.postValue(linkCheckStatus2);
121:                 }
122:                 return Unit.z;
123:             }
124:             linkCheckStatus = LinkCheckStatus.FAILED;
125:             linkCheckStatus.setResCode(linkCheckResult.getResCode());
126:         }
127:         linkCheckStatus2 = linkCheckStatus;
128:         if (TextUtils.equals(str, this.this$0.m31158bk())) {
129:         }
130:         return Unit.z;
131:     }

### `sg/bigo/live/produce/publish/addlink/PublishAddLinkViewModel$onUrlInput$1.java`

...
102:         }
103:         LinkCheckResult linkCheckResult = (LinkCheckResult) obj;
104:         int i2 = C11052z.f31330z[linkCheckResult.ordinal()];
105:         if (i2 == 1) {
106:             linkCheckStatus = LinkCheckStatus.PASSED;
107:             linkCheckStatus.setResCode(linkCheckResult.getResCode());
108:         } else {
109:             if (i2 != 2) {
110:                 if (i2 == 3) {
111:                     linkCheckStatus2 = LinkCheckStatus.NETWORK_UNAVAILABLE;
112:                 } else {
113:                     if (i2 != 4) {
...
119:                     this.this$0.f31325x.postValue(linkCheckStatus2);
120:                 }
121:                 return Unit.z;
122:             }
123:             linkCheckStatus = LinkCheckStatus.FAILED;
124:             linkCheckStatus.setResCode(linkCheckResult.getResCode());
125:         }
126:         linkCheckStatus2 = linkCheckStatus;
127:         if (TextUtils.equals(str, this.this$0.m31158bk())) {
128:         }
129:         return Unit.z;
130:     }

### `sg/bigo/live/produce/publish/hashtag/p042ai/C11208z.java`

...
87:                 Integer num2 = getAiHashtagResponse2 == null ? new Integer(getAiHashtagResponse2.getResCode()) : null;
88:                 getAiHashtagResponse = (GetAiHashtag.GetAiHashtagResponse) xb2.z(zVar);
89:                 if (getAiHashtagResponse != null && (topicsOrBuilderList = getAiHashtagResponse.getTopicsOrBuilderList()) != null) {
90:                     num = new Integer(topicsOrBuilderList.size());
91:                 }
92:                 hrp.u("AIHashTag_AIHashTagRepository", "sendGetAIHashTag, res code: " + num2 + ", size: " + num);
93:                 return zVar;
94:             }
95:             map = (Map) aIHashTagProtoKt$sendGetAIHashTagProto$1.L$1;
96:             list = (List) aIHashTagProtoKt$sendGetAIHashTagProto$1.L$0;
97:             u.y(objZ);
98:         }
...
164:         }
165:         getAiHashtagResponse = (GetAiHashtag.GetAiHashtagResponse) xb2.z(zVar);
166:         if (getAiHashtagResponse != null) {
167:             num = new Integer(topicsOrBuilderList.size());
168:         }
169:         hrp.u("AIHashTag_AIHashTagRepository", "sendGetAIHashTag, res code: " + num2 + ", size: " + num);
170:         return zVar;
171:     }
172: }

### `sg/bigo/live/produce/publish/newpublish/info/PublishVideoInfo.java`

...
108:             coverData.title = str3;
109:         }
110:     }
111: 
112:     public /* synthetic */ PublishVideoInfo(int i, int i2, int i3, byte b, int i4, String str, long j, String str2, int i5, String str3, CoverData coverData, long j2, long j3, ArrayList arrayList, long j4, String str4, String str5, boolean z, PublishLinkData publishLinkData, b6l b6lVar, MediaShareDataUtils.ExtendData extendData, int i6, DefaultConstructorMarker defaultConstructorMarker) {
113:         this((i6 & 1) != 0 ? 0 : i, (i6 & 2) != 0 ? 0 : i2, (i6 & 4) != 0 ? 0 : i3, (i6 & 8) != 0 ? (byte) 0 : b, (i6 & 16) != 0 ? 0 : i4, (i6 & 32) != 0 ? "" : str, (i6 & 64) != 0 ? 0L : j, (i6 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? "" : str2, (i6 & 256) != 0 ? 0 : i5, (i6 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? "" : str3, (i6 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? new CoverData() : coverData, (i6 & 2048) != 0 ? 0L : j2, (i6 & CodedOutputStream.DEFAULT_BUFFE
114:     }
115: 
116:     public final int component1() {
117:         return this.videoType;
118:     }
119: 

### `sg/bigo/live/produce/publish/newpublish/stat/PublishReporterListener.java`

...
420:                 c11263yM31860z6.with("send_protocol_error", 100001);
421:             } else {
422:                 wzo retryInfo7 = publishTaskLocalContext.getRetryInfo();
423:                 int iM53469y4 = retryInfo7 != null ? retryInfo7.m53469y() : 0;
424:                 this.f31903y += iM53469y4;
425:                 c11263yM31860z6.with("send_protocol_error", Integer.valueOf(publishTaskLocalContext.getErrorCode()));
426:                 c11263yM31860z6.with("send_protocol_time", Long.valueOf(SystemClock.elapsedRealtime() - this.f31899u));
427:                 c11263yM31860z6.with("post_id", Long.valueOf(publishTaskLocalContext.getPostId()));
428:                 wzo retryInfo8 = publishTaskLocalContext.getRetryInfo();
429:                 c11263yM31860z6.with("last_retry_error_code", Integer.valueOf(retryInfo8 != null ? retryInfo8.m53470z() : 0));
430:                 c11263yM31860z6.with("retry_count", Integer.valueOf(iM53469y4));
431:             }

### `sg/bigo/live/produce/publish/newpublish/task/UploadVideoTaskLocalContext.java`

...
82:         this.curPolicyStartMillis = -1L;
83:         this.curDoneMillis = -1L;
84:     }
85: 
86:     public /* synthetic */ UploadVideoTaskLocalContext(long j, int i, long j2, boolean z, int i2, boolean z2, int i3, int i4, wzo wzoVar, int i5, long j3, List list, Map map, Map map2, Map map3, int i6, DefaultConstructorMarker defaultConstructorMarker) {
87:         this((i6 & 1) != 0 ? 0L : j, (i6 & 2) != 0 ? -1 : i, (i6 & 4) == 0 ? j2 : 0L, (i6 & 8) != 0 ? true : z, (i6 & 16) != 0 ? 0 : i2, (i6 & 32) == 0 ? z2 : true, (i6 & 64) != 0 ? 0 : i3, (i6 & UserVerificationMethods.USER_VERIFY_PATTERN) == 0 ? i4 : -1, (i6 & 256) != 0 ? null : wzoVar, (i6 & UserVerificationMethods.USER_VERIFY_NONE) == 0 ? i5 : 0, (i6 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? -1L : j3, (i6 & 2048) != 0 ? new ArrayList() : list, (i6 & CodedOutputStream.DEFAULT_BUFFER_S
88:     }
89: 
90:     public final long component1() {
91:         return this.uploadVideoTaskId;
92:     }
93: 

### `sg/bigo/live/produce/record/cutme/album/video/viewmodel/AbstractC11611x.java`

...
219:         private final int f32947z;
220: 
221:         /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
222:         public j(int i, int i2, long j, long j2, @NotNull String str) {
223:             super("ReportClipProcess", null);
224:             Intrinsics.checkNotNullParameter(str, "errorCode");
225:             this.f32947z = i;
226:             this.f32946y = i2;
227:             this.f32945x = j;
228:             this.f32944w = j2;
229:             this.f32943v = str;
230:         }

### `sg/bigo/live/produce/record/cutme/clip/viewmodel/AbstractC11669z.java`

...
34:         private final int f33147z;
35: 
36:         /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
37:         public a(int i, int i2, long j, long j2, @NotNull String str) {
38:             super("ReportClipProcess", null);
39:             Intrinsics.checkNotNullParameter(str, "errorCode");
40:             this.f33147z = i;
41:             this.f33146y = i2;
42:             this.f33145x = j;
43:             this.f33144w = j2;
44:             this.f33143v = str;
45:         }

### `sg/bigo/live/produce/record/cutme/clip/viewmodel/CutMeClipViewModelImpl.java`

...
133:         }));
134:     }
135: 
136:     /* renamed from: Zj */
137:     public static void m33442Zj(int i, int i2, long j, long j2, String str, CutMeClipViewModelImpl cutMeClipViewModelImpl) {
138:         Intrinsics.checkNotNullParameter(str, "$errorCode");
139:         Intrinsics.checkNotNullParameter(cutMeClipViewModelImpl, "this$0");
140:         cutMeClipViewModelImpl.f33118n.b(new ReportData(i, i2, j, j2, str));
141:     }
142: 
143:     /* renamed from: ak */
144:     public static void m33443ak(CutMeClipViewModelImpl cutMeClipViewModelImpl, ClipImageResult clipImageResult) {

### `sg/bigo/live/produce/record/cutme/clip/viewmodel/ReportData.java`

...
42:     public ReportData() {
43:         this(0, 0, 0L, 0L, null, 31, null);
44:     }
45: 
46:     public ReportData(int i, int i2, long j, long j2, @NotNull String str) {
47:         Intrinsics.checkNotNullParameter(str, "errorCode");
48:         this.report = i;
49:         this.process = i2;
50:         this.time = j;
51:         this.fileSize = j2;
52:         this.errorCode = str;
53:     }
...
111:         return this.errorCode;
112:     }
113: 
114:     @NotNull
115:     public final ReportData copy(int i, int i2, long j, long j2, @NotNull String str) {
116:         Intrinsics.checkNotNullParameter(str, "errorCode");
117:         return new ReportData(i, i2, j, j2, str);
118:     }
119: 
120:     @Override // android.os.Parcelable
121:     public int describeContents() {
122:         return 0;

### `sg/bigo/live/produce/record/viewmodel/VenusInteractionViewModelImpl.java`

...
244:                             strQc = dhbVarG.Qc();
245:                         } catch (RemoteException unused) {
246:                         }
247:                     }
248:                     if (strQc != null) {
249:                         jSONObject2.put("birthday", strQc);
250:                     }
251:                     jSONObject = jSONObject2;
252:                 } else if (i3 != 4) {
253:                     hrp.x("StickerSensors", "ignore request type " + request_typeM35409w + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
254:                 } else {
255:                     jSONObject = new JSONObject();

### `sg/bigo/live/produce/text/component/TextEditFunctionComponent.java`

...
463:                 invoke((PublishErrorCode) obj);
464:                 return Unit.z;
465:             }
466: 
467:             public final void invoke(@NotNull PublishErrorCode publishErrorCode) {
468:                 Intrinsics.checkNotNullParameter(publishErrorCode, "it");
469:             }
470:         }, new Function0<Unit>() { // from class: sg.bigo.live.produce.text.component.TextEditFunctionComponent$publish$4
471:             {
472:                 super(0);
473:             }
474: 

### `sg/bigo/live/search/SearchActivity.java`

...
513:         }
514:         this.f35108g0.getClass();
515:         if (sg.bigo.live.storage.x.c()) {
516:             int i = oc9.e;
517:             String strO = Utils.o(gn0.w(), false);
518:             Intrinsics.checkNotNullExpressionValue(strO, "getLocationCountryCode(...)");
519:             Locale locale = Locale.ENGLISH;
520:             Intrinsics.checkNotNullExpressionValue(locale, "ENGLISH");
521:             String upperCase = strO.toUpperCase(locale);
522:             Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
523:             if (!oc9.b(upperCase)) {
524:                 b.c(901, gn0.v());

### `sg/bigo/live/search/SearchTopBarViewComponentV2.java`

...
148:     }
149: 
150:     protected final void onCreate() {
151:         super.onCreate();
152:         AppCompatImageView appCompatImageView = ((bmd) this.f35134c.getValue()).x;
153:         Intrinsics.checkNotNullExpressionValue(appCompatImageView, "icScanQrCode");
154:         appCompatImageView.setOnClickListener(new ViewOnClickListenerC12230y(appCompatImageView, 200L, this));
155:     }
156: }

### `sg/bigo/live/search/util/TopSearchInfoUtils.java`

...
166:             }
167:             C10764z.m29909A().f41190m7.m40688a(z);
168:             return new wb2.y(Boolean.valueOf(z));
169:         }
170:         hrp.x("TopSearchInfoUtils", "checkUserActiveInSearching failed, " + yVar.z());
171:         zVar = new wb2.z(new Throwable("checkUserActiveInSearching failed, code:" + ((gli) yVar.z()).x()));
172:         return zVar;
173:     }
174: }

### `sg/bigo/maillogin/bind/AbstractC12524z.java`

...
23:         private final EmailBusinessType f35904z;
24: 
25:         /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
26:         public y(@NotNull EmailBusinessType emailBusinessType, @NotNull String str) {
27:             super("getMailPinCode", null);
28:             Intrinsics.checkNotNullParameter(emailBusinessType, "businessType");
29:             Intrinsics.checkNotNullParameter(str, "email");
30:             this.f35904z = emailBusinessType;
31:             this.f35903y = str;
32:         }
33: 
34:         public final boolean equals(@Nullable Object obj) {
35:             if (this == obj) {
...
88:         private final EmailBusinessType f35909z;
89: 
90:         /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
91:         public z(@NotNull EmailBusinessType emailBusinessType, @NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4) {
92:             super("bind", null);
93:             Intrinsics.checkNotNullParameter(emailBusinessType, "businessType");
94:             Intrinsics.checkNotNullParameter(str, "email");
95:             Intrinsics.checkNotNullParameter(str2, "pinCode");
96:             this.f35909z = emailBusinessType;
97:             this.f35908y = str;
98:             this.f35907x = str2;
99:             this.f35906w = str3;
100:             this.f35905v = str4;
101:         }

### `sg/bigo/maillogin/bind/MailBindActivity.java`

...
827:                 Selection.setSelection(ixfVar4.f45926b.getText(), iJ);
828:             }
829:         });
830:         EmailSuffixView emailSuffixView = ixfVar4.f45932i;
831:         emailSuffixView.getRecyclerView().setAdapter(yVar);
832:         Intrinsics.checkNotNullExpressionValue(emailSuffixView, "viewEmailSuffix");
833:         emailSuffixView.v(this, this, false);
834:         ixfVar4.f45926b.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: video.like.rvf
835:             @Override // android.view.View.OnFocusChangeListener
836:             public final void onFocusChange(View view, boolean z) {
837:                 int i = MailBindActivity.f35873s0;
838:                 ixf ixfVar5 = ixfVar4;

### `sg/bigo/maillogin/pwdLogin/AbstractC12553w.java`

...
118:         @NotNull
119:         private final u29 f35955z;
120: 
121:         /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
122:         public y(@NotNull u29 u29Var) {
123:             super("ForgetPasswordPageSendPincode", null);
124:             Intrinsics.checkNotNullParameter(u29Var, "params");
125:             this.f35955z = u29Var;
126:         }
127: 
128:         @NotNull
129:         /* renamed from: y */

### `sg/bigo/maillogin/pwdLogin/MailPasswordLoginFragment.java`

...
48: import m.x.common.utils.Utils;
49: import material.core.DialogAction;
50: import material.core.MaterialDialog;
51: import org.jetbrains.annotations.NotNull;
52: import org.jetbrains.annotations.Nullable;
53: import sg.bigo.likee.login.EMailVerifyCodeEntrance;
54: import sg.bigo.live.accountAuth.LoginForwardInterseptor;
55: import sg.bigo.live.accountAuth.h0;
56: import sg.bigo.live.config.CloudSettingsConsumer;
57: import sg.bigo.live.login.EmailSuffixView;
58: import sg.bigo.live.pref.C10764z;
59: import sg.bigo.live.setting.account.AccountDeletingDialog;
60: import sg.bigo.live.setting.multiaccount.AccountSwitcher;
61: import sg.bigo.live.util._ConstraintLayout;
62: import sg.bigo.maillogin.pwdLogin.AbstractC12553w;
63: import sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment;
64: import sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity;
65: import sg.bigo.uicomponent.dialog.property.ButtonType;
66: import sg.bigo.uicomponent.dialog.view.CommonDialog;
67: import video.like.a92;
68: import video.like.bxd;
69: import video.like.c8m;
70: import video.like.cg5;
...
410:         }
411:     }
412: 
413:     private final void goToVerifyPage(r29 r29Var) {
414:         Intent intent = new Intent((Context) getActivity(), (Class<?>) MailPinCodeVerifyActivity.class);
415:         intent.putExtra("entrance", (r29Var.m49214x() ? EMailVerifyCodeEntrance.OPERATION_LOGIN_PIN_CODE : EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE).getEntrance());
416:         intent.putExtra("mail", r29Var.m49216z());
417:         intent.putExtra(ChatHistoryFragment.SOURCE_FROM, 0);
418:         FragmentActivity activity = getActivity();
419:         if (activity != null) {
420:             activity.startActivity(intent);
421:         }
...
467:                     mxfVar.f49761u.setText(((Object) string.subSequence(0, iJ)) + str);
468:                     Selection.setSelection(mxfVar.f49761u.getText(), iJ);
469:                 }
470:             });
471:             emailSuffixView.getRecyclerView().setAdapter(yVar);
472:             Intrinsics.checkNotNullExpressionValue(emailSuffixView, "viewEmailSuffix");
473:             emailSuffixView.v(getContext(), getActivity(), false);
474:             C12546x c12546x = new C12546x(mxfVar);
475:             EditText editText = mxfVar.f49761u;
476:             editText.addTextChangedListener(c12546x);
477:             editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: video.like.rwf
478:                 @Override // android.view.View.OnFocusChangeListener

### `sg/bigo/maillogin/verifycode/C12566u.java`

...
1: package sg.bigo.maillogin.verifycode;
2: 
3: import android.view.View;
4: import kotlin.jvm.internal.Intrinsics;
5: import org.jetbrains.annotations.Nullable;
6: import sg.bigo.likee.login.EMailVerifyCodeEntrance;
7: import video.like.enf;
8: import video.like.n5i;
9: 
10: /* renamed from: sg.bigo.maillogin.verifycode.u */
11: /* loaded from: /tmp/likee-dex/classes13.dex */
12: public final class C12566u extends n5i {
13: 
14:     /* renamed from: x */
15:     final /* synthetic */ MailPinCodeVerifyActivity f35996x;
16: 
17:     /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
18:     C12566u(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
19:         super(1000L);
20:         this.f35996x = mailPinCodeVerifyActivity;
21:     }
22: 
23:     /* renamed from: z */
24:     public final void m36866z(@Nullable View view) {
25:         MailPinCodeVerifyActivity mailPinCodeVerifyActivity = this.f35996x;
26:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance = mailPinCodeVerifyActivity.f35975h0;
27:         if (eMailVerifyCodeEntrance == null) {
28:             Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
29:             eMailVerifyCodeEntrance = null;
30:         }
31:         enf enfVarY = enf.y();
32:         enfVarY.o("verify_page_source", eMailVerifyCodeEntrance != null ? Integer.valueOf(eMailVerifyCodeEntrance.getEntrance()).toString() : null);
33:         Intrinsics.checkNotNullExpressionValue(enfVarY, "setParam(...)");
34:         enfVarY.w(370);
35:         MailPinCodeVerifyActivity.m36860zj(mailPinCodeVerifyActivity);
36:     }
37: }

### `sg/bigo/maillogin/verifycode/C12567v.java`

...
1: package sg.bigo.maillogin.verifycode;
2: 
3: import android.view.View;
4: import com.yy.iheima.widget.dialog.MailLoginVerifyHintHalfDialog;
5: import kotlin.jvm.internal.Intrinsics;
6: import org.jetbrains.annotations.Nullable;
7: import sg.bigo.likee.login.EMailVerifyCodeEntrance;
8: import video.like.enf;
9: import video.like.n5i;
10: 
11: /* renamed from: sg.bigo.maillogin.verifycode.v */
12: /* loaded from: /tmp/likee-dex/classes13.dex */
13: public final class C12567v extends n5i {
14: 
15:     /* renamed from: x */
16:     final /* synthetic */ MailPinCodeVerifyActivity f35997x;
17: 
18:     /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
19:     C12567v(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
20:         super(1000L);
21:         this.f35997x = mailPinCodeVerifyActivity;
22:     }
23: 
24:     /* renamed from: z */
25:     public final void m36867z(@Nullable View view) {
26:         MailLoginVerifyHintHalfDialog mailLoginVerifyHintHalfDialog;
27:         MailPinCodeVerifyActivity mailPinCodeVerifyActivity = this.f35997x;
28:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance = mailPinCodeVerifyActivity.f35975h0;
29:         if (eMailVerifyCodeEntrance == null) {
30:             Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
31:             eMailVerifyCodeEntrance = null;
32:         }
33:         enf enfVarY = enf.y();
34:         enfVarY.o("verify_page_source", eMailVerifyCodeEntrance != null ? Integer.valueOf(eMailVerifyCodeEntrance.getEntrance()).toString() : null);
35:         Intrinsics.checkNotNullExpressionValue(enfVarY, "setParam(...)");
36:         enfVarY.w(387);
37:         if (mailPinCodeVerifyActivity.f35988u0 == null) {
38:             mailPinCodeVerifyActivity.f35988u0 = new MailLoginVerifyHintHalfDialog();
39:         }
40:         MailLoginVerifyHintHalfDialog mailLoginVerifyHintHalfDialog2 = mailPinCodeVerifyActivity.f35988u0;
41:         if (mailLoginVerifyHintHalfDialog2 == null || mailLoginVerifyHintHalfDialog2.isAdded() || (mailLoginVerifyHintHalfDialog = mailPinCodeVerifyActivity.f35988u0) == null) {
42:             return;
43:         }
44:         mailLoginVerifyHintHalfDialog.show(mailPinCodeVerifyActivity.getSupportFragmentManager(), "MailPinCodeVerifyActivity");
45:     }
46: }

### `sg/bigo/maillogin/verifycode/C12568w.java`

...
1: package sg.bigo.maillogin.verifycode;
2: 
3: import android.text.Editable;
4: import android.text.TextWatcher;
5: import kotlin.jvm.internal.Intrinsics;
6: import org.jetbrains.annotations.NotNull;
7: 
8: /* renamed from: sg.bigo.maillogin.verifycode.w */
9: /* loaded from: /tmp/likee-dex/classes13.dex */
10: public final class C12568w implements TextWatcher {
11: 
12:     /* renamed from: z */
13:     final /* synthetic */ MailPinCodeVerifyActivity f35998z;
14: 
15:     C12568w(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
16:         this.f35998z = mailPinCodeVerifyActivity;
17:     }
18: 
19:     @Override // android.text.TextWatcher
20:     public final void afterTextChanged(@NotNull Editable editable) throws NumberFormatException {
21:         Intrinsics.checkNotNullParameter(editable, "s");
22:         int length = editable.length();
23:         MailPinCodeVerifyActivity mailPinCodeVerifyActivity = this.f35998z;
24:         if (length == 6) {
25:             mailPinCodeVerifyActivity.m36845Kj();
26:         }
27:         mailPinCodeVerifyActivity.f35986s0 = true;
28:     }
29: 

### `sg/bigo/maillogin/verifycode/C12569x.java`

...
1: package sg.bigo.maillogin.verifycode;
2: 
3: import android.content.DialogInterface;
4: import android.os.IBinder;
5: import com.yy.iheima.CompatBaseActivity;
6: import java.util.HashMap;
7: import material.core.MaterialDialog;
8: import org.jetbrains.annotations.Nullable;
9: import video.like.dqa;
10: import video.like.p6m;
11: import video.like.pkp;
12: 
13: /* renamed from: sg.bigo.maillogin.verifycode.x */
14: /* loaded from: /tmp/likee-dex/classes13.dex */
15: public final class C12569x implements dqa {
16: 
17:     /* renamed from: z */
18:     final /* synthetic */ MailPinCodeVerifyActivity f35999z;
19: 
20:     C12569x(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
21:         this.f35999z = mailPinCodeVerifyActivity;
22:     }
23: 
24:     /* renamed from: T0 */
25:     public final void m36868T0(int i) {
26:         CompatBaseActivity compatBaseActivity = this.f35999z;

### `sg/bigo/maillogin/verifycode/C12570y.java`

...
1: package sg.bigo.maillogin.verifycode;
2: 
3: import java.util.Map;
4: import kotlin.jvm.internal.Intrinsics;
5: import org.jetbrains.annotations.NotNull;
6: import video.like.wf3;
7: import video.like.yio;
8: 
9: /* renamed from: sg.bigo.maillogin.verifycode.y */
10: /* loaded from: /tmp/likee-dex/classes13.dex */
11: public final class C12570y implements wf3.a {
12: 
13:     /* renamed from: v */
14:     final /* synthetic */ Map<Object, Object> f36000v;
15: 

### `sg/bigo/maillogin/verifycode/C12571z.java`

...
1: package sg.bigo.maillogin.verifycode;
2: 
3: import android.os.IBinder;
4: import android.os.RemoteException;
5: import org.jetbrains.annotations.Nullable;
6: import sg.bigo.likee.login.EMailVerifyCodeEntrance;
7: import video.like.o7b;
8: 
9: /* renamed from: sg.bigo.maillogin.verifycode.z */
10: /* loaded from: /tmp/likee-dex/classes13.dex */
11: public final class C12571z implements o7b {
12: 
13:     /* renamed from: z */
14:     final /* synthetic */ MailLoginHelper f36005z;
15: 
...
22:         return null;
23:     }
24: 
25:     public final void onOpFailed(int i) throws RemoteException {
26:         MailLoginHelper mailLoginHelper = this.f36005z;
27:         if (mailLoginHelper.f35968z.mo36865k() == EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE || mailLoginHelper.f35968z.mo36865k() == EMailVerifyCodeEntrance.OPERATION_LOGIN_PIN_CODE) {
28:             MailLoginHelper.m36827y(mailLoginHelper);
29:         }
30:     }
31: 
32:     /* renamed from: w */
33:     public final void m36870w() throws RemoteException {
34:         MailLoginHelper mailLoginHelper = this.f36005z;
35:         if (mailLoginHelper.f35968z.mo36865k() == EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE || mailLoginHelper.f35968z.mo36865k() == EMailVerifyCodeEntrance.OPERATION_LOGIN_PIN_CODE) {
36:             MailLoginHelper.m36827y(mailLoginHelper);
37:         }
38:     }
39: }

### `sg/bigo/maillogin/verifycode/MailLoginHelper.java`

...
1: package sg.bigo.maillogin.verifycode;
2: 
3: import android.os.Bundle;
4: import android.os.IBinder;
5: import android.text.TextUtils;
6: import android.view.View;
7: import androidx.fragment.app.FragmentManager;
...
20: import kotlin.jvm.internal.DefaultConstructorMarker;
21: import kotlin.jvm.internal.Intrinsics;
22: import m.x.common.utils.Utils;
23: import org.jetbrains.annotations.NotNull;
24: import org.jetbrains.annotations.Nullable;
25: import sg.bigo.likee.login.EMailVerifyCodeEntrance;
26: import sg.bigo.live.accountAuth.LoginForwardInterseptor;
27: import sg.bigo.live.accountAuth.h0;
28: import sg.bigo.live.login.b;
29: import sg.bigo.live.pref.C10764z;
30: import sg.bigo.live.setting.account.AccountDeletingDialog;
31: import sg.bigo.live.setting.multiaccount.AccountSwitcher;
...
61: 
62:     /* renamed from: z */
63:     @NotNull
64:     private final vca f35968z;
65: 
66:     /* renamed from: sg.bigo.maillogin.verifycode.MailLoginHelper$w */
67:     public static final class C12557w implements zua {
68: 
69:         /* renamed from: y */
70:         final /* synthetic */ short f35969y;
71: 
72:         C12557w(short s2) {
...
99:                 return;
100:             }
101:             mailLoginHelper.f35967y.S0();
102:             long jCurrentTimeMillis = (System.currentTimeMillis() - mailLoginHelper.f35968z.mo36862H0()) / 1000;
103:             enf enfVarY = enf.y();
104:             EMailVerifyCodeEntrance eMailVerifyCodeEntranceMo36865k = mailLoginHelper.f35968z.mo36865k();
105:             Intrinsics.checkNotNullParameter(eMailVerifyCodeEntranceMo36865k, "entrance");
106:             int i = k3m.f47167z[eMailVerifyCodeEntranceMo36865k.ordinal()];
107:             int i2 = 1;
108:             if (i != 1) {
109:                 if (i != 2) {
110:                     i2 = 3;
111:                     if (i == 3) {
112:                         i2 = 2;
...
136:         /* renamed from: z4 */
137:         public final void m36833z4() {
138:         }
139:     }
140: 
141:     /* renamed from: sg.bigo.maillogin.verifycode.MailLoginHelper$x */
142:     public static final class C12558x implements AccountDeletingDialog.y {
143: 
144:         /* renamed from: y */
145:         final /* synthetic */ short f35971y;
146: 
147:         C12558x(short s2) {
...
152:         public final void m36834z() {
153:             MailLoginHelper.this.m36823b((short) (this.f35971y | 64));
154:         }
155:     }
156: 
157:     /* renamed from: sg.bigo.maillogin.verifycode.MailLoginHelper$y */
158:     public static final class C12559y implements a92 {
159:         C12559y() {
160:         }
161: 
162:         @Override // video.like.a92
163:         /* renamed from: z */
164:         public final void mo15602z() {
165:             MailLoginHelper.this.f35967y.finish();
166:         }
167:     }
168: 
169:     /* renamed from: sg.bigo.maillogin.verifycode.MailLoginHelper$z */
170:     public static final class C12560z {
171:         public C12560z(DefaultConstructorMarker defaultConstructorMarker) {
172:         }
173:     }
174: 
175:     static {
...
248:                     slfVar.m50377i(String.valueOf(sf3Var.m50261e()));
249:                     slfVar.m50376h(sf3Var.m50265w());
250:                     slfVar.m50375g(new C12559y());
251:                     slfVar.m50383z().show(compatBaseActivity);
252:                 } else {
253:                     hrp.x("USER_COMPLAIN", "checkPinCodeForLogin : parseJson success : " + sf3Var);
254:                     pkp.w(p6m.z(i, compatBaseActivity), 1);
255:                 }
256:             } catch (Exception unused) {
257:                 tjf.x("USER_COMPLAIN", "checkPinCodeForLogin : parseJson fail");
258:                 pkp.w(p6m.z(i, compatBaseActivity), 1);
259:             }
260:         } else if (i == 421) {
261:             NonormalDeviceVerifyChannelActivity.z zVar = NonormalDeviceVerifyChannelActivity.l0;
262:             Map<Object, Object> map2 = map == null ? null : map;
263:             zVar.getClass();
264:             NonormalDeviceVerifyChannelActivity.z.z(compatBaseActivity, str2, map2);
265:         } else if (i != 426) {
266:             if (i == 463) {
267:                 CommonDialog commonDialogY = sg.bigo.uicomponent.dialog.z.y(this.f35967y, (CharSequence) null, str, (View) null, (_ConstraintLayout) null, CollectionsKt.S(new Pair(ButtonType.MATERIAL_STRONG_RED, c8m.d(2131892349))), (cg5) null, ui9.m51697c(new Function1<dzd, Unit>() { // from class: sg.bigo.maillogin.verifycode.MailLoginHelper$onOpFailed$3
268:                     public /* bridge */ /* synthetic */ Object invoke(Object obj) {
269:                         invoke((dzd) obj);
270:                         return Unit.z;
271:                     }
272: 
273:                     public final void invoke(@NotNull dzd dzdVar) {
274:                         Intrinsics.checkNotNullParameter(dzdVar, "$this$likeeDialogStyle");
275:                         dzdVar.d();
276:                     }
277:                 }), new Function0<Unit>() { // from class: sg.bigo.maillogin.verifycode.MailLoginHelper$onOpFailed$4
278:                     public /* bridge */ /* synthetic */ Object invoke() {
279:                         m59824invoke();
280:                         return Unit.z;
281:                     }
282: 
283:                     /* renamed from: invoke, reason: collision with other method in class */
284:                     public final void m59824invoke() {
285:                     }
286:                 }, new Function2<Integer, Pair<? extends ButtonType, ? extends CharSequence>, Boolean>() { // from class: sg.bigo.maillogin.verifycode.MailLoginHelper$onOpFailed$5
287:                     @NotNull
288:                     public final Boolean invoke(int i2, @NotNull Pair<? extends ButtonType, ? extends CharSequence> pair) {
289:                         Intrinsics.checkNotNullParameter(pair, "<anonymous parameter 1>");
290:                         return Boolean.TRUE;
291:                     }
292: 

### `sg/bigo/maillogin/verifycode/MailPinCodeVerifyActivity.java`

...
1: package sg.bigo.maillogin.verifycode;
2: 
3: import android.content.DialogInterface;
4: import android.content.Intent;
5: import android.os.Bundle;
6: import android.os.CountDownTimer;
7: import android.os.SystemClock;
...
28: import kotlin.jvm.internal.Intrinsics;
29: import material.core.DialogAction;
30: import material.core.MaterialDialog;
31: import org.jetbrains.annotations.NotNull;
32: import org.jetbrains.annotations.Nullable;
33: import sg.bigo.likee.login.EMailVerifyCodeEntrance;
34: import sg.bigo.likee.login.EmailBusinessType;
35: import sg.bigo.live.bigostat.info.shortvideo.LikeBaseReporter;
36: import sg.bigo.live.login.b;
37: import sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity;
38: import video.like.c8m;
39: import video.like.enf;
40: import video.like.h9k;
41: import video.like.ktd;
42: import video.like.kxf;
43: import video.like.nxl;
...
57: 
58:     /* renamed from: g0 */
59:     private kxf f35974g0;
60: 
61:     /* renamed from: h0 */
62:     private EMailVerifyCodeEntrance f35975h0;
63: 
64:     /* renamed from: i0 */
65:     @Nullable
66:     private h9k f35976i0;
67: 
68:     /* renamed from: j0 */
...
118: 
119:     /* renamed from: x0 */
120:     @NotNull
121:     private final h9k.y f35991x0 = new C12563x();
122: 
123:     /* renamed from: sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity$v */
124:     public static final class CountDownTimerC12561v extends CountDownTimer {
125:         CountDownTimerC12561v() {
126:             super(120000L, 1000L);
127:         }
128: 
129:         @Override // android.os.CountDownTimer
130:         public final void onFinish() {
131:             MailLoginVerifyHintHalfDialog mailLoginVerifyHintHalfDialog;
132:             EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE;
133:             MailPinCodeVerifyActivity mailPinCodeVerifyActivity = MailPinCodeVerifyActivity.this;
134:             EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = mailPinCodeVerifyActivity.f35975h0;
135:             EMailVerifyCodeEntrance eMailVerifyCodeEntrance3 = null;
136:             if (eMailVerifyCodeEntrance2 == null) {
137:                 Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
138:                 eMailVerifyCodeEntrance2 = null;
139:             }
140:             if (eMailVerifyCodeEntrance != eMailVerifyCodeEntrance2) {
141:                 EMailVerifyCodeEntrance eMailVerifyCodeEntrance4 = EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE;
142:                 EMailVerifyCodeEntrance eMailVerifyCodeEntrance5 = mailPinCodeVerifyActivity.f35975h0;
143:                 if (eMailVerifyCodeEntrance5 == null) {
144:                     Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
145:                 } else {
146:                     eMailVerifyCodeEntrance3 = eMailVerifyCodeEntrance5;
147:                 }
148:                 if (eMailVerifyCodeEntrance4 != eMailVerifyCodeEntrance3) {
149:                     return;
150:                 }
151:             }
152:             if (mailPinCodeVerifyActivity.f35989v0) {
153:                 return;
154:             }
155:             if (mailPinCodeVerifyActivity.f35988u0 == null || !((mailLoginVerifyHintHalfDialog = mailPinCodeVerifyActivity.f35988u0) == null || mailLoginVerifyHintHalfDialog.isVisible())) {
156:                 wcp wcpVar = mailPinCodeVerifyActivity.f35982o0;
157:                 if (wcpVar != null) {
158:                     wcpVar.m53024c();
159:                 }
160:                 mailPinCodeVerifyActivity.f35989v0 = true;
161:             }
...
164:         @Override // android.os.CountDownTimer
165:         public final void onTick(long j) {
166:         }
167:     }
168: 
169:     /* renamed from: sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity$w */
170:     public static final class C12562w implements vca {
171:         C12562w() {
172:         }
173: 
174:         @Override // video.like.vca
175:         @Nullable
...
185:         }
186: 
187:         @Override // video.like.vca
188:         /* renamed from: I0 */
189:         public final void mo36863I0() {
190:             MailPinCodeVerifyActivity.m36843Ij(MailPinCodeVerifyActivity.this);
191:         }
192: 
193:         @Override // video.like.vca
194:         @Nullable
195:         /* renamed from: J0 */
196:         public final String mo36864J0() {
197:             return MailPinCodeVerifyActivity.m36858xj(MailPinCodeVerifyActivity.this);
198:         }
199: 
200:         @Override // video.like.vca
201:         @NotNull
202:         public final CompatBaseActivity<?> getActivity() {
203:             return MailPinCodeVerifyActivity.this;
...
210:         }
211: 
212:         @Override // video.like.vca
213:         @NotNull
214:         /* renamed from: k */
215:         public final EMailVerifyCodeEntrance mo36865k() {
216:             EMailVerifyCodeEntrance eMailVerifyCodeEntrance = MailPinCodeVerifyActivity.this.f35975h0;
217:             if (eMailVerifyCodeEntrance != null) {
218:                 return eMailVerifyCodeEntrance;
219:             }
220:             Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
221:             return null;
222:         }
223:     }
224: 
225:     /* renamed from: sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity$x */
226:     public static final class C12563x implements h9k.y {
227:         C12563x() {
228:         }
229: 
230:         public final void onFinish() {
231:             MailPinCodeVerifyActivity.this.m36846Lj();
232:         }
233: 
234:         public final void onRemainTime(int i) {
235:             MailPinCodeVerifyActivity.m36842Hj(MailPinCodeVerifyActivity.this, i);
236:         }
237:     }
238: 
239:     /* renamed from: sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity$y */
240:     public /* synthetic */ class C12564y {
241: 
242:         /* renamed from: z */
243:         public static final /* synthetic */ int[] f35995z;
244: 
245:         static {
246:             int[] iArr = new int[EMailVerifyCodeEntrance.values().length];
247:             try {
248:                 iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE.ordinal()] = 1;
249:             } catch (NoSuchFieldError unused) {
250:             }
251:             try {
252:                 iArr[EMailVerifyCodeEntrance.OPERATION_LOGIN_PIN_CODE.ordinal()] = 2;
253:             } catch (NoSuchFieldError unused2) {
254:             }
255:             try {
256:                 iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE.ordinal()] = 3;
257:             } catch (NoSuchFieldError unused3) {
258:             }
259:             try {
260:                 iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_REBIND.ordinal()] = 4;
261:             } catch (NoSuchFieldError unused4) {
262:             }
263:             try {
264:                 iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_ONLY.ordinal()] = 5;
265:             } catch (NoSuchFieldError unused5) {
266:             }
267:             try {
268:                 iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_SET_PASSWORD.ordinal()] = 6;
269:             } catch (NoSuchFieldError unused6) {
270:             }
271:             try {
272:                 iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_RESET_PASSWORD.ordinal()] = 7;
273:             } catch (NoSuchFieldError unused7) {
274:             }
275:             f35995z = iArr;
276:         }
277:     }
278: 
279:     /* renamed from: sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity$z */
280:     public static final class C12565z {
281:         public C12565z(DefaultConstructorMarker defaultConstructorMarker) {
282:         }
283:     }
284: 
285:     static {
286:         new C12565z(null);
287:     }
288: 
289:     /* JADX WARN: Multi-variable type inference failed */
290:     /* renamed from: Hj */
291:     public static final void m36842Hj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity, long j) {
292:         kxf kxfVar = mailPinCodeVerifyActivity.f35974g0;
293:         kxf kxfVar2 = null;
294:         if (kxfVar == null) {
295:             Intrinsics.throwUninitializedPropertyAccessException("binding");
296:             kxfVar = null;
297:         }
...
311:             kxfVar2.f47939b.setText(mailPinCodeVerifyActivity.getString(2131891371, String.valueOf(j)));
312:         }
313:     }
314: 
315:     /* renamed from: Ij */
316:     public static final void m36843Ij(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
317:         h9k h9kVar = mailPinCodeVerifyActivity.f35976i0;
318:         if (h9kVar != null) {
319:             h9kVar.w();
320:         }
321:         h9k h9kVar2 = mailPinCodeVerifyActivity.f35976i0;
322:         if (h9kVar2 != null) {
...
337:                     return;
338:                 }
339:                 return;
340:             }
341:         }
342:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance = this.f35975h0;
343:         if (eMailVerifyCodeEntrance == null) {
344:             Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
345:             eMailVerifyCodeEntrance = null;
346:         }
347:         enf enfVarY = enf.y();
348:         enfVarY.o("verify_page_source", eMailVerifyCodeEntrance != null ? Integer.valueOf(eMailVerifyCodeEntrance.getEntrance()).toString() : null);
349:         Intrinsics.checkNotNullExpressionValue(enfVarY, "setParam(...)");
350:         enfVarY.w(372);
351:         Oi(0, 2131887371, 2131893504, 2131893237, new MaterialDialog.a() { // from class: video.like.gxf
352:             /* renamed from: x */
353:             public final void m42402x(MaterialDialog materialDialog, DialogAction dialogAction) {
354:                 MailPinCodeVerifyActivity.m36852rj(this.f43892z, materialDialog, dialogAction);
...
384:             case 5:
385:             case 6:
386:             case 7:
387:                 s4q s4qVar = this.f35984q0;
388:                 if (s4qVar != null) {
389:                     EMailVerifyCodeEntrance eMailVerifyCodeEntrance = this.f35975h0;
390:                     if (eMailVerifyCodeEntrance == null) {
391:                         Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
392:                         eMailVerifyCodeEntrance = null;
393:                     }
394:                     s4qVar.m50136x(eMailVerifyCodeEntrance);
395:                     break;
396:                 }
397:                 break;
398:         }
399:         int i = this.f35978k0;
400:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f35975h0;
401:         if (eMailVerifyCodeEntrance2 == null) {
402:             Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
403:             eMailVerifyCodeEntrance2 = null;
404:         }
405:         boolean z = this.f35987t0;
406:         Intrinsics.checkNotNullParameter(eMailVerifyCodeEntrance2, "eEntrance");
407:         enf enfVarY = enf.y();
408:         enfVarY.o("verify_page_source", eMailVerifyCodeEntrance2 != null ? Integer.valueOf(eMailVerifyCodeEntrance2.getEntrance()).toString() : null);
409:         Intrinsics.checkNotNullExpressionValue(enfVarY, "setParam(...)");
410:         enfVarY.o("code_fillin_type", z ? "2" : "1");
411:         enfVarY.w(371);
412:         if (i == 1) {
413:             LikeBaseReporter.getInstance(9, uxd.class).with("source", (byte) 1).report();
414:         } else if (i == 2) {
...
447:         }
448:     }
449: 
450:     /* JADX WARN: Multi-variable type inference failed */
451:     /* renamed from: mj */
452:     public static boolean m36847mj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity, EditText editText, int i, KeyEvent keyEvent) throws NumberFormatException {
453:         Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
454:         Intrinsics.checkNotNullParameter(editText, "$pinCodeEt");
455:         Intrinsics.checkNotNullParameter(keyEvent, "event");
456:         if (66 != i || keyEvent.getAction() != 0) {
457:             return false;
458:         }
459:         mailPinCodeVerifyActivity.getClass();
460:         if (editText.getText().length() == 6) {
...
465:         return true;
466:     }
467: 
468:     /* JADX WARN: Multi-variable type inference failed */
469:     /* renamed from: nj */
470:     public static boolean m36848nj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity, EditText editText, int i) throws NumberFormatException {
471:         Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
472:         Intrinsics.checkNotNullParameter(editText, "$pinCodeEt");
473:         if (i != 6) {
474:             return false;
475:         }
476:         mailPinCodeVerifyActivity.getClass();
477:         if (editText.getText().length() == 6) {
478:             mailPinCodeVerifyActivity.m36845Kj();
...
481:         }
482:         return true;
483:     }
484: 
485:     /* renamed from: oj */
486:     public static void m36849oj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
487:         Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
488:         wcp wcpVar = mailPinCodeVerifyActivity.f35982o0;
489:         if (wcpVar != null) {
490:             wcpVar.m53024c();
491:         }
492:     }
493: 
494:     /* renamed from: pj */
495:     public static void m36850pj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
496:         Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
497:         mailPinCodeVerifyActivity.m36844Jj();
498:     }
499: 
500:     /* renamed from: qj */
501:     public static void m36851qj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
502:         Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
503:         mailPinCodeVerifyActivity.m36844Jj();
504:     }
505: 
506:     /* renamed from: rj */
507:     public static void m36852rj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity, MaterialDialog materialDialog, DialogAction dialogAction) {
508:         Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
509:         Intrinsics.checkNotNullParameter(materialDialog, "dialog");
510:         Intrinsics.checkNotNullParameter(dialogAction, "which");
511:         if (dialogAction != DialogAction.NEGATIVE) {
512:             mailPinCodeVerifyActivity.fi();
513:             EMailVerifyCodeEntrance eMailVerifyCodeEntrance = mailPinCodeVerifyActivity.f35975h0;
514:             if (eMailVerifyCodeEntrance == null) {
515:                 Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
516:                 eMailVerifyCodeEntrance = null;
517:             }
518:             enf enfVarY = enf.y();
519:             enfVarY.o("verify_page_source", eMailVerifyCodeEntrance != null ? Integer.valueOf(eMailVerifyCodeEntrance.getEntrance()).toString() : null);
520:             Intrinsics.checkNotNullExpressionValue(enfVarY, "setParam(...)");
521:             enfVarY.w(384);
522:             return;
523:         }
524:         mailPinCodeVerifyActivity.finish();
525:         b.K();
526:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = mailPinCodeVerifyActivity.f35975h0;
527:         if (eMailVerifyCodeEntrance2 == null) {
528:             Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
529:             eMailVerifyCodeEntrance2 = null;
530:         }
531:         enf enfVarY2 = enf.y();
532:         enfVarY2.o("verify_page_source", eMailVerifyCodeEntrance2 != null ? Integer.valueOf(eMailVerifyCodeEntrance2.getEntrance()).toString() : null);
533:         Intrinsics.checkNotNullExpressionValue(enfVarY2, "setParam(...)");
534:         enfVarY2.w(383);
535:     }
536: 
537:     /* renamed from: xj */
538:     public static final String m36858xj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
539:         kxf kxfVar = mailPinCodeVerifyActivity.f35974g0;
540:         if (kxfVar == null) {
541:             Intrinsics.throwUninitializedPropertyAccessException("binding");
542:             kxfVar = null;
543:         }
544:         Object text = kxfVar.f47947y.getText();
...
548:         return text.toString();
549:     }
550: 
551:     /* JADX WARN: Multi-variable type inference failed */
552:     /* renamed from: zj */
553:     public static final void m36860zj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
554:         byte value;
555:         if (TextUtils.isEmpty(mailPinCodeVerifyActivity.f35979l0)) {
556:             String string = mailPinCodeVerifyActivity.getString(2131887368, mailPinCodeVerifyActivity.f35979l0);
557:             Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
558:             pkp.w(string, 1);
559:             return;
560:         }
561:         h9k h9kVar = mailPinCodeVerifyActivity.f35976i0;
562:         if (h9kVar == null) {
563:             return;
564:         }
565:         if (h9kVar.e(PinCodeType.UNKNOWN)) {
566:             pkp.w(mailPinCodeVerifyActivity.getString(2131887373, mailPinCodeVerifyActivity.f35979l0), 1);
567:             return;
568:         }
569:         Enum r0 = mailPinCodeVerifyActivity.f35975h0;
570:         if (r0 == null) {
571:             Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
572:             r0 = null;
...
591:             default:
592:                 value = EmailBusinessType.TYPE_DEFAULT.getValue();
593:                 break;
594:         }
595:         try {
596:             ktd.x(mailPinCodeVerifyActivity.f35979l0, value, new C12569x(mailPinCodeVerifyActivity));
597:         } catch (YYServiceUnboundException unused) {
598:         }
599:     }
600: 
601:     /* JADX WARN: Multi-variable type inference failed */
602:     public final boolean dispatchTouchEvent(@NotNull MotionEvent motionEvent) {
...
615:             if (kxfVar == null) {
616:                 Intrinsics.throwUninitializedPropertyAccessException("binding");
617:                 kxfVar = null;
618:             }
619:             View view = kxfVar.f47942f;
620:             Intrinsics.checkNotNullExpressionValue(view, "vNewUiCodeTouchHotArea");
621:             vmfVar.b(view, motionEvent, currentFocus);
622:         }
623:         return zDispatchTouchEvent;
624:     }
625: 
626:     public final void finish() {

### `sg/bigo/pay/sdk/google/GoogleBilling.java`

...
103:             }
104:             q2kVar.mo15279y(1, "obfuscatedAccountId is null", null);
105:             return null;
106:         }
107:         byte[] bArrDecode = Base64.decode(lp2Var.m45599y(), 0);
108:         Intrinsics.checkExpressionValueIsNotNull(bArrDecode, "Base64.decode(chargePara…rgeToken, Base64.DEFAULT)");
109:         Charset charset = Charsets.UTF_8;
110:         JSONObject jSONObject = new JSONObject(new String(bArrDecode, charset));
111:         String strOptString = jSONObject.optString("token");
112:         jSONObject.optString("signature");
113:         byte[] bArrDecode2 = Base64.decode(strOptString, 0);
114:         Intrinsics.checkExpressionValueIsNotNull(bArrDecode2, "Base64.decode(realToken, Base64.DEFAULT)");
115:         JSONObject jSONObject2 = new JSONObject(new String(bArrDecode2, charset));
116:         pjm.m48159x("chargeToken:" + jSONObject2);
117:         String strOptString2 = jSONObject2.optString("kongHost");
118:         if (strOptString2 == null || strOptString2.length() == 0) {
119:             hlpVar = null;
120:             q2kVar.mo15279y(1, "kongHost is null", null);

### `sg/bigo/uplinksms/AbstractC12617y.java`

...
16:         public w() {
17:             this((short) 0, 1, null);
18:         }
19: 
20:         public w(short s2) {
21:             super("VerifyUplinkSmsPinCode", null);
22:             this.f36112z = s2;
23:         }
24: 
25:         public /* synthetic */ w(short s2, int i, DefaultConstructorMarker defaultConstructorMarker) {
26:             this((i & 1) != 0 ? (short) 0 : s2);
27:         }

### `sg/bigo/uplinksms/C12605a.java`

...
25:         this.f36089y = z;
26:     }
27: 
28:     /* renamed from: Ug */
29:     public final void m36942Ug(int i, int i2) {
30:         hrp.x("UplinkSmsSendViewModelImpl", "getSecurityVerifyPin onGetPinCodeFailed, onOpFailed " + i + ", requiredPincodeType：" + i2);
31:         C12614v c12614v = this.f36090z;
32:         c12614v.emit(c12614v.m36972ak(), new r8q(this.f36089y, i, i2));
33:     }
34: 
35:     @Nullable
36:     public final IBinder asBinder() {
37:         return null;
38:     }
39: 
40:     /* renamed from: c2 */
41:     public final void m36943c2(@Nullable String str, int i, long j, @Nullable String str2, @Nullable String str3, int i2, long j2, @Nullable String str4, @Nullable Map<Object, Object> map) {
42:         hrp.u("UplinkSmsSendViewModelImpl", "getSecurityVerifyPin onGetPinCodeSucceed, SMS template:" + str + ", c_code:" + i + ", requiredPincodeType:" + i2);
43:         boolean z = this.f36089y;
44:         C12614v c12614v = this.f36090z;
45:         if (j2 == 0 || str4 == null || str4.length() == 0) {
46:             c12614v.emit(c12614v.m36972ak(), new r8q(z, 500, i2));
47:             return;
48:         }

### `sg/bigo/uplinksms/C12606b.java`

...
25:         this.f36091y = z;
26:     }
27: 
28:     /* renamed from: Ug */
29:     public final void m36944Ug(int i, int i2) {
30:         hrp.x("UplinkSmsSendViewModelImpl", "getUplinkSmsPinCode onGetPinCodeFailed, onOpFailed " + i + ", requiredPincodeType：" + i2);
31:         C12614v c12614v = this.f36092z;
32:         c12614v.emit(c12614v.m36972ak(), new r8q(this.f36091y, i, i2));
33:     }
34: 
35:     @Nullable
36:     public final IBinder asBinder() {
37:         return null;
38:     }
39: 
40:     /* renamed from: c2 */
41:     public final void m36945c2(@Nullable String str, int i, long j, @Nullable String str2, @Nullable String str3, int i2, long j2, @Nullable String str4, @Nullable Map<Object, Object> map) {
42:         hrp.u("UplinkSmsSendViewModelImpl", "getUplinkSmsPinCode onGetPinCodeSucceed, SMS template:" + str + ", c_code:" + i);
43:         boolean z = this.f36091y;
44:         C12614v c12614v = this.f36092z;
45:         if (j2 == 0 || str4 == null || str4.length() == 0) {
46:             c12614v.emit(c12614v.m36972ak(), new r8q(z, 500, i2));
47:             return;
48:         }

### `sg/bigo/uplinksms/C12611g.java`

...
27:     }
28: 
29:     /* renamed from: Wc */
30:     public final void m36958Wc(int i, boolean z, @Nullable String str, @Nullable String str2, @Nullable Map map) throws RemoteException {
31:         UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl = this.f36099z;
32:         hrp.x("UplinkSmsVerifyViewModelImpl", "handleVerifyPincode fail, reason=" + i + ",data=" + str + ",mOpType=" + uplinkSmsVerifyViewModelImpl.m36935gk().getSendParams().getPhoneVerifyParams().getOpType());
33:         uplinkSmsVerifyViewModelImpl.emit(uplinkSmsVerifyViewModelImpl.m36929bk(), new o8q(i, str, this.f36098y));
34:     }
35: 
36:     @Nullable
37:     public final IBinder asBinder() {
38:         return null;
39:     }
40: 
41:     /* renamed from: f4 */
42:     public final void m36959f4(@Nullable Map<Object, Object> map) throws RemoteException {
43:         UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl = this.f36099z;
44:         hrp.u("UplinkSmsVerifyViewModelImpl", "handleVerifyPincode onOpSuccess");
45:         try {
46:             yk3.P(uplinkSmsVerifyViewModelImpl.m36935gk().getSendParams().getServerPhoneNum());
47:         } catch (YYServiceUnboundException unused) {
48:         }
49:         uplinkSmsVerifyViewModelImpl.emit(uplinkSmsVerifyViewModelImpl.m36930ck(), new p8q(this.f36098y));
50:         uplinkSmsVerifyViewModelImpl.m36932dk().m36946c();

### `sg/bigo/uplinksms/C12613u.java`

...
27:         this.f36102y = z;
28:     }
29: 
30:     /* renamed from: Ug */
31:     public final void m36964Ug(int i, int i2) throws RemoteException {
32:         hrp.x("UplinkSmsSendViewModelImpl", "bindGetPin onOpFailed " + i + ", requiredPincodeType：" + i2);
33:         C12614v c12614v = this.f36103z;
34:         c12614v.emit(c12614v.m36972ak(), new r8q(this.f36102y, i, i2));
35:     }
36: 
37:     @Nullable
38:     public final IBinder asBinder() {

### `sg/bigo/uplinksms/C12614v.java`

...
110:                             wVar2.b(strA);
111:                         } else {
112:                             hrp.u("UplinkSmsSendViewModelImpl", "getSecurityVerifyPin: " + zM36981y);
113:                             boolean zN = sg.bigo.live.login.b.n(gn0.w());
114:                             emit(wVar, Boolean.valueOf(zM36981y));
115:                             ktd.u(m36974ck().getPhoneVerifyParams().getSecurityUid(), m36974ck().getBusinessType(), false, zN, PinCodeType.UPLINK_SMS.getValue(), new C12605a(this, zM36981y));
116:                         }
117:                     } else {
118:                         if (!sph.z(c8m.d(2131891168))) {
119:                             return;
120:                         }
121:                         if (TextUtils.isEmpty(m36974ck().getPhoneWithCountry())) {
122:                             String strA2 = oqh.a(2131888628, new Object[0]);
123:                             Intrinsics.checkNotNullExpressionValue(strA2, "getString(...)");
124:                             wVar2.b(strA2);
125:                         } else {
126:                             hrp.u("UplinkSmsSendViewModelImpl", "getUplinkSmsPinCode: " + zM36981y);
127:                             boolean zN2 = sg.bigo.live.login.b.n(gn0.w());
128:                             emit(wVar, Boolean.valueOf(zM36981y));
129:                             ktd.v(m36974ck().getBusinessType(), PinCodeType.UPLINK_SMS.getValue(), m36974ck().getServerPhoneNum(), new C12606b(this, zM36981y), false, zN2);
130:                         }
131:                     }
132:                 }

### `sg/bigo/uplinksms/UplinkSmsByOtherActivity.java`

...
144:         g96Var.d(zl5.x(22));
145:         g96Var.f(oqh.z(2131099884));
146:         g96Var.b(oqh.z(2131099888));
147:         constraintLayout.setBackground(g96Var.w());
148:         ImageView imageView = c13946noM36912mj.f50478x;
149:         Intrinsics.checkNotNullExpressionValue(imageView, "ivSmsCodeNumCopy");
150:         imageView.setOnClickListener(new s8q(imageView, 200L, this));
151:         ImageView imageView2 = c13946noM36912mj.f50477w;
152:         Intrinsics.checkNotNullExpressionValue(imageView2, "ivSmsPhoneCopy");
153:         imageView2.setOnClickListener(new t8q(imageView2, 200L, this));
154:         ConstraintLayout constraintLayout2 = c13946noM36912mj.f50479y;
155:         Intrinsics.checkNotNullExpressionValue(constraintLayout2, "btnSend");
...
162:         SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
163:         spannableStringBuilder.append((CharSequence) m36913nj().getSendParams().getLocalPhoneNum());
164:         spannableStringBuilder.setSpan(new ForegroundColorSpan(oqh.z(2131099884)), 0, spannableStringBuilder.length(), 18);
165:         m36912mj().f50473c.setText(kxn.z(2131894190, new Object[]{spannableStringBuilder}));
166:         enf enfVarY = enf.y();
167:         enfVarY.o("code_verification_src", String.valueOf(m36913nj().getSendParams().getOpType().toCodeVerificationSrc()));
168:         enfVarY.w(491);
169:     }
170: 
171:     protected final void onDestroy() {
172:         super.onDestroy();
173:     }

### `sg/bigo/uplinksms/UplinkSmsSendDialog.java`

...
175:                 PhoneVerifyChannelChooseActivity.z.z(activity, phoneVerifyParams, statValuePhonePageSource);
176:                 uplinkSmsSendDialog.dismissAllowingStateLoss();
177:                 if (uplinkSmsSendDialog.getParams().isInOtherPage()) {
178:                     if (uplinkSmsSendDialog.getParams().getUplinkState() instanceof UplinkSmsSendDialogState.FAILED) {
179:                         enf enfVarY = enf.y();
180:                         enfVarY.o("code_verification_src", String.valueOf(uplinkSmsSendDialog.getParams().getOpType().toCodeVerificationSrc()));
181:                         enfVarY.w(521);
182:                         return;
183:                     }
184:                     return;
185:                 }
186:                 if (uplinkSmsSendDialog.getParams().getUplinkState() instanceof UplinkSmsSendDialogState.FAILED) {
187:                     enf enfVarY2 = enf.y();
188:                     enfVarY2.o("code_verification_src", String.valueOf(uplinkSmsSendDialog.getParams().getOpType().toCodeVerificationSrc()));
189:                     enfVarY2.w(519);
190:                 } else {
191:                     enf enfVarY3 = enf.y();
192:                     enfVarY3.o("code_verification_src", String.valueOf(uplinkSmsSendDialog.getParams().getOpType().toCodeVerificationSrc()));
193:                     enfVarY3.w(518);
194:                 }
195:             }
196:         }
197:     }
198: 
...
509: 
510:                         /* renamed from: invoke, reason: collision with other method in class */
511:                         public final void m59831invoke() {
512:                             uplinkSmsSendDialog.getPinFailed525Handle(r8qVar);
513:                         }
514:                     }, compatBaseActivity, phoneVerifyParams, pinCodeType);
515:                 }
516:             }
517:         });
518:     }
519: 
520:     private final void initView() {

### `sg/bigo/uplinksms/UplinkSmsVerifyData.java`

...
52:     public static /* synthetic */ UplinkSmsVerifyData copy$default(UplinkSmsVerifyData uplinkSmsVerifyData, UplinkSmsSendParams uplinkSmsSendParams, long j, String str, int i, Object obj) {
53:         if ((i & 1) != 0) {
54:             uplinkSmsSendParams = uplinkSmsVerifyData.sendParams;
55:         }
56:         if ((i & 2) != 0) {
57:             j = uplinkSmsVerifyData.inBoundCode;
58:         }
59:         if ((i & 4) != 0) {
60:             str = uplinkSmsVerifyData.inBoundPhone;
61:         }
62:         return uplinkSmsVerifyData.copy(uplinkSmsSendParams, j, str);
63:     }
...
94:         }
95:         if (!(obj instanceof UplinkSmsVerifyData)) {
96:             return false;
97:         }
98:         UplinkSmsVerifyData uplinkSmsVerifyData = (UplinkSmsVerifyData) obj;
99:         return Intrinsics.areEqual(this.sendParams, uplinkSmsVerifyData.sendParams) && this.inBoundCode == uplinkSmsVerifyData.inBoundCode && Intrinsics.areEqual(this.inBoundPhone, uplinkSmsVerifyData.inBoundPhone);
100:     }
101: 
102:     public final long getInBoundCode() {
103:         return this.inBoundCode;
104:     }
105: 
...
112:     public final UplinkSmsSendParams getSendParams() {
113:         return this.sendParams;
114:     }
115: 
116:     public int hashCode() {
117:         int iHashCode = this.sendParams.hashCode() * 31;
118:         long j = this.inBoundCode;
119:         return ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.inBoundPhone.hashCode();
120:     }
121: 
122:     public final void setInBoundCode(long j) {
123:         this.inBoundCode = j;
...
128:         this.inBoundPhone = str;
129:     }
130: 
131:     @NotNull
132:     public String toString() {
133:         return "UplinkSmsVerifyData(sendParams=" + this.sendParams + ", inBoundCode=" + this.inBoundCode + ", inBoundPhone=" + this.inBoundPhone + ")";
134:     }
135: 
136:     @Override // android.os.Parcelable
137:     public void writeToParcel(@NotNull Parcel parcel, int i) {
138:         Intrinsics.checkNotNullParameter(parcel, "out");
139:         parcel.writeParcelable(this.sendParams, i);

### `sg/bigo/uplinksms/UplinkSmsVerifyDialog.java`

...
91: 
92:     @NotNull
93:     public static final String TAG = "UplinkSmsVerifyDialog";
94:     public static final int TIME_TO_SEND_REQ = 5;
95:     public lod binding;
96:     private int lastCheckPinFailedCode = 500;
97:     public UplinkSmsVerifyData params;
98:     public d9q uplinkSmsVerifyViewModel;
99: 
100:     /* renamed from: sg.bigo.uplinksms.UplinkSmsVerifyDialog$y */
101:     public static final class C12601y implements o7b {
102:         C12601y() {
...
107:             return null;
108:         }
109: 
110:         public final void onOpFailed(int i) throws RemoteException {
111:             UplinkSmsVerifyDialog uplinkSmsVerifyDialog = UplinkSmsVerifyDialog.this;
112:             if (uplinkSmsVerifyDialog.getParams().getSendParams().getOpType() == LoginOperationType.OPERATION_LOGIN_PIN_CODE || uplinkSmsVerifyDialog.getParams().getSendParams().getOpType() == LoginOperationType.SECURITY_VERIFY_BY_CODE) {
113:                 uplinkSmsVerifyDialog.doLoginForward();
114:             }
115:         }
116: 
117:         /* renamed from: w */
118:         public final void m36922w() throws RemoteException {
119:             UplinkSmsVerifyDialog uplinkSmsVerifyDialog = UplinkSmsVerifyDialog.this;
120:             if (uplinkSmsVerifyDialog.getParams().getSendParams().getOpType() == LoginOperationType.OPERATION_LOGIN_PIN_CODE || uplinkSmsVerifyDialog.getParams().getSendParams().getOpType() == LoginOperationType.SECURITY_VERIFY_BY_CODE) {
121:                 uplinkSmsVerifyDialog.doLoginForward();
122:             }
123:         }
124:     }
125: 
126:     /* renamed from: sg.bigo.uplinksms.UplinkSmsVerifyDialog$z */
...
198:                 public static final /* synthetic */ int[] f36074z;
199: 
200:                 static {
201:                     int[] iArr = new int[LoginOperationType.values().length];
202:                     try {
203:                         iArr[LoginOperationType.VERIFY_RESET_PWD_BY_CODE.ordinal()] = 1;
204:                     } catch (NoSuchFieldError unused) {
205:                     }
206:                     try {
207:                         iArr[LoginOperationType.OPERATION_FORGET_PW.ordinal()] = 2;
208:                     } catch (NoSuchFieldError unused2) {
209:                     }
210:                     try {
211:                         iArr[LoginOperationType.OPERATION_VERIFY_PIN_CODE_ONLY.ordinal()] = 3;
212:                     } catch (NoSuchFieldError unused3) {
213:                     }
214:                     try {
215:                         iArr[LoginOperationType.SECURITY_VERIFY_BY_CODE.ordinal()] = 4;
216:                     } catch (NoSuchFieldError unused4) {
217:                     }
218:                     f36074z = iArr;
219:                 }
220:             }
221: 
...
255:                     LoginOperationType loginOperationType = LoginOperationType.OPERATION_FORGET_PW;
256:                     if (opType == loginOperationType) {
257:                         sg.bigo.live.login.b.J(false);
258:                         sg.bigo.live.login.b.E("10", (PinCodeType) null);
259:                     }
260:                     if (UplinkSmsVerifyDialog.this.getParams().getSendParams().getOpType() == LoginOperationType.VERIFY_RESET_PWD_BY_CODE) {
261:                         i = 15;
262:                     } else if (UplinkSmsVerifyDialog.this.getParams().getSendParams().getOpType() == loginOperationType) {
263:                         i = 14;
264:                     } else {
265:                         int i3 = xc3.z;
266:                         i = 1;
267:                     }
268:                     SimplifyPwSettingActivity.z zVar = SimplifyPwSettingActivity.l0;
269:                     String phoneWithCountry = UplinkSmsVerifyDialog.this.getParams().getSendParams().getPhoneWithCountry();
270:                     byte businessType = UplinkSmsVerifyDialog.this.getParams().getSendParams().getBusinessType();
271:                     String strValueOf = String.valueOf(UplinkSmsVerifyDialog.this.getParams().getInBoundCode());
272:                     int value = PinCodeType.UPLINK_SMS.getValue();
273:                     zVar.getClass();
274:                     SimplifyPwSettingActivity.z.w(activity2, phoneWithCountry, businessType, i, strValueOf, value, (PhoneCallLogData) null, (byte[]) null);
275:                     UplinkSmsVerifyDialog.this.dismissAllowingStateLoss();
276:                     activity2.finish();
277:                     return;
...
288:                     }
289:                     n9i.z();
290:                     UplinkSmsVerifyDialog.this.dismissAllowingStateLoss();
291:                     activity2.finish();
292:                     if (!df.x()) {
293:                         SimplifyPwSettingActivity.z.v(SimplifyPwSettingActivity.l0, activity2, UplinkSmsVerifyDialog.this.getParams().getSendParams().getPhoneWithCountry(), PinCodeType.PIN_CODE.getValue());
294:                     }
295:                     sg.bigo.core.eventbus.z.y().w((Bundle) null, "bind_phone_success");
296:                     return;
297:                 }
298:                 if (i2 == 4) {
299:                     UplinkSmsVerifyDialog.this.dismissAllowingStateLoss();
...
303:                     sg.bigo.live.login.b.H();
304:                     return;
305:                 }
306:                 sg.bigo.live.login.b.J(false);
307:                 sg.bigo.live.login.b.E("10", (PinCodeType) null);
308:                 if (UplinkSmsVerifyDialog.this.getParams().getSendParams().getOpType() != LoginOperationType.OPERATION_VERIFY_LOGIN_PIN_CODE) {
309:                     sg.bigo.live.login.b.H();
310:                     return;
311:                 }
312:                 SimplifyPwSettingActivity.z zVar2 = SimplifyPwSettingActivity.l0;
313:                 String phoneWithCountry2 = UplinkSmsVerifyDialog.this.getParams().getSendParams().getPhoneWithCountry();
314:                 byte businessType2 = UplinkSmsVerifyDialog.this.getParams().getSendParams().getBusinessType();
315:                 String strValueOf2 = String.valueOf(UplinkSmsVerifyDialog.this.getParams().getInBoundCode());
316:                 int value2 = PinCodeType.UPLINK_SMS.getValue();
317:                 zVar2.getClass();
318:                 SimplifyPwSettingActivity.z.w(activity2, phoneWithCountry2, businessType2, 7, strValueOf2, value2, (PhoneCallLogData) null, (byte[]) null);
319:                 UplinkSmsVerifyDialog.this.dismissAllowingStateLoss();
320:             }
321:         });
...
347:             }
348: 
349:             public final void invoke(@NotNull o8q o8qVar) {
350:                 FragmentManager supportFragmentManager;
351:                 Intrinsics.checkNotNullParameter(o8qVar, "it");
352:                 hrp.u(UplinkSmsVerifyDialog.TAG, ": checkPinFailed code:" + o8qVar.m47187z() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
353:                 UplinkSmsVerifyDialog.this.setLastCheckPinFailedCode(o8qVar.m47187z());
354:                 if (o8qVar.m47187z() == 521 || o8qVar.m47187z() == 524 || o8qVar.m47187z() == 2 || o8qVar.m47187z() == 5 || o8qVar.m47187z() == 13 || o8qVar.m47187z() == 11) {
355:                     return;
356:                 }
357:                 UplinkSmsVerifyDialog.this.reportCheckFailed(o8qVar.m47187z(), o8qVar.m47185x());
358:                 int iM47187z = o8qVar.m47187z();
359:                 if (iM47187z == 409) {
...
562:         sg.bigo.live.login.b.D("10", (PinCodeType) null);
563:     }
564: 
565:     static /* synthetic */ void reportCheckFailed$default(UplinkSmsVerifyDialog uplinkSmsVerifyDialog, int i, long j, int i2, Object obj) {
566:         if ((i2 & 1) != 0) {
567:             i = uplinkSmsVerifyDialog.lastCheckPinFailedCode;
568:         }
569:         uplinkSmsVerifyDialog.reportCheckFailed(i, j);
570:     }
571: 
572:     @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
573:     @NotNull
...
617:     @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
618:     public int getGravity() {
619:         return 17;
620:     }
621: 
622:     public final int getLastCheckPinFailedCode() {
623:         return this.lastCheckPinFailedCode;
624:     }
625: 
626:     @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
627:     public int getLayoutID() {
628:         return 1845755906;
629:     }
...
709:                 UplinkSmsVerifyDialog.onOpFailed$lambda$6(this.f36639z, materialDialog, dialogAction);
710:             }
711:         });
712:         if (i == 13 && Utils.L(getContext())) {
713:             Bundle bundle = new Bundle();
714:             bundle.putString("EXTRA", "PinCodeVerifyActivity:loginWithPinCode");
715:             sg.bigo.core.eventbus.z.y().w(bundle, "video.like.action.REPORT_NETWORK_STATISTIC");
716:         }
717:     }
718: 
719:     public final void setBinding(@NotNull lod lodVar) {
720:         Intrinsics.checkNotNullParameter(lodVar, "<set-?>");
721:         this.binding = lodVar;
722:     }
723: 
724:     public final void setLastCheckPinFailedCode(int i) {
725:         this.lastCheckPinFailedCode = i;
726:     }
727: 
728:     public final void setParams(@NotNull UplinkSmsVerifyData uplinkSmsVerifyData) {
729:         Intrinsics.checkNotNullParameter(uplinkSmsVerifyData, "<set-?>");
730:         this.params = uplinkSmsVerifyData;
731:     }

### `sg/bigo/uplinksms/UplinkSmsVerifyViewModelImpl$checkPinCode$1.java`

...
16: import video.like.gn4;
17: import video.like.hrp;
18: import video.like.s23;
19: import video.like.zm0;
20: 
21: @gn4(c = "sg.bigo.uplinksms.UplinkSmsVerifyViewModelImpl$checkPinCode$1", f = "UplinkSmsVerifyViewModel.kt", l = {}, m = "invokeSuspend")
22: @Metadata
23: /* loaded from: /tmp/likee-dex/classes19.dex */
24: final class UplinkSmsVerifyViewModelImpl$checkPinCode$1 extends SuspendLambda implements Function2<ew3, Continuation<? super Unit>, Object> {
25:     final /* synthetic */ short $extraFlag;
26:     int label;
27:     final /* synthetic */ UplinkSmsVerifyViewModelImpl this$0;
28: 
29:     /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
30:     UplinkSmsVerifyViewModelImpl$checkPinCode$1(UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl, short s2, Continuation<? super UplinkSmsVerifyViewModelImpl$checkPinCode$1> continuation) {
31:         super(2, continuation);
32:         this.this$0 = uplinkSmsVerifyViewModelImpl;
33:         this.$extraFlag = s2;
34:     }
35: 
36:     @NotNull
37:     public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
38:         return new UplinkSmsVerifyViewModelImpl$checkPinCode$1(this.this$0, this.$extraFlag, continuation);
39:     }
40: 
41:     @Nullable
42:     public final Object invoke(@NotNull ew3 ew3Var, @Nullable Continuation<? super Unit> continuation) {
43:         return create(ew3Var, continuation).invokeSuspend(Unit.z);
44:     }
...
51:         }
52:         kotlin.u.y(obj);
53:         byte reportType = this.this$0.m36935gk().getSendParams().getPhoneVerifyParams().getReportType();
54:         if (reportType == 5 || reportType == 6) {
55:             UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl = this.this$0;
56:             hrp.u("UplinkSmsVerifyViewModelImpl", "checkPinAndBindPhone param:" + uplinkSmsVerifyViewModelImpl.m36935gk().getSendParams() + ", inBoundCode:" + uplinkSmsVerifyViewModelImpl.m36935gk().getInBoundCode() + ", inBoundPhone:" + uplinkSmsVerifyViewModelImpl.m36935gk().getInBoundPhone());
57:             try {
58:                 zm0.n(uplinkSmsVerifyViewModelImpl.m36935gk().getSendParams().getServerPhoneNum(), (int) uplinkSmsVerifyViewModelImpl.m36935gk().getInBoundCode(), uplinkSmsVerifyViewModelImpl.m36935gk().getSendParams().getPhoneVerifyParams().getReportType(), new C12609e(uplinkSmsVerifyViewModelImpl, System.currentTimeMillis()));
59:             } catch (YYServiceUnboundException e) {
60:                 hrp.w("UplinkSmsVerifyViewModelImpl", "LoginBySmsActivity.rebindPhone error", e);
61:             }
62:         } else if (reportType == 8) {
63:             UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl2 = this.this$0;
64:             uplinkSmsVerifyViewModelImpl2.getClass();
65:             long jCurrentTimeMillis = System.currentTimeMillis();
66:             int securityUid = uplinkSmsVerifyViewModelImpl2.m36935gk().getSendParams().getPhoneVerifyParams().getSecurityUid();
67:             byte[] bytes = String.valueOf(uplinkSmsVerifyViewModelImpl2.m36935gk().getInBoundCode()).getBytes(Charsets.UTF_8);
68:             Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
69:             s23.u(securityUid, bytes, PinCodeType.UPLINK_SMS.getValue(), new C12610f(uplinkSmsVerifyViewModelImpl2, jCurrentTimeMillis));
70:         } else {
71:             UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl3 = this.this$0;
72:             short s2 = this.$extraFlag;
73:             hrp.u("UplinkSmsVerifyViewModelImpl", "handleVerifyPincode param:" + uplinkSmsVerifyViewModelImpl3.m36935gk().getSendParams() + ", inBoundCode:" + uplinkSmsVerifyViewModelImpl3.m36935gk().getInBoundCode() + ", inBoundPhone:" + uplinkSmsVerifyViewModelImpl3.m36935gk().getInBoundPhone());
74:             long jCurrentTimeMillis2 = System.currentTimeMillis();
75:             boolean z = uplinkSmsVerifyViewModelImpl3.m36935gk().getSendParams().getPhoneVerifyParams().getReportType() == 3;
76:             long serverPhoneNum = uplinkSmsVerifyViewModelImpl3.m36935gk().getSendParams().getServerPhoneNum();
77:             byte[] bytes2 = String.valueOf(uplinkSmsVerifyViewModelImpl3.m36935gk().getInBoundCode()).getBytes(Charsets.UTF_8);
78:             Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
79:             s23.v(serverPhoneNum, bytes2, uplinkSmsVerifyViewModelImpl3.m36935gk().getSendParams().getPhoneVerifyParams().getReportType(), s2, PinCodeType.UPLINK_SMS.getValue(), (byte) 0, 0, false, z, new C12611g(uplinkSmsVerifyViewModelImpl3, jCurrentTimeMillis2));
80:         }
81:         return Unit.z;
82:     }
83: }

### `sg/bigo/uplinksms/UplinkSmsVerifyViewModelImpl.java`

...
145:         uplinkSmsVerifyViewModelImpl.getClass();
146:         hrp.u("UplinkSmsVerifyViewModelImpl", "LoginBySmsActivity.rebindPhone");
147:         try {
148:             boolean z = uplinkSmsVerifyViewModelImpl.m36935gk().getSendParams().getPhoneVerifyParams().getReportType() == 3;
149:             long serverPhoneNum = uplinkSmsVerifyViewModelImpl.m36935gk().getSendParams().getServerPhoneNum();
150:             byte[] bytes = String.valueOf(uplinkSmsVerifyViewModelImpl.m36935gk().getInBoundCode()).getBytes(Charsets.UTF_8);
151:             Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
152:             s23.v(serverPhoneNum, bytes, (byte) 5, (short) 0, PinCodeType.UPLINK_SMS.getValue(), (byte) 0, 0, false, z, new C12612h(uplinkSmsVerifyViewModelImpl, j));
153:         } catch (YYServiceUnboundException e) {
154:             hrp.w("UplinkSmsVerifyViewModelImpl", "regetCookie error", e);
155:         }
156:     }
...
183:                 }
184:                 return;
185:             }
186:         }
187:         short sM36980y = ((AbstractC12617y.w) lhVar).m36980y();
188:         hrp.u("UplinkSmsVerifyViewModelImpl", "checkPinCode opType:" + m36935gk().getSendParams().getPhoneVerifyParams().getOpType() + ", businessType:" + ((int) m36935gk().getSendParams().getPhoneVerifyParams().getReportType()));
189:         JobSupport jobSupport = this.f36080f;
190:         if (jobSupport != null) {
191:             jobSupport.a((CancellationException) null);
192:         }
193:         this.f36080f = kotlinx.coroutines.a.x(getViewModelScope(), (CoroutineContext) null, (CoroutineStart) null, new UplinkSmsVerifyViewModelImpl$checkPinCode$1(this, sM36980y, null), 3);
194:     }
195: 
196:     @NotNull
197:     /* renamed from: bk */
198:     public final sg.bigo.arch.mvvm.w<o8q> m36929bk() {
199:         return this.f36083v;

### `sg/bigo/videohistory/page/VideoHistoryProtoKt.java`

...
93:                 GetVideoHistory.GetViewHistoryResponse getViewHistoryResponse2 = (GetVideoHistory.GetViewHistoryResponse) xb2.z(zVar);
94:                 Integer num2 = (getViewHistoryResponse2 != null || (itemsList = getViewHistoryResponse2.getItemsList()) == null) ? null : new Integer(itemsList.size());
95:                 GetVideoHistory.GetViewHistoryResponse getViewHistoryResponse3 = (GetVideoHistory.GetViewHistoryResponse) xb2.z(zVar);
96:                 Integer num3 = getViewHistoryResponse3 == null ? new Integer(getViewHistoryResponse3.getViewHistorySizeLimit()) : null;
97:                 GetVideoHistory.GetViewHistoryResponse getViewHistoryResponse4 = (GetVideoHistory.GetViewHistoryResponse) xb2.z(zVar);
98:                 hrp.u("VideoHistoryProto", "sendGetVideoHistory: resCode: " + num + ", size: " + num2 + ", size limit: " + num3 + ", valid day: " + (getViewHistoryResponse4 != null ? new Integer(getViewHistoryResponse4.getViewHistoryValidTimeDay()) : null));
99:                 return zVar;
100:             }
101:             u.y(objZ);
102:         }
103:         final String str = "welog.video/Video/GetViewHistory";
104:         GetVideoHistory.GetViewHistoryRequest.z zVarNewBuilder = GetVideoHistory.GetViewHistoryRequest.newBuilder();
...
166:         if (getViewHistoryResponse32 == null) {
167:         }
168:         GetVideoHistory.GetViewHistoryResponse getViewHistoryResponse42 = (GetVideoHistory.GetViewHistoryResponse) xb2.z(zVar);
169:         if (getViewHistoryResponse42 != null) {
170:         }
171:         hrp.u("VideoHistoryProto", "sendGetVideoHistory: resCode: " + num + ", size: " + num2 + ", size limit: " + num3 + ", valid day: " + (getViewHistoryResponse42 != null ? new Integer(getViewHistoryResponse42.getViewHistoryValidTimeDay()) : null));
172:         return zVar;
173:     }
174: 
175:     /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
176:     @Nullable
177:     /* renamed from: z */

### `video/like/a3c.java`

...
82:         this.f36420f = i12;
83:         this.f36421g = i13;
84:     }
85: 
86:     public /* synthetic */ a3c(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
87:         this((i14 & 1) != 0 ? 10 : i, (i14 & 2) != 0 ? 10 : i2, (i14 & 4) != 0 ? 2 : i3, (i14 & 8) != 0 ? 6 : i4, (i14 & 16) != 0 ? 600 : i5, (i14 & 32) != 0 ? 10 : i6, (i14 & 64) != 0 ? 10 : i7, (i14 & UserVerificationMethods.USER_VERIFY_PATTERN) == 0 ? i8 : 2, (i14 & 256) != 0 ? 5 : i9, (i14 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? 30 : i10, (i14 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? 20 : i11, (i14 & 2048) == 0 ? i12 : 10, (i14 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 
88:     }
89: 
90:     /* renamed from: a */
91:     public final int m37643a() {
92:         return this.f36416b;
93:     }

### `video/like/ami.java`

...
58: 
59:     @NotNull
60:     public final String toString() {
61:         int i = this.f36979z;
62:         int i2 = this.f36978y;
63:         return xq4.z(wq4.m53283y(" PCS_CheckUseEmojiRes{seqId=", i, ",rescode=", i2, ",isFree="), this.f36977x, ",others=", this.f36976w, "}");
64:     }
65: 
66:     /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
67:     public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
68:         Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
69:         try {

### `video/like/ape.java`

...
5: import kotlin.jvm.internal.SourceDebugExtension;
6: import org.jetbrains.annotations.Nullable;
7: import sg.bigo.kt.common.ProtoErrorException;
8: import video.like.wb2;
9: 
10: @SourceDebugExtension({"SMAP\nProtoSourceExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProtoSourceExt.kt\nsg/bigo/kt/common/ProtoSourceExtKt$ensureSendSuspendWithErrorCode$2$2\n*L\n1#1,315:1\n*E\n"})
11: /* loaded from: /tmp/likee-dex/classes5.dex */
12: public final class ape extends y5m<bzi> {
13:     final /* synthetic */ String $TAG;
14:     final /* synthetic */ oh2 $continuation;
15:     final /* synthetic */ k5b $request;
16: 

### `video/like/axl.java`

...
24:         return this.f37235z;
25:     }
26: 
27:     @NotNull
28:     public final String toString() {
29:         return "RegCheckPinCodeFailedData(reason=" + this.f37235z + ")";
30:     }
31: 
32:     /* renamed from: z */
33:     public final int m38203z() {
34:         return this.f37235z;
35:     }

### `video/like/bfn.java`

...
356:                     }
357:                 });
358:             }
359:             boolean zI = l68.d().i(this.f37747n.getOwnerUid());
360:             C10244w.f28352z.getClass();
361:             C10244w.z.m28661z(30).with("refer", Integer.valueOf(gva.w())).with("seq_id", Long.valueOf(((BigoMessage) this.f37747n).sendSeq)).with("from_uid", Integer.valueOf(((BigoMessage) this.f37747n).uid)).with("room_id", Long.valueOf(this.f37747n.getRoomId())).with("live_uid", Long.valueOf(Uid.from(this.f37747n.getOwnerUid()).longValue())).with("to_uid", omb.y(((BigoMessage) this.f37747n).chatId, ((BigoMessage) this.f37747n).chatType)).with("follow_status", zI ? "1" : MakeCommonException.ERR
362:             if (!TextUtils.isEmpty(this.f37747n.getDispatchId())) {
363:                 C10244w c10244wM28661z = C10244w.z.m28661z(103);
364:                 Object obj = this.f37756w;
365:                 if (obj instanceof BaseTimelineActivity) {
366:                     c10244wM28661z.with("group_chat_id", Long.valueOf(((BaseTimelineActivity) obj).m8139Dj()));
367:                 }

### `video/like/bvr.java`

...
62:     }
63: 
64:     @Nullable
65:     /* renamed from: w */
66:     public static final String m38924w(@NotNull String str) {
67:         Intrinsics.checkNotNullParameter(str, "modeCode");
68:         LinkedHashMap linkedHashMap = f38250z;
69:         if (linkedHashMap.containsKey(str)) {
70:             return (String) linkedHashMap.get(str);
71:         }
72:         return null;
73:     }
...
78:         return f38250z;
79:     }
80: 
81:     /* renamed from: y */
82:     public static final void m38926y(@NotNull String str, @NotNull q4i q4iVar) {
83:         Intrinsics.checkNotNullParameter(str, "modeCode");
84:         Intrinsics.checkNotNullParameter(q4iVar, "callback");
85:         nnj nnjVar = new nnj();
86:         nnjVar.m46859x().add(str);
87:         nnjVar.m46858u(v4d.w());
88:         s1l.v().y(nnjVar, new C12866z(str, q4iVar));
89:     }

### `video/like/bxl.java`

...
24:     /* renamed from: z */
25:     @NotNull
26:     private final String f38296z;
27: 
28:     public bxl(@NotNull String str, @Nullable byte[] bArr, @Nullable byte[] bArr2, @Nullable PhoneCallLogData phoneCallLogData) {
29:         Intrinsics.checkNotNullParameter(str, "pinCodeStr");
30:         this.f38296z = str;
31:         this.f38295y = bArr;
32:         this.f38294x = bArr2;
33:         this.f38293w = phoneCallLogData;
34:     }
35: 
...
54:         return iHashCode3 + (phoneCallLogData != null ? phoneCallLogData.hashCode() : 0);
55:     }
56: 
57:     @NotNull
58:     public final String toString() {
59:         return "RegCheckPinCodeSucceedData(pinCodeStr=" + this.f38296z + ", cookie=" + Arrays.toString(this.f38295y) + ", salt=" + Arrays.toString(this.f38294x) + ", callLog=" + this.f38293w + ")";
60:     }
61: 
62:     @Nullable
63:     /* renamed from: w */
64:     public final byte[] m38982w() {
65:         return this.f38294x;

### `video/like/chi.java`

...
134:         int i = this.f38841y;
135:         String str2 = this.f38840x;
136:         byte b = this.f38839w;
137:         byte b2 = this.f38838v;
138:         byte b3 = this.f38837u;
139:         return " PCS_64CheckEmailPinCodeReq{email=" + str + ",seqId=" + i + ",pinCode=" + str2 + ",businesstype=" + ((int) b) + ",needSalt=" + ((int) b2) + ",linkedStep=" + ((int) b3) + ",clientInfo=" + this.f38834b + ",clientVersionCode=" + this.f38835c + ",antibanClient=" + this.f38836d + "}";
140:     }
141: 
142:     /* renamed from: u */
143:     public final void m39330u(@NotNull bd0 bd0Var) {
144:         Intrinsics.checkNotNullParameter(bd0Var, "<set-?>");
145:         this.f38836d = bd0Var;

### `video/like/dhi.java`

...
82:         return iZ + IProtocolCompat32.z.z(id0Var, true);
83:     }
84: 
85:     @NotNull
86:     public final String toString() {
87:         return " PCS_64CheckEmailPinCodeRes{resCode=" + this.f39729z + ",seqId=" + this.f39728y + ",pincodeCookie=" + this.f39727x + ",salt=" + this.f39726w + ",antibanServer=" + this.f39725v;
88:     }
89: 
90:     @Nullable
91:     /* renamed from: u */
92:     public final String m39998u() {
93:         return this.f39727x;

### `video/like/dun.java`

...
41:         }
42:         int iAbs = Math.abs(i);
43:         WheelView wheelView = this.f40144w;
44:         if (iAbs <= 1) {
45:             wheelView.m28377y();
46:             wheelView.getHandler().sendEmptyMessage(AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS);
47:             return;
48:         }
49:         wheelView.getHandler().sendEmptyMessage(4000);
50:         wheelView.setTotalScrollY(wheelView.getTotalScrollY() + this.f40146y);
51:         if (!wheelView.m28376u()) {
52:             float itemHeight = wheelView.getItemHeight();
53:             float itemsCount = ((wheelView.getItemsCount() - 1) - wheelView.getInitPosition()) * itemHeight;
54:             if (wheelView.getTotalScrollY() <= (-wheelView.getInitPosition()) * itemHeight || wheelView.getTotalScrollY() >= itemsCount) {
55:                 wheelView.setTotalScrollY(wheelView.getTotalScrollY() - this.f40146y);
56:                 wheelView.m28377y();
57:                 wheelView.getHandler().sendEmptyMessage(AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS);
58:                 return;
59:             }
60:         }
61:         wheelView.getHandler().sendEmptyMessage(1000);
62:         this.f40147z -= this.f40146y;
63:     }

### `video/like/dwf.java`

...
35:     /* renamed from: y */
36:     public void m40270y(@NotNull Context context, @NotNull pvq pvqVar) {
37:         Intrinsics.checkNotNullParameter(context, "context");
38:         Intrinsics.checkNotNullParameter(pvqVar, "params");
39:         von.y().getClass();
40:         g2c g2cVarZ = von.z("/mailLogin/verifyCode");
41:         g2cVarZ.x(pvqVar.y().getEntrance(), "entrance");
42:         g2cVarZ.a("mail", pvqVar.x());
43:         g2cVarZ.x(pvqVar.w(), ChatHistoryFragment.SOURCE_FROM);
44:         g2cVarZ.a("country_code", pvqVar.z());
45:         g2cVarZ.c(context);
46:     }
...
48:     /* renamed from: z */
49:     public void m40271z(@NotNull Context context, @NotNull pvq pvqVar, int i) {
50:         Intrinsics.checkNotNullParameter(context, "context");
51:         Intrinsics.checkNotNullParameter(pvqVar, "params");
52:         von.y().getClass();
53:         g2c g2cVarZ = von.z("/mailLogin/verifyCode");
54:         g2cVarZ.x(pvqVar.y().getEntrance(), "entrance");
55:         g2cVarZ.a("mail", pvqVar.x());
56:         g2cVarZ.x(pvqVar.w(), ChatHistoryFragment.SOURCE_FROM);
57:         g2cVarZ.a("country_code", pvqVar.z());
58:         g2cVarZ.d((Activity) context, i);
59:     }

### `video/like/e3e.java`

...
49:                     lineVSBoard.setFollowViewVisible(false);
50:                     break;
51:                 }
52:             case 1:
53:                 int i = PinCodeVerifyActivityV2.Q0;
54:                 PinCodeVerifyActivityV2 pinCodeVerifyActivityV2 = (PinCodeVerifyActivityV2) obj;
55:                 pinCodeVerifyActivityV2.getWindow().getDecorView().post(new gq0(1, pinCodeVerifyActivityV2, (EditText) obj2));
56:                 break;
57:             default:
58:                 UniteTopicHeaderViewComp uniteTopicHeaderViewComp = (UniteTopicHeaderViewComp) obj2;
59:                 Intrinsics.checkNotNullParameter(uniteTopicHeaderViewComp, "this$0");
60:                 byte[] bArr2 = (byte[]) obj;
61:                 uniteTopicHeaderViewComp.M0().x.v(bArr2 != null ? Byte.valueOf(bArr2[0]) : null);

### `video/like/ehi.java`

...
90:         return iZ + IProtocolCompat32.z.z(t13Var, true) + 4;
91:     }
92: 
93:     @NotNull
94:     public final String toString() {
95:         return " PCS_64CheckIfRegisteredReq{seqId=" + this.f40762z + ",account=" + this.f40761y + ",accountType=" + this.f40760x + ",clientInfo=" + this.f40759w + ",clientVersionCode=" + this.f40758v + "}";
96:     }
97: 
98:     /* renamed from: u */
99:     public final void m40614u(@Nullable String str) {
100:         this.f40761y = str;
101:     }

### `video/like/ekm.java`

...
2: 
3: import android.view.View;
4: import java.util.HashSet;
5: import sg.bigo.maillogin.bind.MailBindActivity;
6: import sg.bigo.maillogin.pwdLogin.MailPasswordLoginActivity;
7: import sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity;
8: 
9: /* loaded from: /tmp/likee-dex/classes13.dex */
10: public final class ekm implements jkm {
11: 
12:     /* renamed from: z */
13:     private ikm f40862z;
...
55:     public ekm() {
56:         ikm ikmVar = new ikm();
57:         this.f40862z = ikmVar;
58:         ikmVar.z(MailPasswordLoginActivity.class, "/maillogin/mailloginwithpwd");
59:         ikmVar.z(MailBindActivity.class, "/maillogin/mailbind");
60:         ikmVar.z(MailPinCodeVerifyActivity.class, "/maillogin/verifycode");
61:         ikmVar.w(new C13123z());
62:         ikmVar.v(new C13122y());
63:     }
64: 
65:     /* renamed from: z */
66:     public ikm m40643z() {

### `video/like/ekq.java`

...
1575:         this.f41248t2 = new mnk(this, "last_profile_setting_guide", 0L);
1576:         new enk(this, "profile_likee_id_guide_is_display", false);
1577:         this.f41257u2 = new enk(this, "profile_name_guide_is_display", false);
1578:         this.f41265v2 = new enk(this, "profile_avatar_guide_is_display", false);
1579:         new enk(this, "profile_signature_guide_is_display", false);
1580:         new enk(this, "profile_birthday_guide_is_display", false);
1581:         new enk(this, "profile_gender_guide_is_display", false);
1582:         this.f41273w2 = new enk(this, "profile_location_guide_is_display", false);
1583:         this.f41280x2 = new enk(this, "profile_location_tag_guide_is_display", false);
1584:         this.f41287y2 = new jnk(this, "key_live_send_gift_error_count", 0);
1585:         this.f41294z2 = new mnk(this, "key_live_send_gift_error_ts", 0L);
1586:         this.f40869A2 = new mnk(this, "key_live_show_send_bean_dialog_ts", 0L);

### `video/like/f18.java`

...
43:             PhoneVerifyParams phoneVerifyParamsM15582sj = flashCallVerifyActivity.m15582sj();
44:             StatValuePhonePageSource statValuePhonePageSource = StatValuePhonePageSource.FLASHCALL;
45:             zVar.getClass();
46:             PhoneVerifyChannelChooseActivity.z.z(flashCallVerifyActivity, phoneVerifyParamsM15582sj, statValuePhonePageSource);
47:             enf enfVarY = enf.y();
48:             enfVarY.o("code_verification_src", String.valueOf(flashCallVerifyActivity.m15582sj().getOpType().toCodeVerificationSrc()));
49:             enfVarY.w(517);
50:         }
51:     }
52: }

### `video/like/f9q.java`

...
18:     @NotNull
19:     private final UpLoadState f41992z;
20: 
21:     public f9q(@NotNull UpLoadState upLoadState, @NotNull CreateCollectResCode createCollectResCode) {
22:         Intrinsics.checkNotNullParameter(upLoadState, "upLoadState");
23:         Intrinsics.checkNotNullParameter(createCollectResCode, "resCode");
24:         this.f41992z = upLoadState;
25:         this.f41991y = createCollectResCode;
26:     }
27: 
28:     public /* synthetic */ f9q(UpLoadState upLoadState, CreateCollectResCode createCollectResCode, int i, DefaultConstructorMarker defaultConstructorMarker) {
29:         this(upLoadState, (i & 2) != 0 ? CreateCollectResCode.RES_SUCCESS : createCollectResCode);

### `video/like/fek.java`

...
13:         ewiVar.a(t9b.c().roomId());
14:         int iOwnerUid = t9b.c().ownerUid();
15:         r2q.z zVar = r2q.y;
16:         ewiVar.x(iOwnerUid & 4294967295L);
17:         String strO = Utils.o(gn0.w(), false);
18:         Intrinsics.checkNotNullExpressionValue(strO, "getLocationCountryCode(...)");
19:         String upperCase = strO.toUpperCase();
20:         Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
21:         ewiVar.u(upperCase);
22:         s1l.v().y(ewiVar, new gek((sio) obj));
23:     }
24: }

### `video/like/fhi.java`

...
83:         return h1l.z(this.f42200x) + 14;
84:     }
85: 
86:     @NotNull
87:     public final String toString() {
88:         return " PCS_64CheckIfRegisteredRes{resCode=" + this.f42202z + ",seqId=" + this.f42201y + ",account=" + this.f42200x + ",accountType=" + this.f42199w + ",registerFlag=" + ((int) this.f42198v) + ",setpasswordFlag=" + ((int) this.f42197u) + "}";
89:     }
90: 
91:     /* renamed from: u */
92:     public final int m41210u() {
93:         return this.f42199w;
94:     }

### `video/like/fmi.java`

...
50:         return 12;
51:     }
52: 
53:     @NotNull
54:     public final String toString() {
55:         return " PCS_CheckUserReceiveStarRes{seqId=" + this.f42360z + ",resCode=" + this.f42359y + ",isReceived=" + this.f42358x + "}";
56:     }
57: 
58:     /* renamed from: u */
59:     public final int m41273u() {
60:         return this.f42358x;
61:     }

### `video/like/g76.java`

...
73:                 options.inPreferredConfig = Bitmap.Config.ARGB_8888;
74:                 try {
75:                     bitmapDecodeFile = BitmapFactory.decodeFile(absolutePath, options);
76:                     sg.bigo.live.imchat.videomanager.z zVarX0 = sg.bigo.live.imchat.videomanager.z.X0();
77:                     Intrinsics.checkNotNullExpressionValue(zVarX0, "getInstance(...)");
78:                     Intrinsics.checkNotNull(bitmapDecodeFile);
79:                     TitleCoverImgHelperKt.m31494v(zVarX0, bitmapDecodeFile, coverData.mPosition);
80:                     o1r.m47125m(m2r.r0(), str, System.currentTimeMillis());
81:                     hrp.z("DraftCoverSave", "save final cover");
82:                     bitmapDecodeFile.recycle();
83:                 } catch (Throwable th) {
84:                     if (bitmapDecodeFile != null) {

### `video/like/g8r.java`

...
56:         this(null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0, 8191, null);
57:     }
58: 
59:     public g8r(@NotNull String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, @NotNull String str2, int i11) {
60:         Intrinsics.checkNotNullParameter(str, VideoMetaDataInfo.MAP_KEY_PATH);
61:         Intrinsics.checkNotNullParameter(str2, "codecInfo");
62:         this.f43129z = str;
63:         this.f43128y = i;
64:         this.f43127x = i2;
65:         this.f43126w = i3;
66:         this.f43125v = i4;
67:         this.f43124u = i5;
...
73:         this.f43122f = str2;
74:         this.f43123g = i11;
75:     }
76: 
77:     public /* synthetic */ g8r(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, String str2, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
78:         this((i12 & 1) != 0 ? "" : str, (i12 & 2) != 0 ? 0 : i, (i12 & 4) != 0 ? 0 : i2, (i12 & 8) != 0 ? 0 : i3, (i12 & 16) != 0 ? 4000 : i4, (i12 & 32) != 0 ? 0 : i5, (i12 & 64) != 0 ? 0 : i6, (i12 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? 0 : i7, (i12 & 256) != 0 ? 0 : i8, (i12 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? 0 : i9, (i12 & UserVerificationMethods.USER_VERIFY_ALL) == 0 ? i10 : 0, (i12 & 2048) != 0 ? "unknown" : str2, (i12 & CodedOutputStream.DEFAULT_BUFFER_SIZE)
79:     }
80: 
81:     public final boolean equals(@Nullable Object obj) {
82:         if (this == obj) {
83:             return true;
84:         }

### `video/like/ghe.java`

...
17: 
18:     /* renamed from: z */
19:     private int f43352z;
20: 
21:     public ghe(int i, @NotNull String str, @Nullable String str2) {
22:         Intrinsics.checkNotNullParameter(str, "modeCode");
23:         this.f43352z = i;
24:         this.f43351y = str;
25:         this.f43350x = str2;
26:     }
27: 
28:     public final boolean equals(@Nullable Object obj) {

### `video/like/gko.java`

...
87:         this.f43484h = cnbVar;
88:         this.f43485i = z;
89:     }
90: 
91:     public gko(String str, List list, Nanogif nanogif, Tinygif tinygif, Mediumgif mediumgif, String str2, int i, int i2, List list2, List list3, String str3, cnb cnbVar, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
92:         this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? EmptyList.INSTANCE : list, (i3 & 4) != 0 ? null : nanogif, (i3 & 8) != 0 ? null : tinygif, (i3 & 16) != 0 ? null : mediumgif, (i3 & 32) == 0 ? str2 : "", (i3 & 64) != 0 ? 0 : i, (i3 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? 0 : i2, (i3 & 256) != 0 ? EmptyList.INSTANCE : list2, (i3 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? EmptyList.INSTANCE : list3, (i3 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? null : str3, (i3 &
93:     }
94: 
95:     /* renamed from: z */
96:     public static gko m42073z(gko gkoVar, cnb cnbVar, boolean z, int i) {
97:         String str = gkoVar.f43491z;
98:         List<Integer> list = gkoVar.f43490y;

### `video/like/h0k.java`

...
32: 
33:     /* renamed from: z */
34:     private final boolean f43966z;
35: 
36:     public h0k(boolean z, int i, @NotNull String str, short s2, @NotNull String str2, @Nullable String str3, @Nullable Map<Object, Object> map) {
37:         Intrinsics.checkNotNullParameter(str, "emailAddress");
38:         Intrinsics.checkNotNullParameter(str2, "passwordMd5");
39:         this.f43966z = z;
40:         this.f43965y = i;
41:         this.f43964x = str;
42:         this.f43963w = s2;
43:         this.f43962v = str2;

### `video/like/hlj.java`

...
65:         int i = this.f44583z;
66:         int i2 = this.f44582y;
67:         int i3 = this.f44581x;
68:         int i4 = this.f44580w;
69:         LinkedHashMap linkedHashMap = this.f44579v;
70:         StringBuilder sbM53283y = wq4.m53283y(" PCS_SetFamilyCheckInRes{seqId=", i, ",resCode=", i2, ",isCheckIn=");
71:         jo4.y(i3, i4, ",checkInScore=", ",others=", sbM53283y);
72:         return ppi.z(sbM53283y, linkedHashMap, "}");
73:     }
74: 
75:     /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
76:     public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {

### `video/like/hmi.java`

...
52:         return 8 + h1l.x(this.f44620x);
53:     }
54: 
55:     @NotNull
56:     public final String toString() {
57:         return " PCS_CheckVideoLinkDomainRes{seqId=" + this.f44622z + ",resCode=" + this.f44621y + ",otherValues=" + this.f44620x + "}";
58:     }
59: 
60:     /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
61:     public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
62:         Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
63:         try {

### `video/like/htf.java`

...
86:     @s5n("seqId")
87:     private final String f44781z;
88: 
89:     public htf(@NotNull String str, @NotNull String str2, @NotNull String str3, long j, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @NotNull String str14) {
90:         Intrinsics.checkNotNullParameter(str, "seqId");
91:         Intrinsics.checkNotNullParameter(str2, "resCode");
92:         Intrinsics.checkNotNullParameter(str3, "totalGiftScore");
93:         Intrinsics.checkNotNullParameter(str4, "userName");
94:         Intrinsics.checkNotNullParameter(str5, "userHeadUrl");
95:         Intrinsics.checkNotNullParameter(str6, "blastingImageUrl");
96:         Intrinsics.checkNotNullParameter(str7, "awardIconUrl");
97:         Intrinsics.checkNotNullParameter(str8, "awardType");
...
117:         this.f44774h = str13;
118:         this.f44775i = str14;
119:     }
120: 
121:     public /* synthetic */ htf(String str, String str2, String str3, long j, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i, DefaultConstructorMarker defaultConstructorMarker) {
122:         this(str, str2, str3, j, str4, str5, str6, str7, (i & 256) != 0 ? "1" : str8, (i & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? MakeCommonException.ERROR_CODE_OTHER : str9, str10, str11, str12, str13, str14);
123:     }
124: 
125:     @NotNull
126:     /* renamed from: a */
127:     public final String m42966a() {
128:         return this.f44780y;

### `video/like/hud.java`

...
98:         this.f44809n = str5;
99:         this.f44810o = map;
100:     }
101: 
102:     public /* synthetic */ hud(String str, Context context, ira iraVar, fda fdaVar, String str2, int i, int i2, int i3, String str3, byte[] bArr, String str4, String str5, Map map, int i4, DefaultConstructorMarker defaultConstructorMarker) {
103:         this(str, context, iraVar, fdaVar, str2, i, i2, i3, str3, (i4 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? new byte[0] : bArr, (i4 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? "" : str4, (i4 & 2048) != 0 ? "" : str5, (i4 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? new LinkedHashMap() : map);
104:     }
105: 
106:     /* JADX INFO: Access modifiers changed from: private */
107:     /* renamed from: g */
108:     public final void m42997g(rhi rhiVar) {
109:         if (rhiVar != null) {

### `video/like/hz6.java`

...
60:         this.f44903u = true;
61:         this.f44902a = true;
62:         MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(str);
63:         this.f44906x = mediaCodecCreateEncoderByType;
64:         try {
65:             Intrinsics.checkNotNull(mediaCodecCreateEncoderByType);
66:             mediaCodecCreateEncoderByType.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 1);
67:         } catch (Exception e) {
68:             jkf jkfVar = jkf.f46658z;
69:             jkf.m44296y("VideoEncoderCore", "Media Encoder configure failed.", e);
70:         }
71:         if (StringsKt.o(str, "video", false)) {
72:             try {
73:                 MediaCodec mediaCodec = this.f44906x;
74:                 Intrinsics.checkNotNull(mediaCodec);
75:                 this.f44908z = mediaCodec.createInputSurface();
76:             } catch (Exception e2) {
77:                 jkf jkfVar2 = jkf.f46658z;
78:                 jkf.m44296y("VideoEncoderCore", "createInputSurface failed.", e2);
79:             }
80:         }
81:         try {
82:             MediaCodec mediaCodec2 = this.f44906x;
83:             Intrinsics.checkNotNull(mediaCodec2);
84:             mediaCodec2.start();
85:         } catch (MediaCodec.CodecException unused) {
86:         }
87:         this.f44905w = new MediaCodec.BufferInfo();
88:     }
89: 
...
106:     public final void m43062w() {
107:         int i = pkf.f52394y;
108:         Intrinsics.checkNotNullParameter(new Object[0], "args");
109:         MediaCodec mediaCodec = this.f44906x;
110:         if (mediaCodec != null) {
111:             Intrinsics.checkNotNull(mediaCodec);
112:             mediaCodec.stop();
113:             MediaCodec mediaCodec2 = this.f44906x;
114:             Intrinsics.checkNotNull(mediaCodec2);
115:             mediaCodec2.release();
116:             this.f44906x = null;
117:         }
118:         jz6 jz6Var = this.f44904v;
119:         if (jz6Var != null) {
120:             Intrinsics.checkNotNull(jz6Var);
...
129:         MediaCodec mediaCodec = this.f44906x;
130:         if (mediaCodec == null || audioRecord == null) {
131:             return;
132:         }
133:         try {
134:             Intrinsics.checkNotNull(mediaCodec);
135:             iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
136:         } catch (Exception e) {
137:             jkf jkfVar = jkf.f46658z;
138:             jkf.m44296y("VideoEncoderCore", "Encoder dequeueInputBuffer error", e);
139:             iDequeueInputBuffer = -1;
140:         }
141:         if (iDequeueInputBuffer >= 0) {
142:             MediaCodec mediaCodec2 = this.f44906x;
143:             Intrinsics.checkNotNull(mediaCodec2);
144:             ByteBuffer inputBuffer = mediaCodec2.getInputBuffer(iDequeueInputBuffer);
145:             Intrinsics.checkNotNull(inputBuffer);
146:             inputBuffer.clear();
147:             int i2 = audioRecord.read(inputBuffer, i);
148:             if (i2 > 0) {
149:                 if (z2) {
150:                     MediaCodec mediaCodec3 = this.f44906x;
151:                     Intrinsics.checkNotNull(mediaCodec3);
152:                     mediaCodec3.queueInputBuffer(iDequeueInputBuffer, 0, i2, 0L, z ? 0 : 4);
153:                 } else {
154:                     MediaCodec mediaCodec4 = this.f44906x;
155:                     Intrinsics.checkNotNull(mediaCodec4);
156:                     mediaCodec4.queueInputBuffer(iDequeueInputBuffer, 0, i2, j, z ? 0 : 4);
157:                 }
158:             }
159:         }
160:         m43065z(false, false);
161:     }
...
172:         if (z) {
173:             int i = pkf.f52394y;
174:             Intrinsics.checkNotNullParameter(new Object[0], "args");
175:             try {
176:                 MediaCodec mediaCodec = this.f44906x;
177:                 Intrinsics.checkNotNull(mediaCodec);
178:                 mediaCodec.signalEndOfInputStream();
179:             } catch (Exception unused) {
180:             }
181:         }
182:         MediaCodec mediaCodec2 = this.f44906x;
183:         Intrinsics.checkNotNull(mediaCodec2);
184:         ByteBuffer[] outputBuffers = mediaCodec2.getOutputBuffers();
185:         Intrinsics.checkNotNullExpressionValue(outputBuffers, "getOutputBuffers(...)");
186:         while (true) {
187:             try {
188:                 MediaCodec mediaCodec3 = this.f44906x;
189:                 Intrinsics.checkNotNull(mediaCodec3);
190:                 int iDequeueOutputBuffer = mediaCodec3.dequeueOutputBuffer(bufferInfo, KevaImpl.PrivateConstants.REPORT_VALUE_SIZE_THRESHOLD);
191:                 if (iDequeueOutputBuffer == -1) {
192:                     if (!z) {
193:                         return;
194:                     }
195:                     int i2 = pkf.f52394y;
196:                     Intrinsics.checkNotNullParameter(new Object[0], "args");
197:                 } else if (iDequeueOutputBuffer == -3) {
198:                     MediaCodec mediaCodec4 = this.f44906x;
199:                     Intrinsics.checkNotNull(mediaCodec4);
200:                     outputBuffers = mediaCodec4.getOutputBuffers();
201:                     Intrinsics.checkNotNullExpressionValue(outputBuffers, "getOutputBuffers(...)");
202:                 } else if (iDequeueOutputBuffer == -2) {
203:                     MediaCodec mediaCodec5 = this.f44906x;
204:                     Intrinsics.checkNotNull(mediaCodec5);
205:                     MediaFormat outputFormat = mediaCodec5.getOutputFormat();
206:                     Intrinsics.checkNotNullExpressionValue(outputFormat, "getOutputFormat(...)");
207:                     jkf jkfVar = jkf.f46658z;
208:                     jkf.m44297z("VideoEncoderCore", "encoder output format changed: " + outputFormat);
209:                     if (z2) {
210:                         vcg vcgVar = this.f44907y;
...
253:                                 Intrinsics.checkNotNull(byteBuffer);
254:                                 vcgVar5.m52362z(byteBuffer, bufferInfo);
255:                             }
256:                         }
257:                         MediaCodec mediaCodec7 = this.f44906x;
258:                         Intrinsics.checkNotNull(mediaCodec7);
259:                         mediaCodec7.releaseOutputBuffer(iDequeueOutputBuffer, false);
260:                         if ((bufferInfo.flags & 4) != 0) {
261:                             if (z) {
262:                                 int i4 = pkf.f52394y;
263:                                 Intrinsics.checkNotNullParameter(new Object[0], "args");
264:                                 return;

### `video/like/i0k.java`

...
17:     /* renamed from: z */
18:     @NotNull
19:     private final String f44923z;
20: 
21:     public i0k(@NotNull String str, @NotNull String str2, short s2) {
22:         Intrinsics.checkNotNullParameter(str, "emailAddress");
23:         Intrinsics.checkNotNullParameter(str2, "password");
24:         this.f44923z = str;
25:         this.f44922y = str2;
26:         this.f44921x = s2;
27:     }
28: 

### `video/like/i22.java`

...
106:         this.f44966h = str6;
107:         this.f44967i = str7;
108:     }
109: 
110:     public /* synthetic */ i22(int i, String str, int i2, int i3, int i4, int i5, int i6, int i7, int i8, String str2, String str3, String str4, String str5, String str6, String str7, int i9, DefaultConstructorMarker defaultConstructorMarker) {
111:         this((i9 & 1) != 0 ? 0 : i, (i9 & 2) != 0 ? "" : str, (i9 & 4) != 0 ? 0 : i2, (i9 & 8) != 0 ? 0 : i3, (i9 & 16) != 0 ? 0 : i4, (i9 & 32) != 0 ? 0 : i5, (i9 & 64) != 0 ? 0 : i6, (i9 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? 0 : i7, (i9 & 256) == 0 ? i8 : 0, (i9 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? "" : str2, (i9 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? "" : str3, (i9 & 2048) != 0 ? "" : str4, (i9 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? "" : str5,
112:     }
113: 
114:     /* renamed from: a */
115:     public final int m43086a() {
116:         return this.f44961c;
117:     }

### `video/like/if6.java`

...
15:     /* renamed from: z */
16:     @NotNull
17:     private final EOAuthErrCode f45349z;
18: 
19:     public if6(@NotNull EOAuthErrCode eOAuthErrCode, @NotNull String str) {
20:         Intrinsics.checkNotNullParameter(eOAuthErrCode, "resCode");
21:         Intrinsics.checkNotNullParameter(str, "resMsg");
22:         this.f45349z = eOAuthErrCode;
23:         this.f45348y = str;
24:     }
25: 
26:     public final boolean equals(@Nullable Object obj) {

### `video/like/iwe.java`

...
158:             }
159:         }
160:     }
161: 
162:     public /* synthetic */ iwe(String str, FrameLayout frameLayout, int i, int i2, int i3, kwe kweVar, long j, long j2, TimeInterpolator timeInterpolator, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
163:         this((i5 & 1) != 0 ? "LivePrinterCardGroup" : str, frameLayout, (i5 & 4) != 0 ? 0 : i, (i5 & 8) != 0 ? 0 : i2, (i5 & 16) != 0 ? 0 : i3, kweVar, (i5 & 64) != 0 ? 300L : j, (i5 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? 500L : j2, (i5 & 256) != 0 ? new LinearInterpolator() : timeInterpolator, (i5 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? PlaybackException.ERROR_CODE_IO_UNSPECIFIED : i4);
164:     }
165: 
166:     /* JADX INFO: Access modifiers changed from: private */
167:     /* JADX WARN: Multi-variable type inference failed */
168:     /* renamed from: c */
169:     public final void m43767c() {

### `video/like/iwf.java`

...
36: 
37:     /* renamed from: z */
38:     private final boolean f45915z;
39: 
40:     public iwf(boolean z, int i, @Nullable String str, @NotNull String str2, @NotNull String str3, short s2, @NotNull String str4, @Nullable Map<String, String> map) {
41:         Intrinsics.checkNotNullParameter(str2, "emailAddress");
42:         Intrinsics.checkNotNullParameter(str3, "pinCode");
43:         Intrinsics.checkNotNullParameter(str4, "newPassword");
44:         this.f45915z = z;
45:         this.f45914y = i;
46:         this.f45913x = str;
47:         this.f45912w = str2;
48:         this.f45911v = str3;

### `video/like/ixf.java`

...
67: 
68:     /* renamed from: z */
69:     @NonNull
70:     private final RelativeLayout f45938z;
71: 
72:     private ixf(@NonNull RelativeLayout relativeLayout, @NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull SmsVerifyButton smsVerifyButton, @NonNull LinearLayout linearLayout2, @NonNull View view, @NonNull EditText editText, @NonNull EditText editText2, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull LinearLayout linearLayout3, @NonNull Toolbar toolbar, @NonNull EmailSuffixView emailSuffixView) {
73:         this.f45938z = relativeLayout;
74:         this.f45937y = linearLayout;
75:         this.f45936x = textView;
76:         this.f45935w = smsVerifyButton;
77:         this.f45934v = linearLayout2;
78:         this.f45933u = view;
...
136:                                                             i = 1996554279;
137:                                                             if (((TextView) flk.m41261z(1996554279, viewInflate)) != null) {
138:                                                                 i = 1996554283;
139:                                                                 EmailSuffixView emailSuffixViewM41261z = flk.m41261z(1996554283, viewInflate);
140:                                                                 if (emailSuffixViewM41261z != null) {
141:                                                                     return new ixf((RelativeLayout) viewInflate, linearLayout, textView, smsVerifyButtonM41261z, linearLayout2, viewM41261z, editText, editText2, imageView, imageView2, linearLayout3, toolbarM41261z, emailSuffixViewM41261z);
142:                                                                 }
143:                                                             }
144:                                                         }
145:                                                     }
146:                                                 }
147:                                             }

### `video/like/jb6.java`

...
16: 
17:     /* renamed from: y */
18:     private static final int[] f46330y = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
19: 
20:     /* renamed from: x */
21:     private static final int[] f46329x = {64, TECameraResult.Info.TEE_CAMERA_WIDE_ANGLE, UserVerificationMethods.USER_VERIFY_PATTERN, 192, 224, 256, 384, 448, UserVerificationMethods.USER_VERIFY_NONE, 640, 768, 896, UserVerificationMethods.USER_VERIFY_ALL, 1152, 1280, 1536, 1920, 2048, 2304, TECameraUtils.CAPTURE_HQ_2X, 2688, 2816, 2823, 2944, 3072, 3840, CodedOutputStream.DEFAULT_BUFFER_SIZE, 6144, 7680};
22: 
23:     /* renamed from: z */
24:     public static C1022g0 m44072z(@Nullable String str, byte[] bArr, @Nullable String str2) {
25:         nyj nyjVar;
26:         if (bArr[0] == Byte.MAX_VALUE) {
27:             nyjVar = new nyj(bArr);

### `video/like/k3m.java`

...
1: package video.like;
2: 
3: import sg.bigo.likee.login.EMailVerifyCodeEntrance;
4: 
5: /* loaded from: /tmp/likee-dex/classes13.dex */
6: public final /* synthetic */ class k3m {
7: 
8:     /* renamed from: z */
9:     public static final /* synthetic */ int[] f47167z;
10: 
11:     static {
12:         int[] iArr = new int[EMailVerifyCodeEntrance.values().length];
13:         try {
14:             iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE.ordinal()] = 1;
15:         } catch (NoSuchFieldError unused) {
16:         }
17:         try {
18:             iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE.ordinal()] = 2;
19:         } catch (NoSuchFieldError unused2) {
20:         }
21:         try {
22:             iArr[EMailVerifyCodeEntrance.OPERATION_LOGIN_PIN_CODE.ordinal()] = 3;
23:         } catch (NoSuchFieldError unused3) {
24:         }
25:         try {
26:             iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_ONLY.ordinal()] = 4;
27:         } catch (NoSuchFieldError unused4) {
28:         }
29:         try {
30:             iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_REBIND.ordinal()] = 5;
31:         } catch (NoSuchFieldError unused5) {
32:         }
33:         f47167z = iArr;
34:     }
35: }

### `video/like/k4f.java`

...
32:                     Object obj2 = ((LinkedHashMap) aijVar.u()).get(Long.valueOf(j));
33:                     Intrinsics.checkNotNull(obj2);
34:                     String str = (String) ((sdm) obj2).x().get("room_line_num");
35:                     if (str == null || str.length() == 0) {
36:                         j4fVar.getClass();
37:                         Intrinsics.checkNotNullParameter(MakeCommonException.ERROR_CODE_OTHER, "<set-?>");
38:                     } else {
39:                         j4fVar.getClass();
40:                         Intrinsics.checkNotNullParameter(str, "<set-?>");
41:                     }
42:                 }
43:                 Object obj3 = ((LinkedHashMap) aijVar.u()).get(Long.valueOf(j));
...
55:                         }
56:                     }
57:                 }
58:             } else {
59:                 j4fVar.getClass();
60:                 Intrinsics.checkNotNullParameter(MakeCommonException.ERROR_CODE_OTHER, "<set-?>");
61:             }
62:             if (!aijVar.x().containsKey(Long.valueOf(j)) || (num = (Integer) aijVar.x().get(Long.valueOf(j))) == null) {
63:                 z = false;
64:             } else {
65:                 z = true;
66:                 if (num.intValue() != 1) {
67:                 }
68:             }
69:             if (!z) {
70:                 j4fVar.getClass();
71:                 Intrinsics.checkNotNullParameter(MakeCommonException.ERROR_CODE_OTHER, "<set-?>");
72:                 j4fVar.m43975ik(0L, false);
73:             }
74:             j4fVar.m43974gk().setValue(Boolean.valueOf(z));
75:         }
76:     }
77: 

### `video/like/l4p.java`

...
101:             typeface2 = Typeface.DEFAULT;
102:             Intrinsics.checkNotNullExpressionValue(typeface2, "DEFAULT");
103:         } else {
104:             typeface2 = typeface;
105:         }
106:         this(f7, f8, arrayList, i9, i10, z3, i11, typeface2, (i8 & 256) != 0 ? 28.0f : f3, (i8 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? 4.0f : f4, (i8 & UserVerificationMethods.USER_VERIFY_ALL) == 0 ? f5 : 1.0f, (i8 & 2048) != 0 ? 0 : i4, (i8 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? 0 : i5, (i8 & 8192) == 0 ? z2 : false, (i8 & 16384) != 0 ? -1.0f : f6, (i8 & 32768) != 0 ? -1 : i6, (i8 & 65536) != 0 ? -1 : i7);
107:     }
108: 
109:     /* renamed from: A */
110:     public final void m45256A(@NotNull ArrayList arrayList) {
111:         Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
112:         this.f48088x = arrayList;

### `video/like/l89.java`

...
72:                             contentValues.put("yy_id", Integer.valueOf(userInfoStruct.id));
73:                             contentValues.put(LivePrepareFragment.SAVE_KEY_AUTH_TYPE, Integer.valueOf(userInfoStruct.authType));
74:                             contentValues.put("signature", userInfoStruct.signature);
75:                             contentValues.put("location", userInfoStruct.city);
76:                             contentValues.put(LiveHeadlineData.KEY_TIME, Long.valueOf(userStructLocalInfo.cacheInitTime));
77:                             contentValues.put("birthday", userInfoStruct.birthday);
78:                             contentValues.put("__sql_insert_or_replace__", Boolean.TRUE);
79:                             contentValues.put("user_auth", userInfoStruct.jStrPGC);
80:                             contentValuesArr[i] = contentValues;
81:                             i++;
82:                         }
83:                     }

### `video/like/mhl.java`

...
30: 
31:     /* renamed from: h */
32:     private static final int[][] f49323h = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};
33: 
34:     /* renamed from: i */
35:     private static final int[][] f49324i = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, FileMetaInfoQueryManager.MetaRotate.DEGREE_180, TECameraResult.Info.TEE_CAMERA_NIGHT_OPT, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, TECameraResult.Info.TEE_CAMERA_ARCORE, TEMediaCodecDecoder.TEMediaCodecType.TECODEC_VP8, 209, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{185, 133, 188, 142, 4, 12, 36, TECameraResult.Info.TET_CAM
36: 
37:     /* renamed from: j */
38:     private static final int[][] f49325j = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};
39: 
40:     /* renamed from: a */
41:     private final ArrayList f49326a = new ArrayList(11);

### `video/like/mir.java`

...
112:         }
113:         try {
114:             if (view instanceof TextView) {
115:                 charSequenceValueOf = ((TextView) view).getText();
116:                 if (view instanceof Switch) {
117:                     charSequenceValueOf = ((Switch) view).isChecked() ? "1" : MakeCommonException.ERROR_CODE_OTHER;
118:                 }
119:             } else if (view instanceof Spinner) {
120:                 charSequenceValueOf = (((Spinner) view).getCount() <= 0 || (selectedItem = ((Spinner) view).getSelectedItem()) == null) ? null : selectedItem.toString();
121:             } else if (view instanceof DatePicker) {
122:                 int year = ((DatePicker) view).getYear();
123:                 int month = ((DatePicker) view).getMonth();

### `video/like/mwe.java`

...
33:         new C13901z(null);
34:     }
35: 
36:     public mwe(@NotNull List<rwe> list, int i, int i2, @NotNull String str) {
37:         Intrinsics.checkNotNullParameter(list, "list");
38:         Intrinsics.checkNotNullParameter(str, "printerCode");
39:         this.f49741z = list;
40:         this.f49740y = i;
41:         this.f49739x = i2;
42:         this.f49738w = str;
43:     }
44: 
45:     /* renamed from: z */
46:     public static mwe m46416z(mwe mweVar, int i, int i2, String str) {
47:         List<rwe> list = mweVar.f49741z;
48:         Intrinsics.checkNotNullParameter(list, "list");
49:         Intrinsics.checkNotNullParameter(str, "printerCode");
50:         return new mwe(list, i, i2, str);
51:     }
52: 
53:     public final boolean equals(@Nullable Object obj) {
54:         if (this == obj) {
55:             return true;

### `video/like/n83.java`

...
57:         l01.z(-460545, map, "ghostwhite", -10496, "gold");
58:         map.put("goldenrod", -2448096);
59:         map.put("gray", -8355712);
60:         l01.z(-16744448, map, "green", -5374161, "greenyellow");
61:         m83.z(-983056, -8355712, "grey", "honeydew", map);
62:         l01.z(-38476, map, "hotpink", -3318692, "indianred");
63:         l01.z(-11861886, map, "indigo", -16, "ivory");
64:         l01.z(-989556, map, "khaki", -1644806, "lavender");
65:         l01.z(-3851, map, "lavenderblush", -8586240, "lawngreen");
66:         l01.z(-1331, map, "lemonchiffon", -5383962, "lightblue");
67:         l01.z(-1015680, map, "lightcoral", -2031617, "lightcyan");
68:         map.put("lightgoldenrodyellow", -329006);

### `video/like/nke.java`

...
52:             activityWebDialog.setData(zVar.z());
53:             activityWebDialog.setDismissListener(new oke(liveGiftHotSpotComponent));
54:             activityWebDialog.show(((eaa) ((AbstractComponent) liveGiftHotSpotComponent).v).getActivity(), LiveGiftHotSpotComponent.f20958j);
55:             liveGiftHotSpotComponent.f20963h = activityWebDialog;
56:             tcf likeBaseReporter = LikeBaseReporter.getInstance(623, tcf.class);
57:             HeadlineGiftOuterClass.HotPageItem hotPageItem = (HeadlineGiftOuterClass.HotPageItem) liveGiftHotSpotComponent.m20496F9().m20528tk().getValue();
58:             String fromAvatar = hotPageItem != null ? hotPageItem.getFromAvatar() : null;
59:             likeBaseReporter.with("hot_is_have_king", (fromAvatar == null || fromAvatar.length() <= 0) ? MakeCommonException.ERROR_CODE_OTHER : "1").report();
60:         }
61:     }
62: }

### `video/like/nxl.java`

...
12: import kotlin.jvm.internal.DefaultConstructorMarker;
13: import kotlin.jvm.internal.Intrinsics;
14: import material.core.MaterialDialog;
15: import org.jetbrains.annotations.NotNull;
16: import org.jetbrains.annotations.Nullable;
17: import sg.bigo.likee.login.EMailVerifyCodeEntrance;
18: import sg.bigo.likee.login.EmailBusinessType;
19: import sg.bigo.live.setting.SimplifyPwSettingActivity;
20: import video.like.beans.UserRegisterInfo;
21: 
22: /* loaded from: /tmp/likee-dex/classes13.dex */
23: public final class nxl {
...
72:                     Intrinsics.checkNotNullParameter(nxlVar2, "this$0");
73:                     if (nxlVar2.f50698u.m1()) {
74:                         return;
75:                     }
76:                     enf enfVarY = enf.y();
77:                     EMailVerifyCodeEntrance eMailVerifyCodeEntranceMo36865k = nxlVar2.f50703z.mo36865k();
78:                     Intrinsics.checkNotNullParameter(eMailVerifyCodeEntranceMo36865k, "entrance");
79:                     int i4 = k3m.f47167z[eMailVerifyCodeEntranceMo36865k.ordinal()];
80:                     if (i4 != 1) {
81:                         i3 = 2;
82:                         if (i4 != 2 && i4 != 3) {
83:                             i3 = (i4 == 4 || i4 == 5) ? 3 : 0;
84:                         }
85:                     } else {
...
135:                 public final void run() {
136:                     nxl nxlVar2 = nxlVar;
137:                     Intrinsics.checkNotNullParameter(nxlVar2, "this$0");
138:                     long jCurrentTimeMillis = (System.currentTimeMillis() - nxlVar2.f50703z.mo36862H0()) / 1000;
139:                     enf enfVarY = enf.y();
140:                     EMailVerifyCodeEntrance eMailVerifyCodeEntranceMo36865k = nxlVar2.f50703z.mo36865k();
141:                     Intrinsics.checkNotNullParameter(eMailVerifyCodeEntranceMo36865k, "entrance");
142:                     int i2 = k3m.f47167z[eMailVerifyCodeEntranceMo36865k.ordinal()];
143:                     int i3 = 1;
144:                     if (i2 != 1) {
145:                         if (i2 != 2) {
146:                             i3 = 3;
147:                             if (i2 == 3) {
148:                                 i3 = 2;

### `video/like/o8q.java`

...
42:         return ((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)));
43:     }
44: 
45:     @NotNull
46:     public final String toString() {
47:         return "UplinkCheckPinFailedData(code=" + this.f50947z + ", data=" + this.f50946y + ", startTime=" + this.f50945x + ")";
48:     }
49: 
50:     /* renamed from: x */
51:     public final long m47185x() {
52:         return this.f50945x;
53:     }

### `video/like/oc7.java`

...
112: 
113:     @Override // video.like.bja
114:     /* renamed from: p */
115:     public final void mo38726p(@NotNull String str, @NotNull NLEVideoEncodeSettings nLEVideoEncodeSettings, @NotNull EOExportCompileListenerAdapter eOExportCompileListenerAdapter) {
116:         Intrinsics.checkNotNullParameter(str, "outputPath");
117:         Intrinsics.checkNotNullParameter(nLEVideoEncodeSettings, "settings");
118:         Intrinsics.checkNotNullParameter(eOExportCompileListenerAdapter, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
119:         jkf jkfVar = jkf.f46658z;
120:         jkf.m44295x(m42150x1(), "compile called");
121:         m42149w1().getExporterApi().compile(str, nLEVideoEncodeSettings, eOExportCompileListenerAdapter);
122:     }
123: 

### `video/like/ohq.java`

...
73:             }
74:             yYAvatar.setAvatar(new AvatarData(str, (String) null, 2, (DefaultConstructorMarker) null));
75:             TextView textView = xf5Var.w;
76:             String name = liveOneKeyFollowUserBean.getUserInfoStruct().getName();
77:             textView.setText(name != null ? name : "");
78:             int iA = fkq.a(liveOneKeyFollowUserBean.getUserInfoStruct().interestAge, liveOneKeyFollowUserBean.getUserInfoStruct().birthday);
79:             ImageView imageView = xf5Var.x;
80:             String str2 = liveOneKeyFollowUserBean.getUserInfoStruct().gender;
81:             imageView.setImageResource((str2 == null || (sexM49952v = rxg.m49952v(str2)) == null) ? 2131232665 : rxg.m49956z(sexM49952v));
82:             xf5Var.v.setText(liveOneKeyFollowUserBean.isShowLocation() ? lag.z(iA, liveOneKeyFollowUserBean.getLocationStr(), ",") : String.valueOf(iA));
83:             ImageView imageView2 = xf5Var.y;
84:             Intrinsics.checkNotNullExpressionValue(imageView2, "ivCheck");

### `video/like/on6.java`

...
244:             SplitError splitError3 = SplitError.POSITION_TOO_CLOSE_TO_BOUNDARIES;
245:             c4224z.onError(splitError3.getCode(), splitError3.getMsg());
246:             return null;
247:         }
248:         NLETrack mainTrack2 = m42148v1().getModel().getMainTrack();
249:         PairSlotSlot pairSlotSlotSplitGetBackSlotPair = mainTrack2 != null ? mainTrack2.splitGetBackSlotPair(currentPosition) : null;
250:         if (pairSlotSlotSplitGetBackSlotPair != null) {
251:             if (pairSlotSlotSplitGetBackSlotPair.getFirst() == null || pairSlotSlotSplitGetBackSlotPair.getSecond() == null) {
252:                 pairSlotSlotSplitGetBackSlotPair = null;
253:             }
254:             if (pairSlotSlotSplitGetBackSlotPair != null) {
255:                 SplitError splitError4 = SplitError.SUCCESS;
256:                 c4224z.onError(splitError4.getCode(), splitError4.getMsg());
257:                 pairSlotSlotSplitGetBackSlotPair.getFirst().setEndTransition(null);
258:                 rtm.m49836z(m42148v1(), commitLevel);
259:                 return new Pair(pairSlotSlotSplitGetBackSlotPair.getFirst(), pairSlotSlotSplitGetBackSlotPair.getSecond());
260:             }
261:         }
262:         SplitError splitError5 = SplitError.UNKNOWN_ERROR;
263:         c4224z.onError(splitError5.getCode(), splitError5.getMsg());
264:         return null;
265:     }

### `video/like/otp.java`

...
3: import kotlin.jvm.internal.DefaultConstructorMarker;
4: import org.jetbrains.annotations.NotNull;
5: import org.jetbrains.annotations.Nullable;
6: 
7: /* loaded from: /tmp/likee-dex/classes21.dex */
8: public final class otp {
9: 
10:     /* renamed from: y */
11:     private final long f51471y;
12: 
13:     /* renamed from: z */
14:     private final long f51472z;
15: 
16:     public otp() {
17:         this(0L, 0L, 3, null);
18:     }
19: 
20:     public otp(long j, long j2) {
21:         this.f51472z = j;
22:         this.f51471y = j2;
23:     }
24: 
25:     public /* synthetic */ otp(long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
26:         this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2);
27:     }
28: 
29:     public final boolean equals(@Nullable Object obj) {
30:         if (this == obj) {
31:             return true;
32:         }
33:         if (!(obj instanceof otp)) {
34:             return false;
35:         }
36:         otp otpVar = (otp) obj;
37:         return this.f51472z == otpVar.f51472z && this.f51471y == otpVar.f51471y;
38:     }
39: 
40:     public final int hashCode() {
41:         long j = this.f51472z;
42:         int i = ((int) (j ^ (j >>> 32))) * 31;
43:         long j2 = this.f51471y;

### `video/like/ptp.java`

...
159:     @NotNull
160:     private final ueh f52678t;
161: 
162:     /* renamed from: u */
163:     @NotNull
164:     private final ueh<otp> f52679u;
165: 
166:     /* renamed from: v */
167:     @NotNull
168:     private final ueh<NLEModel> f52680v;
169: 
170:     /* renamed from: x */
...
256:     }
257: 
258:     public ptp() {
259:         ueh<NLEModel> uehVar = new ueh<>();
260:         this.f52680v = uehVar;
261:         ueh<otp> uehVar2 = new ueh<>();
262:         this.f52679u = uehVar2;
263:         ueh<Boolean> uehVar3 = new ueh<>();
264:         uehVar3.setValue(Boolean.FALSE);
265:         this.f52661b = uehVar3;
266:         ueh<Boolean> uehVar4 = new ueh<>();
267:         uehVar4.setValue(Boolean.TRUE);
...
929:                 ptpVar.f52668j.setValue(arrayList6);
930:                 ptpVar.f52669k.setValue(arrayList5);
931:                 ptpVar.f52670l.setValue(arrayList2);
932:             }
933:         }
934:         ueh<otp> uehVar3 = ptpVar.f52679u;
935:         VecNLETrackSPtr tracks3 = nLEModel.getTracks();
936:         Intrinsics.checkNotNullExpressionValue(tracks3, str);
937:         ArrayList arrayList13 = new ArrayList();
938:         for (NLETrack nLETrack5 : tracks3) {
939:             NLETrack nLETrack6 = nLETrack5;
940:             if (!Intrinsics.areEqual(nLETrack6.getExtra("follow_max"), "FALSE") && nLETrack6.getEnable()) {
...
948:             if (nLETrack7.getMaxEnd() > maxEnd) {
949:                 maxEnd = nLETrack7.getMaxEnd();
950:             }
951:         }
952:         NLETrack mainTrack3 = nLEModel.getMainTrack();
953:         uehVar3.setValue(new otp(maxEnd, mainTrack3 != null ? mainTrack3.getMaxEnd() : 0L));
954:         ptpVar.f52680v.setValue(nLEModel);
955:         ptpVar.f52661b.postValue(Boolean.valueOf(!rtm.m49828j(nLEModel)));
956:         ptpVar.f52662c.setValue(Boolean.TRUE);
957:         ptpVar.f52683y = nLEModel;
958:         ptpVar.f52682x = nLEModel2;
959:         if (ptpVar.f52681w) {

### `video/like/q2n.java`

...
67:         return iHashCode2 + (nynVar != null ? nynVar.hashCode() : 0);
68:     }
69: 
70:     @NotNull
71:     public final String toString() {
72:         return "SendStarResData(remainStarCount=" + this.f52886z + ", retCode=" + this.f52885y + ", sendCount=" + this.f52884x + ", userName=" + this.f52883w + ", commentToken=" + this.f52882v + ", fromAd=" + this.f52881u + ", giftSplInfo=" + this.f52880a + ")";
73:     }
74: 
75:     @Nullable
76:     /* renamed from: u */
77:     public final String m48566u() {
78:         return this.f52883w;

### `video/like/q8q.java`

...
47:         return ((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)));
48:     }
49: 
50:     @NotNull
51:     public final String toString() {
52:         return "UplinkPinCodeData(localVerify=" + this.f53088z + ", uplinkPhoneNum=" + this.f53087y + ", uplinkPinCode=" + this.f53086x + ")";
53:     }
54: 
55:     /* renamed from: x */
56:     public final long m48677x() {
57:         return this.f53086x;
58:     }

### `video/like/qh6.java`

...
141: 
142:     /* renamed from: q */
143:     public final void m48766q(@NotNull ExoPlaybackException exoPlaybackException) {
144:         Intrinsics.checkNotNullParameter(exoPlaybackException, "error");
145:         ph6 ph6Var = this.f53260z;
146:         ph6Var.f52238f.sendMessage(ph6Var.f52238f.obtainMessage(8, "errorCode: " + exoPlaybackException.getErrorCodeName() + ", msg: " + exoPlaybackException.getMessage() + "}"));
147:     }
148: 
149:     /* renamed from: r */
150:     public final /* synthetic */ void m48767r(Metadata metadata) {
151:     }
152: 

### `video/like/qir.java`

...
147:             Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
148:             view.draw(new Canvas(bitmapCreateBitmap));
149:             ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
150:             bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 10, byteArrayOutputStream);
151:             String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
152:             Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(outputStream.toByteArray(), Base64.NO_WRAP)");
153:             return strEncodeToString;
154:         }
155:     }
156: 
157:     /* renamed from: video.like.qir$z */
158:     public static final class C14212z {

### `video/like/qvb.java`

...
33:         }
34:         float fAbs = Math.abs(this.f53710z);
35:         WheelView wheelView = this.f53708x;
36:         if (fAbs >= 0.0f && Math.abs(this.f53710z) <= 20.0f) {
37:             wheelView.m28377y();
38:             wheelView.getHandler().sendEmptyMessage(PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
39:             return;
40:         }
41:         float f2 = (int) (this.f53710z / 100.0f);
42:         wheelView.setTotalScrollY(wheelView.getTotalScrollY() - f2);
43:         if (!wheelView.m28376u()) {
44:             float itemHeight = wheelView.getItemHeight();

### `video/like/r29.java`

...
17:     /* renamed from: z */
18:     @NotNull
19:     private final String f53897z;
20: 
21:     public r29(@NotNull String str, int i, boolean z) {
22:         Intrinsics.checkNotNullParameter(str, "emailAddress");
23:         this.f53897z = str;
24:         this.f53896y = i;
25:         this.f53895x = z;
26:     }
27: 
28:     public /* synthetic */ r29(String str, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {

### `video/like/r8q.java`

...
36:         return ((((this.f54052z ? 1231 : 1237) * 31) + this.f54051y) * 31) + this.f54050x;
37:     }
38: 
39:     @NotNull
40:     public final String toString() {
41:         return "UplinkPinCodeFailedData(localVerify=" + this.f54052z + ", code=" + this.f54051y + ", requiredPincodeType=" + this.f54050x + ")";
42:     }
43: 
44:     /* renamed from: y */
45:     public final boolean m49292y() {
46:         return this.f54052z;
47:     }

### `video/like/s4q.java`

...
7: import com.yy.iheima.outlets.YYServiceUnboundException;
8: import kotlin.jvm.internal.DefaultConstructorMarker;
9: import kotlin.jvm.internal.Intrinsics;
10: import org.jetbrains.annotations.NotNull;
11: import org.jetbrains.annotations.Nullable;
12: import sg.bigo.likee.login.EMailVerifyCodeEntrance;
13: import sg.bigo.likee.login.EmailBusinessType;
14: import sg.bigo.live.setting.SimplifyPwSettingActivity;
15: import sg.bigo.sdk.blivestat.u;
16: 
17: /* loaded from: /tmp/likee-dex/classes13.dex */
18: public final class s4q {
...
27: 
28:     /* renamed from: video.like.s4q$x */
29:     public static final class C14382x implements lea {
30: 
31:         /* renamed from: y */
32:         final /* synthetic */ EMailVerifyCodeEntrance f55071y;
33: 
34:         C14382x(EMailVerifyCodeEntrance eMailVerifyCodeEntrance) {
35:             this.f55071y = eMailVerifyCodeEntrance;
36:         }
37: 
38:         /* renamed from: Ff */
39:         public final void m50137Ff(int i, @Nullable String str, @Nullable byte[] bArr) {
40:             int i2;
41:             s4q s4qVar = s4q.this;
42:             s4qVar.f55069y.S0();
43:             enf enfVarY = enf.y();
44:             EMailVerifyCodeEntrance eMailVerifyCodeEntranceMo36865k = s4qVar.f55070z.mo36865k();
45:             Intrinsics.checkNotNullParameter(eMailVerifyCodeEntranceMo36865k, "entrance");
46:             int i3 = k3m.f47167z[eMailVerifyCodeEntranceMo36865k.ordinal()];
47:             if (i3 != 1) {
48:                 i2 = 2;
49:                 if (i3 != 2 && i3 != 3) {
50:                     i2 = (i3 == 4 || i3 == 5) ? 3 : 0;
51:                 }
52:             } else {
...
73:             int i2;
74:             s4q s4qVar = s4q.this;
75:             s4qVar.f55069y.S0();
76:             long jCurrentTimeMillis = (System.currentTimeMillis() - s4qVar.f55070z.mo36862H0()) / 1000;
77:             enf enfVarY = enf.y();
78:             EMailVerifyCodeEntrance eMailVerifyCodeEntranceMo36865k = s4qVar.f55070z.mo36865k();
79:             Intrinsics.checkNotNullParameter(eMailVerifyCodeEntranceMo36865k, "entrance");
80:             int i3 = k3m.f47167z[eMailVerifyCodeEntranceMo36865k.ordinal()];
81:             if (i3 == 1) {
82:                 i2 = 1;
83:             } else if (i3 != 2) {
84:                 i2 = 3;
85:                 if (i3 == 3) {
86:                     i2 = 2;
...
96:             Intent intent = new Intent();
97:             intent.putExtra("pincode_cookie", str);
98:             intent.putExtra("mail", s4qVar.f55070z.mo36861G0());
99:             s4qVar.f55069y.setResult(-1, intent);
100:             s4qVar.f55069y.finish();
101:             EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_SET_PASSWORD;
102:             EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f55071y;
103:             if (eMailVerifyCodeEntrance2 == eMailVerifyCodeEntrance || eMailVerifyCodeEntrance2 == EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_RESET_PASSWORD) {
104:                 SimplifyPwSettingActivity.z.x(SimplifyPwSettingActivity.l0, s4qVar.f55069y, eMailVerifyCodeEntrance2 == EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_RESET_PASSWORD ? 16 : 1, s4qVar.f55070z.mo36861G0(), EmailBusinessType.TYPE_UPDATE_PASSWORD, s4qVar.f55070z.mo36864J0());
105:             }
106:             u.H().a0(s4qVar.f55069y.getApplicationContext(), "email");
107:         }
108:     }
109: 
110:     /* renamed from: video.like.s4q$y */
...
112: 
113:         /* renamed from: z */
114:         public static final /* synthetic */ int[] f55073z;
115: 
116:         static {
117:             int[] iArr = new int[EMailVerifyCodeEntrance.values().length];
118:             try {
119:                 iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_ONLY.ordinal()] = 1;
120:             } catch (NoSuchFieldError unused) {
121:             }
122:             try {
123:                 iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_REBIND.ordinal()] = 2;
124:             } catch (NoSuchFieldError unused2) {
125:             }
126:             try {
127:                 iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_SET_PASSWORD.ordinal()] = 3;
128:             } catch (NoSuchFieldError unused3) {
129:             }
130:             try {
131:                 iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_RESET_PASSWORD.ordinal()] = 4;
132:             } catch (NoSuchFieldError unused4) {
133:             }
134:             f55073z = iArr;
135:         }
136:     }
137: 
...
150:         this.f55070z = vcaVar;
151:         this.f55069y = vcaVar.getActivity();
152:     }
153: 
154:     /* renamed from: x */
155:     public final void m50136x(@NotNull EMailVerifyCodeEntrance eMailVerifyCodeEntrance) {
156:         Intrinsics.checkNotNullParameter(eMailVerifyCodeEntrance, "eEntrance");
157:         vca vcaVar = this.f55070z;
158:         if (TextUtils.isEmpty(vcaVar.mo36864J0()) || TextUtils.isEmpty(vcaVar.mo36861G0())) {
159:             pkp.z(2131891373, 1);
160:             return;
161:         }
162:         CompatBaseActivity<?> compatBaseActivity = this.f55069y;
163:         compatBaseActivity.mf(2131893378);
164:         int i = C14383y.f55073z[eMailVerifyCodeEntrance.ordinal()];
165:         byte value = i != 1 ? i != 2 ? (i == 3 || i == 4) ? EmailBusinessType.TYPE_UPDATE_PASSWORD.getValue() : EmailBusinessType.TYPE_VERIFY_MAIL.getValue() : EmailBusinessType.TYPE_REBIND_MAIL.getValue() : EmailBusinessType.TYPE_VERIFY_MAIL.getValue();
166:         try {
167:             ktd.z(vcaVar.mo36861G0(), vcaVar.mo36864J0(), value, new C14382x(eMailVerifyCodeEntrance));
168:         } catch (YYServiceUnboundException unused) {
169:             compatBaseActivity.S0();
170:         }
171:     }
172: }

### `video/like/sw2.java`

...
58:         return ((iHashCode + (phoneCallLogData != null ? phoneCallLogData.hashCode() : 0)) * 31) + this.f55780u;
59:     }
60: 
61:     @NotNull
62:     public final String toString() {
63:         return "CheckPinCodeAndSetPwdFailedData(reason=" + this.f55785z + ", data=" + this.f55784y + ", lbsSuccess=" + this.f55783x + ", pin=" + this.f55782w + ", callLog=" + this.f55781v + ", extraFlag=" + ((int) this.f55780u) + ")";
64:     }
65: 
66:     /* renamed from: v */
67:     public final int m50639v() {
68:         return this.f55785z;
69:     }

### `video/like/t19.java`

...
13:     /* renamed from: z */
14:     @NotNull
15:     private final String f55893z;
16: 
17:     public t19(@NotNull String str, int i) {
18:         Intrinsics.checkNotNullParameter(str, "emailAddress");
19:         this.f55893z = str;
20:         this.f55892y = i;
21:     }
22: 
23:     public final boolean equals(@Nullable Object obj) {
24:         if (this == obj) {

### `video/like/t6m.java`

...
21:     /* renamed from: z */
22:     @NotNull
23:     private final String f56138z;
24: 
25:     public t6m(@NotNull String str, @NotNull String str2, @NotNull String str3, short s2) {
26:         Intrinsics.checkNotNullParameter(str, "emailAddress");
27:         Intrinsics.checkNotNullParameter(str2, "pinCode");
28:         Intrinsics.checkNotNullParameter(str3, "newPassword");
29:         this.f56138z = str;
30:         this.f56137y = str2;
31:         this.f56136x = str3;
32:         this.f56135w = s2;
33:     }

### `video/like/tcg.java`

...
2: 
3: import android.content.Context;
4: import android.media.DeniedByServerException;
5: import android.media.MediaCodec;
6: import android.media.MediaDrm;
7: import android.media.NotProvisionedException;
8: import android.media.metrics.LogSessionId;
9: import android.media.metrics.MediaMetricsManager;
10: import android.media.metrics.PlaybackMetrics;
11: import android.media.metrics.PlaybackSession;
12: import android.media.metrics.TrackChangeEvent;
13: import android.os.SystemClock;
...
558:                         } else if (cause instanceof DrmSession.DrmSessionException) {
559:                             Throwable cause3 = cause.getCause();
560:                             cause3.getClass();
561:                             int i14 = xmq.f60677z;
562:                             if (i14 < 21 || !(cause3 instanceof MediaDrm.MediaDrmStateException)) {
563:                                 c14478z = (i14 < 23 || !ef0.x(cause3)) ? (i14 < 18 || !(cause3 instanceof NotProvisionedException)) ? (i14 < 18 || !(cause3 instanceof DeniedByServerException)) ? cause3 instanceof UnsupportedDrmException ? new C14478z(23, 0) : cause3 instanceof DefaultDrmSessionManager.MissingSchemeDataException ? new C14478z(28, 0) : new C14478z(30, 0) : new C14478z(29, 0) : new C14478z(24, 0) : new C14478z(27, 0);
564:                             } else {
565:                                 int iM53885n = xmq.m53885n(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
566:                                 switch (xmq.m53884m(iM53885n)) {
567:                                     case PlaybackException.ERROR_CODE_DRM_PROVISIONING_FAILED /* 6002 */:
568:                                         i13 = 24;
569:                                         break;

### `video/like/th6.java`

...
44:     public th6() {
45:         this(0, 0, 0, 0, null, false, false, null, null, 511, null);
46:     }
47: 
48:     public th6(int i, int i2, int i3, int i4, @NotNull NLE_ENCODE_PROFILE nle_encode_profile, boolean z, boolean z2, @Nullable Integer num, @Nullable Float f) {
49:         Intrinsics.checkNotNullParameter(nle_encode_profile, "outputEncodeProfile");
50:         this.f56451z = i;
51:         this.f56450y = i2;
52:         this.f56449x = i3;
53:         this.f56448w = i4;
54:         this.f56447v = nle_encode_profile;
55:         this.f56446u = z;

### `video/like/tsd.java`

...
66:     public final void m51216g(fhi fhiVar) {
67:         if (fhiVar != null) {
68:             if (fhiVar.m41208b() == 200) {
69:                 m51217h(0, fhiVar.m41211x(), fhiVar.m41210u(), fhiVar.m41207a(), fhiVar.m41209c());
70:             } else {
71:                 tjf.x("LbsCheckIfRegister", "LbsCheckIfRegister failed, resCode:" + fhiVar.m41208b());
72:                 m51217h(fhiVar.m41208b(), fhiVar.m41211x(), fhiVar.m41210u(), (byte) 0, (byte) 0);
73:             }
74:         }
75:         if (fhiVar == null) {
76:             m51218d();
77:         }

### `video/like/tt2.java`

...
21:     /* renamed from: z */
22:     @NotNull
23:     private final ChatRoomCreateResCode f56784z;
24: 
25:     public tt2(@NotNull ChatRoomCreateResCode chatRoomCreateResCode, long j, long j2, long j3) {
26:         Intrinsics.checkNotNullParameter(chatRoomCreateResCode, "resCode");
27:         this.f56784z = chatRoomCreateResCode;
28:         this.f56783y = j;
29:         this.f56782x = j2;
30:         this.f56781w = j3;
31:     }
32: 

### `video/like/tui.java`

...
96:         int i4 = this.f56840w;
97:         int i5 = this.f56839v;
98:         int i6 = this.f56838u;
99:         LinkedHashMap linkedHashMap = this.f56836b;
100:         LinkedHashMap linkedHashMap2 = this.f56837c;
101:         StringBuilder sbM53283y = wq4.m53283y(" PCS_GetFamilyCheckInRes{seqId=", i, ",resCode=", i2, ",isMember=");
102:         jo4.y(i3, i4, ",checkInState=", ",checkInDays=", sbM53283y);
103:         jo4.y(i5, i6, ",checkInScore=", ",checkInConf=", sbM53283y);
104:         sbM53283y.append(linkedHashMap);
105:         sbM53283y.append(",others=");
106:         sbM53283y.append(linkedHashMap2);
107:         sbM53283y.append("}");

### `video/like/tw2.java`

...
39:         return iHashCode + (phoneCallLogData == null ? 0 : phoneCallLogData.hashCode());
40:     }
41: 
42:     @NotNull
43:     public final String toString() {
44:         return "CheckPinCodeAndSetPwdSuccessData(pin=" + this.f56861z + ", callLog=" + this.f56860y + ")";
45:     }
46: 
47:     @NotNull
48:     /* renamed from: y */
49:     public final String m51285y() {
50:         return this.f56861z;

### `video/like/u29.java`

...
10:     /* renamed from: z */
11:     @NotNull
12:     private final String f57010z;
13: 
14:     public u29(@NotNull String str) {
15:         Intrinsics.checkNotNullParameter(str, "emailAddress");
16:         this.f57010z = str;
17:     }
18: 
19:     public final boolean equals(@Nullable Object obj) {
20:         if (this == obj) {
21:             return true;

### `video/like/u5d.java`

...
425:         this.f57084H = new mnk(this, "chosen_interest_upload_uid_v2", 0L);
426:         this.f57086I = new mnk(this, "chosen_interest_upload_t_v2", 0L);
427:         this.f57088J = new snk(this, "chosen_interest_gender", "");
428:         this.f57090K = new snk(this, "chosen_interest_last_gender", "");
429:         this.f57092L = new snk(this, "chosen_interest_age", "");
430:         this.f57094M = new snk(this, "chosen_interest_birth_year", "");
431:         this.f57096N = new snk(this, "chosen_interest_age_section", "");
432:         this.f57098O = new jnk(this, "chosen_interest_age_section_avg", 0);
433:         this.f57100P = new snk(this, "chosen_interest_last_age", "");
434:         this.f57102Q = new jnk(this, "chose_portrait_country", -1);
435:         new snk(this, "chose_video_language", "");
436:         this.f57104R = new enk(this, "is_new_user_from_395", false);

### `video/like/ugp.java`

...
507:                         str2 = strValueOf;
508:                     }
509:                     gva gvaVarV = gva.v(TECameraResult.Info.TET_BOOSTER_CAMERA_SERVER_TID);
510:                     i2 = itemViewType;
511:                     str3 = strValueOf;
512:                     gvaVarV.with("source", Integer.valueOf(gva.w())).with("msg_type", Byte.valueOf(bigoMessage.msgType)).with("to_uid", Long.valueOf(bigoMessage.chatId)).with("client_msgid", Long.valueOf(bigoMessage.sendSeq)).with("server_msgid", Long.valueOf(bigoMessage.serverSeq)).with("directional_msgid", Integer.valueOf((int) (bigoMessage.sendSeq >> 32))).with("group_id", groupId).with("is_bot", Boolean.valueOf(ClickUtilsExtKt.m8432u(bigoMessage))).with("is_multi_game_share", BGLiveShareMess
513:                     if (bigoMessage.msgType == 5) {
514:                         gvaVarV.with("optype", Integer.valueOf(new BGNoticeMessage(bigoMessage).getType()));
515:                     }
516:                     if (bigoMessage.msgType == 2) {
517:                         byte b3 = bigoMessage.status;
518:                         if (b3 == 3) {
...
563:                         strValueOf = str;
564:                         str2 = strValueOf;
565:                         gva gvaVarV2 = gva.v(TECameraResult.Info.TET_BOOSTER_CAMERA_SERVER_TID);
566:                         i2 = itemViewType;
567:                         str3 = strValueOf;
568:                         gvaVarV2.with("source", Integer.valueOf(gva.w())).with("msg_type", Byte.valueOf(bigoMessage.msgType)).with("to_uid", Long.valueOf(bigoMessage.chatId)).with("client_msgid", Long.valueOf(bigoMessage.sendSeq)).with("server_msgid", Long.valueOf(bigoMessage.serverSeq)).with("directional_msgid", Integer.valueOf((int) (bigoMessage.sendSeq >> 32))).with("group_id", groupId).with("is_bot", Boolean.valueOf(ClickUtilsExtKt.m8432u(bigoMessage))).with("is_multi_game_share", BGLiveShar
569:                         if (bigoMessage.msgType == 5) {
570:                         }
571:                         if (bigoMessage.msgType == 2) {
572:                         }
573:                         if (!TextUtils.isEmpty(strValueOf2)) {
574:                         }
...
589:                         str2 = strValueOf;
590:                         strValueOf2 = str2;
591:                         gva gvaVarV22 = gva.v(TECameraResult.Info.TET_BOOSTER_CAMERA_SERVER_TID);
592:                         i2 = itemViewType;
593:                         str3 = strValueOf;
594:                         gvaVarV22.with("source", Integer.valueOf(gva.w())).with("msg_type", Byte.valueOf(bigoMessage.msgType)).with("to_uid", Long.valueOf(bigoMessage.chatId)).with("client_msgid", Long.valueOf(bigoMessage.sendSeq)).with("server_msgid", Long.valueOf(bigoMessage.serverSeq)).with("directional_msgid", Integer.valueOf((int) (bigoMessage.sendSeq >> 32))).with("group_id", groupId).with("is_bot", Boolean.valueOf(ClickUtilsExtKt.m8432u(bigoMessage))).with("is_multi_game_share", BGLiveSha
595:                         if (bigoMessage.msgType == 5) {
596:                         }
597:                         if (bigoMessage.msgType == 2) {
598:                         }
599:                         if (!TextUtils.isEmpty(strValueOf2)) {
600:                         }

### `video/like/uqe.java`

...
114:         this.f57668i = qbkVar;
115:         this.f57669j = map;
116:     }
117: 
118:     public /* synthetic */ uqe(int i, int i2, int i3, int i4, int i5, long j, long j2, long j3, dck dckVar, dck dckVar2, List list, List list2, List list3, List list4, qbk qbkVar, Map map, int i6, DefaultConstructorMarker defaultConstructorMarker) {
119:         this(i, i2, i3, i4, i5, j, j2, j3, (i6 & 256) != 0 ? null : dckVar, (i6 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? null : dckVar2, (i6 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? null : list, (i6 & 2048) != 0 ? null : list2, (i6 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? null : list3, (i6 & 8192) != 0 ? null : list4, (i6 & 16384) != 0 ? null : qbkVar, (i6 & 32768) != 0 ? null : map);
120:     }
121: 
122:     /* renamed from: a */
123:     public final int m51797a() {
124:         return this.f57674y;
125:     }

### `video/like/usd.java`

...
99:                     bundle.putString("pincode_cookie", strM39998u);
100:                     bundle.putByteArray("salt", bArrM39997b);
101:                     fdaVar.onResult(bundle);
102:                 }
103:             } else {
104:                 tjf.x("LbsCheckMailPinCode", "LbsCheckPinCode failed, resCode:" + dhiVar.m39996a());
105:                 int iM39996a2 = dhiVar.m39996a();
106:                 String strM39998u2 = dhiVar.m39998u();
107:                 byte[] bArrM39997b2 = dhiVar.m39997b();
108:                 if (fdaVar != null) {
109:                     Bundle bundle2 = new Bundle();
110:                     bundle2.putInt("result_code", iM39996a2);
...
119:         }
120:     }
121: 
122:     /* renamed from: d */
123:     public final void m51834d() {
124:         tjf.x("LbsCheckMailPinCode", "LbsCheckPinCode.onAllFailed");
125:         fda fdaVar = this.f57706f;
126:         if (fdaVar != null) {
127:             Bundle bundle = new Bundle();
128:             bundle.putInt("result_code", 13);
129:             bundle.putString("pincode_cookie", null);
130:             bundle.putByteArray("salt", null);

### `video/like/uw2.java`

...
54:         return iHashCode + (phoneCallLogData != null ? phoneCallLogData.hashCode() : 0);
55:     }
56: 
57:     @NotNull
58:     public final String toString() {
59:         return "CheckPinCodeForLoginFailedData(reason=" + this.f57796z + ", data=" + this.f57795y + ", lbsSuccess=" + this.f57794x + ", pin=" + this.f57793w + ", callLog=" + this.f57792v + ")";
60:     }
61: 
62:     /* renamed from: v */
63:     public final int m51897v() {
64:         return this.f57796z;
65:     }

### `video/like/v0r.java`

...
36: import sg.bigo.live.community.mediashare.detail.newpage.l0;
37: import sg.bigo.live.community.mediashare.detail.newpage.v;
38: import sg.bigo.live.community.mediashare.detail.viewmodel.VideoDetailViewModelImpl;
39: import sg.bigo.live.community.mediashare.detail.viewmodel.n;
40: import sg.bigo.live.community.mediashare.detail.viewmodel.u;
41: import sg.bigo.live.community.mediashare.puller.HotSpotPolyPuller;
42: import sg.bigo.live.community.mediashare.puller.a0;
43: import sg.bigo.live.community.mediashare.puller.f;
44: import sg.bigo.live.community.mediashare.puller.s0;
45: import sg.bigo.live.community.mediashare.sdkvideoplayer.x;
46: import sg.bigo.live.community.mediashare.staggeredgridview.MediaShareFoundFragment;
47: import sg.bigo.live.community.mediashare.stat.RecommendMultiTargetStatComponent;
...
690:                         videoDetailDataSourceO = null;
691:                     } else {
692:                         videoDetailDataSourceO = VideoDetailDataSource.o(VideoDetailDataSource.P(), 38);
693:                         videoDetailDataSourceO.q0(true);
694:                         s0VarG = s0.g(videoDetailDataSourceO.n(), 38);
695:                         if (s0VarG instanceof HotSpotPolyPuller) {
696:                             str2 = "VideoDetailPageV2";
697:                             ((HotSpotPolyPuller) s0VarG).G0(n.z.z(h()).E1());
698:                         } else {
699:                             str2 = "VideoDetailPageV2";
700:                         }
701:                         intentW.putExtra("key_from", videoDetailDataSourceO.n());
702:                     }
703:                     if (videoDetailDataSourceO != null) {

### `video/like/v5m.java`

...
26:     /* renamed from: z */
27:     @NotNull
28:     private final EmailBusinessType f58098z;
29: 
30:     public v5m(@NotNull EmailBusinessType emailBusinessType, boolean z, int i, @NotNull String str, @NotNull String str2) {
31:         Intrinsics.checkNotNullParameter(emailBusinessType, "businessType");
32:         Intrinsics.checkNotNullParameter(str, "email");
33:         Intrinsics.checkNotNullParameter(str2, "pinCode");
34:         this.f58098z = emailBusinessType;
35:         this.f58097y = z;
36:         this.f58096x = i;
37:         this.f58095w = str;
38:         this.f58094v = str2;
39:     }

### `video/like/v8q.java`

...
43:             PhoneVerifyParams phoneVerifyParams = uplinkSmsByOtherActivity.m36913nj().getSendParams().getPhoneVerifyParams();
44:             StatValuePhonePageSource statValuePhonePageSource = StatValuePhonePageSource.UPLINK;
45:             zVar.getClass();
46:             PhoneVerifyChannelChooseActivity.z.z(uplinkSmsByOtherActivity, phoneVerifyParams, statValuePhonePageSource);
47:             enf enfVarY = enf.y();
48:             enfVarY.o("code_verification_src", String.valueOf(uplinkSmsByOtherActivity.m36913nj().getSendParams().getOpType().toCodeVerificationSrc()));
49:             enfVarY.w(520);
50:         }
51:     }
52: }

### `video/like/vap.java`

...
87:         /* renamed from: z */
88:         @NotNull
89:         private final WeakReference<vap> f58293z;
90: 
91:         public HandlerC14648x(@NotNull vap vapVar) {
92:             Intrinsics.checkNotNullParameter(vapVar, "encoder");
93:             this.f58293z = new WeakReference<>(vapVar);
94:         }
95: 
96:         @Override // android.os.Handler
97:         public final void handleMessage(@NotNull Message message) {
98:             vap vapVar;
...
114:                 case 0:
115:                     synchronized (vapVar.f58276b) {
116:                         vapVar.f58283j = false;
117:                         Unit unit = Unit.z;
118:                     }
119:                     Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.volcengine.effectone.recordersdk.arsdk.effect.imgsrc.video.TextureMovieMICEncoder.EncoderConfig");
120:                     vap.m52323u(vapVar, (C14649y) obj);
121:                     return;
122:                 case 1:
123:                     vap.m52317a(vapVar);
124:                     return;
125:                 case 2:

### `video/like/vca.java`

...
1: package video.like;
2: 
3: import com.yy.iheima.CompatBaseActivity;
4: import org.jetbrains.annotations.NotNull;
5: import org.jetbrains.annotations.Nullable;
6: import sg.bigo.likee.login.EMailVerifyCodeEntrance;
7: 
8: /* loaded from: /tmp/likee-dex/classes13.dex */
9: public interface vca {
10:     @Nullable
11:     /* renamed from: G0 */
12:     String mo36861G0();
...
27:     @Nullable
28:     String getCountryCode();
29: 
30:     @NotNull
31:     /* renamed from: k */
32:     EMailVerifyCodeEntrance mo36865k();
33: }

### `video/like/wcp.java`

...
5: import com.yy.iheima.CompatBaseActivity;
6: import com.yy.iheima.login.ThirdLoginViewContainer;
7: import kotlin.jvm.internal.Intrinsics;
8: import org.jetbrains.annotations.NotNull;
9: import org.jetbrains.annotations.Nullable;
10: import sg.bigo.likee.login.EMailVerifyCodeEntrance;
11: import sg.bigo.live.login.LoginActivity;
12: import sg.bigo.live.login.b;
13: import sg.bigo.live.model.live.prepare.LivePrepareFragment;
14: 
15: /* loaded from: /tmp/likee-dex/classes13.dex */
16: public final class wcp {
...
23:     @Nullable
24:     private jmf f59380w;
25: 
26:     /* renamed from: x */
27:     @NotNull
28:     private final EMailVerifyCodeEntrance f59381x;
29: 
30:     /* renamed from: y */
31:     @NotNull
32:     private final ThirdLoginViewContainer f59382y;
33: 
34:     /* renamed from: z */
35:     @NotNull
36:     private final CompatBaseActivity<?> f59383z;
37: 
38:     public wcp(@NotNull CompatBaseActivity<?> compatBaseActivity, @NotNull ThirdLoginViewContainer thirdLoginViewContainer, @NotNull EMailVerifyCodeEntrance eMailVerifyCodeEntrance) {
39:         Intrinsics.checkNotNullParameter(compatBaseActivity, "activity");
40:         Intrinsics.checkNotNullParameter(thirdLoginViewContainer, "thirdLoginViewContainer");
41:         Intrinsics.checkNotNullParameter(eMailVerifyCodeEntrance, "eEntrance");
42:         this.f59383z = compatBaseActivity;
43:         this.f59382y = thirdLoginViewContainer;
44:         this.f59381x = eMailVerifyCodeEntrance;
45:     }
46: 
47:     /* renamed from: z */
48:     public static void m53021z(wcp wcpVar, ycp ycpVar, omf omfVar) {
49:         Intrinsics.checkNotNullParameter(wcpVar, "this$0");
50:         Intrinsics.checkNotNullParameter(ycpVar, "$it");
...
70:     }
71: 
72:     /* renamed from: a */
73:     public final void m53022a() {
74:         ycp ycpVar;
75:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE;
76:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f59381x;
77:         if ((eMailVerifyCodeEntrance2 == eMailVerifyCodeEntrance || eMailVerifyCodeEntrance2 == EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE) && (ycpVar = this.f59379v) != null) {
78:             ycpVar.b();
79:         }
80:     }
81: 
82:     /* renamed from: b */
83:     public final void m53023b(@NotNull Bundle bundle) {
84:         ycp ycpVar;
85:         Intrinsics.checkNotNullParameter(bundle, "outState");
86:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE;
87:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f59381x;
88:         if ((eMailVerifyCodeEntrance2 == eMailVerifyCodeEntrance || eMailVerifyCodeEntrance2 == EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE) && (ycpVar = this.f59379v) != null) {
89:             bundle.putInt(LivePrepareFragment.SAVE_KEY_AUTH_TYPE, ycpVar.y());
90:         }
91:         jmf jmfVar = this.f59380w;
92:         if (jmfVar == null || !jmfVar.isShowing()) {
93:             return;
94:         }
...
120:     }
121: 
122:     /* renamed from: u */
123:     public final void m53025u(int i, int i2, @Nullable Intent intent) {
124:         ycp ycpVar;
125:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE;
126:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f59381x;
127:         if ((eMailVerifyCodeEntrance2 == eMailVerifyCodeEntrance || eMailVerifyCodeEntrance2 == EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE) && (ycpVar = this.f59379v) != null) {
128:             ycpVar.a(i, i2, intent);
129:         }
130:     }
131: 
132:     /* renamed from: v */
133:     public final void m53026v(@Nullable Bundle bundle) {
134:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE;
135:         ThirdLoginViewContainer thirdLoginViewContainer = this.f59382y;
136:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f59381x;
137:         if (eMailVerifyCodeEntrance2 != eMailVerifyCodeEntrance && eMailVerifyCodeEntrance2 != EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE) {
138:             thirdLoginViewContainer.setVisibility(8);
139:             return;
140:         }
141:         ycp ycpVar = this.f59379v;
142:         CompatBaseActivity<?> compatBaseActivity = this.f59383z;
143:         if (ycpVar == null) {

### `video/like/wrj.java`

...
35:     public static final int[] f59772y = {66142, 66170, 66206, 66236, 66290, 66292, 66350, 66382, 66396, 66454, 66470, 66476, 66594, 66600, 66614, 66626, 66628, 66632, 66640, 66654, 66662, 66668, 66682, 66690, 66718, 66720, 66748, 66758, 66776, 66798, 66802, 66804, 66820, 66824, 66832, 66846, 66848, 66876, 66880, 66936, 66950, 66956, 66968, 66992, 67006, 67022, 67036, 67042, 67044, 67048, 67062, 67118, 67150, 67164, 67214, 67228, 67256, 67294, 67322, 67350, 67366, 67372, 67398, 67404, 67416, 6743
36:     94560, 94588, 94606, 94620, 94648, 94658, 94660, 94664, 94672, 94686, 94694, 94700, 94714, 94726, 94732, 94744, 94768, 94782, 94816, 94844, 94912, 94968, 94990, 95004, 95032, 95088, 95102, 95112, 95120, 95134, 95136, 95164, 95180, 95192, 95214, 95218, 95220, 95244, 95256, 95280, 95294, 95328, 95356, 95424, 95480, 95728, 95758, 95772, 95800, 95856, 95870, 95968, 95996, 96008, 96016, 96030, 96032, 96060, 96064, 96120, 96152, 96176, 96190, 96220, 96226, 96228, 96232, 96290, 96292, 96296, 96310,
37:     116936, 116944, 116958, 116966, 116972, 116986, 117006, 117048, 117104, 117118, 117122, 117124, 117136, 117150, 117152, 117180, 117190, 117196, 117208, 117230, 117234, 117236, 117304, 117360, 117374, 117472, 117500, 117506, 117508, 117512, 117520, 117536, 117564, 117568, 117624, 117638, 117644, 117656, 117680, 117694, 117710, 117724, 117730, 117732, 117736, 117750, 117782, 117798, 117804, 117818, 117830, 117848, 117874, 117876, 117894, 117936, 117950, 117966, 117986, 117988, 117992, 118022, 
38: 
39:     /* renamed from: x */
40:     private static final int[] f59771x = {2627, 1819, 2622, 2621, 1813, 1812, 2729, 2724, 2723, 2779, 2774, 2773, 902, 896, 908, 868, 865, 861, 859, 2511, 873, 871, 1780, 835, 2493, 825, 2491, 842, 837, 844, 1764, 1762, 811, 810, 809, 2483, 807, 2482, 806, 2480, 815, 814, 813, 812, 2484, 817, 816, 1745, 1744, 1742, 1746, 2655, 2637, 2635, 2626, 2625, 2623, 2628, 1820, 2752, 2739, 2737, 2728, 2727, 2725, 2730, 2785, 2783, 2778, 2777, 2775, 2780, 787, 781, 747, 739, 736, 2413, 754, 752, 1719, 692,
41:     2280, 1577, 2295, 2293, 2291, 579, 577, 574, 571, 2298, 582, 581, 1592, 2263, 2262, 2260, 2258, 1545, 2255, 1544, 2252, 1541, 2273, 2271, 2269, 2266, 1550, 535, 532, 2279, 528, 2277, 546, 543, 549, 1575, 1573, 2224, 2222, 2220, 1486, 2217, 1485, 2214, 1482, 1479, 2238, 2236, 2234, 2231, 1496, 2228, 1492, TECameraSettings.FPS_480, 477, 2248, 473, 2246, 469, 2243, 490, 487, 2251, 497, 1537, 1535, 1532, 2477, 2476, 2474, 2479, 2469, 2468, 2466, 2464, 1730, 2473, 2471, 2453, 2452, 2450, 2448, 17
42:     1291, 1288, 265, 1302, 1299, 2113, 204, 196, 192, 2042, 1232, 1230, 1224, 214, 1220, 210, 1242, 1239, 1235, 1250, 2077, 2075, 151, 148, 1993, 144, 1990, 1163, 1162, 1160, 1158, 1155, 161, 1152, 157, 1173, 1171, 1168, 1165, TEMediaCodecDecoder.TEMediaCodecType.TECODEC_VP9, 1181, 1178, 2021, 2020, 2018, 2023, 585, 560, 557, 1585, 516, 509, 1562, 1559, 458, 447, 2227, 472, 1516, 1513, 1510, 398, 396, 393, 390, 2181, 386, 2178, 407, 1453, 1451, 1449, 1446, 420, 1460, 2209, 769, 764, 720, 712, 23
43: 
44:     /* renamed from: x */
45:     public static int[] m53291x(ArrayList arrayList) {
46:         if (arrayList.isEmpty()) {
47:             return f59773z;
48:         }
...
66: 
67:     @NotNull
68:     /* renamed from: z */
69:     public static final q5n m53293z(@NotNull k9 k9Var, @NotNull Encoder encoder, @NotNull Object obj) throws SerializationException {
70:         Intrinsics.checkNotNullParameter(k9Var, "<this>");
71:         Intrinsics.checkNotNullParameter(encoder, "encoder");
72:         Intrinsics.checkNotNullParameter(obj, "value");
73:         q5n q5nVarY = k9Var.y(encoder, obj);
74:         if (q5nVarY != null) {
75:             return q5nVarY;
76:         }
77:         KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(obj.getClass());

### `video/like/ww2.java`

...
41:         this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : obj);
42:     }
43: 
44:     @NotNull
45:     public final String toString() {
46:         return "CheckResult(code=" + this.f59841y + ", msg='" + this.f59840x + "', needAbnormalHandler=false, intercept=false, extraMap=" + this.f59842z + ')';
47:     }
48: 
49:     @Nullable
50:     /* renamed from: z */
51:     public final Object m53355z() {
52:         return this.f59839w;

### `video/like/xmq.java`

...
104:         Pattern.compile("%([A-Fa-f0-9]{2})");
105:         f60672u = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
106:         f60668b = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi",
107:         f60669c = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
108:         f60670d = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454
109:         f60671e = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, TECameraResult.Info.TEE_CAMERA_WIDE_ANGLE, TECameraResult.Info.TEE_CAMERA_TAKE_PICTURE, TECameraResult.Info.TET_CAMERA_SUPPORT_HDR, TECameraResult.Info.TET_CAMERA_FPS_RANGE, TECameraResult.Info.TET_CAMERA_WILL_STOP_CAMERA, TECameraResult.Info.TET_CAMERA_DID_START_CAMERA, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, CutMeBaseEditorFragment.REQUEST_CODE_PUBLISH_SHARE, 233, 252, 251, 242, 245, 216, 223, 2
110:     }
111: 
112:     @Nullable
113:     /* renamed from: A */
114:     private static String m53857A(String str) throws ClassNotFoundException {
115:         try {

### `video/like/xwi.java`

...
67:         int i = this.f60969z;
68:         int i2 = this.f60968y;
69:         long j = this.f60967x;
70:         ArrayList arrayList = this.f60966w;
71:         LinkedHashMap linkedHashMap = this.f60965v;
72:         StringBuilder sbM53283y = wq4.m53283y(" PCS_GetGiftSendGuideRes{seqId=", i, ",resCode=", i2, ",uid=");
73:         sbM53283y.append(j);
74:         sbM53283y.append(",guideList=");
75:         sbM53283y.append(arrayList);
76:         return qz.z(sbM53283y, ",others=", linkedHashMap, "}");
77:     }
78: 

### `video/like/y79.java`

...
95:         new C14923y().with("on_livehouse", String.valueOf(t9b.c().roomId())).with("giftid", "" + giftSendParams.getGift().giftId).with("gift_cnt", String.valueOf(giftSendParams.getGiftCount())).with("gift_currency", "" + giftSendParams.getGift().moneyType).with("gift_value", "" + giftSendParams.getGift().price).with("failed_id", "" + a89Var.m37773z()).with("enter_from", "" + uye.f57898y).with("giftSource", Integer.valueOf(giftSendParams.getGiftSource().ordinal())).with("giftSendType", Integer.va
96:     }
97: 
98:     /* renamed from: z */
99:     private static String m54248z(GiftSendParams giftSendParams) {
100:         return (!giftSendParams.getOtherMap().containsKey("discountInfo") || TextUtils.isEmpty(giftSendParams.getOtherMap().get("discountInfo"))) ? MakeCommonException.ERROR_CODE_OTHER : "1";
101:     }
102: }

### `video/like/yae.java`

...
35:         }
36:     }
37: 
38:     /* renamed from: z */
39:     public static final void m54326z(@NotNull String str, @NotNull o4i o4iVar) {
40:         Intrinsics.checkNotNullParameter(str, "modeCode");
41:         Intrinsics.checkNotNullParameter(o4iVar, "callback");
42:         nnj nnjVar = new nnj();
43:         nnjVar.m46859x().add(str);
44:         nnjVar.m46858u(v4d.w());
45:         s1l.v().y(nnjVar, new C14934z(str, o4iVar));
46:     }

### `video/like/yno.java`

...
96:         this.f61682j = i10;
97:         this.f61683k = i11;
98:     }
99: 
100:     public /* synthetic */ yno(int i, int i2, String str, String str2, String str3, String str4, int i3, int i4, int i5, int i6, int i7, int i8, String str5, int i9, String str6, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
101:         this((i12 & 1) != 0 ? 1 : i, (i12 & 2) != 0 ? 0 : i2, (i12 & 4) != 0 ? null : str, (i12 & 8) != 0 ? null : str2, (i12 & 16) != 0 ? null : str3, (i12 & 32) != 0 ? null : str4, (i12 & 64) != 0 ? 0 : i3, (i12 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? 0 : i4, (i12 & 256) != 0 ? 0 : i5, (i12 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? 0 : i6, (i12 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? 0 : i7, (i12 & 2048) != 0 ? 0 : i8, (i12 & CodedOutputStream.DEFAULT_BUFFER_SI
102:     }
103: 
104:     /* renamed from: a */
105:     public final int m54467a() {
106:         return this.f61673a;
107:     }

### `video/like/yoe.java`

...
5: import kotlin.jvm.internal.SourceDebugExtension;
6: import org.jetbrains.annotations.Nullable;
7: import sg.bigo.kt.common.ProtoErrorException;
8: import video.like.wb2;
9: 
10: @SourceDebugExtension({"SMAP\nProtoSourceExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProtoSourceExt.kt\nsg/bigo/kt/common/ProtoSourceExtKt$ensureSendSuspendWithErrorCode$2$2\n*L\n1#1,315:1\n*E\n"})
11: /* loaded from: /tmp/likee-dex/classes5.dex */
12: public final class yoe extends y5m<iki> {
13:     final /* synthetic */ String $TAG;
14:     final /* synthetic */ oh2 $continuation;
15:     final /* synthetic */ k5b $request;
16: 

### `video/like/ysd.java`

...
79:         LinkedHashMap linkedHashMap = new LinkedHashMap();
80:         linkedHashMap.put("client_version", String.valueOf(fvj.a()));
81:         linkedHashMap.put("devName", Build.BRAND + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + Build.MODEL);
82:         if (z && (bArrY = tc0.y(yk3.z.u().toString())) != null) {
83:             String strEncodeToString = Base64.encodeToString(bArrY, 2);
84:             Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
85:             linkedHashMap.put("sec_packet", strEncodeToString);
86:         }
87:         t13Var.e(linkedHashMap);
88:         return t13Var;
89:     }
90: 

### `video/like/ywe.java`

...
32:         new C14986z(null);
33:     }
34: 
35:     public ywe(int i, @NotNull String str, int i2, @NotNull String str2) {
36:         Intrinsics.checkNotNullParameter(str, "resourceUrl");
37:         Intrinsics.checkNotNullParameter(str2, "printerCode");
38:         this.f61949z = i;
39:         this.f61948y = str;
40:         this.f61947x = i2;
41:         this.f61946w = str2;
42:     }
43: 

### `video/like/z2e.java`

...
26:                 break;
27:             case 1:
28:                 ((LuckyBoxEditDialog) this.f62062y).lambda$onDialogCreated$6();
29:                 break;
30:             case 2:
31:                 PinCodeVerifyActivity.nj((PinCodeVerifyActivity) this.f62062y);
32:                 break;
33:             default:
34:                 ((hll) this.f62062y).m42854m(true);
35:                 break;
36:         }
37:     }

### `video/like/z61.java`

...
118:                 for (Map.Entry entry : map.entrySet()) {
119:                     bundle.putCharSequence((String) entry.getKey(), (String) entry.getValue());
120:                 }
121:                 BigDecimal bigDecimal = new BigDecimal(jSONObject2.getLong("price_amount_micros") / 1000000.0d);
122:                 Currency currency = Currency.getInstance(jSONObject2.getString("price_currency_code"));
123:                 Intrinsics.checkNotNullExpressionValue(currency, "getInstance(skuDetailsJSON.getString(\"price_currency_code\"))");
124:                 c15005z = new C15005z(bigDecimal, currency, bundle);
125:             } catch (JSONException e) {
126:                 Log.e(f62137y, "Error parsing in-app subscription data.", e);
127:                 c15005z = null;
128:             }
129:             if (c15005z == null) {

### `video/like/zoe.java`

...
5: import kotlin.jvm.internal.SourceDebugExtension;
6: import org.jetbrains.annotations.Nullable;
7: import sg.bigo.kt.common.ProtoErrorException;
8: import video.like.wb2;
9: 
10: @SourceDebugExtension({"SMAP\nProtoSourceExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProtoSourceExt.kt\nsg/bigo/kt/common/ProtoSourceExtKt$ensureSendSuspendWithErrorCode$2$2\n*L\n1#1,315:1\n*E\n"})
11: /* loaded from: /tmp/likee-dex/classes5.dex */
12: public final class zoe extends y5m<vyi> {
13:     final /* synthetic */ String $TAG;
14:     final /* synthetic */ oh2 $continuation;
15:     final /* synthetic */ k5b $request;
16: 

### `video/like/zsd.java`

...
120:         this.f62723p = map;
121:         this.f62724q = -1;
122:     }
123: 
124:     public /* synthetic */ zsd(String str, Context context, ira iraVar, fda fdaVar, vfa vfaVar, String str2, int i, String str3, String str4, byte[] bArr, short s2, String str5, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
125:         this(str, context, iraVar, fdaVar, vfaVar, str2, i, str3, str4, bArr, (i2 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? (short) 0 : s2, (i2 & 2048) != 0 ? "" : str5, (i2 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? new LinkedHashMap() : map);
126:     }
127: 
128:     /* JADX INFO: Access modifiers changed from: private */
129:     /* renamed from: g */
130:     public final void m55145g(hhi hhiVar) {
131:         boolean z;
