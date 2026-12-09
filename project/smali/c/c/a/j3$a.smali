.class public Lc/c/a/j3$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/c/a/j3;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lc/c/a/j3;


# direct methods
.method public constructor <init>(Lc/c/a/j3;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/j3$a;->b:Lc/c/a/j3;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Lc/c/a/j3$a;->b:Lc/c/a/j3;

    iget-object v0, v0, Lc/c/a/j3;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    iget-object v0, v0, Lcom/didjdk/adbhelper/FastbootActivity;->R:Lc/c/a/r3;

    const-string v1, "fastboot getvar serialno 2>&1;echo "

    invoke-static {v1}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, Lc/c/a/j3$a;->b:Lc/c/a/j3;

    iget-object v2, v2, Lc/c/a/j3;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    .line 1
    iget-object v2, v2, Lcom/didjdk/adbhelper/FastbootActivity;->r:Ljava/lang/String;

    .line 2
    invoke-static {v1, v2, v0}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Lc/c/a/r3;)V

    return-void
.end method
