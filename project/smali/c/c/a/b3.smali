.class public Lc/c/a/b3;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/ConnectActivity;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/ConnectActivity;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/b3;->b:Lcom/didjdk/adbhelper/ConnectActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Lc/c/a/b3;->b:Lcom/didjdk/adbhelper/ConnectActivity;

    iget-object v0, v0, Lcom/didjdk/adbhelper/ConnectActivity;->I:Lc/c/a/r3;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lc/c/a/b3;->b:Lcom/didjdk/adbhelper/ConnectActivity;

    iget-object v2, v2, Lcom/didjdk/adbhelper/ConnectActivity;->w:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lc/c/a/b3;->b:Lcom/didjdk/adbhelper/ConnectActivity;

    .line 1
    iget-object v2, v2, Lcom/didjdk/adbhelper/ConnectActivity;->s:Ljava/lang/String;

    .line 2
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3
    sget-object v2, Lcom/didjdk/adbhelper/ConnectActivity;->W:Ljava/lang/String;

    .line 4
    invoke-static {v1, v2, v0}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Lc/c/a/r3;)V

    return-void
.end method
