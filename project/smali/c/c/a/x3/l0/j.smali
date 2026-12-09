.class public Lc/c/a/x3/l0/j;
.super Landroidx/recyclerview/widget/RecyclerView$g;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/c/a/x3/l0/j$a;,
        Lc/c/a/x3/l0/j$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$g<",
        "Landroidx/recyclerview/widget/RecyclerView$d0;",
        ">;"
    }
.end annotation


# instance fields
.field public c:Lc/c/a/x3/l0/l;

.field public d:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lc/c/a/x3/l0/k;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/c/a/x3/l0/l;Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/c/a/x3/l0/l;",
            "Ljava/util/ArrayList<",
            "Lc/c/a/x3/l0/k;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$g;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/l0/j;->c:Lc/c/a/x3/l0/l;

    iput-object p2, p0, Lc/c/a/x3/l0/j;->d:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    iget-object v0, p0, Lc/c/a/x3/l0/j;->d:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    return v0
.end method

.method public c(I)I
    .locals 0

    return p1
.end method

.method public e(Landroidx/recyclerview/widget/RecyclerView$d0;I)V
    .locals 8

    if-nez p2, :cond_0

    check-cast p1, Lc/c/a/x3/l0/j$a;

    iget-object p2, p1, Lc/c/a/x3/l0/j$a;->t:Landroid/widget/TextView;

    iget-object v0, p0, Lc/c/a/x3/l0/j;->c:Lc/c/a/x3/l0/l;

    iget-object v0, v0, Lc/c/a/x3/l0/l;->g0:Ljava/lang/String;

    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p2, p1, Lc/c/a/x3/l0/j$a;->v:Landroid/widget/TextView;

    iget-object v0, p0, Lc/c/a/x3/l0/j;->c:Lc/c/a/x3/l0/l;

    iget-object v0, v0, Lc/c/a/x3/l0/l;->i0:Ljava/lang/String;

    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p2, p1, Lc/c/a/x3/l0/j$a;->u:Landroid/widget/TextView;

    iget-object v0, p0, Lc/c/a/x3/l0/j;->c:Lc/c/a/x3/l0/l;

    iget-object v0, v0, Lc/c/a/x3/l0/l;->h0:Ljava/lang/String;

    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p2, p1, Lc/c/a/x3/l0/j$a;->w:Landroid/widget/ProgressBar;

    iget-object v0, p0, Lc/c/a/x3/l0/j;->c:Lc/c/a/x3/l0/l;

    iget v0, v0, Lc/c/a/x3/l0/l;->j0:I

    invoke-virtual {p2, v0}, Landroid/widget/ProgressBar;->setMax(I)V

    iget-object p1, p1, Lc/c/a/x3/l0/j$a;->w:Landroid/widget/ProgressBar;

    iget-object p2, p0, Lc/c/a/x3/l0/j;->c:Lc/c/a/x3/l0/l;

    iget p2, p2, Lc/c/a/x3/l0/l;->l0:I

    invoke-virtual {p1, p2}, Landroid/widget/ProgressBar;->setProgress(I)V

    goto/16 :goto_5

    :cond_0
    iget-object v0, p0, Lc/c/a/x3/l0/j;->d:Ljava/util/ArrayList;

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/c/a/x3/l0/k;

    check-cast p1, Lc/c/a/x3/l0/j$b;

    iget-object v1, p0, Lc/c/a/x3/l0/j;->c:Lc/c/a/x3/l0/l;

    .line 1
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, Lc/b/a/b;->c(Landroid/content/Context;)Lc/b/a/n/p;

    move-result-object v2

    .line 2
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object v3

    const-string v4, "You cannot start a load on a fragment before it is attached or after it is destroyed"

    .line 3
    invoke-static {v3, v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    invoke-static {}, Lc/b/a/s/j;->h()Z

    move-result v3

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v3, :cond_1

    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v2, v1}, Lc/b/a/n/p;->b(Landroid/content/Context;)Lc/b/a/i;

    move-result-object v1

    goto :goto_1

    :cond_1
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v3

    if-eqz v3, :cond_2

    iget-object v3, v2, Lc/b/a/n/p;->f:Lc/b/a/n/k;

    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v6

    invoke-interface {v3, v6}, Lc/b/a/n/k;->a(Landroid/app/Activity;)V

    :cond_2
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->j()Lb/m/b/r;

    move-result-object v3

    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object v6

    .line 5
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->B()Z

    move-result v7

    if-eqz v7, :cond_3

    .line 6
    iget-boolean v7, v1, Landroidx/fragment/app/Fragment;->z:Z

    if-nez v7, :cond_3

    .line 7
    iget-object v7, v1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    if-eqz v7, :cond_3

    invoke-virtual {v7}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object v7

    if-eqz v7, :cond_3

    iget-object v7, v1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-virtual {v7}, Landroid/view/View;->getVisibility()I

    move-result v7

    if-nez v7, :cond_3

    const/4 v7, 0x1

    goto :goto_0

    :cond_3
    const/4 v7, 0x0

    .line 8
    :goto_0
    invoke-virtual {v2, v6, v3, v1, v7}, Lc/b/a/n/p;->g(Landroid/content/Context;Lb/m/b/r;Landroidx/fragment/app/Fragment;Z)Lc/b/a/i;

    move-result-object v1

    .line 9
    :goto_1
    new-instance v2, Ljava/io/File;

    iget-object v3, v0, Lc/c/a/x3/l0/k;->a:Ljava/lang/String;

    invoke-direct {v2, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 10
    invoke-virtual {v1}, Lc/b/a/i;->l()Lc/b/a/h;

    move-result-object v1

    .line 11
    invoke-virtual {v1, v2}, Lc/b/a/h;->y(Ljava/lang/Object;)Lc/b/a/h;

    move-result-object v1

    const v2, 0x7f08005c

    .line 12
    invoke-virtual {v1, v2}, Lc/b/a/q/a;->e(I)Lc/b/a/q/a;

    move-result-object v1

    check-cast v1, Lc/b/a/h;

    iget-object v2, p1, Lc/c/a/x3/l0/j$b;->u:Landroid/widget/ImageView;

    invoke-virtual {v1, v2}, Lc/b/a/h;->x(Landroid/widget/ImageView;)Lc/b/a/q/j/i;

    iget-object v1, p1, Lc/c/a/x3/l0/j$b;->z:Landroid/widget/ImageView;

    iget-boolean v2, v0, Lc/c/a/x3/l0/k;->l:Z

    if-eqz v2, :cond_4

    const/4 v2, 0x4

    goto :goto_2

    :cond_4
    const/4 v2, 0x0

    :goto_2
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v1, p1, Lc/c/a/x3/l0/j$b;->t:Landroidx/constraintlayout/widget/ConstraintLayout;

    iget-boolean v2, v0, Lc/c/a/x3/l0/k;->l:Z

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->setSelected(Z)V

    iget-object v1, p1, Lc/c/a/x3/l0/j$b;->y:Landroid/widget/ImageView;

    iget v2, v0, Lc/c/a/x3/l0/k;->i:I

    if-le v2, v4, :cond_5

    goto :goto_3

    :cond_5
    const/16 v5, 0x8

    :goto_3
    invoke-virtual {v1, v5}, Landroid/widget/ImageView;->setVisibility(I)V

    iget v1, v0, Lc/c/a/x3/l0/k;->i:I

    if-le v1, v4, :cond_7

    iget-object v1, p1, Lc/c/a/x3/l0/j$b;->y:Landroid/widget/ImageView;

    iget-boolean v2, v0, Lc/c/a/x3/l0/k;->k:Z

    if-eqz v2, :cond_6

    const v2, 0x7f0800e6

    goto :goto_4

    :cond_6
    const v2, 0x7f0800e5

    :goto_4
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    :cond_7
    iget-object v1, p1, Lc/c/a/x3/l0/j$b;->w:Landroid/widget/TextView;

    iget-object v2, v0, Lc/c/a/x3/l0/k;->b:Ljava/lang/String;

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p1, Lc/c/a/x3/l0/j$b;->v:Landroid/widget/TextView;

    iget-object v2, v0, Lc/c/a/x3/l0/k;->d:Ljava/lang/String;

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p1, Lc/c/a/x3/l0/j$b;->x:Landroid/widget/TextView;

    iget-object v2, v0, Lc/c/a/x3/l0/k;->e:Ljava/lang/String;

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p1, Lc/c/a/x3/l0/j$b;->t:Landroidx/constraintlayout/widget/ConstraintLayout;

    new-instance v2, Lc/c/a/x3/l0/b;

    invoke-direct {v2, p0, p2}, Lc/c/a/x3/l0/b;-><init>(Lc/c/a/x3/l0/j;I)V

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p1, Lc/c/a/x3/l0/j$b;->z:Landroid/widget/ImageView;

    new-instance v1, Lc/c/a/x3/l0/a;

    invoke-direct {v1, p0, v0, p2}, Lc/c/a/x3/l0/a;-><init>(Lc/c/a/x3/l0/j;Lc/c/a/x3/l0/k;I)V

    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :goto_5
    return-void
.end method

.method public f(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$d0;
    .locals 2

    const/4 v0, 0x0

    if-nez p2, :cond_0

    iget-object p2, p0, Lc/c/a/x3/l0/j;->c:Lc/c/a/x3/l0/l;

    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p2

    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p2

    const v1, 0x7f0c005b

    invoke-virtual {p2, v1, p1, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    new-instance p2, Lc/c/a/x3/l0/j$a;

    invoke-direct {p2, p1}, Lc/c/a/x3/l0/j$a;-><init>(Landroid/view/View;)V

    goto :goto_0

    :cond_0
    iget-object p2, p0, Lc/c/a/x3/l0/j;->c:Lc/c/a/x3/l0/l;

    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p2

    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p2

    const v1, 0x7f0c005c

    invoke-virtual {p2, v1, p1, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    new-instance p2, Lc/c/a/x3/l0/j$b;

    invoke-direct {p2, p1}, Lc/c/a/x3/l0/j$b;-><init>(Landroid/view/View;)V

    :goto_0
    return-object p2
.end method

.method public final i(Lc/c/a/x3/l0/k;I)V
    .locals 3

    iget-boolean v0, p1, Lc/c/a/x3/l0/k;->k:Z

    if-nez v0, :cond_0

    invoke-virtual {p0, p2}, Lc/c/a/x3/l0/j;->j(I)V

    :cond_0
    iget-object p2, p0, Lc/c/a/x3/l0/j;->c:Lc/c/a/x3/l0/l;

    iget-object p2, p2, Lc/c/a/x3/l0/l;->e0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    const/4 v0, 0x0

    invoke-virtual {p2, v0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setEnabled(Z)V

    iget-object p2, p0, Lc/c/a/x3/l0/j;->c:Lc/c/a/x3/l0/l;

    .line 1
    iput-object p1, p2, Lc/c/a/x3/l0/l;->m0:Lc/c/a/x3/l0/k;

    iget-object v0, p2, Lc/c/a/x3/l0/l;->b0:Lc/c/a/r3;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p2, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "shell am force-stop "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p1, Lc/c/a/x3/l0/k;->c:Ljava/lang/String;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " 2>&1;echo $?"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p2, Lc/c/a/x3/l0/l;->Y:Ljava/lang/String;

    invoke-static {v1, p1, v0}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Lc/c/a/r3;)V

    return-void
.end method

.method public final j(I)V
    .locals 5

    iget-object v0, p0, Lc/c/a/x3/l0/j;->d:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/c/a/x3/l0/k;

    iget v1, v0, Lc/c/a/x3/l0/k;->i:I

    const/4 v2, 0x1

    if-le v1, v2, :cond_2

    iget-object v1, p0, Lc/c/a/x3/l0/j;->c:Lc/c/a/x3/l0/l;

    iget-object v1, v1, Lc/c/a/x3/l0/l;->e0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    invoke-virtual {v1}, Landroid/view/ViewGroup;->isEnabled()Z

    move-result v1

    if-eqz v1, :cond_2

    iget-boolean v1, v0, Lc/c/a/x3/l0/k;->k:Z

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    iput-boolean v1, v0, Lc/c/a/x3/l0/k;->k:Z

    :goto_0
    iget v1, v0, Lc/c/a/x3/l0/k;->i:I

    if-gt v2, v1, :cond_1

    iget-object v1, p0, Lc/c/a/x3/l0/j;->c:Lc/c/a/x3/l0/l;

    iget-object v1, v1, Lc/c/a/x3/l0/l;->Z:Ljava/util/ArrayList;

    iget v3, v0, Lc/c/a/x3/l0/k;->j:I

    add-int/2addr v3, v2

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/c/a/x3/l0/k;

    iget-object v3, p0, Lc/c/a/x3/l0/j;->d:Ljava/util/ArrayList;

    add-int v4, p1, v2

    invoke-virtual {v3, v4, v1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    iput-boolean v2, v0, Lc/c/a/x3/l0/k;->k:Z

    const/4 v1, 0x1

    :goto_1
    iget v3, v0, Lc/c/a/x3/l0/k;->i:I

    if-gt v1, v3, :cond_1

    iget-object v3, p0, Lc/c/a/x3/l0/j;->d:Ljava/util/ArrayList;

    add-int/lit8 v4, p1, 0x1

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    iget-object p1, p0, Lc/c/a/x3/l0/j;->c:Lc/c/a/x3/l0/l;

    iget-object p1, p1, Lc/c/a/x3/l0/l;->d0:Lc/c/a/x3/l0/j;

    .line 1
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$g;->a:Landroidx/recyclerview/widget/RecyclerView$h;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$h;->b()V

    :cond_2
    return-void
.end method
