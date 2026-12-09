.class public Lc/c/a/x3/m0/x;
.super Landroidx/recyclerview/widget/RecyclerView$g;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/c/a/x3/m0/x$a;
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
.field public c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/c/a/x3/m0/y;",
            ">;"
        }
    .end annotation
.end field

.field public d:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lc/c/a/x3/m0/y;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$g;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/m0/x;->d:Landroid/content/Context;

    iput-object p2, p0, Lc/c/a/x3/m0/x;->c:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    iget-object v0, p0, Lc/c/a/x3/m0/x;->c:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method public e(Landroidx/recyclerview/widget/RecyclerView$d0;I)V
    .locals 2

    iget-object v0, p0, Lc/c/a/x3/m0/x;->c:Ljava/util/List;

    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lc/c/a/x3/m0/y;

    check-cast p1, Lc/c/a/x3/m0/x$a;

    iget-object v0, p0, Lc/c/a/x3/m0/x;->d:Landroid/content/Context;

    invoke-static {v0}, Lc/b/a/b;->e(Landroid/content/Context;)Lc/b/a/i;

    move-result-object v0

    iget v1, p2, Lc/c/a/x3/m0/y;->a:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/b/a/i;->o(Ljava/lang/Integer;)Lc/b/a/h;

    move-result-object v0

    iget-object v1, p1, Lc/c/a/x3/m0/x$a;->u:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Lc/b/a/h;->x(Landroid/widget/ImageView;)Lc/b/a/q/j/i;

    iget-object v0, p1, Lc/c/a/x3/m0/x$a;->v:Landroid/widget/TextView;

    iget-object v1, p2, Lc/c/a/x3/m0/y;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p1, Lc/c/a/x3/m0/x$a;->w:Landroid/widget/TextView;

    iget-object v1, p2, Lc/c/a/x3/m0/y;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p1, Lc/c/a/x3/m0/x$a;->x:Landroid/widget/Switch;

    iget-boolean v1, p2, Lc/c/a/x3/m0/y;->d:Z

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    const/16 v1, 0x8

    :goto_0
    invoke-virtual {v0, v1}, Landroid/widget/Switch;->setVisibility(I)V

    iget-object v0, p1, Lc/c/a/x3/m0/x$a;->x:Landroid/widget/Switch;

    iget-boolean v1, p2, Lc/c/a/x3/m0/y;->e:Z

    invoke-virtual {v0, v1}, Landroid/widget/Switch;->setChecked(Z)V

    iget-object v0, p1, Lc/c/a/x3/m0/x$a;->x:Landroid/widget/Switch;

    iget-object v1, p2, Lc/c/a/x3/m0/y;->g:Landroid/widget/CompoundButton$OnCheckedChangeListener;

    invoke-virtual {v0, v1}, Landroid/widget/Switch;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object p1, p1, Lc/c/a/x3/m0/x$a;->t:Landroid/view/View;

    iget-object p2, p2, Lc/c/a/x3/m0/y;->f:Landroid/view/View$OnClickListener;

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public f(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$d0;
    .locals 1

    const p2, 0x7f0c005d

    const/4 v0, 0x0

    .line 1
    invoke-static {p1, p2, p1, v0}, Lc/a/a/a/a;->b(Landroid/view/ViewGroup;ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    new-instance p2, Lc/c/a/x3/m0/x$a;

    invoke-direct {p2, p0, p1}, Lc/c/a/x3/m0/x$a;-><init>(Lc/c/a/x3/m0/x;Landroid/view/View;)V

    return-object p2
.end method
