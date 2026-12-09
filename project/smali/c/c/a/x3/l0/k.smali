.class public Lc/c/a/x3/l0/k;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Ljava/lang/String;

.field public f:Ljava/io/File;

.field public g:Z

.field public h:I

.field public i:I

.field public j:I

.field public k:Z

.field public l:Z

.field public m:Z

.field public n:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, Lc/c/a/x3/l0/k;->i:I

    iput-boolean v0, p0, Lc/c/a/x3/l0/k;->k:Z

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/c/a/x3/l0/k;->l:Z

    iput-boolean v0, p0, Lc/c/a/x3/l0/k;->m:Z

    iput-boolean v0, p0, Lc/c/a/x3/l0/k;->n:Z

    iput v0, p0, Lc/c/a/x3/l0/k;->i:I

    return-void
.end method

.method public constructor <init>(Lc/c/a/x3/l0/k;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, Lc/c/a/x3/l0/k;->i:I

    iput-boolean v0, p0, Lc/c/a/x3/l0/k;->k:Z

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/c/a/x3/l0/k;->l:Z

    iput-boolean v0, p0, Lc/c/a/x3/l0/k;->m:Z

    iput-boolean v0, p0, Lc/c/a/x3/l0/k;->n:Z

    iget-object v0, p1, Lc/c/a/x3/l0/k;->b:Ljava/lang/String;

    iput-object v0, p0, Lc/c/a/x3/l0/k;->b:Ljava/lang/String;

    iget-object v0, p1, Lc/c/a/x3/l0/k;->d:Ljava/lang/String;

    iput-object v0, p0, Lc/c/a/x3/l0/k;->d:Ljava/lang/String;

    iget-object v0, p1, Lc/c/a/x3/l0/k;->c:Ljava/lang/String;

    iput-object v0, p0, Lc/c/a/x3/l0/k;->c:Ljava/lang/String;

    iget-object v0, p1, Lc/c/a/x3/l0/k;->a:Ljava/lang/String;

    iput-object v0, p0, Lc/c/a/x3/l0/k;->a:Ljava/lang/String;

    iget-boolean v0, p1, Lc/c/a/x3/l0/k;->g:Z

    iput-boolean v0, p0, Lc/c/a/x3/l0/k;->g:Z

    iget-object v0, p1, Lc/c/a/x3/l0/k;->f:Ljava/io/File;

    iput-object v0, p0, Lc/c/a/x3/l0/k;->f:Ljava/io/File;

    iget v0, p1, Lc/c/a/x3/l0/k;->h:I

    iput v0, p0, Lc/c/a/x3/l0/k;->h:I

    iget-boolean v0, p1, Lc/c/a/x3/l0/k;->m:Z

    iput-boolean v0, p0, Lc/c/a/x3/l0/k;->m:Z

    iget-boolean p1, p1, Lc/c/a/x3/l0/k;->n:Z

    iput-boolean p1, p0, Lc/c/a/x3/l0/k;->n:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 6

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, Lc/c/a/x3/l0/k;->i:I

    iput-boolean v0, p0, Lc/c/a/x3/l0/k;->k:Z

    const/4 v1, 0x0

    iput-boolean v1, p0, Lc/c/a/x3/l0/k;->l:Z

    iput-boolean v1, p0, Lc/c/a/x3/l0/k;->m:Z

    iput-boolean v1, p0, Lc/c/a/x3/l0/k;->n:Z

    const-string v2, ":"

    const/4 v3, 0x2

    invoke-virtual {p1, v2, v3}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object p1

    aget-object v3, p1, v1

    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v3

    const-string v4, "\\D"

    const-string v5, ""

    .line 1
    invoke-virtual {v3, v4, v5}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v3

    iput v3, p0, Lc/c/a/x3/l0/k;->h:I

    invoke-static {v3}, Lc/c/a/x3/l0/k;->a(I)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lc/c/a/x3/l0/k;->e:Ljava/lang/String;

    .line 2
    aget-object v3, p1, v0

    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v3

    const-string v4, "\\("

    .line 3
    invoke-virtual {v3, v4}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v3

    aget-object v3, v3, v1

    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lc/c/a/x3/l0/k;->b:Ljava/lang/String;

    invoke-virtual {v3, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_0

    iget-object v3, p0, Lc/c/a/x3/l0/k;->b:Ljava/lang/String;

    invoke-virtual {v3, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    aget-object v1, v2, v1

    goto :goto_0

    :cond_0
    iget-object v2, p0, Lc/c/a/x3/l0/k;->b:Ljava/lang/String;

    const-string v3, "@"

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, p0, Lc/c/a/x3/l0/k;->b:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    aget-object v1, v2, v1

    goto :goto_0

    :cond_1
    iget-object v1, p0, Lc/c/a/x3/l0/k;->b:Ljava/lang/String;

    :goto_0
    iput-object v1, p0, Lc/c/a/x3/l0/k;->c:Ljava/lang/String;

    .line 4
    aget-object p1, p1, v0

    invoke-virtual {p1, v4}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    aget-object p1, p1, v0

    const-string v1, "\\s"

    invoke-virtual {p1, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    aget-object p1, p1, v0

    return-void
.end method

.method public static a(I)Ljava/lang/String;
    .locals 4

    const/4 v0, 0x0

    const/4 v1, 0x1

    const/high16 v2, 0x44800000    # 1024.0f

    const/high16 v3, 0x100000

    if-le p0, v3, :cond_0

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    new-array v1, v1, [Ljava/lang/Object;

    int-to-float p0, p0

    div-float/2addr p0, v2

    div-float/2addr p0, v2

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    aput-object p0, v1, v0

    const-string p0, "%.2f"

    invoke-static {p0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, " GB"

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    const/16 v3, 0x400

    if-le p0, v3, :cond_1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    new-array v1, v1, [Ljava/lang/Object;

    int-to-float p0, p0

    div-float/2addr p0, v2

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    aput-object p0, v1, v0

    const-string p0, "%.1f"

    invoke-static {p0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, " MB"

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, " KB"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
