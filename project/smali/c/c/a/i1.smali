.class public final synthetic Lc/c/a/i1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/c/a/p3;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/p3;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/i1;->b:Lc/c/a/p3;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget-object v0, p0, Lc/c/a/i1;->b:Lc/c/a/p3;

    .line 1
    iget-object v1, v0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    iget-object v1, v1, Lcom/didjdk/adbhelper/RemoteActivity;->S:Landroid/widget/TextView;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, v0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    .line 2
    iget v3, v3, Lcom/didjdk/adbhelper/RemoteActivity;->F:I

    .line 3
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, "X"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    .line 4
    iget v3, v3, Lcom/didjdk/adbhelper/RemoteActivity;->G:I

    .line 5
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    new-instance v1, Landroid/os/Handler;

    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    new-instance v2, Lc/c/a/j1;

    invoke-direct {v2, v0}, Lc/c/a/j1;-><init>(Lc/c/a/p3;)V

    const-wide/16 v3, 0x7d0

    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    iget-object v0, v0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    iget-object v0, v0, Lcom/didjdk/adbhelper/RemoteActivity;->T:Landroid/widget/ProgressBar;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setVisibility(I)V

    return-void
.end method
