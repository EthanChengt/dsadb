.class public Lc/d/a/a/d/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/h/j/j;


# instance fields
.field public final synthetic a:Lcom/google/android/material/appbar/AppBarLayout;


# direct methods
.method public constructor <init>(Lcom/google/android/material/appbar/AppBarLayout;)V
    .locals 0

    iput-object p1, p0, Lc/d/a/a/d/a;->a:Lcom/google/android/material/appbar/AppBarLayout;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Lb/h/j/v;)Lb/h/j/v;
    .locals 2

    iget-object p1, p0, Lc/d/a/a/d/a;->a:Lcom/google/android/material/appbar/AppBarLayout;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    sget-object v0, Lb/h/j/m;->a:Ljava/util/WeakHashMap;

    invoke-virtual {p1}, Landroid/view/View;->getFitsSystemWindows()Z

    move-result v0

    if-eqz v0, :cond_0

    move-object v0, p2

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 3
    :goto_0
    iget-object v1, p1, Lcom/google/android/material/appbar/AppBarLayout;->h:Lb/h/j/v;

    .line 4
    invoke-static {v1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    .line 5
    iput-object v0, p1, Lcom/google/android/material/appbar/AppBarLayout;->h:Lb/h/j/v;

    invoke-virtual {p1}, Lcom/google/android/material/appbar/AppBarLayout;->f()V

    invoke-virtual {p1}, Landroid/widget/LinearLayout;->requestLayout()V

    :cond_1
    return-object p2
.end method
