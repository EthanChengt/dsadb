.class public final synthetic Lc/c/a/q0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/FastbootActivity;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/FastbootActivity;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/q0;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    iput p2, p0, Lc/c/a/q0;->c:I

    iput-object p3, p0, Lc/c/a/q0;->d:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lc/c/a/q0;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    iget v1, p0, Lc/c/a/q0;->c:I

    iget-object v2, p0, Lc/c/a/q0;->d:Ljava/lang/String;

    .line 1
    iget-object v3, v0, Lcom/didjdk/adbhelper/FastbootActivity;->K:Landroid/widget/ProgressBar;

    invoke-virtual {v3, v1}, Landroid/widget/ProgressBar;->setProgress(I)V

    iget-object v0, v0, Lcom/didjdk/adbhelper/FastbootActivity;->L:Landroid/widget/TextView;

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method
