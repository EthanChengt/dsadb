.class public Lc/b/a/m/v/f$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/v/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/b/a/m/v/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Data:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/b/a/m/v/o<",
        "Ljava/io/File;",
        "TData;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/b/a/m/v/f$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/m/v/f$d<",
            "TData;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/b/a/m/v/f$d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/m/v/f$d<",
            "TData;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/b/a/m/v/f$a;->a:Lc/b/a/m/v/f$d;

    return-void
.end method


# virtual methods
.method public final b(Lc/b/a/m/v/r;)Lc/b/a/m/v/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/m/v/r;",
            ")",
            "Lc/b/a/m/v/n<",
            "Ljava/io/File;",
            "TData;>;"
        }
    .end annotation

    new-instance p1, Lc/b/a/m/v/f;

    iget-object v0, p0, Lc/b/a/m/v/f$a;->a:Lc/b/a/m/v/f$d;

    invoke-direct {p1, v0}, Lc/b/a/m/v/f;-><init>(Lc/b/a/m/v/f$d;)V

    return-object p1
.end method
