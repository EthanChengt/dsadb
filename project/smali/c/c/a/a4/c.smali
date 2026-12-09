.class public Lc/c/a/a4/c;
.super Landroidx/recyclerview/widget/RecyclerView$g;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/c/a/a4/c$b;,
        Lc/c/a/a4/c$a;,
        Lc/c/a/a4/c$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$g<",
        "Lc/c/a/a4/c$c;",
        ">;"
    }
.end annotation


# instance fields
.field public c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/c/a/a4/d;",
            ">;"
        }
    .end annotation
.end field

.field public d:Lc/c/a/a4/c$a;

.field public e:Lc/c/a/a4/c$b;

.field public f:Z

.field public g:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lc/c/a/a4/d;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$g;-><init>()V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lc/c/a/a4/c;->f:Z

    iput-boolean p1, p0, Lc/c/a/a4/c;->g:Z

    iput-object p2, p0, Lc/c/a/a4/c;->c:Ljava/util/List;

    const/4 p1, 0x1

    iput-boolean p1, p0, Lc/c/a/a4/c;->f:Z

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/util/List;Lc/c/a/a4/c$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lc/c/a/a4/d;",
            ">;",
            "Lc/c/a/a4/c$a;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$g;-><init>()V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lc/c/a/a4/c;->f:Z

    iput-boolean p1, p0, Lc/c/a/a4/c;->g:Z

    iput-object p2, p0, Lc/c/a/a4/c;->c:Ljava/util/List;

    iput-object p3, p0, Lc/c/a/a4/c;->d:Lc/c/a/a4/c$a;

    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    iget-object v0, p0, Lc/c/a/a4/c;->c:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method public e(Landroidx/recyclerview/widget/RecyclerView$d0;I)V
    .locals 2

    check-cast p1, Lc/c/a/a4/c$c;

    .line 1
    iget-object v0, p0, Lc/c/a/a4/c;->c:Ljava/util/List;

    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lc/c/a/a4/d;

    iget-boolean v0, p0, Lc/c/a/a4/c;->f:Z

    if-nez v0, :cond_1

    iget-object v0, p1, Lc/c/a/a4/c$c;->t:Landroid/view/View;

    iget-boolean v1, p2, Lc/c/a/a4/d;->d:Z

    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    iget-boolean v0, p2, Lc/c/a/a4/d;->c:Z

    if-eqz v0, :cond_0

    iget-object v0, p1, Lc/c/a/a4/c$c;->u:Landroid/widget/ImageView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v0, p1, Lc/c/a/a4/c$c;->u:Landroid/widget/ImageView;

    iget v1, p2, Lc/c/a/a4/d;->a:I

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p1, Lc/c/a/a4/c$c;->u:Landroid/widget/ImageView;

    iget-boolean v1, p2, Lc/c/a/a4/d;->d:Z

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setEnabled(Z)V

    goto :goto_0

    :cond_0
    iget-object v0, p1, Lc/c/a/a4/c$c;->u:Landroid/widget/ImageView;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    :goto_0
    iget-object v0, p1, Lc/c/a/a4/c$c;->v:Landroid/widget/TextView;

    iget-object v1, p2, Lc/c/a/a4/d;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p1, Lc/c/a/a4/c$c;->v:Landroid/widget/TextView;

    iget-boolean p2, p2, Lc/c/a/a4/d;->d:Z

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setEnabled(Z)V

    iget-object p2, p1, Lc/c/a/a4/c$c;->t:Landroid/view/View;

    new-instance v0, Lc/c/a/a4/a;

    invoke-direct {v0, p0, p1}, Lc/c/a/a4/a;-><init>(Lc/c/a/a4/c;Lc/c/a/a4/c$c;)V

    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-boolean p2, p0, Lc/c/a/a4/c;->g:Z

    if-eqz p2, :cond_2

    iget-object p2, p1, Lc/c/a/a4/c$c;->t:Landroid/view/View;

    new-instance v0, Lc/c/a/a4/b;

    invoke-direct {v0, p0, p1}, Lc/c/a/a4/b;-><init>(Lc/c/a/a4/c;Lc/c/a/a4/c$c;)V

    invoke-virtual {p2, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    goto :goto_1

    :cond_1
    iget-object v0, p1, Lc/c/a/a4/c$c;->v:Landroid/widget/TextView;

    iget-object v1, p2, Lc/c/a/a4/d;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p1, Lc/c/a/a4/c$c;->w:Landroid/widget/TextView;

    iget-object p2, p2, Lc/c/a/a4/d;->e:Ljava/lang/String;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_2
    :goto_1
    return-void
.end method

.method public f(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$d0;
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p2

    iget-boolean v0, p0, Lc/c/a/a4/c;->f:Z

    if-eqz v0, :cond_0

    const v0, 0x7f0c0058

    goto :goto_0

    :cond_0
    const v0, 0x7f0c0057

    :goto_0
    const/4 v1, 0x0

    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    new-instance p2, Lc/c/a/a4/c$c;

    invoke-direct {p2, p0, p1}, Lc/c/a/a4/c$c;-><init>(Lc/c/a/a4/c;Landroid/view/View;)V

    return-object p2
.end method
