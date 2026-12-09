.class public final synthetic Lc/c/a/x3/l0/c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/x3/l0/j;

.field public final synthetic c:Lc/c/a/x3/l0/k;

.field public final synthetic d:I

.field public final synthetic e:Lc/c/a/a4/h;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/l0/j;Lc/c/a/x3/l0/k;ILc/c/a/a4/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/l0/c;->b:Lc/c/a/x3/l0/j;

    iput-object p2, p0, Lc/c/a/x3/l0/c;->c:Lc/c/a/x3/l0/k;

    iput p3, p0, Lc/c/a/x3/l0/c;->d:I

    iput-object p4, p0, Lc/c/a/x3/l0/c;->e:Lc/c/a/a4/h;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    iget-object p1, p0, Lc/c/a/x3/l0/c;->b:Lc/c/a/x3/l0/j;

    iget-object v0, p0, Lc/c/a/x3/l0/c;->c:Lc/c/a/x3/l0/k;

    iget v1, p0, Lc/c/a/x3/l0/c;->d:I

    iget-object v2, p0, Lc/c/a/x3/l0/c;->e:Lc/c/a/a4/h;

    .line 1
    invoke-virtual {p1, v0, v1}, Lc/c/a/x3/l0/j;->i(Lc/c/a/x3/l0/k;I)V

    .line 2
    iget-object p1, v2, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method
