.class public Lb/m/b/m;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lb/m/b/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/m/b/o<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lb/m/b/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb/m/b/o<",
            "*>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/m/b/m;->a:Lb/m/b/o;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    iget-object v0, p0, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object v0, v0, Lb/m/b/o;->e:Lb/m/b/r;

    invoke-virtual {v0}, Lb/m/b/r;->U()V

    return-void
.end method
