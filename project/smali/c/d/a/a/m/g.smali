.class public final Lc/d/a/a/m/g;
.super Lc/d/a/a/m/x;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/d/a/a/m/g$f;,
        Lc/d/a/a/m/g$e;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Ljava/lang/Object;",
        ">",
        "Lc/d/a/a/m/x<",
        "TS;>;"
    }
.end annotation


# static fields
.field public static final synthetic g0:I


# instance fields
.field public W:I

.field public X:Lc/d/a/a/m/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/a/a/m/d<",
            "TS;>;"
        }
    .end annotation
.end field

.field public Y:Lc/d/a/a/m/a;

.field public Z:Lc/d/a/a/m/s;

.field public a0:Lc/d/a/a/m/g$e;

.field public b0:Lc/d/a/a/m/c;

.field public c0:Landroidx/recyclerview/widget/RecyclerView;

.field public d0:Landroidx/recyclerview/widget/RecyclerView;

.field public e0:Landroid/view/View;

.field public f0:Landroid/view/View;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc/d/a/a/m/x;-><init>()V

    return-void
.end method


# virtual methods
.method public G0()Landroidx/recyclerview/widget/LinearLayoutManager;
    .locals 1

    iget-object v0, p0, Lc/d/a/a/m/g;->d0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    return-object v0
.end method

.method public final H0(I)V
    .locals 2

    iget-object v0, p0, Lc/d/a/a/m/g;->d0:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Lc/d/a/a/m/g$a;

    invoke-direct {v1, p0, p1}, Lc/d/a/a/m/g$a;-><init>(Lc/d/a/a/m/g;I)V

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public I0(Lc/d/a/a/m/s;)V
    .locals 6

    iget-object v0, p0, Lc/d/a/a/m/g;->d0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    move-result-object v0

    check-cast v0, Lc/d/a/a/m/v;

    .line 1
    iget-object v1, v0, Lc/d/a/a/m/v;->c:Lc/d/a/a/m/a;

    .line 2
    iget-object v1, v1, Lc/d/a/a/m/a;->b:Lc/d/a/a/m/s;

    .line 3
    invoke-virtual {v1, p1}, Lc/d/a/a/m/s;->o(Lc/d/a/a/m/s;)I

    move-result v1

    .line 4
    iget-object v2, p0, Lc/d/a/a/m/g;->Z:Lc/d/a/a/m/s;

    invoke-virtual {v0, v2}, Lc/d/a/a/m/v;->j(Lc/d/a/a/m/s;)I

    move-result v0

    sub-int v0, v1, v0

    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    move-result v2

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x3

    if-le v2, v5, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    if-lez v0, :cond_1

    goto :goto_1

    :cond_1
    const/4 v3, 0x0

    :goto_1
    iput-object p1, p0, Lc/d/a/a/m/g;->Z:Lc/d/a/a/m/s;

    if-eqz v2, :cond_2

    if-eqz v3, :cond_2

    iget-object p1, p0, Lc/d/a/a/m/g;->d0:Landroidx/recyclerview/widget/RecyclerView;

    add-int/lit8 v0, v1, -0x3

    goto :goto_2

    :cond_2
    if-eqz v2, :cond_3

    iget-object p1, p0, Lc/d/a/a/m/g;->d0:Landroidx/recyclerview/widget/RecyclerView;

    add-int/lit8 v0, v1, 0x3

    :goto_2
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    :cond_3
    invoke-virtual {p0, v1}, Lc/d/a/a/m/g;->H0(I)V

    return-void
.end method

.method public J0(Lc/d/a/a/m/g$e;)V
    .locals 4

    iput-object p1, p0, Lc/d/a/a/m/g;->a0:Lc/d/a/a/m/g$e;

    sget-object v0, Lc/d/a/a/m/g$e;->c:Lc/d/a/a/m/g$e;

    const/16 v1, 0x8

    const/4 v2, 0x0

    if-ne p1, v0, :cond_0

    iget-object p1, p0, Lc/d/a/a/m/g;->c0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    move-result-object p1

    iget-object v0, p0, Lc/d/a/a/m/g;->c0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    move-result-object v0

    check-cast v0, Lc/d/a/a/m/a0;

    iget-object v3, p0, Lc/d/a/a/m/g;->Z:Lc/d/a/a/m/s;

    iget v3, v3, Lc/d/a/a/m/s;->e:I

    invoke-virtual {v0, v3}, Lc/d/a/a/m/a0;->i(I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$o;->K0(I)V

    iget-object p1, p0, Lc/d/a/a/m/g;->e0:Landroid/view/View;

    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, Lc/d/a/a/m/g;->f0:Landroid/view/View;

    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    goto :goto_0

    :cond_0
    sget-object v0, Lc/d/a/a/m/g$e;->b:Lc/d/a/a/m/g$e;

    if-ne p1, v0, :cond_1

    iget-object p1, p0, Lc/d/a/a/m/g;->e0:Landroid/view/View;

    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, Lc/d/a/a/m/g;->f0:Landroid/view/View;

    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, Lc/d/a/a/m/g;->Z:Lc/d/a/a/m/s;

    invoke-virtual {p0, p1}, Lc/d/a/a/m/g;->I0(Lc/d/a/a/m/s;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public L(Landroid/os/Bundle;)V
    .locals 1

    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->L(Landroid/os/Bundle;)V

    if-nez p1, :cond_0

    .line 1
    iget-object p1, p0, Landroidx/fragment/app/Fragment;->g:Landroid/os/Bundle;

    :cond_0
    const-string v0, "THEME_RES_ID_KEY"

    .line 2
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lc/d/a/a/m/g;->W:I

    const-string v0, "GRID_SELECTOR_KEY"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Lc/d/a/a/m/d;

    iput-object v0, p0, Lc/d/a/a/m/g;->X:Lc/d/a/a/m/d;

    const-string v0, "CALENDAR_CONSTRAINTS_KEY"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Lc/d/a/a/m/a;

    iput-object v0, p0, Lc/d/a/a/m/g;->Y:Lc/d/a/a/m/a;

    const-string v0, "CURRENT_MONTH_KEY"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/a/a/m/s;

    iput-object p1, p0, Lc/d/a/a/m/g;->Z:Lc/d/a/a/m/s;

    return-void
.end method

.method public P(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 10

    new-instance p3, Landroid/view/ContextThemeWrapper;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object v0

    iget v1, p0, Lc/d/a/a/m/g;->W:I

    invoke-direct {p3, v0, v1}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    new-instance v0, Lc/d/a/a/m/c;

    invoke-direct {v0, p3}, Lc/d/a/a/m/c;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lc/d/a/a/m/g;->b0:Lc/d/a/a/m/c;

    invoke-virtual {p1, p3}, Landroid/view/LayoutInflater;->cloneInContext(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iget-object v0, p0, Lc/d/a/a/m/g;->Y:Lc/d/a/a/m/a;

    .line 1
    iget-object v0, v0, Lc/d/a/a/m/a;->b:Lc/d/a/a/m/s;

    .line 2
    invoke-static {p3}, Lc/d/a/a/m/o;->K0(Landroid/content/Context;)Z

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_0

    const v1, 0x7f0c0071

    const/4 v9, 0x1

    goto :goto_0

    :cond_0
    const v1, 0x7f0c006c

    const/4 v9, 0x0

    :goto_0
    invoke-virtual {p1, v1, p2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    const p2, 0x7f090182

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/GridView;

    new-instance v1, Lc/d/a/a/m/g$b;

    invoke-direct {v1, p0}, Lc/d/a/a/m/g$b;-><init>(Lc/d/a/a/m/g;)V

    invoke-static {p2, v1}, Lb/h/j/m;->t(Landroid/view/View;Lb/h/j/a;)V

    new-instance v1, Lc/d/a/a/m/f;

    invoke-direct {v1}, Lc/d/a/a/m/f;-><init>()V

    invoke-virtual {p2, v1}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    iget v0, v0, Lc/d/a/a/m/s;->f:I

    invoke-virtual {p2, v0}, Landroid/widget/GridView;->setNumColumns(I)V

    invoke-virtual {p2, v3}, Landroid/widget/GridView;->setEnabled(Z)V

    const p2, 0x7f090185

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    iput-object p2, p0, Lc/d/a/a/m/g;->d0:Landroidx/recyclerview/widget/RecyclerView;

    new-instance p2, Lc/d/a/a/m/g$c;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object v6

    const/4 v8, 0x0

    move-object v4, p2

    move-object v5, p0

    move v7, v9

    invoke-direct/range {v4 .. v9}, Lc/d/a/a/m/g$c;-><init>(Lc/d/a/a/m/g;Landroid/content/Context;IZI)V

    iget-object v0, p0, Lc/d/a/a/m/g;->d0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    iget-object p2, p0, Lc/d/a/a/m/g;->d0:Landroidx/recyclerview/widget/RecyclerView;

    const-string v0, "MONTHS_VIEW_GROUP_TAG"

    invoke-virtual {p2, v0}, Landroid/view/ViewGroup;->setTag(Ljava/lang/Object;)V

    new-instance p2, Lc/d/a/a/m/v;

    iget-object v0, p0, Lc/d/a/a/m/g;->X:Lc/d/a/a/m/d;

    iget-object v1, p0, Lc/d/a/a/m/g;->Y:Lc/d/a/a/m/a;

    new-instance v4, Lc/d/a/a/m/g$d;

    invoke-direct {v4, p0}, Lc/d/a/a/m/g$d;-><init>(Lc/d/a/a/m/g;)V

    invoke-direct {p2, p3, v0, v1, v4}, Lc/d/a/a/m/v;-><init>(Landroid/content/Context;Lc/d/a/a/m/d;Lc/d/a/a/m/a;Lc/d/a/a/m/g$f;)V

    iget-object v0, p0, Lc/d/a/a/m/g;->d0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    invoke-virtual {p3}, Landroid/view/ContextThemeWrapper;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f0a000e

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getInteger(I)I

    move-result v0

    const v1, 0x7f090188

    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroidx/recyclerview/widget/RecyclerView;

    iput-object v4, p0, Lc/d/a/a/m/g;->c0:Landroidx/recyclerview/widget/RecyclerView;

    if-eqz v4, :cond_1

    invoke-virtual {v4, v2}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    iget-object v4, p0, Lc/d/a/a/m/g;->c0:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v5, Landroidx/recyclerview/widget/GridLayoutManager;

    invoke-direct {v5, p3, v0, v2, v3}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;IIZ)V

    invoke-virtual {v4, v5}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    iget-object v0, p0, Lc/d/a/a/m/g;->c0:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v2, Lc/d/a/a/m/a0;

    invoke-direct {v2, p0}, Lc/d/a/a/m/a0;-><init>(Lc/d/a/a/m/g;)V

    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    iget-object v0, p0, Lc/d/a/a/m/g;->c0:Landroidx/recyclerview/widget/RecyclerView;

    .line 3
    new-instance v2, Lc/d/a/a/m/h;

    invoke-direct {v2, p0}, Lc/d/a/a/m/h;-><init>(Lc/d/a/a/m/g;)V

    .line 4
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->addItemDecoration(Landroidx/recyclerview/widget/RecyclerView$n;)V

    :cond_1
    const v0, 0x7f090177

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    if-eqz v2, :cond_2

    .line 5
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lcom/google/android/material/button/MaterialButton;

    const-string v2, "SELECTOR_TOGGLE_TAG"

    invoke-virtual {v0, v2}, Landroid/widget/Button;->setTag(Ljava/lang/Object;)V

    new-instance v2, Lc/d/a/a/m/i;

    invoke-direct {v2, p0}, Lc/d/a/a/m/i;-><init>(Lc/d/a/a/m/g;)V

    invoke-static {v0, v2}, Lb/h/j/m;->t(Landroid/view/View;Lb/h/j/a;)V

    const v2, 0x7f090179

    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Lcom/google/android/material/button/MaterialButton;

    const-string v3, "NAVIGATION_PREV_TAG"

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setTag(Ljava/lang/Object;)V

    const v3, 0x7f090178

    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Lcom/google/android/material/button/MaterialButton;

    const-string v4, "NAVIGATION_NEXT_TAG"

    invoke-virtual {v3, v4}, Landroid/widget/Button;->setTag(Ljava/lang/Object;)V

    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    iput-object v1, p0, Lc/d/a/a/m/g;->e0:Landroid/view/View;

    const v1, 0x7f090181

    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    iput-object v1, p0, Lc/d/a/a/m/g;->f0:Landroid/view/View;

    sget-object v1, Lc/d/a/a/m/g$e;->b:Lc/d/a/a/m/g$e;

    invoke-virtual {p0, v1}, Lc/d/a/a/m/g;->J0(Lc/d/a/a/m/g$e;)V

    iget-object v1, p0, Lc/d/a/a/m/g;->Z:Lc/d/a/a/m/s;

    .line 6
    iget-object v1, v1, Lc/d/a/a/m/s;->c:Ljava/lang/String;

    .line 7
    invoke-virtual {v0, v1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p0, Lc/d/a/a/m/g;->d0:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v4, Lc/d/a/a/m/j;

    invoke-direct {v4, p0, p2, v0}, Lc/d/a/a/m/j;-><init>(Lc/d/a/a/m/g;Lc/d/a/a/m/v;Lcom/google/android/material/button/MaterialButton;)V

    invoke-virtual {v1, v4}, Landroidx/recyclerview/widget/RecyclerView;->addOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    new-instance v1, Lc/d/a/a/m/k;

    invoke-direct {v1, p0}, Lc/d/a/a/m/k;-><init>(Lc/d/a/a/m/g;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance v0, Lc/d/a/a/m/l;

    invoke-direct {v0, p0, p2}, Lc/d/a/a/m/l;-><init>(Lc/d/a/a/m/g;Lc/d/a/a/m/v;)V

    invoke-virtual {v3, v0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance v0, Lc/d/a/a/m/m;

    invoke-direct {v0, p0, p2}, Lc/d/a/a/m/m;-><init>(Lc/d/a/a/m/g;Lc/d/a/a/m/v;)V

    invoke-virtual {v2, v0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 8
    :cond_2
    invoke-static {p3}, Lc/d/a/a/m/o;->K0(Landroid/content/Context;)Z

    move-result p3

    if-nez p3, :cond_6

    new-instance p3, Lb/t/b/p;

    invoke-direct {p3}, Lb/t/b/p;-><init>()V

    iget-object v0, p0, Lc/d/a/a/m/g;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 9
    iget-object v1, p3, Lb/t/b/w;->a:Landroidx/recyclerview/widget/RecyclerView;

    if-ne v1, v0, :cond_3

    goto :goto_1

    :cond_3
    if-eqz v1, :cond_4

    .line 10
    iget-object v2, p3, Lb/t/b/w;->c:Landroidx/recyclerview/widget/RecyclerView$t;

    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView;->removeOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    iget-object v1, p3, Lb/t/b/w;->a:Landroidx/recyclerview/widget/RecyclerView;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView;->setOnFlingListener(Landroidx/recyclerview/widget/RecyclerView$r;)V

    .line 11
    :cond_4
    iput-object v0, p3, Lb/t/b/w;->a:Landroidx/recyclerview/widget/RecyclerView;

    if-eqz v0, :cond_6

    .line 12
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getOnFlingListener()Landroidx/recyclerview/widget/RecyclerView$r;

    move-result-object v0

    if-nez v0, :cond_5

    iget-object v0, p3, Lb/t/b/w;->a:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p3, Lb/t/b/w;->c:Landroidx/recyclerview/widget/RecyclerView$t;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->addOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    iget-object v0, p3, Lb/t/b/w;->a:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p3}, Landroidx/recyclerview/widget/RecyclerView;->setOnFlingListener(Landroidx/recyclerview/widget/RecyclerView$r;)V

    .line 13
    new-instance v0, Landroid/widget/Scroller;

    iget-object v1, p3, Lb/t/b/w;->a:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v1

    new-instance v2, Landroid/view/animation/DecelerateInterpolator;

    invoke-direct {v2}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    invoke-direct {v0, v1, v2}, Landroid/widget/Scroller;-><init>(Landroid/content/Context;Landroid/view/animation/Interpolator;)V

    iput-object v0, p3, Lb/t/b/w;->b:Landroid/widget/Scroller;

    invoke-virtual {p3}, Lb/t/b/w;->c()V

    goto :goto_1

    .line 14
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "An instance of OnFlingListener already set."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 15
    :cond_6
    :goto_1
    iget-object p3, p0, Lc/d/a/a/m/g;->d0:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v0, p0, Lc/d/a/a/m/g;->Z:Lc/d/a/a/m/s;

    invoke-virtual {p2, v0}, Lc/d/a/a/m/v;->j(Lc/d/a/a/m/s;)I

    move-result p2

    invoke-virtual {p3, p2}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    return-object p1
.end method

.method public g0(Landroid/os/Bundle;)V
    .locals 2

    iget v0, p0, Lc/d/a/a/m/g;->W:I

    const-string v1, "THEME_RES_ID_KEY"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    iget-object v0, p0, Lc/d/a/a/m/g;->X:Lc/d/a/a/m/d;

    const-string v1, "GRID_SELECTOR_KEY"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    iget-object v0, p0, Lc/d/a/a/m/g;->Y:Lc/d/a/a/m/a;

    const-string v1, "CALENDAR_CONSTRAINTS_KEY"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    iget-object v0, p0, Lc/d/a/a/m/g;->Z:Lc/d/a/a/m/s;

    const-string v1, "CURRENT_MONTH_KEY"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    return-void
.end method
