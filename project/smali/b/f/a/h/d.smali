.class public Lb/f/a/h/d;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/f/a/h/d$a;
    }
.end annotation


# instance fields
.field public A:[Lb/f/a/h/c;

.field public B:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lb/f/a/h/c;",
            ">;"
        }
    .end annotation
.end field

.field public C:[Lb/f/a/h/d$a;

.field public D:Lb/f/a/h/d;

.field public E:I

.field public F:I

.field public G:F

.field public H:I

.field public I:I

.field public J:I

.field public K:I

.field public L:I

.field public M:I

.field public N:I

.field public O:I

.field public P:I

.field public Q:I

.field public R:I

.field public S:I

.field public T:I

.field public U:I

.field public V:F

.field public W:F

.field public X:Ljava/lang/Object;

.field public Y:I

.field public Z:Ljava/lang/String;

.field public a:I

.field public a0:Z

.field public b:I

.field public b0:Z

.field public c:Lb/f/a/h/k;

.field public c0:Z

.field public d:Lb/f/a/h/k;

.field public d0:I

.field public e:I

.field public e0:I

.field public f:I

.field public f0:[F

.field public g:[I

.field public g0:[Lb/f/a/h/d;

.field public h:I

.field public h0:[Lb/f/a/h/d;

.field public i:I

.field public j:F

.field public k:I

.field public l:I

.field public m:F

.field public n:I

.field public o:F

.field public p:Lb/f/a/h/f;

.field public q:[I

.field public r:F

.field public s:Lb/f/a/h/c;

.field public t:Lb/f/a/h/c;

.field public u:Lb/f/a/h/c;

.field public v:Lb/f/a/h/c;

.field public w:Lb/f/a/h/c;

.field public x:Lb/f/a/h/c;

.field public y:Lb/f/a/h/c;

.field public z:Lb/f/a/h/c;


# direct methods
.method public constructor <init>()V
    .locals 10

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Lb/f/a/h/d;->a:I

    iput v0, p0, Lb/f/a/h/d;->b:I

    const/4 v1, 0x0

    iput v1, p0, Lb/f/a/h/d;->e:I

    iput v1, p0, Lb/f/a/h/d;->f:I

    const/4 v2, 0x2

    new-array v3, v2, [I

    iput-object v3, p0, Lb/f/a/h/d;->g:[I

    iput v1, p0, Lb/f/a/h/d;->h:I

    iput v1, p0, Lb/f/a/h/d;->i:I

    const/high16 v3, 0x3f800000    # 1.0f

    iput v3, p0, Lb/f/a/h/d;->j:F

    iput v1, p0, Lb/f/a/h/d;->k:I

    iput v1, p0, Lb/f/a/h/d;->l:I

    iput v3, p0, Lb/f/a/h/d;->m:F

    iput v0, p0, Lb/f/a/h/d;->n:I

    iput v3, p0, Lb/f/a/h/d;->o:F

    const/4 v3, 0x0

    iput-object v3, p0, Lb/f/a/h/d;->p:Lb/f/a/h/f;

    new-array v4, v2, [I

    fill-array-data v4, :array_0

    iput-object v4, p0, Lb/f/a/h/d;->q:[I

    const/4 v4, 0x0

    iput v4, p0, Lb/f/a/h/d;->r:F

    new-instance v5, Lb/f/a/h/c;

    sget-object v6, Lb/f/a/h/c$b;->c:Lb/f/a/h/c$b;

    invoke-direct {v5, p0, v6}, Lb/f/a/h/c;-><init>(Lb/f/a/h/d;Lb/f/a/h/c$b;)V

    iput-object v5, p0, Lb/f/a/h/d;->s:Lb/f/a/h/c;

    new-instance v5, Lb/f/a/h/c;

    sget-object v6, Lb/f/a/h/c$b;->d:Lb/f/a/h/c$b;

    invoke-direct {v5, p0, v6}, Lb/f/a/h/c;-><init>(Lb/f/a/h/d;Lb/f/a/h/c$b;)V

    iput-object v5, p0, Lb/f/a/h/d;->t:Lb/f/a/h/c;

    new-instance v5, Lb/f/a/h/c;

    sget-object v6, Lb/f/a/h/c$b;->e:Lb/f/a/h/c$b;

    invoke-direct {v5, p0, v6}, Lb/f/a/h/c;-><init>(Lb/f/a/h/d;Lb/f/a/h/c$b;)V

    iput-object v5, p0, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    new-instance v5, Lb/f/a/h/c;

    sget-object v6, Lb/f/a/h/c$b;->f:Lb/f/a/h/c$b;

    invoke-direct {v5, p0, v6}, Lb/f/a/h/c;-><init>(Lb/f/a/h/d;Lb/f/a/h/c$b;)V

    iput-object v5, p0, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    new-instance v5, Lb/f/a/h/c;

    sget-object v6, Lb/f/a/h/c$b;->g:Lb/f/a/h/c$b;

    invoke-direct {v5, p0, v6}, Lb/f/a/h/c;-><init>(Lb/f/a/h/d;Lb/f/a/h/c$b;)V

    iput-object v5, p0, Lb/f/a/h/d;->w:Lb/f/a/h/c;

    new-instance v5, Lb/f/a/h/c;

    sget-object v6, Lb/f/a/h/c$b;->i:Lb/f/a/h/c$b;

    invoke-direct {v5, p0, v6}, Lb/f/a/h/c;-><init>(Lb/f/a/h/d;Lb/f/a/h/c$b;)V

    iput-object v5, p0, Lb/f/a/h/d;->x:Lb/f/a/h/c;

    new-instance v5, Lb/f/a/h/c;

    sget-object v6, Lb/f/a/h/c$b;->j:Lb/f/a/h/c$b;

    invoke-direct {v5, p0, v6}, Lb/f/a/h/c;-><init>(Lb/f/a/h/d;Lb/f/a/h/c$b;)V

    iput-object v5, p0, Lb/f/a/h/d;->y:Lb/f/a/h/c;

    new-instance v5, Lb/f/a/h/c;

    sget-object v6, Lb/f/a/h/c$b;->h:Lb/f/a/h/c$b;

    invoke-direct {v5, p0, v6}, Lb/f/a/h/c;-><init>(Lb/f/a/h/d;Lb/f/a/h/c$b;)V

    iput-object v5, p0, Lb/f/a/h/d;->z:Lb/f/a/h/c;

    const/4 v6, 0x6

    new-array v6, v6, [Lb/f/a/h/c;

    iget-object v7, p0, Lb/f/a/h/d;->s:Lb/f/a/h/c;

    aput-object v7, v6, v1

    iget-object v7, p0, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    const/4 v8, 0x1

    aput-object v7, v6, v8

    iget-object v7, p0, Lb/f/a/h/d;->t:Lb/f/a/h/c;

    aput-object v7, v6, v2

    iget-object v7, p0, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    const/4 v9, 0x3

    aput-object v7, v6, v9

    iget-object v7, p0, Lb/f/a/h/d;->w:Lb/f/a/h/c;

    const/4 v9, 0x4

    aput-object v7, v6, v9

    const/4 v7, 0x5

    aput-object v5, v6, v7

    iput-object v6, p0, Lb/f/a/h/d;->A:[Lb/f/a/h/c;

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    iput-object v5, p0, Lb/f/a/h/d;->B:Ljava/util/ArrayList;

    new-array v6, v2, [Lb/f/a/h/d$a;

    sget-object v7, Lb/f/a/h/d$a;->b:Lb/f/a/h/d$a;

    aput-object v7, v6, v1

    aput-object v7, v6, v8

    iput-object v6, p0, Lb/f/a/h/d;->C:[Lb/f/a/h/d$a;

    iput-object v3, p0, Lb/f/a/h/d;->D:Lb/f/a/h/d;

    iput v1, p0, Lb/f/a/h/d;->E:I

    iput v1, p0, Lb/f/a/h/d;->F:I

    iput v4, p0, Lb/f/a/h/d;->G:F

    iput v0, p0, Lb/f/a/h/d;->H:I

    iput v1, p0, Lb/f/a/h/d;->I:I

    iput v1, p0, Lb/f/a/h/d;->J:I

    iput v1, p0, Lb/f/a/h/d;->K:I

    iput v1, p0, Lb/f/a/h/d;->L:I

    iput v1, p0, Lb/f/a/h/d;->M:I

    iput v1, p0, Lb/f/a/h/d;->N:I

    iput v1, p0, Lb/f/a/h/d;->O:I

    iput v1, p0, Lb/f/a/h/d;->P:I

    iput v1, p0, Lb/f/a/h/d;->Q:I

    const/high16 v0, 0x3f000000    # 0.5f

    iput v0, p0, Lb/f/a/h/d;->V:F

    iput v0, p0, Lb/f/a/h/d;->W:F

    iput v1, p0, Lb/f/a/h/d;->Y:I

    iput-object v3, p0, Lb/f/a/h/d;->Z:Ljava/lang/String;

    iput-boolean v1, p0, Lb/f/a/h/d;->a0:Z

    iput-boolean v1, p0, Lb/f/a/h/d;->b0:Z

    iput-boolean v1, p0, Lb/f/a/h/d;->c0:Z

    iput v1, p0, Lb/f/a/h/d;->d0:I

    iput v1, p0, Lb/f/a/h/d;->e0:I

    new-array v0, v2, [F

    fill-array-data v0, :array_1

    iput-object v0, p0, Lb/f/a/h/d;->f0:[F

    new-array v0, v2, [Lb/f/a/h/d;

    aput-object v3, v0, v1

    aput-object v3, v0, v8

    iput-object v0, p0, Lb/f/a/h/d;->g0:[Lb/f/a/h/d;

    new-array v0, v2, [Lb/f/a/h/d;

    aput-object v3, v0, v1

    aput-object v3, v0, v8

    iput-object v0, p0, Lb/f/a/h/d;->h0:[Lb/f/a/h/d;

    .line 1
    iget-object v0, p0, Lb/f/a/h/d;->s:Lb/f/a/h/c;

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lb/f/a/h/d;->B:Ljava/util/ArrayList;

    iget-object v1, p0, Lb/f/a/h/d;->t:Lb/f/a/h/c;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lb/f/a/h/d;->B:Ljava/util/ArrayList;

    iget-object v1, p0, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lb/f/a/h/d;->B:Ljava/util/ArrayList;

    iget-object v1, p0, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lb/f/a/h/d;->B:Ljava/util/ArrayList;

    iget-object v1, p0, Lb/f/a/h/d;->x:Lb/f/a/h/c;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lb/f/a/h/d;->B:Ljava/util/ArrayList;

    iget-object v1, p0, Lb/f/a/h/d;->y:Lb/f/a/h/c;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lb/f/a/h/d;->B:Ljava/util/ArrayList;

    iget-object v1, p0, Lb/f/a/h/d;->z:Lb/f/a/h/c;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lb/f/a/h/d;->B:Ljava/util/ArrayList;

    iget-object v1, p0, Lb/f/a/h/d;->w:Lb/f/a/h/c;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    nop

    :array_0
    .array-data 4
        0x7fffffff
        0x7fffffff
    .end array-data

    :array_1
    .array-data 4
        -0x40800000    # -1.0f
        -0x40800000    # -1.0f
    .end array-data
.end method


# virtual methods
.method public A(II)V
    .locals 0

    iput p1, p0, Lb/f/a/h/d;->J:I

    sub-int/2addr p2, p1

    iput p2, p0, Lb/f/a/h/d;->F:I

    iget p1, p0, Lb/f/a/h/d;->S:I

    if-ge p2, p1, :cond_0

    iput p1, p0, Lb/f/a/h/d;->F:I

    :cond_0
    return-void
.end method

.method public B(Lb/f/a/h/d$a;)V
    .locals 2

    iget-object v0, p0, Lb/f/a/h/d;->C:[Lb/f/a/h/d$a;

    const/4 v1, 0x1

    aput-object p1, v0, v1

    sget-object v0, Lb/f/a/h/d$a;->c:Lb/f/a/h/d$a;

    if-ne p1, v0, :cond_0

    iget p1, p0, Lb/f/a/h/d;->U:I

    invoke-virtual {p0, p1}, Lb/f/a/h/d;->w(I)V

    :cond_0
    return-void
.end method

.method public C(I)V
    .locals 1

    iput p1, p0, Lb/f/a/h/d;->E:I

    iget v0, p0, Lb/f/a/h/d;->R:I

    if-ge p1, v0, :cond_0

    iput v0, p0, Lb/f/a/h/d;->E:I

    :cond_0
    return-void
.end method

.method public D()V
    .locals 2

    iget v0, p0, Lb/f/a/h/d;->I:I

    iget v1, p0, Lb/f/a/h/d;->J:I

    iput v0, p0, Lb/f/a/h/d;->M:I

    iput v1, p0, Lb/f/a/h/d;->N:I

    return-void
.end method

.method public E(Lb/f/a/e;)V
    .locals 6

    iget-object v0, p0, Lb/f/a/h/d;->s:Lb/f/a/h/c;

    invoke-virtual {p1, v0}, Lb/f/a/e;->o(Ljava/lang/Object;)I

    move-result v0

    iget-object v1, p0, Lb/f/a/h/d;->t:Lb/f/a/h/c;

    invoke-virtual {p1, v1}, Lb/f/a/e;->o(Ljava/lang/Object;)I

    move-result v1

    iget-object v2, p0, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    invoke-virtual {p1, v2}, Lb/f/a/e;->o(Ljava/lang/Object;)I

    move-result v2

    iget-object v3, p0, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    invoke-virtual {p1, v3}, Lb/f/a/e;->o(Ljava/lang/Object;)I

    move-result p1

    sub-int v3, v2, v0

    sub-int v4, p1, v1

    const/4 v5, 0x0

    if-ltz v3, :cond_0

    if-ltz v4, :cond_0

    const/high16 v3, -0x80000000

    if-eq v0, v3, :cond_0

    const v4, 0x7fffffff

    if-eq v0, v4, :cond_0

    if-eq v1, v3, :cond_0

    if-eq v1, v4, :cond_0

    if-eq v2, v3, :cond_0

    if-eq v2, v4, :cond_0

    if-eq p1, v3, :cond_0

    if-ne p1, v4, :cond_1

    :cond_0
    const/4 p1, 0x0

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :cond_1
    sub-int/2addr v2, v0

    sub-int/2addr p1, v1

    .line 1
    iput v0, p0, Lb/f/a/h/d;->I:I

    iput v1, p0, Lb/f/a/h/d;->J:I

    iget v0, p0, Lb/f/a/h/d;->Y:I

    const/16 v1, 0x8

    if-ne v0, v1, :cond_2

    iput v5, p0, Lb/f/a/h/d;->E:I

    iput v5, p0, Lb/f/a/h/d;->F:I

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lb/f/a/h/d;->C:[Lb/f/a/h/d$a;

    aget-object v1, v0, v5

    sget-object v3, Lb/f/a/h/d$a;->b:Lb/f/a/h/d$a;

    if-ne v1, v3, :cond_3

    iget v1, p0, Lb/f/a/h/d;->E:I

    if-ge v2, v1, :cond_3

    move v2, v1

    :cond_3
    const/4 v1, 0x1

    aget-object v0, v0, v1

    if-ne v0, v3, :cond_4

    iget v0, p0, Lb/f/a/h/d;->F:I

    if-ge p1, v0, :cond_4

    move p1, v0

    :cond_4
    iput v2, p0, Lb/f/a/h/d;->E:I

    iput p1, p0, Lb/f/a/h/d;->F:I

    iget v0, p0, Lb/f/a/h/d;->S:I

    if-ge p1, v0, :cond_5

    iput v0, p0, Lb/f/a/h/d;->F:I

    :cond_5
    iget p1, p0, Lb/f/a/h/d;->R:I

    if-ge v2, p1, :cond_6

    iput p1, p0, Lb/f/a/h/d;->E:I

    :cond_6
    iput-boolean v1, p0, Lb/f/a/h/d;->b0:Z

    :goto_0
    return-void
.end method

.method public a(Lb/f/a/e;)V
    .locals 41

    move-object/from16 v15, p0

    move-object/from16 v14, p1

    sget-object v10, Lb/f/a/h/d$a;->c:Lb/f/a/h/d$a;

    iget-object v0, v15, Lb/f/a/h/d;->s:Lb/f/a/h/c;

    invoke-virtual {v14, v0}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v21

    iget-object v0, v15, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    invoke-virtual {v14, v0}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v6

    iget-object v0, v15, Lb/f/a/h/d;->t:Lb/f/a/h/c;

    invoke-virtual {v14, v0}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v4

    iget-object v0, v15, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    invoke-virtual {v14, v0}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v3

    iget-object v0, v15, Lb/f/a/h/d;->w:Lb/f/a/h/c;

    invoke-virtual {v14, v0}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v2

    iget-object v0, v15, Lb/f/a/h/d;->D:Lb/f/a/h/d;

    const/16 v1, 0x8

    const/4 v13, 0x1

    const/4 v12, 0x0

    if-eqz v0, :cond_c

    if-eqz v0, :cond_0

    iget-object v5, v0, Lb/f/a/h/d;->C:[Lb/f/a/h/d$a;

    aget-object v5, v5, v12

    if-ne v5, v10, :cond_0

    const/4 v5, 0x1

    goto :goto_0

    :cond_0
    const/4 v5, 0x0

    :goto_0
    if-eqz v0, :cond_1

    iget-object v0, v0, Lb/f/a/h/d;->C:[Lb/f/a/h/d$a;

    aget-object v0, v0, v13

    if-ne v0, v10, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    invoke-virtual {v15, v12}, Lb/f/a/h/d;->p(I)Z

    move-result v7

    if-eqz v7, :cond_3

    iget-object v7, v15, Lb/f/a/h/d;->D:Lb/f/a/h/d;

    check-cast v7, Lb/f/a/h/e;

    invoke-virtual {v7, v15, v12}, Lb/f/a/h/e;->G(Lb/f/a/h/d;I)V

    :cond_2
    :goto_2
    const/4 v7, 0x1

    goto :goto_3

    .line 1
    :cond_3
    iget-object v7, v15, Lb/f/a/h/d;->s:Lb/f/a/h/c;

    iget-object v8, v7, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-eqz v8, :cond_4

    iget-object v8, v8, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-eq v8, v7, :cond_2

    :cond_4
    iget-object v7, v15, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    iget-object v8, v7, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-eqz v8, :cond_5

    iget-object v8, v8, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-ne v8, v7, :cond_5

    goto :goto_2

    :cond_5
    const/4 v7, 0x0

    .line 2
    :goto_3
    invoke-virtual {v15, v13}, Lb/f/a/h/d;->p(I)Z

    move-result v8

    if-eqz v8, :cond_7

    iget-object v8, v15, Lb/f/a/h/d;->D:Lb/f/a/h/d;

    check-cast v8, Lb/f/a/h/e;

    invoke-virtual {v8, v15, v13}, Lb/f/a/h/e;->G(Lb/f/a/h/d;I)V

    :cond_6
    :goto_4
    const/4 v8, 0x1

    goto :goto_5

    .line 3
    :cond_7
    iget-object v8, v15, Lb/f/a/h/d;->t:Lb/f/a/h/c;

    iget-object v9, v8, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-eqz v9, :cond_8

    iget-object v9, v9, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-eq v9, v8, :cond_6

    :cond_8
    iget-object v8, v15, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    iget-object v9, v8, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-eqz v9, :cond_9

    iget-object v9, v9, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-ne v9, v8, :cond_9

    goto :goto_4

    :cond_9
    const/4 v8, 0x0

    :goto_5
    if-eqz v5, :cond_a

    .line 4
    iget v9, v15, Lb/f/a/h/d;->Y:I

    if-eq v9, v1, :cond_a

    iget-object v9, v15, Lb/f/a/h/d;->s:Lb/f/a/h/c;

    iget-object v9, v9, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-nez v9, :cond_a

    iget-object v9, v15, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    iget-object v9, v9, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-nez v9, :cond_a

    iget-object v9, v15, Lb/f/a/h/d;->D:Lb/f/a/h/d;

    iget-object v9, v9, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    invoke-virtual {v14, v9}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v9

    invoke-virtual {v14, v9, v6, v12, v13}, Lb/f/a/e;->f(Lb/f/a/g;Lb/f/a/g;II)V

    :cond_a
    if-eqz v0, :cond_b

    iget v9, v15, Lb/f/a/h/d;->Y:I

    if-eq v9, v1, :cond_b

    iget-object v9, v15, Lb/f/a/h/d;->t:Lb/f/a/h/c;

    iget-object v9, v9, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-nez v9, :cond_b

    iget-object v9, v15, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    iget-object v9, v9, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-nez v9, :cond_b

    iget-object v9, v15, Lb/f/a/h/d;->w:Lb/f/a/h/c;

    if-nez v9, :cond_b

    iget-object v9, v15, Lb/f/a/h/d;->D:Lb/f/a/h/d;

    iget-object v9, v9, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    invoke-virtual {v14, v9}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v9

    invoke-virtual {v14, v9, v3, v12, v13}, Lb/f/a/e;->f(Lb/f/a/g;Lb/f/a/g;II)V

    :cond_b
    move/from16 v22, v0

    move/from16 v16, v5

    move/from16 v20, v7

    move/from16 v23, v8

    goto :goto_6

    :cond_c
    const/16 v16, 0x0

    const/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    :goto_6
    iget v0, v15, Lb/f/a/h/d;->E:I

    iget v5, v15, Lb/f/a/h/d;->R:I

    if-ge v0, v5, :cond_d

    goto :goto_7

    :cond_d
    move v5, v0

    :goto_7
    iget v7, v15, Lb/f/a/h/d;->F:I

    iget v8, v15, Lb/f/a/h/d;->S:I

    if-ge v7, v8, :cond_e

    goto :goto_8

    :cond_e
    move v8, v7

    :goto_8
    iget-object v9, v15, Lb/f/a/h/d;->C:[Lb/f/a/h/d$a;

    aget-object v11, v9, v12

    sget-object v12, Lb/f/a/h/d$a;->d:Lb/f/a/h/d$a;

    if-eq v11, v12, :cond_f

    const/4 v11, 0x1

    goto :goto_9

    :cond_f
    const/4 v11, 0x0

    :goto_9
    aget-object v1, v9, v13

    if-eq v1, v12, :cond_10

    const/4 v1, 0x1

    goto :goto_a

    :cond_10
    const/4 v1, 0x0

    :goto_a
    iget v13, v15, Lb/f/a/h/d;->H:I

    iput v13, v15, Lb/f/a/h/d;->n:I

    move-object/from16 v24, v2

    iget v2, v15, Lb/f/a/h/d;->G:F

    iput v2, v15, Lb/f/a/h/d;->o:F

    move-object/from16 v25, v3

    iget v3, v15, Lb/f/a/h/d;->e:I

    move-object/from16 v26, v4

    iget v4, v15, Lb/f/a/h/d;->f:I

    const/16 v27, 0x0

    const/16 v28, 0x4

    move-object/from16 v29, v6

    cmpl-float v27, v2, v27

    if-lez v27, :cond_26

    iget v6, v15, Lb/f/a/h/d;->Y:I

    move/from16 v30, v5

    const/16 v5, 0x8

    if-eq v6, v5, :cond_27

    const/4 v5, 0x0

    aget-object v6, v9, v5

    if-ne v6, v12, :cond_11

    if-nez v3, :cond_11

    const/4 v3, 0x3

    :cond_11
    const/4 v6, 0x1

    aget-object v5, v9, v6

    if-ne v5, v12, :cond_12

    if-nez v4, :cond_12

    const/4 v4, 0x3

    :cond_12
    const/4 v5, 0x0

    aget-object v6, v9, v5

    const/high16 v31, 0x3f800000    # 1.0f

    if-ne v6, v12, :cond_20

    const/4 v6, 0x1

    aget-object v5, v9, v6

    if-ne v5, v12, :cond_20

    const/4 v5, 0x3

    if-ne v3, v5, :cond_20

    if-ne v4, v5, :cond_20

    const/4 v0, -0x1

    if-ne v13, v0, :cond_14

    if-eqz v11, :cond_13

    if-nez v1, :cond_13

    const/4 v5, 0x0

    .line 5
    iput v5, v15, Lb/f/a/h/d;->n:I

    goto :goto_b

    :cond_13
    if-nez v11, :cond_14

    if-eqz v1, :cond_14

    const/4 v1, 0x1

    iput v1, v15, Lb/f/a/h/d;->n:I

    if-ne v13, v0, :cond_14

    div-float v0, v31, v2

    iput v0, v15, Lb/f/a/h/d;->o:F

    :cond_14
    :goto_b
    iget v0, v15, Lb/f/a/h/d;->n:I

    if-nez v0, :cond_16

    iget-object v0, v15, Lb/f/a/h/d;->t:Lb/f/a/h/c;

    invoke-virtual {v0}, Lb/f/a/h/c;->c()Z

    move-result v0

    if-eqz v0, :cond_15

    iget-object v0, v15, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    invoke-virtual {v0}, Lb/f/a/h/c;->c()Z

    move-result v0

    if-nez v0, :cond_16

    :cond_15
    const/4 v0, 0x1

    :goto_c
    iput v0, v15, Lb/f/a/h/d;->n:I

    goto :goto_d

    :cond_16
    const/4 v0, 0x1

    iget v1, v15, Lb/f/a/h/d;->n:I

    if-ne v1, v0, :cond_18

    iget-object v0, v15, Lb/f/a/h/d;->s:Lb/f/a/h/c;

    invoke-virtual {v0}, Lb/f/a/h/c;->c()Z

    move-result v0

    if-eqz v0, :cond_17

    iget-object v0, v15, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    invoke-virtual {v0}, Lb/f/a/h/c;->c()Z

    move-result v0

    if-nez v0, :cond_18

    :cond_17
    const/4 v0, 0x0

    goto :goto_c

    :cond_18
    :goto_d
    iget v0, v15, Lb/f/a/h/d;->n:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_1b

    iget-object v0, v15, Lb/f/a/h/d;->t:Lb/f/a/h/c;

    invoke-virtual {v0}, Lb/f/a/h/c;->c()Z

    move-result v0

    if-eqz v0, :cond_19

    iget-object v0, v15, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    invoke-virtual {v0}, Lb/f/a/h/c;->c()Z

    move-result v0

    if-eqz v0, :cond_19

    iget-object v0, v15, Lb/f/a/h/d;->s:Lb/f/a/h/c;

    invoke-virtual {v0}, Lb/f/a/h/c;->c()Z

    move-result v0

    if-eqz v0, :cond_19

    iget-object v0, v15, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    invoke-virtual {v0}, Lb/f/a/h/c;->c()Z

    move-result v0

    if-nez v0, :cond_1b

    :cond_19
    iget-object v0, v15, Lb/f/a/h/d;->t:Lb/f/a/h/c;

    invoke-virtual {v0}, Lb/f/a/h/c;->c()Z

    move-result v0

    if-eqz v0, :cond_1a

    iget-object v0, v15, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    invoke-virtual {v0}, Lb/f/a/h/c;->c()Z

    move-result v0

    if-eqz v0, :cond_1a

    const/4 v0, 0x0

    :goto_e
    iput v0, v15, Lb/f/a/h/d;->n:I

    goto :goto_f

    :cond_1a
    iget-object v0, v15, Lb/f/a/h/d;->s:Lb/f/a/h/c;

    invoke-virtual {v0}, Lb/f/a/h/c;->c()Z

    move-result v0

    if-eqz v0, :cond_1b

    iget-object v0, v15, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    invoke-virtual {v0}, Lb/f/a/h/c;->c()Z

    move-result v0

    if-eqz v0, :cond_1b

    iget v0, v15, Lb/f/a/h/d;->o:F

    div-float v0, v31, v0

    iput v0, v15, Lb/f/a/h/d;->o:F

    const/4 v0, 0x1

    goto :goto_e

    :cond_1b
    :goto_f
    iget v0, v15, Lb/f/a/h/d;->n:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_1d

    if-eqz v16, :cond_1c

    if-nez v22, :cond_1c

    const/4 v0, 0x0

    :goto_10
    iput v0, v15, Lb/f/a/h/d;->n:I

    goto :goto_11

    :cond_1c
    if-nez v16, :cond_1d

    if-eqz v22, :cond_1d

    iget v0, v15, Lb/f/a/h/d;->o:F

    div-float v0, v31, v0

    iput v0, v15, Lb/f/a/h/d;->o:F

    const/4 v0, 0x1

    goto :goto_10

    :cond_1d
    :goto_11
    iget v0, v15, Lb/f/a/h/d;->n:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_1f

    iget v0, v15, Lb/f/a/h/d;->h:I

    if-lez v0, :cond_1e

    iget v1, v15, Lb/f/a/h/d;->k:I

    if-nez v1, :cond_1e

    const/4 v1, 0x0

    iput v1, v15, Lb/f/a/h/d;->n:I

    goto :goto_12

    :cond_1e
    if-nez v0, :cond_1f

    iget v0, v15, Lb/f/a/h/d;->k:I

    if-lez v0, :cond_1f

    iget v0, v15, Lb/f/a/h/d;->o:F

    div-float v0, v31, v0

    iput v0, v15, Lb/f/a/h/d;->o:F

    const/4 v0, 0x1

    iput v0, v15, Lb/f/a/h/d;->n:I

    :cond_1f
    :goto_12
    iget v0, v15, Lb/f/a/h/d;->n:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_25

    if-eqz v16, :cond_25

    if-eqz v22, :cond_25

    iget v0, v15, Lb/f/a/h/d;->o:F

    div-float v0, v31, v0

    iput v0, v15, Lb/f/a/h/d;->o:F

    const/4 v0, 0x1

    iput v0, v15, Lb/f/a/h/d;->n:I

    goto :goto_13

    :cond_20
    const/4 v1, 0x0

    .line 6
    aget-object v5, v9, v1

    if-ne v5, v12, :cond_22

    const/4 v5, 0x3

    if-ne v3, v5, :cond_22

    iput v1, v15, Lb/f/a/h/d;->n:I

    int-to-float v0, v7

    mul-float v2, v2, v0

    float-to-int v0, v2

    const/4 v1, 0x1

    aget-object v2, v9, v1

    move/from16 v30, v0

    if-eq v2, v12, :cond_21

    move/from16 v33, v4

    move/from16 v31, v8

    const/16 v17, 0x0

    const/16 v28, 0x0

    const/16 v32, 0x4

    goto :goto_15

    :cond_21
    move/from16 v32, v3

    move/from16 v33, v4

    move/from16 v31, v8

    const/16 v17, 0x0

    goto :goto_14

    :cond_22
    const/4 v1, 0x1

    aget-object v5, v9, v1

    if-ne v5, v12, :cond_25

    const/4 v5, 0x3

    if-ne v4, v5, :cond_25

    iput v1, v15, Lb/f/a/h/d;->n:I

    const/4 v1, -0x1

    if-ne v13, v1, :cond_23

    div-float v1, v31, v2

    iput v1, v15, Lb/f/a/h/d;->o:F

    :cond_23
    iget v1, v15, Lb/f/a/h/d;->o:F

    int-to-float v0, v0

    mul-float v1, v1, v0

    float-to-int v0, v1

    const/16 v17, 0x0

    aget-object v1, v9, v17

    move/from16 v31, v0

    move/from16 v32, v3

    if-eq v1, v12, :cond_24

    const/16 v28, 0x0

    const/16 v33, 0x4

    goto :goto_15

    :cond_24
    move/from16 v33, v4

    goto :goto_14

    :cond_25
    :goto_13
    const/16 v17, 0x0

    move/from16 v32, v3

    move/from16 v33, v4

    move/from16 v31, v8

    :goto_14
    const/16 v28, 0x1

    goto :goto_15

    :cond_26
    move/from16 v30, v5

    :cond_27
    const/16 v17, 0x0

    move/from16 v32, v3

    move/from16 v33, v4

    move/from16 v31, v8

    const/16 v28, 0x0

    :goto_15
    iget-object v0, v15, Lb/f/a/h/d;->g:[I

    aput v32, v0, v17

    const/4 v1, 0x1

    aput v33, v0, v1

    if-eqz v28, :cond_29

    iget v0, v15, Lb/f/a/h/d;->n:I

    const/4 v6, -0x1

    if-eqz v0, :cond_28

    if-ne v0, v6, :cond_2a

    :cond_28
    const/16 v27, 0x1

    goto :goto_16

    :cond_29
    const/4 v6, -0x1

    :cond_2a
    const/16 v27, 0x0

    :goto_16
    iget-object v0, v15, Lb/f/a/h/d;->C:[Lb/f/a/h/d$a;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    if-ne v0, v10, :cond_2b

    instance-of v0, v15, Lb/f/a/h/e;

    if-eqz v0, :cond_2b

    const/16 v34, 0x1

    goto :goto_17

    :cond_2b
    const/16 v34, 0x0

    :goto_17
    iget-object v0, v15, Lb/f/a/h/d;->z:Lb/f/a/h/c;

    invoke-virtual {v0}, Lb/f/a/h/c;->c()Z

    move-result v0

    const/4 v1, 0x1

    xor-int/lit8 v35, v0, 0x1

    iget v0, v15, Lb/f/a/h/d;->a:I

    const/4 v4, 0x2

    const/16 v36, 0x0

    if-eq v0, v4, :cond_2e

    iget-object v0, v15, Lb/f/a/h/d;->D:Lb/f/a/h/d;

    if-eqz v0, :cond_2c

    iget-object v0, v0, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    invoke-virtual {v14, v0}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v0

    move-object/from16 v37, v0

    goto :goto_18

    :cond_2c
    move-object/from16 v37, v36

    :goto_18
    iget-object v0, v15, Lb/f/a/h/d;->D:Lb/f/a/h/d;

    if-eqz v0, :cond_2d

    iget-object v0, v0, Lb/f/a/h/d;->s:Lb/f/a/h/c;

    invoke-virtual {v14, v0}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v0

    move-object v3, v0

    goto :goto_19

    :cond_2d
    move-object/from16 v3, v36

    :goto_19
    iget-object v0, v15, Lb/f/a/h/d;->C:[Lb/f/a/h/d$a;

    const/4 v2, 0x0

    aget-object v5, v0, v2

    iget-object v7, v15, Lb/f/a/h/d;->s:Lb/f/a/h/c;

    iget-object v8, v15, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    iget v9, v15, Lb/f/a/h/d;->I:I

    iget v11, v15, Lb/f/a/h/d;->R:I

    iget-object v0, v15, Lb/f/a/h/d;->q:[I

    aget v12, v0, v2

    iget v13, v15, Lb/f/a/h/d;->V:F

    iget v0, v15, Lb/f/a/h/d;->h:I

    move/from16 v17, v0

    iget v0, v15, Lb/f/a/h/d;->i:I

    move/from16 v18, v0

    iget v0, v15, Lb/f/a/h/d;->j:F

    move/from16 v19, v0

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v38, v24

    move/from16 v2, v16

    move-object/from16 v24, v25

    move-object/from16 v39, v26

    move-object/from16 v4, v37

    move-object/from16 v25, v29

    move/from16 v6, v34

    move-object/from16 v40, v10

    move/from16 v10, v30

    move/from16 v14, v27

    move/from16 v15, v20

    move/from16 v16, v32

    move/from16 v20, v35

    invoke-virtual/range {v0 .. v20}, Lb/f/a/h/d;->d(Lb/f/a/e;ZLb/f/a/g;Lb/f/a/g;Lb/f/a/h/d$a;ZLb/f/a/h/c;Lb/f/a/h/c;IIIIFZZIIIFZ)V

    goto :goto_1a

    :cond_2e
    move-object/from16 v40, v10

    move-object/from16 v38, v24

    move-object/from16 v24, v25

    move-object/from16 v39, v26

    move-object/from16 v25, v29

    :goto_1a
    move-object/from16 v15, p0

    iget v0, v15, Lb/f/a/h/d;->b:I

    const/4 v1, 0x2

    if-ne v0, v1, :cond_2f

    return-void

    :cond_2f
    iget-object v0, v15, Lb/f/a/h/d;->C:[Lb/f/a/h/d$a;

    const/4 v14, 0x1

    aget-object v0, v0, v14

    move-object/from16 v1, v40

    if-ne v0, v1, :cond_30

    instance-of v0, v15, Lb/f/a/h/e;

    if-eqz v0, :cond_30

    const/4 v6, 0x1

    goto :goto_1b

    :cond_30
    const/4 v6, 0x0

    :goto_1b
    if-eqz v28, :cond_32

    iget v0, v15, Lb/f/a/h/d;->n:I

    if-eq v0, v14, :cond_31

    const/4 v1, -0x1

    if-ne v0, v1, :cond_32

    :cond_31
    const/16 v16, 0x1

    goto :goto_1c

    :cond_32
    const/16 v16, 0x0

    :goto_1c
    iget v0, v15, Lb/f/a/h/d;->Q:I

    if-lez v0, :cond_34

    iget-object v1, v15, Lb/f/a/h/d;->w:Lb/f/a/h/c;

    .line 7
    iget-object v1, v1, Lb/f/a/h/c;->a:Lb/f/a/h/j;

    .line 8
    iget v2, v1, Lb/f/a/h/l;->b:I

    move-object/from16 v10, p1

    if-ne v2, v14, :cond_33

    invoke-virtual {v1, v10}, Lb/f/a/h/j;->e(Lb/f/a/e;)V

    goto :goto_1d

    :cond_33
    const/4 v1, 0x6

    move-object/from16 v2, v38

    move-object/from16 v4, v39

    invoke-virtual {v10, v2, v4, v0, v1}, Lb/f/a/e;->d(Lb/f/a/g;Lb/f/a/g;II)Lb/f/a/b;

    iget-object v0, v15, Lb/f/a/h/d;->w:Lb/f/a/h/c;

    iget-object v0, v0, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-eqz v0, :cond_35

    invoke-virtual {v10, v0}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v0

    const/4 v3, 0x0

    invoke-virtual {v10, v2, v0, v3, v1}, Lb/f/a/e;->d(Lb/f/a/g;Lb/f/a/g;II)Lb/f/a/b;

    const/16 v20, 0x0

    goto :goto_1e

    :cond_34
    move-object/from16 v10, p1

    :goto_1d
    move-object/from16 v4, v39

    :cond_35
    move/from16 v20, v35

    :goto_1e
    iget-object v0, v15, Lb/f/a/h/d;->D:Lb/f/a/h/d;

    if-eqz v0, :cond_36

    iget-object v0, v0, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    invoke-virtual {v10, v0}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v0

    move-object/from16 v26, v0

    goto :goto_1f

    :cond_36
    move-object/from16 v26, v36

    :goto_1f
    iget-object v0, v15, Lb/f/a/h/d;->D:Lb/f/a/h/d;

    if-eqz v0, :cond_37

    iget-object v0, v0, Lb/f/a/h/d;->t:Lb/f/a/h/c;

    invoke-virtual {v10, v0}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v0

    move-object v3, v0

    goto :goto_20

    :cond_37
    move-object/from16 v3, v36

    :goto_20
    iget-object v0, v15, Lb/f/a/h/d;->C:[Lb/f/a/h/d$a;

    aget-object v5, v0, v14

    iget-object v7, v15, Lb/f/a/h/d;->t:Lb/f/a/h/c;

    iget-object v8, v15, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    iget v9, v15, Lb/f/a/h/d;->J:I

    iget v11, v15, Lb/f/a/h/d;->S:I

    iget-object v0, v15, Lb/f/a/h/d;->q:[I

    aget v12, v0, v14

    iget v13, v15, Lb/f/a/h/d;->W:F

    iget v0, v15, Lb/f/a/h/d;->k:I

    move/from16 v17, v0

    iget v0, v15, Lb/f/a/h/d;->l:I

    move/from16 v18, v0

    iget v0, v15, Lb/f/a/h/d;->m:F

    move/from16 v19, v0

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, v22

    move-object/from16 v22, v4

    move-object/from16 v4, v26

    move/from16 v10, v31

    move/from16 v14, v16

    move/from16 v15, v23

    move/from16 v16, v33

    invoke-virtual/range {v0 .. v20}, Lb/f/a/h/d;->d(Lb/f/a/e;ZLb/f/a/g;Lb/f/a/g;Lb/f/a/h/d$a;ZLb/f/a/h/c;Lb/f/a/h/c;IIIIFZZIIIFZ)V

    if-eqz v28, :cond_39

    const/4 v6, 0x6

    move-object/from16 v7, p0

    iget v0, v7, Lb/f/a/h/d;->n:I

    const/4 v1, 0x1

    iget v5, v7, Lb/f/a/h/d;->o:F

    if-ne v0, v1, :cond_38

    move-object/from16 v0, p1

    move-object/from16 v1, v24

    move-object/from16 v2, v22

    move-object/from16 v3, v25

    move-object/from16 v4, v21

    goto :goto_21

    :cond_38
    const/4 v6, 0x6

    move-object/from16 v0, p1

    move-object/from16 v1, v25

    move-object/from16 v2, v21

    move-object/from16 v3, v24

    move-object/from16 v4, v22

    :goto_21
    invoke-virtual/range {v0 .. v6}, Lb/f/a/e;->h(Lb/f/a/g;Lb/f/a/g;Lb/f/a/g;Lb/f/a/g;FI)V

    goto :goto_22

    :cond_39
    move-object/from16 v7, p0

    :goto_22
    iget-object v0, v7, Lb/f/a/h/d;->z:Lb/f/a/h/c;

    invoke-virtual {v0}, Lb/f/a/h/c;->c()Z

    move-result v0

    if-eqz v0, :cond_3a

    iget-object v0, v7, Lb/f/a/h/d;->z:Lb/f/a/h/c;

    .line 9
    iget-object v0, v0, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    .line 10
    iget-object v0, v0, Lb/f/a/h/c;->b:Lb/f/a/h/d;

    .line 11
    iget v1, v7, Lb/f/a/h/d;->r:F

    const/high16 v2, 0x42b40000    # 90.0f

    add-float/2addr v1, v2

    float-to-double v1, v1

    invoke-static {v1, v2}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide v1

    double-to-float v1, v1

    iget-object v2, v7, Lb/f/a/h/d;->z:Lb/f/a/h/c;

    invoke-virtual {v2}, Lb/f/a/h/c;->b()I

    move-result v2

    .line 12
    sget-object v3, Lb/f/a/h/c$b;->c:Lb/f/a/h/c$b;

    invoke-virtual {v7, v3}, Lb/f/a/h/d;->f(Lb/f/a/h/c$b;)Lb/f/a/h/c;

    move-result-object v4

    move-object/from16 v5, p1

    invoke-virtual {v5, v4}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v9

    sget-object v4, Lb/f/a/h/c$b;->d:Lb/f/a/h/c$b;

    invoke-virtual {v7, v4}, Lb/f/a/h/d;->f(Lb/f/a/h/c$b;)Lb/f/a/h/c;

    move-result-object v6

    invoke-virtual {v5, v6}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v11

    sget-object v6, Lb/f/a/h/c$b;->e:Lb/f/a/h/c$b;

    invoke-virtual {v7, v6}, Lb/f/a/h/d;->f(Lb/f/a/h/c$b;)Lb/f/a/h/c;

    move-result-object v8

    invoke-virtual {v5, v8}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v16

    sget-object v8, Lb/f/a/h/c$b;->f:Lb/f/a/h/c$b;

    invoke-virtual {v7, v8}, Lb/f/a/h/d;->f(Lb/f/a/h/c$b;)Lb/f/a/h/c;

    move-result-object v10

    invoke-virtual {v5, v10}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v12

    invoke-virtual {v0, v3}, Lb/f/a/h/d;->f(Lb/f/a/h/c$b;)Lb/f/a/h/c;

    move-result-object v3

    invoke-virtual {v5, v3}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v3

    invoke-virtual {v0, v4}, Lb/f/a/h/d;->f(Lb/f/a/h/c$b;)Lb/f/a/h/c;

    move-result-object v4

    invoke-virtual {v5, v4}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v13

    invoke-virtual {v0, v6}, Lb/f/a/h/d;->f(Lb/f/a/h/c$b;)Lb/f/a/h/c;

    move-result-object v4

    invoke-virtual {v5, v4}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v4

    invoke-virtual {v0, v8}, Lb/f/a/h/d;->f(Lb/f/a/h/c$b;)Lb/f/a/h/c;

    move-result-object v0

    invoke-virtual {v5, v0}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v14

    invoke-virtual/range {p1 .. p1}, Lb/f/a/e;->m()Lb/f/a/b;

    move-result-object v0

    float-to-double v6, v1

    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    move-result-wide v17

    int-to-double v1, v2

    invoke-static {v1, v2}, Ljava/lang/Double;->isNaN(D)Z

    invoke-static {v1, v2}, Ljava/lang/Double;->isNaN(D)Z

    move-object/from16 v19, v3

    move-object/from16 v20, v4

    mul-double v3, v17, v1

    double-to-float v15, v3

    move-object v10, v0

    invoke-virtual/range {v10 .. v15}, Lb/f/a/b;->f(Lb/f/a/g;Lb/f/a/g;Lb/f/a/g;Lb/f/a/g;F)Lb/f/a/b;

    invoke-virtual {v5, v0}, Lb/f/a/e;->c(Lb/f/a/b;)V

    invoke-virtual/range {p1 .. p1}, Lb/f/a/e;->m()Lb/f/a/b;

    move-result-object v0

    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    move-result-wide v3

    invoke-static {v1, v2}, Ljava/lang/Double;->isNaN(D)Z

    invoke-static {v1, v2}, Ljava/lang/Double;->isNaN(D)Z

    mul-double v3, v3, v1

    double-to-float v13, v3

    move-object v8, v0

    move-object/from16 v10, v16

    move-object/from16 v11, v19

    move-object/from16 v12, v20

    invoke-virtual/range {v8 .. v13}, Lb/f/a/b;->f(Lb/f/a/g;Lb/f/a/g;Lb/f/a/g;Lb/f/a/g;F)Lb/f/a/b;

    invoke-virtual {v5, v0}, Lb/f/a/e;->c(Lb/f/a/b;)V

    :cond_3a
    return-void
.end method

.method public b()Z
    .locals 2

    iget v0, p0, Lb/f/a/h/d;->Y:I

    const/16 v1, 0x8

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public c(I)V
    .locals 17

    move-object/from16 v0, p0

    .line 1
    sget-object v1, Lb/f/a/h/d$a;->b:Lb/f/a/h/d$a;

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_0
    const/4 v4, 0x6

    const/4 v5, 0x4

    if-ge v3, v4, :cond_4

    iget-object v4, v0, Lb/f/a/h/d;->A:[Lb/f/a/h/c;

    aget-object v4, v4, v3

    .line 2
    iget-object v4, v4, Lb/f/a/h/c;->a:Lb/f/a/h/j;

    .line 3
    iget-object v6, v4, Lb/f/a/h/j;->c:Lb/f/a/h/c;

    .line 4
    iget-object v7, v6, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-nez v7, :cond_0

    goto :goto_1

    :cond_0
    iget-object v8, v7, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-ne v8, v6, :cond_1

    .line 5
    iput v5, v4, Lb/f/a/h/j;->h:I

    .line 6
    iget-object v8, v7, Lb/f/a/h/c;->a:Lb/f/a/h/j;

    .line 7
    iput v5, v8, Lb/f/a/h/j;->h:I

    :cond_1
    invoke-virtual {v6}, Lb/f/a/h/c;->b()I

    move-result v5

    iget-object v6, v4, Lb/f/a/h/j;->c:Lb/f/a/h/c;

    iget-object v6, v6, Lb/f/a/h/c;->c:Lb/f/a/h/c$b;

    sget-object v8, Lb/f/a/h/c$b;->e:Lb/f/a/h/c$b;

    if-eq v6, v8, :cond_2

    sget-object v8, Lb/f/a/h/c$b;->f:Lb/f/a/h/c$b;

    if-ne v6, v8, :cond_3

    :cond_2
    neg-int v5, v5

    .line 8
    :cond_3
    iget-object v6, v7, Lb/f/a/h/c;->a:Lb/f/a/h/j;

    .line 9
    invoke-virtual {v4, v6, v5}, Lb/f/a/h/j;->g(Lb/f/a/h/j;I)V

    :goto_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 10
    :cond_4
    iget-object v3, v0, Lb/f/a/h/d;->s:Lb/f/a/h/c;

    .line 11
    iget-object v3, v3, Lb/f/a/h/c;->a:Lb/f/a/h/j;

    .line 12
    iget-object v4, v0, Lb/f/a/h/d;->t:Lb/f/a/h/c;

    .line 13
    iget-object v4, v4, Lb/f/a/h/c;->a:Lb/f/a/h/j;

    .line 14
    iget-object v6, v0, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    .line 15
    iget-object v6, v6, Lb/f/a/h/c;->a:Lb/f/a/h/j;

    .line 16
    iget-object v7, v0, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    .line 17
    iget-object v7, v7, Lb/f/a/h/c;->a:Lb/f/a/h/j;

    const/16 v8, 0x8

    and-int/lit8 v9, p1, 0x8

    const/4 v10, 0x1

    if-ne v9, v8, :cond_5

    const/4 v9, 0x1

    goto :goto_2

    :cond_5
    const/4 v9, 0x0

    .line 18
    :goto_2
    iget-object v11, v0, Lb/f/a/h/d;->C:[Lb/f/a/h/d$a;

    aget-object v11, v11, v2

    sget-object v12, Lb/f/a/h/d$a;->d:Lb/f/a/h/d$a;

    if-ne v11, v12, :cond_6

    invoke-static {v0, v2}, Lb/f/a/h/i;->a(Lb/f/a/h/d;I)Z

    move-result v11

    if-eqz v11, :cond_6

    const/4 v11, 0x1

    goto :goto_3

    :cond_6
    const/4 v11, 0x0

    :goto_3
    iget v13, v3, Lb/f/a/h/j;->h:I

    const/4 v15, 0x2

    const/4 v14, 0x3

    const/16 v16, 0x0

    if-eq v13, v5, :cond_16

    iget v13, v6, Lb/f/a/h/j;->h:I

    if-eq v13, v5, :cond_16

    iget-object v13, v0, Lb/f/a/h/d;->C:[Lb/f/a/h/d$a;

    aget-object v13, v13, v2

    if-eq v13, v1, :cond_f

    if-eqz v11, :cond_7

    .line 19
    iget v13, v0, Lb/f/a/h/d;->Y:I

    if-ne v13, v8, :cond_7

    goto/16 :goto_4

    :cond_7
    if-eqz v11, :cond_16

    .line 20
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->n()I

    move-result v11

    .line 21
    iput v10, v3, Lb/f/a/h/j;->h:I

    iput v10, v6, Lb/f/a/h/j;->h:I

    .line 22
    iget-object v13, v0, Lb/f/a/h/d;->s:Lb/f/a/h/c;

    iget-object v13, v13, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-nez v13, :cond_8

    iget-object v2, v0, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    iget-object v2, v2, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-nez v2, :cond_8

    if-eqz v9, :cond_9

    goto/16 :goto_5

    :cond_8
    if-eqz v13, :cond_a

    iget-object v2, v0, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    iget-object v2, v2, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-nez v2, :cond_a

    if-eqz v9, :cond_9

    goto/16 :goto_5

    .line 23
    :cond_9
    iput-object v3, v6, Lb/f/a/h/j;->d:Lb/f/a/h/j;

    int-to-float v2, v11

    goto/16 :goto_6

    :cond_a
    if-nez v13, :cond_c

    .line 24
    iget-object v2, v0, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    iget-object v2, v2, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-eqz v2, :cond_c

    if-eqz v9, :cond_b

    goto/16 :goto_7

    :cond_b
    neg-int v2, v11

    goto/16 :goto_8

    :cond_c
    if-eqz v13, :cond_16

    iget-object v2, v0, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    iget-object v2, v2, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-eqz v2, :cond_16

    if-eqz v9, :cond_d

    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->l()Lb/f/a/h/k;

    move-result-object v2

    .line 25
    iget-object v2, v2, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {v2, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 26
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->l()Lb/f/a/h/k;

    move-result-object v2

    .line 27
    iget-object v2, v2, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {v2, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 28
    :cond_d
    iget v2, v0, Lb/f/a/h/d;->G:F

    cmpl-float v2, v2, v16

    if-nez v2, :cond_e

    .line 29
    iput v14, v3, Lb/f/a/h/j;->h:I

    iput v14, v6, Lb/f/a/h/j;->h:I

    goto/16 :goto_9

    :cond_e
    iput v15, v3, Lb/f/a/h/j;->h:I

    iput v15, v6, Lb/f/a/h/j;->h:I

    .line 30
    iput-object v6, v3, Lb/f/a/h/j;->i:Lb/f/a/h/j;

    iput-object v3, v6, Lb/f/a/h/j;->i:Lb/f/a/h/j;

    .line 31
    invoke-virtual {v0, v11}, Lb/f/a/h/d;->C(I)V

    goto/16 :goto_a

    :cond_f
    :goto_4
    iget-object v2, v0, Lb/f/a/h/d;->s:Lb/f/a/h/c;

    iget-object v2, v2, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-nez v2, :cond_10

    iget-object v11, v0, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    iget-object v11, v11, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-nez v11, :cond_10

    .line 32
    iput v10, v3, Lb/f/a/h/j;->h:I

    iput v10, v6, Lb/f/a/h/j;->h:I

    if-eqz v9, :cond_11

    goto :goto_5

    :cond_10
    if-eqz v2, :cond_12

    .line 33
    iget-object v11, v0, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    iget-object v11, v11, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-nez v11, :cond_12

    .line 34
    iput v10, v3, Lb/f/a/h/j;->h:I

    iput v10, v6, Lb/f/a/h/j;->h:I

    if-eqz v9, :cond_11

    .line 35
    :goto_5
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->l()Lb/f/a/h/k;

    move-result-object v2

    invoke-virtual {v6, v3, v10, v2}, Lb/f/a/h/j;->h(Lb/f/a/h/j;ILb/f/a/h/k;)V

    goto/16 :goto_a

    :cond_11
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->n()I

    move-result v2

    .line 36
    iput-object v3, v6, Lb/f/a/h/j;->d:Lb/f/a/h/j;

    int-to-float v2, v2

    :goto_6
    iput v2, v6, Lb/f/a/h/j;->e:F

    .line 37
    iget-object v2, v3, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {v2, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_a

    :cond_12
    if-nez v2, :cond_14

    .line 38
    iget-object v11, v0, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    iget-object v11, v11, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-eqz v11, :cond_14

    .line 39
    iput v10, v3, Lb/f/a/h/j;->h:I

    iput v10, v6, Lb/f/a/h/j;->h:I

    .line 40
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->n()I

    move-result v2

    neg-int v2, v2

    .line 41
    iput-object v6, v3, Lb/f/a/h/j;->d:Lb/f/a/h/j;

    int-to-float v2, v2

    iput v2, v3, Lb/f/a/h/j;->e:F

    .line 42
    iget-object v2, v6, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {v2, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    if-eqz v9, :cond_13

    .line 43
    :goto_7
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->l()Lb/f/a/h/k;

    move-result-object v2

    const/4 v11, -0x1

    invoke-virtual {v3, v6, v11, v2}, Lb/f/a/h/j;->h(Lb/f/a/h/j;ILb/f/a/h/k;)V

    goto :goto_a

    :cond_13
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->n()I

    move-result v2

    neg-int v2, v2

    .line 44
    :goto_8
    iput-object v6, v3, Lb/f/a/h/j;->d:Lb/f/a/h/j;

    int-to-float v2, v2

    iput v2, v3, Lb/f/a/h/j;->e:F

    .line 45
    iget-object v2, v6, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {v2, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_a

    :cond_14
    if-eqz v2, :cond_16

    .line 46
    iget-object v2, v0, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    iget-object v2, v2, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-eqz v2, :cond_16

    .line 47
    iput v15, v3, Lb/f/a/h/j;->h:I

    iput v15, v6, Lb/f/a/h/j;->h:I

    if-eqz v9, :cond_15

    .line 48
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->l()Lb/f/a/h/k;

    move-result-object v2

    .line 49
    iget-object v2, v2, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {v2, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 50
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->l()Lb/f/a/h/k;

    move-result-object v2

    .line 51
    iget-object v2, v2, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {v2, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 52
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->l()Lb/f/a/h/k;

    move-result-object v2

    .line 53
    iput-object v6, v3, Lb/f/a/h/j;->i:Lb/f/a/h/j;

    iput-object v2, v3, Lb/f/a/h/j;->l:Lb/f/a/h/k;

    const/4 v2, -0x1

    iput v2, v3, Lb/f/a/h/j;->m:I

    .line 54
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->l()Lb/f/a/h/k;

    move-result-object v2

    .line 55
    iput-object v3, v6, Lb/f/a/h/j;->i:Lb/f/a/h/j;

    iput-object v2, v6, Lb/f/a/h/j;->l:Lb/f/a/h/k;

    iput v10, v6, Lb/f/a/h/j;->m:I

    goto :goto_a

    .line 56
    :cond_15
    :goto_9
    iput-object v6, v3, Lb/f/a/h/j;->i:Lb/f/a/h/j;

    iput-object v3, v6, Lb/f/a/h/j;->i:Lb/f/a/h/j;

    .line 57
    :cond_16
    :goto_a
    iget-object v2, v0, Lb/f/a/h/d;->C:[Lb/f/a/h/d$a;

    aget-object v2, v2, v10

    if-ne v2, v12, :cond_17

    invoke-static {v0, v10}, Lb/f/a/h/i;->a(Lb/f/a/h/d;I)Z

    move-result v2

    if-eqz v2, :cond_17

    const/4 v2, 0x1

    goto :goto_b

    :cond_17
    const/4 v2, 0x0

    :goto_b
    iget v3, v4, Lb/f/a/h/j;->h:I

    if-eq v3, v5, :cond_28

    iget v3, v7, Lb/f/a/h/j;->h:I

    if-eq v3, v5, :cond_28

    iget-object v3, v0, Lb/f/a/h/d;->C:[Lb/f/a/h/d$a;

    aget-object v3, v3, v10

    if-eq v3, v1, :cond_20

    if-eqz v2, :cond_18

    .line 58
    iget v1, v0, Lb/f/a/h/d;->Y:I

    if-ne v1, v8, :cond_18

    goto/16 :goto_d

    :cond_18
    if-eqz v2, :cond_28

    .line 59
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->h()I

    move-result v1

    .line 60
    iput v10, v4, Lb/f/a/h/j;->h:I

    iput v10, v7, Lb/f/a/h/j;->h:I

    .line 61
    iget-object v2, v0, Lb/f/a/h/d;->t:Lb/f/a/h/c;

    iget-object v2, v2, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-nez v2, :cond_19

    iget-object v3, v0, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    iget-object v3, v3, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-nez v3, :cond_19

    if-eqz v9, :cond_1a

    goto :goto_c

    :cond_19
    if-eqz v2, :cond_1b

    iget-object v3, v0, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    iget-object v3, v3, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-nez v3, :cond_1b

    if-eqz v9, :cond_1a

    :goto_c
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->k()Lb/f/a/h/k;

    move-result-object v1

    invoke-virtual {v7, v4, v10, v1}, Lb/f/a/h/j;->h(Lb/f/a/h/j;ILb/f/a/h/k;)V

    goto/16 :goto_14

    .line 62
    :cond_1a
    iput-object v4, v7, Lb/f/a/h/j;->d:Lb/f/a/h/j;

    int-to-float v1, v1

    iput v1, v7, Lb/f/a/h/j;->e:F

    .line 63
    iget-object v1, v4, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {v1, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto/16 :goto_14

    :cond_1b
    if-nez v2, :cond_1d

    .line 64
    iget-object v3, v0, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    iget-object v3, v3, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-eqz v3, :cond_1d

    if-eqz v9, :cond_1c

    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->k()Lb/f/a/h/k;

    move-result-object v1

    const/4 v2, -0x1

    invoke-virtual {v4, v7, v2, v1}, Lb/f/a/h/j;->h(Lb/f/a/h/j;ILb/f/a/h/k;)V

    goto/16 :goto_14

    :cond_1c
    neg-int v1, v1

    .line 65
    iput-object v7, v4, Lb/f/a/h/j;->d:Lb/f/a/h/j;

    int-to-float v1, v1

    iput v1, v4, Lb/f/a/h/j;->e:F

    .line 66
    iget-object v1, v7, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {v1, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto/16 :goto_14

    :cond_1d
    if-eqz v2, :cond_28

    .line 67
    iget-object v2, v0, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    iget-object v2, v2, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-eqz v2, :cond_28

    if-eqz v9, :cond_1e

    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->k()Lb/f/a/h/k;

    move-result-object v2

    .line 68
    iget-object v2, v2, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {v2, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 69
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->l()Lb/f/a/h/k;

    move-result-object v2

    .line 70
    iget-object v2, v2, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {v2, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 71
    :cond_1e
    iget v2, v0, Lb/f/a/h/d;->G:F

    cmpl-float v2, v2, v16

    if-nez v2, :cond_1f

    .line 72
    iput v14, v4, Lb/f/a/h/j;->h:I

    iput v14, v7, Lb/f/a/h/j;->h:I

    .line 73
    iput-object v7, v4, Lb/f/a/h/j;->i:Lb/f/a/h/j;

    iput-object v4, v7, Lb/f/a/h/j;->i:Lb/f/a/h/j;

    goto/16 :goto_14

    .line 74
    :cond_1f
    iput v15, v4, Lb/f/a/h/j;->h:I

    iput v15, v7, Lb/f/a/h/j;->h:I

    .line 75
    iput-object v7, v4, Lb/f/a/h/j;->i:Lb/f/a/h/j;

    iput-object v4, v7, Lb/f/a/h/j;->i:Lb/f/a/h/j;

    .line 76
    invoke-virtual {v0, v1}, Lb/f/a/h/d;->w(I)V

    iget v1, v0, Lb/f/a/h/d;->Q:I

    if-lez v1, :cond_28

    goto :goto_10

    :cond_20
    :goto_d
    iget-object v1, v0, Lb/f/a/h/d;->t:Lb/f/a/h/c;

    iget-object v1, v1, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-nez v1, :cond_22

    iget-object v2, v0, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    iget-object v2, v2, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-nez v2, :cond_22

    .line 77
    iput v10, v4, Lb/f/a/h/j;->h:I

    iput v10, v7, Lb/f/a/h/j;->h:I

    if-eqz v9, :cond_21

    .line 78
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->k()Lb/f/a/h/k;

    move-result-object v1

    invoke-virtual {v7, v4, v10, v1}, Lb/f/a/h/j;->h(Lb/f/a/h/j;ILb/f/a/h/k;)V

    goto :goto_e

    :cond_21
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->h()I

    move-result v1

    .line 79
    iput-object v4, v7, Lb/f/a/h/j;->d:Lb/f/a/h/j;

    int-to-float v1, v1

    iput v1, v7, Lb/f/a/h/j;->e:F

    .line 80
    iget-object v1, v4, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {v1, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 81
    :goto_e
    iget-object v1, v0, Lb/f/a/h/d;->w:Lb/f/a/h/c;

    iget-object v2, v1, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-eqz v2, :cond_28

    .line 82
    iget-object v1, v1, Lb/f/a/h/c;->a:Lb/f/a/h/j;

    .line 83
    iput v10, v1, Lb/f/a/h/j;->h:I

    .line 84
    iget v2, v0, Lb/f/a/h/d;->Q:I

    neg-int v2, v2

    invoke-virtual {v4, v10, v1, v2}, Lb/f/a/h/j;->f(ILb/f/a/h/j;I)V

    goto/16 :goto_14

    :cond_22
    if-eqz v1, :cond_24

    iget-object v2, v0, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    iget-object v2, v2, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-nez v2, :cond_24

    .line 85
    iput v10, v4, Lb/f/a/h/j;->h:I

    iput v10, v7, Lb/f/a/h/j;->h:I

    if-eqz v9, :cond_23

    .line 86
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->k()Lb/f/a/h/k;

    move-result-object v1

    invoke-virtual {v7, v4, v10, v1}, Lb/f/a/h/j;->h(Lb/f/a/h/j;ILb/f/a/h/k;)V

    goto :goto_f

    :cond_23
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->h()I

    move-result v1

    .line 87
    iput-object v4, v7, Lb/f/a/h/j;->d:Lb/f/a/h/j;

    int-to-float v1, v1

    iput v1, v7, Lb/f/a/h/j;->e:F

    .line 88
    iget-object v1, v4, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {v1, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 89
    :goto_f
    iget v1, v0, Lb/f/a/h/d;->Q:I

    if-lez v1, :cond_28

    :goto_10
    iget-object v2, v0, Lb/f/a/h/d;->w:Lb/f/a/h/c;

    goto :goto_13

    :cond_24
    if-nez v1, :cond_26

    iget-object v2, v0, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    iget-object v2, v2, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-eqz v2, :cond_26

    .line 90
    iput v10, v4, Lb/f/a/h/j;->h:I

    iput v10, v7, Lb/f/a/h/j;->h:I

    if-eqz v9, :cond_25

    .line 91
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->k()Lb/f/a/h/k;

    move-result-object v1

    const/4 v2, -0x1

    invoke-virtual {v4, v7, v2, v1}, Lb/f/a/h/j;->h(Lb/f/a/h/j;ILb/f/a/h/k;)V

    goto :goto_11

    :cond_25
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->h()I

    move-result v1

    neg-int v1, v1

    .line 92
    iput-object v7, v4, Lb/f/a/h/j;->d:Lb/f/a/h/j;

    int-to-float v1, v1

    iput v1, v4, Lb/f/a/h/j;->e:F

    .line 93
    iget-object v1, v7, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {v1, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 94
    :goto_11
    iget v1, v0, Lb/f/a/h/d;->Q:I

    if-lez v1, :cond_28

    goto :goto_10

    :cond_26
    if-eqz v1, :cond_28

    iget-object v1, v0, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    iget-object v1, v1, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-eqz v1, :cond_28

    .line 95
    iput v15, v4, Lb/f/a/h/j;->h:I

    iput v15, v7, Lb/f/a/h/j;->h:I

    if-eqz v9, :cond_27

    .line 96
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->k()Lb/f/a/h/k;

    move-result-object v1

    .line 97
    iput-object v7, v4, Lb/f/a/h/j;->i:Lb/f/a/h/j;

    iput-object v1, v4, Lb/f/a/h/j;->l:Lb/f/a/h/k;

    const/4 v1, -0x1

    iput v1, v4, Lb/f/a/h/j;->m:I

    .line 98
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->k()Lb/f/a/h/k;

    move-result-object v1

    .line 99
    iput-object v4, v7, Lb/f/a/h/j;->i:Lb/f/a/h/j;

    iput-object v1, v7, Lb/f/a/h/j;->l:Lb/f/a/h/k;

    iput v10, v7, Lb/f/a/h/j;->m:I

    .line 100
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->k()Lb/f/a/h/k;

    move-result-object v1

    .line 101
    iget-object v1, v1, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {v1, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 102
    invoke-virtual/range {p0 .. p0}, Lb/f/a/h/d;->l()Lb/f/a/h/k;

    move-result-object v1

    .line 103
    iget-object v1, v1, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {v1, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_12

    .line 104
    :cond_27
    iput-object v7, v4, Lb/f/a/h/j;->i:Lb/f/a/h/j;

    iput-object v4, v7, Lb/f/a/h/j;->i:Lb/f/a/h/j;

    .line 105
    :goto_12
    iget v1, v0, Lb/f/a/h/d;->Q:I

    if-lez v1, :cond_28

    goto :goto_10

    .line 106
    :goto_13
    iget-object v2, v2, Lb/f/a/h/c;->a:Lb/f/a/h/j;

    .line 107
    invoke-virtual {v2, v10, v4, v1}, Lb/f/a/h/j;->f(ILb/f/a/h/j;I)V

    :cond_28
    :goto_14
    return-void
.end method

.method public final d(Lb/f/a/e;ZLb/f/a/g;Lb/f/a/g;Lb/f/a/h/d$a;ZLb/f/a/h/c;Lb/f/a/h/c;IIIIFZZIIIFZ)V
    .locals 23

    move-object/from16 v0, p0

    move-object/from16 v10, p1

    move-object/from16 v11, p3

    move-object/from16 v12, p4

    move-object/from16 v13, p7

    move-object/from16 v14, p8

    move/from16 v1, p11

    move/from16 v2, p12

    sget-object v3, Lb/f/a/h/c$b;->f:Lb/f/a/h/c$b;

    invoke-virtual {v10, v13}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v15

    invoke-virtual {v10, v14}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v9

    .line 1
    iget-object v4, v13, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    .line 2
    invoke-virtual {v10, v4}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v8

    .line 3
    iget-object v4, v14, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    .line 4
    invoke-virtual {v10, v4}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v7

    iget-boolean v4, v10, Lb/f/a/e;->f:Z

    const/4 v5, 0x1

    if-eqz v4, :cond_1

    .line 5
    iget-object v4, v13, Lb/f/a/h/c;->a:Lb/f/a/h/j;

    .line 6
    iget v6, v4, Lb/f/a/h/l;->b:I

    if-ne v6, v5, :cond_1

    .line 7
    iget-object v6, v14, Lb/f/a/h/c;->a:Lb/f/a/h/j;

    .line 8
    iget v6, v6, Lb/f/a/h/l;->b:I

    if-ne v6, v5, :cond_1

    invoke-virtual {v4, v10}, Lb/f/a/h/j;->e(Lb/f/a/e;)V

    .line 9
    iget-object v1, v14, Lb/f/a/h/c;->a:Lb/f/a/h/j;

    .line 10
    invoke-virtual {v1, v10}, Lb/f/a/h/j;->e(Lb/f/a/e;)V

    if-nez p15, :cond_0

    if-eqz p2, :cond_0

    const/4 v1, 0x0

    const/4 v2, 0x6

    invoke-virtual {v10, v12, v9, v1, v2}, Lb/f/a/e;->f(Lb/f/a/g;Lb/f/a/g;II)V

    :cond_0
    return-void

    :cond_1
    invoke-virtual/range {p7 .. p7}, Lb/f/a/h/c;->c()Z

    move-result v17

    invoke-virtual/range {p8 .. p8}, Lb/f/a/h/c;->c()Z

    move-result v18

    iget-object v4, v0, Lb/f/a/h/d;->z:Lb/f/a/h/c;

    invoke-virtual {v4}, Lb/f/a/h/c;->c()Z

    move-result v19

    if-eqz v18, :cond_2

    add-int/lit8 v4, v17, 0x1

    goto :goto_0

    :cond_2
    move/from16 v4, v17

    :goto_0
    if-eqz v19, :cond_3

    add-int/lit8 v4, v4, 0x1

    :cond_3
    move v6, v4

    if-eqz p14, :cond_4

    const/4 v4, 0x3

    goto :goto_1

    :cond_4
    move/from16 v4, p16

    :goto_1
    invoke-virtual/range {p5 .. p5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    const/4 v14, 0x2

    move/from16 v20, v6

    if-eqz v5, :cond_7

    const/4 v6, 0x1

    if-eq v5, v6, :cond_7

    if-eq v5, v14, :cond_5

    goto :goto_2

    :cond_5
    const/4 v6, 0x4

    if-ne v4, v6, :cond_6

    goto :goto_3

    :cond_6
    const/4 v5, 0x1

    goto :goto_4

    :cond_7
    :goto_2
    const/4 v6, 0x4

    :goto_3
    const/4 v5, 0x0

    :goto_4
    iget v6, v0, Lb/f/a/h/d;->Y:I

    const/16 v14, 0x8

    if-ne v6, v14, :cond_8

    const/4 v5, 0x0

    const/4 v6, 0x0

    goto :goto_5

    :cond_8
    move v6, v5

    move/from16 v5, p10

    :goto_5
    if-eqz p20, :cond_a

    if-nez v17, :cond_9

    if-nez v18, :cond_9

    if-nez v19, :cond_9

    move/from16 v14, p9

    invoke-virtual {v10, v15, v14}, Lb/f/a/e;->e(Lb/f/a/g;I)V

    goto :goto_6

    :cond_9
    if-eqz v17, :cond_a

    if-nez v18, :cond_a

    invoke-virtual/range {p7 .. p7}, Lb/f/a/h/c;->b()I

    move-result v14

    move-object/from16 v21, v7

    const/4 v7, 0x6

    invoke-virtual {v10, v15, v8, v14, v7}, Lb/f/a/e;->d(Lb/f/a/g;Lb/f/a/g;II)Lb/f/a/b;

    goto :goto_7

    :cond_a
    :goto_6
    move-object/from16 v21, v7

    const/4 v7, 0x6

    :goto_7
    if-nez v6, :cond_e

    const/4 v3, 0x0

    const/4 v14, 0x3

    if-eqz p6, :cond_c

    invoke-virtual {v10, v9, v15, v3, v14}, Lb/f/a/e;->d(Lb/f/a/g;Lb/f/a/g;II)Lb/f/a/b;

    if-lez v1, :cond_b

    invoke-virtual {v10, v9, v15, v1, v7}, Lb/f/a/e;->f(Lb/f/a/g;Lb/f/a/g;II)V

    :cond_b
    const v5, 0x7fffffff

    if-ge v2, v5, :cond_d

    invoke-virtual {v10, v9, v15, v2, v7}, Lb/f/a/e;->g(Lb/f/a/g;Lb/f/a/g;II)V

    goto :goto_8

    :cond_c
    invoke-virtual {v10, v9, v15, v5, v7}, Lb/f/a/e;->d(Lb/f/a/g;Lb/f/a/g;II)Lb/f/a/b;

    :cond_d
    :goto_8
    move/from16 v14, p17

    move/from16 v2, p18

    move/from16 p6, v4

    move v0, v6

    move-object/from16 v22, v8

    move-object v3, v9

    move/from16 v13, v20

    move-object/from16 v11, v21

    const/16 v20, 0x4

    goto/16 :goto_f

    :cond_e
    const/4 v14, 0x3

    const/4 v2, -0x2

    move/from16 v14, p17

    move/from16 v7, p18

    if-ne v14, v2, :cond_f

    move v14, v5

    :cond_f
    if-ne v7, v2, :cond_10

    move v2, v5

    goto :goto_9

    :cond_10
    move v2, v7

    :goto_9
    const/4 v7, 0x6

    if-lez v14, :cond_11

    invoke-virtual {v10, v9, v15, v14, v7}, Lb/f/a/e;->f(Lb/f/a/g;Lb/f/a/g;II)V

    invoke-static {v5, v14}, Ljava/lang/Math;->max(II)I

    move-result v5

    :cond_11
    if-lez v2, :cond_12

    invoke-virtual {v10, v9, v15, v2, v7}, Lb/f/a/e;->g(Lb/f/a/g;Lb/f/a/g;II)V

    invoke-static {v5, v2}, Ljava/lang/Math;->min(II)I

    move-result v5

    :cond_12
    const/4 v7, 0x1

    if-ne v4, v7, :cond_15

    const/4 v3, 0x6

    if-eqz p2, :cond_13

    :goto_a
    invoke-virtual {v10, v9, v15, v5, v3}, Lb/f/a/e;->d(Lb/f/a/g;Lb/f/a/g;II)Lb/f/a/b;

    goto/16 :goto_d

    :cond_13
    if-eqz p15, :cond_14

    const/4 v3, 0x4

    goto :goto_a

    :cond_14
    const/4 v3, 0x1

    goto :goto_a

    :cond_15
    const/4 v7, 0x2

    const/16 v16, 0x6

    if-ne v4, v7, :cond_18

    .line 11
    iget-object v6, v13, Lb/f/a/h/c;->c:Lb/f/a/h/c$b;

    .line 12
    sget-object v7, Lb/f/a/h/c$b;->d:Lb/f/a/h/c$b;

    if-eq v6, v7, :cond_17

    if-ne v6, v3, :cond_16

    goto :goto_b

    :cond_16
    iget-object v3, v0, Lb/f/a/h/d;->D:Lb/f/a/h/d;

    sget-object v6, Lb/f/a/h/c$b;->c:Lb/f/a/h/c$b;

    invoke-virtual {v3, v6}, Lb/f/a/h/d;->f(Lb/f/a/h/c$b;)Lb/f/a/h/c;

    move-result-object v3

    invoke-virtual {v10, v3}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v3

    iget-object v6, v0, Lb/f/a/h/d;->D:Lb/f/a/h/d;

    sget-object v7, Lb/f/a/h/c$b;->e:Lb/f/a/h/c$b;

    invoke-virtual {v6, v7}, Lb/f/a/h/d;->f(Lb/f/a/h/c$b;)Lb/f/a/h/c;

    move-result-object v6

    invoke-virtual {v10, v6}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v6

    move-object v7, v6

    goto :goto_c

    :cond_17
    :goto_b
    iget-object v6, v0, Lb/f/a/h/d;->D:Lb/f/a/h/d;

    invoke-virtual {v6, v7}, Lb/f/a/h/d;->f(Lb/f/a/h/c$b;)Lb/f/a/h/c;

    move-result-object v6

    invoke-virtual {v10, v6}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v6

    iget-object v7, v0, Lb/f/a/h/d;->D:Lb/f/a/h/d;

    invoke-virtual {v7, v3}, Lb/f/a/h/d;->f(Lb/f/a/h/c$b;)Lb/f/a/h/c;

    move-result-object v3

    invoke-virtual {v10, v3}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    move-result-object v3

    move-object v7, v3

    move-object v3, v6

    :goto_c
    invoke-virtual/range {p1 .. p1}, Lb/f/a/e;->m()Lb/f/a/b;

    move-result-object v6

    move v13, v4

    const/4 v0, 0x3

    move-object v4, v6

    move v0, v5

    move-object v5, v9

    move-object v1, v6

    move/from16 p6, v13

    move/from16 v13, v20

    const/16 v20, 0x4

    move-object v6, v15

    move-object/from16 v11, v21

    move-object/from16 v22, v8

    move-object v8, v3

    move-object v3, v9

    move/from16 v9, p19

    invoke-virtual/range {v4 .. v9}, Lb/f/a/b;->c(Lb/f/a/g;Lb/f/a/g;Lb/f/a/g;Lb/f/a/g;F)Lb/f/a/b;

    invoke-virtual {v10, v1}, Lb/f/a/e;->c(Lb/f/a/b;)V

    const/4 v6, 0x0

    goto :goto_e

    :cond_18
    :goto_d
    move/from16 p6, v4

    move v0, v5

    move-object/from16 v22, v8

    move-object v3, v9

    move/from16 v13, v20

    move-object/from16 v11, v21

    const/16 v20, 0x4

    :goto_e
    if-eqz v6, :cond_1a

    const/4 v1, 0x2

    if-eq v13, v1, :cond_1a

    if-nez p14, :cond_1a

    invoke-static {v14, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    if-lez v2, :cond_19

    invoke-static {v2, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    :cond_19
    const/4 v1, 0x6

    invoke-virtual {v10, v3, v15, v0, v1}, Lb/f/a/e;->d(Lb/f/a/g;Lb/f/a/g;II)Lb/f/a/b;

    const/4 v0, 0x0

    goto :goto_f

    :cond_1a
    move v0, v6

    :goto_f
    if-eqz p20, :cond_36

    if-eqz p15, :cond_1b

    goto/16 :goto_1f

    :cond_1b
    const/4 v13, 0x5

    if-nez v17, :cond_1c

    if-nez v18, :cond_1c

    if-nez v19, :cond_1c

    if-eqz p2, :cond_33

    goto :goto_10

    :cond_1c
    if-eqz v17, :cond_1d

    if-nez v18, :cond_1d

    if-eqz p2, :cond_33

    :goto_10
    const/4 v1, 0x0

    invoke-virtual {v10, v12, v3, v1, v13}, Lb/f/a/e;->f(Lb/f/a/g;Lb/f/a/g;II)V

    goto/16 :goto_1d

    :cond_1d
    const/4 v1, 0x0

    if-nez v17, :cond_1e

    if-eqz v18, :cond_1e

    invoke-virtual/range {p8 .. p8}, Lb/f/a/h/c;->b()I

    move-result v0

    neg-int v0, v0

    const/4 v2, 0x6

    invoke-virtual {v10, v3, v11, v0, v2}, Lb/f/a/e;->d(Lb/f/a/g;Lb/f/a/g;II)Lb/f/a/b;

    if-eqz p2, :cond_33

    move-object/from16 v11, p3

    invoke-virtual {v10, v15, v11, v1, v13}, Lb/f/a/e;->f(Lb/f/a/g;Lb/f/a/g;II)V

    goto/16 :goto_1d

    :cond_1e
    move-object v9, v11

    move-object/from16 v11, p3

    if-eqz v17, :cond_33

    if-eqz v18, :cond_33

    if-eqz v0, :cond_28

    if-eqz p2, :cond_1f

    if-nez p11, :cond_1f

    const/4 v4, 0x6

    invoke-virtual {v10, v3, v15, v1, v4}, Lb/f/a/e;->f(Lb/f/a/g;Lb/f/a/g;II)V

    :cond_1f
    if-nez p6, :cond_24

    if-gtz v2, :cond_21

    if-lez v14, :cond_20

    goto :goto_11

    :cond_20
    const/4 v1, 0x0

    const/4 v6, 0x6

    goto :goto_12

    :cond_21
    :goto_11
    const/4 v1, 0x1

    const/4 v6, 0x4

    :goto_12
    invoke-virtual/range {p7 .. p7}, Lb/f/a/h/c;->b()I

    move-result v4

    move-object/from16 v8, v22

    invoke-virtual {v10, v15, v8, v4, v6}, Lb/f/a/e;->d(Lb/f/a/g;Lb/f/a/g;II)Lb/f/a/b;

    invoke-virtual/range {p8 .. p8}, Lb/f/a/h/c;->b()I

    move-result v4

    neg-int v4, v4

    invoke-virtual {v10, v3, v9, v4, v6}, Lb/f/a/e;->d(Lb/f/a/g;Lb/f/a/g;II)Lb/f/a/b;

    if-gtz v2, :cond_23

    if-lez v14, :cond_22

    goto :goto_13

    :cond_22
    const/4 v6, 0x0

    goto :goto_14

    :cond_23
    :goto_13
    const/4 v6, 0x1

    :goto_14
    move-object/from16 v7, p0

    move/from16 v17, v1

    move v5, v6

    const/4 v14, 0x1

    goto :goto_18

    :cond_24
    move/from16 v4, p6

    move-object/from16 v8, v22

    const/4 v14, 0x1

    if-ne v4, v14, :cond_25

    const/4 v5, 0x1

    const/16 v17, 0x1

    const/16 v18, 0x6

    move-object/from16 v7, p0

    goto :goto_19

    :cond_25
    const/4 v1, 0x3

    move-object/from16 v7, p0

    if-ne v4, v1, :cond_27

    if-nez p14, :cond_26

    iget v1, v7, Lb/f/a/h/d;->n:I

    const/4 v4, -0x1

    if-eq v1, v4, :cond_26

    if-gtz v2, :cond_26

    const/4 v6, 0x6

    goto :goto_15

    :cond_26
    const/4 v6, 0x4

    :goto_15
    invoke-virtual/range {p7 .. p7}, Lb/f/a/h/c;->b()I

    move-result v1

    invoke-virtual {v10, v15, v8, v1, v6}, Lb/f/a/e;->d(Lb/f/a/g;Lb/f/a/g;II)Lb/f/a/b;

    invoke-virtual/range {p8 .. p8}, Lb/f/a/h/c;->b()I

    move-result v1

    neg-int v1, v1

    invoke-virtual {v10, v3, v9, v1, v6}, Lb/f/a/e;->d(Lb/f/a/g;Lb/f/a/g;II)Lb/f/a/b;

    const/4 v5, 0x1

    const/4 v6, 0x1

    goto :goto_17

    :cond_27
    const/4 v6, 0x0

    goto :goto_16

    :cond_28
    move-object/from16 v7, p0

    move-object/from16 v8, v22

    const/4 v14, 0x1

    const/4 v6, 0x1

    :goto_16
    move v5, v6

    const/4 v6, 0x0

    :goto_17
    move/from16 v17, v6

    :goto_18
    const/16 v18, 0x5

    :goto_19
    if-eqz v5, :cond_2a

    invoke-virtual/range {p7 .. p7}, Lb/f/a/h/c;->b()I

    move-result v4

    invoke-virtual/range {p8 .. p8}, Lb/f/a/h/c;->b()I

    move-result v19

    move-object/from16 v1, p1

    move-object v2, v15

    move-object v6, v3

    move-object v3, v8

    move/from16 v5, p13

    move-object/from16 p5, v6

    move-object v6, v9

    move-object/from16 v7, p5

    move-object v13, v8

    move/from16 v8, v19

    move-object v14, v9

    move/from16 v9, v18

    invoke-virtual/range {v1 .. v9}, Lb/f/a/e;->b(Lb/f/a/g;Lb/f/a/g;IFLb/f/a/g;Lb/f/a/g;II)V

    move-object/from16 v1, p7

    iget-object v2, v1, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    iget-object v2, v2, Lb/f/a/h/c;->b:Lb/f/a/h/d;

    instance-of v2, v2, Lb/f/a/h/a;

    move-object/from16 v3, p8

    iget-object v4, v3, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    iget-object v4, v4, Lb/f/a/h/c;->b:Lb/f/a/h/d;

    instance-of v4, v4, Lb/f/a/h/a;

    if-eqz v2, :cond_29

    if-nez v4, :cond_29

    const/4 v5, 0x1

    const/4 v6, 0x6

    goto :goto_1a

    :cond_29
    if-nez v2, :cond_2b

    if-eqz v4, :cond_2b

    move/from16 v2, p2

    const/4 v4, 0x5

    const/4 v5, 0x1

    const/4 v6, 0x6

    goto :goto_1b

    :cond_2a
    move-object/from16 v1, p7

    move-object/from16 p5, v3

    move-object v13, v8

    move-object v14, v9

    move-object/from16 v3, p8

    :cond_2b
    move/from16 v5, p2

    const/4 v6, 0x5

    :goto_1a
    move v2, v5

    move v4, v6

    const/4 v6, 0x5

    move/from16 v5, p2

    :goto_1b
    if-eqz v17, :cond_2c

    const/4 v4, 0x6

    const/4 v6, 0x6

    :cond_2c
    if-nez v0, :cond_2d

    if-nez v5, :cond_2e

    :cond_2d
    if-eqz v17, :cond_2f

    :cond_2e
    invoke-virtual/range {p7 .. p7}, Lb/f/a/h/c;->b()I

    move-result v1

    invoke-virtual {v10, v15, v13, v1, v6}, Lb/f/a/e;->f(Lb/f/a/g;Lb/f/a/g;II)V

    :cond_2f
    if-nez v0, :cond_30

    if-nez v2, :cond_31

    :cond_30
    if-eqz v17, :cond_32

    :cond_31
    invoke-virtual/range {p8 .. p8}, Lb/f/a/h/c;->b()I

    move-result v0

    neg-int v0, v0

    move-object/from16 v1, p5

    invoke-virtual {v10, v1, v14, v0, v4}, Lb/f/a/e;->g(Lb/f/a/g;Lb/f/a/g;II)V

    goto :goto_1c

    :cond_32
    move-object/from16 v1, p5

    :goto_1c
    const/4 v0, 0x0

    const/4 v2, 0x6

    if-eqz p2, :cond_34

    invoke-virtual {v10, v15, v11, v0, v2}, Lb/f/a/e;->f(Lb/f/a/g;Lb/f/a/g;II)V

    goto :goto_1e

    :cond_33
    :goto_1d
    move-object v1, v3

    const/4 v0, 0x0

    const/4 v2, 0x6

    :cond_34
    :goto_1e
    if-eqz p2, :cond_35

    invoke-virtual {v10, v12, v1, v0, v2}, Lb/f/a/e;->f(Lb/f/a/g;Lb/f/a/g;II)V

    :cond_35
    return-void

    :cond_36
    :goto_1f
    move-object/from16 v11, p3

    move-object v1, v3

    const/4 v0, 0x0

    const/4 v2, 0x6

    const/4 v3, 0x2

    if-ge v13, v3, :cond_37

    if-eqz p2, :cond_37

    invoke-virtual {v10, v15, v11, v0, v2}, Lb/f/a/e;->f(Lb/f/a/g;Lb/f/a/g;II)V

    invoke-virtual {v10, v12, v1, v0, v2}, Lb/f/a/e;->f(Lb/f/a/g;Lb/f/a/g;II)V

    :cond_37
    return-void
.end method

.method public e(Lb/f/a/e;)V
    .locals 1

    iget-object v0, p0, Lb/f/a/h/d;->s:Lb/f/a/h/c;

    invoke-virtual {p1, v0}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    iget-object v0, p0, Lb/f/a/h/d;->t:Lb/f/a/h/c;

    invoke-virtual {p1, v0}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    iget-object v0, p0, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    invoke-virtual {p1, v0}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    iget-object v0, p0, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    invoke-virtual {p1, v0}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    iget v0, p0, Lb/f/a/h/d;->Q:I

    if-lez v0, :cond_0

    iget-object v0, p0, Lb/f/a/h/d;->w:Lb/f/a/h/c;

    invoke-virtual {p1, v0}, Lb/f/a/e;->l(Ljava/lang/Object;)Lb/f/a/g;

    :cond_0
    return-void
.end method

.method public f(Lb/f/a/h/c$b;)Lb/f/a/h/c;
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/AssertionError;

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    :pswitch_0
    const/4 p1, 0x0

    return-object p1

    :pswitch_1
    iget-object p1, p0, Lb/f/a/h/d;->y:Lb/f/a/h/c;

    return-object p1

    :pswitch_2
    iget-object p1, p0, Lb/f/a/h/d;->x:Lb/f/a/h/c;

    return-object p1

    :pswitch_3
    iget-object p1, p0, Lb/f/a/h/d;->z:Lb/f/a/h/c;

    return-object p1

    :pswitch_4
    iget-object p1, p0, Lb/f/a/h/d;->w:Lb/f/a/h/c;

    return-object p1

    :pswitch_5
    iget-object p1, p0, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    return-object p1

    :pswitch_6
    iget-object p1, p0, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    return-object p1

    :pswitch_7
    iget-object p1, p0, Lb/f/a/h/d;->t:Lb/f/a/h/c;

    return-object p1

    :pswitch_8
    iget-object p1, p0, Lb/f/a/h/d;->s:Lb/f/a/h/c;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public g(I)Lb/f/a/h/d$a;
    .locals 1

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lb/f/a/h/d;->i()Lb/f/a/h/d$a;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 v0, 0x1

    if-ne p1, v0, :cond_1

    invoke-virtual {p0}, Lb/f/a/h/d;->m()Lb/f/a/h/d$a;

    move-result-object p1

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public h()I
    .locals 2

    iget v0, p0, Lb/f/a/h/d;->Y:I

    const/16 v1, 0x8

    if-ne v0, v1, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    iget v0, p0, Lb/f/a/h/d;->F:I

    return v0
.end method

.method public i()Lb/f/a/h/d$a;
    .locals 2

    iget-object v0, p0, Lb/f/a/h/d;->C:[Lb/f/a/h/d$a;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    return-object v0
.end method

.method public j(I)I
    .locals 1

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lb/f/a/h/d;->n()I

    move-result p1

    return p1

    :cond_0
    const/4 v0, 0x1

    if-ne p1, v0, :cond_1

    invoke-virtual {p0}, Lb/f/a/h/d;->h()I

    move-result p1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public k()Lb/f/a/h/k;
    .locals 1

    iget-object v0, p0, Lb/f/a/h/d;->d:Lb/f/a/h/k;

    if-nez v0, :cond_0

    new-instance v0, Lb/f/a/h/k;

    invoke-direct {v0}, Lb/f/a/h/k;-><init>()V

    iput-object v0, p0, Lb/f/a/h/d;->d:Lb/f/a/h/k;

    :cond_0
    iget-object v0, p0, Lb/f/a/h/d;->d:Lb/f/a/h/k;

    return-object v0
.end method

.method public l()Lb/f/a/h/k;
    .locals 1

    iget-object v0, p0, Lb/f/a/h/d;->c:Lb/f/a/h/k;

    if-nez v0, :cond_0

    new-instance v0, Lb/f/a/h/k;

    invoke-direct {v0}, Lb/f/a/h/k;-><init>()V

    iput-object v0, p0, Lb/f/a/h/d;->c:Lb/f/a/h/k;

    :cond_0
    iget-object v0, p0, Lb/f/a/h/d;->c:Lb/f/a/h/k;

    return-object v0
.end method

.method public m()Lb/f/a/h/d$a;
    .locals 2

    iget-object v0, p0, Lb/f/a/h/d;->C:[Lb/f/a/h/d$a;

    const/4 v1, 0x1

    aget-object v0, v0, v1

    return-object v0
.end method

.method public n()I
    .locals 2

    iget v0, p0, Lb/f/a/h/d;->Y:I

    const/16 v1, 0x8

    if-ne v0, v1, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    iget v0, p0, Lb/f/a/h/d;->E:I

    return v0
.end method

.method public o(Lb/f/a/h/c$b;Lb/f/a/h/d;Lb/f/a/h/c$b;II)V
    .locals 7

    invoke-virtual {p0, p1}, Lb/f/a/h/d;->f(Lb/f/a/h/c$b;)Lb/f/a/h/c;

    move-result-object v0

    invoke-virtual {p2, p3}, Lb/f/a/h/d;->f(Lb/f/a/h/c$b;)Lb/f/a/h/c;

    move-result-object v1

    sget-object v4, Lb/f/a/h/c$a;->c:Lb/f/a/h/c$a;

    const/4 v5, 0x0

    const/4 v6, 0x1

    move v2, p4

    move v3, p5

    invoke-virtual/range {v0 .. v6}, Lb/f/a/h/c;->a(Lb/f/a/h/c;IILb/f/a/h/c$a;IZ)Z

    return-void
.end method

.method public final p(I)Z
    .locals 4

    mul-int/lit8 p1, p1, 0x2

    iget-object v0, p0, Lb/f/a/h/d;->A:[Lb/f/a/h/c;

    aget-object v1, v0, p1

    iget-object v1, v1, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    aget-object v1, v0, p1

    iget-object v1, v1, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    iget-object v1, v1, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    aget-object v3, v0, p1

    if-eq v1, v3, :cond_0

    add-int/2addr p1, v2

    aget-object v1, v0, p1

    iget-object v1, v1, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    if-eqz v1, :cond_0

    aget-object v1, v0, p1

    iget-object v1, v1, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    iget-object v1, v1, Lb/f/a/h/c;->d:Lb/f/a/h/c;

    aget-object p1, v0, p1

    if-ne v1, p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    return v2
.end method

.method public q()Z
    .locals 2

    iget-object v0, p0, Lb/f/a/h/d;->s:Lb/f/a/h/c;

    .line 1
    iget-object v0, v0, Lb/f/a/h/c;->a:Lb/f/a/h/j;

    .line 2
    iget v0, v0, Lb/f/a/h/l;->b:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    .line 3
    iget-object v0, v0, Lb/f/a/h/c;->a:Lb/f/a/h/j;

    .line 4
    iget v0, v0, Lb/f/a/h/l;->b:I

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lb/f/a/h/d;->t:Lb/f/a/h/c;

    .line 5
    iget-object v0, v0, Lb/f/a/h/c;->a:Lb/f/a/h/j;

    .line 6
    iget v0, v0, Lb/f/a/h/l;->b:I

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    .line 7
    iget-object v0, v0, Lb/f/a/h/c;->a:Lb/f/a/h/j;

    .line 8
    iget v0, v0, Lb/f/a/h/l;->b:I

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public r()V
    .locals 7

    iget-object v0, p0, Lb/f/a/h/d;->s:Lb/f/a/h/c;

    invoke-virtual {v0}, Lb/f/a/h/c;->d()V

    iget-object v0, p0, Lb/f/a/h/d;->t:Lb/f/a/h/c;

    invoke-virtual {v0}, Lb/f/a/h/c;->d()V

    iget-object v0, p0, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    invoke-virtual {v0}, Lb/f/a/h/c;->d()V

    iget-object v0, p0, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    invoke-virtual {v0}, Lb/f/a/h/c;->d()V

    iget-object v0, p0, Lb/f/a/h/d;->w:Lb/f/a/h/c;

    invoke-virtual {v0}, Lb/f/a/h/c;->d()V

    iget-object v0, p0, Lb/f/a/h/d;->x:Lb/f/a/h/c;

    invoke-virtual {v0}, Lb/f/a/h/c;->d()V

    iget-object v0, p0, Lb/f/a/h/d;->y:Lb/f/a/h/c;

    invoke-virtual {v0}, Lb/f/a/h/c;->d()V

    iget-object v0, p0, Lb/f/a/h/d;->z:Lb/f/a/h/c;

    invoke-virtual {v0}, Lb/f/a/h/c;->d()V

    const/4 v0, 0x0

    iput-object v0, p0, Lb/f/a/h/d;->D:Lb/f/a/h/d;

    const/4 v1, 0x0

    iput v1, p0, Lb/f/a/h/d;->r:F

    const/4 v2, 0x0

    iput v2, p0, Lb/f/a/h/d;->E:I

    iput v2, p0, Lb/f/a/h/d;->F:I

    iput v1, p0, Lb/f/a/h/d;->G:F

    const/4 v3, -0x1

    iput v3, p0, Lb/f/a/h/d;->H:I

    iput v2, p0, Lb/f/a/h/d;->I:I

    iput v2, p0, Lb/f/a/h/d;->J:I

    iput v2, p0, Lb/f/a/h/d;->M:I

    iput v2, p0, Lb/f/a/h/d;->N:I

    iput v2, p0, Lb/f/a/h/d;->O:I

    iput v2, p0, Lb/f/a/h/d;->P:I

    iput v2, p0, Lb/f/a/h/d;->Q:I

    iput v2, p0, Lb/f/a/h/d;->R:I

    iput v2, p0, Lb/f/a/h/d;->S:I

    iput v2, p0, Lb/f/a/h/d;->T:I

    iput v2, p0, Lb/f/a/h/d;->U:I

    const/high16 v4, 0x3f000000    # 0.5f

    iput v4, p0, Lb/f/a/h/d;->V:F

    iput v4, p0, Lb/f/a/h/d;->W:F

    iget-object v4, p0, Lb/f/a/h/d;->C:[Lb/f/a/h/d$a;

    sget-object v5, Lb/f/a/h/d$a;->b:Lb/f/a/h/d$a;

    aput-object v5, v4, v2

    const/4 v6, 0x1

    aput-object v5, v4, v6

    iput-object v0, p0, Lb/f/a/h/d;->X:Ljava/lang/Object;

    iput v2, p0, Lb/f/a/h/d;->Y:I

    iput v2, p0, Lb/f/a/h/d;->d0:I

    iput v2, p0, Lb/f/a/h/d;->e0:I

    iget-object v4, p0, Lb/f/a/h/d;->f0:[F

    const/high16 v5, -0x40800000    # -1.0f

    aput v5, v4, v2

    aput v5, v4, v6

    iput v3, p0, Lb/f/a/h/d;->a:I

    iput v3, p0, Lb/f/a/h/d;->b:I

    iget-object v4, p0, Lb/f/a/h/d;->q:[I

    const v5, 0x7fffffff

    aput v5, v4, v2

    aput v5, v4, v6

    iput v2, p0, Lb/f/a/h/d;->e:I

    iput v2, p0, Lb/f/a/h/d;->f:I

    const/high16 v4, 0x3f800000    # 1.0f

    iput v4, p0, Lb/f/a/h/d;->j:F

    iput v4, p0, Lb/f/a/h/d;->m:F

    iput v5, p0, Lb/f/a/h/d;->i:I

    iput v5, p0, Lb/f/a/h/d;->l:I

    iput v2, p0, Lb/f/a/h/d;->h:I

    iput v2, p0, Lb/f/a/h/d;->k:I

    iput v3, p0, Lb/f/a/h/d;->n:I

    iput v4, p0, Lb/f/a/h/d;->o:F

    iget-object v3, p0, Lb/f/a/h/d;->c:Lb/f/a/h/k;

    if-eqz v3, :cond_0

    .line 1
    iput v2, v3, Lb/f/a/h/l;->b:I

    iget-object v4, v3, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {v4}, Ljava/util/HashSet;->clear()V

    .line 2
    iput v1, v3, Lb/f/a/h/k;->c:F

    .line 3
    :cond_0
    iget-object v3, p0, Lb/f/a/h/d;->d:Lb/f/a/h/k;

    if-eqz v3, :cond_1

    .line 4
    iput v2, v3, Lb/f/a/h/l;->b:I

    iget-object v4, v3, Lb/f/a/h/l;->a:Ljava/util/HashSet;

    invoke-virtual {v4}, Ljava/util/HashSet;->clear()V

    .line 5
    iput v1, v3, Lb/f/a/h/k;->c:F

    .line 6
    :cond_1
    iput-object v0, p0, Lb/f/a/h/d;->p:Lb/f/a/h/f;

    iput-boolean v2, p0, Lb/f/a/h/d;->a0:Z

    iput-boolean v2, p0, Lb/f/a/h/d;->b0:Z

    iput-boolean v2, p0, Lb/f/a/h/d;->c0:Z

    return-void
.end method

.method public s()V
    .locals 2

    const/4 v0, 0x0

    :goto_0
    const/4 v1, 0x6

    if-ge v0, v1, :cond_0

    iget-object v1, p0, Lb/f/a/h/d;->A:[Lb/f/a/h/c;

    aget-object v1, v1, v0

    .line 1
    iget-object v1, v1, Lb/f/a/h/c;->a:Lb/f/a/h/j;

    .line 2
    invoke-virtual {v1}, Lb/f/a/h/j;->i()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public t(Lb/f/a/c;)V
    .locals 0

    iget-object p1, p0, Lb/f/a/h/d;->s:Lb/f/a/h/c;

    invoke-virtual {p1}, Lb/f/a/h/c;->e()V

    iget-object p1, p0, Lb/f/a/h/d;->t:Lb/f/a/h/c;

    invoke-virtual {p1}, Lb/f/a/h/c;->e()V

    iget-object p1, p0, Lb/f/a/h/d;->u:Lb/f/a/h/c;

    invoke-virtual {p1}, Lb/f/a/h/c;->e()V

    iget-object p1, p0, Lb/f/a/h/d;->v:Lb/f/a/h/c;

    invoke-virtual {p1}, Lb/f/a/h/c;->e()V

    iget-object p1, p0, Lb/f/a/h/d;->w:Lb/f/a/h/c;

    invoke-virtual {p1}, Lb/f/a/h/c;->e()V

    iget-object p1, p0, Lb/f/a/h/d;->z:Lb/f/a/h/c;

    invoke-virtual {p1}, Lb/f/a/h/c;->e()V

    iget-object p1, p0, Lb/f/a/h/d;->x:Lb/f/a/h/c;

    invoke-virtual {p1}, Lb/f/a/h/c;->e()V

    iget-object p1, p0, Lb/f/a/h/d;->y:Lb/f/a/h/c;

    invoke-virtual {p1}, Lb/f/a/h/c;->e()V

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    const-string v0, ""

    invoke-static {v0}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, Lb/f/a/h/d;->Z:Ljava/lang/String;

    if-eqz v2, :cond_0

    const-string v0, "id: "

    invoke-static {v0}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v2, p0, Lb/f/a/h/d;->Z:Ljava/lang/String;

    const-string v3, " "

    invoke-static {v0, v2, v3}, Lc/a/a/a/a;->q(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_0
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "("

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p0, Lb/f/a/h/d;->I:I

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p0, Lb/f/a/h/d;->J:I

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ") - ("

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p0, Lb/f/a/h/d;->E:I

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " x "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Lb/f/a/h/d;->F:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ") wrap: ("

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Lb/f/a/h/d;->T:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p0, Lb/f/a/h/d;->U:I

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public u()V
    .locals 0

    return-void
.end method

.method public v(III)V
    .locals 1

    const/4 v0, 0x1

    if-nez p3, :cond_0

    .line 1
    iput p1, p0, Lb/f/a/h/d;->I:I

    sub-int/2addr p2, p1

    iput p2, p0, Lb/f/a/h/d;->E:I

    iget p1, p0, Lb/f/a/h/d;->R:I

    if-ge p2, p1, :cond_1

    iput p1, p0, Lb/f/a/h/d;->E:I

    goto :goto_0

    :cond_0
    if-ne p3, v0, :cond_1

    .line 2
    iput p1, p0, Lb/f/a/h/d;->J:I

    sub-int/2addr p2, p1

    iput p2, p0, Lb/f/a/h/d;->F:I

    iget p1, p0, Lb/f/a/h/d;->S:I

    if-ge p2, p1, :cond_1

    iput p1, p0, Lb/f/a/h/d;->F:I

    .line 3
    :cond_1
    :goto_0
    iput-boolean v0, p0, Lb/f/a/h/d;->b0:Z

    return-void
.end method

.method public w(I)V
    .locals 1

    iput p1, p0, Lb/f/a/h/d;->F:I

    iget v0, p0, Lb/f/a/h/d;->S:I

    if-ge p1, v0, :cond_0

    iput v0, p0, Lb/f/a/h/d;->F:I

    :cond_0
    return-void
.end method

.method public x(II)V
    .locals 0

    iput p1, p0, Lb/f/a/h/d;->I:I

    sub-int/2addr p2, p1

    iput p2, p0, Lb/f/a/h/d;->E:I

    iget p1, p0, Lb/f/a/h/d;->R:I

    if-ge p2, p1, :cond_0

    iput p1, p0, Lb/f/a/h/d;->E:I

    :cond_0
    return-void
.end method

.method public y(Lb/f/a/h/d$a;)V
    .locals 2

    iget-object v0, p0, Lb/f/a/h/d;->C:[Lb/f/a/h/d$a;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    sget-object v0, Lb/f/a/h/d$a;->c:Lb/f/a/h/d$a;

    if-ne p1, v0, :cond_0

    iget p1, p0, Lb/f/a/h/d;->T:I

    invoke-virtual {p0, p1}, Lb/f/a/h/d;->C(I)V

    :cond_0
    return-void
.end method

.method public z(II)V
    .locals 0

    iput p1, p0, Lb/f/a/h/d;->O:I

    iput p2, p0, Lb/f/a/h/d;->P:I

    return-void
.end method
