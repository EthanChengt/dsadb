.class public Lcom/didjdk/adbhelper/FastbootActivity$d;
.super Landroid/content/BroadcastReceiver;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/didjdk/adbhelper/FastbootActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic a:Lcom/didjdk/adbhelper/FastbootActivity;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/FastbootActivity;)V
    .locals 0

    iput-object p1, p0, Lcom/didjdk/adbhelper/FastbootActivity$d;->a:Lcom/didjdk/adbhelper/FastbootActivity;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public native onReceive(Landroid/content/Context;Landroid/content/Intent;)V
.end method
