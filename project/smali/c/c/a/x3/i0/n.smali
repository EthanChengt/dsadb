.class public final synthetic Lc/c/a/x3/i0/n;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public final synthetic b:Ljava/text/Collator;


# direct methods
.method public synthetic constructor <init>(Ljava/text/Collator;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/i0/n;->b:Ljava/text/Collator;

    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 2

    iget-object v0, p0, Lc/c/a/x3/i0/n;->b:Ljava/text/Collator;

    check-cast p1, Lc/c/a/x3/i0/u;

    check-cast p2, Lc/c/a/x3/i0/u;

    .line 1
    sget v1, Lc/c/a/x3/i0/q;->y0:I

    iget-object p1, p1, Lc/c/a/x3/i0/u;->d:Ljava/lang/String;

    invoke-virtual {v0, p1}, Ljava/text/Collator;->getCollationKey(Ljava/lang/String;)Ljava/text/CollationKey;

    move-result-object p1

    iget-object p2, p2, Lc/c/a/x3/i0/u;->d:Ljava/lang/String;

    invoke-virtual {v0, p2}, Ljava/text/Collator;->getCollationKey(Ljava/lang/String;)Ljava/text/CollationKey;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/text/CollationKey;->compareTo(Ljava/text/CollationKey;)I

    move-result p1

    return p1
.end method
