.class public Lcom/didjdk/adbhelper/MainActivity$a;
.super Landroid/content/BroadcastReceiver;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/didjdk/adbhelper/MainActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/didjdk/adbhelper/MainActivity;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/MainActivity;)V
    .locals 0

    iput-object p1, p0, Lcom/didjdk/adbhelper/MainActivity$a;->a:Lcom/didjdk/adbhelper/MainActivity;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public native onReceive(Landroid/content/Context;Landroid/content/Intent;)V
.end method
