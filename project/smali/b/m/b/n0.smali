.class public Lb/m/b/n0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/o/g;


# instance fields
.field public b:Lb/o/h;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lb/m/b/n0;->b:Lb/o/h;

    return-void
.end method


# virtual methods
.method public a()Lb/o/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lb/m/b/n0;->b:Lb/o/h;

    if-nez v0, :cond_0

    new-instance v0, Lb/o/h;

    invoke-direct {v0, p0}, Lb/o/h;-><init>(Lb/o/g;)V

    iput-object v0, p0, Lb/m/b/n0;->b:Lb/o/h;

    .line 2
    :cond_0
    iget-object v0, p0, Lb/m/b/n0;->b:Lb/o/h;

    return-object v0
.end method
