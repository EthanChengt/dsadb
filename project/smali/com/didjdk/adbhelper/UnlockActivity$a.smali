.class public Lcom/didjdk/adbhelper/UnlockActivity$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljavax/net/ssl/X509TrustManager;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/didjdk/adbhelper/UnlockActivity;->z(Ljavax/net/ssl/HttpsURLConnection;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/UnlockActivity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public native checkClientTrusted([Ljava/security/cert/X509Certificate;Ljava/lang/String;)V
.end method

.method public native checkServerTrusted([Ljava/security/cert/X509Certificate;Ljava/lang/String;)V
.end method

.method public native getAcceptedIssuers()[Ljava/security/cert/X509Certificate;
.end method
