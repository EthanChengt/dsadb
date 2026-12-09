.class public Lb/f/a/c;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public a:Lb/f/a/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/f/a/f<",
            "Lb/f/a/b;",
            ">;"
        }
    .end annotation
.end field

.field public b:Lb/f/a/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/f/a/f<",
            "Lb/f/a/g;",
            ">;"
        }
    .end annotation
.end field

.field public c:[Lb/f/a/g;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lb/f/a/f;

    const/16 v1, 0x100

    invoke-direct {v0, v1}, Lb/f/a/f;-><init>(I)V

    iput-object v0, p0, Lb/f/a/c;->a:Lb/f/a/f;

    new-instance v0, Lb/f/a/f;

    invoke-direct {v0, v1}, Lb/f/a/f;-><init>(I)V

    iput-object v0, p0, Lb/f/a/c;->b:Lb/f/a/f;

    const/16 v0, 0x20

    new-array v0, v0, [Lb/f/a/g;

    iput-object v0, p0, Lb/f/a/c;->c:[Lb/f/a/g;

    return-void
.end method
