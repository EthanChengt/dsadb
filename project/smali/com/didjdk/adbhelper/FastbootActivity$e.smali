.class public Lcom/didjdk/adbhelper/FastbootActivity$e;
.super Landroid/os/Handler;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/didjdk/adbhelper/FastbootActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public final synthetic a:Lcom/didjdk/adbhelper/FastbootActivity;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/FastbootActivity;)V
    .locals 0

    iput-object p1, p0, Lcom/didjdk/adbhelper/FastbootActivity$e;->a:Lcom/didjdk/adbhelper/FastbootActivity;

    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    return-void
.end method


# virtual methods
.method public native handleMessage(Landroid/os/Message;)V
.end method
