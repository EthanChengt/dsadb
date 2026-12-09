.class public final synthetic Lc/c/a/x3/m0/f;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/c/a/a4/c$a;


# instance fields
.field public final synthetic a:Lc/c/a/x3/m0/z;

.field public final synthetic b:Lc/c/a/a4/g;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/m0/z;Lc/c/a/a4/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/m0/f;->a:Lc/c/a/x3/m0/z;

    iput-object p2, p0, Lc/c/a/x3/m0/f;->b:Lc/c/a/a4/g;

    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 6

    iget-object v0, p0, Lc/c/a/x3/m0/f;->a:Lc/c/a/x3/m0/z;

    iget-object v1, p0, Lc/c/a/x3/m0/f;->b:Lc/c/a/a4/g;

    .line 1
    iget-object v2, v0, Lc/c/a/x3/m0/z;->Z:Lc/c/a/r3;

    const-string v3, "echo "

    invoke-static {v3}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    iget-object v4, v0, Lc/c/a/x3/m0/z;->f0:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, ";"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v0, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "shell "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v0, Lc/c/a/x3/m0/z;->y0:Ljava/util/ArrayList;

    invoke-virtual {v4, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lc/c/a/x3/m0/z$b;

    iget-object v4, v4, Lc/c/a/x3/m0/z$b;->d:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " 2>&1;echo "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v0, Lc/c/a/x3/m0/z;->g0:Ljava/lang/String;

    invoke-static {v3, v4, v2}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Lc/c/a/r3;)V

    iget-object v2, v0, Lc/c/a/x3/m0/z;->y0:Ljava/util/ArrayList;

    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/c/a/x3/m0/z$b;

    iget-object p1, p1, Lc/c/a/x3/m0/z$b;->d:Ljava/lang/String;

    .line 2
    new-instance v2, Lb/b/c/i$a;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v3

    invoke-direct {v2, v3}, Lb/b/c/i$a;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v3

    const v4, 0x7f0c0040

    const/4 v5, 0x0

    invoke-static {v3, v4, v5}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v3

    const v4, 0x7f090271

    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/TextView;

    iput-object v4, v0, Lc/c/a/x3/m0/z;->t0:Landroid/widget/TextView;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\n\n"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v4, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 3
    iget-object p1, v2, Lb/b/c/i$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v3, p1, Landroidx/appcompat/app/AlertController$b;->o:Landroid/view/View;

    const p1, 0x7f110068

    .line 4
    invoke-virtual {v2, p1}, Lb/b/c/i$a;->f(I)Lb/b/c/i$a;

    const p1, 0x7f110041

    invoke-virtual {v2, p1, v5}, Lb/b/c/i$a;->b(ILandroid/content/DialogInterface$OnClickListener;)Lb/b/c/i$a;

    invoke-virtual {v2}, Lb/b/c/i$a;->h()Lb/b/c/i;

    .line 5
    iget-object p1, v1, Lc/c/a/a4/g;->b:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method
