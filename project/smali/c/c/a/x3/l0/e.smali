.class public final synthetic Lc/c/a/x3/l0/e;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/Comparator;


# static fields
.field public static final synthetic b:Lc/c/a/x3/l0/e;


# direct methods
.method public static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/c/a/x3/l0/e;

    invoke-direct {v0}, Lc/c/a/x3/l0/e;-><init>()V

    sput-object v0, Lc/c/a/x3/l0/e;->b:Lc/c/a/x3/l0/e;

    return-void
.end method

.method public synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 1

    check-cast p1, Lc/c/a/x3/l0/k;

    check-cast p2, Lc/c/a/x3/l0/k;

    .line 1
    sget v0, Lc/c/a/x3/l0/l;->n0:I

    iget-object p1, p1, Lc/c/a/x3/l0/k;->c:Ljava/lang/String;

    iget-object p2, p2, Lc/c/a/x3/l0/k;->c:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/String;->compareToIgnoreCase(Ljava/lang/String;)I

    move-result p1

    return p1
.end method
