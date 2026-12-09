.class public final synthetic Lc/c/a/x3/o;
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

    iput-object p1, p0, Lc/c/a/x3/o;->b:Lc/c/a/x3/h0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/c/a/x3/o;->b:Lc/c/a/x3/h0;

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
    const/16 v1, 0x15

    :try_start_1
    invoke-virtual {v0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v2

    iget-object v2, v2, Lcom/didjdk/adbhelper/MainActivity;->y:Ljava/lang/String;

    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v2

    iput v2, v0, Lc/c/a/x3/h0;->d0:I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    iput v1, v0, Lc/c/a/x3/h0;->d0:I

    :goto_1
    iget v2, v0, Lc/c/a/x3/h0;->d0:I

    if-ge v2, v1, :cond_1

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    new-instance v2, Lc/c/a/x3/s;

    invoke-direct {v2, v0}, Lc/c/a/x3/s;-><init>(Lc/c/a/x3/h0;)V

    invoke-virtual {v1, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    :cond_1
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    new-instance v2, Lc/c/a/x3/z;

    invoke-direct {v2, v0}, Lc/c/a/x3/z;-><init>(Lc/c/a/x3/h0;)V

    invoke-virtual {v1, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method
