.class public final synthetic Lc/c/a/x3/m0/b;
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

    iput-object p1, p0, Lc/c/a/x3/m0/b;->b:Lc/c/a/x3/m0/z;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    iget-object p1, p0, Lc/c/a/x3/m0/b;->b:Lc/c/a/x3/m0/z;

    .line 1
    new-instance v0, Lc/c/a/a4/e;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-direct {v0, v1}, Lc/c/a/a4/e;-><init>(Landroid/content/Context;)V

    .line 2
    iget-object v1, v0, Lc/c/a/a4/e;->c:Landroid/widget/TextView;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v1, v0, Lc/c/a/a4/e;->c:Landroid/widget/TextView;

    const-string v2, "\u8bf7\u8f93\u5165DPI\u6570\u503c"

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 3
    iget-object v1, v0, Lc/c/a/a4/e;->g:Landroid/widget/EditText;

    const/4 v2, 0x2

    invoke-virtual {v1, v2}, Landroid/widget/EditText;->setInputType(I)V

    const v1, 0x7f110035

    invoke-virtual {p1, v1}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/c/a/a4/e;->b(Ljava/lang/String;)V

    const v1, 0x7f1100bf

    invoke-virtual {p1, v1}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/c/a/a4/e;->c(Ljava/lang/String;)V

    iget-object v1, v0, Lc/c/a/a4/e;->i:Landroid/widget/Button;

    new-instance v2, Lc/c/a/x3/m0/u;

    invoke-direct {v2, p1, v0}, Lc/c/a/x3/m0/u;-><init>(Lc/c/a/x3/m0/z;Lc/c/a/a4/e;)V

    invoke-virtual {v1, v2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-virtual {v0}, Lc/c/a/a4/e;->e()V

    return-void
.end method
