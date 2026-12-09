.class public Lcom/didjdk/adbhelper/ConnectActivity$d;
.super Landroid/content/BroadcastReceiver;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/didjdk/adbhelper/ConnectActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic a:Lcom/didjdk/adbhelper/ConnectActivity;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/ConnectActivity;)V
    .locals 0

    iput-object p1, p0, Lcom/didjdk/adbhelper/ConnectActivity$d;->a:Lcom/didjdk/adbhelper/ConnectActivity;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public native onReceive(Landroid/content/Context;Landroid/content/Intent;)V
.end method
