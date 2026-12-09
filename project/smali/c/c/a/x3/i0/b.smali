.class public final synthetic Lc/c/a/x3/i0/b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/x3/i0/o;

.field public final synthetic c:Lc/c/a/x3/i0/o$b;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/i0/o;Lc/c/a/x3/i0/o$b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/i0/b;->b:Lc/c/a/x3/i0/o;

    iput-object p2, p0, Lc/c/a/x3/i0/b;->c:Lc/c/a/x3/i0/o$b;

    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 1

    iget-object p1, p0, Lc/c/a/x3/i0/b;->b:Lc/c/a/x3/i0/o;

    iget-object v0, p0, Lc/c/a/x3/i0/b;->c:Lc/c/a/x3/i0/o$b;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$d0;->e()I

    iget-object p1, p1, Lc/c/a/x3/i0/o;->d:Lc/c/a/x3/i0/o$a;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x1

    return p1
.end method
