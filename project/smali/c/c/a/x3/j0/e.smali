.class public Lc/c/a/x3/j0/e;
.super Landroidx/recyclerview/widget/RecyclerView$g;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/c/a/x3/j0/e$b;,
        Lc/c/a/x3/j0/e$a;,
        Lc/c/a/x3/j0/e$c;,
        Lc/c/a/x3/j0/e$d;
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
.field public c:Lc/c/a/x3/j0/d;

.field public d:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lc/c/a/x3/j0/e$d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/c/a/x3/j0/d;)V
    .locals 0

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$g;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/j0/e;->c:Lc/c/a/x3/j0/d;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/j0/e;->d:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    iget-object v0, p0, Lc/c/a/x3/j0/e;->d:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    return v0
.end method

.method public c(I)I
    .locals 1

    iget-object v0, p0, Lc/c/a/x3/j0/e;->d:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/c/a/x3/j0/e$d;

    iget p1, p1, Lc/c/a/x3/j0/e$d;->a:I

    return p1
.end method

.method public e(Landroidx/recyclerview/widget/RecyclerView$d0;I)V
    .locals 2

    iget-object v0, p0, Lc/c/a/x3/j0/e;->d:Ljava/util/ArrayList;

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/c/a/x3/j0/e$d;

    iget v0, v0, Lc/c/a/x3/j0/e$d;->a:I

    if-eqz v0, :cond_2

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    goto :goto_1

    :cond_0
    check-cast p1, Lc/c/a/x3/j0/e$c;

    iget-object v0, p1, Lc/c/a/x3/j0/e$c;->t:Landroid/widget/TextView;

    iget-object v1, p0, Lc/c/a/x3/j0/e;->d:Ljava/util/ArrayList;

    invoke-virtual {v1, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/c/a/x3/j0/e$d;

    iget-object v1, v1, Lc/c/a/x3/j0/e$d;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p1, Lc/c/a/x3/j0/e$c;->u:Landroid/widget/TextView;

    iget-object v0, p0, Lc/c/a/x3/j0/e;->d:Ljava/util/ArrayList;

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lc/c/a/x3/j0/e$d;

    iget-object p2, p2, Lc/c/a/x3/j0/e$d;->d:Ljava/lang/String;

    goto :goto_0

    :cond_1
    check-cast p1, Lc/c/a/x3/j0/e$a;

    iget-object p1, p1, Lc/c/a/x3/j0/e$a;->t:Landroid/widget/TextView;

    iget-object v0, p0, Lc/c/a/x3/j0/e;->d:Ljava/util/ArrayList;

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lc/c/a/x3/j0/e$d;

    iget-object p2, p2, Lc/c/a/x3/j0/e$d;->b:Ljava/lang/String;

    :goto_0
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_2
    check-cast p1, Lc/c/a/x3/j0/e$b;

    :goto_1
    return-void
.end method

.method public f(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$d0;
    .locals 10

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eqz p2, :cond_2

    if-eq p2, v0, :cond_1

    const/4 v0, 0x2

    if-ne p2, v0, :cond_0

    const p2, 0x7f0c0054

    invoke-static {p1, p2, p1, v1}, Lc/a/a/a/a;->b(Landroid/view/ViewGroup;ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    new-instance p2, Lc/c/a/x3/j0/e$c;

    invoke-direct {p2, p1}, Lc/c/a/x3/j0/e$c;-><init>(Landroid/view/View;)V

    goto/16 :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Unexpected value: "

    invoke-static {v0, p2}, Lc/a/a/a/a;->l(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    const p2, 0x7f0c0055

    invoke-static {p1, p2, p1, v1}, Lc/a/a/a/a;->b(Landroid/view/ViewGroup;ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    new-instance p2, Lc/c/a/x3/j0/e$a;

    invoke-direct {p2, p1}, Lc/c/a/x3/j0/e$a;-><init>(Landroid/view/View;)V

    goto/16 :goto_2

    :cond_2
    const p2, 0x7f0c0056

    invoke-static {p1, p2, p1, v1}, Lc/a/a/a/a;->b(Landroid/view/ViewGroup;ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    new-instance p2, Lc/c/a/x3/j0/e$b;

    invoke-direct {p2, p1}, Lc/c/a/x3/j0/e$b;-><init>(Landroid/view/View;)V

    iget-object p1, p2, Lc/c/a/x3/j0/e$b;->t:Landroid/widget/TextView;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, p0, Lc/c/a/x3/j0/e;->c:Lc/c/a/x3/j0/d;

    iget-object v3, v3, Lc/c/a/x3/j0/d;->o0:Ljava/util/Map;

    const-string v4, "ro.product.manufacturer"

    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-static {v3}, Lb/s/m;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lc/c/a/x3/j0/e;->c:Lc/c/a/x3/j0/d;

    iget-object v3, v3, Lc/c/a/x3/j0/d;->o0:Ljava/util/Map;

    const-string v4, "ro.product.model"

    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p2, Lc/c/a/x3/j0/e$b;->u:Landroid/widget/TextView;

    const-string v2, "Android "

    invoke-static {v2}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v3, p0, Lc/c/a/x3/j0/e;->c:Lc/c/a/x3/j0/d;

    iget-object v3, v3, Lc/c/a/x3/j0/d;->o0:Ljava/util/Map;

    const-string v4, "ro.build.version.release"

    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    const-string v4, ""

    invoke-static {v3, v4}, Lb/s/m;->p(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p2, Lc/c/a/x3/j0/e$b;->v:Landroid/widget/TextView;

    iget-object v2, p0, Lc/c/a/x3/j0/e;->c:Lc/c/a/x3/j0/d;

    iget-object v2, v2, Lc/c/a/x3/j0/d;->p0:Ljava/util/Map;

    const-string v3, "Physical size"

    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, Lb/s/m;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p2, Lc/c/a/x3/j0/e$b;->x:Landroid/widget/TextView;

    iget-object v2, p0, Lc/c/a/x3/j0/e;->c:Lc/c/a/x3/j0/d;

    iget-object v2, v2, Lc/c/a/x3/j0/d;->q0:Ljava/util/Map;

    const-string v3, "MemTotal"

    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    const/high16 v3, 0x44800000    # 1024.0f

    :try_start_0
    const-string v5, " kB"

    .line 1
    invoke-virtual {v2, v5, v4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v2

    int-to-float v2, v2

    div-float v4, v2, v3

    cmpl-float v2, v2, v3

    if-ltz v2, :cond_3

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "%.2f"

    new-array v6, v0, [Ljava/lang/Object;

    div-float/2addr v4, v3

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    aput-object v4, v6, v1

    invoke-static {v5, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " GB"

    goto :goto_0

    :cond_3
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "%.0f"

    new-array v6, v0, [Ljava/lang/Object;

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    aput-object v4, v6, v1

    invoke-static {v5, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " MB"

    :goto_0
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    const/4 v2, 0x0

    .line 2
    :goto_1
    invoke-static {v2}, Lb/s/m;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p2, Lc/c/a/x3/j0/e$b;->w:Landroid/widget/TextView;

    iget-object v2, p0, Lc/c/a/x3/j0/e;->c:Lc/c/a/x3/j0/d;

    iget-object v2, v2, Lc/c/a/x3/j0/d;->r0:Ljava/util/Map;

    const-string v4, "Hardware"

    invoke-interface {v2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, Lb/s/m;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, Lc/c/a/x3/j0/e;->c:Lc/c/a/x3/j0/d;

    iget-object p1, p1, Lc/c/a/x3/j0/d;->t0:Ljava/util/Map;

    const-string v2, "/data"

    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1, v0}, Lb/s/m;->l(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p1

    const-string v0, "-"

    invoke-static {p1, v0}, Lb/s/m;->p(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v4, p0, Lc/c/a/x3/j0/e;->c:Lc/c/a/x3/j0/d;

    iget-object v4, v4, Lc/c/a/x3/j0/d;->t0:Ljava/util/Map;

    invoke-interface {v4, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    const/4 v4, 0x3

    invoke-static {v2, v4}, Lb/s/m;->l(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v0}, Lb/s/m;->p(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v2, p2, Lc/c/a/x3/j0/e$b;->y:Landroid/widget/TextView;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, p0, Lc/c/a/x3/j0/e;->c:Lc/c/a/x3/j0/d;

    const v6, 0x7f110133

    invoke-virtual {v5, v6}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "/"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, Lc/c/a/x3/j0/e;->c:Lc/c/a/x3/j0/d;

    const v6, 0x7f110137

    invoke-virtual {v5, v6}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v2, p2, Lc/c/a/x3/j0/e$b;->z:Landroid/widget/ProgressBar;

    const/16 v4, 0x64

    invoke-virtual {v2, v4}, Landroid/widget/ProgressBar;->setMax(I)V

    iget-object v2, p2, Lc/c/a/x3/j0/e$b;->z:Landroid/widget/ProgressBar;

    const-string v5, "KB"

    const-string v6, "GB"

    const-string v7, "\\s"

    .line 3
    :try_start_1
    invoke-virtual {v0, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v8

    aget-object v8, v8, v1

    invoke-static {v8}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v8

    invoke-virtual {p1, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v7

    aget-object v7, v7, v1

    invoke-static {v7}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v7

    invoke-virtual {v0, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v9

    if-eqz v9, :cond_4

    mul-float v8, v8, v3

    :cond_4
    invoke-virtual {p1, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_5

    mul-float v7, v7, v3

    :cond_5
    invoke-virtual {v0, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_6

    div-float/2addr v8, v3

    :cond_6
    invoke-virtual {p1, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    if-eqz p1, :cond_7

    div-float/2addr v7, v3

    :cond_7
    div-float/2addr v8, v7

    const/high16 p1, 0x42c80000    # 100.0f

    mul-float v8, v8, p1

    float-to-int v1, v8

    :catch_1
    sub-int/2addr v4, v1

    .line 4
    invoke-virtual {v2, v4}, Landroid/widget/ProgressBar;->setProgress(I)V

    :goto_2
    return-object p2
.end method

.method public i(Ljava/lang/String;)V
    .locals 2

    new-instance v0, Lc/c/a/x3/j0/e$d;

    invoke-direct {v0, p0}, Lc/c/a/x3/j0/e$d;-><init>(Lc/c/a/x3/j0/e;)V

    const/4 v1, 0x1

    iput v1, v0, Lc/c/a/x3/j0/e$d;->a:I

    iput-object p1, v0, Lc/c/a/x3/j0/e$d;->b:Ljava/lang/String;

    iget-object p1, p0, Lc/c/a/x3/j0/e;->d:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public j(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    if-nez p2, :cond_0

    return-void

    :cond_0
    new-instance v0, Lc/c/a/x3/j0/e$d;

    invoke-direct {v0, p0}, Lc/c/a/x3/j0/e$d;-><init>(Lc/c/a/x3/j0/e;)V

    const/4 v1, 0x2

    iput v1, v0, Lc/c/a/x3/j0/e$d;->a:I

    iput-object p1, v0, Lc/c/a/x3/j0/e$d;->c:Ljava/lang/String;

    iput-object p2, v0, Lc/c/a/x3/j0/e$d;->d:Ljava/lang/String;

    iget-object p1, p0, Lc/c/a/x3/j0/e;->d:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method
