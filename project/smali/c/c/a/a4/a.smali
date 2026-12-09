.class public final synthetic Lc/c/a/a4/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/a4/c;

.field public final synthetic c:Lc/c/a/a4/c$c;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/a4/c;Lc/c/a/a4/c$c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/a4/a;->b:Lc/c/a/a4/c;

    iput-object p2, p0, Lc/c/a/a4/a;->c:Lc/c/a/a4/c$c;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Lc/c/a/a4/a;->b:Lc/c/a/a4/c;

    iget-object v0, p0, Lc/c/a/a4/a;->c:Lc/c/a/a4/c$c;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$d0;->e()I

    move-result v0

    iget-object p1, p1, Lc/c/a/a4/c;->d:Lc/c/a/a4/c$a;

    invoke-interface {p1, v0}, Lc/c/a/a4/c$a;->a(I)V

    return-void
.end method
