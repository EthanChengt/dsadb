.class public Lc/c/a/c3$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/c/a/c3;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lc/c/a/c3;


# direct methods
.method public constructor <init>(Lc/c/a/c3;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/c3$a;->b:Lc/c/a/c3;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lc/c/a/c3$a;->b:Lc/c/a/c3;

    iget-object v0, v0, Lc/c/a/c3;->b:Lcom/didjdk/adbhelper/ConnectActivity;

    const-string v1, "\u8fde\u63a5\u8ba4\u8bc1\u5931\u8d25"

    invoke-static {v0, v1}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    return-void
.end method
