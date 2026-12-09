.class public Lc/c/a/z3/a;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Ljavax/crypto/Cipher;

.field public b:I


# direct methods
.method public constructor <init>(I)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x11

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    new-instance v1, Ljava/lang/String;

    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v1, v0, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    invoke-static {v1}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/z3/a;->a:Ljavax/crypto/Cipher;

    iput p1, p0, Lc/c/a/z3/a;->b:I

    return-void

    :array_0
    .array-data 1
        0x41t
        0x45t
        0x53t
        0x2ft
        0x43t
        0x46t
        0x42t
        0x2ft
        0x4et
        0x6ft
        0x50t
        0x61t
        0x64t
        0x64t
        0x69t
        0x6et
        0x67t
    .end array-data
.end method


# virtual methods
.method public native a(Ljava/lang/String;)Ljava/lang/String;
.end method

.method public native b(Landroid/content/Context;)V
.end method
