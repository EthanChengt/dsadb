.class public final synthetic Lc/c/a/x3/m0/e;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/x3/m0/z;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/m0/z;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/m0/e;->b:Lc/c/a/x3/m0/z;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 6

    iget-object p1, p0, Lc/c/a/x3/m0/e;->b:Lc/c/a/x3/m0/z;

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v1

    iget-object v1, v1, Lcom/didjdk/adbhelper/MainActivity;->t:Ljava/lang/String;

    const-string v2, "/screencap.png"

    invoke-static {v0, v1, v2}, Lc/a/a/a/a;->q(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p1, Lc/c/a/x3/m0/z;->Z:Lc/c/a/r3;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, p1, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    const-string v4, "shell screencap -p "

    const-string v5, ";"

    invoke-static {v2, v3, v4, v0, v5}, Lc/a/a/a/a;->h(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v3, p1, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    const-string v4, "pull "

    const-string v5, " "

    invoke-static {v2, v3, v4, v0, v5}, Lc/a/a/a/a;->h(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p1, Lc/c/a/x3/m0/z;->X:Ljava/lang/String;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ";echo "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p1, Lc/c/a/x3/m0/z;->d0:Ljava/lang/String;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    new-instance v0, Lc/c/a/a4/k;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-direct {v0, v1}, Lc/c/a/a4/k;-><init>(Landroid/content/Context;)V

    iput-object v0, p1, Lc/c/a/x3/m0/z;->u0:Lc/c/a/a4/k;

    const v1, 0x7f110105

    invoke-virtual {p1, v1}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v1

    .line 2
    iget-object v2, v0, Lc/c/a/a4/k;->b:Landroid/widget/TextView;

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v0, v0, Lc/c/a/a4/k;->b:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 3
    iget-object p1, p1, Lc/c/a/x3/m0/z;->u0:Lc/c/a/a4/k;

    .line 4
    iget-object p1, p1, Lc/c/a/a4/k;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    return-void
.end method
