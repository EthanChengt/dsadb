.class public Lc/b/a/m/v/y/c$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/v/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/b/a/m/v/y/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/b/a/m/v/o<",
        "Landroid/net/Uri;",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/b/a/m/v/y/c$a;->a:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public b(Lc/b/a/m/v/r;)Lc/b/a/m/v/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/m/v/r;",
            ")",
            "Lc/b/a/m/v/n<",
            "Landroid/net/Uri;",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    new-instance p1, Lc/b/a/m/v/y/c;

    iget-object v0, p0, Lc/b/a/m/v/y/c$a;->a:Landroid/content/Context;

    invoke-direct {p1, v0}, Lc/b/a/m/v/y/c;-><init>(Landroid/content/Context;)V

    return-object p1
.end method
