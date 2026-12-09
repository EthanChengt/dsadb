.class public Lc/c/a/c3;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/ConnectActivity;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/ConnectActivity;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/c3;->b:Lcom/didjdk/adbhelper/ConnectActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    const-wide/16 v0, 0x1388

    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/InterruptedException;->printStackTrace()V

    :goto_0
    iget-object v0, p0, Lc/c/a/c3;->b:Lcom/didjdk/adbhelper/ConnectActivity;

    .line 1
    iget v1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->y:I

    const/4 v2, 0x1

    if-eq v1, v2, :cond_0

    .line 2
    new-instance v1, Lc/c/a/c3$a;

    invoke-direct {v1, p0}, Lc/c/a/c3$a;-><init>(Lc/c/a/c3;)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    iget-object v0, p0, Lc/c/a/c3;->b:Lcom/didjdk/adbhelper/ConnectActivity;

    .line 3
    iget-object v0, v0, Lcom/didjdk/adbhelper/ConnectActivity;->x:Landroid/os/Handler;

    const/4 v1, 0x2

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    :cond_0
    return-void
.end method
