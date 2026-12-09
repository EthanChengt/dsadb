.class public Lc/d/a/a/m/v;
.super Landroidx/recyclerview/widget/RecyclerView$g;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/d/a/a/m/v$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$g<",
        "Lc/d/a/a/m/v$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final c:Lc/d/a/a/m/a;

.field public final d:Lc/d/a/a/m/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/a/a/m/d<",
            "*>;"
        }
    .end annotation
.end field

.field public final e:Lc/d/a/a/m/g$f;

.field public final f:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/a/a/m/d;Lc/d/a/a/m/a;Lc/d/a/a/m/g$f;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lc/d/a/a/m/d<",
            "*>;",
            "Lc/d/a/a/m/a;",
            "Lc/d/a/a/m/g$f;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$g;-><init>()V

    .line 1
    iget-object v0, p3, Lc/d/a/a/m/a;->b:Lc/d/a/a/m/s;

    .line 2
    iget-object v1, p3, Lc/d/a/a/m/a;->c:Lc/d/a/a/m/s;

    .line 3
    iget-object v2, p3, Lc/d/a/a/m/a;->d:Lc/d/a/a/m/s;

    .line 4
    invoke-virtual {v0, v2}, Lc/d/a/a/m/s;->j(Lc/d/a/a/m/s;)I

    move-result v0

    if-gtz v0, :cond_2

    invoke-virtual {v2, v1}, Lc/d/a/a/m/s;->j(Lc/d/a/a/m/s;)I

    move-result v0

    if-gtz v0, :cond_1

    sget v0, Lc/d/a/a/m/t;->f:I

    .line 5
    sget v1, Lc/d/a/a/m/g;->g0:I

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f0700cc

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v1

    mul-int v0, v0, v1

    .line 6
    invoke-static {p1}, Lc/d/a/a/m/o;->K0(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    add-int/2addr v0, p1

    .line 8
    iput v0, p0, Lc/d/a/a/m/v;->f:I

    iput-object p3, p0, Lc/d/a/a/m/v;->c:Lc/d/a/a/m/a;

    iput-object p2, p0, Lc/d/a/a/m/v;->d:Lc/d/a/a/m/d;

    iput-object p4, p0, Lc/d/a/a/m/v;->e:Lc/d/a/a/m/g$f;

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$g;->h(Z)V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "currentPage cannot be after lastPage"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "firstPage cannot be after currentPage"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public a()I
    .locals 1

    iget-object v0, p0, Lc/d/a/a/m/v;->c:Lc/d/a/a/m/a;

    .line 1
    iget v0, v0, Lc/d/a/a/m/a;->g:I

    return v0
.end method

.method public b(I)J
    .locals 2

    iget-object v0, p0, Lc/d/a/a/m/v;->c:Lc/d/a/a/m/a;

    .line 1
    iget-object v0, v0, Lc/d/a/a/m/a;->b:Lc/d/a/a/m/s;

    .line 2
    invoke-virtual {v0, p1}, Lc/d/a/a/m/s;->n(I)Lc/d/a/a/m/s;

    move-result-object p1

    .line 3
    iget-object p1, p1, Lc/d/a/a/m/s;->b:Ljava/util/Calendar;

    invoke-virtual {p1}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v0

    return-wide v0
.end method

.method public e(Landroidx/recyclerview/widget/RecyclerView$d0;I)V
    .locals 3

    check-cast p1, Lc/d/a/a/m/v$a;

    .line 1
    iget-object v0, p0, Lc/d/a/a/m/v;->c:Lc/d/a/a/m/a;

    .line 2
    iget-object v0, v0, Lc/d/a/a/m/a;->b:Lc/d/a/a/m/s;

    .line 3
    invoke-virtual {v0, p2}, Lc/d/a/a/m/s;->n(I)Lc/d/a/a/m/s;

    move-result-object p2

    iget-object v0, p1, Lc/d/a/a/m/v$a;->t:Landroid/widget/TextView;

    .line 4
    iget-object v1, p2, Lc/d/a/a/m/s;->c:Ljava/lang/String;

    .line 5
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p1, Lc/d/a/a/m/v$a;->u:Lcom/google/android/material/datepicker/MaterialCalendarGridView;

    const v0, 0x7f090175

    invoke-virtual {p1, v0}, Landroid/widget/GridView;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/google/android/material/datepicker/MaterialCalendarGridView;

    invoke-virtual {p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->a()Lc/d/a/a/m/t;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->a()Lc/d/a/a/m/t;

    move-result-object v0

    iget-object v0, v0, Lc/d/a/a/m/t;->b:Lc/d/a/a/m/s;

    invoke-virtual {p2, v0}, Lc/d/a/a/m/s;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->a()Lc/d/a/a/m/t;

    move-result-object p2

    invoke-virtual {p2}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    goto :goto_0

    :cond_0
    new-instance v0, Lc/d/a/a/m/t;

    iget-object v1, p0, Lc/d/a/a/m/v;->d:Lc/d/a/a/m/d;

    iget-object v2, p0, Lc/d/a/a/m/v;->c:Lc/d/a/a/m/a;

    invoke-direct {v0, p2, v1, v2}, Lc/d/a/a/m/t;-><init>(Lc/d/a/a/m/s;Lc/d/a/a/m/d;Lc/d/a/a/m/a;)V

    iget p2, p2, Lc/d/a/a/m/s;->f:I

    invoke-virtual {p1, p2}, Landroid/widget/GridView;->setNumColumns(I)V

    invoke-virtual {p1, v0}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->setAdapter(Landroid/widget/ListAdapter;)V

    :goto_0
    new-instance p2, Lc/d/a/a/m/u;

    invoke-direct {p2, p0, p1}, Lc/d/a/a/m/u;-><init>(Lc/d/a/a/m/v;Lcom/google/android/material/datepicker/MaterialCalendarGridView;)V

    invoke-virtual {p1, p2}, Landroid/widget/GridView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    return-void
.end method

.method public f(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$d0;
    .locals 2

    const p2, 0x7f0c006e

    const/4 v0, 0x0

    .line 1
    invoke-static {p1, p2, p1, v0}, Lc/a/a/a/a;->b(Landroid/view/ViewGroup;ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/LinearLayout;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lc/d/a/a/m/o;->K0(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_0

    new-instance p1, Landroidx/recyclerview/widget/RecyclerView$p;

    const/4 v0, -0x1

    iget v1, p0, Lc/d/a/a/m/v;->f:I

    invoke-direct {p1, v0, v1}, Landroidx/recyclerview/widget/RecyclerView$p;-><init>(II)V

    invoke-virtual {p2, p1}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    new-instance p1, Lc/d/a/a/m/v$a;

    const/4 v0, 0x1

    invoke-direct {p1, p2, v0}, Lc/d/a/a/m/v$a;-><init>(Landroid/widget/LinearLayout;Z)V

    goto :goto_0

    :cond_0
    new-instance p1, Lc/d/a/a/m/v$a;

    invoke-direct {p1, p2, v0}, Lc/d/a/a/m/v$a;-><init>(Landroid/widget/LinearLayout;Z)V

    :goto_0
    return-object p1
.end method

.method public i(I)Lc/d/a/a/m/s;
    .locals 1

    iget-object v0, p0, Lc/d/a/a/m/v;->c:Lc/d/a/a/m/a;

    .line 1
    iget-object v0, v0, Lc/d/a/a/m/a;->b:Lc/d/a/a/m/s;

    .line 2
    invoke-virtual {v0, p1}, Lc/d/a/a/m/s;->n(I)Lc/d/a/a/m/s;

    move-result-object p1

    return-object p1
.end method

.method public j(Lc/d/a/a/m/s;)I
    .locals 1

    iget-object v0, p0, Lc/d/a/a/m/v;->c:Lc/d/a/a/m/a;

    .line 1
    iget-object v0, v0, Lc/d/a/a/m/a;->b:Lc/d/a/a/m/s;

    .line 2
    invoke-virtual {v0, p1}, Lc/d/a/a/m/s;->o(Lc/d/a/a/m/s;)I

    move-result p1

    return p1
.end method
