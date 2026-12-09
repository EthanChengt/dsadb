.class public final synthetic Lc/c/a/x3/i0/e;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic a:Lc/c/a/x3/i0/p;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/i0/p;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/i0/e;->a:Lc/c/a/x3/i0/p;

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 6

    iget-object v0, p0, Lc/c/a/x3/i0/e;->a:Lc/c/a/x3/i0/p;

    .line 1
    iget-object v1, v0, Lc/c/a/x3/i0/p;->m:Ljava/lang/StringBuilder;

    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, v0, Lc/c/a/x3/i0/p;->m:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v1, v0, Lc/c/a/x3/i0/p;->b:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    const/4 v1, 0x0

    if-eqz p1, :cond_3

    iget-object p1, v0, Lc/c/a/x3/i0/p;->m:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v2, "\n"

    invoke-virtual {p1, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    array-length v2, p1

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_2

    aget-object v4, p1, v3

    iget-object v5, v0, Lc/c/a/x3/i0/p;->b:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_1

    iget-object v4, v0, Lc/c/a/x3/i0/p;->i:Lc/c/a/x3/i0/q;

    iget-object v4, v4, Lc/c/a/x3/i0/q;->Y:Ljava/util/ArrayList;

    iget v5, v0, Lc/c/a/x3/i0/p;->p:I

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lc/c/a/x3/i0/u;

    invoke-static {v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v4, v0, Lc/c/a/x3/i0/p;->i:Lc/c/a/x3/i0/q;

    iget-object v4, v4, Lc/c/a/x3/i0/q;->b0:Lc/c/a/x3/i0/o;

    iget v5, v0, Lc/c/a/x3/i0/p;->p:I

    invoke-virtual {v4, v5}, Landroidx/recyclerview/widget/RecyclerView$g;->d(I)V

    iget v4, v0, Lc/c/a/x3/i0/p;->q:I

    if-eqz v4, :cond_0

    iget v5, v0, Lc/c/a/x3/i0/p;->p:I

    if-ne v5, v4, :cond_0

    invoke-virtual {v0}, Lc/c/a/x3/i0/p;->d()V

    goto :goto_1

    :cond_0
    iget-object v4, v0, Lc/c/a/x3/i0/p;->i:Lc/c/a/x3/i0/q;

    iget-object v4, v4, Lc/c/a/x3/i0/q;->f0:Landroid/widget/ProgressBar;

    iget v5, v0, Lc/c/a/x3/i0/p;->p:I

    invoke-virtual {v4, v5}, Landroid/widget/ProgressBar;->setProgress(I)V

    :goto_1
    iget v4, v0, Lc/c/a/x3/i0/p;->p:I

    add-int/lit8 v4, v4, 0x1

    iput v4, v0, Lc/c/a/x3/i0/p;->p:I

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    iget-object p1, v0, Lc/c/a/x3/i0/p;->m:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v0

    invoke-virtual {p1, v1, v0}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_3
    return v1
.end method
