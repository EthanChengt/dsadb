.class public Lc/c/a/x3/k0/p;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/x3/k0/q$b;

.field public final synthetic c:Lc/c/a/x3/k0/q;


# direct methods
.method public constructor <init>(Lc/c/a/x3/k0/q;Lc/c/a/x3/k0/q$b;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/x3/k0/p;->c:Lc/c/a/x3/k0/q;

    iput-object p2, p0, Lc/c/a/x3/k0/p;->b:Lc/c/a/x3/k0/q$b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    iget-object p1, p0, Lc/c/a/x3/k0/p;->b:Lc/c/a/x3/k0/q$b;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$d0;->e()I

    move-result p1

    iget-object v0, p0, Lc/c/a/x3/k0/p;->c:Lc/c/a/x3/k0/q;

    .line 1
    iget-object v0, v0, Lc/c/a/x3/k0/q;->d:Lc/c/a/x3/k0/q$a;

    .line 2
    check-cast v0, Lc/c/a/x3/k0/t$i;

    .line 3
    iget-object v0, v0, Lc/c/a/x3/k0/t$i;->a:Lc/c/a/x3/k0/t;

    iget-object v1, v0, Lc/c/a/x3/k0/t;->X:Ljava/util/List;

    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/c/a/x3/k0/v;

    .line 4
    invoke-virtual {v0, p1}, Lc/c/a/x3/k0/t;->K0(Lc/c/a/x3/k0/v;)V

    return-void
.end method
