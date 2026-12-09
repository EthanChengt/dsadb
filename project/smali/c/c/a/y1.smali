.class public final synthetic Lc/c/a/y1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljavax/net/ssl/HostnameVerifier;


# static fields
.field public static final synthetic a:Lc/c/a/y1;


# direct methods
.method public static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/c/a/y1;

    invoke-direct {v0}, Lc/c/a/y1;-><init>()V

    sput-object v0, Lc/c/a/y1;->a:Lc/c/a/y1;

    return-void
.end method

.method public synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final verify(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z
    .locals 0

    sget p1, Lcom/didjdk/adbhelper/UnlockActivity;->y:I

    const/4 p1, 0x1

    return p1
.end method
