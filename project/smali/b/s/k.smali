.class public Lb/s/k;
.super Lb/t/b/u;
.source ""


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field public final f:Landroidx/recyclerview/widget/RecyclerView;

.field public final g:Lb/h/j/a;

.field public final h:Lb/h/j/a;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    invoke-direct {p0, p1}, Lb/t/b/u;-><init>(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 1
    iget-object v0, p0, Lb/t/b/u;->e:Lb/t/b/u$a;

    .line 2
    iput-object v0, p0, Lb/s/k;->g:Lb/h/j/a;

    new-instance v0, Lb/s/k$a;

    invoke-direct {v0, p0}, Lb/s/k$a;-><init>(Lb/s/k;)V

    iput-object v0, p0, Lb/s/k;->h:Lb/h/j/a;

    iput-object p1, p0, Lb/s/k;->f:Landroidx/recyclerview/widget/RecyclerView;

    return-void
.end method


# virtual methods
.method public j()Lb/h/j/a;
    .locals 1

    iget-object v0, p0, Lb/s/k;->h:Lb/h/j/a;

    return-object v0
.end method
