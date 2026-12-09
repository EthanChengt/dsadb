.class public Lc/c/a/x3/m0/f0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lc/c/a/x3/m0/z$b;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lc/c/a/x3/m0/z;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    check-cast p1, Lc/c/a/x3/m0/z$b;

    check-cast p2, Lc/c/a/x3/m0/z$b;

    .line 1
    iget-object p1, p1, Lc/c/a/x3/m0/z$b;->b:Ljava/lang/String;

    iget-object p2, p2, Lc/c/a/x3/m0/z$b;->b:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    move-result p1

    return p1
.end method
