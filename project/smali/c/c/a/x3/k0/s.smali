.class public final Lc/c/a/x3/k0/s;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/c/a/a4/c$a;


# instance fields
.field public final synthetic a:Lc/c/a/x3/k0/t;

.field public final synthetic b:Lc/c/a/x3/k0/v;

.field public final synthetic c:Lc/c/a/a4/g;


# direct methods
.method public constructor <init>(Lc/c/a/x3/k0/t;Lc/c/a/x3/k0/v;Lc/c/a/a4/g;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/x3/k0/s;->a:Lc/c/a/x3/k0/t;

    iput-object p2, p0, Lc/c/a/x3/k0/s;->b:Lc/c/a/x3/k0/v;

    iput-object p3, p0, Lc/c/a/x3/k0/s;->c:Lc/c/a/a4/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 3

    if-eqz p1, :cond_4

    const/4 v0, 0x2

    const/4 v1, 0x1

    if-eq p1, v1, :cond_2

    if-eq p1, v0, :cond_0

    goto/16 :goto_1

    :cond_0
    iget-object p1, p0, Lc/c/a/x3/k0/s;->a:Lc/c/a/x3/k0/t;

    iget v0, p1, Lc/c/a/x3/k0/t;->A0:I

    if-le v0, v1, :cond_1

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    iget-object v0, p0, Lc/c/a/x3/k0/s;->a:Lc/c/a/x3/k0/t;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    const v1, 0x7f1100c1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lc/c/a/x3/k0/s;->b:Lc/c/a/x3/k0/v;

    invoke-static {p1, v0}, Lb/s/m;->E(Lc/c/a/x3/k0/t;Lc/c/a/x3/k0/v;)V

    goto :goto_1

    :cond_2
    iget-object p1, p0, Lc/c/a/x3/k0/s;->a:Lc/c/a/x3/k0/t;

    iget v2, p1, Lc/c/a/x3/k0/t;->A0:I

    if-le v2, v1, :cond_3

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    iget-object v0, p0, Lc/c/a/x3/k0/s;->a:Lc/c/a/x3/k0/t;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    const v1, 0x7f1100c0

    :goto_0
    invoke-virtual {v0, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_3
    iget-object v1, p0, Lc/c/a/x3/k0/s;->b:Lc/c/a/x3/k0/v;

    iget-object v1, v1, Lc/c/a/x3/k0/v;->i:Ljava/lang/String;

    invoke-static {p1, v0, v1}, Lb/s/m;->F(Lc/c/a/x3/k0/t;ILjava/lang/String;)V

    goto :goto_1

    :cond_4
    new-instance p1, Lc/c/a/a4/h;

    iget-object v0, p0, Lc/c/a/x3/k0/s;->a:Lc/c/a/x3/k0/t;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    invoke-direct {p1, v0}, Lc/c/a/a4/h;-><init>(Landroid/content/Context;)V

    iget-object v0, p0, Lc/c/a/x3/k0/s;->a:Lc/c/a/x3/k0/t;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    const v1, 0x7f110127

    invoke-virtual {v0, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lc/c/a/a4/h;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/c/a/x3/k0/s;->a:Lc/c/a/x3/k0/t;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    const v1, 0x7f110035

    invoke-virtual {v0, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lc/c/a/a4/h;->b(Ljava/lang/String;)V

    iget-object v0, p0, Lc/c/a/x3/k0/s;->a:Lc/c/a/x3/k0/t;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    const v1, 0x7f1100bf

    invoke-virtual {v0, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lc/c/a/a4/h;->c(Ljava/lang/String;)V

    iget-object v0, p1, Lc/c/a/a4/h;->e:Landroid/widget/Button;

    iget-object v1, p0, Lc/c/a/x3/k0/s;->a:Lc/c/a/x3/k0/t;

    new-instance v2, Lc/c/a/x3/k0/a;

    invoke-direct {v2, v1, p1}, Lc/c/a/x3/k0/a;-><init>(Lc/c/a/x3/k0/t;Lc/c/a/a4/h;)V

    invoke-virtual {v0, v2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1
    iget-object p1, p1, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 2
    :goto_1
    iget-object p1, p0, Lc/c/a/x3/k0/s;->c:Lc/c/a/a4/g;

    .line 3
    iget-object p1, p1, Lc/c/a/a4/g;->b:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method
