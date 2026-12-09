.class public Lc/c/a/x3/k0/t$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/c/a/x3/k0/t;->Q0(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lc/c/a/x3/k0/v;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:Ljava/text/Collator;


# direct methods
.method public constructor <init>(Lc/c/a/x3/k0/t;Ljava/text/Collator;)V
    .locals 0

    iput-object p2, p0, Lc/c/a/x3/k0/t$b;->b:Ljava/text/Collator;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 1

    check-cast p1, Lc/c/a/x3/k0/v;

    check-cast p2, Lc/c/a/x3/k0/v;

    .line 1
    iget-object v0, p0, Lc/c/a/x3/k0/t$b;->b:Ljava/text/Collator;

    iget-object p1, p1, Lc/c/a/x3/k0/v;->i:Ljava/lang/String;

    invoke-virtual {v0, p1}, Ljava/text/Collator;->getCollationKey(Ljava/lang/String;)Ljava/text/CollationKey;

    move-result-object p1

    iget-object v0, p0, Lc/c/a/x3/k0/t$b;->b:Ljava/text/Collator;

    iget-object p2, p2, Lc/c/a/x3/k0/v;->i:Ljava/lang/String;

    invoke-virtual {v0, p2}, Ljava/text/Collator;->getCollationKey(Ljava/lang/String;)Ljava/text/CollationKey;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/text/CollationKey;->compareTo(Ljava/text/CollationKey;)I

    move-result p1

    return p1
.end method
