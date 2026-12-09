.class public final synthetic Lc/c/a/x3/i0/f;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/Comparator;


# static fields
.field public static final synthetic b:Lc/c/a/x3/i0/f;


# direct methods
.method public static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/c/a/x3/i0/f;

    invoke-direct {v0}, Lc/c/a/x3/i0/f;-><init>()V

    sput-object v0, Lc/c/a/x3/i0/f;->b:Lc/c/a/x3/i0/f;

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

    check-cast p1, Lc/c/a/x3/i0/u;

    check-cast p2, Lc/c/a/x3/i0/u;

    .line 1
    sget v0, Lc/c/a/x3/i0/q;->y0:I

    iget-boolean p1, p1, Lc/c/a/x3/i0/u;->f:Z

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iget-boolean p2, p2, Lc/c/a/x3/i0/u;->f:Z

    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/Boolean;->compareTo(Ljava/lang/Boolean;)I

    move-result p1

    return p1
.end method
