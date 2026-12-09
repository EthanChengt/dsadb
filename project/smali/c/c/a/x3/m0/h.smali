.class public final synthetic Lc/c/a/x3/m0/h;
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

    iput-object p1, p0, Lc/c/a/x3/m0/h;->b:Lc/c/a/x3/m0/z;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 5

    iget-object p1, p0, Lc/c/a/x3/m0/h;->b:Lc/c/a/x3/m0/z;

    .line 1
    new-instance v0, Lc/c/a/a4/g;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-direct {v0, v1}, Lc/c/a/a4/g;-><init>(Landroid/content/Context;)V

    .line 2
    iget-object v1, v0, Lc/c/a/a4/g;->c:Landroid/widget/TextView;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v1, v0, Lc/c/a/a4/g;->c:Landroid/widget/TextView;

    const-string v2, "\u8bf7\u9009\u62e9\u64cd\u4f5c"

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 3
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    new-instance v2, Lc/c/a/a4/d;

    const-string v3, "\u7184\u706d\u5c4f\u5e55"

    invoke-direct {v2, v3}, Lc/c/a/a4/d;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v2, Lc/c/a/a4/d;

    const-string v3, "\u70b9\u4eae\u5c4f\u5e55"

    invoke-direct {v2, v3}, Lc/c/a/a4/d;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v2, Lc/c/a/a4/c;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v3

    new-instance v4, Lc/c/a/x3/m0/i;

    invoke-direct {v4, p1, v0}, Lc/c/a/x3/m0/i;-><init>(Lc/c/a/x3/m0/z;Lc/c/a/a4/g;)V

    invoke-direct {v2, v3, v1, v4}, Lc/c/a/a4/c;-><init>(Landroid/content/Context;Ljava/util/List;Lc/c/a/a4/c$a;)V

    .line 4
    iput-object v2, v0, Lc/c/a/a4/g;->d:Landroidx/recyclerview/widget/RecyclerView$g;

    iget-object p1, v0, Lc/c/a/a4/g;->f:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1, v2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 5
    invoke-virtual {v0}, Lc/c/a/a4/g;->g()V

    return-void
.end method
