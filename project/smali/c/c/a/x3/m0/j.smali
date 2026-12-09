.class public final synthetic Lc/c/a/x3/m0/j;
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

    iput-object p1, p0, Lc/c/a/x3/m0/j;->b:Lc/c/a/x3/m0/z;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 6

    iget-object p1, p0, Lc/c/a/x3/m0/j;->b:Lc/c/a/x3/m0/z;

    .line 1
    iget-object v0, p1, Lc/c/a/x3/m0/z;->y0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x1

    if-ge v0, v1, :cond_0

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    const-string v0, "\u6ca1\u6709\u53ef\u6fc0\u6d3b\u7684\u5e94\u7528"

    invoke-static {p1, v0}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_0
    new-instance v0, Lc/c/a/a4/g;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-direct {v0, v1}, Lc/c/a/a4/g;-><init>(Landroid/content/Context;)V

    const v1, 0x7f11001e

    invoke-virtual {p1, v1}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/c/a/a4/g;->f(Ljava/lang/String;)V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iget-object v2, p1, Lc/c/a/x3/m0/z;->y0:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/c/a/x3/m0/z$b;

    new-instance v4, Lc/c/a/a4/d;

    iget-object v5, v3, Lc/c/a/x3/m0/z$b;->b:Ljava/lang/String;

    iget v3, v3, Lc/c/a/x3/m0/z$b;->a:I

    invoke-direct {v4, v5, v3}, Lc/c/a/a4/d;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    new-instance v2, Lc/c/a/a4/c;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v3

    new-instance v4, Lc/c/a/x3/m0/f;

    invoke-direct {v4, p1, v0}, Lc/c/a/x3/m0/f;-><init>(Lc/c/a/x3/m0/z;Lc/c/a/a4/g;)V

    invoke-direct {v2, v3, v1, v4}, Lc/c/a/a4/c;-><init>(Landroid/content/Context;Ljava/util/List;Lc/c/a/a4/c$a;)V

    .line 2
    iput-object v2, v0, Lc/c/a/a4/g;->d:Landroidx/recyclerview/widget/RecyclerView$g;

    iget-object p1, v0, Lc/c/a/a4/g;->f:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1, v2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 3
    invoke-virtual {v0}, Lc/c/a/a4/g;->g()V

    :goto_1
    return-void
.end method
