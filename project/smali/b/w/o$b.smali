.class public Lb/w/o$b;
.super Lb/w/l;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/w/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public a:Lb/w/o;


# direct methods
.method public constructor <init>(Lb/w/o;)V
    .locals 0

    invoke-direct {p0}, Lb/w/l;-><init>()V

    iput-object p1, p0, Lb/w/o$b;->a:Lb/w/o;

    return-void
.end method


# virtual methods
.method public c(Lb/w/i;)V
    .locals 1

    iget-object p1, p0, Lb/w/o$b;->a:Lb/w/o;

    iget-boolean v0, p1, Lb/w/o;->B:Z

    if-nez v0, :cond_0

    invoke-virtual {p1}, Lb/w/i;->F()V

    iget-object p1, p0, Lb/w/o$b;->a:Lb/w/o;

    const/4 v0, 0x1

    iput-boolean v0, p1, Lb/w/o;->B:Z

    :cond_0
    return-void
.end method

.method public e(Lb/w/i;)V
    .locals 2

    iget-object v0, p0, Lb/w/o$b;->a:Lb/w/o;

    iget v1, v0, Lb/w/o;->A:I

    add-int/lit8 v1, v1, -0x1

    iput v1, v0, Lb/w/o;->A:I

    if-nez v1, :cond_0

    const/4 v1, 0x0

    iput-boolean v1, v0, Lb/w/o;->B:Z

    invoke-virtual {v0}, Lb/w/i;->m()V

    :cond_0
    invoke-virtual {p1, p0}, Lb/w/i;->v(Lb/w/i$d;)Lb/w/i;

    return-void
.end method
