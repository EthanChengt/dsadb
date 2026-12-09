.class public Lb/m/b/r$d;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/m/b/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lb/m/b/r;


# direct methods
.method public constructor <init>(Lb/m/b/r;)V
    .locals 0

    iput-object p1, p0, Lb/m/b/r$d;->b:Lb/m/b/r;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lb/m/b/r$d;->b:Lb/m/b/r;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lb/m/b/r;->B(Z)Z

    return-void
.end method
