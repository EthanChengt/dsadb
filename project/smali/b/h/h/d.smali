.class public final Lb/h/h/d;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/h/h/d$a;,
        Lb/h/h/d$b;,
        Lb/h/h/d$d;,
        Lb/h/h/d$c;
    }
.end annotation


# static fields
.field public static final a:Lb/h/h/c;

.field public static final b:Lb/h/h/c;

.field public static final c:Lb/h/h/c;

.field public static final d:Lb/h/h/c;


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    new-instance v0, Lb/h/h/d$d;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lb/h/h/d$d;-><init>(Lb/h/h/d$b;Z)V

    sput-object v0, Lb/h/h/d;->a:Lb/h/h/c;

    new-instance v0, Lb/h/h/d$d;

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3}, Lb/h/h/d$d;-><init>(Lb/h/h/d$b;Z)V

    sput-object v0, Lb/h/h/d;->b:Lb/h/h/c;

    new-instance v0, Lb/h/h/d$d;

    sget-object v1, Lb/h/h/d$a;->a:Lb/h/h/d$a;

    invoke-direct {v0, v1, v2}, Lb/h/h/d$d;-><init>(Lb/h/h/d$b;Z)V

    sput-object v0, Lb/h/h/d;->c:Lb/h/h/c;

    new-instance v0, Lb/h/h/d$d;

    invoke-direct {v0, v1, v3}, Lb/h/h/d$d;-><init>(Lb/h/h/d$b;Z)V

    sput-object v0, Lb/h/h/d;->d:Lb/h/h/c;

    return-void
.end method
