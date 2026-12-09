.class public Lc/c/a/o3;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$i;


# instance fields
.field public final synthetic a:Lcom/didjdk/adbhelper/MainActivity;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/MainActivity;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/o3;->a:Lcom/didjdk/adbhelper/MainActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(IFI)V
    .locals 0

    return-void
.end method

.method public b(I)V
    .locals 0

    return-void
.end method

.method public c(I)V
    .locals 5

    iget-object v0, p0, Lc/c/a/o3;->a:Lcom/didjdk/adbhelper/MainActivity;

    iput p1, v0, Lcom/didjdk/adbhelper/MainActivity;->z:I

    invoke-virtual {v0}, Lb/b/c/j;->r()Lb/b/c/a;

    move-result-object v0

    iget-object v1, p0, Lc/c/a/o3;->a:Lcom/didjdk/adbhelper/MainActivity;

    iget-object v1, v1, Lcom/didjdk/adbhelper/MainActivity;->H:Lc/c/a/m3;

    .line 1
    iget-object v1, v1, Lc/c/a/m3;->c:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    .line 2
    invoke-virtual {v0, v1}, Lb/b/c/a;->p(I)V

    iget-object v0, p0, Lc/c/a/o3;->a:Lcom/didjdk/adbhelper/MainActivity;

    iget-object v0, v0, Lcom/didjdk/adbhelper/MainActivity;->I:Lcom/didjdk/adbhelper/MainActivity$c;

    .line 3
    iget-object v0, v0, Lcom/didjdk/adbhelper/MainActivity$c;->h:Lcom/didjdk/adbhelper/MainActivity;

    iget-object v0, v0, Lcom/didjdk/adbhelper/MainActivity;->H:Lc/c/a/m3;

    .line 4
    iget-object v0, v0, Lc/c/a/m3;->a:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/c/a/x3/g0;

    const-string v1, "onPageSelected "

    .line 5
    invoke-static {v1}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, Lc/c/a/o3;->a:Lcom/didjdk/adbhelper/MainActivity;

    iget-object v2, v2, Lcom/didjdk/adbhelper/MainActivity;->H:Lc/c/a/m3;

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, Lc/c/a/m3;->a(I)Lc/c/a/x3/g0;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    iget-boolean v1, v0, Lc/c/a/x3/g0;->V:Z

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->B()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Lc/c/a/x3/g0;->H0()V

    :cond_0
    iget-object v0, p0, Lc/c/a/o3;->a:Lcom/didjdk/adbhelper/MainActivity;

    iget-object v0, v0, Lcom/didjdk/adbhelper/MainActivity;->H:Lc/c/a/m3;

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, Lc/c/a/m3;->a(I)Lc/c/a/x3/g0;

    move-result-object v0

    check-cast v0, Lc/c/a/x3/k0/t;

    const/4 v2, 0x0

    const/16 v4, 0x8

    if-eq p1, v1, :cond_2

    const/4 v0, 0x4

    if-eq p1, v0, :cond_1

    iget-object p1, p0, Lc/c/a/o3;->a:Lcom/didjdk/adbhelper/MainActivity;

    iget-object p1, p1, Lcom/didjdk/adbhelper/MainActivity;->E:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    invoke-virtual {p1, v4}, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;->setVisibility(I)V

    iget-object p1, p0, Lc/c/a/o3;->a:Lcom/didjdk/adbhelper/MainActivity;

    iget-object p1, p1, Lcom/didjdk/adbhelper/MainActivity;->F:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    invoke-virtual {p1, v4}, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;->setVisibility(I)V

    goto :goto_0

    :cond_1
    iget-object p1, p0, Lc/c/a/o3;->a:Lcom/didjdk/adbhelper/MainActivity;

    iget-object p1, p1, Lcom/didjdk/adbhelper/MainActivity;->F:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    invoke-virtual {p1, v4}, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;->setVisibility(I)V

    iget-object p1, p0, Lc/c/a/o3;->a:Lcom/didjdk/adbhelper/MainActivity;

    iget-object p1, p1, Lcom/didjdk/adbhelper/MainActivity;->E:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    invoke-virtual {p1, v2}, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;->setVisibility(I)V

    :goto_0
    iget-object p1, p0, Lc/c/a/o3;->a:Lcom/didjdk/adbhelper/MainActivity;

    iget-object p1, p1, Lcom/didjdk/adbhelper/MainActivity;->G:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v4}, Landroid/widget/LinearLayout;->setVisibility(I)V

    goto :goto_1

    :cond_2
    iget-object p1, p0, Lc/c/a/o3;->a:Lcom/didjdk/adbhelper/MainActivity;

    iget-object p1, p1, Lcom/didjdk/adbhelper/MainActivity;->E:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    invoke-virtual {p1, v4}, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;->setVisibility(I)V

    iget-object p1, p0, Lc/c/a/o3;->a:Lcom/didjdk/adbhelper/MainActivity;

    iget-object p1, p1, Lcom/didjdk/adbhelper/MainActivity;->F:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    invoke-virtual {p1, v2}, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;->setVisibility(I)V

    iget-object p1, p0, Lc/c/a/o3;->a:Lcom/didjdk/adbhelper/MainActivity;

    iget-object v1, p1, Lcom/didjdk/adbhelper/MainActivity;->G:Landroid/widget/LinearLayout;

    iget-object p1, p1, Lcom/didjdk/adbhelper/MainActivity;->F:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    invoke-virtual {v0, v3, v1, p1}, Lc/c/a/x3/k0/t;->P0(ZLandroid/view/View;Landroid/view/View;)V

    :goto_1
    return-void
.end method
