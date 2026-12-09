.class public final synthetic Lc/c/a/m;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/ConnectActivity;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Landroid/app/ProgressDialog;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/ConnectActivity;Ljava/lang/String;Ljava/lang/String;Landroid/app/ProgressDialog;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/m;->b:Lcom/didjdk/adbhelper/ConnectActivity;

    iput-object p2, p0, Lc/c/a/m;->c:Ljava/lang/String;

    iput-object p3, p0, Lc/c/a/m;->d:Ljava/lang/String;

    iput-object p4, p0, Lc/c/a/m;->e:Landroid/app/ProgressDialog;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 17

    move-object/from16 v1, p0

    iget-object v9, v1, Lc/c/a/m;->b:Lcom/didjdk/adbhelper/ConnectActivity;

    iget-object v10, v1, Lc/c/a/m;->c:Ljava/lang/String;

    iget-object v11, v1, Lc/c/a/m;->d:Ljava/lang/String;

    iget-object v12, v1, Lc/c/a/m;->e:Landroid/app/ProgressDialog;

    .line 1
    invoke-static {v9}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    const/4 v0, 0x1

    new-array v14, v0, [I

    const/4 v15, 0x0

    aput v15, v14, v15

    const/4 v8, 0x1

    :goto_0
    const/16 v2, 0xff

    if-gt v8, v2, :cond_0

    const-wide/16 v2, 0x5

    :try_start_0
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    move-object v2, v0

    invoke-virtual {v2}, Ljava/lang/InterruptedException;->printStackTrace()V

    :goto_1
    new-instance v0, Ljava/lang/Thread;

    new-instance v7, Lc/c/a/j;

    move-object v2, v7

    move-object v3, v9

    move-object v4, v10

    move v5, v8

    move-object v6, v11

    move-object v15, v7

    move-object v7, v13

    move/from16 v16, v8

    move-object v8, v14

    invoke-direct/range {v2 .. v8}, Lc/c/a/j;-><init>(Lcom/didjdk/adbhelper/ConnectActivity;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;[I)V

    invoke-direct {v0, v15}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    add-int/lit8 v8, v16, 0x1

    const/4 v15, 0x0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_2
    aget v0, v14, v3

    if-ge v0, v2, :cond_1

    const-wide/16 v4, 0x64

    :try_start_1
    invoke-static {v4, v5}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_2

    :catch_1
    move-exception v0

    move-object v4, v0

    invoke-virtual {v4}, Ljava/lang/InterruptedException;->printStackTrace()V

    goto :goto_2

    :cond_1
    new-instance v0, Lc/c/a/s;

    invoke-direct {v0, v9, v13, v12}, Lc/c/a/s;-><init>(Lcom/didjdk/adbhelper/ConnectActivity;Ljava/util/List;Landroid/app/ProgressDialog;)V

    invoke-virtual {v9, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method
