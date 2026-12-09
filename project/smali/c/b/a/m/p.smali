.class public final enum Lc/b/a/m/p;
.super Ljava/lang/Enum;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lc/b/a/m/p;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:Lc/b/a/m/p;

.field public static final enum c:Lc/b/a/m/p;

.field public static final synthetic d:[Lc/b/a/m/p;


# direct methods
.method public static constructor <clinit>()V
    .locals 5

    new-instance v0, Lc/b/a/m/p;

    const-string v1, "SRGB"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lc/b/a/m/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lc/b/a/m/p;->b:Lc/b/a/m/p;

    new-instance v1, Lc/b/a/m/p;

    const-string v3, "DISPLAY_P3"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lc/b/a/m/p;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lc/b/a/m/p;->c:Lc/b/a/m/p;

    const/4 v3, 0x2

    new-array v3, v3, [Lc/b/a/m/p;

    aput-object v0, v3, v2

    aput-object v1, v3, v4

    sput-object v3, Lc/b/a/m/p;->d:[Lc/b/a/m/p;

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

.method public static valueOf(Ljava/lang/String;)Lc/b/a/m/p;
    .locals 1

    const-class v0, Lc/b/a/m/p;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lc/b/a/m/p;

    return-object p0
.end method

.method public static values()[Lc/b/a/m/p;
    .locals 1

    sget-object v0, Lc/b/a/m/p;->d:[Lc/b/a/m/p;

    invoke-virtual {v0}, [Lc/b/a/m/p;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lc/b/a/m/p;

    return-object v0
.end method
