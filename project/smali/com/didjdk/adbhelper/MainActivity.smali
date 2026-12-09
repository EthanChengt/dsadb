.class public Lcom/didjdk/adbhelper/MainActivity;
.super Lc/c/a/y2;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/didjdk/adbhelper/MainActivity$c;
    }
.end annotation


# static fields
.field public static final synthetic M:I


# instance fields
.field public A:Landroidx/viewpager/widget/ViewPager;

.field public B:Lcom/google/android/material/tabs/TabLayout;

.field public C:Landroid/widget/TextView;

.field public D:Landroid/widget/TextView;

.field public E:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

.field public F:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

.field public G:Landroid/widget/LinearLayout;

.field public H:Lc/c/a/m3;

.field public I:Lcom/didjdk/adbhelper/MainActivity$c;

.field public J:Lc/c/a/r3;

.field public K:Landroid/content/BroadcastReceiver;

.field public L:Lb/q/a/a;

.field public q:Z

.field public r:Z

.field public s:J

.field public t:Ljava/lang/String;

.field public u:Ljava/lang/String;

.field public v:Z

.field public w:Ljava/lang/String;

.field public x:Ljava/lang/String;

.field public y:Ljava/lang/String;

.field public z:I


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lc/c/a/y2;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/didjdk/adbhelper/MainActivity;->q:Z

    iput-boolean v0, p0, Lcom/didjdk/adbhelper/MainActivity;->r:Z

    const-wide/16 v0, 0x3e8

    iput-wide v0, p0, Lcom/didjdk/adbhelper/MainActivity;->s:J

    const-string v0, "/data/local/tmp"

    iput-object v0, p0, Lcom/didjdk/adbhelper/MainActivity;->t:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public native onActivityResult(IILandroid/content/Intent;)V
.end method

.method public native onBackPressed()V
.end method

.method public native onConfigurationChanged(Landroid/content/res/Configuration;)V
.end method

.method public native onCreate(Landroid/os/Bundle;)V
.end method

.method public native onCreateOptionsMenu(Landroid/view/Menu;)Z
.end method

.method public native onDestroy()V
.end method

.method public native onKeyDown(ILandroid/view/KeyEvent;)Z
.end method

.method public native onSaveInstanceState(Landroid/os/Bundle;)V
.end method

.method public native onStop()V
.end method

.method public native x()V
.end method

.method public final native y()V
.end method

.method public native z(I)V
.end method
