.class public final synthetic Lc/c/a/h2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/UnlockActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/UnlockActivity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/h2;->b:Lcom/didjdk/adbhelper/UnlockActivity;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lc/c/a/h2;->b:Lcom/didjdk/adbhelper/UnlockActivity;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "\u5df2\u53d6\u6d88\u89e3\u9501"

    .line 2
    invoke-static {v0, v1}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    iget-object v1, v0, Lcom/didjdk/adbhelper/UnlockActivity;->v:Landroid/view/View;

    const/16 v2, 0x8

    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    iget-object v1, v0, Lcom/didjdk/adbhelper/UnlockActivity;->w:Landroid/view/View;

    const/4 v3, 0x0

    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    iget-object v1, v0, Lcom/didjdk/adbhelper/UnlockActivity;->x:Landroid/view/View;

    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 3
    new-instance v1, Ljava/lang/Thread;

    new-instance v2, Lc/c/a/x1;

    invoke-direct {v2, v0}, Lc/c/a/x1;-><init>(Lcom/didjdk/adbhelper/UnlockActivity;)V

    invoke-direct {v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    return-void
.end method
