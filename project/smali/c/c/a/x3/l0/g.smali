.class public final synthetic Lc/c/a/x3/l0/g;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/Comparator;


# static fields
.field public static final synthetic b:Lc/c/a/x3/l0/g;


# direct methods
.method public static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/c/a/x3/l0/g;

    invoke-direct {v0}, Lc/c/a/x3/l0/g;-><init>()V

    sput-object v0, Lc/c/a/x3/l0/g;->b:Lc/c/a/x3/l0/g;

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

    iget p2, p2, Lc/c/a/x3/l0/k;->h:I

    iget p1, p1, Lc/c/a/x3/l0/k;->h:I

    sub-int/2addr p2, p1

    return p2
.end method
