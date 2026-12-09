.class public final synthetic Lc/c/a/x3/k0/b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/c/a/a4/c$a;


# instance fields
.field public final synthetic a:Lc/c/a/x3/k0/t;

.field public final synthetic b:Lc/c/a/x3/k0/v;

.field public final synthetic c:Lc/c/a/a4/g;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/k0/t;Lc/c/a/x3/k0/v;Lc/c/a/a4/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/k0/b;->a:Lc/c/a/x3/k0/t;

    iput-object p2, p0, Lc/c/a/x3/k0/b;->b:Lc/c/a/x3/k0/v;

    iput-object p3, p0, Lc/c/a/x3/k0/b;->c:Lc/c/a/a4/g;

    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 6

    iget-object v0, p0, Lc/c/a/x3/k0/b;->a:Lc/c/a/x3/k0/t;

    iget-object v1, p0, Lc/c/a/x3/k0/b;->b:Lc/c/a/x3/k0/v;

    iget-object v2, p0, Lc/c/a/x3/k0/b;->c:Lc/c/a/a4/g;

    if-eqz p1, :cond_2

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eq p1, v4, :cond_1

    if-eq p1, v3, :cond_0

    goto :goto_0

    .line 1
    :cond_0
    invoke-static {v0, v1}, Lb/s/m;->E(Lc/c/a/x3/k0/t;Lc/c/a/x3/k0/v;)V

    goto :goto_0

    :cond_1
    iput-boolean v4, v1, Lc/c/a/x3/k0/v;->r:Z

    new-instance p1, Landroid/content/Intent;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    const-class v5, Lcom/didjdk/adbhelper/FilePickerActivity;

    invoke-direct {p1, v1, v5}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "picker_mode"

    invoke-virtual {p1, v1, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    invoke-virtual {v0, p1, v3}, Landroidx/fragment/app/Fragment;->F0(Landroid/content/Intent;I)V

    goto :goto_0

    :cond_2
    iget-object p1, v0, Lc/c/a/x3/k0/t;->l0:Lc/c/a/r3;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, v0, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "pull "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v1, Lc/c/a/x3/k0/v;->l:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v0, Lc/c/a/x3/k0/t;->G0:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v1, Lc/c/a/x3/k0/v;->i:Ljava/lang/String;

    invoke-static {v4}, Lc/c/a/x3/k0/v;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, ";echo $?"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v0, Lc/c/a/x3/k0/t;->i0:Ljava/lang/String;

    invoke-static {v3, v4, p1}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Lc/c/a/r3;)V

    iput-object v1, v0, Lc/c/a/x3/k0/t;->H0:Lc/c/a/x3/k0/v;

    new-instance p1, Lc/c/a/a4/k;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-direct {p1, v1}, Lc/c/a/a4/k;-><init>(Landroid/content/Context;)V

    iput-object p1, v0, Lc/c/a/x3/k0/t;->I0:Lc/c/a/a4/k;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    const v3, 0x7f110071

    invoke-virtual {v1, v3}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 2
    iget-object v3, p1, Lc/c/a/a4/k;->b:Landroid/widget/TextView;

    const/4 v4, 0x0

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p1, Lc/c/a/a4/k;->b:Landroid/widget/TextView;

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 3
    iget-object p1, v0, Lc/c/a/x3/k0/t;->I0:Lc/c/a/a4/k;

    .line 4
    iget-object p1, p1, Lc/c/a/a4/k;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 5
    :goto_0
    iget-object p1, v2, Lc/c/a/a4/g;->b:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method
