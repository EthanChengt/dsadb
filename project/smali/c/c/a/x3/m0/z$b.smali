.class public Lc/c/a/x3/m0/z$b;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/c/a/x3/m0/z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public a:I

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/m0/z$b;->c:Ljava/lang/String;

    iput-object p2, p0, Lc/c/a/x3/m0/z$b;->b:Ljava/lang/String;

    iput p3, p0, Lc/c/a/x3/m0/z$b;->a:I

    iput-object p4, p0, Lc/c/a/x3/m0/z$b;->d:Ljava/lang/String;

    return-void
.end method
