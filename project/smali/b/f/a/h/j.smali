.class public Lb/f/a/h/j;
.super Lb/f/a/h/l;
.source ""


# instance fields
.field public c:Lb/f/a/h/c;

.field public d:Lb/f/a/h/j;

.field public e:F

.field public f:Lb/f/a/h/j;

.field public g:F

.field public h:I

.field public i:Lb/f/a/h/j;

.field public j:Lb/f/a/h/k;

.field public k:I

.field public l:Lb/f/a/h/k;

.field public m:I


# direct methods
.method public constructor <init>(Lb/f/a/h/c;)V
    .locals 2

    invoke-direct {p0}, Lb/f/a/h/l;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lb/f/a/h/j;->h:I

    const/4 v0, 0x0

    iput-object v0, p0, Lb/f/a/h/j;->j:Lb/f/a/h/k;

    const/4 v1, 0x1

    iput v1, p0, Lb/f/a/h/j;->k:I

    iput-object v0, p0, Lb/f/a/h/j;->l:Lb/f/a/h/k;

    iput v1, p0, Lb/f/a/h/j;->m:I

    iput-object p1, p0, Lb/f/a/h/j;->c:Lb/f/a/h/c;

    return-void
.end method


# virtual methods
.method public d()V
    .locals 9

    iget v0, p0, Lb/f/a/h/l;->b:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    iget v0, p0, Lb/f/a/h/j;->h:I

    const/4 v2, 0x4

    if-ne v0, v2, :cond_1

    return-void

    :cond_1
    iget-object v2, p0, Lb/f/a/h/j;->j:Lb/f/a/h/k;

    if-eqz v2, :cond_3

    iget v3, v2, Lb/f/a/h/l;->b:I

    if-eq v3, v1, :cond_2

    return-void

    :cond_2
    iget v3, p0, Lb/f/a/h/j;->k:I

    int-to-float v3, v3

    iget v2, v2, Lb/f/a/h/k;->c:F

    mul-float v3, v3, v2

    iput v3, p0, Lb/f/a/h/j;->e:F

    :cond_3
    iget-object v2, p0, Lb/f/a/h/j;->l:Lb/f/a/h/k;

    if-eqz v2, :cond_5

    iget v3, v2, Lb/f/a/h/l;->b:I

    if-eq v3, v1, :cond_4

    return-void

    :cond_4
    iget v2, v2, Lb/f/a/h/k;->c:F

    :cond_5
    if-ne v0, v1, :cond_8

    iget-object v2, p0, Lb/f/a/h/j;->d:Lb/f/a/h/j;

    if-eqz v2, :cond_6

    iget v3, v2, Lb/f/a/h/l;->b:I

    if-ne v3, v1, :cond_8

    :cond_6
    if-nez v2, :cond_7

    iput-object p0, p0, Lb/f/a/h/j;->f:Lb/f/a/h/j;

    iget v0, p0, Lb/f/a/h/j;->e:F

    goto :goto_0

    :cond_7
    iget-object v0, v2, Lb/f/a/h/j;->f:Lb/f/a/h/j;

    iput-object v0, p0, Lb/f/a/h/j;->f:Lb/f/a/h/j;

    iget v0, v2, Lb/f/a/h/j;->g:F

    iget v1, p0, Lb/f/a/h/j;->e:F

    add-float/2addr v0, v1

    :goto_0
    iput v0, p0, Lb/f/a/h/j;->g:F

    invoke-virtual {p0}, Lb/f/a/h/l;->a()V

    goto/16 :goto_7

    :cond_8
    const/4 v2, 0x2

    if-ne v0, v2, :cond_10

    iget-object v2, p0, Lb/f/a/h/j;->d:Lb/f/a/h/j;

    if-eqz v2, :cond_10

    iget v3, v2, Lb/f/a/h/l;->b:I

    if-ne v3, v1, :cond_10

    iget-object v3, p0, Lb/f/a/h/j;->i:Lb/f/a/h/j;

    if-eqz v3, :cond_10

    iget-object v4, v3, Lb/f/a/h/j;->d:Lb/f/a/h/j;

    if-eqz v4, :cond_10

    iget v5, v4, Lb/f/a/h/l;->b:I

    if-ne v5, v1, :cond_10

    iget-object v0, v2, Lb/f/a/h/j;->f:Lb/f/a/h/j;

    iput-object v0, p0, Lb/f/a/h/j;->f:Lb/f/a/h/j;

    iget-object v0, v4, Lb/f/a/h/j;->f:Lb/f/a/h/j;

    iput-object v0, v3, Lb/f/a/h/j;->f:Lb/f/a/h/j;

    iget-object v0, p0, Lb/f/a/h/j;->c:Lb/f/a/h/c;

    iget-object v3, v0, Lb/f/a/h/c;->c:Lb/f/a/h/c$b;

    sget-object v5, Lb/f/a/h/c$b;->e:Lb/f/a/h/c$b;

    const/4 v6, 0x0

    if-eq v3, v5, :cond_a

    sget-object v7, Lb/f/a/h/c$b;->f:Lb/f/a/h/c$b;

    if-ne v3, v7, :cond_9

    goto :goto_1

    :cond_9
    const/4 v1, 0x0

    :cond_a
    :goto_1
    if-eqz v1, :cond_b

    iget v2, v2, Lb/f/a/h/j;->g:F

    iget v4, v4, Lb/f/a/h/j;->g:F

    sub-float/2addr v2, v4

    goto :goto_2

    :cond_b
    iget v4, v4, Lb/f/a/h/j;->g:F

    iget v2, v2, Lb/f/a/h/j;->g:F

    sub-float v2, v4, v2

    :goto_2
    sget-object v4, Lb/f/a/h/c$b;->c:Lb/f/a/h/c$b;

    if-eq v3, v4, :cond_d

    if-ne v3, v5, :cond_c

    goto :goto_3

    :cond_c
    iget-object v0, v0, Lb/f/a/h/c;->b:Lb/f/a/h/d;

    invoke-virtual {v0}, Lb/f/a/h/d;->h()I

    move-result v0

    int-to-float v0, v0

    sub-float/2addr v2, v0

    iget-object v0, p0, Lb/f/a/h/j;->c:Lb/f/a/h/c;

    iget-object v0, v0, Lb/f/a/h/c;->b:Lb/f/a/h/d;

    iget v0, v0, Lb/f/a/h/d;->W:F

    goto :goto_4

    :cond_d
    :goto_3
    iget-object v0, v0, Lb/f/a/h/c;->b:Lb/f/a/h/d;

    invoke-virtual {v0}, Lb/f/a/h/d;->n()I

    move-result v0

    int-to-float v0, v0

    sub-float/2addr v2, v0

    iget-object v0, p0, Lb/f/a/h/j;->c:Lb/f/a/h/c;

    iget-object v0, v0, Lb/f/a/h/c;->b:Lb/f/a/h/d;

    iget v0, v0, Lb/f/a/h/d;->V:F

    :goto_4
    iget-object v3, p0, Lb/f/a/h/j;->c:Lb/f/a/h/c;

    invoke-virtual {v3}, Lb/f/a/h/c;->b()I

    move-result v3

    iget-object v4, p0, Lb/f/a/h/j;->i:Lb/f/a/h/j;

    iget-object v4, v4, Lb/f/a/h/j;->c:Lb/f/a/h/c;

    invoke-virtual {v4}, Lb/f/a/h/c;->b()I

    move-result v4

    iget-object v5, p0, Lb/f/a/h/j;->c:Lb/f/a/h/c;

    .line 1
    iget-object v5, v5, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    .line 2
    iget-object v7, p0, Lb/f/a/h/j;->i:Lb/f/a/h/j;

    iget-object v8, v7, Lb/f/a/h/j;->c:Lb/f/a/h/c;

    .line 3
    iget-object v8, v8, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-ne v5, v8, :cond_e

    const/high16 v0, 0x3f000000    # 0.5f

    const/4 v4, 0x0

    goto :goto_5

    :cond_e
    move v6, v3

    :goto_5
    int-to-float v3, v6

    sub-float/2addr v2, v3

    int-to-float v4, v4

    sub-float/2addr v2, v4

    const/high16 v5, 0x3f800000    # 1.0f

    if-eqz v1, :cond_f

    .line 4
    iget-object v1, v7, Lb/f/a/h/j;->d:Lb/f/a/h/j;

    iget v1, v1, Lb/f/a/h/j;->g:F

    add-float/2addr v1, v4

    mul-float v4, v2, v0

    add-float/2addr v4, v1

    iput v4, v7, Lb/f/a/h/j;->g:F

    iget-object v1, p0, Lb/f/a/h/j;->d:Lb/f/a/h/j;

    iget v1, v1, Lb/f/a/h/j;->g:F

    sub-float/2addr v1, v3

    sub-float/2addr v5, v0

    mul-float v5, v5, v2

    sub-float/2addr v1, v5

    iput v1, p0, Lb/f/a/h/j;->g:F

    goto :goto_6

    :cond_f
    iget-object v1, p0, Lb/f/a/h/j;->d:Lb/f/a/h/j;

    iget v1, v1, Lb/f/a/h/j;->g:F

    add-float/2addr v1, v3

    mul-float v3, v2, v0

    add-float/2addr v3, v1

    iput v3, p0, Lb/f/a/h/j;->g:F

    iget-object v1, v7, Lb/f/a/h/j;->d:Lb/f/a/h/j;

    iget v1, v1, Lb/f/a/h/j;->g:F

    sub-float/2addr v1, v4

    sub-float/2addr v5, v0

    mul-float v5, v5, v2

    sub-float/2addr v1, v5

    iput v1, v7, Lb/f/a/h/j;->g:F

    goto :goto_6

    :cond_10
    const/4 v2, 0x3

    if-ne v0, v2, :cond_11

    iget-object v2, p0, Lb/f/a/h/j;->d:Lb/f/a/h/j;

    if-eqz v2, :cond_11

    iget v3, v2, Lb/f/a/h/l;->b:I

    if-ne v3, v1, :cond_11

    iget-object v3, p0, Lb/f/a/h/j;->i:Lb/f/a/h/j;

    if-eqz v3, :cond_11

    iget-object v4, v3, Lb/f/a/h/j;->d:Lb/f/a/h/j;

    if-eqz v4, :cond_11

    iget v5, v4, Lb/f/a/h/l;->b:I

    if-ne v5, v1, :cond_11

    iget-object v0, v2, Lb/f/a/h/j;->f:Lb/f/a/h/j;

    iput-object v0, p0, Lb/f/a/h/j;->f:Lb/f/a/h/j;

    iget-object v0, v4, Lb/f/a/h/j;->f:Lb/f/a/h/j;

    iput-object v0, v3, Lb/f/a/h/j;->f:Lb/f/a/h/j;

    iget v0, v2, Lb/f/a/h/j;->g:F

    iget v1, p0, Lb/f/a/h/j;->e:F

    add-float/2addr v0, v1

    iput v0, p0, Lb/f/a/h/j;->g:F

    iget v0, v4, Lb/f/a/h/j;->g:F

    iget v1, v3, Lb/f/a/h/j;->e:F

    add-float/2addr v0, v1

    iput v0, v3, Lb/f/a/h/j;->g:F

    :goto_6
    invoke-virtual {p0}, Lb/f/a/h/l;->a()V

    iget-object v0, p0, Lb/f/a/h/j;->i:Lb/f/a/h/j;

    invoke-virtual {v0}, Lb/f/a/h/l;->a()V

    goto :goto_7

    :cond_11
    const/4 v1, 0x5

    if-ne v0, v1, :cond_12

    iget-object v0, p0, Lb/f/a/h/j;->c:Lb/f/a/h/c;

    iget-object v0, v0, Lb/f/a/h/c;->b:Lb/f/a/h/d;

    invoke-virtual {v0}, Lb/f/a/h/d;->u()V

    :cond_12
    :goto_7
    return-void
.end method

.method public e(Lb/f/a/e;)V
    .locals 4

    iget-object v0, p0, Lb/f/a/h/j;->c:Lb/f/a/h/c;

    .line 1
    iget-object v0, v0, Lb/f/a/h/c;->i:Lb/f/a/g;

    .line 2
    iget-object v1, p0, Lb/f/a/h/j;->f:Lb/f/a/h/j;

    const/high16 v2, 0x3f000000    # 0.5f

    if-nez v1, :cond_0

    iget v1, p0, Lb/f/a/h/j;->g:F

    add-float/2addr v1, v2

    float-to-int v1, v1

    invoke-virtual {p1, v0, v1}, Lb/f/a/e;->e(Lb/f/a/g;I)V

    goto :goto_0

    :cond_0
    iget-object v1, v1, Lb/f/a/h/j;->c:Lb/f/a/h/c;

    invoke-virtual {p1, v1}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v1

    iget v3, p0, Lb/f/a/h/j;->g:F

    add-float/2addr v3, v2

    float-to-int v2, v3

    const/4 v3, 0x6

    invoke-virtual {p1, v0, v1, v2, v3}, Lb/f/a/e;->d(Lb/f/a/g;Lb/f/a/g;II)Lb/f/a/b;

    :goto_0
    return-void
.end method

.method public f(ILb/f/a/h/j;I)V
    .locals 0

    iput p1, p0, Lb/f/a/h/j;->h:I

    iput-object p2, p0, Lb/f/a/h/j;->d:Lb/f/a/h/j;

    int-to-float p1, p3

    iput p1, p0, Lb/f/a/h/j;->e:F

    .line 1
    iget-object p1, p2, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {p1, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public g(Lb/f/a/h/j;I)V
    .locals 0

    iput-object p1, p0, Lb/f/a/h/j;->d:Lb/f/a/h/j;

    int-to-float p2, p2

    iput p2, p0, Lb/f/a/h/j;->e:F

    .line 1
    iget-object p1, p1, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {p1, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public h(Lb/f/a/h/j;ILb/f/a/h/k;)V
    .locals 0

    iput-object p1, p0, Lb/f/a/h/j;->d:Lb/f/a/h/j;

    .line 1
    iget-object p1, p1, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {p1, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 2
    iput-object p3, p0, Lb/f/a/h/j;->j:Lb/f/a/h/k;

    iput p2, p0, Lb/f/a/h/j;->k:I

    .line 3
    iget-object p1, p3, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {p1, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public i()V
    .locals 4

    const/4 v0, 0x0

    .line 1
    iput v0, p0, Lb/f/a/h/l;->b:I

    iget-object v1, p0, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {v1}, Ljava/util/HashSet;->clear()V

    const/4 v1, 0x0

    .line 2
    iput-object v1, p0, Lb/f/a/h/j;->d:Lb/f/a/h/j;

    const/4 v2, 0x0

    iput v2, p0, Lb/f/a/h/j;->e:F

    iput-object v1, p0, Lb/f/a/h/j;->j:Lb/f/a/h/k;

    const/4 v3, 0x1

    iput v3, p0, Lb/f/a/h/j;->k:I

    iput-object v1, p0, Lb/f/a/h/j;->l:Lb/f/a/h/k;

    iput v3, p0, Lb/f/a/h/j;->m:I

    iput-object v1, p0, Lb/f/a/h/j;->f:Lb/f/a/h/j;

    iput v2, p0, Lb/f/a/h/j;->g:F

    iput-object v1, p0, Lb/f/a/h/j;->i:Lb/f/a/h/j;

    iput v0, p0, Lb/f/a/h/j;->h:I

    return-void
.end method

.method public j(Lb/f/a/h/j;F)V
    .locals 2

    iget v0, p0, Lb/f/a/h/l;->b:I

    if-eqz v0, :cond_0

    iget-object v1, p0, Lb/f/a/h/j;->f:Lb/f/a/h/j;

    if-eq v1, p1, :cond_2

    iget v1, p0, Lb/f/a/h/j;->g:F

    cmpl-float v1, v1, p2

    if-eqz v1, :cond_2

    :cond_0
    iput-object p1, p0, Lb/f/a/h/j;->f:Lb/f/a/h/j;

    iput p2, p0, Lb/f/a/h/j;->g:F

    const/4 p1, 0x1

    if-ne v0, p1, :cond_1

    invoke-virtual {p0}, Lb/f/a/h/l;->b()V

    :cond_1
    invoke-virtual {p0}, Lb/f/a/h/l;->a()V

    :cond_2
    return-void
.end method

.method public k(I)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_0

    const-string p1, "DIRECT"

    return-object p1

    :cond_0
    const/4 v0, 0x2

    if-ne p1, v0, :cond_1

    const-string p1, "CENTER"

    return-object p1

    :cond_1
    const/4 v0, 0x3

    if-ne p1, v0, :cond_2

    const-string p1, "MATCH"

    return-object p1

    :cond_2
    const/4 v0, 0x4

    if-ne p1, v0, :cond_3

    const-string p1, "CHAIN"

    return-object p1

    :cond_3
    const/4 v0, 0x5

    if-ne p1, v0, :cond_4

    const-string p1, "BARRIER"

    return-object p1

    :cond_4
    const-string p1, "UNCONNECTED"

    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    iget v0, p0, Lb/f/a/h/l;->b:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    iget-object v0, p0, Lb/f/a/h/j;->f:Lb/f/a/h/j;

    const-string v1, ", RESOLVED: "

    const-string v2, "["

    if-ne v0, p0, :cond_0

    invoke-static {v2}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v2, p0, Lb/f/a/h/j;->c:Lb/f/a/h/c;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lb/f/a/h/j;->g:F

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, "]  type: "

    goto :goto_0

    :cond_0
    invoke-static {v2}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v2, p0, Lb/f/a/h/j;->c:Lb/f/a/h/c;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lb/f/a/h/j;->f:Lb/f/a/h/j;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lb/f/a/h/j;->g:F

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, "] type: "

    goto :goto_0

    :cond_1
    const-string v0, "{ "

    invoke-static {v0}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Lb/f/a/h/j;->c:Lb/f/a/h/c;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " UNRESOLVED} type: "

    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lb/f/a/h/j;->h:I

    invoke-virtual {p0, v1}, Lb/f/a/h/j;->k(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
