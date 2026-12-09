.class public Lc/c/a/x3/k0/q;
.super Landroidx/recyclerview/widget/RecyclerView$g;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/c/a/x3/k0/q$a;,
        Lc/c/a/x3/k0/q$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$g<",
        "Lc/c/a/x3/k0/q$b;",
        ">;"
    }
.end annotation


# instance fields
.field public c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/c/a/x3/k0/v;",
            ">;"
        }
    .end annotation
.end field

.field public d:Lc/c/a/x3/k0/q$a;

.field public e:Z


# direct methods
.method public constructor <init>(Ljava/util/List;Lc/c/a/x3/k0/q$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lc/c/a/x3/k0/v;",
            ">;",
            "Lc/c/a/x3/k0/q$a;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$g;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/c/a/x3/k0/q;->e:Z

    iput-object p1, p0, Lc/c/a/x3/k0/q;->c:Ljava/util/List;

    iput-object p2, p0, Lc/c/a/x3/k0/q;->d:Lc/c/a/x3/k0/q$a;

    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    iget-object v0, p0, Lc/c/a/x3/k0/q;->c:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method public e(Landroidx/recyclerview/widget/RecyclerView$d0;I)V
    .locals 3

    check-cast p1, Lc/c/a/x3/k0/q$b;

    .line 1
    iget-object v0, p0, Lc/c/a/x3/k0/q;->c:Ljava/util/List;

    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lc/c/a/x3/k0/v;

    iget-object v0, p1, Lc/c/a/x3/k0/q$b;->u:Landroid/widget/ImageView;

    iget v1, p2, Lc/c/a/x3/k0/v;->o:I

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p1, Lc/c/a/x3/k0/q$b;->v:Landroid/widget/TextView;

    iget-object v1, p2, Lc/c/a/x3/k0/v;->i:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p1, Lc/c/a/x3/k0/q$b;->w:Landroid/widget/TextView;

    iget-object v1, p2, Lc/c/a/x3/k0/v;->k:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p1, Lc/c/a/x3/k0/q$b;->x:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p2, Lc/c/a/x3/k0/v;->g:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p2, Lc/c/a/x3/k0/v;->h:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p1, Lc/c/a/x3/k0/q$b;->y:Landroid/widget/CheckBox;

    iget-boolean p2, p2, Lc/c/a/x3/k0/v;->r:Z

    invoke-virtual {v0, p2}, Landroid/widget/CheckBox;->setChecked(Z)V

    iget-object p1, p1, Lc/c/a/x3/k0/q$b;->y:Landroid/widget/CheckBox;

    .line 2
    iget-boolean p2, p0, Lc/c/a/x3/k0/q;->e:Z

    if-eqz p2, :cond_0

    const/4 p2, 0x0

    goto :goto_0

    :cond_0
    const/4 p2, 0x4

    .line 3
    :goto_0
    invoke-virtual {p1, p2}, Landroid/widget/CheckBox;->setVisibility(I)V

    return-void
.end method

.method public f(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$d0;
    .locals 1

    const p2, 0x7f0c0059

    const/4 v0, 0x0

    .line 1
    invoke-static {p1, p2, p1, v0}, Lc/a/a/a/a;->b(Landroid/view/ViewGroup;ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    new-instance p2, Lc/c/a/x3/k0/q$b;

    invoke-direct {p2, p1}, Lc/c/a/x3/k0/q$b;-><init>(Landroid/view/View;)V

    iget-object p1, p2, Lc/c/a/x3/k0/q$b;->t:Landroid/view/View;

    new-instance v0, Lc/c/a/x3/k0/n;

    invoke-direct {v0, p0, p2}, Lc/c/a/x3/k0/n;-><init>(Lc/c/a/x3/k0/q;Lc/c/a/x3/k0/q$b;)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p2, Lc/c/a/x3/k0/q$b;->t:Landroid/view/View;

    new-instance v0, Lc/c/a/x3/k0/o;

    invoke-direct {v0, p0, p2}, Lc/c/a/x3/k0/o;-><init>(Lc/c/a/x3/k0/q;Lc/c/a/x3/k0/q$b;)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    iget-object p1, p2, Lc/c/a/x3/k0/q$b;->y:Landroid/widget/CheckBox;

    new-instance v0, Lc/c/a/x3/k0/p;

    invoke-direct {v0, p0, p2}, Lc/c/a/x3/k0/p;-><init>(Lc/c/a/x3/k0/q;Lc/c/a/x3/k0/q$b;)V

    invoke-virtual {p1, v0}, Landroid/widget/CheckBox;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-object p2
.end method
