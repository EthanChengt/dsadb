.class public Lc/d/a/a/m/j;
.super Landroidx/recyclerview/widget/RecyclerView$t;
.source ""


# instance fields
.field public final synthetic a:Lc/d/a/a/m/v;

.field public final synthetic b:Lcom/google/android/material/button/MaterialButton;

.field public final synthetic c:Lc/d/a/a/m/g;


# direct methods
.method public constructor <init>(Lc/d/a/a/m/g;Lc/d/a/a/m/v;Lcom/google/android/material/button/MaterialButton;)V
    .locals 0

    iput-object p1, p0, Lc/d/a/a/m/j;->c:Lc/d/a/a/m/g;

    iput-object p2, p0, Lc/d/a/a/m/j;->a:Lc/d/a/a/m/v;

    iput-object p3, p0, Lc/d/a/a/m/j;->b:Lcom/google/android/material/button/MaterialButton;

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$t;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 0

    if-nez p2, :cond_0

    iget-object p2, p0, Lc/d/a/a/m/j;->b:Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {p2}, Landroid/widget/Button;->getText()Ljava/lang/CharSequence;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/view/ViewGroup;->announceForAccessibility(Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method

.method public b(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 0

    iget-object p1, p0, Lc/d/a/a/m/j;->c:Lc/d/a/a/m/g;

    invoke-virtual {p1}, Lc/d/a/a/m/g;->G0()Landroidx/recyclerview/widget/LinearLayoutManager;

    move-result-object p1

    if-gez p2, :cond_0

    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->i1()I

    move-result p1

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->k1()I

    move-result p1

    :goto_0
    iget-object p2, p0, Lc/d/a/a/m/j;->c:Lc/d/a/a/m/g;

    iget-object p3, p0, Lc/d/a/a/m/j;->a:Lc/d/a/a/m/v;

    invoke-virtual {p3, p1}, Lc/d/a/a/m/v;->i(I)Lc/d/a/a/m/s;

    move-result-object p3

    .line 1
    iput-object p3, p2, Lc/d/a/a/m/g;->Z:Lc/d/a/a/m/s;

    .line 2
    iget-object p2, p0, Lc/d/a/a/m/j;->b:Lcom/google/android/material/button/MaterialButton;

    iget-object p3, p0, Lc/d/a/a/m/j;->a:Lc/d/a/a/m/v;

    .line 3
    iget-object p3, p3, Lc/d/a/a/m/v;->c:Lc/d/a/a/m/a;

    .line 4
    iget-object p3, p3, Lc/d/a/a/m/a;->b:Lc/d/a/a/m/s;

    .line 5
    invoke-virtual {p3, p1}, Lc/d/a/a/m/s;->n(I)Lc/d/a/a/m/s;

    move-result-object p1

    .line 6
    iget-object p1, p1, Lc/d/a/a/m/s;->c:Ljava/lang/String;

    .line 7
    invoke-virtual {p2, p1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method
