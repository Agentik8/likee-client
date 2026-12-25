# Profile puller factory Smali audit

Reference: Likee 5.52.1; SHA-256 verified.

## smali_classes7/sg/bigo/live/community/mediashare/personalpage/UserVideosListFragment.smali
~~~smali
.class public abstract Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;
.super Lcom/yy/iheima/CompatBaseFragment;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource$y;
.implements Lsg/bigo/core/eventbus/y$z;
.implements Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$a;
.implements Lsg/bigo/live/community/mediashare/puller/s0$b;
.implements Lsg/bigo/live/utils/LoginStateObserver$z;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/yy/iheima/CompatBaseFragment<",
        "Lvideo/like/oj1;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource$y;",
        "Lsg/bigo/core/eventbus/y$z;",
        "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$a;",
        "Lsg/bigo/live/community/mediashare/puller/s0$b;",
        "Lsg/bigo/live/utils/LoginStateObserver$z;"
    }
.end annotation


# static fields
.field protected static final ARGS_KEY_TAB_TYPE:Ljava/lang/String; = "args_key_tab_type"

.field protected static final ARGS_KEY_UID:Ljava/lang/String; = "args_key_uid"

.field protected static final ARGS_KEY_VIDEO_CHOOSE:Ljava/lang/String; = "args_key_video_choose"

.field protected static final CAN_SHOW_PROMOTE_TIP:Ljava/lang/String; = "can_show_promote_tip"

.field protected static final KEY_IS_IN_PROFILE_TAB:Ljava/lang/String; = "key_is_in_profile_tab"

.field protected static final SHOW_RECOMMEND:Ljava/lang/String; = "show_recommend"

.field protected static final SHOW_SUPERFOLLOW_ENTRANCE:Ljava/lang/String; = "show_superfollow_entrance"

.field private static final SPACE_IN_PROFILE:I = 0x8

.field private static final SPACE_NOT_PROFILE:I = 0x1

.field public static final STATISTIC:Ljava/lang/String; = "statistic"

.field protected static final USE_PROMOTE_TIP_INSTEAD:Ljava/lang/String; = "use_promote_tip_instead"

.field protected static final VERSION:Ljava/lang/String; = "version"


# instance fields
.field private final TAG:Ljava/lang/String;

.field protected allowPullUp:Z

.field protected caseHelper:Lvideo/like/ul2;

.field private firstResume:Z

.field private hasJustWatchPostAnimated:Z

.field protected isAllLoaded:Z

.field protected isInProfileTab:Z

.field private isShown:Z

.field private isVideoChoose:Z

.field protected mCanShowPromoteTip:Z

.field protected mContainer:Landroidx/constraintlayout/widget/ConstraintLayout;

.field private mFirstLoad:Z

.field private mLayoutManager:Landroidx/recyclerview/widget/GridLayoutManager;

.field protected mListAdapter:Lvideo/like/ueb;

.field private mLoginObserver:Lsg/bigo/live/utils/LoginStateObserver;

.field private final mMarkPageStayTask:Ljava/lang/Runnable;

.field protected mNewVersion:Z

.field private mPageScrollStatHelper:Lvideo/like/cwj;

.field private mPageStayStatHelper:Lvideo/like/fwj;

.field protected mProfileHandle:Lvideo/like/n4b;

.field private final mPullerChangedListener:Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment$b;

.field protected mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

.field private mRefreshLayout:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

.field protected mResultReturn:Z

.field private mRevealLiveScheduler:Lsg/bigo/live/listreveal/RevealLiveScheduler;

.field protected mStatistic:Ls/b/p/a/statistic/ProfileDataConstructStatistic;

.field private mStickyEventManager:Lsg/bigo/core/eventbus/v;

.field mTabType:I

.field protected mUid:Lsg/bigo/live/uid/Uid;

.field protected mUsePromoteTipInstead:Z

.field protected mUserVideoDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

.field private mVideoChooseViewModel:Lvideo/like/qkq;

.field protected mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lsg/bigo/live/community/mediashare/puller/j<",
            "Lm/x/common/pdata/VideoPost;",
            ">;"
        }
    .end annotation
.end field

.field private mVisibleListItemFinder:Lvideo/like/hnr;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lvideo/like/hnr<",
            "Lm/x/common/pdata/VideoPost;",
            ">;"
        }
    .end annotation
.end field

.field private refreshWhenResume:Z

.field searchId:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Lcom/yy/iheima/CompatBaseFragment;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->TAG:Ljava/lang/String;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mCanShowPromoteTip:Z

    const/4 v1, 0x0

    iput-boolean v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->isInProfileTab:Z

    iput-boolean v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->hasJustWatchPostAnimated:Z

    invoke-static {}, Lsg/bigo/live/uid/Uid;->invalidUid()Lsg/bigo/live/uid/Uid;

    move-result-object v2

    iput-object v2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    iput-boolean v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->isAllLoaded:Z

    iput-boolean v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->allowPullUp:Z

    iput-boolean v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->isShown:Z

    iput-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->firstResume:Z

    new-instance v2, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment$b;

    invoke-direct {v2, p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment$b;-><init>(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;)V

    iput-object v2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mPullerChangedListener:Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment$b;

    iput-boolean v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->isVideoChoose:Z

    const/4 v2, 0x0

    iput-object v2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mLoginObserver:Lsg/bigo/live/utils/LoginStateObserver;

    iput-boolean v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->refreshWhenResume:Z

    new-instance v1, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment$a;

    invoke-direct {v1, p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment$a;-><init>(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;)V

    iput-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mMarkPageStayTask:Ljava/lang/Runnable;

    iput-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mFirstLoad:Z

    return-void
.end method

.method public static synthetic C(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;Lsg/bigo/live/community/mediashare/personalpage/UserVideosPagerAdapter$TabType;)V
    .locals 0

    invoke-direct {p0, p1}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->lambda$onViewCreated$10(Lsg/bigo/live/community/mediashare/personalpage/UserVideosPagerAdapter$TabType;)V

    return-void
.end method

.method static bridge synthetic C0(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;)Lvideo/like/hnr;
    .locals 0

    iget-object p0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVisibleListItemFinder:Lvideo/like/hnr;

    return-object p0
.end method

.method public static synthetic H(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;)Lkotlin/Unit;
    .locals 0

    invoke-direct {p0, p1}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->lambda$initListAdapterV2$4(Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

.method static bridge synthetic H0(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;)V
    .locals 0

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->doJustWatchAnimationAndBroadcastIfNeed()V

    return-void
.end method

.method public static synthetic S(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;)Lkotlin/Unit;
    .locals 0

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->lambda$setupCaseHelper$8()Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic U(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;)Lkotlin/Unit;
    .locals 0

    invoke-direct {p0, p1}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->lambda$initListAdapterV2$3(Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic a(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;Lsg/bigo/live/community/mediashare/personalpage/UserVideosPagerAdapter$TabType;)V
    .locals 0

    invoke-direct {p0, p1}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->lambda$onViewCreated$11(Lsg/bigo/live/community/mediashare/personalpage/UserVideosPagerAdapter$TabType;)V

    return-void
.end method

.method private asRecyclerAdapter()Landroidx/recyclerview/widget/RecyclerView$Adapter;
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    check-cast v0, Landroidx/recyclerview/widget/RecyclerView$Adapter;

    return-object v0
.end method

.method public static synthetic b(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;)Lkotlin/Unit;
    .locals 0

    invoke-direct {p0, p1}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->lambda$initListAdapterV2$1(Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

.method public static buildArguments(Lsg/bigo/live/uid/Uid;ILjava/lang/String;Ls/b/p/a/statistic/ProfileDataConstructStatistic;ZZ)Landroid/os/Bundle;
    .locals 2
    .param p3    # Ls/b/p/a/statistic/ProfileDataConstructStatistic;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    new-instance v0, Landroid/os/Bundle;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(I)V

    const-string v1, "args_key_uid"

    invoke-virtual {v0, v1, p0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    const-string p0, "args_key_tab_type"

    invoke-virtual {v0, p0, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    if-eqz p3, :cond_0

    const-string p0, "statistic"

    invoke-virtual {p3}, Ls/b/p/a/statistic/ProfileDataConstructStatistic;->clone()Ls/b/p/a/statistic/ProfileDataConstructStatistic;

    move-result-object p1

    invoke-virtual {v0, p0, p1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    :cond_0
    const-string p0, "search_id"

    invoke-virtual {v0, p0, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p0, "show_superfollow_entrance"

    invoke-virtual {v0, p0, p4}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    const-string p0, "key_is_in_profile_tab"

    invoke-virtual {v0, p0, p5}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    return-object v0
.end method

.method public static buildArgumentsV2(Lsg/bigo/live/uid/Uid;ILjava/lang/String;ZZLs/b/p/a/statistic/ProfileDataConstructStatistic;ZZZ)Landroid/os/Bundle;
    .locals 2

    new-instance v0, Landroid/os/Bundle;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(I)V

    const-string v1, "args_key_uid"

    invoke-virtual {v0, v1, p0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    const-string p0, "args_key_tab_type"

    invoke-virtual {v0, p0, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const-string p0, "version"

    const/4 p1, 0x1

    invoke-virtual {v0, p0, p1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    if-eqz p5, :cond_0

    const-string p0, "statistic"

    invoke-virtual {p5}, Ls/b/p/a/statistic/ProfileDataConstructStatistic;->clone()Ls/b/p/a/statistic/ProfileDataConstructStatistic;

    move-result-object p1

    invoke-virtual {v0, p0, p1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    :cond_0
    const-string p0, "use_promote_tip_instead"

    invoke-virtual {v0, p0, p3}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    const-string p0, "show_recommend"

    invoke-virtual {v0, p0, p4}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    const-string p0, "search_id"

    invoke-virtual {v0, p0, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p0, "can_show_promote_tip"

    invoke-virtual {v0, p0, p6}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    const-string p0, "show_superfollow_entrance"

    invoke-virtual {v0, p0, p7}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    const-string p0, "key_is_in_profile_tab"

    invoke-virtual {v0, p0, p8}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    return-object v0
.end method

.method public static synthetic c0(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;)Lkotlin/Unit;
    .locals 0

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->lambda$initListAdapterV2$5()Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

.method private doJustWatchAnimationAndBroadcastIfNeed()V
    .locals 1

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->hasJustWatchPostAnimated:Z

    if-nez v0, :cond_1

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    instance-of v0, v0, Lcom/yy/iheima/startup/MainActivity;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->judgeJustWatchAnimationAndBroadcast()V

    :cond_1
    :goto_0
    return-void
.end method

.method public static synthetic e(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;)Ljava/lang/Boolean;
    .locals 0

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->lambda$initRevealLive$6()Ljava/lang/Boolean;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic f(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;)Lkotlin/Unit;
    .locals 0

    invoke-direct {p0, p1}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->lambda$initListAdapterV2$2(Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic f0(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;)Lkotlin/Unit;
    .locals 0

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->lambda$onCreateView$0()Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

.method private getEmptyMarginTop()I
    .locals 1

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    instance-of v0, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosActivity;

    if-eqz v0, :cond_0

    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lvideo/like/eei;->c(Landroid/content/Context;)I

    move-result v0

    div-int/lit8 v0, v0, 0x7

    return v0

    :cond_0
    const/16 v0, 0x28

    invoke-static {v0}, Lvideo/like/eei;->v(I)I

    move-result v0

    return v0
.end method

.method private getJustWatchedPostId()J
    .locals 4

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    const-wide/16 v1, 0x0

    if-nez v0, :cond_0

    return-wide v1

    :cond_0
    invoke-virtual {v0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    if-nez v0, :cond_1

    return-wide v1

    :cond_1
    const-string v3, "from_video_detail"

    invoke-virtual {v0, v3}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    if-nez v0, :cond_2

    return-wide v1

    :cond_2
    check-cast v0, Lsg/bigo/live/bigostat/info/shortvideo/BigoVideoDetail;

    iget-wide v0, v0, Lsg/bigo/live/bigostat/info/shortvideo/BigoVideoDetail;->post_id:J

    return-wide v0
.end method

.method static bridge synthetic i0(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;)Lvideo/like/cwj;
    .locals 0

    iget-object p0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mPageScrollStatHelper:Lvideo/like/cwj;

    return-object p0
.end method

.method private initDataSource()V
    .locals 2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUserVideoDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    if-nez v0, :cond_0

    invoke-static {}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->P()I

    move-result v0

    const/16 v1, 0x17

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->o(II)Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v0

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUserVideoDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->initPuller()Lsg/bigo/live/community/mediashare/puller/j;

    move-result-object v0

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mPullerChangedListener:Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment$b;

    invoke-virtual {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->x(Lsg/bigo/live/community/mediashare/puller/s0$u;)V

    :cond_0
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUserVideoDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0, p0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->c(Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource$y;)V

    return-void
.end method

.method private initListAdapterV2(Landroidx/fragment/app/FragmentActivity;IIJ)Lvideo/like/ueb;
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v7, p1

    invoke-static {}, Lvideo/like/dxm;->v()Lvideo/like/u4b;

    move-result-object v8

    instance-of v1, v7, Lsg/bigo/live/user/UserProfileActivity;

    if-nez v1, :cond_1

    instance-of v1, v7, Lcom/yy/iheima/startup/MainActivity;

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x1

    const/4 v13, 0x1

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v1, 0x2

    const/4 v13, 0x2

    :goto_1
    mul-int/lit8 v1, p3, 0x4

    sub-int v1, p2, v1

    int-to-float v1, v1

    const v2, 0x3ee38e39

    mul-float v1, v1, v2

    float-to-int v1, v1

    int-to-short v14, v1

    new-instance v15, Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;

    iget v3, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mTabType:I

    iget-object v4, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    iget-object v5, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRevealLiveScheduler:Lsg/bigo/live/listreveal/RevealLiveScheduler;

    iget-object v6, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    move-object v1, v15

    move-object/from16 v2, p1

    invoke-direct/range {v1 .. v6}, Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;-><init>(Landroid/content/Context;ILsg/bigo/live/uid/Uid;Lsg/bigo/live/listreveal/RevealLiveScheduler;Landroidx/recyclerview/widget/RecyclerView;)V

    if-eqz v8, :cond_2

    const-class v1, Lsg/bigo/live/community/mediashare/personalpage/list/y$a;

    invoke-interface {v8}, Lvideo/like/u4b;->u()Lvideo/like/gmc;

    move-result-object v2

    invoke-virtual {v15, v1, v2}, Lvideo/like/j5h;->c0(Ljava/lang/Class;Lvideo/like/gmc;)V

    const-class v1, Lsg/bigo/live/community/mediashare/personalpage/list/y$z;

    invoke-interface {v8}, Lvideo/like/u4b;->b()Lvideo/like/gmc;

    move-result-object v2

    invoke-virtual {v15, v1, v2}, Lvideo/like/j5h;->c0(Ljava/lang/Class;Lvideo/like/gmc;)V

    :cond_2
    new-instance v1, Lvideo/like/r14;

    new-instance v2, Lvideo/like/olq;

    invoke-direct {v2, v0, v15}, Lvideo/like/olq;-><init>(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;)V

    invoke-direct {v1, v2}, Lvideo/like/r14;-><init>(Lkotlin/jvm/functions/Function0;)V

    const-class v2, Lsg/bigo/live/community/mediashare/personalpage/list/y$y;

    invoke-virtual {v15, v2, v1}, Lvideo/like/j5h;->c0(Ljava/lang/Class;Lvideo/like/gmc;)V

    new-instance v1, Lvideo/like/ilo;

    new-instance v2, Lvideo/like/plq;

    invoke-direct {v2, v0, v15}, Lvideo/like/plq;-><init>(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;)V

    invoke-direct {v1, v2}, Lvideo/like/ilo;-><init>(Lkotlin/jvm/functions/Function0;)V

    const-class v2, Lsg/bigo/live/community/mediashare/personalpage/list/y$c;

    invoke-virtual {v15, v2, v1}, Lvideo/like/j5h;->c0(Ljava/lang/Class;Lvideo/like/gmc;)V

    if-eqz v8, :cond_3

    new-instance v1, Lvideo/like/qlq;

    invoke-direct {v1, v0, v15}, Lvideo/like/qlq;-><init>(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;)V

    invoke-interface {v8, v1}, Lvideo/like/u4b;->e(Lkotlin/jvm/functions/Function0;)Lvideo/like/gmc;

    move-result-object v1

    const-class v2, Lsg/bigo/live/community/mediashare/personalpage/list/y$w;

    invoke-virtual {v15, v2, v1}, Lvideo/like/j5h;->c0(Ljava/lang/Class;Lvideo/like/gmc;)V

    :cond_3
    new-instance v1, Lvideo/like/nsg;

    new-instance v2, Lvideo/like/rlq;

    invoke-direct {v2, v0, v15}, Lvideo/like/rlq;-><init>(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;)V

    invoke-direct {v1, v2}, Lvideo/like/nsg;-><init>(Lkotlin/jvm/functions/Function0;)V

    const-class v2, Lsg/bigo/live/community/mediashare/personalpage/list/y$u;

    invoke-virtual {v15, v2, v1}, Lvideo/like/j5h;->c0(Ljava/lang/Class;Lvideo/like/gmc;)V

    new-instance v1, Lvideo/like/jpl;

    iget-boolean v2, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->isInProfileTab:Z

    invoke-direct {v1, v2, v14}, Lvideo/like/jpl;-><init>(ZS)V

    const-class v2, Lsg/bigo/live/community/mediashare/personalpage/list/y$b;

    invoke-virtual {v15, v2, v1}, Lvideo/like/j5h;->c0(Ljava/lang/Class;Lvideo/like/gmc;)V

    new-instance v1, Lvideo/like/j76;

    iget-boolean v2, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->isInProfileTab:Z

    invoke-direct {v1, v2, v13, v14}, Lvideo/like/j76;-><init>(ZBS)V

    const-class v2, Lsg/bigo/live/community/mediashare/personalpage/list/y$x;

    invoke-virtual {v15, v2, v1}, Lvideo/like/j5h;->c0(Ljava/lang/Class;Lvideo/like/gmc;)V

    new-instance v1, Lvideo/like/gle;

    iget-boolean v2, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->isInProfileTab:Z

    iget-object v3, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRevealLiveScheduler:Lsg/bigo/live/listreveal/RevealLiveScheduler;

    new-instance v4, Lvideo/like/slq;

    invoke-direct {v4, v0}, Lvideo/like/slq;-><init>(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;)V

    invoke-direct {v1, v2, v3, v14, v4}, Lvideo/like/gle;-><init>(ZLsg/bigo/live/listreveal/RevealLiveScheduler;SLkotlin/jvm/functions/Function0;)V

    const-class v2, Lsg/bigo/live/community/mediashare/personalpage/list/y$v;

    invoke-virtual {v15, v2, v1}, Lvideo/like/j5h;->c0(Ljava/lang/Class;Lvideo/like/gmc;)V

    new-instance v12, Lvideo/like/g6r;

    new-instance v3, Landroid/graphics/PorterDuffColorFilter;

    const/high16 v1, -0x71000000

    sget-object v2, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {v3, v1, v2}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    iget v4, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mTabType:I

    iget-object v5, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    iget-object v1, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUserVideoDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v1}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v6

    iget-object v8, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->searchId:Ljava/lang/String;

    iget-boolean v9, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->isInProfileTab:Z

    iget-boolean v11, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->isVideoChoose:Z

    iget-object v10, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoChooseViewModel:Lvideo/like/qkq;

    invoke-virtual {v15}, Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;->isScrolling()Z

    move-result v16

    new-instance v2, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment$y;

    invoke-direct {v2, v0, v15}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment$y;-><init>(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;)V

    move-object v1, v12

    move-object/from16 v17, v2

    move-object/from16 v2, p1

    move-object v7, v8

    move v8, v9

    move-object/from16 v18, v10

    move-wide/from16 v9, p4

    move-object v0, v12

    move-object/from16 v12, v18

    move-object/from16 v19, v15

    move/from16 v15, v16

    move-object/from16 v16, v17

    invoke-direct/range {v1 .. v16}, Lvideo/like/g6r;-><init>(Landroid/content/Context;Landroid/graphics/PorterDuffColorFilter;ILsg/bigo/live/uid/Uid;ILjava/lang/String;ZJZLvideo/like/qkq;BSZLkotlin/jvm/functions/Function0;)V

    const-class v1, Lsg/bigo/live/community/mediashare/personalpage/list/y$d;

    move-object/from16 v2, v19

    invoke-virtual {v2, v1, v0}, Lvideo/like/j5h;->c0(Ljava/lang/Class;Lvideo/like/gmc;)V

    return-object v2
.end method

.method private initRecyclerView(Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;Landroidx/recyclerview/widget/RecyclerView$Adapter;)V
    .locals 5
    .param p1    # Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$Adapter;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    new-instance v0, Lsg/bigo/live/widget/WrappedGridLayoutManager;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v1

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lsg/bigo/live/widget/WrappedGridLayoutManager;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mLayoutManager:Landroidx/recyclerview/widget/GridLayoutManager;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->setOrientation(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mLayoutManager:Landroidx/recyclerview/widget/GridLayoutManager;

    new-instance v3, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment$x;

    invoke-direct {v3, p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment$x;-><init>(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;)V

    invoke-virtual {v0, v3}, Landroidx/recyclerview/widget/GridLayoutManager;->I(Landroidx/recyclerview/widget/GridLayoutManager$y;)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mLayoutManager:Landroidx/recyclerview/widget/GridLayoutManager;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$i;)V

    new-instance v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment$w;

    invoke-direct {v0, p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment$w;-><init>(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;)V

    invoke-virtual {p1, v0}, Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;->setOnCoverDetachListener(Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView$z;)V

    new-instance v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment$v;

    invoke-direct {v0, p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment$v;-><init>(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;)V

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->addOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$m;)V

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->isInProfileTab:Z

    if-eqz v0, :cond_0

    new-instance v0, Lvideo/like/od9;

    const/16 v3, 0x8

    invoke-static {v3}, Lvideo/like/eei;->v(I)I

    move-result v3

    int-to-byte v3, v3

    invoke-direct {v0, v2, v3, v1, v1}, Lvideo/like/od9;-><init>(BBZZ)V

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->addItemDecoration(Landroidx/recyclerview/widget/RecyclerView$h;)V

    goto :goto_0

    :cond_0
    new-instance v0, Lvideo/like/od9;

    invoke-static {v1}, Lvideo/like/eei;->v(I)I

    move-result v3

    int-to-byte v3, v3

    const/4 v4, 0x0

    invoke-direct {v0, v2, v3, v4}, Lvideo/like/od9;-><init>(BBZ)V

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->addItemDecoration(Landroidx/recyclerview/widget/RecyclerView$h;)V

    :goto_0
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    new-instance v0, Lvideo/like/hnr;

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mLayoutManager:Landroidx/recyclerview/widget/GridLayoutManager;

    new-instance v2, Lvideo/like/kd9;

    invoke-direct {v2, v1}, Lvideo/like/kd9;-><init>(Landroidx/recyclerview/widget/GridLayoutManager;)V

    new-instance v1, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment$u;

    invoke-direct {v1, p0, p2}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment$u;-><init>(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    const p2, 0x3f666666    # 0.9f

    invoke-direct {v0, p1, v2, v1, p2}, Lvideo/like/hnr;-><init>(Landroidx/recyclerview/widget/RecyclerView;Lvideo/like/uhd;Lvideo/like/hnr$y;F)V

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVisibleListItemFinder:Lvideo/like/hnr;

    return-void
.end method

.method private initRevealLive()V
    .locals 4

    new-instance v0, Lsg/bigo/live/listreveal/RevealLiveScheduler;

    sget-object v1, Lsg/bigo/live/listreveal/RevealLivePage;->PROFILE:Lsg/bigo/live/listreveal/RevealLivePage;

    iget-object v2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Lvideo/like/bxd;

    move-result-object v3

    invoke-direct {v0, v1, v2, v3}, Lsg/bigo/live/listreveal/RevealLiveScheduler;-><init>(Lsg/bigo/live/listreveal/RevealLivePage;Landroidx/recyclerview/widget/RecyclerView;Lvideo/like/bxd;)V

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRevealLiveScheduler:Lsg/bigo/live/listreveal/RevealLiveScheduler;

    new-instance v1, Lvideo/like/tlq;

    invoke-direct {v1, p0}, Lvideo/like/tlq;-><init>(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;)V

    invoke-virtual {v0, v1}, Lsg/bigo/live/listreveal/RevealLiveScheduler;->H(Lkotlin/jvm/functions/Function0;)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRevealLiveScheduler:Lsg/bigo/live/listreveal/RevealLiveScheduler;

    new-instance v1, Lvideo/like/ve;

    invoke-direct {v1, p0}, Lvideo/like/ve;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Lsg/bigo/live/listreveal/RevealLiveScheduler;->I(Lvideo/like/n6i;)V

    return-void
.end method

.method private judgeJustWatchAnimationAndBroadcast()V
    .locals 19

    move-object/from16 v0, p0

    const/4 v1, 0x0

    const/4 v2, 0x2

    const/4 v3, 0x3

    const/4 v4, 0x1

    iget-object v5, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mLayoutManager:Landroidx/recyclerview/widget/GridLayoutManager;

    if-eqz v5, :cond_7

    iget-object v6, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    if-eqz v6, :cond_7

    iget-object v6, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    if-nez v6, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-virtual {v5}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    move-result v5

    iget-object v6, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mLayoutManager:Landroidx/recyclerview/widget/GridLayoutManager;

    invoke-virtual {v6}, Landroidx/recyclerview/widget/LinearLayoutManager;->findLastVisibleItemPosition()I

    move-result v6

    iget-object v7, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mStatistic:Ls/b/p/a/statistic/ProfileDataConstructStatistic;

    if-eqz v7, :cond_1

    if-nez v5, :cond_1

    if-lez v6, :cond_1

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v17

    iget-object v8, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mStatistic:Ls/b/p/a/statistic/ProfileDataConstructStatistic;

    sget-wide v9, Lvideo/like/m7r;->z:J

    sget-wide v11, Lvideo/like/m7r;->y:J

    sget-wide v13, Lvideo/like/m7r;->x:J

    sget-wide v15, Lvideo/like/m7r;->w:J

    invoke-virtual/range {v8 .. v18}, Ls/b/p/a/statistic/ProfileDataConstructStatistic;->reportUserProfileFirstVideoListProcessAction(JJJJJ)V

    const-wide/16 v7, 0x0

    sput-wide v7, Lvideo/like/m7r;->y:J

    sput-wide v7, Lvideo/like/m7r;->x:J

    sput-wide v7, Lvideo/like/m7r;->w:J

    :cond_1
    move v7, v5

    :goto_0
    const/4 v8, 0x0

    if-gt v7, v6, :cond_6

    iget-object v9, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    invoke-virtual {v9, v7}, Landroidx/recyclerview/widget/RecyclerView;->findViewHolderForAdapterPosition(I)Landroidx/recyclerview/widget/RecyclerView$d0;

    move-result-object v9

    instance-of v10, v9, Lsg/bigo/live/community/mediashare/personalpage/d$c;

    const-string v13, "video.like.action.JUST_WATCH_PROFILE_POST"

    if-eqz v10, :cond_3

    move-object v10, v9

    check-cast v10, Lsg/bigo/live/community/mediashare/personalpage/d$c;

    iget-object v14, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    invoke-interface {v14, v7}, Lvideo/like/ueb;->getItem(I)Ljava/lang/Object;

    move-result-object v14

    instance-of v15, v14, Lm/x/common/pdata/VideoPost;

    if-eqz v15, :cond_5

    check-cast v14, Lm/x/common/pdata/VideoPost;

    iget-wide v14, v14, Lm/x/common/pdata/VideoPost;->z:J

    invoke-direct/range {p0 .. p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->getJustWatchedPostId()J

    move-result-wide v16

    cmp-long v18, v14, v16

    if-nez v18, :cond_2

    new-instance v14, Landroid/graphics/Rect;

    invoke-direct {v14}, Landroid/graphics/Rect;-><init>()V

    iget-object v9, v9, Landroidx/recyclerview/widget/RecyclerView$d0;->itemView:Landroid/view/View;

    invoke-virtual {v9, v14}, Landroid/view/View;->getGlobalVisibleRect(Landroid/graphics/Rect;)Z

    new-instance v9, Landroid/graphics/Rect;

    invoke-direct {v9}, Landroid/graphics/Rect;-><init>()V

    iget-object v15, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    invoke-virtual {v15, v9}, Landroid/view/View;->getGlobalVisibleRect(Landroid/graphics/Rect;)Z

    invoke-static {}, Lvideo/like/c8m;->u()Landroid/util/DisplayMetrics;

    move-result-object v15

    iget v15, v15, Landroid/util/DisplayMetrics;->heightPixels:I

    iget v11, v14, Landroid/graphics/Rect;->top:I

    iget v9, v9, Landroid/graphics/Rect;->top:I

    if-lt v11, v9, :cond_5

    iget v9, v14, Landroid/graphics/Rect;->bottom:I

    if-gt v9, v15, :cond_5

    invoke-static {}, Lsg/bigo/core/eventbus/z;->y()Lsg/bigo/core/eventbus/y;

    move-result-object v5

    check-cast v5, Lsg/bigo/core/eventbus/LocalBus;

    invoke-virtual {v5, v8, v13}, Lsg/bigo/core/eventbus/LocalBus;->w(Landroid/os/Bundle;Ljava/lang/String;)V

    iget-object v5, v10, Landroidx/recyclerview/widget/RecyclerView$d0;->itemView:Landroid/view/View;

    sget-object v6, Landroid/view/View;->SCALE_X:Landroid/util/Property;

    new-array v7, v3, [F

    fill-array-data v7, :array_0

    invoke-static {v6, v7}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    move-result-object v6

    sget-object v7, Landroid/view/View;->SCALE_Y:Landroid/util/Property;

    new-array v3, v3, [F

    fill-array-data v3, :array_1

    invoke-static {v7, v3}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    move-result-object v3

    new-array v2, v2, [Landroid/animation/PropertyValuesHolder;

    aput-object v6, v2, v1

    aput-object v3, v2, v4

    invoke-static {v5, v2}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    move-result-object v1

    const-wide/16 v2, 0x190

    invoke-virtual {v1, v2, v3}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    move-result-object v1

    iput-object v1, v10, Lsg/bigo/live/community/mediashare/personalpage/d$c;->E:Landroid/animation/ObjectAnimator;

    invoke-virtual {v1}, Landroid/animation/ObjectAnimator;->start()V

    iput-boolean v4, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->hasJustWatchPostAnimated:Z

    return-void

    :cond_2
    iget-object v9, v10, Lsg/bigo/live/community/mediashare/personalpage/d$c;->E:Landroid/animation/ObjectAnimator;

    if-eqz v9, :cond_5

    invoke-virtual {v9}, Landroid/animation/Animator;->cancel()V

    iput-object v8, v10, Lsg/bigo/live/community/mediashare/personalpage/d$c;->E:Landroid/animation/ObjectAnimator;

    goto/16 :goto_1

    :cond_3
    instance-of v10, v9, Lvideo/like/o7r;

    if-eqz v10, :cond_5

    move-object v10, v9

    check-cast v10, Lvideo/like/o7r;

    iget-object v11, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    invoke-interface {v11, v7}, Lvideo/like/ueb;->getItem(I)Ljava/lang/Object;

    move-result-object v11

    instance-of v12, v11, Lsg/bigo/live/community/mediashare/personalpage/list/y$d;

    if-eqz v12, :cond_5

    check-cast v11, Lsg/bigo/live/community/mediashare/personalpage/list/y$d;

    invoke-virtual {v11}, Lsg/bigo/live/community/mediashare/personalpage/list/y$d;->y()Lm/x/common/pdata/VideoPost;

    move-result-object v11

    iget-wide v11, v11, Lm/x/common/pdata/VideoPost;->z:J

    invoke-direct/range {p0 .. p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->getJustWatchedPostId()J

    move-result-wide v14

    cmp-long v18, v11, v14

    if-nez v18, :cond_4

    new-instance v11, Landroid/graphics/Rect;

    invoke-direct {v11}, Landroid/graphics/Rect;-><init>()V

    iget-object v9, v9, Landroidx/recyclerview/widget/RecyclerView$d0;->itemView:Landroid/view/View;

    invoke-virtual {v9, v11}, Landroid/view/View;->getGlobalVisibleRect(Landroid/graphics/Rect;)Z

    new-instance v9, Landroid/graphics/Rect;

    invoke-direct {v9}, Landroid/graphics/Rect;-><init>()V

    iget-object v12, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    invoke-virtual {v12, v9}, Landroid/view/View;->getGlobalVisibleRect(Landroid/graphics/Rect;)Z

    invoke-static {}, Lvideo/like/c8m;->u()Landroid/util/DisplayMetrics;

    move-result-object v12

    iget v12, v12, Landroid/util/DisplayMetrics;->heightPixels:I

    iget v14, v11, Landroid/graphics/Rect;->top:I

    iget v9, v9, Landroid/graphics/Rect;->top:I

    if-lt v14, v9, :cond_5

    iget v9, v11, Landroid/graphics/Rect;->bottom:I

    if-gt v9, v12, :cond_5

    invoke-static {}, Lsg/bigo/core/eventbus/z;->y()Lsg/bigo/core/eventbus/y;

    move-result-object v5

    check-cast v5, Lsg/bigo/core/eventbus/LocalBus;

    invoke-virtual {v5, v8, v13}, Lsg/bigo/core/eventbus/LocalBus;->w(Landroid/os/Bundle;Ljava/lang/String;)V

    iget-object v5, v10, Landroidx/recyclerview/widget/RecyclerView$d0;->itemView:Landroid/view/View;

    sget-object v6, Landroid/view/View;->SCALE_X:Landroid/util/Property;

    new-array v7, v3, [F

    fill-array-data v7, :array_2

    invoke-static {v6, v7}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    move-result-object v6

    sget-object v7, Landroid/view/View;->SCALE_Y:Landroid/util/Property;

    new-array v3, v3, [F

    fill-array-data v3, :array_3

    invoke-static {v7, v3}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    move-result-object v3

    new-array v2, v2, [Landroid/animation/PropertyValuesHolder;

    aput-object v6, v2, v1

    aput-object v3, v2, v4

    invoke-static {v5, v2}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    move-result-object v1

    const-wide/16 v2, 0x190

    invoke-virtual {v1, v2, v3}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    move-result-object v1

    iput-object v1, v10, Lvideo/like/o7r;->N:Landroid/animation/ObjectAnimator;

    invoke-virtual {v1}, Landroid/animation/ObjectAnimator;->start()V

    iput-boolean v4, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->hasJustWatchPostAnimated:Z

    return-void

    :cond_4
    iget-object v9, v10, Lvideo/like/o7r;->N:Landroid/animation/ObjectAnimator;

    if-eqz v9, :cond_5

    invoke-virtual {v9}, Landroid/animation/Animator;->cancel()V

    iput-object v8, v10, Lvideo/like/o7r;->N:Landroid/animation/ObjectAnimator;

    :cond_5
    :goto_1
    add-int/2addr v7, v4

    goto/16 :goto_0

    :cond_6
    iget-boolean v1, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->hasJustWatchPostAnimated:Z

    if-nez v1, :cond_7

    if-nez v5, :cond_7

    if-lez v6, :cond_7

    invoke-static {}, Lsg/bigo/core/eventbus/z;->y()Lsg/bigo/core/eventbus/y;

    move-result-object v1

    const-string v2, "video.like.action.SHOULD_SHOW_JUST_WATCH_BTN"

    check-cast v1, Lsg/bigo/core/eventbus/LocalBus;

    invoke-virtual {v1, v8, v2}, Lsg/bigo/core/eventbus/LocalBus;->w(Landroid/os/Bundle;Ljava/lang/String;)V

    :cond_7
    :goto_2
    return-void

    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x3f933333    # 1.15f
        0x3f800000    # 1.0f
    .end array-data

    :array_1
    .array-data 4
        0x3f800000    # 1.0f
        0x3f933333    # 1.15f
        0x3f800000    # 1.0f
    .end array-data

    :array_2
    .array-data 4
        0x3f800000    # 1.0f
        0x3f933333    # 1.15f
        0x3f800000    # 1.0f
    .end array-data

    :array_3
    .array-data 4
        0x3f800000    # 1.0f
        0x3f933333    # 1.15f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public static synthetic k(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;I)Lsg/bigo/live/aidl/RoomStruct;
    .locals 0

    invoke-direct {p0, p1}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->lambda$initRevealLive$7(I)Lsg/bigo/live/aidl/RoomStruct;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic l(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;)Lkotlin/Unit;
    .locals 0

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->lambda$setupCaseHelper$9()Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

.method private lambda$initListAdapterV2$1(Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;)Lkotlin/Unit;
    .locals 3

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->TAG:Ljava/lang/String;

    const-string v1, "CreatorVerifyEntranceHolder onClicked"

    invoke-static {v0, v1}, Lvideo/like/hrp;->z(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {}, Lsg/bigo/live/pref/z;->A()Lvideo/like/ekq;

    move-result-object v0

    iget-object v0, v0, Lvideo/like/ekq;->D5:Lvideo/like/enk;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lvideo/like/enk;->a(Z)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x2

    const/4 v2, 0x0

    invoke-static {p1, v1, v2, v0}, Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;->y0(Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;ZLkotlin/jvm/functions/Function0;I)V

    return-object v2
.end method

.method private lambda$initListAdapterV2$2(Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;)Lkotlin/Unit;
    .locals 3

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->TAG:Ljava/lang/String;

    const-string v1, "SuperFollowSetHeadHolder onCloseClicked"

    invoke-static {v0, v1}, Lvideo/like/hrp;->z(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {}, Lsg/bigo/live/pref/z;->A()Lvideo/like/ekq;

    move-result-object v0

    iget-object v0, v0, Lvideo/like/ekq;->b4:Lvideo/like/enk;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lvideo/like/enk;->a(Z)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x2

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-static {p1, v1, v2, v0}, Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;->y0(Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;ZLkotlin/jvm/functions/Function0;I)V

    return-object v2
.end method

.method private lambda$initListAdapterV2$3(Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;)Lkotlin/Unit;
    .locals 3

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->TAG:Ljava/lang/String;

    const-string v1, "InspirationTopicGuideEntranceHolder onClicked"

    invoke-static {v0, v1}, Lvideo/like/hrp;->z(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p1}, Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;->x0()Lsg/bigo/live/community/mediashare/personalpage/list/z;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lsg/bigo/live/community/mediashare/personalpage/list/z;->b(Lsg/bigo/live/community/mediashare/personalpage/list/y$w;)V

    const/4 v0, 0x2

    const/4 v2, 0x1

    invoke-static {p1, v2, v1, v0}, Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;->y0(Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;ZLkotlin/jvm/functions/Function0;I)V

    return-object v1
.end method

.method private lambda$initListAdapterV2$4(Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;)Lkotlin/Unit;
    .locals 3

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->TAG:Ljava/lang/String;

    const-string v1, "MonetizationAdEntranceHolder onClicked"

    invoke-static {v0, v1}, Lvideo/like/hrp;->z(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {}, Lsg/bigo/live/pref/z;->A()Lvideo/like/ekq;

    move-result-object v0

    iget-object v0, v0, Lvideo/like/ekq;->c4:Lvideo/like/enk;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lvideo/like/enk;->a(Z)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x2

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-static {p1, v1, v2, v0}, Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;->y0(Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;ZLkotlin/jvm/functions/Function0;I)V

    return-object v2
.end method

.method private synthetic lambda$initListAdapterV2$5()Lkotlin/Unit;
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mProfileHandle:Lvideo/like/n4b;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lvideo/like/n4b;->h0()V

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method private synthetic lambda$initRevealLive$6()Ljava/lang/Boolean;
    .locals 1

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isResumed()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    invoke-interface {v0}, Lvideo/like/ueb;->P()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {}, Lsg/bigo/live/config/ABSettingsConsumer;->B1()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lvideo/like/ueb;->q()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method private synthetic lambda$initRevealLive$7(I)Lsg/bigo/live/aidl/RoomStruct;
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    invoke-interface {v0, p1}, Lvideo/like/n6i;->F(I)Lsg/bigo/live/aidl/RoomStruct;

    move-result-object p1

    return-object p1
.end method

.method private synthetic lambda$onCreateView$0()Lkotlin/Unit;
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mProfileHandle:Lvideo/like/n4b;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lvideo/like/n4b;->h0()V

    :cond_0
    sget-object v0, Lkotlin/Unit;->z:Lkotlin/Unit;

    return-object v0
.end method

.method private synthetic lambda$onViewCreated$10(Lsg/bigo/live/community/mediashare/personalpage/UserVideosPagerAdapter$TabType;)V
    .locals 1

    invoke-virtual {p1}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosPagerAdapter$TabType;->getValue()I

    move-result p1

    iget v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mTabType:I

    if-ne p1, v0, :cond_0

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onRefresh()V

    :cond_0
    return-void
.end method

.method private synthetic lambda$onViewCreated$11(Lsg/bigo/live/community/mediashare/personalpage/UserVideosPagerAdapter$TabType;)V
    .locals 1

    invoke-virtual {p1}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosPagerAdapter$TabType;->getValue()I

    move-result p1

    iget v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mTabType:I

    if-ne p1, v0, :cond_0

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    :cond_0
    return-void
.end method

.method private synthetic lambda$setupCaseHelper$8()Lkotlin/Unit;
    .locals 1

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onRefresh()V

    sget-object v0, Lkotlin/Unit;->z:Lkotlin/Unit;

    return-object v0
.end method

.method private synthetic lambda$setupCaseHelper$9()Lkotlin/Unit;
    .locals 5

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    instance-of v0, v0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosActivity;

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    const/4 v1, 0x3

    goto :goto_0

    :cond_0
    const/4 v0, 0x7

    const/16 v1, 0x9

    :goto_0
    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v2

    const-string v3, "record_source"

    invoke-static {v2, v3}, Lsg/bigo/live/bigostat/info/shortvideo/y;->C(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x0

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const-string v4, "bottom_tab"

    invoke-static {v3, v4}, Lsg/bigo/live/bigostat/info/shortvideo/y;->C(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lsg/bigo/live/produce/publish/i0;->z()Lsg/bigo/live/produce/publish/dynamicfeature/IPublishDFModule$IPublishManager;

    move-result-object v3

    invoke-interface {v3}, Lsg/bigo/live/produce/publish/dynamicfeature/IPublishDFModule$IPublishManager;->checkPublishing()Z

    move-result v3

    if-eqz v3, :cond_1

    const v0, 0x7f121bba

    invoke-static {v0, v2}, Lvideo/like/pkp;->z(II)V

    sget-object v0, Lkotlin/Unit;->z:Lkotlin/Unit;

    return-object v0

    :cond_1
    invoke-static {}, Lvideo/like/cw3;->w()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-static {}, Lvideo/like/gn0;->v()Landroid/app/Activity;

    move-result-object v0

    invoke-static {}, Lvideo/like/k70;->v()Lvideo/like/sgb;

    move-result-object v3

    if-eqz v3, :cond_2

    invoke-static {}, Lvideo/like/k70;->v()Lvideo/like/sgb;

    move-result-object v3

    invoke-interface {v3}, Lvideo/like/sgb;->C()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-static {}, Lsg/bigo/live/dynamicfeature/effectone/EffectOneAABDownloadManagerKt;->z()Lvideo/like/gia;

    move-result-object v3

    invoke-interface {v3}, Lvideo/like/gia;->u()Z

    move-result v3

    if-nez v3, :cond_2

    const/4 v2, 0x1

    :cond_2
    const/4 v3, 0x5

    invoke-static {v1, v3, v0, v2}, Lvideo/like/y0d;->O(IILandroid/app/Activity;Z)V

    goto :goto_1

    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    move-result-object v2

    const/4 v3, 0x0

    invoke-static {v2, v1, v0, v3, v3}, Lvideo/like/y0d;->D(Landroid/content/Context;IBLvideo/like/hpl;Lsg/bigo/live/produce/record/data/TagMusicInfo;)V

    :goto_1
    sget-object v0, Lkotlin/Unit;->z:Lkotlin/Unit;

    return-object v0
.end method

.method private markPageStayDelay()V
    .locals 4

    iget-object v0, p0, Lcom/yy/iheima/CompatBaseFragment;->mUIHandler:Landroid/os/Handler;

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mMarkPageStayTask:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iget-object v0, p0, Lcom/yy/iheima/CompatBaseFragment;->mUIHandler:Landroid/os/Handler;

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mMarkPageStayTask:Ljava/lang/Runnable;

    const-wide/16 v2, 0x64

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method private onPresentStateChanged(Z)V
    .locals 0

    iput-boolean p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->isShown:Z

    if-eqz p1, :cond_0

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->markPageStayDelay()V

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mPageStayStatHelper:Lvideo/like/fwj;

    invoke-virtual {p1}, Lvideo/like/fwj;->y()V

    :goto_0
    return-void
.end method

.method static bridge synthetic r0(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;)Lvideo/like/fwj;
    .locals 0

    iget-object p0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mPageStayStatHelper:Lvideo/like/fwj;

    return-object p0
.end method

.method private setVideoChoose(Landroid/os/Bundle;)V
    .locals 1

    const-string v0, "args_key_video_choose"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    iput-boolean p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->isVideoChoose:Z

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object p1

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->isVideoChoose:Z

    if-eqz v0, :cond_0

    if-eqz p1, :cond_0

    const/4 v0, 0x0

    invoke-static {p1, v0}, Landroidx/lifecycle/r;->y(Landroidx/fragment/app/FragmentActivity;Landroidx/lifecycle/q$y;)Landroidx/lifecycle/q;

    move-result-object p1

    const-class v0, Lvideo/like/qkq;

    invoke-virtual {p1, v0}, Landroidx/lifecycle/q;->z(Ljava/lang/Class;)Landroidx/lifecycle/o;

    move-result-object p1

    check-cast p1, Lvideo/like/qkq;

    iput-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoChooseViewModel:Lvideo/like/qkq;

    :cond_0
    return-void
.end method

.method static bridge synthetic w0(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;)Lvideo/like/qkq;
    .locals 0

    iget-object p0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoChooseViewModel:Lvideo/like/qkq;

    return-object p0
.end method


# virtual methods
.method public getPuller()Lsg/bigo/live/community/mediashare/puller/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lsg/bigo/live/community/mediashare/puller/j<",
            "Lm/x/common/pdata/VideoPost;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    return-object v0
.end method

.method protected hideEmptyView()V
    .locals 2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lvideo/like/ul2;->hide()V

    :cond_0
    return-void
.end method

.method protected abstract initArguments(Landroid/os/Bundle;)V
.end method

.method protected abstract initOnCreateView(Landroid/view/View;)V
.end method

.method protected abstract initPuller()Lsg/bigo/live/community/mediashare/puller/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lsg/bigo/live/community/mediashare/puller/j<",
            "Lm/x/common/pdata/VideoPost;",
            ">;"
        }
    .end annotation
.end method

.method protected isBottomShow()Z
    .locals 3

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mLayoutManager:Landroidx/recyclerview/widget/GridLayoutManager;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->findLastVisibleItemPosition()I

    move-result v0

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mLayoutManager:Landroidx/recyclerview/widget/GridLayoutManager;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$i;->getChildCount()I

    move-result v1

    iget-object v2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mLayoutManager:Landroidx/recyclerview/widget/GridLayoutManager;

    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$i;->getItemCount()I

    move-result v2

    if-lez v1, :cond_0

    sub-int/2addr v2, v0

    const/16 v0, 0xa

    if-ge v2, v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method protected isTopShow()Z
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mLayoutManager:Landroidx/recyclerview/widget/GridLayoutManager;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method protected loadState(Z)Ls/b/p/a/statistic/ProfileDataConstructStatistic$RequestType;
    .locals 0

    if-nez p1, :cond_0

    sget-object p1, Ls/b/p/a/statistic/ProfileDataConstructStatistic$RequestType;->LoadMore:Ls/b/p/a/statistic/ProfileDataConstructStatistic$RequestType;

    return-object p1

    :cond_0
    iget-boolean p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mFirstLoad:Z

    if-eqz p1, :cond_1

    sget-object p1, Ls/b/p/a/statistic/ProfileDataConstructStatistic$RequestType;->FirstLoad:Ls/b/p/a/statistic/ProfileDataConstructStatistic$RequestType;

    return-object p1

    :cond_1
    sget-object p1, Ls/b/p/a/statistic/ProfileDataConstructStatistic$RequestType;->Refresh:Ls/b/p/a/statistic/ProfileDataConstructStatistic$RequestType;

    return-object p1
.end method

.method public onBusEvent(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 3
    .param p2    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->isShown:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mStickyEventManager:Lsg/bigo/core/eventbus/v;

    if-nez v0, :cond_0

    new-instance v0, Lsg/bigo/core/eventbus/v;

    invoke-direct {v0}, Lsg/bigo/core/eventbus/v;-><init>()V

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mStickyEventManager:Lsg/bigo/core/eventbus/v;

    :cond_0
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mStickyEventManager:Lsg/bigo/core/eventbus/v;

    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lsg/bigo/core/eventbus/v;->z:Ljava/util/ArrayList;

    new-instance v2, Lsg/bigo/core/eventbus/v$z;

    invoke-direct {v2, p1, p2}, Lsg/bigo/core/eventbus/v$z;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :cond_1
    const-string v0, "video.like.action.NOTIFY_KANKAN_VIDEO_DELETED"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-wide/16 v1, 0x0

    if-eqz v0, :cond_3

    if-nez p2, :cond_2

    return-void

    :cond_2
    const-string p1, "key_video_id"

    invoke-virtual {p2, p1, v1, v2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    move-result-wide p1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {v0, p1, p2}, Lsg/bigo/live/community/mediashare/puller/j;->d0(J)V

    goto :goto_1

    :cond_3
    const-string v0, "video.like.action.NOTIFY_KANKAN_VIDEO_PRIVATE_CHANGED"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    if-nez p2, :cond_4

    return-void

    :cond_4
    const-string p1, "key_video_id"

    invoke-virtual {p2, p1, v1, v2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    move-result-wide p1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {v0, p1, p2}, Lsg/bigo/live/community/mediashare/puller/j;->i0(J)V

    goto :goto_1

    :cond_5
    const-string p2, "action_set_top_video"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_7

    const-string p2, "action_cancel_top_video"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_6

    goto :goto_0

    :cond_6
    const-string p2, "video.like.action.SYNC_USER_INFO"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_8

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onRefresh()V

    goto :goto_1

    :cond_7
    :goto_0
    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onRefresh()V

    :cond_8
    :goto_1
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 6

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f0a1e40

    if-ne p1, v0, :cond_6

    invoke-static {}, Lsg/bigo/live/produce/publish/i0;->z()Lsg/bigo/live/produce/publish/dynamicfeature/IPublishDFModule$IPublishManager;

    move-result-object p1

    invoke-interface {p1}, Lsg/bigo/live/produce/publish/dynamicfeature/IPublishDFModule$IPublishManager;->checkPublishing()Z

    move-result p1

    const v0, 0x7f121bba

    const/4 v1, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p0, v0, v1}, Lcom/yy/iheima/CompatBaseFragment;->showToast(II)V

    return-void

    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object p1

    instance-of p1, p1, Lsg/bigo/live/community/mediashare/personalpage/UserVideosActivity;

    const/4 v2, 0x0

    const-string v3, "bottom_tab"

    const-string v4, "record_source"

    if-eqz p1, :cond_2

    const/4 p1, 0x4

    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v5

    invoke-static {v5, v4}, Lsg/bigo/live/bigostat/info/shortvideo/y;->C(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v4, v3}, Lsg/bigo/live/bigostat/info/shortvideo/y;->C(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lsg/bigo/live/produce/publish/i0;->z()Lsg/bigo/live/produce/publish/dynamicfeature/IPublishDFModule$IPublishManager;

    move-result-object v3

    invoke-interface {v3}, Lsg/bigo/live/produce/publish/dynamicfeature/IPublishDFModule$IPublishManager;->checkPublishing()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-static {v0, v1}, Lvideo/like/pkp;->z(II)V

    return-void

    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    move-result-object v0

    const/4 v1, 0x3

    invoke-static {v0, v1, p1, v2, v2}, Lvideo/like/y0d;->D(Landroid/content/Context;IBLvideo/like/hpl;Lsg/bigo/live/produce/record/data/TagMusicInfo;)V

    goto :goto_0

    :cond_2
    const/4 p1, 0x7

    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v5

    invoke-static {v5, v4}, Lsg/bigo/live/bigostat/info/shortvideo/y;->C(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v4, v3}, Lsg/bigo/live/bigostat/info/shortvideo/y;->C(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lsg/bigo/live/produce/publish/i0;->z()Lsg/bigo/live/produce/publish/dynamicfeature/IPublishDFModule$IPublishManager;

    move-result-object v3

    invoke-interface {v3}, Lsg/bigo/live/produce/publish/dynamicfeature/IPublishDFModule$IPublishManager;->checkPublishing()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-static {v0, v1}, Lvideo/like/pkp;->z(II)V

    return-void

    :cond_3
    invoke-static {}, Lvideo/like/cw3;->w()Z

    move-result v0

    const/16 v3, 0x9

    if-eqz v0, :cond_5

    invoke-static {}, Lvideo/like/gn0;->v()Landroid/app/Activity;

    move-result-object p1

    invoke-static {}, Lvideo/like/k70;->v()Lvideo/like/sgb;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-static {}, Lvideo/like/k70;->v()Lvideo/like/sgb;

    move-result-object v0

    invoke-interface {v0}, Lvideo/like/sgb;->C()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-static {}, Lsg/bigo/live/dynamicfeature/effectone/EffectOneAABDownloadManagerKt;->z()Lvideo/like/gia;

    move-result-object v0

    invoke-interface {v0}, Lvideo/like/gia;->u()Z

    move-result v0

    if-nez v0, :cond_4

    const/4 v1, 0x1

    :cond_4
    const/4 v0, 0x5

    invoke-static {v3, v0, p1, v1}, Lvideo/like/y0d;->O(IILandroid/app/Activity;Z)V

    goto :goto_0

    :cond_5
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, v3, p1, v2, v2}, Lvideo/like/y0d;->D(Landroid/content/Context;IBLvideo/like/hpl;Lsg/bigo/live/produce/record/data/TagMusicInfo;)V

    :cond_6
    :goto_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 4

    invoke-super {p0, p1}, Lcom/yy/iheima/CompatBaseFragment;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    move-result-object v0

    if-eqz v0, :cond_1

    const-string v1, "args_key_uid"

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v1

    check-cast v1, Lsg/bigo/live/uid/Uid;

    iput-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    const-string v1, "args_key_tab_type"

    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v1

    iput v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mTabType:I

    const-string v1, "search_id"

    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->searchId:Ljava/lang/String;

    const-string v1, "version"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    iput-boolean v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mNewVersion:Z

    const-string v1, "statistic"

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v3

    check-cast v3, Ls/b/p/a/statistic/ProfileDataConstructStatistic;

    iput-object v3, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mStatistic:Ls/b/p/a/statistic/ProfileDataConstructStatistic;

    if-nez v3, :cond_0

    if-eqz p1, :cond_0

    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Ls/b/p/a/statistic/ProfileDataConstructStatistic;

    iput-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mStatistic:Ls/b/p/a/statistic/ProfileDataConstructStatistic;

    :cond_0
    const-string p1, "use_promote_tip_instead"

    invoke-virtual {v0, p1}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    iput-boolean p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUsePromoteTipInstead:Z

    const-string p1, "can_show_promote_tip"

    invoke-virtual {v0, p1}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p0, p1}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->setCanShowPromoteTip(Ljava/lang/Boolean;)V

    const-string p1, "key_is_in_profile_tab"

    invoke-virtual {v0, p1, v2}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result p1

    iput-boolean p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->isInProfileTab:Z

    invoke-direct {p0, v0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->setVideoChoose(Landroid/os/Bundle;)V

    invoke-virtual {p0, v0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->initArguments(Landroid/os/Bundle;)V

    :cond_1
    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->initDataSource()V

    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 21

    move-object/from16 v6, p0

    const v0, 0x7f0d0260

    const/4 v1, 0x0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    invoke-virtual {v2, v0, v3, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v7

    const v0, 0x7f0a150b

    invoke-virtual {v7, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    iput-object v0, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRefreshLayout:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    const v0, 0x7f0a14fc

    invoke-virtual {v7, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    iput-object v0, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    const v0, 0x7f0a1355

    invoke-virtual {v7, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout;

    iput-object v0, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mContainer:Landroidx/constraintlayout/widget/ConstraintLayout;

    iget-object v0, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRefreshLayout:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setEnabled(Z)V

    iget-object v0, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRefreshLayout:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Landroid/view/View;->setOverScrollMode(I)V

    invoke-direct/range {p0 .. p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->getJustWatchedPostId()J

    move-result-wide v15

    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    :goto_0
    move v2, v0

    goto :goto_1

    :cond_0
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lvideo/like/eei;->e(Landroid/content/Context;)I

    move-result v0

    goto :goto_0

    :goto_1
    invoke-direct/range {p0 .. p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->initRevealLive()V

    const/4 v0, 0x1

    invoke-static {v0}, Lvideo/like/eei;->v(I)I

    move-result v0

    iget-boolean v1, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->isInProfileTab:Z

    if-eqz v1, :cond_1

    const/16 v0, 0x8

    invoke-static {v0}, Lvideo/like/eei;->v(I)I

    move-result v0

    :cond_1
    move v3, v0

    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v1

    invoke-static {}, Lsg/bigo/live/config/ABSettingsConsumer;->M2()Z

    move-result v0

    if-eqz v0, :cond_3

    if-eqz v1, :cond_3

    iget-object v0, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Lvideo/like/ueb;->getUid()Lsg/bigo/live/uid/Uid;

    move-result-object v0

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->longValue()J

    move-result-wide v4

    iget-object v0, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->longValue()J

    move-result-wide v8

    cmp-long v0, v4, v8

    if-eqz v0, :cond_4

    :cond_2
    move-object/from16 v0, p0

    move-wide v4, v15

    invoke-direct/range {v0 .. v5}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->initListAdapterV2(Landroidx/fragment/app/FragmentActivity;IIJ)Lvideo/like/ueb;

    move-result-object v0

    iput-object v0, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    goto :goto_2

    :cond_3
    new-instance v0, Lsg/bigo/live/community/mediashare/personalpage/d;

    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v9

    iget v10, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mTabType:I

    iget-object v11, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    iget-object v1, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUserVideoDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v1}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v12

    mul-int/lit8 v3, v3, 0x4

    sub-int/2addr v2, v3

    int-to-float v1, v2

    const v2, 0x3ee38e39

    mul-float v1, v1, v2

    float-to-int v1, v1

    int-to-short v13, v1

    iget-object v14, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->searchId:Ljava/lang/String;

    iget-boolean v1, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->isVideoChoose:Z

    iget-object v2, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoChooseViewModel:Lvideo/like/qkq;

    iget-object v3, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRevealLiveScheduler:Lsg/bigo/live/listreveal/RevealLiveScheduler;

    iget-boolean v4, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->isInProfileTab:Z

    move-object v8, v0

    move/from16 v17, v1

    move-object/from16 v18, v2

    move-object/from16 v19, v3

    move/from16 v20, v4

    invoke-direct/range {v8 .. v20}, Lsg/bigo/live/community/mediashare/personalpage/d;-><init>(Landroid/content/Context;ILsg/bigo/live/uid/Uid;ISLjava/lang/String;JZLvideo/like/qkq;Lsg/bigo/live/listreveal/RevealLiveScheduler;Z)V

    iput-object v0, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    :cond_4
    :goto_2
    iget-object v0, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    new-instance v1, Lvideo/like/n7k;

    const/4 v2, 0x2

    invoke-direct {v1, v6, v2}, Lvideo/like/n7k;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v0, v1}, Lvideo/like/ueb;->k(Lvideo/like/n7k;)V

    iget-object v0, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    invoke-static {v0}, Lvideo/like/veb;->z(Lvideo/like/ueb;)Landroidx/recyclerview/widget/RecyclerView$Adapter;

    move-result-object v0

    new-instance v1, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment$z;

    invoke-direct {v1, v6}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment$z;-><init>(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;)V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->registerAdapterDataObserver(Landroidx/recyclerview/widget/RecyclerView$c;)V

    new-instance v0, Lsg/bigo/live/utils/LoginStateObserver;

    invoke-direct {v0, v6, v6}, Lsg/bigo/live/utils/LoginStateObserver;-><init>(Lsg/bigo/live/utils/LoginStateObserver$z;Lvideo/like/bxd;)V

    iput-object v0, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mLoginObserver:Lsg/bigo/live/utils/LoginStateObserver;

    iget-object v0, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    iget-object v1, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    invoke-static {v1}, Lvideo/like/veb;->z(Lvideo/like/ueb;)Landroidx/recyclerview/widget/RecyclerView$Adapter;

    move-result-object v1

    invoke-direct {v6, v0, v1}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->initRecyclerView(Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    invoke-virtual/range {p0 .. p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->setupCaseHelper()V

    invoke-virtual {v6, v7}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->initOnCreateView(Landroid/view/View;)V

    iget-boolean v0, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->firstResume:Z

    if-eqz v0, :cond_5

    instance-of v0, v6, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;

    if-eqz v0, :cond_5

    invoke-static {}, Lsg/bigo/live/config/ABSettingsConsumer;->L2()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    sput-wide v0, Lvideo/like/m7r;->y:J

    invoke-virtual/range {p0 .. p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onRefresh()V

    :cond_5
    new-instance v0, Lvideo/like/fwj;

    iget-object v1, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    new-instance v2, Lvideo/like/o4e;

    iget-object v3, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mLayoutManager:Landroidx/recyclerview/widget/GridLayoutManager;

    invoke-direct {v2, v3}, Lvideo/like/o4e;-><init>(Landroidx/recyclerview/widget/LinearLayoutManager;)V

    iget-object v3, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    invoke-interface {v3}, Lvideo/like/ueb;->h()Lvideo/like/kon;

    move-result-object v3

    const-string v4, "personal_list"

    invoke-direct {v0, v1, v2, v3, v4}, Lvideo/like/fwj;-><init>(Landroidx/recyclerview/widget/RecyclerView;Lvideo/like/uhd;Lvideo/like/kon;Ljava/lang/String;)V

    iput-object v0, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mPageStayStatHelper:Lvideo/like/fwj;

    new-instance v0, Lvideo/like/cwj;

    iget-object v1, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    new-instance v2, Lvideo/like/o4e;

    iget-object v3, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mLayoutManager:Landroidx/recyclerview/widget/GridLayoutManager;

    invoke-direct {v2, v3}, Lvideo/like/o4e;-><init>(Landroidx/recyclerview/widget/LinearLayoutManager;)V

    iget-object v3, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    invoke-interface {v3}, Lvideo/like/ueb;->h()Lvideo/like/kon;

    move-result-object v3

    invoke-direct {v0, v1, v2, v3, v4}, Lvideo/like/cwj;-><init>(Landroidx/recyclerview/widget/RecyclerView;Lvideo/like/uhd;Lvideo/like/kon;Ljava/lang/String;)V

    iput-object v0, v6, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mPageScrollStatHelper:Lvideo/like/cwj;

    return-object v7
.end method

.method public onDestroy()V
    .locals 2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mPullerChangedListener:Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment$b;

    invoke-virtual {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->b0(Lsg/bigo/live/community/mediashare/puller/s0$u;)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/puller/s0;->o0()Z

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUserVideoDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0, p0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->Z(Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource$y;)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUserVideoDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    invoke-static {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->Y(I)V

    invoke-static {}, Lsg/bigo/core/eventbus/z;->y()Lsg/bigo/core/eventbus/y;

    move-result-object v0

    check-cast v0, Lsg/bigo/core/eventbus/LocalBus;

    invoke-virtual {v0, p0}, Lsg/bigo/core/eventbus/LocalBus;->u(Lsg/bigo/core/eventbus/y$z;)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mLoginObserver:Lsg/bigo/live/utils/LoginStateObserver;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lsg/bigo/live/utils/LoginStateObserver;->x()V

    :cond_0
    invoke-super {p0}, Lcom/yy/iheima/CompatBaseFragment;->onDestroy()V

    return-void
.end method

.method public onDestroyView()V
    .locals 2

    invoke-super {p0}, Lcom/yy/iheima/CompatBaseFragment;->onDestroyView()V

    iget-object v0, p0, Lcom/yy/iheima/CompatBaseFragment;->mUIHandler:Landroid/os/Handler;

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mMarkPageStayTask:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRefreshLayout:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$a;)V

    :cond_0
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->clearOnScrollListeners()V

    :cond_1
    return-void
.end method

.method public onItemIndexChange(III)V
    .locals 0

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    if-eqz p1, :cond_0

    invoke-virtual {p1, p3}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    :cond_0
    return-void
.end method

.method protected onLoadMore()V
    .locals 4

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mStatistic:Ls/b/p/a/statistic/ProfileDataConstructStatistic;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/puller/s0;->s()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mStatistic:Ls/b/p/a/statistic/ProfileDataConstructStatistic;

    sget-object v1, Ls/b/p/a/statistic/ProfileDataConstructStatistic$RequestType;->LoadMore:Ls/b/p/a/statistic/ProfileDataConstructStatistic$RequestType;

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->tabTypeOf()Ls/b/p/a/statistic/ProfileDataConstructStatistic$TabType;

    move-result-object v2

    const v3, 0xca31d

    invoke-virtual {v0, v3, v1, v2}, Ls/b/p/a/statistic/ProfileDataConstructStatistic;->reportListRequestStart(ILs/b/p/a/statistic/ProfileDataConstructStatistic$RequestType;Ls/b/p/a/statistic/ProfileDataConstructStatistic$TabType;)V

    :cond_0
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p0}, Lsg/bigo/live/community/mediashare/puller/s0;->Z(ZLsg/bigo/live/community/mediashare/puller/s0$b;)Z

    return-void
.end method

.method public onLoginStateChanged(I)V
    .locals 1

    const/4 v0, 0x2

    if-ne p1, v0, :cond_0

    const/4 p1, 0x1

    iput-boolean p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->refreshWhenResume:Z

    :cond_0
    return-void
.end method

.method public onPause()V
    .locals 1

    invoke-super {p0}, Lcom/yy/iheima/CompatBaseFragment;->onPause()V

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onPresentStateChanged(Z)V

    return-void
.end method

.method protected onPullUpLoadMore()V
    .locals 0

    return-void
.end method

.method public onRefresh()V
    .locals 5

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    invoke-static {}, Lvideo/like/boh;->z()Z

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x2

    invoke-virtual {p0, v0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->showEmptyView(I)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mStatistic:Ls/b/p/a/statistic/ProfileDataConstructStatistic;

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/puller/s0;->s()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mStatistic:Ls/b/p/a/statistic/ProfileDataConstructStatistic;

    invoke-virtual {p0, v1}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->loadState(Z)Ls/b/p/a/statistic/ProfileDataConstructStatistic$RequestType;

    move-result-object v2

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->tabTypeOf()Ls/b/p/a/statistic/ProfileDataConstructStatistic$TabType;

    move-result-object v3

    const v4, 0xca31d

    invoke-virtual {v0, v4, v2, v3}, Ls/b/p/a/statistic/ProfileDataConstructStatistic;->reportListRequestStart(ILs/b/p/a/statistic/ProfileDataConstructStatistic$RequestType;Ls/b/p/a/statistic/ProfileDataConstructStatistic$TabType;)V

    :cond_2
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {v0, v1, p0}, Lsg/bigo/live/community/mediashare/puller/s0;->Z(ZLsg/bigo/live/community/mediashare/puller/s0$b;)Z

    :goto_0
    return-void
.end method

.method public onResume()V
    .locals 4

    invoke-super {p0}, Lcom/yy/iheima/CompatBaseFragment;->onResume()V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result v0

    const/4 v1, 0x6

    if-eqz v0, :cond_3

    iget v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mTabType:I

    if-nez v0, :cond_0

    invoke-static {}, Lvideo/like/bkr;->w()Lvideo/like/bkr;

    move-result-object v0

    const-string v1, "v02"

    invoke-virtual {v0, v1}, Lvideo/like/bkr;->j(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    if-ne v0, v1, :cond_1

    invoke-static {}, Lvideo/like/bkr;->w()Lvideo/like/bkr;

    move-result-object v0

    const-string v1, "v21"

    invoke-virtual {v0, v1}, Lvideo/like/bkr;->j(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    const/4 v1, 0x7

    if-ne v0, v1, :cond_2

    invoke-static {}, Lvideo/like/bkr;->w()Lvideo/like/bkr;

    move-result-object v0

    const-string v1, "v23"

    invoke-virtual {v0, v1}, Lvideo/like/bkr;->j(Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    invoke-static {}, Lvideo/like/bkr;->w()Lvideo/like/bkr;

    move-result-object v0

    const-string v1, "v04"

    invoke-virtual {v0, v1}, Lvideo/like/bkr;->j(Ljava/lang/String;)V

    goto :goto_0

    :cond_3
    iget v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mTabType:I

    if-nez v0, :cond_4

    invoke-static {}, Lvideo/like/bkr;->w()Lvideo/like/bkr;

    move-result-object v0

    const-string v1, "v03"

    invoke-virtual {v0, v1}, Lvideo/like/bkr;->j(Ljava/lang/String;)V

    goto :goto_0

    :cond_4
    if-ne v0, v1, :cond_5

    invoke-static {}, Lvideo/like/bkr;->w()Lvideo/like/bkr;

    move-result-object v0

    const-string v1, "v22"

    invoke-virtual {v0, v1}, Lvideo/like/bkr;->j(Ljava/lang/String;)V

    goto :goto_0

    :cond_5
    invoke-static {}, Lvideo/like/bkr;->w()Lvideo/like/bkr;

    move-result-object v0

    const-string v1, "v15"

    invoke-virtual {v0, v1}, Lvideo/like/bkr;->j(Ljava/lang/String;)V

    :goto_0
    const/4 v0, 0x1

    invoke-direct {p0, v0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onPresentStateChanged(Z)V

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->firstResume:Z

    if-nez v0, :cond_7

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mStickyEventManager:Lsg/bigo/core/eventbus/v;

    if-eqz v0, :cond_7

    iget-object v0, v0, Lsg/bigo/core/eventbus/v;->z:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_7

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mStickyEventManager:Lsg/bigo/core/eventbus/v;

    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lsg/bigo/core/eventbus/v;->z:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lsg/bigo/core/eventbus/v$z;

    iget-object v3, v2, Lsg/bigo/core/eventbus/v$z;->z:Ljava/lang/String;

    iget-object v2, v2, Lsg/bigo/core/eventbus/v$z;->y:Landroid/os/Bundle;

    invoke-interface {p0, v3, v2}, Lsg/bigo/core/eventbus/y$z;->onBusEvent(Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_1

    :catchall_0
    move-exception v1

    goto :goto_2

    :cond_6
    iget-object v1, v0, Lsg/bigo/core/eventbus/v;->z:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    goto :goto_3

    :goto_2
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1

    :cond_7
    :goto_3
    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->firstResume:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_b

    iput-boolean v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->firstResume:Z

    instance-of v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;

    if-nez v0, :cond_8

    invoke-static {}, Lsg/bigo/live/config/ABSettingsConsumer;->L2()Z

    move-result v0

    if-nez v0, :cond_9

    :cond_8
    invoke-static {}, Lsg/bigo/live/config/ABSettingsConsumer;->L2()Z

    move-result v0

    if-nez v0, :cond_b

    :cond_9
    invoke-static {}, Lsg/bigo/live/config/ABSettingsConsumer;->L2()Z

    move-result v0

    if-nez v0, :cond_a

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v2

    sput-wide v2, Lvideo/like/m7r;->y:J

    :cond_a
    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onRefresh()V

    :cond_b
    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->refreshWhenResume:Z

    if-eqz v0, :cond_c

    iput-boolean v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->refreshWhenResume:Z

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onRefresh()V

    :cond_c
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2
    .param p1    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    const-string v0, "statistic"

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mStatistic:Ls/b/p/a/statistic/ProfileDataConstructStatistic;

    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    return-void
.end method

.method public onStop()V
    .locals 1

    invoke-super {p0}, Lcom/yy/iheima/CompatBaseFragment;->onStop()V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mPageStayStatHelper:Lvideo/like/fwj;

    invoke-virtual {v0}, Lvideo/like/fwj;->y()V

    return-void
.end method

.method protected abstract onVideoItemsChangedCallBack(ZI)V
.end method

.method public onVideoPullFailure(IZ)V
    .locals 3

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mStatistic:Ls/b/p/a/statistic/ProfileDataConstructStatistic;

    if-eqz v0, :cond_0

    invoke-virtual {p0, p2}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->loadState(Z)Ls/b/p/a/statistic/ProfileDataConstructStatistic$RequestType;

    move-result-object p2

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->tabTypeOf()Ls/b/p/a/statistic/ProfileDataConstructStatistic$TabType;

    move-result-object v1

    const v2, 0xca31d

    invoke-virtual {v0, v2, p1, p2, v1}, Ls/b/p/a/statistic/ProfileDataConstructStatistic;->reportListRequestFail(IILs/b/p/a/statistic/ProfileDataConstructStatistic$RequestType;Ls/b/p/a/statistic/ProfileDataConstructStatistic$TabType;)V

    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    move-result p2

    if-nez p2, :cond_1

    return-void

    :cond_1
    const p2, 0x7f1213e0

    const/4 v0, 0x0

    invoke-virtual {p0, p2, v0}, Lcom/yy/iheima/CompatBaseFragment;->showToast(II)V

    invoke-virtual {p0, p1}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->showEmptyView(I)V

    return-void
.end method

.method public onVideoPullSuccess(ZI)V
    .locals 7

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mStatistic:Ls/b/p/a/statistic/ProfileDataConstructStatistic;

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->loadState(Z)Ls/b/p/a/statistic/ProfileDataConstructStatistic$RequestType;

    move-result-object v1

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->tabTypeOf()Ls/b/p/a/statistic/ProfileDataConstructStatistic$TabType;

    move-result-object v2

    const v3, 0xca31d

    invoke-virtual {v0, v3, v1, v2, p2}, Ls/b/p/a/statistic/ProfileDataConstructStatistic;->reportListRequestSuccess(ILs/b/p/a/statistic/ProfileDataConstructStatistic$RequestType;Ls/b/p/a/statistic/ProfileDataConstructStatistic$TabType;I)V

    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    move-result v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    const/4 v0, 0x0

    iput-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mFirstLoad:Z

    invoke-virtual {p0}, Lcom/yy/iheima/CompatBaseFragment;->isUIAccessible()Z

    move-result v1

    if-eqz v1, :cond_4

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mProfileHandle:Lvideo/like/n4b;

    if-eqz v1, :cond_3

    if-eqz p1, :cond_2

    iget p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mTabType:I

    if-nez p1, :cond_2

    invoke-static {}, Lsg/bigo/live/config/ABSettingsConsumer;->L2()Z

    move-result p1

    if-eqz p1, :cond_2

    const/4 p1, -0x1

    goto :goto_0

    :cond_2
    iget p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mTabType:I

    :goto_0
    invoke-interface {v1, p1}, Lvideo/like/n4b;->i0(I)V

    goto :goto_1

    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object p1

    instance-of p1, p1, Lsg/bigo/live/community/mediashare/personalpage/UserVideosActivity;

    if-eqz p1, :cond_4

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object p1

    check-cast p1, Lsg/bigo/live/community/mediashare/personalpage/UserVideosActivity;

    iget v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mTabType:I

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lsg/bigo/core/task/AppExecutors;->g()Lsg/bigo/core/task/AppExecutors;

    move-result-object v2

    sget-object v3, Lsg/bigo/core/task/TaskType;->BACKGROUND:Lsg/bigo/core/task/TaskType;

    new-instance v4, Lsg/bigo/live/community/mediashare/personalpage/a;

    invoke-direct {v4, p1, v1}, Lsg/bigo/live/community/mediashare/personalpage/a;-><init>(Lsg/bigo/live/community/mediashare/personalpage/UserVideosActivity;I)V

    const-wide/16 v5, 0x0

    invoke-virtual {v2, v3, v5, v6, v4}, Lsg/bigo/core/task/AppExecutors;->d(Lsg/bigo/core/task/TaskType;JLjava/lang/Runnable;)Lvideo/like/yio;

    :cond_4
    :goto_1
    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    const/4 v1, 0x1

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Lsg/bigo/live/community/mediashare/puller/s0;->u()Z

    move-result p1

    if-nez p1, :cond_5

    const/4 p1, 0x1

    goto :goto_2

    :cond_5
    const/4 p1, 0x0

    :goto_2
    iput-boolean p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->isAllLoaded:Z

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->TAG:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "newIsAllLoaded:"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-boolean v3, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->isAllLoaded:Z

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v3, ", oldIsAllLoaded:"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-nez p2, :cond_6

    const/4 v0, 0x1

    :cond_6
    invoke-static {v2, v0, p1}, Lvideo/like/of;->y(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    iput-boolean v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mResultReturn:Z

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->updateEmptyViewState()V

    return-void
.end method

.method public bridge synthetic onVideoPullSuccess(ZIZ)V
    .locals 0

    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 3
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    invoke-super {p0, p1, p2}, Landroidx/fragment/app/Fragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object p1

    instance-of p2, p1, Lcom/yy/iheima/startup/MainActivity;

    if-eqz p2, :cond_0

    invoke-static {p1}, Lsg/bigo/live/main/vm/a$z;->z(Landroidx/fragment/app/FragmentActivity;)Lvideo/like/p0g;

    move-result-object p1

    invoke-virtual {p1}, Lvideo/like/p0g;->V2()Landroidx/lifecycle/LiveData;

    move-result-object p2

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Lvideo/like/bxd;

    move-result-object v0

    new-instance v1, Lvideo/like/uzd;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Lvideo/like/uzd;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p2, v0, v1}, Landroidx/lifecycle/LiveData;->observe(Lvideo/like/bxd;Lvideo/like/g1i;)V

    invoke-virtual {p1}, Lvideo/like/p0g;->Vd()Landroidx/lifecycle/LiveData;

    move-result-object p1

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Lvideo/like/bxd;

    move-result-object p2

    new-instance v0, Lvideo/like/wzd;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, Lvideo/like/wzd;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/LiveData;->observe(Lvideo/like/bxd;Lvideo/like/g1i;)V

    :cond_0
    return-void
.end method

.method protected onYYCreate()V
    .locals 10

    invoke-super {p0}, Lcom/yy/iheima/CompatBaseFragment;->onYYCreate()V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRefreshLayout:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    invoke-virtual {v0, p0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$a;)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {}, Lsg/bigo/core/eventbus/z;->y()Lsg/bigo/core/eventbus/y;

    move-result-object v0

    const-string v6, "action_set_top_video"

    const-string v7, "action_cancel_top_video"

    const-string v1, "video.like.action.NOTIFY_KANKAN_VIDEO_DELETED"

    const-string v2, "video.like.action.NOTIFY_KANKAN_VIDEO_PUBLISH"

    const-string v3, "video.like.action.NOTIFY_KANKAN_ATLAS_PUBLISH"

    const-string v4, "video.like.action.NOTIFY_KANKAN_VIDEO_LIKE_CHANGED"

    const-string v5, "video.like.action.NOTIFY_KANKAN_VIDEO_PRIVATE_CHANGED"

    const-string v8, ".action.NOTIFY_USER_OWNER_COLLECTION_CHANGE"

    const-string v9, ".action.NOTIFY_COLLECTION_DELETE"

    filled-new-array/range {v1 .. v9}, [Ljava/lang/String;

    move-result-object v1

    check-cast v0, Lsg/bigo/core/eventbus/LocalBus;

    invoke-virtual {v0, p0, v1}, Lsg/bigo/core/eventbus/LocalBus;->x(Lsg/bigo/core/eventbus/y$z;[Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-static {}, Lsg/bigo/core/eventbus/z;->y()Lsg/bigo/core/eventbus/y;

    move-result-object v0

    const-string v1, "video.like.action.NOTIFY_ADD_FOLLOW"

    const-string v2, "video.like.action.NOTIFY_ADD_FOLLOW_REQUESTED"

    const-string v3, "video.like.action.NOTIFY_DELETE_FOLLOW"

    const-string v4, "video.like.action.SYNC_USER_INFO"

    filled-new-array {v1, v2, v3, v4}, [Ljava/lang/String;

    move-result-object v1

    check-cast v0, Lsg/bigo/core/eventbus/LocalBus;

    invoke-virtual {v0, p0, v1}, Lsg/bigo/core/eventbus/LocalBus;->x(Lsg/bigo/core/eventbus/y$z;[Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public refreshWhenResume()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->refreshWhenResume:Z

    return-void
.end method

.method public setCanShowPromoteTip(Ljava/lang/Boolean;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iput-boolean p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mCanShowPromoteTip:Z

    return-void
.end method

.method public setProfileHandle(Lvideo/like/n4b;)V
    .locals 0

    iput-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mProfileHandle:Lvideo/like/n4b;

    return-void
.end method

.method protected setupCaseHelper()V
    .locals 3

    new-instance v0, Lvideo/like/ul2$z;

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mContainer:Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lvideo/like/ul2$z;-><init>(Landroid/view/ViewGroup;Landroid/content/Context;)V

    new-instance v1, Lvideo/like/nlq;

    invoke-direct {v1, p0}, Lvideo/like/nlq;-><init>(Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;)V

    invoke-virtual {v0, v1}, Lvideo/like/ul2$z;->g(Lkotlin/jvm/functions/Function0;)V

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->getEmptyMarginTop()I

    move-result v1

    invoke-virtual {v0, v1}, Lvideo/like/ul2$z;->c(I)V

    const v1, 0x7f06078b

    invoke-virtual {v0, v1}, Lvideo/like/ul2$z;->y(I)V

    invoke-virtual {v0}, Lvideo/like/ul2$z;->z()Lvideo/like/ul2;

    move-result-object v0

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    new-instance v1, Lvideo/like/den;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Lvideo/like/den;-><init>(Landroid/view/View$OnCreateContextMenuListener;I)V

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->m(Lkotlin/jvm/functions/Function0;)V

    return-void
.end method

.method public showAccountDeletedView()V
    .locals 2

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->s(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->r(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->o(I)V

    const/16 v0, 0xe

    invoke-virtual {p0, v0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->showEmptyView(I)V

    :cond_0
    return-void
.end method

.method public showBlockEmptyView()V
    .locals 3

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    if-eqz v0, :cond_0

    const v1, 0x7f120256

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->s(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->r(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const/16 v2, 0x10

    invoke-virtual {v0, v2}, Lvideo/like/ul2;->t(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->o(I)V

    const/16 v0, 0xe

    invoke-virtual {p0, v0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->showEmptyView(I)V

    :cond_0
    return-void
.end method

.method public showEmptyView(I)V
    .locals 1

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method protected tabTypeOf()Ls/b/p/a/statistic/ProfileDataConstructStatistic$TabType;
    .locals 2

    iget v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mTabType:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    sget-object v0, Ls/b/p/a/statistic/ProfileDataConstructStatistic$TabType;->Like:Ls/b/p/a/statistic/ProfileDataConstructStatistic$TabType;

    return-object v0

    :cond_0
    const/4 v1, 0x6

    if-ne v0, v1, :cond_1

    sget-object v0, Ls/b/p/a/statistic/ProfileDataConstructStatistic$TabType;->SuperFollow:Ls/b/p/a/statistic/ProfileDataConstructStatistic$TabType;

    return-object v0

    :cond_1
    sget-object v0, Ls/b/p/a/statistic/ProfileDataConstructStatistic$TabType;->Video:Ls/b/p/a/statistic/ProfileDataConstructStatistic$TabType;

    return-object v0
.end method

.method protected abstract updateEmptyViewState()V
.end method

~~~

## smali_classes7/sg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment.smali
~~~smali
.class public final Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;
.super Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment$z;,
        Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment$y;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
.end annotation


# static fields
.field public static final Companion:Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment$z;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private static final TAG:Ljava/lang/String; = "UserLikeVideosListFragment"
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field private mHasLikeVideo:Z

.field private mLikeListVisibility:B

.field private mLikeListVisibilityLoadedListener:Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment$y;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment$z;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment$z;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;->Companion:Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment$z;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;-><init>()V

    return-void
.end method

.method public static synthetic O0(Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;BZ)V
    .locals 0

    invoke-static {p0, p1, p2}, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;->initPuller$lambda$0(Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;BZ)V

    return-void
.end method

.method private static final initPuller$lambda$0(Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;BZ)V
    .locals 1

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    iput-boolean p2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;->mHasLikeVideo:Z

    iput-byte p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;->mLikeListVisibility:B

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    if-eqz p1, :cond_1

    if-eqz p2, :cond_0

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {p1}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result p1

    if-nez p1, :cond_0

    iget-object p0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const p1, 0x7f120a5c

    invoke-virtual {p0, p1}, Lvideo/like/ul2;->s(I)V

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const p2, 0x7f1203d8

    invoke-virtual {p1, p2}, Lvideo/like/ul2;->s(I)V

    iget-object p0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const p1, 0x7f08194f

    invoke-virtual {p0, p1}, Lvideo/like/ul2;->r(I)V

    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method protected initArguments(Landroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/os/Bundle;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    return-void
.end method

.method protected initOnCreateView(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    return-void
.end method

.method protected initPuller()Lsg/bigo/live/community/mediashare/puller/j;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lsg/bigo/live/community/mediashare/puller/j<",
            "Lm/x/common/pdata/VideoPost;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUserVideoDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    const/16 v1, 0x18

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.PostPuller<*>"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/j;

    move-object v1, v0

    check-cast v1, Lsg/bigo/live/community/mediashare/puller/e0;

    iget-object v2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v1, v2}, Lsg/bigo/live/community/mediashare/puller/e0;->x0(Lsg/bigo/live/uid/Uid;)V

    new-instance v2, Lvideo/like/oeg;

    const/4 v3, 0x3

    invoke-direct {v2, p0, v3}, Lvideo/like/oeg;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v1, v2}, Lsg/bigo/live/community/mediashare/puller/e0;->w0(Lvideo/like/oeg;)V

    return-object v0
.end method

.method public onBusEvent(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 6
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    invoke-super {p0, p1, p2}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onBusEvent(Ljava/lang/String;Landroid/os/Bundle;)V

    const-string v0, "action_relationship_changed"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    if-eqz p2, :cond_3

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {p1}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    iget-boolean p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;->mHasLikeVideo:Z

    if-eqz p1, :cond_9

    iget-byte p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;->mLikeListVisibility:B

    const/4 v0, 0x1

    if-ne p1, v0, :cond_9

    const-string p1, "key_relationship_old"

    invoke-virtual {p2, p1}, Landroid/os/Bundle;->getByte(Ljava/lang/String;)B

    move-result p1

    const-string v1, "key_relationship_new"

    invoke-virtual {p2, v1}, Landroid/os/Bundle;->getByte(Ljava/lang/String;)B

    move-result p2

    if-eq p1, v0, :cond_1

    if-eq p2, v0, :cond_2

    :cond_1
    if-ne p1, v0, :cond_9

    if-eq p2, v0, :cond_9

    :cond_2
    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onRefresh()V

    goto :goto_2

    :cond_3
    :goto_0
    return-void

    :cond_4
    const-string v0, "video.like.action.NOTIFY_KANKAN_VIDEO_LIKE_CHANGED"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    if-nez p2, :cond_5

    return-void

    :cond_5
    const-string p1, "key_like_id"

    const-wide/16 v0, 0x0

    invoke-virtual {p2, p1, v0, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    move-result-wide v2

    const-string p1, "key_video_id"

    invoke-virtual {p2, p1, v0, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    move-result-wide v4

    const-string p1, "key_video_post"

    invoke-virtual {p2, p1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/yy/sdk/protocol/garble/DataStructWrapper;

    if-eqz p1, :cond_6

    invoke-virtual {p1}, Lcom/yy/sdk/protocol/garble/DataStructWrapper;->getDataStruct()Lvideo/like/f5n;

    move-result-object p2

    if-eqz p2, :cond_6

    invoke-virtual {p1}, Lcom/yy/sdk/protocol/garble/DataStructWrapper;->getDataStruct()Lvideo/like/f5n;

    move-result-object p1

    goto :goto_1

    :cond_6
    const/4 p1, 0x0

    :goto_1
    check-cast p1, Lm/x/common/pdata/VideoPost;

    cmp-long p2, v2, v0

    if-eqz p2, :cond_7

    if-eqz p1, :cond_9

    iget-object p2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {p2, p1}, Lsg/bigo/live/community/mediashare/puller/j;->r0(Lm/x/common/pdata/VideoPost;)V

    goto :goto_2

    :cond_7
    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {p1, v4, v5}, Lsg/bigo/live/community/mediashare/puller/j;->d0(J)V

    goto :goto_2

    :cond_8
    const-string p2, "video.like.action.NOTIFY_PAID_VIDEO_PAID"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_9

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->refreshWhenResume()V

    :cond_9
    :goto_2
    return-void
.end method

.method public onDestroy()V
    .locals 2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    instance-of v1, v0, Lsg/bigo/live/community/mediashare/puller/e0;

    if-eqz v1, :cond_0

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.UserLikePuller"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/e0;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lsg/bigo/live/community/mediashare/puller/e0;->w0(Lvideo/like/oeg;)V

    :cond_0
    invoke-static {}, Lsg/bigo/core/eventbus/z;->y()Lsg/bigo/core/eventbus/y;

    move-result-object v0

    check-cast v0, Lsg/bigo/core/eventbus/LocalBus;

    invoke-virtual {v0, p0}, Lsg/bigo/core/eventbus/LocalBus;->u(Lsg/bigo/core/eventbus/y$z;)V

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onDestroy()V

    return-void
.end method

.method protected onVideoItemsChangedCallBack(ZI)V
    .locals 2

    iget-object p2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/puller/s0;->n()Ljava/util/ArrayList;

    move-result-object v0

    const-string v1, "getVideoItems(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2, v0, p1}, Lvideo/like/ueb;->R(Ljava/util/Collection;Z)V

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;->updateEmptyViewState()V

    return-void
.end method

.method public bridge synthetic onVideoPullSuccess(ZIZ)V
    .locals 0

    return-void
.end method

.method protected onYYCreate()V
    .locals 3

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onYYCreate()V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {}, Lsg/bigo/core/eventbus/z;->y()Lsg/bigo/core/eventbus/y;

    move-result-object v0

    const-string v1, "action_relationship_changed"

    const-string v2, "video.like.action.NOTIFY_PAID_VIDEO_PAID"

    filled-new-array {v1, v2}, [Ljava/lang/String;

    move-result-object v1

    check-cast v0, Lsg/bigo/core/eventbus/LocalBus;

    invoke-virtual {v0, p0, v1}, Lsg/bigo/core/eventbus/LocalBus;->x(Lsg/bigo/core/eventbus/y$z;[Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public final setOnLikeListStatusLoadedListener(Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment$y;)V
    .locals 1
    .param p1    # Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment$y;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    const-string v0, "listener"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method protected setupCaseHelper()V
    .locals 3

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->setupCaseHelper()V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result v0

    const v1, 0x7f08194f

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const v2, 0x7f120405

    invoke-virtual {v0, v2}, Lvideo/like/ul2;->s(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->r(I)V

    goto :goto_0

    :cond_0
    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;->mHasLikeVideo:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const v1, 0x7f120a5c

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->s(I)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const v2, 0x7f1203d8

    invoke-virtual {v0, v2}, Lvideo/like/ul2;->s(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->r(I)V

    :goto_0
    return-void
.end method

.method public showAccountDeletedView()V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;->mHasLikeVideo:Z

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->showAccountDeletedView()V

    return-void
.end method

.method public showEmptyView(I)V
    .locals 1

    invoke-super {p0, p1}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->showEmptyView(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mNewVersion:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUsePromoteTipInstead:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mCanShowPromoteTip:Z

    if-eqz v0, :cond_0

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Lvideo/like/ul2;->Q(I)V

    return-void

    :cond_0
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Lvideo/like/ul2;->z(I)V

    :cond_1
    return-void
.end method

.method protected updateEmptyViewState()V
    .locals 2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    const-string v1, "mListAdapter"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lvideo/like/veb;->z(Lvideo/like/ueb;)Landroidx/recyclerview/widget/RecyclerView$Adapter;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->getItemCount()I

    move-result v0

    if-nez v0, :cond_0

    const/16 v0, 0xe

    invoke-virtual {p0, v0}, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;->showEmptyView(I)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->hideEmptyView()V

    :goto_0
    return-void
.end method

~~~

## smali_classes7/sg/bigo/live/community/mediashare/puller/s0.smali
~~~smali
.class public abstract Lsg/bigo/live/community/mediashare/puller/s0;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsg/bigo/live/community/mediashare/puller/s0$b;,
        Lsg/bigo/live/community/mediashare/puller/s0$a;,
        Lsg/bigo/live/community/mediashare/puller/s0$u;,
        Lsg/bigo/live/community/mediashare/puller/s0$v;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field private static g:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lsg/bigo/live/community/mediashare/puller/s0;",
            ">;"
        }
    .end annotation
.end field

.field public static final synthetic h:I


# instance fields
.field protected b:Z

.field final c:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Lsg/bigo/live/community/mediashare/puller/s0$b;",
            ">;"
        }
    .end annotation
.end field

.field protected d:Z

.field private f:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lsg/bigo/live/community/mediashare/puller/s0$u<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field private u:Z

.field private v:Z

.field protected final w:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "TT;>;"
        }
    .end annotation
.end field

.field protected x:I

.field protected y:I

.field protected z:Lvideo/like/a2r;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    sput-object v0, Lsg/bigo/live/community/mediashare/puller/s0;->g:Landroid/util/SparseArray;

    return-void
.end method

.method constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->y:I

    const/4 v0, 0x0

    iput v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->x:I

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    iput-boolean v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    iput-boolean v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->u:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->b:Z

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->c:Ljava/util/HashSet;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->f:Ljava/util/ArrayList;

    return-void
.end method

.method public static declared-synchronized a0(I)V
    .locals 2

    const-class v0, Lsg/bigo/live/community/mediashare/puller/s0;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lsg/bigo/live/community/mediashare/puller/s0;->g:Landroid/util/SparseArray;

    invoke-virtual {v1, p0}, Landroid/util/SparseArray;->remove(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p0

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0
.end method

.method public static declared-synchronized f(I)Lsg/bigo/live/community/mediashare/puller/s0;
    .locals 1

    const-class v0, Lsg/bigo/live/community/mediashare/puller/s0;

    monitor-enter v0

    :try_start_0
    invoke-static {p0}, Lsg/bigo/live/community/mediashare/puller/s0;->h(I)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p0

    :catchall_0
    move-exception p0

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0
.end method

.method public static declared-synchronized g(II)Lsg/bigo/live/community/mediashare/puller/s0;
    .locals 6

    const-string v0, "Unknown puller type: "

    const-class v1, Lsg/bigo/live/community/mediashare/puller/s0;

    monitor-enter v1

    :try_start_0
    sget-object v2, Lsg/bigo/live/community/mediashare/puller/s0;->g:Landroid/util/SparseArray;

    invoke-virtual {v2, p0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lsg/bigo/live/community/mediashare/puller/s0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v3, :cond_0

    monitor-exit v1

    return-object v3

    :cond_0
    const/16 v4, 0xb

    const/4 v5, 0x1

    if-eq p1, v4, :cond_6

    const/16 v4, 0x22

    if-eq p1, v4, :cond_5

    const/16 v4, 0x26

    if-eq p1, v4, :cond_4

    const/16 v4, 0x2a

    if-eq p1, v4, :cond_3

    const/16 v4, 0x1f

    if-eq p1, v4, :cond_2

    const/16 v4, 0x20

    if-eq p1, v4, :cond_1

    packed-switch p1, :pswitch_data_0

    packed-switch p1, :pswitch_data_1

    :try_start_1
    new-instance p0, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :catchall_0
    move-exception p0

    goto/16 :goto_1

    :pswitch_0
    new-instance v3, Lsg/bigo/live/community/mediashare/detail/recommend/RepostFeedPuller;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/detail/recommend/RepostFeedPuller;-><init>()V

    goto/16 :goto_0

    :pswitch_1
    new-instance v3, Lsg/bigo/live/user/profile/repost/RepostVideoPuller;

    invoke-direct {v3}, Lsg/bigo/live/user/profile/repost/RepostVideoPuller;-><init>()V

    goto/16 :goto_0

    :pswitch_2
    invoke-static {}, Lvideo/like/g4e;->y()Lvideo/like/ofb;

    move-result-object p1

    if-eqz p1, :cond_7

    invoke-interface {p1}, Lvideo/like/ofb;->z()Ljava/lang/Object;

    move-result-object p1

    move-object v3, p1

    check-cast v3, Lsg/bigo/live/community/mediashare/puller/s0;

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto/16 :goto_0

    :pswitch_3
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/PoiTopicPuller;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/PoiTopicPuller;-><init>()V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto/16 :goto_0

    :pswitch_4
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/CollectionVideoPuller;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/CollectionVideoPuller;-><init>()V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto/16 :goto_0

    :pswitch_5
    new-instance v3, Lsg/bigo/live/user/profile/favorite/video/FavouriteVideoPuller;

    invoke-direct {v3}, Lsg/bigo/live/user/profile/favorite/video/FavouriteVideoPuller;-><init>()V

    goto/16 :goto_0

    :pswitch_6
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/g0;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/g0;-><init>()V

    goto/16 :goto_0

    :pswitch_7
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/f;

    invoke-direct {v3, v5}, Lsg/bigo/live/community/mediashare/puller/f;-><init>(Z)V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto/16 :goto_0

    :pswitch_8
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/i;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/i;-><init>()V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto :goto_0

    :pswitch_9
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/i;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/i;-><init>()V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto :goto_0

    :pswitch_a
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/u;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/u;-><init>()V

    goto :goto_0

    :pswitch_b
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/b0;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/b0;-><init>()V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto :goto_0

    :pswitch_c
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/e0;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/e0;-><init>()V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto :goto_0

    :pswitch_d
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/i0;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/i0;-><init>()V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto :goto_0

    :pswitch_e
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/t;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/t;-><init>()V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto :goto_0

    :pswitch_f
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/a0;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/a0;-><init>()V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto :goto_0

    :cond_1
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/a1;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/a1;-><init>()V

    goto :goto_0

    :cond_2
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/x;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/x;-><init>()V

    goto :goto_0

    :cond_3
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/c0;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/c0;-><init>()V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto :goto_0

    :cond_4
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/HotSpotPolyPuller;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/HotSpotPolyPuller;-><init>()V

    goto :goto_0

    :cond_5
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/d0;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/d0;-><init>()V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto :goto_0

    :cond_6
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/m0;

    invoke-direct {v3, v5}, Lsg/bigo/live/community/mediashare/puller/m0;-><init>(Z)V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    :cond_7
    :goto_0
    invoke-virtual {v2, p0, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v1

    return-object v3

    :goto_1
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p0

    nop

    :pswitch_data_0
    .packed-switch 0x15
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x2d
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static declared-synchronized h(I)Lsg/bigo/live/community/mediashare/puller/s0;
    .locals 6

    const-string v0, "Unknown unique puller id: "

    const-class v1, Lsg/bigo/live/community/mediashare/puller/s0;

    monitor-enter v1

    if-ltz p0, :cond_c

    const/16 v2, 0x14

    if-ge p0, v2, :cond_c

    :try_start_0
    sget-object v2, Lsg/bigo/live/community/mediashare/puller/s0;->g:Landroid/util/SparseArray;

    invoke-virtual {v2, p0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lsg/bigo/live/community/mediashare/puller/s0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v3, :cond_0

    monitor-exit v1

    return-object v3

    :cond_0
    const/4 v3, 0x1

    if-eq p0, v3, :cond_b

    const/4 v4, 0x5

    if-ne p0, v4, :cond_1

    goto/16 :goto_0

    :cond_1
    const/4 v4, 0x2

    const/4 v5, 0x0

    if-ne p0, v4, :cond_2

    :try_start_1
    new-instance v0, Lsg/bigo/live/community/mediashare/puller/f;

    invoke-direct {v0, v5}, Lsg/bigo/live/community/mediashare/puller/f;-><init>(Z)V

    goto/16 :goto_1

    :catchall_0
    move-exception p0

    goto/16 :goto_2

    :cond_2
    const/4 v4, 0x3

    if-ne p0, v4, :cond_3

    new-instance v0, Lsg/bigo/live/community/mediashare/puller/NearByPuller;

    invoke-direct {v0, v5}, Lsg/bigo/live/community/mediashare/puller/NearByPuller;-><init>(I)V

    goto :goto_1

    :cond_3
    const/4 v4, 0x4

    if-ne p0, v4, :cond_4

    new-instance v0, Lsg/bigo/live/community/mediashare/puller/NearByPuller;

    invoke-direct {v0, v3}, Lsg/bigo/live/community/mediashare/puller/NearByPuller;-><init>(I)V

    goto :goto_1

    :cond_4
    const/4 v3, 0x7

    if-ne p0, v3, :cond_5

    new-instance v0, Lvideo/like/x0a;

    invoke-direct {v0, v5}, Lvideo/like/x0a;-><init>(Z)V

    goto :goto_1

    :cond_5
    const/16 v3, 0x8

    if-ne p0, v3, :cond_6

    new-instance v0, Lsg/bigo/live/community/mediashare/puller/h;

    invoke-direct {v0}, Lsg/bigo/live/community/mediashare/puller/h;-><init>()V

    goto :goto_1

    :cond_6
    const/16 v3, 0x9

    if-ne p0, v3, :cond_7

    new-instance v0, Lsg/bigo/live/community/mediashare/puller/v;

    invoke-direct {v0}, Lsg/bigo/live/community/mediashare/puller/v;-><init>()V

    goto :goto_1

    :cond_7
    const/16 v3, 0xa

    if-ne p0, v3, :cond_8

    new-instance v0, Lsg/bigo/live/community/mediashare/puller/y;

    invoke-direct {v0}, Lsg/bigo/live/community/mediashare/puller/y;-><init>()V

    goto :goto_1

    :cond_8
    const/16 v3, 0xb

    if-ne p0, v3, :cond_9

    new-instance v0, Lsg/bigo/live/community/mediashare/puller/m0;

    invoke-direct {v0, v5}, Lsg/bigo/live/community/mediashare/puller/m0;-><init>(Z)V

    goto :goto_1

    :cond_9
    const/16 v3, 0x2f

    if-ne p0, v3, :cond_a

    new-instance v0, Lsg/bigo/live/community/mediashare/puller/CollectionVideoPuller;

    invoke-direct {v0}, Lsg/bigo/live/community/mediashare/puller/CollectionVideoPuller;-><init>()V

    goto :goto_1

    :cond_a
    new-instance v2, Ljava/lang/IllegalStateException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v2, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_b
    :goto_0
    new-instance v0, Lsg/bigo/live/community/mediashare/puller/r;

    invoke-direct {v0}, Lsg/bigo/live/community/mediashare/puller/r;-><init>()V

    :goto_1
    invoke-virtual {v2, p0, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v1

    return-object v0

    :cond_c
    :try_start_2
    new-instance v0, Ljava/security/InvalidParameterException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "unknown unique type "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/security/InvalidParameterException;-><init>(Ljava/lang/String;)V

    throw v0

    :goto_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p0
.end method

.method public static l()Ljava/lang/String;
    .locals 5

    const-wide/16 v0, 0x0

    const/4 v2, 0x0

    :goto_0
    :try_start_0
    sget-object v3, Lsg/bigo/live/community/mediashare/puller/s0;->g:Landroid/util/SparseArray;

    invoke-virtual {v3}, Landroid/util/SparseArray;->size()I

    move-result v4

    if-ge v2, v4, :cond_0

    invoke-virtual {v3, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lsg/bigo/live/community/mediashare/puller/s0;

    iget-object v3, v3, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    int-to-long v3, v3

    add-long/2addr v0, v3

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :catch_0
    :cond_0
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public abstract A()V
.end method

.method public final B(Ljava/lang/Long;)V
    .locals 4

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->z:Lvideo/like/a2r;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lsg/bigo/live/community/mediashare/puller/s0;->z:Lvideo/like/a2r;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lvideo/like/a2r;->o(J)V

    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_0
    :goto_0
    return-void
.end method

.method public final C(Ljava/lang/Long;)V
    .locals 4

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->z:Lvideo/like/a2r;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lsg/bigo/live/community/mediashare/puller/s0;->z:Lvideo/like/a2r;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lvideo/like/a2r;->p(J)V

    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_0
    :goto_0
    return-void
.end method

.method public final D(ILjava/lang/Long;)V
    .locals 4

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->z:Lvideo/like/a2r;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lsg/bigo/live/community/mediashare/puller/s0;->z:Lvideo/like/a2r;

    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-virtual {v1, p1, v2, v3}, Lvideo/like/a2r;->q(IJ)V

    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_0
    :goto_0
    return-void
.end method

.method public E(J)V
    .locals 0

    return-void
.end method

.method public final F(Ljava/lang/Long;)V
    .locals 4

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->z:Lvideo/like/a2r;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lsg/bigo/live/community/mediashare/puller/s0;->z:Lvideo/like/a2r;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lvideo/like/a2r;->r(J)V

    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_0
    :goto_0
    return-void
.end method

.method public final G(Ljava/lang/Long;)V
    .locals 4

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->z:Lvideo/like/a2r;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lsg/bigo/live/community/mediashare/puller/s0;->z:Lvideo/like/a2r;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lvideo/like/a2r;->s(J)V

    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_0
    :goto_0
    return-void
.end method

.method public final H(Ljava/lang/Long;)V
    .locals 4

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->z:Lvideo/like/a2r;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lsg/bigo/live/community/mediashare/puller/s0;->z:Lvideo/like/a2r;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lvideo/like/a2r;->t(J)V

    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_0
    :goto_0
    return-void
.end method

.method public I(J)V
    .locals 0

    return-void
.end method

.method public J(J)V
    .locals 0

    return-void
.end method

.method public final K(Ljava/lang/Long;)V
    .locals 4

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->z:Lvideo/like/a2r;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lsg/bigo/live/community/mediashare/puller/s0;->z:Lvideo/like/a2r;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lvideo/like/a2r;->E(J)V

    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_0
    :goto_0
    return-void
.end method

.method public final L(Ljava/lang/Long;)V
    .locals 4

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->z:Lvideo/like/a2r;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lsg/bigo/live/community/mediashare/puller/s0;->z:Lvideo/like/a2r;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lvideo/like/a2r;->F(J)V

    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_0
    :goto_0
    return-void
.end method

.method public M(J)V
    .locals 0

    return-void
.end method

.method public final N(Ljava/lang/Long;)V
    .locals 4

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->z:Lvideo/like/a2r;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lsg/bigo/live/community/mediashare/puller/s0;->z:Lvideo/like/a2r;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lvideo/like/a2r;->G(J)V

    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_0
    :goto_0
    return-void
.end method

.method protected final O(Ljava/lang/Object;)V
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->f:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    new-instance v0, Lsg/bigo/live/community/mediashare/puller/s0$w;

    invoke-direct {v0, p1, v1}, Lsg/bigo/live/community/mediashare/puller/s0$w;-><init>(Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    invoke-static {v0}, Lvideo/like/qdp;->w(Ljava/lang/Runnable;)V

    return-void
.end method

.method protected final P(ILsg/bigo/live/community/mediashare/puller/s0$b;Z)V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->u:Z

    invoke-virtual {p0, p1, p3}, Lsg/bigo/live/community/mediashare/puller/s0;->R(IZ)V

    if-nez p2, :cond_0

    return-void

    :cond_0
    new-instance v0, Lsg/bigo/live/community/mediashare/puller/t0;

    invoke-direct {v0, p1, p2, p3}, Lsg/bigo/live/community/mediashare/puller/t0;-><init>(ILsg/bigo/live/community/mediashare/puller/s0$b;Z)V

    invoke-static {v0}, Lvideo/like/qdp;->w(Ljava/lang/Runnable;)V

    return-void
.end method

.method protected final Q(ILjava/lang/Object;)V
    .locals 2
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->f:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    new-instance v0, Lsg/bigo/live/community/mediashare/puller/y0;

    invoke-direct {v0, p1, p2, v1}, Lsg/bigo/live/community/mediashare/puller/y0;-><init>(ILjava/lang/Object;Ljava/util/ArrayList;)V

    invoke-static {v0}, Lvideo/like/qdp;->w(Ljava/lang/Runnable;)V

    return-void
.end method

.method protected final R(IZ)V
    .locals 1

    new-instance v0, Lsg/bigo/live/community/mediashare/puller/s0$x;

    invoke-direct {v0, p1, p0, p2}, Lsg/bigo/live/community/mediashare/puller/s0$x;-><init>(ILsg/bigo/live/community/mediashare/puller/s0;Z)V

    invoke-static {v0}, Lvideo/like/qdp;->w(Ljava/lang/Runnable;)V

    return-void
.end method

.method protected S(IZ)V
    .locals 1
    .annotation build Landroidx/annotation/CallSuper;
    .end annotation

    new-instance v0, Lsg/bigo/live/community/mediashare/puller/v0;

    invoke-direct {v0, p1, p0, p2}, Lsg/bigo/live/community/mediashare/puller/v0;-><init>(ILsg/bigo/live/community/mediashare/puller/s0;Z)V

    invoke-static {v0}, Lvideo/like/qdp;->w(Ljava/lang/Runnable;)V

    return-void
.end method

.method protected final T(Ljava/lang/Object;)V
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->f:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    new-instance v0, Lsg/bigo/live/community/mediashare/puller/s0$z;

    invoke-direct {v0, v1, p1}, Lsg/bigo/live/community/mediashare/puller/s0$z;-><init>(Ljava/util/ArrayList;Ljava/lang/Object;)V

    invoke-static {v0}, Lvideo/like/qdp;->w(Ljava/lang/Runnable;)V

    return-void
.end method

.method protected final U(ILsg/bigo/live/community/mediashare/puller/s0$b;Z)V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->u:Z

    invoke-virtual {p0, p1, p3}, Lsg/bigo/live/community/mediashare/puller/s0;->S(IZ)V

    if-nez p2, :cond_0

    return-void

    :cond_0
    new-instance v0, Lsg/bigo/live/community/mediashare/puller/u0;

    invoke-direct {v0, p1, p2, p3}, Lsg/bigo/live/community/mediashare/puller/u0;-><init>(ILsg/bigo/live/community/mediashare/puller/s0$b;Z)V

    invoke-static {v0}, Lvideo/like/qdp;->w(Ljava/lang/Runnable;)V

    return-void
.end method

.method protected final V(Lsg/bigo/live/community/mediashare/puller/s0$b;ZIZ)V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->u:Z

    new-instance v0, Lsg/bigo/live/community/mediashare/puller/w0;

    invoke-direct {v0, p0, p2, p3, p4}, Lsg/bigo/live/community/mediashare/puller/w0;-><init>(Lsg/bigo/live/community/mediashare/puller/s0;ZIZ)V

    invoke-static {v0}, Lvideo/like/qdp;->w(Ljava/lang/Runnable;)V

    if-nez p1, :cond_0

    return-void

    :cond_0
    new-instance v0, Lsg/bigo/live/community/mediashare/puller/s0$y;

    invoke-direct {v0, p1, p2, p3, p4}, Lsg/bigo/live/community/mediashare/puller/s0$y;-><init>(Lsg/bigo/live/community/mediashare/puller/s0$b;ZIZ)V

    invoke-static {v0}, Lvideo/like/qdp;->w(Ljava/lang/Runnable;)V

    return-void
.end method

.method protected final W(Ljava/util/List;ZZ)V
    .locals 8
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->f:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    :cond_0
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    new-instance v0, Lsg/bigo/live/community/mediashare/puller/x0;

    move-object v2, v0

    move-object v3, p0

    move v5, p2

    move-object v6, p1

    move v7, p3

    invoke-direct/range {v2 .. v7}, Lsg/bigo/live/community/mediashare/puller/x0;-><init>(Lsg/bigo/live/community/mediashare/puller/s0;Ljava/util/ArrayList;ZLjava/util/List;Z)V

    invoke-static {v0}, Lvideo/like/qdp;->w(Ljava/lang/Runnable;)V

    return-void
.end method

.method public X(ZLsg/bigo/live/community/mediashare/puller/s0$b;)V
    .locals 0
    .param p2    # Lsg/bigo/live/community/mediashare/puller/s0$b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    invoke-virtual {p0, p1, p2}, Lsg/bigo/live/community/mediashare/puller/s0;->Z(ZLsg/bigo/live/community/mediashare/puller/s0$b;)Z

    return-void
.end method

.method public Y(ZLjava/lang/Object;Lsg/bigo/live/community/mediashare/puller/s0$b;)Z
    .locals 2
    .param p3    # Lsg/bigo/live/community/mediashare/puller/s0$b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(ZTR;",
            "Lsg/bigo/live/community/mediashare/puller/s0$b;",
            ")Z"
        }
    .end annotation

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->u:Z

    if-eqz v0, :cond_1

    if-eqz p3, :cond_0

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/puller/s0;->c:Ljava/util/HashSet;

    monitor-enter p1

    :try_start_0
    iget-object p2, p0, Lsg/bigo/live/community/mediashare/puller/s0;->c:Ljava/util/HashSet;

    invoke-virtual {p2, p3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    monitor-exit p1

    goto :goto_0

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2

    :cond_0
    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_1
    const/4 v0, 0x1

    iput-boolean v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->u:Z

    new-instance v1, Lsg/bigo/live/community/mediashare/puller/q0;

    invoke-direct {v1, p0, p1, p2, p3}, Lsg/bigo/live/community/mediashare/puller/q0;-><init>(Lsg/bigo/live/community/mediashare/puller/s0;ZLjava/lang/Object;Lsg/bigo/live/community/mediashare/puller/s0$b;)V

    invoke-static {v1}, Lvideo/like/vbs;->d0(Ljava/lang/Runnable;)V

    return v0
.end method

.method public final Z(ZLsg/bigo/live/community/mediashare/puller/s0$b;)Z
    .locals 2
    .param p2    # Lsg/bigo/live/community/mediashare/puller/s0$b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->u:Z

    if-eqz v0, :cond_1

    if-eqz p2, :cond_0

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/puller/s0;->c:Ljava/util/HashSet;

    monitor-enter p1

    :try_start_0
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->c:Ljava/util/HashSet;

    invoke-virtual {v0, p2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    monitor-exit p1

    goto :goto_0

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2

    :cond_0
    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_1
    const/4 v0, 0x1

    iput-boolean v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->u:Z

    new-instance v1, Lsg/bigo/live/community/mediashare/puller/p0;

    invoke-direct {v1, p0, p1, p2}, Lsg/bigo/live/community/mediashare/puller/p0;-><init>(Lsg/bigo/live/community/mediashare/puller/s0;ZLsg/bigo/live/community/mediashare/puller/s0$b;)V

    invoke-static {v1}, Lvideo/like/vbs;->d0(Ljava/lang/Runnable;)V

    return v0
.end method

.method public final a()V
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->f:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->c:Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    return-void
.end method

.method public abstract b(J)V
.end method

.method public final b0(Lsg/bigo/live/community/mediashare/puller/s0$u;)V
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->f:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method protected abstract c(ZLjava/lang/Object;Lsg/bigo/live/community/mediashare/puller/s0$b;)V
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p3    # Lsg/bigo/live/community/mediashare/puller/s0$b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(ZTR;",
            "Lsg/bigo/live/community/mediashare/puller/s0$b;",
            ")V"
        }
    .end annotation
.end method

.method public final c0(Lsg/bigo/live/community/mediashare/detail/model/y;)V
    .locals 2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->c:Ljava/util/HashSet;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lsg/bigo/live/community/mediashare/puller/s0;->c:Ljava/util/HashSet;

    invoke-virtual {v1, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method protected abstract d(ZLsg/bigo/live/community/mediashare/puller/s0$b;)V
    .param p2    # Lsg/bigo/live/community/mediashare/puller/s0$b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public abstract d0(J)V
.end method

.method public final e()V
    .locals 0

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/puller/s0;->g0()V

    return-void
.end method

.method public e0(I)V
    .locals 0

    return-void
.end method

.method public f0(JLcom/yy/sdk/module/videocommunity/data/VideoSimpleItem;I)V
    .locals 0

    return-void
.end method

.method protected g0()V
    .locals 1
    .annotation build Landroidx/annotation/CallSuper;
    .end annotation

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    return-void
.end method

.method public abstract h0()V
.end method

.method public i()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x0

    return-object v0
.end method

.method public abstract i0(J)V
.end method

.method public final j()Ljava/util/ArrayList;
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    return-object v0
.end method

.method public abstract j0(IJ)V
.end method

.method public final k()I
    .locals 1

    iget v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->x:I

    return v0
.end method

.method public abstract k0(IJJJ)V
.end method

.method public final l0(Lvideo/like/a2r;)V
    .locals 0

    iput-object p1, p0, Lsg/bigo/live/community/mediashare/puller/s0;->z:Lvideo/like/a2r;

    return-void
.end method

.method public final m()I
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    return v0
.end method

.method public abstract m0(JJ)V
.end method

.method public n()Ljava/util/ArrayList;
    .locals 3

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    monitor-enter v0

    :try_start_0
    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public abstract n0(IJ)V
.end method

.method public abstract o(Lcom/yy/sdk/module/videocommunity/data/VideoSimpleItem;)V
.end method

.method public final o0()Z
    .locals 1

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->f:Ljava/util/ArrayList;

    invoke-static {v0}, Lvideo/like/u7e;->y(Ljava/util/Collection;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/puller/s0;->g0()V

    const/4 v0, 0x1

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x0

    return v0
.end method

.method public abstract p(Lcom/yy/sdk/module/videocommunity/data/VideoSimpleItem;)V
.end method

.method public final p0(ZLjava/util/List;ZZ)V
    .locals 5

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    monitor-enter v0

    const/4 v1, 0x0

    if-nez p1, :cond_0

    :try_start_0
    invoke-static {}, Lsg/bigo/live/community/mediashare/detail/flowtab/FeedbackRefreshManagerKt;->z()Lvideo/like/bp7;

    move-result-object v2

    invoke-virtual {v2}, Lvideo/like/bp7;->x()Z

    move-result v2

    if-eqz v2, :cond_2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_0
    :goto_0
    iget v2, p0, Lsg/bigo/live/community/mediashare/puller/s0;->y:I

    if-ltz v2, :cond_1

    iget-object v3, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ge v2, v3, :cond_1

    new-instance v2, Ljava/util/ArrayList;

    iget-object v3, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    iget v4, p0, Lsg/bigo/live/community/mediashare/puller/s0;->y:I

    add-int/lit8 v4, v4, 0x1

    invoke-virtual {v3, v1, v4}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iget-object v3, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    iget-object v3, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    goto :goto_1

    :cond_1
    iget-object v2, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    :cond_2
    :goto_1
    if-eqz p4, :cond_3

    iget-object p4, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    invoke-virtual {p4, v1, p2}, Ljava/util/ArrayList;->addAll(ILjava/util/Collection;)Z

    goto :goto_2

    :cond_3
    iget-object p4, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    invoke-virtual {p4, p2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget p4, p0, Lsg/bigo/live/community/mediashare/puller/s0;->y:I

    if-ltz p4, :cond_4

    iget-object p2, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    invoke-virtual {p0, p2, p1, p3}, Lsg/bigo/live/community/mediashare/puller/s0;->W(Ljava/util/List;ZZ)V

    goto :goto_3

    :cond_4
    invoke-virtual {p0, p2, p1, p3}, Lsg/bigo/live/community/mediashare/puller/s0;->W(Ljava/util/List;ZZ)V

    :goto_3
    const/4 p1, -0x1

    iput p1, p0, Lsg/bigo/live/community/mediashare/puller/s0;->y:I

    return-void

    :goto_4
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method protected final q(Ljava/util/ArrayList;)V
    .locals 3

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    const/4 v2, 0x0

    invoke-virtual {v1, v2, p1}, Ljava/util/ArrayList;->addAll(ILjava/util/Collection;)Z

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->f:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    new-instance v0, Lsg/bigo/live/community/mediashare/puller/r0;

    invoke-direct {v0, v1, p1}, Lsg/bigo/live/community/mediashare/puller/r0;-><init>(Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    invoke-static {v0}, Lvideo/like/qdp;->w(Ljava/lang/Runnable;)V

    :goto_0
    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final r()Z
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->w:Ljava/util/ArrayList;

    invoke-static {v0}, Lvideo/like/u7e;->y(Ljava/util/Collection;)Z

    move-result v0

    return v0
.end method

.method public final s()Z
    .locals 1

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->u:Z

    return v0
.end method

.method public abstract t()Z
.end method

.method public u()Z
    .locals 1

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->b:Z

    return v0
.end method

.method public abstract v(J)V
.end method

.method public final w(Lsg/bigo/live/community/mediashare/staggeredgridview/MediaShareFoundFragment;)V
    .locals 2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->c:Ljava/util/HashSet;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lsg/bigo/live/community/mediashare/puller/s0;->c:Ljava/util/HashSet;

    invoke-virtual {v1, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final x(Lsg/bigo/live/community/mediashare/puller/s0$u;)V
    .locals 2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/s0;->f:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    return-void
.end method

~~~

## smali_classes7/sg/bigo/live/community/mediashare/puller/g0.smali
~~~smali
.class public final Lsg/bigo/live/community/mediashare/puller/g0;
.super Lsg/bigo/live/community/mediashare/puller/j;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lsg/bigo/live/community/mediashare/puller/j<",
        "Lm/x/common/pdata/VideoPost;",
        ">;"
    }
.end annotation


# instance fields
.field private j:B

.field private k:I

.field private l:J

.field private m:Lsg/bigo/live/uid/Uid;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/puller/j;-><init>()V

    const/4 v0, 0x2

    iput-byte v0, p0, Lsg/bigo/live/community/mediashare/puller/g0;->j:B

    const/16 v0, 0x1e

    iput v0, p0, Lsg/bigo/live/community/mediashare/puller/g0;->k:I

    sget-object v0, Lsg/bigo/live/uid/Uid;->Companion:Lsg/bigo/live/uid/Uid$y;

    invoke-static {v0}, Lvideo/like/rt4;->z(Lsg/bigo/live/uid/Uid$y;)Lsg/bigo/live/uid/Uid;

    move-result-object v0

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/puller/g0;->m:Lsg/bigo/live/uid/Uid;

    return-void
.end method

.method public static final synthetic s0(Lsg/bigo/live/community/mediashare/puller/g0;J)V
    .locals 0

    iput-wide p1, p0, Lsg/bigo/live/community/mediashare/puller/g0;->l:J

    return-void
.end method


# virtual methods
.method public final A()V
    .locals 0

    return-void
.end method

.method protected final c(ZLjava/lang/Object;Lsg/bigo/live/community/mediashare/puller/s0$b;)V
    .locals 0
    .param p2    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p3    # Lsg/bigo/live/community/mediashare/puller/s0$b;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(ZTR;",
            "Lsg/bigo/live/community/mediashare/puller/s0$b;",
            ")V"
        }
    .end annotation

    return-void
.end method

.method protected final d(ZLsg/bigo/live/community/mediashare/puller/s0$b;)V
    .locals 12
    .param p2    # Lsg/bigo/live/community/mediashare/puller/s0$b;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    if-eqz p1, :cond_0

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lsg/bigo/live/community/mediashare/puller/g0;->l:J

    :cond_0
    :try_start_0
    sget-object v0, Lvideo/like/vy7;->z:Lvideo/like/vy7$z;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lvideo/like/vy7$z;->u()V

    iget-object v2, p0, Lsg/bigo/live/community/mediashare/puller/g0;->m:Lsg/bigo/live/uid/Uid;

    iget-byte v3, p0, Lsg/bigo/live/community/mediashare/puller/g0;->j:B

    iget v5, p0, Lsg/bigo/live/community/mediashare/puller/g0;->k:I

    iget-wide v6, p0, Lsg/bigo/live/community/mediashare/puller/g0;->l:J

    new-instance v11, Lsg/bigo/live/community/mediashare/puller/g0$z;

    invoke-direct {v11, p0, p1, p2}, Lsg/bigo/live/community/mediashare/puller/g0$z;-><init>(Lsg/bigo/live/community/mediashare/puller/g0;ZLsg/bigo/live/community/mediashare/puller/s0$b;)V

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v1, 0x0

    const/4 v10, 0x0

    const/4 v4, 0x0

    invoke-static/range {v1 .. v11}, Lsg/bigo/live/manager/video/x;->W(ZLsg/bigo/live/uid/Uid;BZIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvideo/like/b0d;)V
    :try_end_0
    .catch Lcom/yy/iheima/outlets/YYServiceUnboundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const/16 v0, 0x9

    invoke-virtual {p0, v0, p2, p1}, Lsg/bigo/live/community/mediashare/puller/s0;->P(ILsg/bigo/live/community/mediashare/puller/s0$b;Z)V

    :goto_0
    return-void
.end method

.method protected final g0()V
    .locals 2

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/puller/j;->g0()V

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lsg/bigo/live/community/mediashare/puller/g0;->l:J

    sget-object v0, Lsg/bigo/live/uid/Uid;->Companion:Lsg/bigo/live/uid/Uid$y;

    invoke-static {v0}, Lvideo/like/rt4;->z(Lsg/bigo/live/uid/Uid$y;)Lsg/bigo/live/uid/Uid;

    move-result-object v0

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/puller/g0;->m:Lsg/bigo/live/uid/Uid;

    return-void
.end method

.method public final h0()V
    .locals 0

    return-void
.end method

.method public final t0(Lsg/bigo/live/uid/Uid;)V
    .locals 2
    .param p1    # Lsg/bigo/live/uid/Uid;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    const-string v0, "uid"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/Object;

    if-eqz p1, :cond_0

    const-string v0, "checkNotNull(...)"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lsg/bigo/live/community/mediashare/puller/g0;->m:Lsg/bigo/live/uid/Uid;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v1, "uid can not be null"

    invoke-static {v1, v0}, Lcom/google/common/base/f;->x(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

~~~

## smali_classes7/sg/bigo/live/community/mediashare/puller/e0.smali
~~~smali
.class public final Lsg/bigo/live/community/mediashare/puller/e0;
.super Lsg/bigo/live/community/mediashare/puller/j;

# interfaces
.implements Lsg/bigo/live/community/mediashare/puller/l$z;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsg/bigo/live/community/mediashare/puller/e0$y;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lsg/bigo/live/community/mediashare/puller/j<",
        "Lm/x/common/pdata/VideoPost;",
        ">;",
        "Lsg/bigo/live/community/mediashare/puller/l$z<",
        "Lm/x/common/pdata/VideoPost;",
        ">;"
    }
.end annotation


# static fields
.field public static final synthetic n:I


# instance fields
.field private j:J

.field private k:Lsg/bigo/live/uid/Uid;
    .annotation build Landroidx/annotation/NonNull;
    .end annotation
.end field

.field private l:Lvideo/like/oeg;

.field private m:Lsg/bigo/live/community/mediashare/puller/l;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lsg/bigo/live/community/mediashare/puller/l<",
            "Lm/x/common/pdata/VideoPost;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/puller/j;-><init>()V

    invoke-static {}, Lsg/bigo/live/uid/Uid;->invalidUid()Lsg/bigo/live/uid/Uid;

    move-result-object v0

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/puller/e0;->k:Lsg/bigo/live/uid/Uid;

    return-void
.end method

.method static bridge synthetic s0(Lsg/bigo/live/community/mediashare/puller/e0;)Lsg/bigo/live/community/mediashare/puller/e0$y;
    .locals 0

    iget-object p0, p0, Lsg/bigo/live/community/mediashare/puller/e0;->l:Lvideo/like/oeg;

    return-object p0
.end method

.method static bridge synthetic t0(Lsg/bigo/live/community/mediashare/puller/e0;J)V
    .locals 0

    iput-wide p1, p0, Lsg/bigo/live/community/mediashare/puller/e0;->j:J

    return-void
.end method

.method static u0(Lsg/bigo/live/community/mediashare/puller/e0;Ljava/util/ArrayList;Ljava/util/HashMap;IZLsg/bigo/live/community/mediashare/puller/s0$b;)V
    .locals 6

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/e0;->m:Lsg/bigo/live/community/mediashare/puller/l;

    if-nez v0, :cond_0

    new-instance v0, Lsg/bigo/live/community/mediashare/puller/l;

    const/16 v1, 0xf

    invoke-direct {v0, p0, v1, p3}, Lsg/bigo/live/community/mediashare/puller/l;-><init>(Lsg/bigo/live/community/mediashare/puller/l$z;II)V

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/puller/e0;->m:Lsg/bigo/live/community/mediashare/puller/l;

    :cond_0
    new-instance p3, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p3, p4}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/e0;->m:Lsg/bigo/live/community/mediashare/puller/l;

    new-instance v5, Lsg/bigo/live/community/mediashare/puller/f0;

    invoke-direct {v5, p0, p3, p5}, Lsg/bigo/live/community/mediashare/puller/f0;-><init>(Lsg/bigo/live/community/mediashare/puller/e0;Ljava/util/concurrent/atomic/AtomicBoolean;Lsg/bigo/live/community/mediashare/puller/s0$b;)V

    move-object v1, p1

    move-object v2, p2

    move v3, p4

    move-object v4, p5

    invoke-virtual/range {v0 .. v5}, Lsg/bigo/live/community/mediashare/puller/l;->v(Ljava/util/ArrayList;Ljava/util/HashMap;ZLsg/bigo/live/community/mediashare/puller/s0$b;Lsg/bigo/live/community/mediashare/puller/l$y;)V

    return-void
.end method


# virtual methods
.method public final A()V
    .locals 0

    return-void
.end method

.method protected final c(ZLjava/lang/Object;Lsg/bigo/live/community/mediashare/puller/s0$b;)V
    .locals 0
    .param p3    # Lsg/bigo/live/community/mediashare/puller/s0$b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(ZTR;",
            "Lsg/bigo/live/community/mediashare/puller/s0$b;",
            ")V"
        }
    .end annotation

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Not implemented!"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method protected final d(ZLsg/bigo/live/community/mediashare/puller/s0$b;)V
    .locals 7
    .param p2    # Lsg/bigo/live/community/mediashare/puller/s0$b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    if-eqz p1, :cond_0

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lsg/bigo/live/community/mediashare/puller/e0;->j:J

    :cond_0
    sget-object v0, Lvideo/like/vy7;->z:Lvideo/like/vy7$z;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lvideo/like/vy7$z;->u()V

    iget-wide v4, p0, Lsg/bigo/live/community/mediashare/puller/e0;->j:J

    new-instance v6, Lsg/bigo/live/community/mediashare/puller/e0$z;

    invoke-direct {v6, p0, p1, p2}, Lsg/bigo/live/community/mediashare/puller/e0$z;-><init>(Lsg/bigo/live/community/mediashare/puller/e0;ZLsg/bigo/live/community/mediashare/puller/s0$b;)V

    move-object v1, p0

    move v2, p1

    move-object v3, p2

    invoke-virtual/range {v1 .. v6}, Lsg/bigo/live/community/mediashare/puller/e0;->v0(ZLsg/bigo/live/community/mediashare/puller/s0$b;JLvideo/like/b0d;)V

    return-void
.end method

.method protected final g0()V
    .locals 2

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/puller/j;->g0()V

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lsg/bigo/live/community/mediashare/puller/e0;->j:J

    invoke-static {}, Lsg/bigo/live/uid/Uid;->invalidUid()Lsg/bigo/live/uid/Uid;

    move-result-object v0

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/puller/e0;->k:Lsg/bigo/live/uid/Uid;

    return-void
.end method

.method public final h0()V
    .locals 0

    return-void
.end method

.method public final v0(ZLsg/bigo/live/community/mediashare/puller/s0$b;JLvideo/like/b0d;)V
    .locals 12
    .param p2    # Lsg/bigo/live/community/mediashare/puller/s0$b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p5    # Lvideo/like/b0d;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    move-object v0, p0

    :try_start_0
    iget-object v2, v0, Lsg/bigo/live/community/mediashare/puller/e0;->k:Lsg/bigo/live/uid/Uid;

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v3, 0x1

    const/16 v5, 0x1e

    const/4 v1, 0x0

    const/4 v10, 0x0

    const/4 v4, 0x0

    move-wide v6, p3

    move-object/from16 v11, p5

    invoke-static/range {v1 .. v11}, Lsg/bigo/live/manager/video/x;->W(ZLsg/bigo/live/uid/Uid;BZIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvideo/like/b0d;)V
    :try_end_0
    .catch Lcom/yy/iheima/outlets/YYServiceUnboundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const/16 v1, 0x9

    move v2, p1

    move-object v3, p2

    invoke-virtual {p0, v1, p2, p1}, Lsg/bigo/live/community/mediashare/puller/s0;->P(ILsg/bigo/live/community/mediashare/puller/s0$b;Z)V

    :goto_0
    return-void
.end method

.method public final w0(Lvideo/like/oeg;)V
    .locals 0

    iput-object p1, p0, Lsg/bigo/live/community/mediashare/puller/e0;->l:Lvideo/like/oeg;

    return-void
.end method

.method public final x0(Lsg/bigo/live/uid/Uid;)V
    .locals 1
    .param p1    # Lsg/bigo/live/uid/Uid;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    const-string v0, "uid can not be null"

    invoke-static {p1, v0}, Lvideo/like/gh6;->f(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lsg/bigo/live/community/mediashare/puller/e0;->k:Lsg/bigo/live/uid/Uid;

    return-void
.end method

~~~

## smali_classes7/sg/bigo/live/community/mediashare/puller/i0.smali
~~~smali
.class public final Lsg/bigo/live/community/mediashare/puller/i0;
.super Lsg/bigo/live/community/mediashare/puller/j;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lsg/bigo/live/community/mediashare/puller/j<",
        "Lm/x/common/pdata/VideoPost;",
        ">;"
    }
.end annotation


# static fields
.field public static final synthetic A:I


# instance fields
.field private j:J

.field private k:J

.field private l:Z

.field private m:Lsg/bigo/live/uid/Uid;
    .annotation build Landroidx/annotation/NonNull;
    .end annotation
.end field

.field private n:I

.field private final o:Ljava/util/ArrayList;

.field private p:Z

.field private q:Ljava/lang/String;

.field private r:Ljava/lang/String;

.field private s:Ljava/lang/String;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field private t:Lm/x/common/pdata/VideoPost;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/puller/j;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lsg/bigo/live/community/mediashare/puller/i0;->l:Z

    invoke-static {}, Lsg/bigo/live/uid/Uid;->invalidUid()Lsg/bigo/live/uid/Uid;

    move-result-object v1

    iput-object v1, p0, Lsg/bigo/live/community/mediashare/puller/i0;->m:Lsg/bigo/live/uid/Uid;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lsg/bigo/live/community/mediashare/puller/i0;->o:Ljava/util/ArrayList;

    iput-boolean v0, p0, Lsg/bigo/live/community/mediashare/puller/i0;->p:Z

    return-void
.end method

.method static bridge synthetic A0(Lsg/bigo/live/community/mediashare/puller/i0;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lsg/bigo/live/community/mediashare/puller/i0;->q:Ljava/lang/String;

    return-void
.end method

.method static bridge synthetic B0(Lsg/bigo/live/community/mediashare/puller/i0;J)V
    .locals 0

    iput-wide p1, p0, Lsg/bigo/live/community/mediashare/puller/i0;->k:J

    return-void
.end method

.method static bridge synthetic C0(Lsg/bigo/live/community/mediashare/puller/i0;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lsg/bigo/live/community/mediashare/puller/i0;->r:Ljava/lang/String;

    return-void
.end method

.method static bridge synthetic D0(Lsg/bigo/live/community/mediashare/puller/i0;I)V
    .locals 0

    iput p1, p0, Lsg/bigo/live/community/mediashare/puller/i0;->n:I

    return-void
.end method

.method static E0(Lsg/bigo/live/community/mediashare/puller/i0;Ljava/util/ArrayList;)V
    .locals 7

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lm/x/common/pdata/VideoPost;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/puller/i0;->o:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lm/x/common/pdata/VideoPost;

    iget-wide v2, v2, Lm/x/common/pdata/VideoPost;->z:J

    iget-wide v4, v0, Lm/x/common/pdata/VideoPost;->z:J

    cmp-long v6, v2, v4

    if-nez v6, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    :cond_2
    return-void
.end method

.method static bridge synthetic s0(Lsg/bigo/live/community/mediashare/puller/i0;)Z
    .locals 0

    iget-boolean p0, p0, Lsg/bigo/live/community/mediashare/puller/i0;->p:Z

    return p0
.end method

.method static bridge synthetic t0(Lsg/bigo/live/community/mediashare/puller/i0;)Lm/x/common/pdata/VideoPost;
    .locals 0

    iget-object p0, p0, Lsg/bigo/live/community/mediashare/puller/i0;->t:Lm/x/common/pdata/VideoPost;

    return-object p0
.end method

.method static bridge synthetic u0(Lsg/bigo/live/community/mediashare/puller/i0;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lsg/bigo/live/community/mediashare/puller/i0;->s:Ljava/lang/String;

    return-object p0
.end method

.method static bridge synthetic v0(Lsg/bigo/live/community/mediashare/puller/i0;)I
    .locals 0

    iget p0, p0, Lsg/bigo/live/community/mediashare/puller/i0;->n:I

    return p0
.end method

.method static bridge synthetic w0(Lsg/bigo/live/community/mediashare/puller/i0;)Ljava/util/ArrayList;
    .locals 0

    iget-object p0, p0, Lsg/bigo/live/community/mediashare/puller/i0;->o:Ljava/util/ArrayList;

    return-object p0
.end method

.method static bridge synthetic x0(Lsg/bigo/live/community/mediashare/puller/i0;)Lsg/bigo/live/uid/Uid;
    .locals 0

    iget-object p0, p0, Lsg/bigo/live/community/mediashare/puller/i0;->m:Lsg/bigo/live/uid/Uid;

    return-object p0
.end method

.method static bridge synthetic y0(Lsg/bigo/live/community/mediashare/puller/i0;)V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lsg/bigo/live/community/mediashare/puller/i0;->p:Z

    return-void
.end method

.method static bridge synthetic z0(Lsg/bigo/live/community/mediashare/puller/i0;J)V
    .locals 0

    iput-wide p1, p0, Lsg/bigo/live/community/mediashare/puller/i0;->j:J

    return-void
.end method


# virtual methods
.method public final A()V
    .locals 0

    return-void
.end method

.method public final F0()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/i0;->s:Ljava/lang/String;

    return-object v0
.end method

.method public final G0()I
    .locals 1

    iget v0, p0, Lsg/bigo/live/community/mediashare/puller/i0;->n:I

    return v0
.end method

.method public final H0(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lvideo/like/gpn;",
            ">;)V"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lvideo/like/gpn;

    new-instance v2, Lcom/yy/sdk/module/videocommunity/data/VideoSimpleItem;

    invoke-direct {v2}, Lcom/yy/sdk/module/videocommunity/data/VideoSimpleItem;-><init>()V

    const/4 v3, 0x0

    invoke-virtual {v2, v1, v3}, Lcom/yy/sdk/module/videocommunity/data/VideoSimpleItem;->readFromProto(Lvideo/like/fpn;Z)V

    invoke-virtual {v2}, Lcom/yy/sdk/module/videocommunity/data/VideoSimpleItem;->toVideoPost()Lm/x/common/pdata/VideoPost;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    const/4 p1, 0x1

    invoke-virtual {p0, v0, p1}, Lsg/bigo/live/community/mediashare/puller/j;->q0(Ljava/util/List;Z)V

    invoke-virtual {p0, v0}, Lsg/bigo/live/community/mediashare/puller/s0;->q(Ljava/util/ArrayList;)V

    return-void
.end method

.method public final I0()Z
    .locals 1

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/puller/i0;->p:Z

    return v0
.end method

.method public final J0()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lsg/bigo/live/community/mediashare/puller/i0;->l:Z

    return-void
.end method

.method public final K0(Lm/x/common/pdata/VideoPost;Ljava/lang/String;)V
    .locals 1
    .param p1    # Lm/x/common/pdata/VideoPost;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    iput-object p2, p0, Lsg/bigo/live/community/mediashare/puller/i0;->s:Ljava/lang/String;

    iput-object p1, p0, Lsg/bigo/live/community/mediashare/puller/i0;->t:Lm/x/common/pdata/VideoPost;

    if-eqz p1, :cond_1

    const-string v0, "1"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    iget-wide p1, p1, Lm/x/common/pdata/VideoPost;->z:J

    iput-wide p1, p0, Lsg/bigo/live/community/mediashare/puller/i0;->k:J

    goto :goto_0

    :cond_0
    iget-wide p1, p1, Lm/x/common/pdata/VideoPost;->z:J

    iput-wide p1, p0, Lsg/bigo/live/community/mediashare/puller/i0;->j:J

    :cond_1
    :goto_0
    return-void
.end method

.method public final L0(Lsg/bigo/live/uid/Uid;)V
    .locals 1
    .param p1    # Lsg/bigo/live/uid/Uid;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    const-string v0, "uid == null"

    invoke-static {p1, v0}, Lvideo/like/gh6;->f(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lsg/bigo/live/community/mediashare/puller/i0;->m:Lsg/bigo/live/uid/Uid;

    return-void
.end method

.method protected final c(ZLjava/lang/Object;Lsg/bigo/live/community/mediashare/puller/s0$b;)V
    .locals 0
    .param p3    # Lsg/bigo/live/community/mediashare/puller/s0$b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(ZTR;",
            "Lsg/bigo/live/community/mediashare/puller/s0$b;",
            ")V"
        }
    .end annotation

    invoke-virtual {p0, p1, p3}, Lsg/bigo/live/community/mediashare/puller/i0;->d(ZLsg/bigo/live/community/mediashare/puller/s0$b;)V

    return-void
.end method

.method protected final d(ZLsg/bigo/live/community/mediashare/puller/s0$b;)V
    .locals 21
    .param p2    # Lsg/bigo/live/community/mediashare/puller/s0$b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    move-object/from16 v8, p0

    move/from16 v9, p1

    const/4 v0, 0x0

    const/4 v1, 0x0

    if-eqz v9, :cond_1

    iget-object v2, v8, Lsg/bigo/live/community/mediashare/puller/i0;->s:Ljava/lang/String;

    if-nez v2, :cond_0

    const-wide/16 v2, 0x0

    iput-wide v2, v8, Lsg/bigo/live/community/mediashare/puller/i0;->j:J

    iput-wide v2, v8, Lsg/bigo/live/community/mediashare/puller/i0;->k:J

    iget-object v2, v8, Lsg/bigo/live/community/mediashare/puller/i0;->o:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    iput-boolean v1, v8, Lsg/bigo/live/community/mediashare/puller/i0;->p:Z

    :cond_0
    iput v1, v8, Lsg/bigo/live/community/mediashare/puller/i0;->n:I

    iput-object v0, v8, Lsg/bigo/live/community/mediashare/puller/i0;->q:Ljava/lang/String;

    iput-object v0, v8, Lsg/bigo/live/community/mediashare/puller/i0;->r:Ljava/lang/String;

    :cond_1
    :try_start_0
    iget-object v2, v8, Lsg/bigo/live/community/mediashare/puller/i0;->m:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v2}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result v5

    sget-object v2, Lsg/bigo/live/config/ABSettingsDelegate;->INSTANCE:Lsg/bigo/live/config/ABSettingsDelegate;

    invoke-virtual {v2}, Lsg/bigo/live/config/ABSettingsDelegate;->getProfileRecommendStrategy()Ljava/lang/String;

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const-string v3, "1"

    if-nez v5, :cond_2

    if-eqz v2, :cond_2

    :try_start_1
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const-string v0, "ab_a"

    :cond_2
    move-object/from16 v17, v0

    sget-object v0, Lvideo/like/vy7;->z:Lvideo/like/vy7$z;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lvideo/like/vy7$z;->u()V

    iget-object v0, v8, Lsg/bigo/live/community/mediashare/puller/i0;->s:Ljava/lang/String;

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    iget-wide v3, v8, Lsg/bigo/live/community/mediashare/puller/i0;->k:J

    :goto_0
    move-wide v15, v3

    goto :goto_1

    :cond_3
    iget-wide v3, v8, Lsg/bigo/live/community/mediashare/puller/i0;->j:J

    goto :goto_0

    :goto_1
    if-eqz v2, :cond_4

    iget-object v0, v8, Lsg/bigo/live/community/mediashare/puller/i0;->r:Ljava/lang/String;

    :goto_2
    move-object/from16 v18, v0

    goto :goto_3

    :cond_4
    iget-object v0, v8, Lsg/bigo/live/community/mediashare/puller/i0;->q:Ljava/lang/String;

    goto :goto_2

    :goto_3
    if-eqz v2, :cond_5

    const/16 v0, 0xc

    const/16 v14, 0xc

    goto :goto_4

    :cond_5
    const/16 v0, 0x1e

    const/16 v14, 0x1e

    :goto_4
    if-eqz v9, :cond_6

    invoke-static {}, Lsg/bigo/live/config/ABSettingsConsumer;->L2()Z

    move-result v0

    if-eqz v0, :cond_6

    const/4 v1, 0x1

    const/4 v10, 0x1

    goto :goto_5

    :cond_6
    const/4 v10, 0x0

    :goto_5
    iget-object v11, v8, Lsg/bigo/live/community/mediashare/puller/i0;->m:Lsg/bigo/live/uid/Uid;

    iget-boolean v13, v8, Lsg/bigo/live/community/mediashare/puller/i0;->l:Z

    iget-object v12, v8, Lsg/bigo/live/community/mediashare/puller/i0;->s:Ljava/lang/String;

    new-instance v20, Lsg/bigo/live/community/mediashare/puller/i0$z;

    move-object/from16 v0, v20

    move-object/from16 v1, p0

    move/from16 v3, p1

    move-object/from16 v4, p2

    move-wide v6, v15

    invoke-direct/range {v0 .. v7}, Lsg/bigo/live/community/mediashare/puller/i0$z;-><init>(Lsg/bigo/live/community/mediashare/puller/i0;ZZLsg/bigo/live/community/mediashare/puller/s0$b;ZJ)V

    const/4 v0, 0x0

    move-object v1, v12

    move v12, v0

    move-object/from16 v19, v1

    invoke-static/range {v10 .. v20}, Lsg/bigo/live/manager/video/x;->W(ZLsg/bigo/live/uid/Uid;BZIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvideo/like/b0d;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_6

    :catch_0
    const/16 v0, 0x9

    move-object/from16 v1, p2

    invoke-virtual {v8, v0, v1, v9}, Lsg/bigo/live/community/mediashare/puller/s0;->P(ILsg/bigo/live/community/mediashare/puller/s0$b;Z)V

    :goto_6
    return-void
.end method

.method protected final g0()V
    .locals 2

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/puller/j;->g0()V

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lsg/bigo/live/community/mediashare/puller/i0;->j:J

    invoke-static {}, Lsg/bigo/live/uid/Uid;->invalidUid()Lsg/bigo/live/uid/Uid;

    move-result-object v0

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/puller/i0;->m:Lsg/bigo/live/uid/Uid;

    return-void
.end method

.method public final h0()V
    .locals 0

    return-void
.end method

~~~

## Call-site references to puller factory and concrete pullers

### smali_classes7/sg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment.smali
~~~smali
...
.end method

.method protected initPuller()Lsg/bigo/live/community/mediashare/puller/j;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lsg/bigo/live/community/mediashare/puller/j<",
            "Lm/x/common/pdata/VideoPost;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUserVideoDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    const/16 v1, 0x18

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.PostPuller<*>"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/j;

    move-object v1, v0

    check-cast v1, Lsg/bigo/live/community/mediashare/puller/e0;

    iget-object v2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v1, v2}, Lsg/bigo/live/community/mediashare/puller/e0;->x0(Lsg/bigo/live/uid/Uid;)V

    new-instance v2, Lvideo/like/oeg;

    const/4 v3, 0x3

    invoke-direct {v2, p0, v3}, Lvideo/like/oeg;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v1, v2}, Lsg/bigo/live/community/mediashare/puller/e0;->w0(Lvideo/like/oeg;)V

    return-object v0
.end method

.method public onBusEvent(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 6
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    invoke-super {p0, p1, p2}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onBusEvent(Ljava/lang/String;Landroid/os/Bundle;)V

    const-string v0, "action_relationship_changed"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    if-eqz p2, :cond_3

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {p1}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    iget-boolean p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;->mHasLikeVideo:Z
...

    goto :goto_2

    :cond_8
    const-string p2, "video.like.action.NOTIFY_PAID_VIDEO_PAID"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_9

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->refreshWhenResume()V

    :cond_9
    :goto_2
    return-void
.end method

.method public onDestroy()V
    .locals 2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    instance-of v1, v0, Lsg/bigo/live/community/mediashare/puller/e0;

    if-eqz v1, :cond_0

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.UserLikePuller"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/e0;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lsg/bigo/live/community/mediashare/puller/e0;->w0(Lvideo/like/oeg;)V

    :cond_0
    invoke-static {}, Lsg/bigo/core/eventbus/z;->y()Lsg/bigo/core/eventbus/y;

    move-result-object v0

    check-cast v0, Lsg/bigo/core/eventbus/LocalBus;

    invoke-virtual {v0, p0}, Lsg/bigo/core/eventbus/LocalBus;->u(Lsg/bigo/core/eventbus/y$z;)V

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onDestroy()V

    return-void
.end method

.method protected onVideoItemsChangedCallBack(ZI)V
    .locals 2

    iget-object p2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/puller/s0;->n()Ljava/util/ArrayList;

    move-result-object v0

    const-string v1, "getVideoItems(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2, v0, p1}, Lvideo/like/ueb;->R(Ljava/util/Collection;Z)V

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;->updateEmptyViewState()V

    return-void
.end method

.method public bridge synthetic onVideoPullSuccess(ZIZ)V
    .locals 0
~~~

### smali_classes7/sg/bigo/live/community/mediashare/puller/s0.smali
~~~smali
...

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/PoiTopicPuller;-><init>()V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto/16 :goto_0

    :pswitch_4
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/CollectionVideoPuller;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/CollectionVideoPuller;-><init>()V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto/16 :goto_0

    :pswitch_5
    new-instance v3, Lsg/bigo/live/user/profile/favorite/video/FavouriteVideoPuller;

    invoke-direct {v3}, Lsg/bigo/live/user/profile/favorite/video/FavouriteVideoPuller;-><init>()V

    goto/16 :goto_0

    :pswitch_6
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/g0;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/g0;-><init>()V

    goto/16 :goto_0

    :pswitch_7
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/f;

    invoke-direct {v3, v5}, Lsg/bigo/live/community/mediashare/puller/f;-><init>(Z)V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto/16 :goto_0

    :pswitch_8
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/i;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/i;-><init>()V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto :goto_0

    :pswitch_9
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/i;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/i;-><init>()V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto :goto_0

    :pswitch_a
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/u;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/u;-><init>()V

    goto :goto_0

    :pswitch_b
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/b0;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/b0;-><init>()V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto :goto_0

    :pswitch_c
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/e0;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/e0;-><init>()V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto :goto_0

    :pswitch_d
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/i0;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/i0;-><init>()V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto :goto_0

    :pswitch_e
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/t;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/t;-><init>()V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto :goto_0

    :pswitch_f
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/a0;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/a0;-><init>()V

    iput-boolean v5, v3, Lsg/bigo/live/community/mediashare/puller/s0;->v:Z

    goto :goto_0

    :cond_1
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/a1;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/a1;-><init>()V

    goto :goto_0

    :cond_2
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/x;

    invoke-direct {v3}, Lsg/bigo/live/community/mediashare/puller/x;-><init>()V

    goto :goto_0

    :cond_3
    new-instance v3, Lsg/bigo/live/community/mediashare/puller/c0;
~~~

## All direct UserVideosListFragment subclasses

### smali_classes6/sg/bigo/live/user/profile/repost/ProfileRepostsTabFragment.smali
~~~smali
.class public final Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment;
.super Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment$z;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nProfileRepostsTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileRepostsTabFragment.kt\nsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composable.kt\nsg/bigo/live/util/ComposableKt\n+ 4 ViewExt.kt\nsg/bigo/live/model/component/ViewExtKt\n+ 5 DisplayUtils.kt\nsg/bigo/kt/common/DisplayUtilsKt\n+ 6 ViewUtils.kt\nsg/bigo/kt/common/ViewUtilsKt\n*L\n1#1,192:1\n1#2:193\n189#3,2:194\n110#4,2:196\n99#4:198\n112#4:199\n58#5:200\n58#5:201\n58#5:202\n58#5:203\n58#5:204\n31#6,7:205\n*S KotlinDebug\n*F\n+ 1 ProfileRepostsTabFragment.kt\nsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment\n*L\n99#1:194,2\n102#1:196,2\n102#1:198\n102#1:199\n111#1:200\n112#1:201\n113#1:202\n114#1:203\n116#1:204\n121#1:205,7\n*E\n"
    }
.end annotation


# static fields
.field public static final Companion:Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment$z;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private static final KEY_IS_IN_MAIN:Ljava/lang/String; = "is_in_main"
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field private entranceTextView:Landroid/widget/TextView;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final privacySettingEntranceId:I

.field private profileViewModel:Lvideo/like/ozk;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment$z;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment$z;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment;->Companion:Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment$z;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;-><init>()V

    const v0, 0x7f0a1519

    iput v0, p0, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment;->privacySettingEntranceId:I

    return-void
.end method

.method public static final synthetic access$updateEntranceText(Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment;I)V
    .locals 0

    invoke-direct {p0, p1}, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment;->updateEntranceText(I)V

    return-void
.end method

.method private final checkAndShowPrivacySettingEntrance()V
    .locals 9

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-static {}, Lsg/bigo/live/pref/z;->A()Lvideo/like/ekq;

    move-result-object v0

    iget-object v0, v0, Lvideo/like/ekq;->a7:Lvideo/like/enk;

    invoke-virtual {v0}, Lvideo/like/enk;->v()Z

    move-result v0

    if-nez v0, :cond_5

    new-instance v0, Landroid/widget/TextView;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iget v1, p0, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment;->privacySettingEntranceId:I

    invoke-virtual {v0, v1}, Landroid/view/View;->setId(I)V

    const v1, 0x7f0603eb

    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    const/high16 v1, 0x41400000    # 12.0f

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextSize(F)V

    iget-object v1, p0, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment;->profileViewModel:Lvideo/like/ozk;

    const/4 v7, 0x1

    if-eqz v1, :cond_0

    invoke-interface {v1}, Lvideo/like/ozk;->Uj()Landroidx/lifecycle/LiveData;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroidx/lifecycle/LiveData;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    if-nez v1, :cond_1

    :cond_0
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    :cond_1
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    invoke-direct {p0, v1}, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment;->getEntranceText(I)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    new-instance v8, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment$y;

    const-wide/16 v3, 0xc8

    move-object v1, v8

    move-object v2, v0

    move-object v5, p0

    move-object v6, v0

    invoke-direct/range {v1 .. v6}, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment$y;-><init>(Landroid/view/View;JLsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment;Landroid/widget/TextView;)V

    invoke-virtual {v0, v8}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setGravity(I)V

    const/16 v1, 0xc

    int-to-float v1, v1

    invoke-static {v1}, Lvideo/like/zl5;->x(F)I

    move-result v1

    invoke-static {v1, v0}, Lvideo/like/omr;->e(ILandroid/view/View;)V

    const/16 v1, 0x10

    int-to-float v1, v1

    invoke-static {v1}, Lvideo/like/zl5;->x(F)I

    move-result v2

    invoke-static {v2, v0}, Lvideo/like/omr;->d(ILandroid/view/View;)V

    invoke-static {v1}, Lvideo/like/zl5;->x(F)I

    move-result v1

    invoke-static {v1, v0}, Lvideo/like/omr;->c(ILandroid/view/View;)V

    const/4 v1, 0x4

    int-to-float v1, v1

    invoke-static {v1}, Lvideo/like/zl5;->x(F)I

    move-result v1

    invoke-static {v1, v0}, Lvideo/like/omr;->b(ILandroid/view/View;)V

    iput-object v0, p0, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment;->entranceTextView:Landroid/widget/TextView;

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mContainer:Landroidx/constraintlayout/widget/ConstraintLayout;

    if-eqz v1, :cond_2

    new-instance v2, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    const/4 v3, 0x0

    int-to-float v4, v3

    invoke-static {v4}, Lvideo/like/zl5;->x(F)I

    move-result v4

    const/4 v5, -0x2

    invoke-direct {v2, v4, v5}, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;-><init>(II)V

    iput v3, v2, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->k:I

    iput v3, v2, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->m:I

    iput v3, v2, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->b:I

    sget-object v4, Lkotlin/Unit;->z:Lkotlin/Unit;

    invoke-virtual {v1, v0, v3, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    :cond_2
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    move-object v2, v1

    check-cast v2, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    const/4 v3, -0x1

    iput v3, v2, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->b:I

    iget v3, p0, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment;->privacySettingEntranceId:I

    iput v3, v2, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->c:I

    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_4
    :goto_0
    sget-object v0, Lvideo/like/wvk;->z:Lvideo/like/wvk$z;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v0, 0x176

    invoke-static {v0}, Lvideo/like/wvk$z;->z(I)Lvideo/like/wvk;

    move-result-object v0

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v7, v1, v2}, Lvideo/like/wvk;->z(ZLandroid/content/Context;Lvideo/like/peb;)V

    invoke-virtual {v0}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->report()V

    :cond_5
    return-void
.end method

.method private final getEntranceText(I)Ljava/lang/CharSequence;
    .locals 5

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eq p1, v1, :cond_2

    const/4 v2, 0x2

    if-eq p1, v2, :cond_1

    const/4 v2, 0x3

    if-eq p1, v2, :cond_0

    const p1, 0x7f121710

    new-array v2, v0, [Ljava/lang/Object;

    invoke-static {p1, v2}, Lvideo/like/oqh;->a(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    const p1, 0x7f121713

    new-array v2, v0, [Ljava/lang/Object;

    invoke-static {p1, v2}, Lvideo/like/oqh;->a(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_1
    const p1, 0x7f121712

    new-array v2, v0, [Ljava/lang/Object;

    invoke-static {p1, v2}, Lvideo/like/oqh;->a(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_2
    const p1, 0x7f121711

    new-array v2, v0, [Ljava/lang/Object;

    invoke-static {p1, v2}, Lvideo/like/oqh;->a(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    :goto_0
    const v2, 0x7f121714

    new-array v3, v1, [Ljava/lang/Object;

    aput-object p1, v3, v0

    invoke-static {v2, v3}, Lvideo/like/oqh;->a(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v2, " "

    invoke-static {p1, v2}, Lvideo/like/j90;->z(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const v2, 0x7f121715

    new-array v3, v0, [Ljava/lang/Object;

    invoke-static {v2, v3}, Lvideo/like/oqh;->a(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "getString(...)"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "originalText"

    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "colorText"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, Landroid/text/style/ForegroundColorSpan;

    const v4, 0x7f0603ad

    invoke-static {v4}, Lvideo/like/c8m;->y(I)I

    move-result v4

    invoke-direct {v3, v4}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    new-instance v4, Landroid/text/SpannableStringBuilder;

    invoke-direct {v4}, Landroid/text/SpannableStringBuilder;-><init>()V

    invoke-virtual {v4, p1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    new-array p1, v1, [Ljava/lang/Object;

    aput-object v3, p1, v0

    const/16 v0, 0x21

    invoke-static {v4, v2, p1, v0}, Lvideo/like/jxn;->x(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;[Ljava/lang/Object;I)V

    new-instance p1, Landroid/text/SpannedString;

    invoke-direct {p1, v4}, Landroid/text/SpannedString;-><init>(Ljava/lang/CharSequence;)V

    return-object p1
.end method

.method private final updateEntranceText(I)V
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment;->entranceTextView:Landroid/widget/TextView;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-direct {p0, p1}, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment;->getEntranceText(I)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_0
    return-void
.end method


# virtual methods
.method protected initArguments(Landroid/os/Bundle;)V
    .locals 2
    .param p1    # Landroid/os/Bundle;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    const-string v1, "is_in_main"

    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-static {p1}, Lsg/bigo/live/main/vm/a$z;->z(Landroidx/fragment/app/FragmentActivity;)Lvideo/like/p0g;

    move-result-object v0

    :cond_1
    iput-object v0, p0, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment;->profileViewModel:Lvideo/like/ozk;

    :cond_2
    return-void
.end method

.method protected initOnCreateView(Landroid/view/View;)V
    .locals 3
    .param p1    # Landroid/view/View;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    const-string v0, "root"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment;->checkAndShowPrivacySettingEntrance()V

    iget-object p1, p0, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment;->profileViewModel:Lvideo/like/ozk;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lvideo/like/ozk;->Uj()Landroidx/lifecycle/LiveData;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Lvideo/like/bxd;

    move-result-object v0

    new-instance v1, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment$initOnCreateView$1;

    invoke-direct {v1, p0}, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment$initOnCreateView$1;-><init>(Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment;)V

    new-instance v2, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment$x;

    invoke-direct {v2, v1}, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment$x;-><init>(Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {p1, v0, v2}, Landroidx/lifecycle/LiveData;->observe(Lvideo/like/bxd;Lvideo/like/g1i;)V

    :cond_0
    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {p1}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-static {}, Lsg/bigo/core/eventbus/z;->y()Lsg/bigo/core/eventbus/y;

    move-result-object p1

    const-string v0, ".action.NOTIFY_RECOMMEND_TO_FRIEND_ACTION"

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    check-cast p1, Lsg/bigo/core/eventbus/LocalBus;

    invoke-virtual {p1, p0, v0}, Lsg/bigo/core/eventbus/LocalBus;->x(Lsg/bigo/core/eventbus/y$z;[Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method protected initPuller()Lsg/bigo/live/community/mediashare/puller/j;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lsg/bigo/live/community/mediashare/puller/j<",
            "Lm/x/common/pdata/VideoPost;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUserVideoDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    const/16 v1, 0x32

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.user.profile.repost.RepostVideoPuller"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/live/user/profile/repost/RepostVideoPuller;

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    const-string v2, "mUid"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lsg/bigo/live/user/profile/repost/RepostVideoPuller;->z0(Lsg/bigo/live/uid/Uid;)V

    return-object v0
.end method

.method public onBusEvent(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 7
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    invoke-super {p0, p1, p2}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onBusEvent(Ljava/lang/String;Landroid/os/Bundle;)V

    const-string v0, ".action.NOTIFY_RECOMMEND_TO_FRIEND_ACTION"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    const/4 p1, 0x0

    if-eqz p2, :cond_0

    const-string v0, "key_recommend_to_friends_post_id"

    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, p1

    :goto_0
    if-eqz p2, :cond_1

    const-string v1, "key_is_recommend_or_cancel"

    const/4 v2, 0x0

    invoke-virtual {p2, v1, v2}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    goto :goto_1

    :cond_1
    move-object v1, p1

    :goto_1
    if-eqz v0, :cond_5

    const-wide/16 v2, 0x0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    cmp-long v6, v4, v2

    if-eqz v6, :cond_5

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const-string v0, "key_recommend_to_friends_post_info"

    invoke-virtual {p2, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p2

    check-cast p2, Lcom/yy/sdk/protocol/garble/DataStructWrapper;

    if-eqz p2, :cond_2

    invoke-virtual {p2}, Lcom/yy/sdk/protocol/garble/DataStructWrapper;->getDataStruct()Lvideo/like/f5n;

    move-result-object p2

    goto :goto_2

    :cond_2
    move-object p2, p1

    :goto_2
    instance-of v0, p2, Lm/x/common/pdata/VideoPost;

    if-eqz v0, :cond_3

    move-object p1, p2

    check-cast p1, Lm/x/common/pdata/VideoPost;

    :cond_3
    if-eqz p1, :cond_5

    invoke-virtual {p1, v2}, Lm/x/common/pdata/VideoPost;->N0(Ljava/lang/Boolean;)V

    iget-object p2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {p2, p1}, Lsg/bigo/live/community/mediashare/puller/j;->r0(Lm/x/common/pdata/VideoPost;)V

    goto :goto_3

    :cond_4
    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    invoke-virtual {p1, v0, v1}, Lsg/bigo/live/community/mediashare/puller/j;->d0(J)V

    :cond_5
    :goto_3
    return-void
.end method

.method protected onVideoItemsChangedCallBack(ZI)V
    .locals 2

    iget-object p2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/puller/s0;->n()Ljava/util/ArrayList;

    move-result-object v0

    const-string v1, "getVideoItems(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2, v0, p1}, Lvideo/like/ueb;->R(Ljava/util/Collection;Z)V

    invoke-virtual {p0}, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment;->updateEmptyViewState()V

    return-void
.end method

.method public bridge synthetic onVideoPullSuccess(ZIZ)V
    .locals 0

    return-void
.end method

.method protected setupCaseHelper()V
    .locals 2

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->setupCaseHelper()V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const v1, 0x7f12170f

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->s(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const v1, 0x7f0809ab

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->r(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->o(I)V

    return-void
.end method

.method public showEmptyView(I)V
    .locals 2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lvideo/like/ul2;->z(I)V

    :cond_0
    return-void
.end method

.method protected updateEmptyViewState()V
    .locals 2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    const-string v1, "mListAdapter"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lvideo/like/veb;->z(Lvideo/like/ueb;)Landroidx/recyclerview/widget/RecyclerView$Adapter;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->getItemCount()I

    move-result v0

    if-nez v0, :cond_0

    const/16 v0, 0xe

    invoke-virtual {p0, v0}, Lsg/bigo/live/user/profile/repost/ProfileRepostsTabFragment;->showEmptyView(I)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->hideEmptyView()V

    :goto_0
    return-void
.end method
~~~

### smali_classes6/sg/bigo/live/user/profile/favorite/video/UserFavouriteVideosListFragment.smali
~~~smali
.class public final Lsg/bigo/live/user/profile/favorite/video/UserFavouriteVideosListFragment;
.super Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsg/bigo/live/user/profile/favorite/video/UserFavouriteVideosListFragment$z;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
.end annotation


# static fields
.field public static final Companion:Lsg/bigo/live/user/profile/favorite/video/UserFavouriteVideosListFragment$z;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private static final TAG:Ljava/lang/String; = "UserFavouriteVideosListFragment"
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lsg/bigo/live/user/profile/favorite/video/UserFavouriteVideosListFragment$z;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lsg/bigo/live/user/profile/favorite/video/UserFavouriteVideosListFragment$z;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lsg/bigo/live/user/profile/favorite/video/UserFavouriteVideosListFragment;->Companion:Lsg/bigo/live/user/profile/favorite/video/UserFavouriteVideosListFragment$z;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;-><init>()V

    return-void
.end method


# virtual methods
.method protected initArguments(Landroid/os/Bundle;)V
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    const-string v0, "arguments"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method protected initOnCreateView(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    return-void
.end method

.method protected initPuller()Lsg/bigo/live/community/mediashare/puller/j;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lsg/bigo/live/community/mediashare/puller/j<",
            "Lm/x/common/pdata/VideoPost;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUserVideoDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    const/16 v1, 0x2e

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.user.profile.favorite.video.FavouriteVideoPuller"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/live/user/profile/favorite/video/FavouriteVideoPuller;

    return-object v0
.end method

.method public onBusEvent(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 7
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    invoke-super {p0, p1, p2}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onBusEvent(Ljava/lang/String;Landroid/os/Bundle;)V

    const-string v0, "video.like.action.NOTIFY_FAVORITES_VIDEO_CHANGE"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_8

    const/4 p1, 0x0

    if-eqz p2, :cond_0

    const-string v0, "key_favorites_video_change_post_id"

    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, p1

    :goto_0
    if-eqz p2, :cond_1

    const-string v1, "key_favorites_video_action"

    const/4 v2, -0x1

    invoke-virtual {p2, v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    goto :goto_1

    :cond_1
    move-object v1, p1

    :goto_1
    if-eqz v0, :cond_7

    const-wide/16 v2, 0x0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    cmp-long v6, v4, v2

    if-eqz v6, :cond_7

    if-nez v1, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-nez v2, :cond_3

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    invoke-virtual {p1, v1, v2}, Lsg/bigo/live/community/mediashare/puller/j;->d0(J)V

    goto :goto_4

    :cond_3
    :goto_2
    if-nez v1, :cond_4

    goto :goto_4

    :cond_4
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_7

    const-string v1, "key_favorites_video_change_post_info"

    invoke-virtual {p2, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p2

    check-cast p2, Lcom/yy/sdk/protocol/garble/DataStructWrapper;

    if-eqz p2, :cond_5

    invoke-virtual {p2}, Lcom/yy/sdk/protocol/garble/DataStructWrapper;->getDataStruct()Lvideo/like/f5n;

    move-result-object p2

    goto :goto_3

    :cond_5
    move-object p2, p1

    :goto_3
    instance-of v1, p2, Lm/x/common/pdata/VideoPost;

    if-eqz v1, :cond_6

    move-object p1, p2

    check-cast p1, Lm/x/common/pdata/VideoPost;

    :cond_6
    if-eqz p1, :cond_7

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p1, p2}, Lm/x/common/pdata/VideoPost;->L0(Ljava/lang/Boolean;)V

    iget-object p2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {p2, p1}, Lsg/bigo/live/community/mediashare/puller/j;->r0(Lm/x/common/pdata/VideoPost;)V

    :cond_7
    :goto_4
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, ">>>>Broadcast.NOTIFY_FAVORITES_VIDEO_CHANGE postId:"

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, "                                                                                                                                                                                                                                                                                                                                                                                                                                                     "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "UserFavouriteVideosListFragment"

    invoke-static {p2, p1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    :cond_8
    return-void
.end method

.method public onDestroy()V
    .locals 1

    invoke-static {}, Lsg/bigo/core/eventbus/z;->y()Lsg/bigo/core/eventbus/y;

    move-result-object v0

    check-cast v0, Lsg/bigo/core/eventbus/LocalBus;

    invoke-virtual {v0, p0}, Lsg/bigo/core/eventbus/LocalBus;->u(Lsg/bigo/core/eventbus/y$z;)V

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onDestroy()V

    return-void
.end method

.method public onDestroyView()V
    .locals 1

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onDestroyView()V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {}, Lvideo/like/p6e;->b()V

    :cond_0
    return-void
.end method

.method public onResume()V
    .locals 3

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onResume()V

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->isBottomShow()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/puller/s0;->u()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onLoadMore()V

    :cond_0
    sget-object v0, Lvideo/like/wvk;->z:Lvideo/like/wvk$z;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v0, 0x11f

    invoke-static {v0}, Lvideo/like/wvk$z;->z(I)Lvideo/like/wvk;

    move-result-object v0

    const-string v1, "favorite_tab"

    const-string v2, "1"

    invoke-virtual {v0, v1, v2}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;

    move-result-object v0

    invoke-virtual {v0}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->report()V

    return-void
.end method

.method protected onVideoItemsChangedCallBack(ZI)V
    .locals 2

    iget-object p2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/puller/s0;->n()Ljava/util/ArrayList;

    move-result-object v0

    const-string v1, "getVideoItems(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2, v0, p1}, Lvideo/like/ueb;->R(Ljava/util/Collection;Z)V

    invoke-virtual {p0}, Lsg/bigo/live/user/profile/favorite/video/UserFavouriteVideosListFragment;->updateEmptyViewState()V

    return-void
.end method

.method public bridge synthetic onVideoPullSuccess(ZIZ)V
    .locals 0

    return-void
.end method

.method protected onYYCreate()V
    .locals 2

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onYYCreate()V

    invoke-static {}, Lsg/bigo/core/eventbus/z;->y()Lsg/bigo/core/eventbus/y;

    move-result-object v0

    const-string v1, "video.like.action.NOTIFY_FAVORITES_VIDEO_CHANGE"

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v1

    check-cast v0, Lsg/bigo/core/eventbus/LocalBus;

    invoke-virtual {v0, p0, v1}, Lsg/bigo/core/eventbus/LocalBus;->x(Lsg/bigo/core/eventbus/y$z;[Ljava/lang/String;)V

    return-void
.end method

.method protected setupCaseHelper()V
    .locals 2

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->setupCaseHelper()V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const v1, 0x7f120622

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->s(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const v1, 0x7f0809ab

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->r(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->o(I)V

    return-void
.end method

.method public showEmptyView(I)V
    .locals 2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mNewVersion:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUsePromoteTipInstead:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mCanShowPromoteTip:Z

    if-eqz v0, :cond_0

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Lvideo/like/ul2;->Q(I)V

    return-void

    :cond_0
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Lvideo/like/ul2;->z(I)V

    :cond_1
    return-void
.end method

.method protected updateEmptyViewState()V
    .locals 2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    const-string v1, "mListAdapter"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lvideo/like/veb;->z(Lvideo/like/ueb;)Landroidx/recyclerview/widget/RecyclerView$Adapter;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->getItemCount()I

    move-result v0

    if-nez v0, :cond_0

    const/16 v0, 0xe

    invoke-virtual {p0, v0}, Lsg/bigo/live/user/profile/favorite/video/UserFavouriteVideosListFragment;->showEmptyView(I)V

    goto :goto_0

    :cond_0
    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUsePromoteTipInstead:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    invoke-interface {v0}, Lvideo/like/ueb;->S()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    invoke-interface {v0}, Lvideo/like/ueb;->getCount()I

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->hideEmptyView()V

    :goto_0
    return-void
.end method
~~~

### smali_classes7/sg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment.smali
~~~smali
.class public final Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;
.super Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$z;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nUserPostVideosListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserPostVideosListFragment.kt\nsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 DisplayUtils.kt\nsg/bigo/kt/common/DisplayUtilsKt\n*L\n1#1,607:1\n106#2,15:608\n58#3:623\n*S KotlinDebug\n*F\n+ 1 UserPostVideosListFragment.kt\nsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment\n*L\n138#1:608,15\n387#1:623\n*E\n"
    }
.end annotation


# static fields
.field public static final Companion:Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$z;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private static final TAG:Ljava/lang/String; = "UserPostVideosListFragment"
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field private final inspirationTopicBean$delegate:Lvideo/like/kqd;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private isTopCountReport:Z

.field private justWatchLoader:Lvideo/like/sqa;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private mCanShowSuperFollowSettingEntrance:Z

.field private mTip:Lvideo/like/yio;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private mVideoReturn:Z

.field private profileAdViewModel:Lsg/bigo/live/user/profile/vm/ProfileAdViewModel;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final profileCollectionEntranceViewModel$delegate:Lvideo/like/kqd;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private profileViewModel:Lvideo/like/ozk;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private requestTimes:I

.field private superFollowVideModel:Lsg/bigo/live/user/profile/vm/UserProfileSuperFollowVideModel;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$z;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$z;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->Companion:Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$z;

    return-void
.end method

.method public constructor <init>()V
    .locals 5

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->requestTimes:I

    new-instance v0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$special$$inlined$viewModels$default$1;

    invoke-direct {v0, p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$special$$inlined$viewModels$default$1;-><init>(Landroidx/fragment/app/Fragment;)V

    sget-object v1, Lkotlin/LazyThreadSafetyMode;->NONE:Lkotlin/LazyThreadSafetyMode;

    new-instance v2, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$special$$inlined$viewModels$default$2;

    invoke-direct {v2, v0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$special$$inlined$viewModels$default$2;-><init>(Lkotlin/jvm/functions/Function0;)V

    invoke-static {v1, v2}, Lkotlin/x;->z(Lkotlin/LazyThreadSafetyMode;Lkotlin/jvm/functions/Function0;)Lvideo/like/kqd;

    move-result-object v0

    const-class v1, Lsg/bigo/live/community/mediashare/personalpage/ProfileCollectionEntranceViewModel;

    invoke-static {v1}, Lkotlin/jvm/internal/Reflection;->getOrCreateKotlinClass(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v1

    new-instance v2, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$special$$inlined$viewModels$default$3;

    invoke-direct {v2, v0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$special$$inlined$viewModels$default$3;-><init>(Lvideo/like/kqd;)V

    new-instance v3, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$special$$inlined$viewModels$default$4;

    const/4 v4, 0x0

    invoke-direct {v3, v4, v0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$special$$inlined$viewModels$default$4;-><init>(Lkotlin/jvm/functions/Function0;Lvideo/like/kqd;)V

    new-instance v4, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$special$$inlined$viewModels$default$5;

    invoke-direct {v4, p0, v0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$special$$inlined$viewModels$default$5;-><init>(Landroidx/fragment/app/Fragment;Lvideo/like/kqd;)V

    invoke-static {p0, v1, v2, v3, v4}, Lvideo/like/vj8;->z(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroidx/lifecycle/ViewModelLazy;

    move-result-object v0

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->profileCollectionEntranceViewModel$delegate:Lvideo/like/kqd;

    sget-object v0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$inspirationTopicBean$2;->INSTANCE:Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$inspirationTopicBean$2;

    invoke-static {v0}, Lkotlin/x;->y(Lkotlin/jvm/functions/Function0;)Lvideo/like/kqd;

    move-result-object v0

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->inspirationTopicBean$delegate:Lvideo/like/kqd;

    return-void
.end method

.method public static final synthetic access$getProfileCollectionEntranceViewModel(Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;)Lsg/bigo/live/community/mediashare/personalpage/ProfileCollectionEntranceViewModel;
    .locals 0

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->getProfileCollectionEntranceViewModel()Lsg/bigo/live/community/mediashare/personalpage/ProfileCollectionEntranceViewModel;

    move-result-object p0

    return-object p0
.end method

.method private final addHeaderTipsIfNeed()V
    .locals 5

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    instance-of v1, v0, Lsg/bigo/live/community/mediashare/personalpage/d;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, Lsg/bigo/live/community/mediashare/personalpage/d;

    goto :goto_0

    :cond_0
    move-object v1, v2

    :goto_0
    const/4 v3, 0x0

    if-nez v1, :cond_3

    instance-of v1, v0, Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;

    if-eqz v1, :cond_1

    check-cast v0, Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;

    goto :goto_1

    :cond_1
    move-object v0, v2

    :goto_1
    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;->x0()Lsg/bigo/live/community/mediashare/personalpage/list/z;

    move-result-object v1

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->getInspirationTopicBean()Lsg/bigo/live/community/mediashare/personalpage/list/y$w;

    move-result-object v4

    invoke-virtual {v1, v4}, Lsg/bigo/live/community/mediashare/personalpage/list/z;->b(Lsg/bigo/live/community/mediashare/personalpage/list/y$w;)V

    const/4 v1, 0x3

    invoke-static {v0, v3, v2, v1}, Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;->y0(Lsg/bigo/live/community/mediashare/personalpage/list/UserVideosListAdapterV2;ZLkotlin/jvm/functions/Function0;I)V

    :cond_2
    return-void

    :cond_3
    invoke-static {}, Lvideo/like/ywk;->z()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {v1}, Lsg/bigo/live/community/mediashare/personalpage/d;->D0()V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    if-eqz v0, :cond_4

    invoke-virtual {v0, v3}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    :cond_4
    return-void

    :cond_5
    invoke-static {}, Lsg/bigo/live/pref/z;->A()Lvideo/like/ekq;

    move-result-object v0

    iget-object v0, v0, Lvideo/like/ekq;->b6:Lvideo/like/jnk;

    invoke-virtual {v0}, Lvideo/like/jnk;->v()I

    move-result v0

    const/4 v2, 0x2

    if-ne v0, v2, :cond_7

    invoke-static {}, Lsg/bigo/live/pref/z;->A()Lvideo/like/ekq;

    move-result-object v0

    iget-object v0, v0, Lvideo/like/ekq;->b4:Lvideo/like/enk;

    invoke-virtual {v0}, Lvideo/like/enk;->v()Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    if-eqz v0, :cond_7

    invoke-virtual {v1}, Lsg/bigo/live/community/mediashare/personalpage/d;->H0()V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    if-eqz v0, :cond_6

    invoke-virtual {v0, v3}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    :cond_6
    return-void

    :cond_7
    invoke-virtual {v1}, Lsg/bigo/live/community/mediashare/personalpage/d;->I0()Lwelog/welog_task_brpc/ReportAppInstallSrc$GetProfileProduceGuideResponse;

    move-result-object v0

    const-string v2, "getInspirationGuideInfo(...)"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lvideo/like/ywk;->y(Lwelog/welog_task_brpc/ReportAppInstallSrc$GetProfileProduceGuideResponse;)Z

    move-result v0

    if-eqz v0, :cond_9

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    if-eqz v0, :cond_9

    invoke-virtual {v1}, Lsg/bigo/live/community/mediashare/personalpage/d;->E0()V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    if-eqz v0, :cond_8

    invoke-virtual {v0, v3}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    :cond_8
    return-void

    :cond_9
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result v0

    invoke-static {v0}, Lvideo/like/ywk;->w(Z)Z

    move-result v0

    if-eqz v0, :cond_a

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    if-eqz v0, :cond_a

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->updateEmptyViewState()V

    invoke-virtual {v1}, Lsg/bigo/live/community/mediashare/personalpage/d;->F0()V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    if-eqz v0, :cond_a

    invoke-virtual {v0, v3}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    :cond_a
    return-void
.end method

.method private final checkVideoDraft()V
    .locals 5

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-static {p0}, Lsg/bigo/arch/mvvm/LifeCycleExtKt;->x(Lvideo/like/bxd;)Lvideo/like/ew3;

    move-result-object v0

    invoke-static {}, Lsg/bigo/kt/coroutine/AppDispatchers;->y()Lkotlinx/coroutines/g;

    move-result-object v1

    new-instance v2, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$checkVideoDraft$1;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v3}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$checkVideoDraft$1;-><init>(Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;Lkotlin/coroutines/Continuation;)V

    const/4 v4, 0x2

    invoke-static {v0, v1, v3, v2, v4}, Lkotlinx/coroutines/a;->x(Lvideo/like/ew3;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;I)Lkotlinx/coroutines/h0;

    return-void
.end method

.method private final getInspirationTopicBean()Lsg/bigo/live/community/mediashare/personalpage/list/y$w;
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->inspirationTopicBean$delegate:Lvideo/like/kqd;

    invoke-interface {v0}, Lvideo/like/kqd;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lsg/bigo/live/community/mediashare/personalpage/list/y$w;

    return-object v0
.end method

.method private final getLiveInfo()Lsg/bigo/live/aidl/UserInfoStruct;
    .locals 1

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mProfileHandle:Lvideo/like/n4b;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lvideo/like/n4b;->g0()Lsg/bigo/live/aidl/UserInfoStruct;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method private final getProfileCollectionEntranceViewModel()Lsg/bigo/live/community/mediashare/personalpage/ProfileCollectionEntranceViewModel;
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->profileCollectionEntranceViewModel$delegate:Lvideo/like/kqd;

    invoke-interface {v0}, Lvideo/like/kqd;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lsg/bigo/live/community/mediashare/personalpage/ProfileCollectionEntranceViewModel;

    return-object v0
.end method

.method private final hidePromoteTips()V
    .locals 2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->mTip:Lvideo/like/yio;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lvideo/like/yio;->isUnsubscribed()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-interface {v0}, Lvideo/like/yio;->unsubscribe()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->mTip:Lvideo/like/yio;

    return-void
.end method

.method private final hideRecordBubble()V
    .locals 0

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->hidePromoteTips()V

    return-void
.end method

.method private final initObserver()V
    .locals 4

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    instance-of v0, v0, Lcom/yy/iheima/startup/MainActivity;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-static {v0}, Lsg/bigo/live/main/vm/a$z;->z(Landroidx/fragment/app/FragmentActivity;)Lvideo/like/p0g;

    move-result-object v0

    invoke-virtual {v0}, Lvideo/like/p0g;->a3()Landroidx/lifecycle/LiveData;

    move-result-object v0

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Lvideo/like/bxd;

    move-result-object v1

    new-instance v2, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$initObserver$1;

    invoke-direct {v2, p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$initObserver$1;-><init>(Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;)V

    new-instance v3, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$y;

    invoke-direct {v3, v2}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$y;-><init>(Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v0, v1, v3}, Landroidx/lifecycle/LiveData;->observe(Lvideo/like/bxd;Lvideo/like/g1i;)V

    :cond_0
    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->addHeaderTipsIfNeed()V

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->getProfileCollectionEntranceViewModel()Lsg/bigo/live/community/mediashare/personalpage/ProfileCollectionEntranceViewModel;

    move-result-object v0

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v1}, Lsg/bigo/live/uid/Uid;->longValue()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lsg/bigo/live/community/mediashare/personalpage/ProfileCollectionEntranceViewModel;->bk(J)V

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->getProfileCollectionEntranceViewModel()Lsg/bigo/live/community/mediashare/personalpage/ProfileCollectionEntranceViewModel;

    move-result-object v0

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/personalpage/ProfileCollectionEntranceViewModel;->Zj()Lsg/bigo/arch/mvvm/w;

    move-result-object v0

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Lvideo/like/bxd;

    move-result-object v1

    const-string v2, "getViewLifecycleOwner(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$initObserver$2;

    invoke-direct {v2, p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$initObserver$2;-><init>(Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;)V

    invoke-virtual {v0, v1, v2}, Lsg/bigo/arch/mvvm/PublishData;->w(Lvideo/like/bxd;Lkotlin/jvm/functions/Function1;)Lsg/bigo/arch/disposables/RunnableDisposable;

    return-void
.end method

.method private final isEmptyExceptPlaceHolder()Z
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lvideo/like/ueb;->v()Z

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method private final justWatchLoadIfNeed()V
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->justWatchLoader:Lvideo/like/sqa;

    if-eqz v0, :cond_0

    invoke-interface {v0, p0}, Lvideo/like/sqa;->w(Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;)V

    :cond_0
    return-void
.end method

.method private final justWatchLoadSuccess(ZI)V
    .locals 8

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    instance-of v1, v0, Lsg/bigo/live/community/mediashare/puller/i0;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/i0;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/puller/i0;->F0()Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_1
    move-object v0, v2

    :goto_1
    const-string v1, "1"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    const/4 v3, 0x1

    if-nez v0, :cond_2

    iget-object v4, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    if-eqz v4, :cond_2

    invoke-virtual {v4}, Lsg/bigo/live/community/mediashare/puller/s0;->u()Z

    move-result v4

    if-nez v4, :cond_2

    const/4 v4, 0x1

    goto :goto_2

    :cond_2
    const/4 v4, 0x0

    :goto_2
    iput-boolean v4, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->isAllLoaded:Z

    if-nez v0, :cond_3

    if-nez p2, :cond_3

    const/4 v5, 0x1

    goto :goto_3

    :cond_3
    const/4 v5, 0x0

    :goto_3
    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "newIsAllLoaded:"

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v4, ", oldIsAllLoaded:"

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const-string v5, "UserPostVideosListFragment"

    invoke-static {v5, v4}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    if-nez p1, :cond_4

    if-eqz v0, :cond_4

    const/4 v1, 0x1

    :cond_4
    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->justWatchLoader:Lvideo/like/sqa;

    if-eqz p1, :cond_7

    invoke-interface {p1}, Lvideo/like/sqa;->x()Z

    move-result p1

    if-ne p1, v3, :cond_7

    if-lez p2, :cond_7

    if-eqz v1, :cond_7

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$i;

    move-result-object p1

    goto :goto_4

    :cond_5
    move-object p1, v2

    :goto_4
    instance-of v0, p1, Landroidx/recyclerview/widget/GridLayoutManager;

    if-eqz v0, :cond_6

    move-object v2, p1

    check-cast v2, Landroidx/recyclerview/widget/GridLayoutManager;

    :cond_6
    if-eqz v2, :cond_7

    sub-int/2addr p2, v3

    const/16 p1, 0x8

    int-to-float p1, p1

    invoke-static {p1}, Lvideo/like/zl5;->x(F)I

    move-result p1

    invoke-virtual {v2, p2, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->scrollToPositionWithOffset(II)V

    :cond_7
    return-void
.end method

.method private final resetJustWatchParams()V
    .locals 3

    const/4 v0, 0x0

    iput-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->allowPullUp:Z

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    instance-of v1, v0, Lsg/bigo/live/community/mediashare/puller/i0;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/i0;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {v0, v2, v2}, Lsg/bigo/live/community/mediashare/puller/i0;->K0(Lm/x/common/pdata/VideoPost;Ljava/lang/String;)V

    :cond_1
    const/4 v0, -0x1

    invoke-virtual {p0, v0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->setPullUpLoadStatus(I)V

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->profileViewModel:Lvideo/like/ozk;

    if-eqz v1, :cond_2

    new-instance v2, Lsg/bigo/live/user/profile/vm/z$h;

    invoke-direct {v2, v0}, Lsg/bigo/live/user/profile/vm/z$h;-><init>(I)V

    invoke-interface {v1, v2}, Lvideo/like/yh;->e9(Lvideo/like/lh;)V

    :cond_2
    return-void
.end method

.method private final showEmptyPromoteIfNeed()V
    .locals 1

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isResumed()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mResultReturn:Z

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mNewVersion:Z

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUsePromoteTipInstead:Z

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mCanShowPromoteTip:Z

    if-eqz v0, :cond_1

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->isEmptyExceptPlaceHolder()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    invoke-interface {v0}, Lvideo/like/ueb;->S()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    invoke-interface {v0}, Lvideo/like/ueb;->getCount()I

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    sget-object v0, Lsg/bigo/live/main/component/homebottomtab/guide/z;->z:Lsg/bigo/live/main/component/homebottomtab/guide/z;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lsg/bigo/live/main/component/homebottomtab/guide/z;->i()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {}, Lsg/bigo/live/user/profile/ProfileConfigHelperKt;->b()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->showRecordButtonPromote()V

    :cond_1
    return-void
.end method

.method private final showRecordButtonPromote()V
    .locals 7

    const/4 v0, 0x0

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->mTip:Lvideo/like/yio;

    if-nez v1, :cond_7

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lvideo/like/ul2;->hide()V

    :cond_0
    invoke-virtual {p0}, Lcom/yy/iheima/CompatBaseFragment;->context()Lcom/yy/iheima/CompatBaseActivity;

    move-result-object v1

    const-string v2, "<this>"

    invoke-static {p0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const v2, 0x7f0a0255

    const/4 v3, 0x0

    if-eqz v1, :cond_1

    invoke-virtual {v1, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    move-result-object v4

    goto :goto_0

    :cond_1
    move-object v4, v3

    :goto_0
    if-nez v4, :cond_2

    goto :goto_1

    :cond_2
    sget-object v5, Ls/b/p/a/statistic/ProfileDataConstructStatistic;->Companion:Ls/b/p/a/statistic/ProfileDataConstructStatistic$z;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ls/b/p/a/statistic/ProfileDataConstructStatistic$z;->y()V

    new-instance v5, Lsg/bigo/live/community/mediashare/personalpage/PromoteEmptyVideoTipKt$showRecordButtonPromote$1;

    invoke-direct {v5, v1}, Lsg/bigo/live/community/mediashare/personalpage/PromoteEmptyVideoTipKt$showRecordButtonPromote$1;-><init>(Lcom/yy/iheima/CompatBaseActivity;)V

    const/4 v6, 0x1

    new-array v6, v6, [Landroid/view/View;

    aput-object v4, v6, v0

    aget-object v4, v6, v0

    invoke-static {v4}, Lvideo/like/qgr;->J(Landroid/view/View;)Z

    move-result v6

    if-eqz v6, :cond_6

    invoke-static {v4}, Lvideo/like/qgr;->K(Landroid/view/View;)Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-static {}, Lvideo/like/dxm;->v()Lvideo/like/u4b;

    move-result-object v4

    if-eqz v4, :cond_3

    invoke-interface {v4}, Lvideo/like/u4b;->o()I

    move-result v0

    :cond_3
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lsg/bigo/live/widget/RenderMeasureFrameLayout;

    if-nez v0, :cond_4

    goto :goto_1

    :cond_4
    invoke-virtual {v1, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    move-result-object v2

    if-nez v2, :cond_5

    goto :goto_1

    :cond_5
    new-instance v3, Lsg/bigo/live/list/guide/view/RecordAnimateView;

    invoke-direct {v3, v1, v0}, Lsg/bigo/live/list/guide/view/RecordAnimateView;-><init>(Landroid/content/Context;Landroid/view/View;)V

    const v4, 0x7f121ba6

    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    const-string v4, "getString(...)"

    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Lsg/bigo/live/list/guide/view/RecordAnimateView;->setText(Ljava/lang/CharSequence;)V

    invoke-interface {v5, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Lvideo/like/u0l;

    invoke-direct {v1, v0, v3, v2}, Lvideo/like/u0l;-><init>(Lsg/bigo/live/widget/RenderMeasureFrameLayout;Lsg/bigo/live/list/guide/view/RecordAnimateView;Landroid/view/View;)V

    invoke-static {v1}, Lvideo/like/q0i;->x(Lvideo/like/q0i$z;)Lvideo/like/q0i;

    move-result-object v0

    new-instance v1, Lvideo/like/v0l;

    invoke-direct {v1, v3}, Lvideo/like/v0l;-><init>(Lsg/bigo/live/list/guide/view/RecordAnimateView;)V

    new-instance v2, Lvideo/like/pbi;

    invoke-direct {v2, v1}, Lvideo/like/pbi;-><init>(Lvideo/like/ih;)V

    invoke-virtual {v0, v2}, Lvideo/like/q0i;->j(Lvideo/like/q0i$y;)Lvideo/like/q0i;

    move-result-object v3

    :cond_6
    :goto_1
    if-eqz v3, :cond_7

    new-instance v0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$x;

    invoke-direct {v0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment$x;-><init>()V

    invoke-virtual {v3, v0}, Lvideo/like/q0i;->B(Lvideo/like/sio;)Lvideo/like/yio;

    move-result-object v0

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->mTip:Lvideo/like/yio;

    :cond_7
    return-void
.end method

.method private final updateJustWatchPullUpLoadStatus()V
    .locals 4

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    instance-of v1, v0, Lsg/bigo/live/community/mediashare/puller/i0;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/i0;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/puller/i0;->F0()Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_1
    move-object v0, v2

    :goto_1
    const-string v1, "1"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    instance-of v3, v1, Lsg/bigo/live/community/mediashare/puller/i0;

    if-eqz v3, :cond_2

    move-object v2, v1

    check-cast v2, Lsg/bigo/live/community/mediashare/puller/i0;

    :cond_2
    if-eqz v2, :cond_3

    invoke-virtual {v2}, Lsg/bigo/live/community/mediashare/puller/i0;->I0()Z

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_3

    const/4 v0, 0x3

    invoke-virtual {p0, v0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->setPullUpLoadStatus(I)V

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->profileViewModel:Lvideo/like/ozk;

    if-eqz v1, :cond_6

    new-instance v2, Lsg/bigo/live/user/profile/vm/z$h;

    invoke-direct {v2, v0}, Lsg/bigo/live/user/profile/vm/z$h;-><init>(I)V

    invoke-interface {v1, v2}, Lvideo/like/yh;->e9(Lvideo/like/lh;)V

    goto :goto_3

    :cond_3
    if-eqz v0, :cond_6

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->profileViewModel:Lvideo/like/ozk;

    if-eqz v0, :cond_5

    invoke-interface {v0}, Lvideo/like/ozk;->c6()Landroidx/lifecycle/LiveData;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Landroidx/lifecycle/LiveData;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-nez v0, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-nez v0, :cond_5

    goto :goto_3

    :cond_5
    :goto_2
    const/4 v0, 0x2

    invoke-virtual {p0, v0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->setPullUpLoadStatus(I)V

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->profileViewModel:Lvideo/like/ozk;

    if-eqz v1, :cond_6

    new-instance v2, Lsg/bigo/live/user/profile/vm/z$h;

    invoke-direct {v2, v0}, Lsg/bigo/live/user/profile/vm/z$h;-><init>(I)V

    invoke-interface {v1, v2}, Lvideo/like/yh;->e9(Lvideo/like/lh;)V

    :cond_6
    :goto_3
    return-void
.end method


# virtual methods
.method public final getGuideState()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method protected hideEmptyView()V
    .locals 0

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->hideEmptyView()V

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->hideRecordBubble()V

    return-void
.end method

.method protected initArguments(Landroid/os/Bundle;)V
    .locals 2
    .param p1    # Landroid/os/Bundle;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    const-string v0, "arguments"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "show_superfollow_entrance"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    iput-boolean p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->mCanShowSuperFollowSettingEntrance:Z

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    invoke-static {p0, v0}, Landroidx/lifecycle/r;->z(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/q$y;)Landroidx/lifecycle/q;

    move-result-object p1

    const-class v1, Lsg/bigo/live/user/profile/vm/UserProfileSuperFollowVideModel;

    invoke-virtual {p1, v1}, Landroidx/lifecycle/q;->z(Ljava/lang/Class;)Landroidx/lifecycle/o;

    move-result-object p1

    check-cast p1, Lsg/bigo/live/user/profile/vm/UserProfileSuperFollowVideModel;

    iput-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->superFollowVideModel:Lsg/bigo/live/user/profile/vm/UserProfileSuperFollowVideModel;

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {p1}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-static {}, Lvideo/like/wlo;->y()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->superFollowVideModel:Lsg/bigo/live/user/profile/vm/UserProfileSuperFollowVideModel;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lsg/bigo/live/user/profile/vm/UserProfileSuperFollowVideModel;->ak()V

    :cond_0
    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {p1}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object p1

    if-nez p1, :cond_1

    return-void

    :cond_1
    invoke-static {p1, v0}, Landroidx/lifecycle/r;->y(Landroidx/fragment/app/FragmentActivity;Landroidx/lifecycle/q$y;)Landroidx/lifecycle/q;

    move-result-object p1

    const-class v0, Lsg/bigo/live/user/profile/vm/ProfileAdViewModel;

    invoke-virtual {p1, v0}, Landroidx/lifecycle/q;->z(Ljava/lang/Class;)Landroidx/lifecycle/o;

    move-result-object p1

    check-cast p1, Lsg/bigo/live/user/profile/vm/ProfileAdViewModel;

    iput-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->profileAdViewModel:Lsg/bigo/live/user/profile/vm/ProfileAdViewModel;

    goto :goto_0

    :cond_2
    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->getProfileCollectionEntranceViewModel()Lsg/bigo/live/community/mediashare/personalpage/ProfileCollectionEntranceViewModel;

    move-result-object p1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->longValue()J

    move-result-wide v0

    invoke-virtual {p1, v0, v1}, Lsg/bigo/live/community/mediashare/personalpage/ProfileCollectionEntranceViewModel;->bk(J)V

    :goto_0
    return-void
.end method

.method protected initOnCreateView(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->getLiveInfo()Lsg/bigo/live/aidl/UserInfoStruct;

    move-result-object v0

    invoke-interface {p1, v0}, Lvideo/like/ueb;->L(Lsg/bigo/live/aidl/UserInfoStruct;)V

    new-instance p1, Lsg/bigo/live/utils/LoginStateObserver;

    invoke-direct {p1, p0, p0}, Lsg/bigo/live/utils/LoginStateObserver;-><init>(Lsg/bigo/live/utils/LoginStateObserver$z;Lvideo/like/bxd;)V

    return-void
.end method

.method protected initPuller()Lsg/bigo/live/community/mediashare/puller/j;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lsg/bigo/live/community/mediashare/puller/j<",
            "Lm/x/common/pdata/VideoPost;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUserVideoDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    const/16 v1, 0x17

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.UserVideoPuller"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/i0;

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0, v1}, Lsg/bigo/live/community/mediashare/puller/i0;->L0(Lsg/bigo/live/uid/Uid;)V

    return-object v0
.end method

.method public final justWatchPullUpLoad()V
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->justWatchLoader:Lvideo/like/sqa;

    if-eqz v0, :cond_0

    invoke-interface {v0, p0}, Lvideo/like/sqa;->z(Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;)V

    :cond_0
    return-void
.end method

.method public onAttach(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onAttach(Landroid/content/Context;)V

    return-void
.end method

.method public onBusEvent(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    invoke-super {p0, p1, p2}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onBusEvent(Ljava/lang/String;Landroid/os/Bundle;)V

    const-string v0, "video.like.action.NOTIFY_KANKAN_VIDEO_PUBLISH"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const-string v1, "UserPostVideosListFragment"

    if-nez v0, :cond_a

    const-string v0, "video.like.action.NOTIFY_KANKAN_ATLAS_PUBLISH"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto/16 :goto_2

    :cond_0
    const-string v0, "action_update_user_live_info"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    if-nez p2, :cond_1

    return-void

    :cond_1
    const-string p1, "key_live_uid"

    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result p1

    iget-object p2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {p2}, Lsg/bigo/live/uid/Uid;->uintValue()I

    move-result p2

    if-ne p2, p1, :cond_d

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object p1

    if-eqz p1, :cond_d

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mProfileHandle:Lvideo/like/n4b;

    if-eqz p1, :cond_d

    invoke-interface {p1}, Lvideo/like/n4b;->g0()Lsg/bigo/live/aidl/UserInfoStruct;

    move-result-object p1

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, ">>>>update user live info>>>> "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {v1, p2}, Lvideo/like/hrp;->z(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    if-eqz p2, :cond_2

    invoke-interface {p2, p1}, Lvideo/like/ueb;->D(Lsg/bigo/live/aidl/UserInfoStruct;)V

    :cond_2
    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->updateEmptyViewState()V

    goto/16 :goto_4

    :cond_3
    const-string p2, "action_set_top_video"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_9

    const-string p2, "action_cancel_top_video"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_4

    goto :goto_1

    :cond_4
    const-string p2, ".action.NOTIFY_USER_OWNER_COLLECTION_CHANGE"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_8

    const-string p2, ".action.NOTIFY_COLLECTION_DELETE"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_5

    goto :goto_0

    :cond_5
    const-string p2, "video.like.action.NOTIFY_PAID_VIDEO_PAID"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_6

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->refreshWhenResume()V

    goto :goto_4

    :cond_6
    const-string p2, "video.like.action.LOCAL_EVENT_EFFECT_ONE_DRAFT_CHANGED"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_7

    const-string p2, "video.like.action.LOCAL_EVENT_AI_MAGIC_GEN_CHANGED"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_d

    :cond_7
    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->checkVideoDraft()V

    goto :goto_4

    :cond_8
    :goto_0
    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->getProfileCollectionEntranceViewModel()Lsg/bigo/live/community/mediashare/personalpage/ProfileCollectionEntranceViewModel;

    move-result-object p1

    iget-object p2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {p2}, Lsg/bigo/live/uid/Uid;->longValue()J

    move-result-wide v0

    invoke-virtual {p1, v0, v1}, Lsg/bigo/live/community/mediashare/personalpage/ProfileCollectionEntranceViewModel;->bk(J)V

    goto :goto_4

    :cond_9
    :goto_1
    const/4 p1, 0x0

    iput-boolean p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->isTopCountReport:Z

    goto :goto_4

    :cond_a
    :goto_2
    if-eqz p2, :cond_b

    const-string p1, "key_post_item"

    invoke-virtual {p2, p1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/yy/sdk/module/videocommunity/data/VideoSimpleItem;

    goto :goto_3

    :cond_b
    const/4 p1, 0x0

    :goto_3
    if-eqz p1, :cond_c

    iget-object p2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {p1}, Lcom/yy/sdk/module/videocommunity/data/VideoSimpleItem;->toVideoPost()Lm/x/common/pdata/VideoPost;

    move-result-object v0

    invoke-virtual {p2, v0}, Lsg/bigo/live/community/mediashare/puller/j;->r0(Lm/x/common/pdata/VideoPost;)V

    :cond_c
    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, ">>>>Broadcast.NOTIFY_KANKAN_VIDEO_PUBLISH user live info>>>> "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Lvideo/like/hrp;->z(Ljava/lang/String;Ljava/lang/String;)I

    :cond_d
    :goto_4
    return-void
.end method

.method public onDestroy()V
    .locals 1

    invoke-static {}, Lsg/bigo/core/eventbus/z;->y()Lsg/bigo/core/eventbus/y;

    move-result-object v0

    check-cast v0, Lsg/bigo/core/eventbus/LocalBus;

    invoke-virtual {v0, p0}, Lsg/bigo/core/eventbus/LocalBus;->u(Lsg/bigo/core/eventbus/y$z;)V

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onDestroy()V

    return-void
.end method

.method public onDestroyView()V
    .locals 1

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onDestroyView()V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {}, Lvideo/like/p6e;->b()V

    :cond_0
    return-void
.end method

.method public onDetach()V
    .locals 0

    invoke-super {p0}, Lcom/yy/iheima/CompatBaseFragment;->onDetach()V

    return-void
.end method

.method protected onLoadMore()V
    .locals 4

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    instance-of v1, v0, Lsg/bigo/live/community/mediashare/puller/i0;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/i0;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {v0, v2, v2}, Lsg/bigo/live/community/mediashare/puller/i0;->K0(Lm/x/common/pdata/VideoPost;Ljava/lang/String;)V

    :cond_1
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mStatistic:Ls/b/p/a/statistic/ProfileDataConstructStatistic;

    if-eqz v0, :cond_2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/puller/s0;->s()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mStatistic:Ls/b/p/a/statistic/ProfileDataConstructStatistic;

    sget-object v1, Ls/b/p/a/statistic/ProfileDataConstructStatistic$RequestType;->LoadMore:Ls/b/p/a/statistic/ProfileDataConstructStatistic$RequestType;

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->tabTypeOf()Ls/b/p/a/statistic/ProfileDataConstructStatistic$TabType;

    move-result-object v2

    const-string v3, "tabTypeOf(...)"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    const v3, 0xca31d

    invoke-virtual {v0, v3, v1, v2}, Ls/b/p/a/statistic/ProfileDataConstructStatistic;->reportListRequestStart(ILs/b/p/a/statistic/ProfileDataConstructStatistic$RequestType;Ls/b/p/a/statistic/ProfileDataConstructStatistic$TabType;)V

    :cond_2
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p0}, Lsg/bigo/live/community/mediashare/puller/s0;->Z(ZLsg/bigo/live/community/mediashare/puller/s0$b;)Z

    return-void
.end method

.method public onLoginStateChanged(I)V
    .locals 0

    const/4 p1, 0x1

    iput p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->requestTimes:I

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onPause()V

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->hideRecordBubble()V

    return-void
.end method

.method protected onPullUpLoadMore()V
    .locals 4

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onPullUpLoadMore()V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->profileViewModel:Lvideo/like/ozk;

    const/4 v1, 0x0

    if-nez v0, :cond_2

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    instance-of v2, v0, Lsg/bigo/live/user/UserProfileActivity;

    if-eqz v2, :cond_0

    check-cast v0, Lsg/bigo/live/user/UserProfileActivity;

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-nez v0, :cond_1

    return-void

    :cond_1
    invoke-static {v0}, Lvideo/like/ozk$z;->z(Landroidx/fragment/app/FragmentActivity;)Lvideo/like/ozk;

    move-result-object v0

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->profileViewModel:Lvideo/like/ozk;

    :cond_2
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->justWatchLoader:Lvideo/like/sqa;

    if-eqz v0, :cond_4

    invoke-interface {v0}, Lvideo/like/sqa;->y()Z

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_4

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->getPuller()Lsg/bigo/live/community/mediashare/puller/j;

    move-result-object v0

    instance-of v3, v0, Lsg/bigo/live/community/mediashare/puller/i0;

    if-eqz v3, :cond_3

    move-object v1, v0

    check-cast v1, Lsg/bigo/live/community/mediashare/puller/i0;

    :cond_3
    if-eqz v1, :cond_4

    invoke-virtual {v1}, Lsg/bigo/live/community/mediashare/puller/i0;->I0()Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->profileViewModel:Lvideo/like/ozk;

    if-eqz v0, :cond_4

    new-instance v1, Lsg/bigo/live/user/profile/vm/z$h;

    invoke-direct {v1, v2}, Lsg/bigo/live/user/profile/vm/z$h;-><init>(I)V

    invoke-interface {v0, v1}, Lvideo/like/yh;->e9(Lvideo/like/lh;)V

    :cond_4
    return-void
.end method

.method public onRefresh()V
    .locals 5

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->resetJustWatchParams()V

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    invoke-static {}, Lvideo/like/boh;->z()Z

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x2

    invoke-virtual {p0, v0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->showEmptyView(I)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mStatistic:Ls/b/p/a/statistic/ProfileDataConstructStatistic;

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/puller/s0;->s()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mStatistic:Ls/b/p/a/statistic/ProfileDataConstructStatistic;

    invoke-virtual {p0, v1}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->loadState(Z)Ls/b/p/a/statistic/ProfileDataConstructStatistic$RequestType;

    move-result-object v2

    const-string v3, "loadState(...)"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->tabTypeOf()Ls/b/p/a/statistic/ProfileDataConstructStatistic$TabType;

    move-result-object v3

    const-string v4, "tabTypeOf(...)"

    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    const v4, 0xca31d

    invoke-virtual {v0, v4, v2, v3}, Ls/b/p/a/statistic/ProfileDataConstructStatistic;->reportListRequestStart(ILs/b/p/a/statistic/ProfileDataConstructStatistic$RequestType;Ls/b/p/a/statistic/ProfileDataConstructStatistic$TabType;)V

    :cond_2
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {v0, v1, p0}, Lsg/bigo/live/community/mediashare/puller/s0;->Z(ZLsg/bigo/live/community/mediashare/puller/s0$b;)Z

    :goto_0
    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onResume()V

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->checkVideoDraft()V

    return-void
.end method

.method protected onVideoItemsChangedCallBack(ZI)V
    .locals 2

    const/4 p2, 0x1

    iput-boolean p2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->mVideoReturn:Z

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->isTopCountReport:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mProfileHandle:Lvideo/like/n4b;

    if-eqz v0, :cond_0

    iput-boolean p2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->isTopCountReport:Z

    iget-object p2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.UserVideoPuller"

    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, Lsg/bigo/live/community/mediashare/puller/i0;

    invoke-virtual {p2}, Lsg/bigo/live/community/mediashare/puller/i0;->G0()I

    move-result p2

    invoke-interface {v0, p2}, Lvideo/like/n4b;->j0(I)V

    :cond_0
    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->updateJustWatchPullUpLoadStatus()V

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    sput-wide v0, Lvideo/like/m7r;->w:J

    iget-object p2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/puller/s0;->n()Ljava/util/ArrayList;

    move-result-object v0

    const-string v1, "getVideoItems(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2, v0, p1}, Lvideo/like/ueb;->R(Ljava/util/Collection;Z)V

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->updateEmptyViewState()V

    return-void
.end method

.method public onVideoPullSuccess(ZI)V
    .locals 3

    if-nez p2, :cond_0

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->updateJustWatchPullUpLoadStatus()V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {v1}, Lsg/bigo/live/community/mediashare/puller/s0;->n()Ljava/util/ArrayList;

    move-result-object v1

    const-string v2, "getVideoItems(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0, v1, p1}, Lvideo/like/ueb;->R(Ljava/util/Collection;Z)V

    :cond_0
    invoke-super {p0, p1, p2}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onVideoPullSuccess(ZI)V

    invoke-direct {p0, p1, p2}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->justWatchLoadSuccess(ZI)V

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->justWatchLoadIfNeed()V

    return-void
.end method

.method public bridge synthetic onVideoPullSuccess(ZIZ)V
    .locals 0

    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1, p2}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->initObserver()V

    return-void
.end method

.method protected onYYCreate()V
    .locals 3

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onYYCreate()V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {}, Lsg/bigo/core/eventbus/z;->y()Lsg/bigo/core/eventbus/y;

    move-result-object v0

    const-string v1, "action_update_user_live_info"

    const-string v2, "video.like.action.NOTIFY_PAID_VIDEO_PAID"

    filled-new-array {v1, v2}, [Ljava/lang/String;

    move-result-object v1

    check-cast v0, Lsg/bigo/core/eventbus/LocalBus;

    invoke-virtual {v0, p0, v1}, Lsg/bigo/core/eventbus/LocalBus;->x(Lsg/bigo/core/eventbus/y$z;[Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-static {}, Lsg/bigo/core/eventbus/z;->y()Lsg/bigo/core/eventbus/y;

    move-result-object v0

    const-string v1, "video.like.action.LOCAL_EVENT_EFFECT_ONE_DRAFT_CHANGED"

    const-string v2, "video.like.action.LOCAL_EVENT_AI_MAGIC_GEN_CHANGED"

    filled-new-array {v1, v2}, [Ljava/lang/String;

    move-result-object v1

    check-cast v0, Lsg/bigo/core/eventbus/LocalBus;

    invoke-virtual {v0, p0, v1}, Lsg/bigo/core/eventbus/LocalBus;->x(Lsg/bigo/core/eventbus/y$z;[Ljava/lang/String;)V

    :goto_0
    invoke-static {}, Lvideo/like/khq;->w()Lvideo/like/khq;

    move-result-object v0

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0, v1}, Lvideo/like/khq;->e(Lsg/bigo/live/uid/Uid;)Ljava/util/List;

    move-result-object v0

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    if-eqz v1, :cond_1

    if-eqz v0, :cond_1

    check-cast v0, Ljava/util/Collection;

    const/4 v2, 0x1

    invoke-interface {v1, v0, v2}, Lvideo/like/ueb;->R(Ljava/util/Collection;Z)V

    :cond_1
    return-void
.end method

.method public final setJustWatchLoaderAndLoad(Lvideo/like/sqa;)V
    .locals 0
    .param p1    # Lvideo/like/sqa;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    iput-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->justWatchLoader:Lvideo/like/sqa;

    const/4 p1, 0x1

    iput-boolean p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->allowPullUp:Z

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->justWatchLoadIfNeed()V

    return-void
.end method

.method public final setPullUpLoadStatus(I)V
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lvideo/like/ueb;->s(I)V

    :cond_0
    return-void
.end method

.method protected setupCaseHelper()V
    .locals 3

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->setupCaseHelper()V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result v0

    const v1, 0x7f080967

    if-eqz v0, :cond_1

    invoke-static {}, Lsg/bigo/live/user/profile/ProfileConfigHelperKt;->b()Z

    move-result v0

    if-nez v0, :cond_1

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mNewVersion:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUsePromoteTipInstead:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->Q(I)V

    return-void

    :cond_0
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const v2, 0x7f1203e7

    invoke-virtual {v0, v2}, Lvideo/like/ul2;->s(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->r(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const v1, 0x7f1203e2

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->o(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const v1, 0x7f06070c

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->p(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const v1, 0x7f0800f8

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->l(I)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const v2, 0x7f121319

    invoke-virtual {v0, v2}, Lvideo/like/ul2;->s(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->r(I)V

    :goto_0
    return-void
.end method

.method public showEmptyView(I)V
    .locals 2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mNewVersion:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUsePromoteTipInstead:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mCanShowPromoteTip:Z

    if-eqz v0, :cond_0

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->showEmptyPromoteIfNeed()V

    return-void

    :cond_0
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Lvideo/like/ul2;->z(I)V

    :cond_1
    return-void
.end method

.method public final smoothScrollToJustWatchPosition(I)V
    .locals 3

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    if-eqz v0, :cond_1

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    if-eqz v1, :cond_0

    invoke-interface {v1}, Lvideo/like/ueb;->n()I

    move-result v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    add-int/2addr p1, v1

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v1

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, Lvideo/like/eei;->e(Landroid/content/Context;)I

    move-result v2

    mul-int/lit8 v2, v2, 0x4

    div-int/lit8 v2, v2, 0x9

    sub-int/2addr v1, v2

    div-int/lit8 v1, v1, 0x2

    invoke-static {v0, p1, v1}, Lvideo/like/rvl;->v(Landroidx/recyclerview/widget/RecyclerView;II)V

    :cond_1
    return-void
.end method

.method protected updateEmptyViewState()V
    .locals 2

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->isEmptyExceptPlaceHolder()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result v0

    invoke-static {v0}, Lvideo/like/ywk;->w(Z)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->hideEmptyView()V

    goto :goto_0

    :cond_0
    const/16 v0, 0xe

    invoke-virtual {p0, v0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->showEmptyView(I)V

    goto :goto_0

    :cond_1
    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUsePromoteTipInstead:Z

    if-eqz v0, :cond_2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    invoke-interface {v0}, Lvideo/like/ueb;->S()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    invoke-interface {v0}, Lvideo/like/ueb;->getCount()I

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mRecyclerView:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->showEmptyPromoteIfNeed()V

    goto :goto_0

    :cond_2
    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->hideEmptyView()V

    :goto_0
    return-void
.end method
~~~

### smali_classes7/sg/bigo/live/community/mediashare/personalpage/UserSuperFollowVideosListFragment.smali
~~~smali
.class public final Lsg/bigo/live/community/mediashare/personalpage/UserSuperFollowVideosListFragment;
.super Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsg/bigo/live/community/mediashare/personalpage/UserSuperFollowVideosListFragment$z;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
.end annotation


# static fields
.field public static final Companion:Lsg/bigo/live/community/mediashare/personalpage/UserSuperFollowVideosListFragment$z;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private static final TAG:Ljava/lang/String; = "UserSuperFollowVideosListFragment"
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lsg/bigo/live/community/mediashare/personalpage/UserSuperFollowVideosListFragment$z;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lsg/bigo/live/community/mediashare/personalpage/UserSuperFollowVideosListFragment$z;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lsg/bigo/live/community/mediashare/personalpage/UserSuperFollowVideosListFragment;->Companion:Lsg/bigo/live/community/mediashare/personalpage/UserSuperFollowVideosListFragment$z;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;-><init>()V

    return-void
.end method


# virtual methods
.method protected initArguments(Landroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/os/Bundle;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    return-void
.end method

.method protected initOnCreateView(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    return-void
.end method

.method protected initPuller()Lsg/bigo/live/community/mediashare/puller/j;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lsg/bigo/live/community/mediashare/puller/j<",
            "Lm/x/common/pdata/VideoPost;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUserVideoDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    const/16 v1, 0x2d

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.PostPuller<*>"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/j;

    move-object v1, v0

    check-cast v1, Lsg/bigo/live/community/mediashare/puller/g0;

    iget-object v2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    const-string v3, "mUid"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Lsg/bigo/live/community/mediashare/puller/g0;->t0(Lsg/bigo/live/uid/Uid;)V

    return-object v0
.end method

.method protected onVideoItemsChangedCallBack(ZI)V
    .locals 2

    iget-object p2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/puller/s0;->n()Ljava/util/ArrayList;

    move-result-object v0

    const-string v1, "getVideoItems(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2, v0, p1}, Lvideo/like/ueb;->R(Ljava/util/Collection;Z)V

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserSuperFollowVideosListFragment;->updateEmptyViewState()V

    return-void
.end method

.method public bridge synthetic onVideoPullSuccess(ZIZ)V
    .locals 0

    return-void
.end method

.method protected setupCaseHelper()V
    .locals 2

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->setupCaseHelper()V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const v1, 0x7f121633

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->s(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const v1, 0x7f081950

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->r(I)V

    return-void
.end method

.method public showEmptyView(I)V
    .locals 1

    invoke-super {p0, p1}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->showEmptyView(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mNewVersion:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUsePromoteTipInstead:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mCanShowPromoteTip:Z

    if-eqz v0, :cond_0

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Lvideo/like/ul2;->Q(I)V

    return-void

    :cond_0
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Lvideo/like/ul2;->z(I)V

    :cond_1
    return-void
.end method

.method protected updateEmptyViewState()V
    .locals 2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    const-string v1, "mListAdapter"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lvideo/like/veb;->z(Lvideo/like/ueb;)Landroidx/recyclerview/widget/RecyclerView$Adapter;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->getItemCount()I

    move-result v0

    if-nez v0, :cond_0

    const/16 v0, 0xe

    invoke-virtual {p0, v0}, Lsg/bigo/live/community/mediashare/personalpage/UserSuperFollowVideosListFragment;->showEmptyView(I)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->hideEmptyView()V

    :goto_0
    return-void
.end method
~~~

### smali_classes7/sg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment.smali
~~~smali
.class public final Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;
.super Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment$z;,
        Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment$y;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
.end annotation


# static fields
.field public static final Companion:Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment$z;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private static final TAG:Ljava/lang/String; = "UserLikeVideosListFragment"
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field private mHasLikeVideo:Z

.field private mLikeListVisibility:B

.field private mLikeListVisibilityLoadedListener:Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment$y;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment$z;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment$z;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;->Companion:Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment$z;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;-><init>()V

    return-void
.end method

.method public static synthetic O0(Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;BZ)V
    .locals 0

    invoke-static {p0, p1, p2}, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;->initPuller$lambda$0(Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;BZ)V

    return-void
.end method

.method private static final initPuller$lambda$0(Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;BZ)V
    .locals 1

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    iput-boolean p2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;->mHasLikeVideo:Z

    iput-byte p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;->mLikeListVisibility:B

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    if-eqz p1, :cond_1

    if-eqz p2, :cond_0

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {p1}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result p1

    if-nez p1, :cond_0

    iget-object p0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const p1, 0x7f120a5c

    invoke-virtual {p0, p1}, Lvideo/like/ul2;->s(I)V

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const p2, 0x7f1203d8

    invoke-virtual {p1, p2}, Lvideo/like/ul2;->s(I)V

    iget-object p0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const p1, 0x7f08194f

    invoke-virtual {p0, p1}, Lvideo/like/ul2;->r(I)V

    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method protected initArguments(Landroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/os/Bundle;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    return-void
.end method

.method protected initOnCreateView(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    return-void
.end method

.method protected initPuller()Lsg/bigo/live/community/mediashare/puller/j;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lsg/bigo/live/community/mediashare/puller/j<",
            "Lm/x/common/pdata/VideoPost;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUserVideoDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    const/16 v1, 0x18

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.PostPuller<*>"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/j;

    move-object v1, v0

    check-cast v1, Lsg/bigo/live/community/mediashare/puller/e0;

    iget-object v2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v1, v2}, Lsg/bigo/live/community/mediashare/puller/e0;->x0(Lsg/bigo/live/uid/Uid;)V

    new-instance v2, Lvideo/like/oeg;

    const/4 v3, 0x3

    invoke-direct {v2, p0, v3}, Lvideo/like/oeg;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v1, v2}, Lsg/bigo/live/community/mediashare/puller/e0;->w0(Lvideo/like/oeg;)V

    return-object v0
.end method

.method public onBusEvent(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 6
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    invoke-super {p0, p1, p2}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onBusEvent(Ljava/lang/String;Landroid/os/Bundle;)V

    const-string v0, "action_relationship_changed"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    if-eqz p2, :cond_3

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {p1}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    iget-boolean p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;->mHasLikeVideo:Z

    if-eqz p1, :cond_9

    iget-byte p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;->mLikeListVisibility:B

    const/4 v0, 0x1

    if-ne p1, v0, :cond_9

    const-string p1, "key_relationship_old"

    invoke-virtual {p2, p1}, Landroid/os/Bundle;->getByte(Ljava/lang/String;)B

    move-result p1

    const-string v1, "key_relationship_new"

    invoke-virtual {p2, v1}, Landroid/os/Bundle;->getByte(Ljava/lang/String;)B

    move-result p2

    if-eq p1, v0, :cond_1

    if-eq p2, v0, :cond_2

    :cond_1
    if-ne p1, v0, :cond_9

    if-eq p2, v0, :cond_9

    :cond_2
    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onRefresh()V

    goto :goto_2

    :cond_3
    :goto_0
    return-void

    :cond_4
    const-string v0, "video.like.action.NOTIFY_KANKAN_VIDEO_LIKE_CHANGED"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    if-nez p2, :cond_5

    return-void

    :cond_5
    const-string p1, "key_like_id"

    const-wide/16 v0, 0x0

    invoke-virtual {p2, p1, v0, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    move-result-wide v2

    const-string p1, "key_video_id"

    invoke-virtual {p2, p1, v0, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    move-result-wide v4

    const-string p1, "key_video_post"

    invoke-virtual {p2, p1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/yy/sdk/protocol/garble/DataStructWrapper;

    if-eqz p1, :cond_6

    invoke-virtual {p1}, Lcom/yy/sdk/protocol/garble/DataStructWrapper;->getDataStruct()Lvideo/like/f5n;

    move-result-object p2

    if-eqz p2, :cond_6

    invoke-virtual {p1}, Lcom/yy/sdk/protocol/garble/DataStructWrapper;->getDataStruct()Lvideo/like/f5n;

    move-result-object p1

    goto :goto_1

    :cond_6
    const/4 p1, 0x0

    :goto_1
    check-cast p1, Lm/x/common/pdata/VideoPost;

    cmp-long p2, v2, v0

    if-eqz p2, :cond_7

    if-eqz p1, :cond_9

    iget-object p2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {p2, p1}, Lsg/bigo/live/community/mediashare/puller/j;->r0(Lm/x/common/pdata/VideoPost;)V

    goto :goto_2

    :cond_7
    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {p1, v4, v5}, Lsg/bigo/live/community/mediashare/puller/j;->d0(J)V

    goto :goto_2

    :cond_8
    const-string p2, "video.like.action.NOTIFY_PAID_VIDEO_PAID"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_9

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->refreshWhenResume()V

    :cond_9
    :goto_2
    return-void
.end method

.method public onDestroy()V
    .locals 2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    instance-of v1, v0, Lsg/bigo/live/community/mediashare/puller/e0;

    if-eqz v1, :cond_0

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.UserLikePuller"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/e0;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lsg/bigo/live/community/mediashare/puller/e0;->w0(Lvideo/like/oeg;)V

    :cond_0
    invoke-static {}, Lsg/bigo/core/eventbus/z;->y()Lsg/bigo/core/eventbus/y;

    move-result-object v0

    check-cast v0, Lsg/bigo/core/eventbus/LocalBus;

    invoke-virtual {v0, p0}, Lsg/bigo/core/eventbus/LocalBus;->u(Lsg/bigo/core/eventbus/y$z;)V

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onDestroy()V

    return-void
.end method

.method protected onVideoItemsChangedCallBack(ZI)V
    .locals 2

    iget-object p2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/puller/s0;->n()Ljava/util/ArrayList;

    move-result-object v0

    const-string v1, "getVideoItems(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2, v0, p1}, Lvideo/like/ueb;->R(Ljava/util/Collection;Z)V

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;->updateEmptyViewState()V

    return-void
.end method

.method public bridge synthetic onVideoPullSuccess(ZIZ)V
    .locals 0

    return-void
.end method

.method protected onYYCreate()V
    .locals 3

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onYYCreate()V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {}, Lsg/bigo/core/eventbus/z;->y()Lsg/bigo/core/eventbus/y;

    move-result-object v0

    const-string v1, "action_relationship_changed"

    const-string v2, "video.like.action.NOTIFY_PAID_VIDEO_PAID"

    filled-new-array {v1, v2}, [Ljava/lang/String;

    move-result-object v1

    check-cast v0, Lsg/bigo/core/eventbus/LocalBus;

    invoke-virtual {v0, p0, v1}, Lsg/bigo/core/eventbus/LocalBus;->x(Lsg/bigo/core/eventbus/y$z;[Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public final setOnLikeListStatusLoadedListener(Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment$y;)V
    .locals 1
    .param p1    # Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment$y;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    const-string v0, "listener"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method protected setupCaseHelper()V
    .locals 3

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->setupCaseHelper()V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result v0

    const v1, 0x7f08194f

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const v2, 0x7f120405

    invoke-virtual {v0, v2}, Lvideo/like/ul2;->s(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->r(I)V

    goto :goto_0

    :cond_0
    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;->mHasLikeVideo:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const v1, 0x7f120a5c

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->s(I)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const v2, 0x7f1203d8

    invoke-virtual {v0, v2}, Lvideo/like/ul2;->s(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    invoke-virtual {v0, v1}, Lvideo/like/ul2;->r(I)V

    :goto_0
    return-void
.end method

.method public showAccountDeletedView()V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;->mHasLikeVideo:Z

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->showAccountDeletedView()V

    return-void
.end method

.method public showEmptyView(I)V
    .locals 1

    invoke-super {p0, p1}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->showEmptyView(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0}, Lsg/bigo/live/uid/Uid;->isMyself()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mNewVersion:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUsePromoteTipInstead:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mCanShowPromoteTip:Z

    if-eqz v0, :cond_0

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Lvideo/like/ul2;->Q(I)V

    return-void

    :cond_0
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->caseHelper:Lvideo/like/ul2;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Lvideo/like/ul2;->z(I)V

    :cond_1
    return-void
.end method

.method protected updateEmptyViewState()V
    .locals 2

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    const-string v1, "mListAdapter"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lvideo/like/veb;->z(Lvideo/like/ueb;)Landroidx/recyclerview/widget/RecyclerView$Adapter;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->getItemCount()I

    move-result v0

    if-nez v0, :cond_0

    const/16 v0, 0xe

    invoke-virtual {p0, v0}, Lsg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment;->showEmptyView(I)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->hideEmptyView()V

    :goto_0
    return-void
.end method
~~~

## Every caller of puller factory s0.g

### smali_classes23/video/like/v0r.smali
~~~smali
...

    move-object/from16 v23, v11

    move-object v4, v15

    move-object v5, v4

    goto :goto_4

    :cond_6
    invoke-static {}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->P()I

    move-result v5

    invoke-static {v5, v4}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->o(II)Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v5

    invoke-virtual {v5, v2}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->q0(Z)V

    invoke-virtual {v5}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v6

    invoke-static {v6, v4}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v4

    instance-of v6, v4, Lsg/bigo/live/community/mediashare/puller/HotSpotPolyPuller;

    if-eqz v6, :cond_7

    move-object v6, v4

    check-cast v6, Lsg/bigo/live/community/mediashare/puller/HotSpotPolyPuller;

    invoke-virtual/range {p0 .. p0}, Lvideo/like/nc1;->h()Lvideo/like/bxd;

    move-result-object v13

    invoke-static {v13}, Lsg/bigo/live/community/mediashare/detail/viewmodel/n$z;->z(Lvideo/like/bxd;)Lsg/bigo/live/community/mediashare/detail/viewmodel/VideoDetailViewModelImpl;

    move-result-object v13

    move-object/from16 v23, v11

    invoke-virtual {v13}, Lsg/bigo/live/community/mediashare/detail/viewmodel/VideoDetailViewModelImpl;->E1()J

    move-result-wide v10

    invoke-virtual {v6, v10, v11}, Lsg/bigo/live/community/mediashare/puller/HotSpotPolyPuller;->G0(J)V

    goto :goto_3

    :cond_7
    move-object/from16 v23, v11

    :goto_3
    invoke-virtual {v5}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v6

    invoke-virtual {v1, v3, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    goto :goto_4

    :cond_8
    move-object/from16 v23, v11

    invoke-static {}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->P()I

    move-result v4

    invoke-static {v4, v5}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->o(II)Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v4

    invoke-virtual {v4, v2}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->q0(Z)V

    invoke-virtual {v4}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v6

    invoke-static {v6, v5}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v5

    instance-of v6, v5, Lsg/bigo/live/community/mediashare/puller/a0;

    if-eqz v6, :cond_9

    move-object v6, v5

    check-cast v6, Lsg/bigo/live/community/mediashare/puller/a0;

    invoke-virtual/range {p0 .. p0}, Lvideo/like/nc1;->h()Lvideo/like/bxd;

    move-result-object v10

    invoke-static {v10}, Lsg/bigo/live/community/mediashare/detail/viewmodel/n$z;->z(Lvideo/like/bxd;)Lsg/bigo/live/community/mediashare/detail/viewmodel/VideoDetailViewModelImpl;

    move-result-object v10

    invoke-virtual {v10}, Lsg/bigo/live/community/mediashare/detail/viewmodel/VideoDetailViewModelImpl;->E1()J

    move-result-wide v10

    invoke-virtual {v6, v10, v11}, Lsg/bigo/live/community/mediashare/puller/z;->u0(J)V

    :cond_9
    move-object/from16 v24, v5

    move-object v5, v4

    move-object/from16 v4, v24

    :goto_4
    if-eqz v5, :cond_a

    invoke-virtual {v5}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v5

~~~

### smali_classes25/sg/bigo/live/search/video/VideoSearchFragment.smali
~~~smali
...

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lsg/bigo/live/search/video/VideoSearchFragment;->dataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {p1, p0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->c(Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource$y;)V

    iget-object p1, p0, Lsg/bigo/live/search/video/VideoSearchFragment;->dataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    const/4 v1, 0x0

    if-nez p1, :cond_0

    const-string p1, "dataSource"

    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object p1, v1

    :cond_0
    invoke-virtual {p1}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result p1

    invoke-static {p1, v0}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.VideoSearchPuller"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lsg/bigo/live/community/mediashare/puller/a1;

    iput-object p1, p0, Lsg/bigo/live/search/video/VideoSearchFragment;->videoPuller:Lsg/bigo/live/community/mediashare/puller/a1;

    if-nez p1, :cond_1

    const-string p1, "videoPuller"

    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object p1, v1

    :cond_1
    iget-object v0, p0, Lsg/bigo/live/search/video/VideoSearchFragment;->viewModel:Lvideo/like/mdr;

    if-nez v0, :cond_2

    const-string v0, "viewModel"

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    move-object v1, v0

    :goto_0
    invoke-virtual {p1, v1}, Lsg/bigo/live/community/mediashare/puller/a1;->y0(Lvideo/like/cgb;)V

    :try_start_0
    invoke-static {}, Lsg/bigo/core/eventbus/z;->y()Lsg/bigo/core/eventbus/y;

~~~

### smali_classes36/sg/bigo/videohistory/page/list/VideoHistoryListRepository.smali
~~~smali
...
    iput-object v0, p0, Lsg/bigo/videohistory/page/list/VideoHistoryListRepository;->y:Lsg/bigo/videohistory/page/list/VideoHistoryListRepository$y;

    invoke-direct {p0}, Lsg/bigo/videohistory/page/list/VideoHistoryListRepository;->w()Lsg/bigo/videohistory/page/puller/VideoHistoryPuller;

    move-result-object v1

    invoke-virtual {v1, v0}, Lsg/bigo/live/community/mediashare/puller/s0;->x(Lsg/bigo/live/community/mediashare/puller/s0$u;)V

    return-void
.end method

.method private final w()Lsg/bigo/videohistory/page/puller/VideoHistoryPuller;
    .locals 2

    invoke-virtual {p0}, Lsg/bigo/videohistory/page/list/VideoHistoryListRepository;->y()Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v0

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    const/16 v1, 0x31

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type sg.bigo.videohistory.page.puller.VideoHistoryPuller"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/videohistory/page/puller/VideoHistoryPuller;

    return-object v0
.end method

.method public static final synthetic z(Lsg/bigo/videohistory/page/list/VideoHistoryListRepository;)Lsg/bigo/videohistory/page/puller/VideoHistoryPuller;
    .locals 0

    invoke-direct {p0}, Lsg/bigo/videohistory/page/list/VideoHistoryListRepository;->w()Lsg/bigo/videohistory/page/puller/VideoHistoryPuller;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final v(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lvideo/like/wb2<",
            "+",
            "Ljava/util/List<",
            "Lvideo/like/a5r;",
~~~

### smali_classes6/sg/bigo/live/user/profile/repost/ProfileRepostsTabFragment.smali
~~~smali
...
.end method

.method protected initPuller()Lsg/bigo/live/community/mediashare/puller/j;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lsg/bigo/live/community/mediashare/puller/j<",
            "Lm/x/common/pdata/VideoPost;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUserVideoDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    const/16 v1, 0x32

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.user.profile.repost.RepostVideoPuller"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/live/user/profile/repost/RepostVideoPuller;

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    const-string v2, "mUid"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lsg/bigo/live/user/profile/repost/RepostVideoPuller;->z0(Lsg/bigo/live/uid/Uid;)V

    return-object v0
.end method

.method public onBusEvent(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 7
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    invoke-super {p0, p1, p2}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onBusEvent(Ljava/lang/String;Landroid/os/Bundle;)V

    const-string v0, ".action.NOTIFY_RECOMMEND_TO_FRIEND_ACTION"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

~~~

### smali_classes6/sg/bigo/live/user/profile/favorite/video/UserFavouriteVideosListFragment.smali
~~~smali
...
.end method

.method protected initPuller()Lsg/bigo/live/community/mediashare/puller/j;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lsg/bigo/live/community/mediashare/puller/j<",
            "Lm/x/common/pdata/VideoPost;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUserVideoDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    const/16 v1, 0x2e

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.user.profile.favorite.video.FavouriteVideoPuller"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/live/user/profile/favorite/video/FavouriteVideoPuller;

    return-object v0
.end method

.method public onBusEvent(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 7
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    invoke-super {p0, p1, p2}, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->onBusEvent(Ljava/lang/String;Landroid/os/Bundle;)V

    const-string v0, "video.like.action.NOTIFY_FAVORITES_VIDEO_CHANGE"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_8

    const/4 p1, 0x0

    if-eqz p2, :cond_0

    const-string v0, "key_favorites_video_change_post_id"

~~~

### smali_classes7/video/like/fzq.smali
~~~smali
...

    move-object v5, v6

    move-object v7, v5

    goto :goto_a

    :cond_20
    invoke-static {}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->P()I

    move-result v5

    invoke-static {v5, v12}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->o(II)Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v5

    invoke-virtual {v5, v3}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->q0(Z)V

    invoke-virtual {v4, v7, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    invoke-virtual {v5}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v7

    invoke-static {v7, v12}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v7

    instance-of v12, v7, Lsg/bigo/live/community/mediashare/detail/recommend/RepostFeedPuller;

    if-eqz v12, :cond_23

    move-object v12, v7

    check-cast v12, Lsg/bigo/live/community/mediashare/detail/recommend/RepostFeedPuller;

    iget-wide v13, v2, Lsg/bigo/live/community/mediashare/detail/utils/VideoDetailBean;->u:J

    invoke-virtual {v12, v13, v14}, Lsg/bigo/live/community/mediashare/detail/recommend/RepostFeedPuller;->B0(J)V

    goto :goto_a

    :cond_21
    invoke-static {}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->P()I

    move-result v5

    invoke-static {v5, v12}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->o(II)Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v5

    invoke-virtual {v5, v3}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->q0(Z)V

    invoke-virtual {v4, v7, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    invoke-virtual {v5}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v7

    invoke-static {v7, v12}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v7

    instance-of v12, v7, Lsg/bigo/live/community/mediashare/puller/HotSpotPolyPuller;

    if-eqz v12, :cond_23

    move-object v12, v7

    check-cast v12, Lsg/bigo/live/community/mediashare/puller/HotSpotPolyPuller;

    iget-wide v13, v2, Lsg/bigo/live/community/mediashare/detail/utils/VideoDetailBean;->s:J

    invoke-virtual {v12, v13, v14}, Lsg/bigo/live/community/mediashare/puller/HotSpotPolyPuller;->G0(J)V

    goto :goto_a

    :cond_22
    invoke-static {}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->P()I

    move-result v5

    invoke-static {v5, v14}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->o(II)Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v5

    invoke-virtual {v5, v3}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->q0(Z)V

    invoke-virtual {v4, v7, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    invoke-virtual {v5}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v7

    invoke-static {v7, v14}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v7

    instance-of v12, v7, Lsg/bigo/live/community/mediashare/puller/a0;

    if-eqz v12, :cond_23

    move-object v12, v7

    check-cast v12, Lsg/bigo/live/community/mediashare/puller/a0;

    iget-wide v13, v2, Lsg/bigo/live/community/mediashare/detail/utils/VideoDetailBean;->s:J

    invoke-virtual {v12, v13, v14}, Lsg/bigo/live/community/mediashare/puller/z;->u0(J)V

    :cond_23
    :goto_a
    if-eqz v7, :cond_31

    invoke-virtual {v7, v3, v6}, Lsg/bigo/live/community/mediashare/puller/s0;->X(ZLsg/bigo/live/community/mediashare/puller/s0$b;)V

    goto/16 :goto_13

    :pswitch_3
    invoke-static {}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->P()I

    move-result v5

    invoke-static {v5, v12}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->o(II)Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v5

    invoke-virtual {v5, v10, v11}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n0(J)Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource$DetailData;

    goto/16 :goto_13

    :pswitch_4
    invoke-static {}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->P()I

...
    move v12, v7

    if-ne v7, v5, :cond_25

    iget-wide v6, v2, Lsg/bigo/live/community/mediashare/detail/utils/VideoDetailBean;->E:J

    cmp-long v16, v6, v8

    if-eqz v16, :cond_25

    invoke-static {}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->P()I

    move-result v6

    invoke-static {v6, v5}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->o(II)Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v6

    invoke-virtual {v6, v3}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->q0(Z)V

    invoke-virtual {v6}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v7

    invoke-static {v7, v5}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v5

    instance-of v7, v5, Lsg/bigo/live/community/mediashare/puller/i0;

    if-eqz v7, :cond_24

    check-cast v5, Lsg/bigo/live/community/mediashare/puller/i0;

    sget-object v7, Lsg/bigo/live/uid/Uid;->Companion:Lsg/bigo/live/uid/Uid$y;

    iget-wide v8, v2, Lsg/bigo/live/community/mediashare/detail/utils/VideoDetailBean;->E:J

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v8, v9}, Lsg/bigo/live/uid/Uid$y;->y(J)Lsg/bigo/live/uid/Uid;

    move-result-object v7

    invoke-virtual {v5, v7}, Lsg/bigo/live/community/mediashare/puller/i0;->L0(Lsg/bigo/live/uid/Uid;)V

    :goto_b
    const/4 v5, 0x1

    goto/16 :goto_e

    :cond_24
    const/4 v5, 0x0

    goto/16 :goto_e

    :cond_25
    if-ne v12, v14, :cond_26

    invoke-static {}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->P()I

    move-result v5

    invoke-static {v5, v14}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->o(II)Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v6

    invoke-virtual {v6, v3}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->q0(Z)V

    invoke-virtual {v6}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v5

    invoke-static {v5, v14}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v5

    instance-of v7, v5, Lsg/bigo/live/community/mediashare/puller/a0;

    if-eqz v7, :cond_24

    check-cast v5, Lsg/bigo/live/community/mediashare/puller/a0;

    iget-wide v7, v2, Lsg/bigo/live/community/mediashare/detail/utils/VideoDetailBean;->s:J

    invoke-virtual {v5, v7, v8}, Lsg/bigo/live/community/mediashare/puller/z;->u0(J)V

    goto :goto_b

    :cond_26
    const/16 v5, 0x1f

    if-eq v12, v5, :cond_28

    const/16 v5, 0x22

    if-eq v12, v5, :cond_28

    if-ne v12, v3, :cond_27

    goto :goto_c

    :cond_27
    const/4 v5, 0x0

    const/4 v6, 0x0

    goto :goto_e

    :cond_28
    :goto_c
    const-string v5, "get(...)"

...

    invoke-static {v7, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_d

    :cond_29
    invoke-static {}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->P()I

    move-result v6

    iget v7, v2, Lsg/bigo/live/community/mediashare/detail/utils/VideoDetailBean;->D:I

    invoke-static {v6, v7}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->o(II)Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v6

    invoke-virtual {v6, v3}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->q0(Z)V

    invoke-virtual {v6}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v7

    iget v8, v2, Lsg/bigo/live/community/mediashare/detail/utils/VideoDetailBean;->D:I

    invoke-static {v7, v8}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v7

    invoke-static {v7, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_d
    instance-of v5, v7, Lsg/bigo/live/community/mediashare/puller/x;

    if-eqz v5, :cond_2a

    new-instance v5, Lsg/bigo/live/explore/news/NewsRecorder;

    iget-wide v8, v2, Lsg/bigo/live/community/mediashare/detail/utils/VideoDetailBean;->s:J

    invoke-direct {v5, v8, v9}, Lsg/bigo/live/explore/news/NewsRecorder;-><init>(J)V

    invoke-static {v5}, Lsg/bigo/live/explore/news/e;->z(Lsg/bigo/live/explore/news/NewsRecorder;)Lsg/bigo/live/explore/news/d;

    move-result-object v5

    check-cast v7, Lsg/bigo/live/community/mediashare/puller/x;

    iget-wide v8, v2, Lsg/bigo/live/community/mediashare/detail/utils/VideoDetailBean;->s:J

    invoke-virtual {v7, v8, v9}, Lsg/bigo/live/community/mediashare/puller/x;->A0(J)V

    invoke-virtual {v7, v5}, Lsg/bigo/live/community/mediashare/puller/x;->C0(Lsg/bigo/live/explore/news/d;)V

    goto :goto_b

    :cond_2a
    instance-of v5, v7, Lsg/bigo/live/community/mediashare/puller/d0;

    if-eqz v5, :cond_24

    check-cast v7, Lsg/bigo/live/community/mediashare/puller/d0;

    iget-wide v8, v2, Lsg/bigo/live/community/mediashare/detail/utils/VideoDetailBean;->s:J

...
    iget v6, v2, Lsg/bigo/live/community/mediashare/detail/utils/VideoDetailBean;->D:I

    if-ne v6, v5, :cond_30

    iget-wide v6, v2, Lsg/bigo/live/community/mediashare/detail/utils/VideoDetailBean;->E:J

    const-wide/16 v8, 0x0

    cmp-long v12, v6, v8

    if-eqz v12, :cond_30

    iget v6, v2, Lsg/bigo/live/community/mediashare/detail/utils/VideoDetailBean;->a:I

    invoke-static {v6, v5}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->o(II)Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v6

    invoke-virtual {v6, v3}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->q0(Z)V

    invoke-virtual {v6}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v7

    invoke-static {v7, v5}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v5

    instance-of v7, v5, Lsg/bigo/live/community/mediashare/puller/i0;

    if-eqz v7, :cond_2e

    check-cast v5, Lsg/bigo/live/community/mediashare/puller/i0;

    sget-object v7, Lsg/bigo/live/uid/Uid;->Companion:Lsg/bigo/live/uid/Uid$y;

    iget-wide v8, v2, Lsg/bigo/live/community/mediashare/detail/utils/VideoDetailBean;->E:J

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v8, v9}, Lsg/bigo/live/uid/Uid$y;->y(J)Lsg/bigo/live/uid/Uid;

    move-result-object v7

    invoke-virtual {v5, v7}, Lsg/bigo/live/community/mediashare/puller/i0;->L0(Lsg/bigo/live/uid/Uid;)V

    :cond_2e
    :goto_10
    move-object v5, v6

    goto :goto_13

    :pswitch_7
    const-class v5, Lvideo/like/z9a;

    invoke-static {v5}, Lvideo/like/gw1;->y(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lvideo/like/z9a;

    if-eqz v5, :cond_2f

    invoke-interface {v5, v3}, Lvideo/like/z9a;->J(Z)Lvideo/like/s5;
~~~

### smali_classes7/video/like/ic7.smali
~~~smali
...

    if-eq p1, v2, :cond_2

    const/16 v2, 0x8

    if-ne p1, v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->P()I

    move-result p1

    const/16 v2, 0x22

    invoke-static {p1, v2}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->o(II)Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object p1

    invoke-virtual {p1}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v4

    invoke-static {v4, v2}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v2

    check-cast v2, Lsg/bigo/live/community/mediashare/puller/z;

    instance-of v4, v2, Lsg/bigo/live/community/mediashare/puller/a0;

    if-eqz v4, :cond_1

    move-object v4, v2

    check-cast v4, Lsg/bigo/live/community/mediashare/puller/a0;

    invoke-virtual {v4, v3}, Lsg/bigo/live/community/mediashare/puller/a0;->y0(Z)V

    goto :goto_1

    :cond_1
    instance-of v4, v2, Lsg/bigo/live/community/mediashare/puller/d0;

    if-eqz v4, :cond_3

    move-object v4, v2

    check-cast v4, Lsg/bigo/live/community/mediashare/puller/d0;

    invoke-virtual {v4, v3}, Lsg/bigo/live/community/mediashare/puller/d0;->y0(Z)V

    goto :goto_1

    :cond_2
    :goto_0
    invoke-static {}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->P()I

    move-result v2

    const/16 v4, 0x1b

    invoke-static {v2, v4}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->o(II)Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v2

    invoke-virtual {v2}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v5

    invoke-static {v5, v4}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v4

    check-cast v4, Lsg/bigo/live/community/mediashare/puller/i;

    invoke-virtual {v4, v3}, Lsg/bigo/live/community/mediashare/puller/i;->z0(Z)V

    invoke-virtual {v4, p1}, Lsg/bigo/live/community/mediashare/puller/i;->B0(I)V

    move-object p1, v2

    move-object v2, v4

    :cond_3
    :goto_1
    invoke-virtual {v2}, Lsg/bigo/live/community/mediashare/puller/z;->v0()V

    invoke-virtual {v2, p2, p3}, Lsg/bigo/live/community/mediashare/puller/z;->u0(J)V

    iget-object v3, p0, Lvideo/like/ic7;->y:Ljava/util/Map;

    if-eqz v3, :cond_4

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_4

    invoke-virtual {v2}, Lsg/bigo/live/community/mediashare/puller/s0;->j()Ljava/util/ArrayList;

    move-result-object v3

    iget-object v4, p0, Lvideo/like/ic7;->y:Ljava/util/Map;

~~~

### smali_classes7/sg/bigo/live/list/follow/visitormode/ContactFollowFragment.smali
~~~smali
...
    const/16 v1, 0x17

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->o(II)Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v0

    iput-object v0, p0, Lsg/bigo/live/list/follow/visitormode/ContactFollowFragment;->userVideoDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    new-instance v2, Ljava/util/HashSet;

    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    iput-object v2, p0, Lsg/bigo/live/list/follow/visitormode/ContactFollowFragment;->exposedContactFriends:Ljava/util/HashSet;

    new-instance v2, Lsg/bigo/live/list/follow/visitormode/ContactFollowFragment$x;

    invoke-direct {v2, p0}, Lsg/bigo/live/list/follow/visitormode/ContactFollowFragment$x;-><init>(Lsg/bigo/live/list/follow/visitormode/ContactFollowFragment;)V

    iput-object v2, p0, Lsg/bigo/live/list/follow/visitormode/ContactFollowFragment;->dataLoader:Lsg/bigo/live/list/follow/visitormode/ContactFollowFragment$x;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.PostPuller<*>"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/j;

    new-instance v0, Lvideo/like/zo3;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lvideo/like/zo3;-><init>(Landroidx/fragment/app/Fragment;I)V

    iput-object v0, p0, Lsg/bigo/live/list/follow/visitormode/ContactFollowFragment;->markPageStayTask:Ljava/lang/Runnable;

    return-void
.end method

.method public static synthetic C(Lsg/bigo/live/list/follow/visitormode/ContactFollowFragment;Lsg/bigo/live/list/follow/visitormode/ContactFollowViewModel;Ljava/util/ArrayList;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lsg/bigo/live/list/follow/visitormode/ContactFollowFragment;->bindLiveData$lambda$7(Lsg/bigo/live/list/follow/visitormode/ContactFollowFragment;Lsg/bigo/live/list/follow/visitormode/ContactFollowViewModel;Ljava/util/ArrayList;)V

    return-void
.end method

.method public static synthetic H(Lsg/bigo/live/list/follow/visitormode/ContactFollowFragment;Ljava/lang/Integer;)V
    .locals 0

    invoke-static {p0, p1}, Lsg/bigo/live/list/follow/visitormode/ContactFollowFragment;->observeTopSpaceChange$lambda$4(Lsg/bigo/live/list/follow/visitormode/ContactFollowFragment;Ljava/lang/Integer;)V

    return-void
.end method

.method public static synthetic S(Lsg/bigo/live/list/follow/visitormode/ContactFollowFragment;Lsg/bigo/live/list/follow/visitormode/ContactFollowViewModel;Lkotlin/Pair;)V
    .locals 0

~~~

### smali_classes7/sg/bigo/live/list/follow/viewholders/RecomInterestUserViewHolder$puller$2.smali
~~~smali
...
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lsg/bigo/live/community/mediashare/puller/j<",
            "*>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    iget-object v0, p0, Lsg/bigo/live/list/follow/viewholders/RecomInterestUserViewHolder$puller$2;->this$0:Lsg/bigo/live/list/follow/viewholders/RecomInterestUserViewHolder;

    invoke-static {v0}, Lsg/bigo/live/list/follow/viewholders/RecomInterestUserViewHolder;->T(Lsg/bigo/live/list/follow/viewholders/RecomInterestUserViewHolder;)Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v0

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    const/16 v1, 0x17

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.PostPuller<*>"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/j;

    return-object v0
.end method
~~~

### smali_classes7/sg/bigo/live/follow/vm/FollowUserVideoListViewModelImpl.smali
~~~smali
...
    invoke-interface {v2}, Lvideo/like/kqd;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource$y;

    invoke-virtual {v0, v2}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->c(Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource$y;)V

    iget-object v2, p0, Lsg/bigo/live/follow/vm/FollowUserVideoListViewModelImpl;->x:Lvideo/like/ueh;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v2, v3}, Lvideo/like/ueh;->setValue(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v2

    invoke-static {v2, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.UserVideoPuller"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Lsg/bigo/live/community/mediashare/puller/i0;

    sget-object v2, Lsg/bigo/live/uid/Uid;->Companion:Lsg/bigo/live/uid/Uid$y;

    check-cast p1, Lsg/bigo/live/follow/vm/z$y;

    invoke-virtual {p1}, Lsg/bigo/live/follow/vm/z$y;->y()J

    move-result-wide v3

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3, v4}, Lsg/bigo/live/uid/Uid$y;->y(J)Lsg/bigo/live/uid/Uid;

    move-result-object p1

    invoke-virtual {v1, p1}, Lsg/bigo/live/community/mediashare/puller/i0;->L0(Lsg/bigo/live/uid/Uid;)V

    invoke-virtual {v1}, Lsg/bigo/live/community/mediashare/puller/i0;->J0()V

    iget-object p1, p0, Lsg/bigo/live/follow/vm/FollowUserVideoListViewModelImpl;->g:Lvideo/like/kqd;

    invoke-interface {p1}, Lvideo/like/kqd;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lsg/bigo/live/follow/vm/FollowUserVideoListViewModelImpl$onVideoItemsChangeListener$2$z;

    invoke-virtual {v1, p1}, Lsg/bigo/live/community/mediashare/puller/s0;->x(Lsg/bigo/live/community/mediashare/puller/s0$u;)V

    iput-object v1, p0, Lsg/bigo/live/follow/vm/FollowUserVideoListViewModelImpl;->c:Lsg/bigo/live/community/mediashare/puller/i0;

~~~

### smali_classes7/sg/bigo/live/explore/news/DailyNewsFragment.smali
~~~smali
...
    iget-wide v1, p0, Lsg/bigo/live/explore/news/DailyNewsFragment;->topicId:J

    invoke-direct {v0, v1, v2}, Lsg/bigo/live/explore/news/NewsRecorder;-><init>(J)V

    iput-object v0, p0, Lsg/bigo/live/explore/news/DailyNewsFragment;->postRecorder:Lsg/bigo/live/explore/news/NewsRecorder;

    invoke-static {}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->P()I

    move-result v0

    const/16 v1, 0x1f

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->o(II)Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v0

    iput-object v0, p0, Lsg/bigo/live/explore/news/DailyNewsFragment;->dataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.DailyNewsPuller"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/x;

    iget-wide v1, p0, Lsg/bigo/live/explore/news/DailyNewsFragment;->topicId:J

    invoke-virtual {v0, v1, v2}, Lsg/bigo/live/community/mediashare/puller/x;->A0(J)V

    iget-object v1, p0, Lsg/bigo/live/explore/news/DailyNewsFragment;->postRecorder:Lsg/bigo/live/explore/news/NewsRecorder;

    new-instance v2, Lsg/bigo/live/explore/news/d;

    invoke-direct {v2, v1}, Lsg/bigo/live/explore/news/d;-><init>(Lsg/bigo/live/explore/news/NewsRecorder;)V

    invoke-virtual {v0, v2}, Lsg/bigo/live/community/mediashare/puller/x;->C0(Lsg/bigo/live/explore/news/d;)V

    iput-object v0, p0, Lsg/bigo/live/explore/news/DailyNewsFragment;->videoPuller:Lsg/bigo/live/community/mediashare/puller/s;

    return-void
.end method

.method private final initData()V
    .locals 5

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    const-wide/16 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

~~~

### smali_classes7/sg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment.smali
~~~smali
...
.end method

.method protected initPuller()Lsg/bigo/live/community/mediashare/puller/j;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lsg/bigo/live/community/mediashare/puller/j<",
            "Lm/x/common/pdata/VideoPost;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUserVideoDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    const/16 v1, 0x17

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.UserVideoPuller"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/i0;

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v0, v1}, Lsg/bigo/live/community/mediashare/puller/i0;->L0(Lsg/bigo/live/uid/Uid;)V

    return-object v0
.end method

.method public final justWatchPullUpLoad()V
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;->justWatchLoader:Lvideo/like/sqa;

    if-eqz v0, :cond_0

    invoke-interface {v0, p0}, Lvideo/like/sqa;->z(Lsg/bigo/live/community/mediashare/personalpage/UserPostVideosListFragment;)V

    :cond_0
    return-void
.end method

.method public onAttach(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V
~~~

### smali_classes7/sg/bigo/live/community/mediashare/personalpage/UserSuperFollowVideosListFragment.smali
~~~smali
...
.end method

.method protected initPuller()Lsg/bigo/live/community/mediashare/puller/j;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lsg/bigo/live/community/mediashare/puller/j<",
            "Lm/x/common/pdata/VideoPost;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUserVideoDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    const/16 v1, 0x2d

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.PostPuller<*>"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/j;

    move-object v1, v0

    check-cast v1, Lsg/bigo/live/community/mediashare/puller/g0;

    iget-object v2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    const-string v3, "mUid"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Lsg/bigo/live/community/mediashare/puller/g0;->t0(Lsg/bigo/live/uid/Uid;)V

    return-object v0
.end method

.method protected onVideoItemsChangedCallBack(ZI)V
    .locals 2

    iget-object p2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mListAdapter:Lvideo/like/ueb;

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/j;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/puller/s0;->n()Ljava/util/ArrayList;

    move-result-object v0

    const-string v1, "getVideoItems(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

~~~

### smali_classes7/sg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment.smali
~~~smali
...
.end method

.method protected initPuller()Lsg/bigo/live/community/mediashare/puller/j;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lsg/bigo/live/community/mediashare/puller/j<",
            "Lm/x/common/pdata/VideoPost;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUserVideoDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    const/16 v1, 0x18

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.PostPuller<*>"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/j;

    move-object v1, v0

    check-cast v1, Lsg/bigo/live/community/mediashare/puller/e0;

    iget-object v2, p0, Lsg/bigo/live/community/mediashare/personalpage/UserVideosListFragment;->mUid:Lsg/bigo/live/uid/Uid;

    invoke-virtual {v1, v2}, Lsg/bigo/live/community/mediashare/puller/e0;->x0(Lsg/bigo/live/uid/Uid;)V

    new-instance v2, Lvideo/like/oeg;

    const/4 v3, 0x3

    invoke-direct {v2, p0, v3}, Lvideo/like/oeg;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v1, v2}, Lsg/bigo/live/community/mediashare/puller/e0;->w0(Lvideo/like/oeg;)V

    return-object v0
.end method

.method public onBusEvent(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 6
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

~~~

### smali_classes7/sg/bigo/live/community/mediashare/staggeredgridview/MediaShareGlobalVideosFragment.smali
~~~smali
...

.method private initDataSource()V
    .locals 3

    invoke-static {}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->P()I

    move-result v0

    const/16 v1, 0x1a

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->o(II)Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v0

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/staggeredgridview/MediaShareGlobalVideosFragment;->mDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0, p0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->c(Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource$y;)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/staggeredgridview/MediaShareGlobalVideosFragment;->mDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/u;

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/staggeredgridview/MediaShareGlobalVideosFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/u;

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/staggeredgridview/MediaShareGlobalVideosFragment;->mCountryCode:Ljava/lang/String;

    iget-object v2, p0, Lsg/bigo/live/community/mediashare/staggeredgridview/MediaShareGlobalVideosFragment;->mCountryFlagUrl:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lsg/bigo/live/community/mediashare/puller/u;->A0(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/staggeredgridview/MediaShareGlobalVideosFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/u;

    invoke-virtual {v0, p0}, Lsg/bigo/live/community/mediashare/puller/s0;->x(Lsg/bigo/live/community/mediashare/puller/s0$u;)V

    return-void
.end method

.method private initRecyclerView()V
    .locals 8

    new-instance v0, Lsg/bigo/live/model/widget/StaggeredGridLayoutManagerWrapper;

    const/4 v1, 0x2

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lsg/bigo/live/model/widget/StaggeredGridLayoutManagerWrapper;-><init>(II)V

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/staggeredgridview/MediaShareGlobalVideosFragment;->mLayoutManager:Landroidx/recyclerview/widget/StaggeredGridLayoutManager;

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/staggeredgridview/MediaShareGlobalVideosFragment;->mDataBinding:Lvideo/like/b8d;

    iget-object v0, v0, Lvideo/like/b8d;->y:Lsg/bigo/live/manager/video/frescocontrol/WebpCoverRecyclerView;

    new-instance v2, Lvideo/like/ixn;

~~~

### smali_classes7/sg/bigo/live/community/mediashare/topic/unitetopic/UniteTopicLatestFragment.smali
~~~smali
...
    move-result-object v0

    const-string v1, "getOrNew(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public createPuller()Lsg/bigo/live/community/mediashare/puller/c0;
    .locals 3
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/topic/unitetopic/BaseUniteTopicFragment;->getDataSource()Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v0

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    const/16 v1, 0x2a

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.TopicUniteLatestPuller"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/c0;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, "post_id"

    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    move-result-wide v1

    goto :goto_0

    :cond_0
    const-wide/16 v1, 0x0

    :goto_0
    invoke-virtual {v0, v1, v2}, Lsg/bigo/live/community/mediashare/puller/c0;->z0(J)V

    return-object v0
.end method

.method public bridge synthetic createPuller()Lsg/bigo/live/community/mediashare/puller/z;
    .locals 1

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/topic/unitetopic/UniteTopicLatestFragment;->createPuller()Lsg/bigo/live/community/mediashare/puller/c0;

    move-result-object v0

~~~

### smali_classes7/sg/bigo/live/community/mediashare/topic/unitetopic/UniteTopicPopularFragment.smali
~~~smali
...
    move-result-object v0

    const-string v1, "getOrNew(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public createPuller()Lsg/bigo/live/community/mediashare/puller/d0;
    .locals 3
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/topic/unitetopic/BaseUniteTopicFragment;->getDataSource()Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v0

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    iget v1, p0, Lsg/bigo/live/community/mediashare/topic/unitetopic/UniteTopicPopularFragment;->type:I

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.TopicUnitePuller"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/d0;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, "post_id"

    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    move-result-wide v1

    goto :goto_0

    :cond_0
    const-wide/16 v1, 0x0

    :goto_0
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v1}, Lsg/bigo/live/community/mediashare/puller/d0;->z0(Ljava/lang/Long;)V

    return-object v0
.end method

.method public bridge synthetic createPuller()Lsg/bigo/live/community/mediashare/puller/z;
    .locals 1

~~~

### smali_classes7/sg/bigo/live/community/mediashare/topic/unitetopic/UniteTopicFeedFragment.smali
~~~smali
...
    move-result-object v0

    const-string v1, "getOrNew(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public createPuller()Lsg/bigo/live/community/mediashare/puller/d0;
    .locals 3
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/topic/unitetopic/BaseUniteTopicFragment;->getDataSource()Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v0

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    iget v1, p0, Lsg/bigo/live/community/mediashare/topic/unitetopic/UniteTopicFeedFragment;->type:I

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.TopicUnitePuller"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/d0;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, "post_id"

    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    move-result-wide v1

    goto :goto_0

    :cond_0
    const-wide/16 v1, 0x0

    :goto_0
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v1}, Lsg/bigo/live/community/mediashare/puller/d0;->z0(Ljava/lang/Long;)V

    return-object v0
.end method

.method public bridge synthetic createPuller()Lsg/bigo/live/community/mediashare/puller/z;
    .locals 1

~~~

### smali_classes7/sg/bigo/live/community/mediashare/topic/effects/EffectsTopicFragment.smali
~~~smali
...
    move-result v1

    invoke-static {v1, v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->o(II)Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v0

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/topic/effects/EffectsTopicFragment;->mDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0, p0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->c(Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource$y;)V

    return-void
.end method

.method private initVideoPuller()V
    .locals 3

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/topic/effects/EffectsTopicFragment;->mDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    const/16 v1, 0x1b

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/i;

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/topic/effects/EffectsTopicFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/i;

    iget-wide v1, p0, Lsg/bigo/live/community/mediashare/topic/effects/EffectsTopicFragment;->mEffectId:J

    invoke-virtual {v0, v1, v2}, Lsg/bigo/live/community/mediashare/puller/z;->u0(J)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/topic/effects/EffectsTopicFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/i;

    iget v1, p0, Lsg/bigo/live/community/mediashare/topic/effects/EffectsTopicFragment;->mEffectType:I

    invoke-virtual {v0, v1}, Lsg/bigo/live/community/mediashare/puller/i;->B0(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/topic/effects/EffectsTopicFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/i;

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, Lsg/bigo/live/community/mediashare/puller/z;->x0(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/topic/effects/EffectsTopicFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/i;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->hashCode()I

    move-result v1

    invoke-virtual {v0, v1}, Lsg/bigo/live/community/mediashare/puller/z;->w0(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/topic/effects/EffectsTopicFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/i;

    iget-object v1, p0, Lsg/bigo/live/community/mediashare/topic/effects/EffectsTopicFragment;->mPullerChangedListener:Lsg/bigo/live/community/mediashare/puller/s0$a;

    invoke-virtual {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->x(Lsg/bigo/live/community/mediashare/puller/s0$u;)V

    return-void
.end method
~~~

### smali_classes7/sg/bigo/live/community/mediashare/topic/poi/PoiTopicVideoListFragment.smali
~~~smali
...
    move-result-object v0

    const-string v1, "getOrNew(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public createPuller()Lsg/bigo/live/community/mediashare/puller/PoiTopicPuller;
    .locals 3
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/topic/unitetopic/BaseUniteTopicFragment;->getDataSource()Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v0

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    iget v1, p0, Lsg/bigo/live/community/mediashare/topic/poi/PoiTopicVideoListFragment;->type:I

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.PoiTopicPuller"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/PoiTopicPuller;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, "key_poi_id"

    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-virtual {v0, v1}, Lsg/bigo/live/community/mediashare/puller/PoiTopicPuller;->z0(Ljava/lang/String;)V

    return-object v0
.end method

.method public bridge synthetic createPuller()Lsg/bigo/live/community/mediashare/puller/z;
    .locals 1

    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/topic/poi/PoiTopicVideoListFragment;->createPuller()Lsg/bigo/live/community/mediashare/puller/PoiTopicPuller;

    move-result-object v0

~~~

### smali_classes7/sg/bigo/live/community/mediashare/topic/list/TopicVideoListFragment.smali
~~~smali
...
    .locals 5

    iget v0, p0, Lsg/bigo/live/community/mediashare/topic/list/TopicVideoListFragment;->mTabIndex:I

    const/4 v1, 0x1

    const/4 v2, 0x2

    if-eq v0, v1, :cond_2

    if-eq v0, v2, :cond_1

    const/4 v1, 0x3

    if-eq v0, v1, :cond_0

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/topic/list/TopicVideoListFragment;->mDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    const/16 v1, 0x15

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/z;

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/topic/list/TopicVideoListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/z;

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/topic/list/TopicVideoListFragment;->mDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    const/16 v1, 0x1c

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/z;

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/topic/list/TopicVideoListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/z;

    iget v1, p0, Lsg/bigo/live/community/mediashare/topic/list/TopicVideoListFragment;->mEventSubtype:I

    const/4 v3, 0x7

    if-ne v1, v3, :cond_3

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/i;

    iget v1, p0, Lsg/bigo/live/community/mediashare/topic/list/TopicVideoListFragment;->mEventType:I

    invoke-virtual {v0, v1}, Lsg/bigo/live/community/mediashare/puller/i;->B0(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/topic/list/TopicVideoListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/z;

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/i;

    iget-wide v3, p0, Lsg/bigo/live/community/mediashare/topic/list/TopicVideoListFragment;->mEventOwner:J

    invoke-virtual {v0, v3, v4}, Lsg/bigo/live/community/mediashare/puller/i;->A0(J)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/topic/list/TopicVideoListFragment;->mDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    const/16 v1, 0x16

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/z;

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/topic/list/TopicVideoListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/z;

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/topic/list/TopicVideoListFragment;->mDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    const/16 v1, 0x19

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/z;

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/topic/list/TopicVideoListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/z;

    :cond_3
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    if-eqz v0, :cond_4

    instance-of v0, v0, Lsg/bigo/live/produce/record/duet/DuetTopicActivity;

    if-eqz v0, :cond_4

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/topic/list/TopicVideoListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/z;

    invoke-virtual {v0, v2}, Lsg/bigo/live/community/mediashare/puller/z;->x0(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/topic/list/TopicVideoListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/z;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->hashCode()I

    move-result v1

    invoke-virtual {v0, v1}, Lsg/bigo/live/community/mediashare/puller/z;->w0(I)V

    :cond_4
    iget-object v0, p0, Lsg/bigo/live/community/mediashare/topic/list/TopicVideoListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/z;

    iget-wide v1, p0, Lsg/bigo/live/community/mediashare/topic/list/TopicVideoListFragment;->mTopicId:J

    invoke-virtual {v0, v1, v2}, Lsg/bigo/live/community/mediashare/puller/z;->u0(J)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/topic/list/TopicVideoListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/z;
~~~

### smali_classes7/sg/bigo/live/community/mediashare/topic/list/MusicTopicVideoListFragment.smali
~~~smali
...
    move-result v1

    invoke-static {v1, v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->o(II)Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object v0

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/topic/list/MusicTopicVideoListFragment;->mDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0, p0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->c(Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource$y;)V

    return-void
.end method

.method private initVideoPuller()V
    .locals 3

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/topic/list/MusicTopicVideoListFragment;->mDataSource:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result v0

    const/16 v1, 0x1b

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    check-cast v0, Lsg/bigo/live/community/mediashare/puller/i;

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/topic/list/MusicTopicVideoListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/i;

    iget-wide v1, p0, Lsg/bigo/live/community/mediashare/topic/list/MusicTopicVideoListFragment;->mTopicId:J

    invoke-virtual {v0, v1, v2}, Lsg/bigo/live/community/mediashare/puller/z;->u0(J)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/topic/list/MusicTopicVideoListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/i;

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Lsg/bigo/live/community/mediashare/puller/z;->x0(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/topic/list/MusicTopicVideoListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/i;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->hashCode()I

    move-result v1

    invoke-virtual {v0, v1}, Lsg/bigo/live/community/mediashare/puller/z;->w0(I)V

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/topic/list/MusicTopicVideoListFragment;->mVideoPuller:Lsg/bigo/live/community/mediashare/puller/i;

    iget v1, p0, Lsg/bigo/live/community/mediashare/topic/list/MusicTopicVideoListFragment;->mTopicType:I

    const/4 v2, 0x3

    if-ne v1, v2, :cond_0

    const/4 v1, 0x6

    goto :goto_0

    :cond_0
    const/4 v1, 0x5
~~~

### smali_classes7/sg/bigo/live/community/mediashare/topic/list/MusicTopicVideoListViewModel.smali
~~~smali
...

    :cond_0
    invoke-static {}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->P()I

    move-result p1

    const/16 v0, 0x1b

    invoke-static {p1, v0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->o(II)Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    move-result-object p1

    iput-object p1, p0, Lsg/bigo/live/community/mediashare/topic/list/MusicTopicVideoListViewModel;->p:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-virtual {p1, p0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->c(Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource$y;)V

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/topic/list/MusicTopicVideoListViewModel;->p:Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;

    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->n()I

    move-result p1

    invoke-static {p1, v0}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.MusicTopicVideoPuller"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lsg/bigo/live/community/mediashare/puller/i;

    iput-object p1, p0, Lsg/bigo/live/community/mediashare/topic/list/MusicTopicVideoListViewModel;->o:Lsg/bigo/live/community/mediashare/puller/i;

    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    iget-wide v0, p0, Lsg/bigo/live/community/mediashare/topic/list/MusicTopicVideoListViewModel;->i:J

    invoke-virtual {p1, v0, v1}, Lsg/bigo/live/community/mediashare/puller/z;->u0(J)V

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/topic/list/MusicTopicVideoListViewModel;->o:Lsg/bigo/live/community/mediashare/puller/i;

    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    const/4 v0, 0x4

    invoke-virtual {p1, v0}, Lsg/bigo/live/community/mediashare/puller/z;->x0(I)V

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/topic/list/MusicTopicVideoListViewModel;->o:Lsg/bigo/live/community/mediashare/puller/i;

    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    invoke-virtual {p1, v0}, Lsg/bigo/live/community/mediashare/puller/z;->w0(I)V

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/topic/list/MusicTopicVideoListViewModel;->o:Lsg/bigo/live/community/mediashare/puller/i;

    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

~~~

### smali_classes7/sg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource.smali
~~~smali
...
    const/4 v0, 0x0

    return-object v0

    :cond_0
    sget v0, Lsg/bigo/live/community/mediashare/puller/s0;->h:I

    iget v0, p0, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->z:I

    if-ltz v0, :cond_1

    const/16 v1, 0x14

    if-ge v0, v1, :cond_1

    invoke-static {v0}, Lsg/bigo/live/community/mediashare/puller/s0;->f(I)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    return-object v0

    :cond_1
    iget v1, p0, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->y:I

    invoke-static {v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->g(II)Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    return-object v0
.end method

.method public final V(Ljava/lang/Long;Lsg/bigo/live/community/mediashare/detail/model/y;)V
    .locals 2
    .param p2    # Lsg/bigo/live/community/mediashare/detail/model/y;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->x:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    if-nez p1, :cond_1

    invoke-virtual {p0, p2}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->W(Lsg/bigo/live/community/mediashare/detail/model/y;)V

    return-void

    :cond_1
    invoke-virtual {p0}, Lsg/bigo/live/community/mediashare/detail/model/VideoDetailDataSource;->U()Lsg/bigo/live/community/mediashare/puller/s0;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1, p1, p2}, Lsg/bigo/live/community/mediashare/puller/s0;->Y(ZLjava/lang/Object;Lsg/bigo/live/community/mediashare/puller/s0$b;)Z

    return-void
.end method

.method public final W(Lsg/bigo/live/community/mediashare/detail/model/y;)V
~~~
