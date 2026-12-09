.class public Lcom/didjdk/adbhelper/view/ControlView;
.super Landroid/widget/FrameLayout;
.source ""


# instance fields
.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:Lc/c/a/y3/j/a;

.field public i:Z

.field public j:Lcom/didjdk/adbhelper/RemoteActivity;

.field public k:I

.field public l:I

.field public m:I

.field public n:J


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/didjdk/adbhelper/view/ControlView;->i:Z

    return-void
.end method


# virtual methods
.method public final a(F)I
    .locals 1

    :try_start_0
    iget v0, p0, Lcom/didjdk/adbhelper/view/ControlView;->f:I

    int-to-float v0, v0

    sub-float/2addr p1, v0

    float-to-int p1, p1

    iget v0, p0, Lcom/didjdk/adbhelper/view/ControlView;->b:I

    mul-int p1, p1, v0

    iget v0, p0, Lcom/didjdk/adbhelper/view/ControlView;->d:I

    div-int/2addr p1, v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return p1

    :catch_0
    const/4 p1, 0x0

    return p1
.end method

.method public final b(F)I
    .locals 1

    :try_start_0
    iget v0, p0, Lcom/didjdk/adbhelper/view/ControlView;->g:I

    int-to-float v0, v0

    sub-float/2addr p1, v0

    float-to-int p1, p1

    iget v0, p0, Lcom/didjdk/adbhelper/view/ControlView;->c:I

    mul-int p1, p1, v0

    iget v0, p0, Lcom/didjdk/adbhelper/view/ControlView;->e:I

    div-int/2addr p1, v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return p1

    :catch_0
    const/4 p1, 0x0

    return p1
.end method

.method public c(IIII)V
    .locals 0

    iput p1, p0, Lcom/didjdk/adbhelper/view/ControlView;->b:I

    iput p2, p0, Lcom/didjdk/adbhelper/view/ControlView;->c:I

    iput p3, p0, Lcom/didjdk/adbhelper/view/ControlView;->d:I

    iput p4, p0, Lcom/didjdk/adbhelper/view/ControlView;->e:I

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getWidth()I

    move-result p1

    sub-int/2addr p1, p3

    div-int/lit8 p1, p1, 0x2

    iput p1, p0, Lcom/didjdk/adbhelper/view/ControlView;->f:I

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getHeight()I

    move-result p1

    sub-int/2addr p1, p4

    div-int/lit8 p1, p1, 0x2

    iput p1, p0, Lcom/didjdk/adbhelper/view/ControlView;->g:I

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 18
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-super/range {p0 .. p1}, Landroid/widget/FrameLayout;->onTouchEvent(Landroid/view/MotionEvent;)Z

    iget-boolean v2, v0, Lcom/didjdk/adbhelper/view/ControlView;->i:Z

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x2

    if-eqz v2, :cond_5

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v2

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    move-result v6

    invoke-virtual {v0, v6}, Lcom/didjdk/adbhelper/view/ControlView;->a(F)I

    move-result v6

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    move-result v7

    invoke-virtual {v0, v7}, Lcom/didjdk/adbhelper/view/ControlView;->b(F)I

    move-result v7

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v8

    if-eqz v2, :cond_3

    if-eq v2, v3, :cond_1

    if-eq v2, v5, :cond_0

    goto/16 :goto_1

    :cond_0
    iput v5, v0, Lcom/didjdk/adbhelper/view/ControlView;->k:I

    goto/16 :goto_1

    :cond_1
    iget v1, v0, Lcom/didjdk/adbhelper/view/ControlView;->k:I

    const-string v2, " "

    if-nez v1, :cond_2

    iget-object v1, v0, Lcom/didjdk/adbhelper/view/ControlView;->j:Lcom/didjdk/adbhelper/RemoteActivity;

    iget-object v1, v1, Lcom/didjdk/adbhelper/RemoteActivity;->L:Lc/c/a/r3;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, v0, Lcom/didjdk/adbhelper/view/ControlView;->j:Lcom/didjdk/adbhelper/RemoteActivity;

    iget-object v5, v5, Lcom/didjdk/adbhelper/RemoteActivity;->q:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "shell input tap "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    goto :goto_0

    :cond_2
    if-ne v1, v5, :cond_4

    iget-object v1, v0, Lcom/didjdk/adbhelper/view/ControlView;->j:Lcom/didjdk/adbhelper/RemoteActivity;

    iget-object v1, v1, Lcom/didjdk/adbhelper/RemoteActivity;->L:Lc/c/a/r3;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, v0, Lcom/didjdk/adbhelper/view/ControlView;->j:Lcom/didjdk/adbhelper/RemoteActivity;

    iget-object v5, v5, Lcom/didjdk/adbhelper/RemoteActivity;->q:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "shell input swipe "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v5, v0, Lcom/didjdk/adbhelper/view/ControlView;->l:I

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v5, v0, Lcom/didjdk/adbhelper/view/ControlView;->m:I

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v5, v0, Lcom/didjdk/adbhelper/view/ControlView;->n:J

    sub-long/2addr v8, v5

    invoke-virtual {v4, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    :goto_0
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    goto :goto_1

    :cond_3
    iput v4, v0, Lcom/didjdk/adbhelper/view/ControlView;->k:I

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    move-result v2

    invoke-virtual {v0, v2}, Lcom/didjdk/adbhelper/view/ControlView;->a(F)I

    move-result v2

    iput v2, v0, Lcom/didjdk/adbhelper/view/ControlView;->l:I

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    move-result v1

    invoke-virtual {v0, v1}, Lcom/didjdk/adbhelper/view/ControlView;->b(F)I

    move-result v1

    iput v1, v0, Lcom/didjdk/adbhelper/view/ControlView;->m:I

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v1

    iput-wide v1, v0, Lcom/didjdk/adbhelper/view/ControlView;->n:J

    :cond_4
    :goto_1
    return v3

    :cond_5
    iget-object v2, v0, Lcom/didjdk/adbhelper/view/ControlView;->h:Lc/c/a/y3/j/a;

    if-nez v2, :cond_6

    return v3

    :cond_6
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v6

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v2

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v8

    invoke-virtual {v1, v8}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v9

    invoke-virtual {v1, v8}, Landroid/view/MotionEvent;->getX(I)F

    move-result v10

    invoke-virtual {v0, v10}, Lcom/didjdk/adbhelper/view/ControlView;->a(F)I

    move-result v10

    invoke-virtual {v1, v8}, Landroid/view/MotionEvent;->getY(I)F

    move-result v8

    invoke-virtual {v0, v8}, Lcom/didjdk/adbhelper/view/ControlView;->b(F)I

    move-result v8

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v11

    iget v12, v0, Lcom/didjdk/adbhelper/view/ControlView;->b:I

    iget v13, v0, Lcom/didjdk/adbhelper/view/ControlView;->c:I

    .line 1
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getButtonState()I

    move-result v14

    const/16 v4, 0x24

    if-eqz v2, :cond_9

    if-eq v2, v3, :cond_8

    if-eq v2, v5, :cond_7

    const/4 v1, 0x5

    if-eq v2, v1, :cond_9

    const/4 v1, 0x6

    if-eq v2, v1, :cond_8

    goto/16 :goto_3

    :cond_7
    const/4 v2, 0x0

    :goto_2
    if-ge v2, v11, :cond_a

    invoke-virtual {v1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v8

    invoke-virtual {v1, v2}, Landroid/view/MotionEvent;->getX(I)F

    move-result v9

    invoke-virtual {v0, v9}, Lcom/didjdk/adbhelper/view/ControlView;->a(F)I

    move-result v9

    invoke-virtual {v1, v2}, Landroid/view/MotionEvent;->getY(I)F

    move-result v10

    invoke-virtual {v0, v10}, Lcom/didjdk/adbhelper/view/ControlView;->b(F)I

    move-result v10

    iget v12, v0, Lcom/didjdk/adbhelper/view/ControlView;->b:I

    iget v13, v0, Lcom/didjdk/adbhelper/view/ControlView;->c:I

    iget-object v3, v0, Lcom/didjdk/adbhelper/view/ControlView;->h:Lc/c/a/y3/j/a;

    move-wide/from16 v16, v6

    int-to-long v5, v8

    new-array v7, v4, [B

    .line 2
    invoke-static {v7}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v8

    const/4 v4, 0x2

    invoke-virtual {v8, v4}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    int-to-byte v15, v4

    invoke-virtual {v8, v15}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    invoke-virtual {v8, v5, v6}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    .line 3
    invoke-virtual {v8, v9}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    invoke-virtual {v8, v10}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    int-to-short v4, v12

    invoke-virtual {v8, v4}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    int-to-short v4, v13

    invoke-virtual {v8, v4}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    const/4 v4, -0x1

    .line 4
    invoke-virtual {v8, v4}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    invoke-virtual {v8, v14}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    move-wide/from16 v4, v16

    invoke-virtual {v8, v4, v5}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    invoke-virtual {v3, v7}, Lc/c/a/y3/j/a;->a([B)V

    add-int/lit8 v2, v2, 0x1

    move-wide v6, v4

    const/4 v3, 0x1

    const/16 v4, 0x24

    const/4 v5, 0x2

    goto :goto_2

    :cond_8
    move-wide v4, v6

    .line 5
    iget-object v1, v0, Lcom/didjdk/adbhelper/view/ControlView;->h:Lc/c/a/y3/j/a;

    int-to-long v2, v9

    const/16 v6, 0x24

    new-array v6, v6, [B

    .line 6
    invoke-static {v6}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v7

    const/4 v9, 0x2

    invoke-virtual {v7, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    const/4 v9, 0x1

    int-to-byte v11, v9

    invoke-virtual {v7, v11}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    invoke-virtual {v7, v2, v3}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    .line 7
    invoke-virtual {v7, v10}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    invoke-virtual {v7, v8}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    int-to-short v2, v12

    invoke-virtual {v7, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    int-to-short v2, v13

    invoke-virtual {v7, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    const/4 v2, -0x1

    .line 8
    invoke-virtual {v7, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    invoke-virtual {v7, v14}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    invoke-virtual {v7, v4, v5}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    invoke-virtual {v1, v6}, Lc/c/a/y3/j/a;->a([B)V

    goto :goto_3

    :cond_9
    move-wide v4, v6

    .line 9
    iget-object v1, v0, Lcom/didjdk/adbhelper/view/ControlView;->h:Lc/c/a/y3/j/a;

    int-to-long v2, v9

    const/16 v6, 0x24

    new-array v6, v6, [B

    .line 10
    invoke-static {v6}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v7

    const/4 v9, 0x2

    invoke-virtual {v7, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    const/4 v9, 0x0

    int-to-byte v9, v9

    invoke-virtual {v7, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    invoke-virtual {v7, v2, v3}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    .line 11
    invoke-virtual {v7, v10}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    invoke-virtual {v7, v8}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    int-to-short v2, v12

    invoke-virtual {v7, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    int-to-short v2, v13

    invoke-virtual {v7, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    const/4 v2, -0x1

    .line 12
    invoke-virtual {v7, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    invoke-virtual {v7, v14}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    invoke-virtual {v7, v4, v5}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    invoke-virtual {v1, v6}, Lc/c/a/y3/j/a;->a([B)V

    :cond_a
    :goto_3
    const/4 v1, 0x1

    return v1
.end method

.method public setMessageSender(Lc/c/a/y3/j/a;)V
    .locals 0

    iput-object p1, p0, Lcom/didjdk/adbhelper/view/ControlView;->h:Lc/c/a/y3/j/a;

    return-void
.end method
