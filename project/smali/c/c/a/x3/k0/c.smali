.class public final synthetic Lc/c/a/x3/k0/c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lc/c/a/x3/k0/t;

.field public final synthetic d:Lc/c/a/a4/e;

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(ILc/c/a/x3/k0/t;Lc/c/a/a4/e;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lc/c/a/x3/k0/c;->b:I

    iput-object p2, p0, Lc/c/a/x3/k0/c;->c:Lc/c/a/x3/k0/t;

    iput-object p3, p0, Lc/c/a/x3/k0/c;->d:Lc/c/a/a4/e;

    iput-object p4, p0, Lc/c/a/x3/k0/c;->e:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 8

    iget p1, p0, Lc/c/a/x3/k0/c;->b:I

    iget-object v0, p0, Lc/c/a/x3/k0/c;->c:Lc/c/a/x3/k0/t;

    iget-object v1, p0, Lc/c/a/x3/k0/c;->d:Lc/c/a/a4/e;

    iget-object v2, p0, Lc/c/a/x3/k0/c;->e:Ljava/lang/String;

    const-string v3, ";echo $?"

    const-string v4, "/"

    if-nez p1, :cond_0

    .line 1
    iget-object v5, v0, Lc/c/a/x3/k0/t;->m0:Lc/c/a/r3;

    const-string v6, "mkdir "

    invoke-static {v6}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    iget-object v7, v0, Lc/c/a/x3/k0/t;->d0:Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Lc/c/a/a4/e;->a()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lc/c/a/x3/k0/v;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v7, v0, Lc/c/a/x3/k0/t;->h0:Ljava/lang/String;

    invoke-static {v6, v7, v5}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Lc/c/a/r3;)V

    :cond_0
    const/4 v5, 0x1

    if-ne p1, v5, :cond_1

    iget-object v5, v0, Lc/c/a/x3/k0/t;->m0:Lc/c/a/r3;

    const-string v6, "touch "

    invoke-static {v6}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    iget-object v7, v0, Lc/c/a/x3/k0/t;->d0:Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Lc/c/a/a4/e;->a()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lc/c/a/x3/k0/v;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v7, v0, Lc/c/a/x3/k0/t;->h0:Ljava/lang/String;

    invoke-static {v6, v7, v5}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Lc/c/a/r3;)V

    :cond_1
    const/4 v5, 0x2

    if-ne p1, v5, :cond_2

    iget-object p1, v0, Lc/c/a/x3/k0/t;->m0:Lc/c/a/r3;

    const-string v5, "mv "

    invoke-static {v5}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    iget-object v6, v0, Lc/c/a/x3/k0/t;->d0:Ljava/lang/String;

    const-string v7, " "

    invoke-static {v5, v6, v4, v2, v7}, Lc/a/a/a/a;->h(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v2, v0, Lc/c/a/x3/k0/t;->d0:Ljava/lang/String;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Lc/c/a/a4/e;->a()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lc/c/a/x3/k0/v;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v0, Lc/c/a/x3/k0/t;->h0:Ljava/lang/String;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Lc/c/a/x3/k0/t;->O0(Z)V

    .line 2
    :cond_2
    iget-object p1, v1, Lc/c/a/a4/e;->b:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method
