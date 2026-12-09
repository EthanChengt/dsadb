.class public final Lc/b/a/m/v/s$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/v/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/b/a/m/v/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/b/a/m/v/o<",
        "Ljava/lang/Integer;",
        "Landroid/content/res/AssetFileDescriptor;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/res/Resources;


# direct methods
.method public constructor <init>(Landroid/content/res/Resources;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/b/a/m/v/s$a;->a:Landroid/content/res/Resources;

    return-void
.end method


# virtual methods
.method public b(Lc/b/a/m/v/r;)Lc/b/a/m/v/n;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/m/v/r;",
            ")",
            "Lc/b/a/m/v/n<",
            "Ljava/lang/Integer;",
            "Landroid/content/res/AssetFileDescriptor;",
            ">;"
        }
    .end annotation

    new-instance v0, Lc/b/a/m/v/s;

    iget-object v1, p0, Lc/b/a/m/v/s$a;->a:Landroid/content/res/Resources;

    const-class v2, Landroid/net/Uri;

    const-class v3, Landroid/content/res/AssetFileDescriptor;

    invoke-virtual {p1, v2, v3}, Lc/b/a/m/v/r;->b(Ljava/lang/Class;Ljava/lang/Class;)Lc/b/a/m/v/n;

    move-result-object p1

    invoke-direct {v0, v1, p1}, Lc/b/a/m/v/s;-><init>(Landroid/content/res/Resources;Lc/b/a/m/v/n;)V

    return-object v0
.end method
