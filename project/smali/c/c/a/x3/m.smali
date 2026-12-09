.class public final synthetic Lc/c/a/x3/m;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/c/a/x3/h0;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/h0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/m;->b:Lc/c/a/x3/h0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    iget-object v0, p0, Lc/c/a/x3/m;->b:Lc/c/a/x3/h0;

    .line 1
    :goto_0
    invoke-virtual {v0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v1

    iget-boolean v1, v1, Lcom/didjdk/adbhelper/MainActivity;->r:Z

    if-nez v1, :cond_0

    const-wide/16 v1, 0x64

    :try_start_0
    invoke-static {v1, v2}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/InterruptedException;->printStackTrace()V

    goto :goto_0

    :cond_0
    const-string v1, "\\s"

    const/4 v2, 0x0

    .line 2
    :try_start_1
    invoke-virtual {v0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v3

    iget-object v3, v3, Lcom/didjdk/adbhelper/MainActivity;->x:Ljava/lang/String;

    invoke-virtual {v3, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v3

    aget-object v3, v3, v2

    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v3

    invoke-virtual {v0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v4

    iget-object v4, v4, Lcom/didjdk/adbhelper/MainActivity;->x:Ljava/lang/String;

    invoke-virtual {v4, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    const/4 v4, 0x2

    aget-object v1, v1, v4

    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v4

    invoke-virtual {v4}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    const v5, 0x7f030007

    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v4

    iget v5, v0, Lc/c/a/x3/h0;->X:I

    aget-object v4, v4, v5

    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v4

    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    move-result v5

    mul-int v4, v4, v5

    invoke-static {v3, v1}, Ljava/lang/Math;->min(II)I

    move-result v5

    div-int/2addr v4, v5

    iput v4, v0, Lc/c/a/x3/h0;->B0:I

    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    move-result v4

    int-to-float v4, v4

    invoke-static {v3, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v4, v1

    iput v4, v0, Lc/c/a/x3/h0;->b0:F
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    iput v2, v0, Lc/c/a/x3/h0;->B0:I

    .line 3
    :goto_1
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-virtual {v1}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f030001

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v1

    iget v2, v0, Lc/c/a/x3/h0;->Y:I

    aget-object v1, v1, v2

    iput-object v1, v0, Lc/c/a/x3/h0;->A0:Ljava/lang/String;

    .line 4
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    new-instance v2, Lc/c/a/x3/p;

    invoke-direct {v2, v0}, Lc/c/a/x3/p;-><init>(Lc/c/a/x3/h0;)V

    invoke-virtual {v1, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method
