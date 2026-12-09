.class public Lc/c/a/x3/k0/v;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public a:[Ljava/lang/String;

.field public b:I

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Ljava/lang/String;

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;

.field public i:Ljava/lang/String;

.field public j:F

.field public k:Ljava/lang/String;

.field public l:Ljava/lang/String;

.field public m:Ljava/lang/String;

.field public n:Ljava/lang/String;

.field public o:I

.field public p:Ljava/lang/String;

.field public q:Z

.field public r:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 11

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/c/a/x3/k0/v;->q:Z

    const/4 v1, 0x0

    iput-boolean v1, p0, Lc/c/a/x3/k0/v;->r:Z

    iput-object p2, p0, Lc/c/a/x3/k0/v;->m:Ljava/lang/String;

    const/4 p2, 0x6

    if-eqz p3, :cond_0

    const/4 v2, 0x6

    goto :goto_0

    :cond_0
    const/16 v2, 0x8

    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    const-string v3, "\\s+"

    invoke-virtual {p1, v3, v2}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lc/c/a/x3/k0/v;->a:[Ljava/lang/String;

    array-length v4, p1

    if-lt v4, v2, :cond_21

    sub-int/2addr v2, v0

    aget-object p1, p1, v2

    const-string v4, "."

    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_21

    iget-object p1, p0, Lc/c/a/x3/k0/v;->a:[Ljava/lang/String;

    aget-object p1, p1, v2

    const-string v2, ".."

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    goto/16 :goto_d

    :cond_1
    iput-boolean v0, p0, Lc/c/a/x3/k0/v;->q:Z

    iget-object p1, p0, Lc/c/a/x3/k0/v;->a:[Ljava/lang/String;

    aget-object p1, p1, v1

    .line 1
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    move-result p1

    const/16 v2, 0x2d

    const/4 v5, 0x4

    const/4 v6, 0x3

    const/4 v7, 0x5

    const/4 v8, 0x2

    if-eq p1, v2, :cond_4

    const/16 v2, 0x6c

    if-eq p1, v2, :cond_3

    const/16 v2, 0x70

    if-eq p1, v2, :cond_2

    packed-switch p1, :pswitch_data_0

    iput-boolean v1, p0, Lc/c/a/x3/k0/v;->q:Z

    goto :goto_2

    :pswitch_0
    iput v1, p0, Lc/c/a/x3/k0/v;->b:I

    goto :goto_2

    :pswitch_1
    const/4 p1, 0x4

    goto :goto_1

    :pswitch_2
    const/4 p1, 0x3

    goto :goto_1

    :cond_2
    const/4 p1, 0x5

    goto :goto_1

    :cond_3
    const/4 p1, 0x1

    goto :goto_1

    :cond_4
    const/4 p1, 0x2

    :goto_1
    iput p1, p0, Lc/c/a/x3/k0/v;->b:I

    :goto_2
    iget-object p1, p0, Lc/c/a/x3/k0/v;->a:[Ljava/lang/String;

    aget-object p1, p1, v1

    const-string v2, "?"

    invoke-virtual {p1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_5

    iput-boolean v1, p0, Lc/c/a/x3/k0/v;->q:Z

    .line 2
    :cond_5
    iget-object p1, p0, Lc/c/a/x3/k0/v;->a:[Ljava/lang/String;

    aget-object p1, p1, v1

    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lc/c/a/x3/k0/v;->c:Ljava/lang/String;

    const-string p1, ","

    const-string v2, ""

    const-string v9, " ->"

    if-eqz p3, :cond_a

    iget-object p2, p0, Lc/c/a/x3/k0/v;->a:[Ljava/lang/String;

    aget-object p3, p2, v0

    iput-object p3, p0, Lc/c/a/x3/k0/v;->d:Ljava/lang/String;

    aget-object p3, p2, v8

    iput-object p3, p0, Lc/c/a/x3/k0/v;->e:Ljava/lang/String;

    iget p3, p0, Lc/c/a/x3/k0/v;->b:I

    if-ne p3, v8, :cond_6

    aget-object p1, p2, v6

    iput-object p1, p0, Lc/c/a/x3/k0/v;->f:Ljava/lang/String;

    aget-object p1, p2, v5

    iput-object p1, p0, Lc/c/a/x3/k0/v;->g:Ljava/lang/String;

    aget-object p1, p2, v7

    invoke-virtual {p1, v3, v8}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object p1

    aget-object p1, p1, v1

    iput-object p1, p0, Lc/c/a/x3/k0/v;->h:Ljava/lang/String;

    iget-object p1, p0, Lc/c/a/x3/k0/v;->a:[Ljava/lang/String;

    aget-object p1, p1, v7

    invoke-virtual {p1, v3, v8}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object p1

    aget-object p1, p1, v0

    goto/16 :goto_4

    :cond_6
    if-eqz p3, :cond_8

    if-ne p3, v0, :cond_7

    goto :goto_3

    :cond_7
    aget-object p2, p2, v6

    invoke-virtual {p2, p1, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lc/c/a/x3/k0/v;->f:Ljava/lang/String;

    iget-object p1, p0, Lc/c/a/x3/k0/v;->a:[Ljava/lang/String;

    aget-object p1, p1, v7

    invoke-virtual {p1, v3, v6}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object p1

    aget-object p1, p1, v1

    iput-object p1, p0, Lc/c/a/x3/k0/v;->g:Ljava/lang/String;

    iget-object p1, p0, Lc/c/a/x3/k0/v;->a:[Ljava/lang/String;

    aget-object p1, p1, v7

    invoke-virtual {p1, v3, v6}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object p1

    aget-object p1, p1, v0

    iput-object p1, p0, Lc/c/a/x3/k0/v;->h:Ljava/lang/String;

    iget-object p1, p0, Lc/c/a/x3/k0/v;->a:[Ljava/lang/String;

    aget-object p1, p1, v7

    invoke-virtual {p1, v3, v6}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object p1

    aget-object p1, p1, v8

    goto/16 :goto_4

    :cond_8
    :goto_3
    const-string p1, "0"

    iput-object p1, p0, Lc/c/a/x3/k0/v;->f:Ljava/lang/String;

    aget-object p1, p2, v6

    iput-object p1, p0, Lc/c/a/x3/k0/v;->g:Ljava/lang/String;

    aget-object p1, p2, v5

    iput-object p1, p0, Lc/c/a/x3/k0/v;->h:Ljava/lang/String;

    if-ne p3, v0, :cond_9

    aget-object p1, p2, v7

    invoke-virtual {p1, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    aget-object p1, p1, v1

    iput-object p1, p0, Lc/c/a/x3/k0/v;->i:Ljava/lang/String;

    iget-object p1, p0, Lc/c/a/x3/k0/v;->a:[Ljava/lang/String;

    aget-object p1, p1, v7

    invoke-virtual {p1, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    aget-object p1, p1, v0

    :cond_9
    iget p1, p0, Lc/c/a/x3/k0/v;->b:I

    if-nez p1, :cond_e

    iget-object p1, p0, Lc/c/a/x3/k0/v;->a:[Ljava/lang/String;

    aget-object p1, p1, v7

    goto :goto_4

    :cond_a
    iget-object p3, p0, Lc/c/a/x3/k0/v;->a:[Ljava/lang/String;

    aget-object v10, p3, v0

    aget-object v10, p3, v8

    iput-object v10, p0, Lc/c/a/x3/k0/v;->d:Ljava/lang/String;

    aget-object v6, p3, v6

    iput-object v6, p0, Lc/c/a/x3/k0/v;->e:Ljava/lang/String;

    iget v6, p0, Lc/c/a/x3/k0/v;->b:I

    const/4 v10, 0x7

    if-gt v6, v8, :cond_d

    aget-object p1, p3, v5

    iput-object p1, p0, Lc/c/a/x3/k0/v;->f:Ljava/lang/String;

    aget-object p1, p3, v7

    iput-object p1, p0, Lc/c/a/x3/k0/v;->g:Ljava/lang/String;

    aget-object p1, p3, p2

    iput-object p1, p0, Lc/c/a/x3/k0/v;->h:Ljava/lang/String;

    if-eqz v6, :cond_b

    if-ne v6, v8, :cond_c

    :cond_b
    aget-object p1, p3, v10

    iput-object p1, p0, Lc/c/a/x3/k0/v;->i:Ljava/lang/String;

    :cond_c
    if-ne v6, v0, :cond_e

    aget-object p1, p3, v10

    invoke-virtual {p1, v9, v8}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object p1

    aget-object p1, p1, v1

    iput-object p1, p0, Lc/c/a/x3/k0/v;->i:Ljava/lang/String;

    iget-object p1, p0, Lc/c/a/x3/k0/v;->a:[Ljava/lang/String;

    aget-object p1, p1, v10

    invoke-virtual {p1, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    aget-object p1, p1, v0

    goto :goto_5

    :cond_d
    aget-object p3, p3, v5

    invoke-virtual {p3, p1, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lc/c/a/x3/k0/v;->f:Ljava/lang/String;

    iget-object p1, p0, Lc/c/a/x3/k0/v;->a:[Ljava/lang/String;

    aget-object p2, p1, p2

    iput-object p2, p0, Lc/c/a/x3/k0/v;->g:Ljava/lang/String;

    aget-object p1, p1, v10

    invoke-virtual {p1, v3, v8}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object p1

    aget-object p1, p1, v1

    iput-object p1, p0, Lc/c/a/x3/k0/v;->h:Ljava/lang/String;

    iget-object p1, p0, Lc/c/a/x3/k0/v;->a:[Ljava/lang/String;

    aget-object p1, p1, v10

    invoke-virtual {p1, v3, v8}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object p1

    aget-object p1, p1, v0

    :goto_4
    iput-object p1, p0, Lc/c/a/x3/k0/v;->i:Ljava/lang/String;

    .line 3
    :cond_e
    :goto_5
    iget p1, p0, Lc/c/a/x3/k0/v;->b:I

    if-nez p1, :cond_f

    const/high16 p1, 0x45800000    # 4096.0f

    iput p1, p0, Lc/c/a/x3/k0/v;->j:F

    :cond_f
    :try_start_0
    iget-object p1, p0, Lc/c/a/x3/k0/v;->f:Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result p1

    iput p1, p0, Lc/c/a/x3/k0/v;->j:F
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_6

    :catch_0
    const/4 p1, 0x0

    iput p1, p0, Lc/c/a/x3/k0/v;->j:F

    .line 4
    :goto_6
    iget p1, p0, Lc/c/a/x3/k0/v;->b:I

    if-nez p1, :cond_10

    const-string p1, "\u6587\u4ef6\u5939"

    goto/16 :goto_8

    :cond_10
    iget p1, p0, Lc/c/a/x3/k0/v;->j:F

    const/high16 p2, 0x4e800000

    const-string p3, "%.2f"

    cmpl-float v3, p1, p2

    if-ltz v3, :cond_11

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    new-array v3, v0, [Ljava/lang/Object;

    iget v5, p0, Lc/c/a/x3/k0/v;->j:F

    div-float/2addr v5, p2

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    aput-object p2, v3, v1

    invoke-static {p3, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " GB"

    goto :goto_7

    :cond_11
    const/high16 p2, 0x49800000    # 1048576.0f

    cmpl-float v3, p1, p2

    if-ltz v3, :cond_12

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    new-array v3, v0, [Ljava/lang/Object;

    iget v5, p0, Lc/c/a/x3/k0/v;->j:F

    div-float/2addr v5, p2

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    aput-object p2, v3, v1

    invoke-static {p3, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " MB"

    goto :goto_7

    :cond_12
    const/high16 p2, 0x44800000    # 1024.0f

    cmpl-float p1, p1, p2

    if-ltz p1, :cond_13

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    new-array v3, v0, [Ljava/lang/Object;

    iget v5, p0, Lc/c/a/x3/k0/v;->j:F

    div-float/2addr v5, p2

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    aput-object p2, v3, v1

    invoke-static {p3, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " KB"

    goto :goto_7

    :cond_13
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    new-array p2, v0, [Ljava/lang/Object;

    iget p3, p0, Lc/c/a/x3/k0/v;->j:F

    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p3

    aput-object p3, p2, v1

    const-string p3, "%.0f"

    invoke-static {p3, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " B"

    :goto_7
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :goto_8
    iput-object p1, p0, Lc/c/a/x3/k0/v;->k:Ljava/lang/String;

    .line 5
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p2, p0, Lc/c/a/x3/k0/v;->m:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "/"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p0, Lc/c/a/x3/k0/v;->i:Ljava/lang/String;

    invoke-static {p2}, Lc/c/a/x3/k0/v;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lc/c/a/x3/k0/v;->l:Ljava/lang/String;

    .line 6
    iget p1, p0, Lc/c/a/x3/k0/v;->b:I

    if-nez p1, :cond_14

    iput-object v2, p0, Lc/c/a/x3/k0/v;->n:Ljava/lang/String;

    :cond_14
    iget-object p1, p0, Lc/c/a/x3/k0/v;->i:Ljava/lang/String;

    invoke-virtual {p1, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_15

    iget-object p1, p0, Lc/c/a/x3/k0/v;->i:Ljava/lang/String;

    invoke-virtual {p1, v4}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result p2

    invoke-virtual {p1, p2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lc/c/a/x3/k0/v;->n:Ljava/lang/String;

    goto :goto_9

    :cond_15
    iput-object v4, p0, Lc/c/a/x3/k0/v;->n:Ljava/lang/String;

    .line 7
    :goto_9
    iget p1, p0, Lc/c/a/x3/k0/v;->b:I

    if-nez p1, :cond_16

    const p1, 0x7f080088

    goto :goto_a

    :cond_16
    if-ne p1, v0, :cond_17

    const p1, 0x7f08008a

    :goto_a
    iput p1, p0, Lc/c/a/x3/k0/v;->o:I

    goto/16 :goto_e

    :cond_17
    iget-object p1, p0, Lc/c/a/x3/k0/v;->n:Ljava/lang/String;

    const-string p2, ".apk"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_18

    const p1, 0x7f080086

    iput p1, p0, Lc/c/a/x3/k0/v;->o:I

    const-string p1, "application/vnd.android.package-archive"

    goto/16 :goto_c

    :cond_18
    iget-object p1, p0, Lc/c/a/x3/k0/v;->n:Ljava/lang/String;

    const-string p2, ".zip"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_19

    const p1, 0x7f080092

    iput p1, p0, Lc/c/a/x3/k0/v;->o:I

    const-string p1, "application/zip"

    goto/16 :goto_c

    :cond_19
    iget-object p1, p0, Lc/c/a/x3/k0/v;->n:Ljava/lang/String;

    const-string p2, ".txt"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1a

    const p1, 0x7f08008f

    iput p1, p0, Lc/c/a/x3/k0/v;->o:I

    const-string p1, "text/plain"

    goto :goto_c

    :cond_1a
    iget-object p1, p0, Lc/c/a/x3/k0/v;->n:Ljava/lang/String;

    const-string p2, ".pdf"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1b

    const p1, 0x7f08008c

    iput p1, p0, Lc/c/a/x3/k0/v;->o:I

    const-string p1, "application/pdf"

    goto :goto_c

    :cond_1b
    iget-object p1, p0, Lc/c/a/x3/k0/v;->n:Ljava/lang/String;

    const-string p2, ".jpg"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    const p2, 0x7f080089

    if-eqz p1, :cond_1c

    iput p2, p0, Lc/c/a/x3/k0/v;->o:I

    const-string p1, "image/jpeg"

    goto :goto_c

    :cond_1c
    iget-object p1, p0, Lc/c/a/x3/k0/v;->n:Ljava/lang/String;

    const-string p3, ".png"

    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1d

    iput p2, p0, Lc/c/a/x3/k0/v;->o:I

    const-string p1, "image/png"

    goto :goto_c

    :cond_1d
    iget-object p1, p0, Lc/c/a/x3/k0/v;->n:Ljava/lang/String;

    const-string p2, ".mp3"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_20

    iget-object p1, p0, Lc/c/a/x3/k0/v;->n:Ljava/lang/String;

    const-string p2, ".m4a"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1e

    goto :goto_b

    :cond_1e
    iget-object p1, p0, Lc/c/a/x3/k0/v;->n:Ljava/lang/String;

    const-string p2, ".mp4"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1f

    const p1, 0x7f0800f6

    iput p1, p0, Lc/c/a/x3/k0/v;->o:I

    const-string p1, "video/*"

    goto :goto_c

    :cond_1f
    const p1, 0x7f080090

    iput p1, p0, Lc/c/a/x3/k0/v;->o:I

    const-string p1, "*/*"

    goto :goto_c

    :cond_20
    :goto_b
    const p1, 0x7f08008b

    iput p1, p0, Lc/c/a/x3/k0/v;->o:I

    const-string p1, "audio/*"

    :goto_c
    iput-object p1, p0, Lc/c/a/x3/k0/v;->p:Ljava/lang/String;

    goto :goto_e

    .line 8
    :cond_21
    :goto_d
    iput-boolean v1, p0, Lc/c/a/x3/k0/v;->q:Z

    :goto_e
    return-void

    :pswitch_data_0
    .packed-switch 0x62
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static a(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    const-string v0, "([\\s()/&\'])"

    const-string v1, "\\\\$1"

    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
