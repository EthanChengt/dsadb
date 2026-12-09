.class public abstract Lc/c/a/x3/g0;
.super Landroidx/fragment/app/Fragment;
.source ""


# instance fields
.field public V:Z

.field public W:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/c/a/x3/g0;->V:Z

    return-void
.end method


# virtual methods
.method public native G0()Lcom/didjdk/adbhelper/MainActivity;
.end method

.method public H0()V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/c/a/x3/g0;->V:Z

    invoke-virtual {p0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v0

    iget-object v0, v0, Lcom/didjdk/adbhelper/MainActivity;->u:Ljava/lang/String;

    iput-object v0, p0, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    return-void
.end method

.method public I0()V
    .locals 1

    invoke-virtual {p0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v0

    invoke-virtual {v0}, Lcom/didjdk/adbhelper/MainActivity;->x()V

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->onBackPressed()V

    :cond_1
    :goto_0
    return-void
.end method
