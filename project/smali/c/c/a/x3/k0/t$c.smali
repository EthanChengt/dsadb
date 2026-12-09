.class public Lc/c/a/x3/k0/t$c;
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
.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Ljava/text/Collator;


# direct methods
.method public constructor <init>(Lc/c/a/x3/k0/t;IILjava/text/Collator;)V
    .locals 0

    iput p2, p0, Lc/c/a/x3/k0/t$c;->b:I

    iput p3, p0, Lc/c/a/x3/k0/t$c;->c:I

    iput-object p4, p0, Lc/c/a/x3/k0/t$c;->d:Ljava/text/Collator;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 4

    check-cast p1, Lc/c/a/x3/k0/v;

    check-cast p2, Lc/c/a/x3/k0/v;

    .line 1
    iget v0, p0, Lc/c/a/x3/k0/t$c;->b:I

    const/4 v1, 0x1

    if-eq v0, v1, :cond_3

    const/4 v1, 0x2

    if-eq v0, v1, :cond_2

    const/4 v1, 0x3

    if-eq v0, v1, :cond_1

    const/4 v1, 0x4

    if-eq v0, v1, :cond_0

    const/4 p1, 0x0

    goto :goto_2

    :cond_0
    iget p1, p1, Lc/c/a/x3/k0/v;->j:F

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    iget p2, p2, Lc/c/a/x3/k0/v;->j:F

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    iget v0, p0, Lc/c/a/x3/k0/t$c;->c:I

    invoke-virtual {p1, p2}, Ljava/lang/Float;->compareTo(Ljava/lang/Float;)I

    move-result p1

    goto :goto_1

    :cond_1
    iget v0, p0, Lc/c/a/x3/k0/t$c;->c:I

    iget-object v1, p0, Lc/c/a/x3/k0/t$c;->d:Ljava/text/Collator;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, p1, Lc/c/a/x3/k0/v;->g:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p1, Lc/c/a/x3/k0/v;->h:Ljava/lang/String;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/text/Collator;->getCollationKey(Ljava/lang/String;)Ljava/text/CollationKey;

    move-result-object p1

    iget-object v1, p0, Lc/c/a/x3/k0/t$c;->d:Ljava/text/Collator;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, p2, Lc/c/a/x3/k0/v;->g:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p2, Lc/c/a/x3/k0/v;->h:Ljava/lang/String;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    goto :goto_0

    :cond_2
    iget v0, p0, Lc/c/a/x3/k0/t$c;->c:I

    iget-object v1, p0, Lc/c/a/x3/k0/t$c;->d:Ljava/text/Collator;

    iget-object p1, p1, Lc/c/a/x3/k0/v;->n:Ljava/lang/String;

    invoke-virtual {v1, p1}, Ljava/text/Collator;->getCollationKey(Ljava/lang/String;)Ljava/text/CollationKey;

    move-result-object p1

    iget-object v1, p0, Lc/c/a/x3/k0/t$c;->d:Ljava/text/Collator;

    iget-object p2, p2, Lc/c/a/x3/k0/v;->n:Ljava/lang/String;

    goto :goto_0

    :cond_3
    iget v0, p0, Lc/c/a/x3/k0/t$c;->c:I

    iget-object v1, p0, Lc/c/a/x3/k0/t$c;->d:Ljava/text/Collator;

    iget-object p1, p1, Lc/c/a/x3/k0/v;->i:Ljava/lang/String;

    invoke-virtual {v1, p1}, Ljava/text/Collator;->getCollationKey(Ljava/lang/String;)Ljava/text/CollationKey;

    move-result-object p1

    iget-object v1, p0, Lc/c/a/x3/k0/t$c;->d:Ljava/text/Collator;

    iget-object p2, p2, Lc/c/a/x3/k0/v;->i:Ljava/lang/String;

    :goto_0
    invoke-virtual {v1, p2}, Ljava/text/Collator;->getCollationKey(Ljava/lang/String;)Ljava/text/CollationKey;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/text/CollationKey;->compareTo(Ljava/text/CollationKey;)I

    move-result p1

    :goto_1
    mul-int p1, p1, v0

    :goto_2
    return p1
.end method
