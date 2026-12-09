.class public final synthetic Lc/c/a/x3/l0/b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/x3/l0/j;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/l0/j;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/l0/b;->b:Lc/c/a/x3/l0/j;

    iput p2, p0, Lc/c/a/x3/l0/b;->c:I

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Lc/c/a/x3/l0/b;->b:Lc/c/a/x3/l0/j;

    iget v0, p0, Lc/c/a/x3/l0/b;->c:I

    .line 1
    invoke-virtual {p1, v0}, Lc/c/a/x3/l0/j;->j(I)V

    return-void
.end method
