.class public final synthetic Lc/c/a/x3/l0/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/x3/l0/j;

.field public final synthetic c:Lc/c/a/x3/l0/k;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/l0/j;Lc/c/a/x3/l0/k;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/l0/a;->b:Lc/c/a/x3/l0/j;

    iput-object p2, p0, Lc/c/a/x3/l0/a;->c:Lc/c/a/x3/l0/k;

    iput p3, p0, Lc/c/a/x3/l0/a;->d:I

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 5

    iget-object p1, p0, Lc/c/a/x3/l0/a;->b:Lc/c/a/x3/l0/j;

    iget-object v0, p0, Lc/c/a/x3/l0/a;->c:Lc/c/a/x3/l0/k;

    iget v1, p0, Lc/c/a/x3/l0/a;->d:I

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    iget-boolean v2, v0, Lc/c/a/x3/l0/k;->n:Z

    if-eqz v2, :cond_0

    .line 3
    new-instance v2, Lc/c/a/a4/h;

    iget-object v3, p1, Lc/c/a/x3/l0/j;->c:Lc/c/a/x3/l0/l;

    invoke-virtual {v3}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v3

    invoke-direct {v2, v3}, Lc/c/a/a4/h;-><init>(Landroid/content/Context;)V

    iget-object v3, p1, Lc/c/a/x3/l0/j;->c:Lc/c/a/x3/l0/l;

    const v4, 0x7f110122

    invoke-virtual {v3, v4}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lc/c/a/a4/h;->e(Ljava/lang/String;)V

    iget-object v3, p1, Lc/c/a/x3/l0/j;->c:Lc/c/a/x3/l0/l;

    const v4, 0x7f110035

    invoke-virtual {v3, v4}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lc/c/a/a4/h;->b(Ljava/lang/String;)V

    iget-object v3, p1, Lc/c/a/x3/l0/j;->c:Lc/c/a/x3/l0/l;

    const v4, 0x7f1100bf

    invoke-virtual {v3, v4}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lc/c/a/a4/h;->c(Ljava/lang/String;)V

    iget-object v3, v2, Lc/c/a/a4/h;->e:Landroid/widget/Button;

    new-instance v4, Lc/c/a/x3/l0/c;

    invoke-direct {v4, p1, v0, v1, v2}, Lc/c/a/x3/l0/c;-><init>(Lc/c/a/x3/l0/j;Lc/c/a/x3/l0/k;ILc/c/a/a4/h;)V

    invoke-virtual {v3, v4}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    iget-object p1, v2, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p1, v0, v1}, Lc/c/a/x3/l0/j;->i(Lc/c/a/x3/l0/k;I)V

    :goto_0
    return-void
.end method
