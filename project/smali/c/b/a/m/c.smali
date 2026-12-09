.class public final enum Lc/b/a/m/c;
.super Ljava/lang/Enum;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lc/b/a/m/c;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:Lc/b/a/m/c;

.field public static final enum c:Lc/b/a/m/c;

.field public static final enum d:Lc/b/a/m/c;

.field public static final synthetic e:[Lc/b/a/m/c;


# direct methods
.method public static constructor <clinit>()V
    .locals 7

    new-instance v0, Lc/b/a/m/c;

    const-string v1, "SOURCE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lc/b/a/m/c;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lc/b/a/m/c;->b:Lc/b/a/m/c;

    new-instance v1, Lc/b/a/m/c;

    const-string v3, "TRANSFORMED"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lc/b/a/m/c;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lc/b/a/m/c;->c:Lc/b/a/m/c;

    new-instance v3, Lc/b/a/m/c;

    const-string v5, "NONE"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Lc/b/a/m/c;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lc/b/a/m/c;->d:Lc/b/a/m/c;

    const/4 v5, 0x3

    new-array v5, v5, [Lc/b/a/m/c;

    aput-object v0, v5, v2

    aput-object v1, v5, v4

    aput-object v3, v5, v6

    sput-object v5, Lc/b/a/m/c;->e:[Lc/b/a/m/c;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lc/b/a/m/c;
    .locals 1

    const-class v0, Lc/b/a/m/c;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lc/b/a/m/c;

    return-object p0
.end method

.method public static values()[Lc/b/a/m/c;
    .locals 1

    sget-object v0, Lc/b/a/m/c;->e:[Lc/b/a/m/c;

    invoke-virtual {v0}, [Lc/b/a/m/c;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lc/b/a/m/c;

    return-object v0
.end method
