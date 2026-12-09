.class public Lc/d/a/a/m/z;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lc/d/a/a/m/a0;


# direct methods
.method public constructor <init>(Lc/d/a/a/m/a0;I)V
    .locals 0

    iput-object p1, p0, Lc/d/a/a/m/z;->c:Lc/d/a/a/m/a0;

    iput p2, p0, Lc/d/a/a/m/z;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    iget p1, p0, Lc/d/a/a/m/z;->b:I

    iget-object v0, p0, Lc/d/a/a/m/z;->c:Lc/d/a/a/m/a0;

    .line 1
    iget-object v0, v0, Lc/d/a/a/m/a0;->c:Lc/d/a/a/m/g;

    .line 2
    iget-object v0, v0, Lc/d/a/a/m/g;->Z:Lc/d/a/a/m/s;

    .line 3
    iget v0, v0, Lc/d/a/a/m/s;->d:I

    invoke-static {p1, v0}, Lc/d/a/a/m/s;->k(II)Lc/d/a/a/m/s;

    move-result-object p1

    iget-object v0, p0, Lc/d/a/a/m/z;->c:Lc/d/a/a/m/a0;

    .line 4
    iget-object v0, v0, Lc/d/a/a/m/a0;->c:Lc/d/a/a/m/g;

    .line 5
    invoke-virtual {v0, p1}, Lc/d/a/a/m/g;->I0(Lc/d/a/a/m/s;)V

    iget-object p1, p0, Lc/d/a/a/m/z;->c:Lc/d/a/a/m/a0;

    .line 6
    iget-object p1, p1, Lc/d/a/a/m/a0;->c:Lc/d/a/a/m/g;

    .line 7
    sget-object v0, Lc/d/a/a/m/g$e;->b:Lc/d/a/a/m/g$e;

    invoke-virtual {p1, v0}, Lc/d/a/a/m/g;->J0(Lc/d/a/a/m/g$e;)V

    return-void
.end method
