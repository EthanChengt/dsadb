.class public final enum Lb/o/d$b;
.super Ljava/lang/Enum;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/o/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lb/o/d$b;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:Lb/o/d$b;

.field public static final enum c:Lb/o/d$b;

.field public static final enum d:Lb/o/d$b;

.field public static final enum e:Lb/o/d$b;

.field public static final enum f:Lb/o/d$b;

.field public static final synthetic g:[Lb/o/d$b;


# direct methods
.method public static constructor <clinit>()V
    .locals 11

    new-instance v0, Lb/o/d$b;

    const-string v1, "DESTROYED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lb/o/d$b;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lb/o/d$b;->b:Lb/o/d$b;

    new-instance v1, Lb/o/d$b;

    const-string v3, "INITIALIZED"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lb/o/d$b;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lb/o/d$b;->c:Lb/o/d$b;

    new-instance v3, Lb/o/d$b;

    const-string v5, "CREATED"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Lb/o/d$b;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lb/o/d$b;->d:Lb/o/d$b;

    new-instance v5, Lb/o/d$b;

    const-string v7, "STARTED"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8}, Lb/o/d$b;-><init>(Ljava/lang/String;I)V

    sput-object v5, Lb/o/d$b;->e:Lb/o/d$b;

    new-instance v7, Lb/o/d$b;

    const-string v9, "RESUMED"

    const/4 v10, 0x4

    invoke-direct {v7, v9, v10}, Lb/o/d$b;-><init>(Ljava/lang/String;I)V

    sput-object v7, Lb/o/d$b;->f:Lb/o/d$b;

    const/4 v9, 0x5

    new-array v9, v9, [Lb/o/d$b;

    aput-object v0, v9, v2

    aput-object v1, v9, v4

    aput-object v3, v9, v6

    aput-object v5, v9, v8

    aput-object v7, v9, v10

    sput-object v9, Lb/o/d$b;->g:[Lb/o/d$b;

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

.method public static valueOf(Ljava/lang/String;)Lb/o/d$b;
    .locals 1

    const-class v0, Lb/o/d$b;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lb/o/d$b;

    return-object p0
.end method

.method public static values()[Lb/o/d$b;
    .locals 1

    sget-object v0, Lb/o/d$b;->g:[Lb/o/d$b;

    invoke-virtual {v0}, [Lb/o/d$b;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lb/o/d$b;

    return-object v0
.end method
