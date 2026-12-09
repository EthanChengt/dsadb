.class public Lc/c/a/x3/l0/l;
.super Lc/c/a/x3/g0;
.source ""


# static fields
.field public static final synthetic n0:I


# instance fields
.field public X:Ljava/lang/String;

.field public Y:Ljava/lang/String;

.field public Z:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lc/c/a/x3/l0/k;",
            ">;"
        }
    .end annotation
.end field

.field public a0:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lc/c/a/x3/l0/k;",
            ">;"
        }
    .end annotation
.end field

.field public b0:Lc/c/a/r3;

.field public c0:Ljava/lang/StringBuilder;

.field public d0:Lc/c/a/x3/l0/j;

.field public e0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

.field public f0:Lc/c/a/x3/i0/q;

.field public g0:Ljava/lang/String;

.field public h0:Ljava/lang/String;

.field public i0:Ljava/lang/String;

.field public j0:I

.field public k0:I

.field public l0:I

.field public m0:Lc/c/a/x3/l0/k;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lc/c/a/x3/g0;-><init>()V

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/x3/l0/l;->X:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/x3/l0/l;->Y:Ljava/lang/String;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lc/c/a/x3/l0/l;->Z:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lc/c/a/x3/l0/l;->a0:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public H0()V
    .locals 3

    invoke-super {p0}, Lc/c/a/x3/g0;->H0()V

    iget-object v0, p0, Lc/c/a/x3/l0/l;->e0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    invoke-virtual {p0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v0

    iget-object v0, v0, Lcom/didjdk/adbhelper/MainActivity;->H:Lc/c/a/m3;

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Lc/c/a/m3;->a(I)Lc/c/a/x3/g0;

    move-result-object v0

    check-cast v0, Lc/c/a/x3/i0/q;

    iput-object v0, p0, Lc/c/a/x3/l0/l;->f0:Lc/c/a/x3/i0/q;

    iget-object v1, v0, Lc/c/a/x3/i0/q;->x0:Lc/c/a/x3/i0/p;

    if-nez v1, :cond_0

    invoke-virtual {v0}, Lc/c/a/x3/i0/q;->H0()V

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v0, p0, Lc/c/a/x3/l0/l;->c0:Ljava/lang/StringBuilder;

    new-instance v0, Lc/c/a/r3;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-direct {v0, v1}, Lc/c/a/r3;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lc/c/a/x3/l0/l;->b0:Lc/c/a/r3;

    new-instance v1, Landroid/os/Handler;

    new-instance v2, Lc/c/a/x3/l0/d;

    invoke-direct {v2, p0}, Lc/c/a/x3/l0/d;-><init>(Lc/c/a/x3/l0/l;)V

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    iput-object v1, v0, Lc/c/a/r3;->j:Landroid/os/Handler;

    iget-object v0, p0, Lc/c/a/x3/l0/l;->b0:Lc/c/a/r3;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "shell dumpsys meminfo;echo "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lc/c/a/x3/l0/l;->X:Ljava/lang/String;

    invoke-static {v1, v2, v0}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Lc/c/a/r3;)V

    return-void
.end method

.method public P(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    const p3, 0x7f0c004b

    const/4 v0, 0x0

    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    const p2, 0x7f090213

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    iput-object p2, p0, Lc/c/a/x3/l0/l;->e0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    new-instance p3, Lc/c/a/x3/l0/i;

    invoke-direct {p3, p0}, Lc/c/a/x3/l0/i;-><init>(Lc/c/a/x3/l0/l;)V

    invoke-virtual {p2, p3}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$h;)V

    const p2, 0x7f0901c7

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    new-instance p3, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    invoke-direct {p3, v0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    invoke-virtual {p2, p3}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    new-instance p3, Lc/c/a/x3/l0/j;

    iget-object v0, p0, Lc/c/a/x3/l0/l;->a0:Ljava/util/ArrayList;

    invoke-direct {p3, p0, v0}, Lc/c/a/x3/l0/j;-><init>(Lc/c/a/x3/l0/l;Ljava/util/ArrayList;)V

    iput-object p3, p0, Lc/c/a/x3/l0/l;->d0:Lc/c/a/x3/l0/j;

    invoke-virtual {p2, p3}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    invoke-virtual {p0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object p2

    iget-object p2, p2, Lcom/didjdk/adbhelper/MainActivity;->H:Lc/c/a/m3;

    iget-object p2, p2, Lc/c/a/m3;->a:Ljava/util/List;

    const/4 p3, 0x5

    invoke-interface {p2, p3, p0}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object p2

    iget p2, p2, Lcom/didjdk/adbhelper/MainActivity;->z:I

    if-ne p2, p3, :cond_0

    invoke-virtual {p0}, Lc/c/a/x3/l0/l;->H0()V

    :cond_0
    return-object p1
.end method
