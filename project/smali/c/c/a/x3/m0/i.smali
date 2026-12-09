.class public final synthetic Lc/c/a/x3/m0/i;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/c/a/a4/c$a;


# instance fields
.field public final synthetic a:Lc/c/a/x3/m0/z;

.field public final synthetic b:Lc/c/a/a4/g;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/m0/z;Lc/c/a/a4/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/m0/i;->a:Lc/c/a/x3/m0/z;

    iput-object p2, p0, Lc/c/a/x3/m0/i;->b:Lc/c/a/a4/g;

    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 6

    iget-object v0, p0, Lc/c/a/x3/m0/i;->a:Lc/c/a/x3/m0/z;

    iget-object v1, p0, Lc/c/a/x3/m0/i;->b:Lc/c/a/a4/g;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "shell CLASSPATH="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v3

    iget-object v3, v3, Lcom/didjdk/adbhelper/MainActivity;->t:Ljava/lang/String;

    const-string v4, "/scrcpy_server.apk app_process ./ com.genymobile.scrcpy.Server"

    invoke-static {v2, v3, v4}, Lc/a/a/a/a;->q(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iget-object v3, v0, Lc/c/a/x3/m0/z;->Z:Lc/c/a/r3;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, v0, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " spm "

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    mul-int/lit8 p1, p1, 0x2

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " 2>&1;echo "

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, v0, Lc/c/a/x3/m0/z;->l0:Ljava/lang/String;

    invoke-static {v4, p1, v3}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Lc/c/a/r3;)V

    .line 3
    iget-object p1, v1, Lc/c/a/a4/g;->b:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method
