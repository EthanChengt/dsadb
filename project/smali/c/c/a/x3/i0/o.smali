.class public Lc/c/a/x3/i0/o;
.super Landroidx/recyclerview/widget/RecyclerView$g;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/c/a/x3/i0/o$a;,
        Lc/c/a/x3/i0/o$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$g<",
        "Lc/c/a/x3/i0/o$b;",
        ">;"
    }
.end annotation


# instance fields
.field public c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/c/a/x3/i0/u;",
            ">;"
        }
    .end annotation
.end field

.field public d:Lc/c/a/x3/i0/o$a;

.field public e:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/List;Lc/c/a/x3/i0/o$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lc/c/a/x3/i0/u;",
            ">;",
            "Lc/c/a/x3/i0/o$a;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$g;-><init>()V

    iput-object p2, p0, Lc/c/a/x3/i0/o;->c:Ljava/util/List;

    iput-object p3, p0, Lc/c/a/x3/i0/o;->d:Lc/c/a/x3/i0/o$a;

    iput-object p1, p0, Lc/c/a/x3/i0/o;->e:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    iget-object v0, p0, Lc/c/a/x3/i0/o;->c:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method public e(Landroidx/recyclerview/widget/RecyclerView$d0;I)V
    .locals 2

    check-cast p1, Lc/c/a/x3/i0/o$b;

    .line 1
    iget-object v0, p0, Lc/c/a/x3/i0/o;->c:Ljava/util/List;

    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lc/c/a/x3/i0/u;

    iget-object v0, p0, Lc/c/a/x3/i0/o;->e:Landroid/content/Context;

    invoke-static {v0}, Lc/b/a/b;->e(Landroid/content/Context;)Lc/b/a/i;

    move-result-object v0

    iget-object v1, p2, Lc/c/a/x3/i0/u;->p:Ljava/io/File;

    invoke-virtual {v0, v1}, Lc/b/a/i;->n(Ljava/io/File;)Lc/b/a/h;

    move-result-object v0

    const v1, 0x7f08005c

    invoke-virtual {v0, v1}, Lc/b/a/q/a;->e(I)Lc/b/a/q/a;

    move-result-object v0

    check-cast v0, Lc/b/a/h;

    iget-object v1, p1, Lc/c/a/x3/i0/o$b;->u:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Lc/b/a/h;->x(Landroid/widget/ImageView;)Lc/b/a/q/j/i;

    iget-object v0, p1, Lc/c/a/x3/i0/o$b;->v:Landroid/widget/TextView;

    iget-object v1, p2, Lc/c/a/x3/i0/u;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p1, Lc/c/a/x3/i0/o$b;->w:Landroid/widget/TextView;

    iget-object v1, p2, Lc/c/a/x3/i0/u;->d:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p1, Lc/c/a/x3/i0/o$b;->x:Landroid/widget/TextView;

    iget-boolean p2, p2, Lc/c/a/x3/i0/u;->f:Z

    if-eqz p2, :cond_0

    const/16 p2, 0x8

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setVisibility(I)V

    return-void
.end method

.method public f(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$d0;
    .locals 1

    const p2, 0x7f0c0053

    const/4 v0, 0x0

    .line 1
    invoke-static {p1, p2, p1, v0}, Lc/a/a/a/a;->b(Landroid/view/ViewGroup;ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    new-instance p2, Lc/c/a/x3/i0/o$b;

    invoke-direct {p2, p1}, Lc/c/a/x3/i0/o$b;-><init>(Landroid/view/View;)V

    iget-object p1, p2, Lc/c/a/x3/i0/o$b;->t:Landroid/view/View;

    new-instance v0, Lc/c/a/x3/i0/a;

    invoke-direct {v0, p0, p2}, Lc/c/a/x3/i0/a;-><init>(Lc/c/a/x3/i0/o;Lc/c/a/x3/i0/o$b;)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p2, Lc/c/a/x3/i0/o$b;->t:Landroid/view/View;

    new-instance v0, Lc/c/a/x3/i0/b;

    invoke-direct {v0, p0, p2}, Lc/c/a/x3/i0/b;-><init>(Lc/c/a/x3/i0/o;Lc/c/a/x3/i0/o$b;)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    return-object p2
.end method
