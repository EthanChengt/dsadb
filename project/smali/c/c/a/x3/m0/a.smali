.class public final synthetic Lc/c/a/x3/m0/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic a:Lc/c/a/x3/m0/z;

.field public final synthetic b:Lc/c/a/x3/m0/y;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/m0/z;Lc/c/a/x3/m0/y;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/m0/a;->a:Lc/c/a/x3/m0/z;

    iput-object p2, p0, Lc/c/a/x3/m0/a;->b:Lc/c/a/x3/m0/y;

    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 3

    iget-object p1, p0, Lc/c/a/x3/m0/a;->a:Lc/c/a/x3/m0/z;

    iget-object v0, p0, Lc/c/a/x3/m0/a;->b:Lc/c/a/x3/m0/y;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p2, :cond_0

    .line 2
    iget-boolean v1, p1, Lc/c/a/x3/m0/z;->q0:Z

    if-eqz v1, :cond_0

    iget-object p2, p1, Lc/c/a/x3/m0/z;->Z:Lc/c/a/r3;

    if-eqz p2, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p1, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "tcpip 5555"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    new-instance p2, Landroid/os/Handler;

    invoke-direct {p2}, Landroid/os/Handler;-><init>()V

    new-instance v0, Lc/c/a/x3/m0/o;

    invoke-direct {v0, p1}, Lc/c/a/x3/m0/o;-><init>(Lc/c/a/x3/m0/z;)V

    const-wide/16 v1, 0x7d0

    invoke-virtual {p2, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_0

    :cond_0
    if-nez p2, :cond_1

    iget-boolean p2, p1, Lc/c/a/x3/m0/z;->q0:Z

    if-eqz p2, :cond_1

    const p2, 0x7f110029

    invoke-virtual {p1, p2}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object p2

    const/4 v1, 0x0

    iput-boolean v1, p1, Lc/c/a/x3/m0/z;->q0:Z

    const/4 v2, 0x1

    iput-boolean v2, v0, Lc/c/a/x3/m0/y;->e:Z

    iget-object v0, p1, Lc/c/a/x3/m0/z;->C0:Lc/c/a/x3/m0/x;

    .line 3
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView$g;->a:Landroidx/recyclerview/widget/RecyclerView$h;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$h;->b()V

    .line 4
    iput-boolean v2, p1, Lc/c/a/x3/m0/z;->q0:Z

    invoke-virtual {p1, p2, v1}, Lc/c/a/x3/m0/z;->J0(Ljava/lang/String;I)V

    :cond_1
    :goto_0
    return-void
.end method
