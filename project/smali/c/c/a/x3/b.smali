.class public final synthetic Lc/c/a/x3/b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/c/a/a4/c$a;


# instance fields
.field public final synthetic a:Lc/c/a/x3/f0;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Lc/c/a/a4/g;

.field public final synthetic d:Lc/c/a/a4/c;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/f0;Ljava/util/List;Lc/c/a/a4/g;Lc/c/a/a4/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/b;->a:Lc/c/a/x3/f0;

    iput-object p2, p0, Lc/c/a/x3/b;->b:Ljava/util/List;

    iput-object p3, p0, Lc/c/a/x3/b;->c:Lc/c/a/a4/g;

    iput-object p4, p0, Lc/c/a/x3/b;->d:Lc/c/a/a4/c;

    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 5

    iget-object v0, p0, Lc/c/a/x3/b;->a:Lc/c/a/x3/f0;

    iget-object v1, p0, Lc/c/a/x3/b;->b:Ljava/util/List;

    iget-object v2, p0, Lc/c/a/x3/b;->c:Lc/c/a/a4/g;

    iget-object v3, p0, Lc/c/a/x3/b;->d:Lc/c/a/a4/c;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    add-int/lit8 v4, v4, -0x1

    if-ge p1, v4, :cond_0

    iget-object v0, v0, Lc/c/a/x3/f0;->Z:Landroid/widget/EditText;

    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/c/a/a4/d;

    iget-object p1, p1, Lc/c/a/a4/d;->b:Ljava/lang/String;

    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    .line 3
    iget-object p1, v2, Lc/c/a/a4/g;->b:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    goto :goto_0

    .line 4
    :cond_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result p1

    const/4 v2, 0x3

    if-le p1, v2, :cond_1

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lb/s/m;->J(Landroid/content/Context;)Z

    move-result p1

    if-nez p1, :cond_1

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object p1

    const-string v0, "\u89e3\u9501\u9ad8\u7ea7\u7248\u624d\u80fd\u4fdd\u5b583\u4e2a\u4ee5\u4e0a\u547d\u4ee4"

    invoke-static {p1, v0}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    goto :goto_0

    :cond_1
    new-instance p1, Lc/c/a/a4/e;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v2

    invoke-direct {p1, v2}, Lc/c/a/a4/e;-><init>(Landroid/content/Context;)V

    .line 5
    iget-object v2, p1, Lc/c/a/a4/e;->c:Landroid/widget/TextView;

    const/4 v4, 0x0

    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v2, p1, Lc/c/a/a4/e;->c:Landroid/widget/TextView;

    const-string v4, "\u8bf7\u8f93\u5165\u547d\u4ee4"

    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v2, 0x7f110035

    .line 6
    invoke-virtual {v0, v2}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Lc/c/a/a4/e;->b(Ljava/lang/String;)V

    const v2, 0x7f1100fd

    invoke-virtual {v0, v2}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Lc/c/a/a4/e;->c(Ljava/lang/String;)V

    iget-object v2, p1, Lc/c/a/a4/e;->i:Landroid/widget/Button;

    new-instance v4, Lc/c/a/x3/a;

    invoke-direct {v4, v0, v1, p1, v3}, Lc/c/a/x3/a;-><init>(Lc/c/a/x3/f0;Ljava/util/List;Lc/c/a/a4/e;Lc/c/a/a4/c;)V

    invoke-virtual {v2, v4}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-virtual {p1}, Lc/c/a/a4/e;->e()V

    :goto_0
    return-void
.end method
