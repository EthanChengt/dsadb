.class public Lb/b/c/m;
.super Lb/b/c/l;
.source ""

# interfaces
.implements Lb/b/h/i/g$a;
.implements Landroid/view/LayoutInflater$Factory2;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/b/c/m$f;,
        Lb/b/c/m$h;,
        Lb/b/c/m$g;,
        Lb/b/c/m$e;,
        Lb/b/c/m$i;,
        Lb/b/c/m$j;,
        Lb/b/c/m$c;,
        Lb/b/c/m$k;,
        Lb/b/c/m$d;
    }
.end annotation


# static fields
.field public static final Z:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final a0:Z

.field public static final b0:[I

.field public static c0:Z

.field public static final d0:Z


# instance fields
.field public A:Z

.field public B:Z

.field public C:Z

.field public D:Z

.field public E:Z

.field public F:[Lb/b/c/m$j;

.field public G:Lb/b/c/m$j;

.field public H:Z

.field public I:Z

.field public J:Z

.field public K:Z

.field public L:Z

.field public M:I

.field public N:I

.field public O:Z

.field public P:Z

.field public Q:Lb/b/c/m$g;

.field public R:Lb/b/c/m$g;

.field public S:Z

.field public T:I

.field public final U:Ljava/lang/Runnable;

.field public V:Z

.field public W:Landroid/graphics/Rect;

.field public X:Landroid/graphics/Rect;

.field public Y:Landroidx/appcompat/app/AppCompatViewInflater;

.field public final d:Ljava/lang/Object;

.field public final e:Landroid/content/Context;

.field public f:Landroid/view/Window;

.field public g:Lb/b/c/m$e;

.field public final h:Lb/b/c/k;

.field public i:Lb/b/c/a;

.field public j:Landroid/view/MenuInflater;

.field public k:Ljava/lang/CharSequence;

.field public l:Lb/b/i/c0;

.field public m:Lb/b/c/m$c;

.field public n:Lb/b/c/m$k;

.field public o:Lb/b/h/a;

.field public p:Landroidx/appcompat/widget/ActionBarContextView;

.field public q:Landroid/widget/PopupWindow;

.field public r:Ljava/lang/Runnable;

.field public s:Lb/h/j/r;

.field public t:Z

.field public u:Landroid/view/ViewGroup;

.field public v:Landroid/widget/TextView;

.field public w:Landroid/view/View;

.field public x:Z

.field public y:Z

.field public z:Z


# direct methods
.method public static constructor <clinit>()V
    .locals 7

    new-instance v0, Lb/e/a;

    invoke-direct {v0}, Lb/e/a;-><init>()V

    sput-object v0, Lb/b/c/m;->Z:Ljava/util/Map;

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x15

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-ge v0, v1, :cond_0

    const/4 v4, 0x1

    goto :goto_0

    :cond_0
    const/4 v4, 0x0

    :goto_0
    sput-boolean v4, Lb/b/c/m;->a0:Z

    new-array v5, v3, [I

    const v6, 0x1010054

    aput v6, v5, v2

    sput-object v5, Lb/b/c/m;->b0:[I

    if-lt v0, v1, :cond_1

    const/16 v1, 0x19

    if-gt v0, v1, :cond_1

    const/4 v2, 0x1

    :cond_1
    sput-boolean v2, Lb/b/c/m;->d0:Z

    if-eqz v4, :cond_2

    sget-boolean v0, Lb/b/c/m;->c0:Z

    if-nez v0, :cond_2

    invoke-static {}, Ljava/lang/Thread;->getDefaultUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    move-result-object v0

    new-instance v1, Lb/b/c/m$a;

    invoke-direct {v1, v0}, Lb/b/c/m$a;-><init>(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    invoke-static {v1}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    sput-boolean v3, Lb/b/c/m;->c0:Z

    :cond_2
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/view/Window;Lb/b/c/k;Ljava/lang/Object;)V
    .locals 3

    invoke-direct {p0}, Lb/b/c/l;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lb/b/c/m;->s:Lb/h/j/r;

    const/16 v1, -0x64

    iput v1, p0, Lb/b/c/m;->M:I

    new-instance v2, Lb/b/c/m$b;

    invoke-direct {v2, p0}, Lb/b/c/m$b;-><init>(Lb/b/c/m;)V

    iput-object v2, p0, Lb/b/c/m;->U:Ljava/lang/Runnable;

    iput-object p1, p0, Lb/b/c/m;->e:Landroid/content/Context;

    iput-object p3, p0, Lb/b/c/m;->h:Lb/b/c/k;

    iput-object p4, p0, Lb/b/c/m;->d:Ljava/lang/Object;

    instance-of p3, p4, Landroid/app/Dialog;

    if-eqz p3, :cond_2

    :goto_0
    if-eqz p1, :cond_1

    .line 1
    instance-of p3, p1, Lb/b/c/j;

    if-eqz p3, :cond_0

    move-object v0, p1

    check-cast v0, Lb/b/c/j;

    goto :goto_1

    :cond_0
    instance-of p3, p1, Landroid/content/ContextWrapper;

    if-eqz p3, :cond_1

    check-cast p1, Landroid/content/ContextWrapper;

    invoke-virtual {p1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object p1

    goto :goto_0

    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    .line 2
    invoke-virtual {v0}, Lb/b/c/j;->q()Lb/b/c/l;

    move-result-object p1

    invoke-virtual {p1}, Lb/b/c/l;->f()I

    move-result p1

    iput p1, p0, Lb/b/c/m;->M:I

    :cond_2
    iget p1, p0, Lb/b/c/m;->M:I

    if-ne p1, v1, :cond_3

    sget-object p1, Lb/b/c/m;->Z:Ljava/util/Map;

    iget-object p3, p0, Lb/b/c/m;->d:Ljava/lang/Object;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p3

    check-cast p1, Lb/e/h;

    invoke-virtual {p1, p3}, Lb/e/h;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Integer;

    if-eqz p3, :cond_3

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    iput p3, p0, Lb/b/c/m;->M:I

    iget-object p3, p0, Lb/b/c/m;->d:Ljava/lang/Object;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p3

    invoke-virtual {p1, p3}, Lb/e/h;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    if-eqz p2, :cond_4

    invoke-virtual {p0, p2}, Lb/b/c/m;->C(Landroid/view/Window;)V

    :cond_4
    invoke-static {}, Lb/b/i/j;->e()V

    return-void
.end method


# virtual methods
.method public A()Z
    .locals 1

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lb/b/c/m;->B(Z)Z

    move-result v0

    return v0
.end method

.method public final B(Z)Z
    .locals 19

    move-object/from16 v1, p0

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    iget-boolean v0, v1, Lb/b/c/m;->L:Z

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    return v3

    .line 1
    :cond_0
    iget v0, v1, Lb/b/c/m;->M:I

    const/16 v4, -0x64

    if-eq v0, v4, :cond_1

    move v5, v0

    goto :goto_0

    :cond_1
    const/16 v5, -0x64

    :goto_0
    const/4 v0, -0x1

    const/4 v6, 0x2

    const/4 v7, 0x3

    const/16 v8, 0x17

    const/4 v9, 0x1

    if-eq v5, v4, :cond_7

    if-eq v5, v0, :cond_6

    if-eqz v5, :cond_4

    if-eq v5, v9, :cond_6

    if-eq v5, v6, :cond_6

    if-ne v5, v7, :cond_3

    .line 2
    iget-object v0, v1, Lb/b/c/m;->R:Lb/b/c/m$g;

    if-nez v0, :cond_2

    new-instance v0, Lb/b/c/m$f;

    iget-object v4, v1, Lb/b/c/m;->e:Landroid/content/Context;

    invoke-direct {v0, v1, v4}, Lb/b/c/m$f;-><init>(Lb/b/c/m;Landroid/content/Context;)V

    iput-object v0, v1, Lb/b/c/m;->R:Lb/b/c/m$g;

    :cond_2
    iget-object v0, v1, Lb/b/c/m;->R:Lb/b/c/m$g;

    goto :goto_1

    .line 3
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate."

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    if-lt v2, v8, :cond_5

    iget-object v4, v1, Lb/b/c/m;->e:Landroid/content/Context;

    const-class v10, Landroid/app/UiModeManager;

    invoke-virtual {v4, v10}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/app/UiModeManager;

    invoke-virtual {v4}, Landroid/app/UiModeManager;->getNightMode()I

    move-result v4

    if-nez v4, :cond_5

    goto :goto_2

    :cond_5
    invoke-virtual/range {p0 .. p0}, Lb/b/c/m;->M()Lb/b/c/m$g;

    move-result-object v0

    :goto_1
    invoke-virtual {v0}, Lb/b/c/m$g;->c()I

    move-result v0

    goto :goto_2

    :cond_6
    move v0, v5

    .line 4
    :cond_7
    :goto_2
    iget-object v4, v1, Lb/b/c/m;->e:Landroid/content/Context;

    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v4

    iget v4, v4, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v4, v4, 0x30

    if-eq v0, v9, :cond_9

    if-eq v0, v6, :cond_8

    move v10, v4

    goto :goto_3

    :cond_8
    const/16 v0, 0x20

    const/16 v10, 0x20

    goto :goto_3

    :cond_9
    const/16 v0, 0x10

    const/16 v10, 0x10

    .line 5
    :goto_3
    iget-boolean v0, v1, Lb/b/c/m;->P:Z

    const-string v11, "AppCompatDelegate"

    if-nez v0, :cond_c

    iget-object v0, v1, Lb/b/c/m;->d:Ljava/lang/Object;

    instance-of v0, v0, Landroid/app/Activity;

    if-eqz v0, :cond_c

    iget-object v0, v1, Lb/b/c/m;->e:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    if-nez v0, :cond_a

    const/4 v12, 0x0

    goto :goto_6

    :cond_a
    :try_start_0
    new-instance v12, Landroid/content/ComponentName;

    iget-object v13, v1, Lb/b/c/m;->e:Landroid/content/Context;

    iget-object v14, v1, Lb/b/c/m;->d:Ljava/lang/Object;

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v14

    invoke-direct {v12, v13, v14}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, v12, v3}, Landroid/content/pm/PackageManager;->getActivityInfo(Landroid/content/ComponentName;I)Landroid/content/pm/ActivityInfo;

    move-result-object v0

    if-eqz v0, :cond_b

    iget v0, v0, Landroid/content/pm/ActivityInfo;->configChanges:I

    and-int/lit16 v0, v0, 0x200

    if-eqz v0, :cond_b

    const/4 v0, 0x1

    goto :goto_4

    :cond_b
    const/4 v0, 0x0

    :goto_4
    iput-boolean v0, v1, Lb/b/c/m;->O:Z
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_5

    :catch_0
    move-exception v0

    const-string v12, "Exception while getting ActivityInfo"

    invoke-static {v11, v12, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    iput-boolean v3, v1, Lb/b/c/m;->O:Z

    :cond_c
    :goto_5
    iput-boolean v9, v1, Lb/b/c/m;->P:Z

    iget-boolean v0, v1, Lb/b/c/m;->O:Z

    move v12, v0

    .line 6
    :goto_6
    sget-boolean v0, Lb/b/c/m;->d0:Z

    if-nez v0, :cond_d

    if-eq v10, v4, :cond_e

    :cond_d
    if-nez v12, :cond_e

    iget-boolean v0, v1, Lb/b/c/m;->I:Z

    if-nez v0, :cond_e

    iget-object v0, v1, Lb/b/c/m;->d:Ljava/lang/Object;

    instance-of v0, v0, Landroid/view/ContextThemeWrapper;

    if-eqz v0, :cond_e

    new-instance v0, Landroid/content/res/Configuration;

    invoke-direct {v0}, Landroid/content/res/Configuration;-><init>()V

    iget v4, v0, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v4, v4, -0x31

    or-int/2addr v4, v10

    iput v4, v0, Landroid/content/res/Configuration;->uiMode:I

    :try_start_1
    iget-object v4, v1, Lb/b/c/m;->d:Ljava/lang/Object;

    check-cast v4, Landroid/view/ContextThemeWrapper;

    invoke-virtual {v4, v0}, Landroid/view/ContextThemeWrapper;->applyOverrideConfiguration(Landroid/content/res/Configuration;)V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    const/4 v0, 0x1

    goto :goto_7

    :catch_1
    move-exception v0

    const-string v4, "updateForNightMode. Calling applyOverrideConfiguration() failed with an exception. Will fall back to using Resources.updateConfiguration()"

    invoke-static {v11, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_e
    const/4 v0, 0x0

    :goto_7
    iget-object v4, v1, Lb/b/c/m;->e:Landroid/content/Context;

    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v4

    iget v4, v4, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v4, v4, 0x30

    const/4 v11, 0x0

    const/16 v13, 0x1c

    if-nez v0, :cond_17

    if-eq v4, v10, :cond_17

    if-eqz p1, :cond_17

    if-nez v12, :cond_17

    iget-boolean v14, v1, Lb/b/c/m;->I:Z

    if-eqz v14, :cond_17

    iget-object v14, v1, Lb/b/c/m;->d:Ljava/lang/Object;

    instance-of v15, v14, Landroid/app/Activity;

    if-eqz v15, :cond_17

    check-cast v14, Landroid/app/Activity;

    .line 7
    sget v0, Lb/h/b/a;->b:I

    if-lt v2, v13, :cond_f

    goto/16 :goto_c

    .line 8
    :cond_f
    sget-object v0, Lb/h/b/e;->a:Ljava/lang/Class;

    if-lt v2, v13, :cond_10

    invoke-virtual {v14}, Landroid/app/Activity;->recreate()V

    goto/16 :goto_9

    :cond_10
    invoke-static {}, Lb/h/b/e;->a()Z

    move-result v0

    if-eqz v0, :cond_11

    sget-object v0, Lb/h/b/e;->f:Ljava/lang/reflect/Method;

    if-nez v0, :cond_11

    goto/16 :goto_a

    :cond_11
    sget-object v0, Lb/h/b/e;->e:Ljava/lang/reflect/Method;

    if-nez v0, :cond_12

    sget-object v0, Lb/h/b/e;->d:Ljava/lang/reflect/Method;

    if-nez v0, :cond_12

    goto/16 :goto_a

    :cond_12
    :try_start_2
    sget-object v0, Lb/h/b/e;->c:Ljava/lang/reflect/Field;

    invoke-virtual {v0, v14}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_13

    goto :goto_a

    :cond_13
    sget-object v15, Lb/h/b/e;->b:Ljava/lang/reflect/Field;

    invoke-virtual {v15, v14}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    if-nez v15, :cond_14

    goto :goto_a

    :cond_14
    invoke-virtual {v14}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v8

    new-instance v13, Lb/h/b/e$a;

    invoke-direct {v13, v14}, Lb/h/b/e$a;-><init>(Landroid/app/Activity;)V

    invoke-virtual {v8, v13}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    sget-object v7, Lb/h/b/e;->g:Landroid/os/Handler;

    new-instance v6, Lb/h/b/b;

    invoke-direct {v6, v13, v0}, Lb/h/b/b;-><init>(Lb/h/b/e$a;Ljava/lang/Object;)V

    invoke-virtual {v7, v6}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    invoke-static {}, Lb/h/b/e;->a()Z

    move-result v6

    if-eqz v6, :cond_15

    sget-object v6, Lb/h/b/e;->f:Ljava/lang/reflect/Method;

    const/16 v9, 0x9

    new-array v9, v9, [Ljava/lang/Object;

    aput-object v0, v9, v3

    const/16 v18, 0x1

    aput-object v11, v9, v18

    const/16 v17, 0x2

    aput-object v11, v9, v17

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v16, 0x3

    aput-object v0, v9, v16

    const/4 v0, 0x4

    sget-object v17, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    aput-object v17, v9, v0

    const/4 v0, 0x5

    aput-object v11, v9, v0

    const/4 v0, 0x6

    aput-object v11, v9, v0

    const/4 v0, 0x7

    aput-object v17, v9, v0

    const/16 v0, 0x8

    aput-object v17, v9, v0

    invoke-virtual {v6, v15, v9}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_8

    :cond_15
    invoke-virtual {v14}, Landroid/app/Activity;->recreate()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_8
    :try_start_4
    new-instance v0, Lb/h/b/c;

    invoke-direct {v0, v8, v13}, Lb/h/b/c;-><init>(Landroid/app/Application;Lb/h/b/e$a;)V

    invoke-virtual {v7, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_9
    const/4 v0, 0x1

    goto :goto_b

    :catchall_0
    move-exception v0

    sget-object v6, Lb/h/b/e;->g:Landroid/os/Handler;

    new-instance v7, Lb/h/b/c;

    invoke-direct {v7, v8, v13}, Lb/h/b/c;-><init>(Landroid/app/Application;Lb/h/b/e$a;)V

    invoke-virtual {v6, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    :goto_a
    const/4 v0, 0x0

    :goto_b
    if-nez v0, :cond_16

    .line 9
    :goto_c
    invoke-virtual {v14}, Landroid/app/Activity;->recreate()V

    :cond_16
    const/4 v0, 0x1

    :cond_17
    if-nez v0, :cond_29

    if-eq v4, v10, :cond_29

    .line 10
    iget-object v0, v1, Lb/b/c/m;->e:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    new-instance v6, Landroid/content/res/Configuration;

    invoke-virtual {v4}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    invoke-direct {v6, v0}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    invoke-virtual {v4}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v0, v0, -0x31

    or-int/2addr v0, v10

    iput v0, v6, Landroid/content/res/Configuration;->uiMode:I

    invoke-virtual {v4, v6, v11}, Landroid/content/res/Resources;->updateConfiguration(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;)V

    const/16 v0, 0x1a

    if-ge v2, v0, :cond_24

    const/16 v7, 0x1c

    if-lt v2, v7, :cond_18

    goto/16 :goto_15

    :cond_18
    const/16 v0, 0x18

    const-string v7, "mDrawableCache"

    const-string v8, "ResourcesFlusher"

    if-lt v2, v0, :cond_1e

    .line 11
    sget-boolean v0, Lb/b/a;->h:Z

    if-nez v0, :cond_19

    :try_start_5
    const-class v0, Landroid/content/res/Resources;

    const-string v9, "mResourcesImpl"

    invoke-virtual {v0, v9}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    sput-object v0, Lb/b/a;->g:Ljava/lang/reflect/Field;

    const/4 v9, 0x1

    invoke-virtual {v0, v9}, Ljava/lang/reflect/Field;->setAccessible(Z)V
    :try_end_5
    .catch Ljava/lang/NoSuchFieldException; {:try_start_5 .. :try_end_5} :catch_2

    goto :goto_d

    :catch_2
    move-exception v0

    const-string v9, "Could not retrieve Resources#mResourcesImpl field"

    invoke-static {v8, v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_d
    const/4 v9, 0x1

    sput-boolean v9, Lb/b/a;->h:Z

    :cond_19
    sget-object v0, Lb/b/a;->g:Ljava/lang/reflect/Field;

    if-nez v0, :cond_1a

    goto/16 :goto_15

    :cond_1a
    :try_start_6
    invoke-virtual {v0, v4}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_6
    .catch Ljava/lang/IllegalAccessException; {:try_start_6 .. :try_end_6} :catch_3

    move-object v4, v0

    goto :goto_e

    :catch_3
    move-exception v0

    move-object v4, v0

    const-string v0, "Could not retrieve value from Resources#mResourcesImpl"

    invoke-static {v8, v0, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    move-object v4, v11

    :goto_e
    if-nez v4, :cond_1b

    goto/16 :goto_15

    :cond_1b
    sget-boolean v0, Lb/b/a;->b:Z

    if-nez v0, :cond_1c

    :try_start_7
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0, v7}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    sput-object v0, Lb/b/a;->a:Ljava/lang/reflect/Field;

    const/4 v7, 0x1

    invoke-virtual {v0, v7}, Ljava/lang/reflect/Field;->setAccessible(Z)V
    :try_end_7
    .catch Ljava/lang/NoSuchFieldException; {:try_start_7 .. :try_end_7} :catch_4

    goto :goto_f

    :catch_4
    move-exception v0

    const-string v7, "Could not retrieve ResourcesImpl#mDrawableCache field"

    invoke-static {v8, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_f
    const/4 v7, 0x1

    sput-boolean v7, Lb/b/a;->b:Z

    :cond_1c
    sget-object v0, Lb/b/a;->a:Ljava/lang/reflect/Field;

    if-eqz v0, :cond_1d

    :try_start_8
    invoke-virtual {v0, v4}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11
    :try_end_8
    .catch Ljava/lang/IllegalAccessException; {:try_start_8 .. :try_end_8} :catch_5

    goto :goto_10

    :catch_5
    move-exception v0

    move-object v4, v0

    const-string v0, "Could not retrieve value from ResourcesImpl#mDrawableCache"

    invoke-static {v8, v0, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_1d
    :goto_10
    if-eqz v11, :cond_24

    invoke-static {v11}, Lb/b/a;->a(Ljava/lang/Object;)V

    goto/16 :goto_15

    :cond_1e
    const-string v9, "Could not retrieve Resources#mDrawableCache field"

    const-string v10, "Could not retrieve value from Resources#mDrawableCache"

    const/16 v13, 0x17

    if-lt v2, v13, :cond_22

    .line 12
    sget-boolean v0, Lb/b/a;->b:Z

    if-nez v0, :cond_1f

    :try_start_9
    const-class v0, Landroid/content/res/Resources;

    invoke-virtual {v0, v7}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    sput-object v0, Lb/b/a;->a:Ljava/lang/reflect/Field;

    const/4 v7, 0x1

    invoke-virtual {v0, v7}, Ljava/lang/reflect/Field;->setAccessible(Z)V
    :try_end_9
    .catch Ljava/lang/NoSuchFieldException; {:try_start_9 .. :try_end_9} :catch_6

    goto :goto_11

    :catch_6
    move-exception v0

    invoke-static {v8, v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_11
    const/4 v7, 0x1

    sput-boolean v7, Lb/b/a;->b:Z

    :cond_1f
    sget-object v0, Lb/b/a;->a:Ljava/lang/reflect/Field;

    if-eqz v0, :cond_20

    :try_start_a
    invoke-virtual {v0, v4}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11
    :try_end_a
    .catch Ljava/lang/IllegalAccessException; {:try_start_a .. :try_end_a} :catch_7

    goto :goto_12

    :catch_7
    move-exception v0

    move-object v4, v0

    invoke-static {v8, v10, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_20
    :goto_12
    if-nez v11, :cond_21

    goto :goto_15

    :cond_21
    invoke-static {v11}, Lb/b/a;->a(Ljava/lang/Object;)V

    goto :goto_15

    :cond_22
    const/16 v0, 0x15

    if-lt v2, v0, :cond_24

    .line 13
    sget-boolean v0, Lb/b/a;->b:Z

    if-nez v0, :cond_23

    :try_start_b
    const-class v0, Landroid/content/res/Resources;

    invoke-virtual {v0, v7}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    sput-object v0, Lb/b/a;->a:Ljava/lang/reflect/Field;

    const/4 v7, 0x1

    invoke-virtual {v0, v7}, Ljava/lang/reflect/Field;->setAccessible(Z)V
    :try_end_b
    .catch Ljava/lang/NoSuchFieldException; {:try_start_b .. :try_end_b} :catch_8

    goto :goto_13

    :catch_8
    move-exception v0

    invoke-static {v8, v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_13
    const/4 v7, 0x1

    sput-boolean v7, Lb/b/a;->b:Z

    :cond_23
    sget-object v0, Lb/b/a;->a:Ljava/lang/reflect/Field;

    if-eqz v0, :cond_24

    :try_start_c
    invoke-virtual {v0, v4}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;
    :try_end_c
    .catch Ljava/lang/IllegalAccessException; {:try_start_c .. :try_end_c} :catch_9

    move-object v11, v0

    goto :goto_14

    :catch_9
    move-exception v0

    invoke-static {v8, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_14
    if-eqz v11, :cond_24

    invoke-interface {v11}, Ljava/util/Map;->clear()V

    .line 14
    :cond_24
    :goto_15
    iget v0, v1, Lb/b/c/m;->N:I

    if-eqz v0, :cond_25

    iget-object v4, v1, Lb/b/c/m;->e:Landroid/content/Context;

    invoke-virtual {v4, v0}, Landroid/content/Context;->setTheme(I)V

    const/16 v4, 0x17

    if-lt v2, v4, :cond_25

    iget-object v0, v1, Lb/b/c/m;->e:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v0

    iget v2, v1, Lb/b/c/m;->N:I

    const/4 v4, 0x1

    invoke-virtual {v0, v2, v4}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    goto :goto_16

    :cond_25
    const/4 v4, 0x1

    :goto_16
    if-eqz v12, :cond_28

    iget-object v0, v1, Lb/b/c/m;->d:Ljava/lang/Object;

    instance-of v2, v0, Landroid/app/Activity;

    if-eqz v2, :cond_28

    check-cast v0, Landroid/app/Activity;

    instance-of v2, v0, Lb/o/g;

    if-eqz v2, :cond_27

    move-object v2, v0

    check-cast v2, Lb/o/g;

    invoke-interface {v2}, Lb/o/g;->a()Lb/o/d;

    move-result-object v2

    check-cast v2, Lb/o/h;

    .line 15
    iget-object v2, v2, Lb/o/h;->b:Lb/o/d$b;

    .line 16
    sget-object v7, Lb/o/d$b;->e:Lb/o/d$b;

    .line 17
    invoke-virtual {v2, v7}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v2

    if-ltz v2, :cond_26

    const/4 v3, 0x1

    :cond_26
    if-eqz v3, :cond_28

    goto :goto_17

    .line 18
    :cond_27
    iget-boolean v2, v1, Lb/b/c/m;->K:Z

    if-eqz v2, :cond_28

    :goto_17
    invoke-virtual {v0, v6}, Landroid/app/Activity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    :cond_28
    const/4 v9, 0x1

    goto :goto_18

    :cond_29
    move v9, v0

    :goto_18
    if-eqz v9, :cond_2a

    .line 19
    iget-object v0, v1, Lb/b/c/m;->d:Ljava/lang/Object;

    instance-of v2, v0, Lb/b/c/j;

    if-eqz v2, :cond_2a

    check-cast v0, Lb/b/c/j;

    invoke-virtual {v0}, Lb/b/c/j;->t()V

    :cond_2a
    if-nez v5, :cond_2b

    .line 20
    invoke-virtual/range {p0 .. p0}, Lb/b/c/m;->M()Lb/b/c/m$g;

    move-result-object v0

    invoke-virtual {v0}, Lb/b/c/m$g;->e()V

    goto :goto_19

    :cond_2b
    iget-object v0, v1, Lb/b/c/m;->Q:Lb/b/c/m$g;

    if-eqz v0, :cond_2c

    invoke-virtual {v0}, Lb/b/c/m$g;->a()V

    :cond_2c
    :goto_19
    const/4 v2, 0x3

    if-ne v5, v2, :cond_2e

    .line 21
    iget-object v0, v1, Lb/b/c/m;->R:Lb/b/c/m$g;

    if-nez v0, :cond_2d

    new-instance v0, Lb/b/c/m$f;

    iget-object v2, v1, Lb/b/c/m;->e:Landroid/content/Context;

    invoke-direct {v0, v1, v2}, Lb/b/c/m$f;-><init>(Lb/b/c/m;Landroid/content/Context;)V

    iput-object v0, v1, Lb/b/c/m;->R:Lb/b/c/m$g;

    :cond_2d
    iget-object v0, v1, Lb/b/c/m;->R:Lb/b/c/m$g;

    .line 22
    invoke-virtual {v0}, Lb/b/c/m$g;->e()V

    goto :goto_1a

    :cond_2e
    iget-object v0, v1, Lb/b/c/m;->R:Lb/b/c/m$g;

    if-eqz v0, :cond_2f

    invoke-virtual {v0}, Lb/b/c/m$g;->a()V

    :cond_2f
    :goto_1a
    return v9
.end method

.method public final C(Landroid/view/Window;)V
    .locals 3

    iget-object v0, p0, Lb/b/c/m;->f:Landroid/view/Window;

    const-string v1, "AppCompat has already installed itself into the Window"

    if-nez v0, :cond_2

    invoke-virtual {p1}, Landroid/view/Window;->getCallback()Landroid/view/Window$Callback;

    move-result-object v0

    instance-of v2, v0, Lb/b/c/m$e;

    if-nez v2, :cond_1

    new-instance v1, Lb/b/c/m$e;

    invoke-direct {v1, p0, v0}, Lb/b/c/m$e;-><init>(Lb/b/c/m;Landroid/view/Window$Callback;)V

    iput-object v1, p0, Lb/b/c/m;->g:Lb/b/c/m$e;

    invoke-virtual {p1, v1}, Landroid/view/Window;->setCallback(Landroid/view/Window$Callback;)V

    iget-object v0, p0, Lb/b/c/m;->e:Landroid/content/Context;

    const/4 v1, 0x0

    sget-object v2, Lb/b/c/m;->b0:[I

    invoke-static {v0, v1, v2}, Lb/b/i/x0;->p(Landroid/content/Context;Landroid/util/AttributeSet;[I)Lb/b/i/x0;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lb/b/i/x0;->h(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {p1, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 1
    :cond_0
    iget-object v0, v0, Lb/b/i/x0;->b:Landroid/content/res/TypedArray;

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 2
    iput-object p1, p0, Lb/b/c/m;->f:Landroid/view/Window;

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public D(ILb/b/c/m$j;Landroid/view/Menu;)V
    .locals 0

    if-nez p3, :cond_0

    if-eqz p2, :cond_0

    iget-object p3, p2, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    :cond_0
    if-eqz p2, :cond_1

    iget-boolean p2, p2, Lb/b/c/m$j;->m:Z

    if-nez p2, :cond_1

    return-void

    :cond_1
    iget-boolean p2, p0, Lb/b/c/m;->L:Z

    if-nez p2, :cond_2

    iget-object p2, p0, Lb/b/c/m;->g:Lb/b/c/m$e;

    .line 1
    iget-object p2, p2, Lb/b/h/h;->b:Landroid/view/Window$Callback;

    .line 2
    invoke-interface {p2, p1, p3}, Landroid/view/Window$Callback;->onPanelClosed(ILandroid/view/Menu;)V

    :cond_2
    return-void
.end method

.method public E(Lb/b/h/i/g;)V
    .locals 2

    iget-boolean v0, p0, Lb/b/c/m;->E:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lb/b/c/m;->E:Z

    iget-object v0, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    invoke-interface {v0}, Lb/b/i/c0;->l()V

    invoke-virtual {p0}, Lb/b/c/m;->O()Landroid/view/Window$Callback;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-boolean v1, p0, Lb/b/c/m;->L:Z

    if-nez v1, :cond_1

    const/16 v1, 0x6c

    invoke-interface {v0, v1, p1}, Landroid/view/Window$Callback;->onPanelClosed(ILandroid/view/Menu;)V

    :cond_1
    const/4 p1, 0x0

    iput-boolean p1, p0, Lb/b/c/m;->E:Z

    return-void
.end method

.method public F(Lb/b/c/m$j;Z)V
    .locals 3

    if-eqz p2, :cond_0

    iget v0, p1, Lb/b/c/m$j;->a:I

    if-nez v0, :cond_0

    iget-object v0, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lb/b/i/c0;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p1, p1, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    invoke-virtual {p0, p1}, Lb/b/c/m;->E(Lb/b/h/i/g;)V

    return-void

    :cond_0
    iget-object v0, p0, Lb/b/c/m;->e:Landroid/content/Context;

    const-string v1, "window"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/WindowManager;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-boolean v2, p1, Lb/b/c/m$j;->m:Z

    if-eqz v2, :cond_1

    iget-object v2, p1, Lb/b/c/m$j;->e:Landroid/view/ViewGroup;

    if-eqz v2, :cond_1

    invoke-interface {v0, v2}, Landroid/view/WindowManager;->removeView(Landroid/view/View;)V

    if-eqz p2, :cond_1

    iget p2, p1, Lb/b/c/m$j;->a:I

    invoke-virtual {p0, p2, p1, v1}, Lb/b/c/m;->D(ILb/b/c/m$j;Landroid/view/Menu;)V

    :cond_1
    const/4 p2, 0x0

    iput-boolean p2, p1, Lb/b/c/m$j;->k:Z

    iput-boolean p2, p1, Lb/b/c/m$j;->l:Z

    iput-boolean p2, p1, Lb/b/c/m$j;->m:Z

    iput-object v1, p1, Lb/b/c/m$j;->f:Landroid/view/View;

    const/4 p2, 0x1

    iput-boolean p2, p1, Lb/b/c/m$j;->o:Z

    iget-object p2, p0, Lb/b/c/m;->G:Lb/b/c/m$j;

    if-ne p2, p1, :cond_2

    iput-object v1, p0, Lb/b/c/m;->G:Lb/b/c/m$j;

    :cond_2
    return-void
.end method

.method public G(Landroid/view/KeyEvent;)Z
    .locals 6

    iget-object v0, p0, Lb/b/c/m;->d:Ljava/lang/Object;

    instance-of v1, v0, Lb/h/j/c$a;

    const/4 v2, 0x1

    if-nez v1, :cond_0

    instance-of v0, v0, Lb/b/c/s;

    if-eqz v0, :cond_1

    :cond_0
    iget-object v0, p0, Lb/b/c/m;->f:Landroid/view/Window;

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {v0, p1}, Lb/h/j/c;->a(Landroid/view/View;Landroid/view/KeyEvent;)Z

    move-result v0

    if-eqz v0, :cond_1

    return v2

    :cond_1
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    const/16 v1, 0x52

    if-ne v0, v1, :cond_2

    iget-object v0, p0, Lb/b/c/m;->g:Lb/b/c/m$e;

    .line 1
    iget-object v0, v0, Lb/b/h/h;->b:Landroid/view/Window$Callback;

    .line 2
    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    move-result v0

    if-eqz v0, :cond_2

    return v2

    :cond_2
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    move-result v3

    const/4 v4, 0x0

    if-nez v3, :cond_3

    const/4 v3, 0x1

    goto :goto_0

    :cond_3
    const/4 v3, 0x0

    :goto_0
    const/4 v5, 0x4

    if-eqz v3, :cond_8

    if-eq v0, v5, :cond_5

    if-eq v0, v1, :cond_4

    goto :goto_2

    .line 3
    :cond_4
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getRepeatCount()I

    move-result v0

    if-nez v0, :cond_16

    invoke-virtual {p0, v4}, Lb/b/c/m;->N(I)Lb/b/c/m$j;

    move-result-object v0

    iget-boolean v1, v0, Lb/b/c/m$j;->m:Z

    if-nez v1, :cond_16

    invoke-virtual {p0, v0, p1}, Lb/b/c/m;->T(Lb/b/c/m$j;Landroid/view/KeyEvent;)Z

    goto/16 :goto_8

    .line 4
    :cond_5
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getFlags()I

    move-result p1

    and-int/lit16 p1, p1, 0x80

    if-eqz p1, :cond_6

    goto :goto_1

    :cond_6
    const/4 v2, 0x0

    :goto_1
    iput-boolean v2, p0, Lb/b/c/m;->H:Z

    :cond_7
    :goto_2
    const/4 v2, 0x0

    goto/16 :goto_8

    :cond_8
    if-eq v0, v5, :cond_12

    if-eq v0, v1, :cond_9

    goto :goto_2

    .line 5
    :cond_9
    iget-object v0, p0, Lb/b/c/m;->o:Lb/b/h/a;

    if-eqz v0, :cond_a

    goto/16 :goto_8

    :cond_a
    invoke-virtual {p0, v4}, Lb/b/c/m;->N(I)Lb/b/c/m$j;

    move-result-object v0

    iget-object v1, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    if-eqz v1, :cond_c

    invoke-interface {v1}, Lb/b/i/c0;->g()Z

    move-result v1

    if-eqz v1, :cond_c

    iget-object v1, p0, Lb/b/c/m;->e:Landroid/content/Context;

    invoke-static {v1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/ViewConfiguration;->hasPermanentMenuKey()Z

    move-result v1

    if-nez v1, :cond_c

    iget-object v1, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    invoke-interface {v1}, Lb/b/i/c0;->c()Z

    move-result v1

    if-nez v1, :cond_b

    iget-boolean v1, p0, Lb/b/c/m;->L:Z

    if-nez v1, :cond_f

    invoke-virtual {p0, v0, p1}, Lb/b/c/m;->T(Lb/b/c/m$j;Landroid/view/KeyEvent;)Z

    move-result p1

    if-eqz p1, :cond_f

    iget-object p1, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    invoke-interface {p1}, Lb/b/i/c0;->e()Z

    move-result p1

    goto :goto_5

    :cond_b
    iget-object p1, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    invoke-interface {p1}, Lb/b/i/c0;->d()Z

    move-result p1

    goto :goto_5

    :cond_c
    iget-boolean v1, v0, Lb/b/c/m$j;->m:Z

    if-nez v1, :cond_10

    iget-boolean v3, v0, Lb/b/c/m$j;->l:Z

    if-eqz v3, :cond_d

    goto :goto_4

    :cond_d
    iget-boolean v1, v0, Lb/b/c/m$j;->k:Z

    if-eqz v1, :cond_f

    iget-boolean v1, v0, Lb/b/c/m$j;->p:Z

    if-eqz v1, :cond_e

    iput-boolean v4, v0, Lb/b/c/m$j;->k:Z

    invoke-virtual {p0, v0, p1}, Lb/b/c/m;->T(Lb/b/c/m$j;Landroid/view/KeyEvent;)Z

    move-result v1

    goto :goto_3

    :cond_e
    const/4 v1, 0x1

    :goto_3
    if-eqz v1, :cond_f

    invoke-virtual {p0, v0, p1}, Lb/b/c/m;->R(Lb/b/c/m$j;Landroid/view/KeyEvent;)V

    const/4 p1, 0x1

    goto :goto_5

    :cond_f
    const/4 p1, 0x0

    goto :goto_5

    :cond_10
    :goto_4
    invoke-virtual {p0, v0, v2}, Lb/b/c/m;->F(Lb/b/c/m$j;Z)V

    move p1, v1

    :goto_5
    if-eqz p1, :cond_16

    iget-object p1, p0, Lb/b/c/m;->e:Landroid/content/Context;

    const-string v0, "audio"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/media/AudioManager;

    if-eqz p1, :cond_11

    invoke-virtual {p1, v4}, Landroid/media/AudioManager;->playSoundEffect(I)V

    goto :goto_8

    :cond_11
    const-string p1, "AppCompatDelegate"

    const-string v0, "Couldn\'t get audio manager"

    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_8

    .line 6
    :cond_12
    iget-boolean p1, p0, Lb/b/c/m;->H:Z

    iput-boolean v4, p0, Lb/b/c/m;->H:Z

    invoke-virtual {p0, v4}, Lb/b/c/m;->N(I)Lb/b/c/m$j;

    move-result-object v0

    iget-boolean v1, v0, Lb/b/c/m$j;->m:Z

    if-eqz v1, :cond_13

    if-nez p1, :cond_16

    invoke-virtual {p0, v0, v2}, Lb/b/c/m;->F(Lb/b/c/m$j;Z)V

    goto :goto_8

    .line 7
    :cond_13
    iget-object p1, p0, Lb/b/c/m;->o:Lb/b/h/a;

    if-eqz p1, :cond_14

    invoke-virtual {p1}, Lb/b/h/a;->c()V

    goto :goto_6

    .line 8
    :cond_14
    invoke-virtual {p0}, Lb/b/c/m;->P()V

    iget-object p1, p0, Lb/b/c/m;->i:Lb/b/c/a;

    if-eqz p1, :cond_15

    .line 9
    invoke-virtual {p1}, Lb/b/c/a;->b()Z

    move-result p1

    if-eqz p1, :cond_15

    :goto_6
    const/4 p1, 0x1

    goto :goto_7

    :cond_15
    const/4 p1, 0x0

    :goto_7
    if-eqz p1, :cond_7

    :cond_16
    :goto_8
    return v2
.end method

.method public H(I)V
    .locals 3

    invoke-virtual {p0, p1}, Lb/b/c/m;->N(I)Lb/b/c/m$j;

    move-result-object v0

    iget-object v1, v0, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    if-eqz v1, :cond_1

    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    iget-object v2, v0, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    invoke-virtual {v2, v1}, Lb/b/h/i/g;->w(Landroid/os/Bundle;)V

    invoke-virtual {v1}, Landroid/os/Bundle;->size()I

    move-result v2

    if-lez v2, :cond_0

    iput-object v1, v0, Lb/b/c/m$j;->q:Landroid/os/Bundle;

    :cond_0
    iget-object v1, v0, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    invoke-virtual {v1}, Lb/b/h/i/g;->z()V

    iget-object v1, v0, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    invoke-virtual {v1}, Lb/b/h/i/g;->clear()V

    :cond_1
    const/4 v1, 0x1

    iput-boolean v1, v0, Lb/b/c/m$j;->p:Z

    iput-boolean v1, v0, Lb/b/c/m$j;->o:Z

    const/16 v0, 0x6c

    if-eq p1, v0, :cond_2

    if-nez p1, :cond_3

    :cond_2
    iget-object p1, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    if-eqz p1, :cond_3

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Lb/b/c/m;->N(I)Lb/b/c/m$j;

    move-result-object v0

    iput-boolean p1, v0, Lb/b/c/m$j;->k:Z

    const/4 p1, 0x0

    invoke-virtual {p0, v0, p1}, Lb/b/c/m;->T(Lb/b/c/m$j;Landroid/view/KeyEvent;)Z

    :cond_3
    return-void
.end method

.method public I()V
    .locals 1

    iget-object v0, p0, Lb/b/c/m;->s:Lb/h/j/r;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lb/h/j/r;->b()V

    :cond_0
    return-void
.end method

.method public final J()V
    .locals 10

    sget-object v0, Lb/b/b;->j:[I

    iget-boolean v1, p0, Lb/b/c/m;->t:Z

    if-nez v1, :cond_1c

    .line 1
    iget-object v1, p0, Lb/b/c/m;->e:Landroid/content/Context;

    invoke-virtual {v1, v0}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object v1

    const/16 v2, 0x73

    invoke-virtual {v1, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_1b

    const/16 v3, 0x7c

    const/4 v4, 0x0

    invoke-virtual {v1, v3, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v3

    const/16 v5, 0x6c

    const/4 v6, 0x1

    if-eqz v3, :cond_0

    invoke-virtual {p0, v6}, Lb/b/c/m;->t(I)Z

    goto :goto_0

    :cond_0
    invoke-virtual {v1, v2, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {p0, v5}, Lb/b/c/m;->t(I)Z

    :cond_1
    :goto_0
    const/16 v2, 0x74

    invoke-virtual {v1, v2, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v2

    const/16 v3, 0x6d

    if-eqz v2, :cond_2

    invoke-virtual {p0, v3}, Lb/b/c/m;->t(I)Z

    :cond_2
    const/16 v2, 0x75

    invoke-virtual {v1, v2, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v2

    if-eqz v2, :cond_3

    const/16 v2, 0xa

    invoke-virtual {p0, v2}, Lb/b/c/m;->t(I)Z

    :cond_3
    invoke-virtual {v1, v4, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v2

    iput-boolean v2, p0, Lb/b/c/m;->C:Z

    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    invoke-virtual {p0}, Lb/b/c/m;->K()V

    iget-object v1, p0, Lb/b/c/m;->f:Landroid/view/Window;

    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    iget-object v1, p0, Lb/b/c/m;->e:Landroid/content/Context;

    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    iget-boolean v2, p0, Lb/b/c/m;->D:Z

    const/4 v7, 0x0

    if-nez v2, :cond_9

    iget-boolean v2, p0, Lb/b/c/m;->C:Z

    if-eqz v2, :cond_4

    const v2, 0x7f0c000c

    invoke-virtual {v1, v2, v7}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    iput-boolean v4, p0, Lb/b/c/m;->A:Z

    iput-boolean v4, p0, Lb/b/c/m;->z:Z

    goto/16 :goto_3

    :cond_4
    iget-boolean v1, p0, Lb/b/c/m;->z:Z

    if-eqz v1, :cond_8

    new-instance v1, Landroid/util/TypedValue;

    invoke-direct {v1}, Landroid/util/TypedValue;-><init>()V

    iget-object v2, p0, Lb/b/c/m;->e:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v2

    const v8, 0x7f040009

    invoke-virtual {v2, v8, v1, v6}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v2, v1, Landroid/util/TypedValue;->resourceId:I

    if-eqz v2, :cond_5

    new-instance v2, Lb/b/h/c;

    iget-object v8, p0, Lb/b/c/m;->e:Landroid/content/Context;

    iget v1, v1, Landroid/util/TypedValue;->resourceId:I

    invoke-direct {v2, v8, v1}, Lb/b/h/c;-><init>(Landroid/content/Context;I)V

    goto :goto_1

    :cond_5
    iget-object v2, p0, Lb/b/c/m;->e:Landroid/content/Context;

    :goto_1
    invoke-static {v2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    const v2, 0x7f0c0017

    invoke-virtual {v1, v2, v7}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    const v2, 0x7f090098

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Lb/b/i/c0;

    iput-object v2, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    invoke-virtual {p0}, Lb/b/c/m;->O()Landroid/view/Window$Callback;

    move-result-object v8

    invoke-interface {v2, v8}, Lb/b/i/c0;->setWindowCallback(Landroid/view/Window$Callback;)V

    iget-boolean v2, p0, Lb/b/c/m;->A:Z

    if-eqz v2, :cond_6

    iget-object v2, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    invoke-interface {v2, v3}, Lb/b/i/c0;->k(I)V

    :cond_6
    iget-boolean v2, p0, Lb/b/c/m;->x:Z

    if-eqz v2, :cond_7

    iget-object v2, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    const/4 v3, 0x2

    invoke-interface {v2, v3}, Lb/b/i/c0;->k(I)V

    :cond_7
    iget-boolean v2, p0, Lb/b/c/m;->y:Z

    if-eqz v2, :cond_c

    iget-object v2, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    const/4 v3, 0x5

    invoke-interface {v2, v3}, Lb/b/i/c0;->k(I)V

    goto :goto_3

    :cond_8
    move-object v1, v7

    goto :goto_3

    :cond_9
    iget-boolean v2, p0, Lb/b/c/m;->B:Z

    if-eqz v2, :cond_a

    const v2, 0x7f0c0016

    goto :goto_2

    :cond_a
    const v2, 0x7f0c0015

    :goto_2
    invoke-virtual {v1, v2, v7}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x15

    if-lt v2, v3, :cond_b

    new-instance v2, Lb/b/c/n;

    invoke-direct {v2, p0}, Lb/b/c/n;-><init>(Lb/b/c/m;)V

    invoke-static {v1, v2}, Lb/h/j/m;->v(Landroid/view/View;Lb/h/j/j;)V

    goto :goto_3

    :cond_b
    move-object v2, v1

    check-cast v2, Lb/b/i/g0;

    new-instance v3, Lb/b/c/o;

    invoke-direct {v3, p0}, Lb/b/c/o;-><init>(Lb/b/c/m;)V

    invoke-interface {v2, v3}, Lb/b/i/g0;->setOnFitSystemWindowsListener(Lb/b/i/g0$a;)V

    :cond_c
    :goto_3
    if-eqz v1, :cond_1a

    iget-object v2, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    if-nez v2, :cond_d

    const v2, 0x7f09024c

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    iput-object v2, p0, Lb/b/c/m;->v:Landroid/widget/TextView;

    .line 2
    :cond_d
    sget-object v2, Lb/b/i/d1;->a:Ljava/lang/reflect/Method;

    const-string v2, "ViewUtils"

    :try_start_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    const-string v8, "makeOptionalFitsSystemWindows"

    new-array v9, v4, [Ljava/lang/Class;

    invoke-virtual {v3, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/reflect/Method;->isAccessible()Z

    move-result v8

    if-nez v8, :cond_e

    invoke-virtual {v3, v6}, Ljava/lang/reflect/Method;->setAccessible(Z)V

    :cond_e
    new-array v8, v4, [Ljava/lang/Object;

    invoke-virtual {v3, v1, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_5

    :catch_0
    move-exception v3

    goto :goto_4

    :catch_1
    move-exception v3

    :goto_4
    const-string v8, "Could not invoke makeOptionalFitsSystemWindows"

    invoke-static {v2, v8, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_5

    :catch_2
    const-string v3, "Could not find method makeOptionalFitsSystemWindows. Oh well..."

    invoke-static {v2, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :goto_5
    const v2, 0x7f090035

    .line 3
    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroidx/appcompat/widget/ContentFrameLayout;

    iget-object v3, p0, Lb/b/c/m;->f:Landroid/view/Window;

    const v8, 0x1020002

    invoke-virtual {v3, v8}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/view/ViewGroup;

    if-eqz v3, :cond_10

    :goto_6
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v9

    if-lez v9, :cond_f

    invoke-virtual {v3, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v9

    invoke-virtual {v3, v4}, Landroid/view/ViewGroup;->removeViewAt(I)V

    invoke-virtual {v2, v9}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    goto :goto_6

    :cond_f
    const/4 v9, -0x1

    invoke-virtual {v3, v9}, Landroid/view/ViewGroup;->setId(I)V

    invoke-virtual {v2, v8}, Landroid/widget/FrameLayout;->setId(I)V

    instance-of v9, v3, Landroid/widget/FrameLayout;

    if-eqz v9, :cond_10

    check-cast v3, Landroid/widget/FrameLayout;

    invoke-virtual {v3, v7}, Landroid/widget/FrameLayout;->setForeground(Landroid/graphics/drawable/Drawable;)V

    :cond_10
    iget-object v3, p0, Lb/b/c/m;->f:Landroid/view/Window;

    invoke-virtual {v3, v1}, Landroid/view/Window;->setContentView(Landroid/view/View;)V

    new-instance v3, Lb/b/c/p;

    invoke-direct {v3, p0}, Lb/b/c/p;-><init>(Lb/b/c/m;)V

    invoke-virtual {v2, v3}, Landroidx/appcompat/widget/ContentFrameLayout;->setAttachListener(Landroidx/appcompat/widget/ContentFrameLayout$a;)V

    .line 4
    iput-object v1, p0, Lb/b/c/m;->u:Landroid/view/ViewGroup;

    .line 5
    iget-object v1, p0, Lb/b/c/m;->d:Ljava/lang/Object;

    instance-of v2, v1, Landroid/app/Activity;

    if-eqz v2, :cond_11

    check-cast v1, Landroid/app/Activity;

    invoke-virtual {v1}, Landroid/app/Activity;->getTitle()Ljava/lang/CharSequence;

    move-result-object v1

    goto :goto_7

    :cond_11
    iget-object v1, p0, Lb/b/c/m;->k:Ljava/lang/CharSequence;

    .line 6
    :goto_7
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_14

    iget-object v2, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    if-eqz v2, :cond_12

    invoke-interface {v2, v1}, Lb/b/i/c0;->setWindowTitle(Ljava/lang/CharSequence;)V

    goto :goto_8

    .line 7
    :cond_12
    iget-object v2, p0, Lb/b/c/m;->i:Lb/b/c/a;

    if-eqz v2, :cond_13

    .line 8
    invoke-virtual {v2, v1}, Lb/b/c/a;->r(Ljava/lang/CharSequence;)V

    goto :goto_8

    :cond_13
    iget-object v2, p0, Lb/b/c/m;->v:Landroid/widget/TextView;

    if-eqz v2, :cond_14

    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 9
    :cond_14
    :goto_8
    iget-object v1, p0, Lb/b/c/m;->u:Landroid/view/ViewGroup;

    invoke-virtual {v1, v8}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroidx/appcompat/widget/ContentFrameLayout;

    iget-object v2, p0, Lb/b/c/m;->f:Landroid/view/Window;

    invoke-virtual {v2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/View;->getPaddingLeft()I

    move-result v3

    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    move-result v7

    invoke-virtual {v2}, Landroid/view/View;->getPaddingRight()I

    move-result v8

    invoke-virtual {v2}, Landroid/view/View;->getPaddingBottom()I

    move-result v2

    .line 10
    iget-object v9, v1, Landroidx/appcompat/widget/ContentFrameLayout;->h:Landroid/graphics/Rect;

    invoke-virtual {v9, v3, v7, v8, v2}, Landroid/graphics/Rect;->set(IIII)V

    .line 11
    sget-object v2, Lb/h/j/m;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v1}, Landroid/view/View;->isLaidOut()Z

    move-result v2

    if-eqz v2, :cond_15

    .line 12
    invoke-virtual {v1}, Landroid/widget/FrameLayout;->requestLayout()V

    .line 13
    :cond_15
    iget-object v2, p0, Lb/b/c/m;->e:Landroid/content/Context;

    invoke-virtual {v2, v0}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object v0

    const/16 v2, 0x7a

    invoke-virtual {v1}, Landroidx/appcompat/widget/ContentFrameLayout;->getMinWidthMajor()Landroid/util/TypedValue;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    const/16 v2, 0x7b

    invoke-virtual {v1}, Landroidx/appcompat/widget/ContentFrameLayout;->getMinWidthMinor()Landroid/util/TypedValue;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    const/16 v2, 0x78

    invoke-virtual {v0, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_16

    invoke-virtual {v1}, Landroidx/appcompat/widget/ContentFrameLayout;->getFixedWidthMajor()Landroid/util/TypedValue;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    :cond_16
    const/16 v2, 0x79

    invoke-virtual {v0, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_17

    invoke-virtual {v1}, Landroidx/appcompat/widget/ContentFrameLayout;->getFixedWidthMinor()Landroid/util/TypedValue;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    :cond_17
    const/16 v2, 0x76

    invoke-virtual {v0, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_18

    invoke-virtual {v1}, Landroidx/appcompat/widget/ContentFrameLayout;->getFixedHeightMajor()Landroid/util/TypedValue;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    :cond_18
    const/16 v2, 0x77

    invoke-virtual {v0, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_19

    invoke-virtual {v1}, Landroidx/appcompat/widget/ContentFrameLayout;->getFixedHeightMinor()Landroid/util/TypedValue;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    :cond_19
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    invoke-virtual {v1}, Landroid/widget/FrameLayout;->requestLayout()V

    .line 14
    iput-boolean v6, p0, Lb/b/c/m;->t:Z

    invoke-virtual {p0, v4}, Lb/b/c/m;->N(I)Lb/b/c/m$j;

    move-result-object v0

    iget-boolean v1, p0, Lb/b/c/m;->L:Z

    if-nez v1, :cond_1c

    iget-object v0, v0, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    if-nez v0, :cond_1c

    invoke-virtual {p0, v5}, Lb/b/c/m;->Q(I)V

    goto :goto_9

    .line 15
    :cond_1a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "AppCompat does not support the current theme features: { windowActionBar: "

    invoke-static {v1}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-boolean v2, p0, Lb/b/c/m;->z:Z

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v2, ", windowActionBarOverlay: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v2, p0, Lb/b/c/m;->A:Z

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v2, ", android:windowIsFloating: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v2, p0, Lb/b/c/m;->C:Z

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v2, ", windowActionModeOverlay: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v2, p0, Lb/b/c/m;->B:Z

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v2, ", windowNoTitle: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v2, p0, Lb/b/c/m;->D:Z

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v2, " }"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1b
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "You need to use a Theme.AppCompat theme (or descendant) with this activity."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1c
    :goto_9
    return-void
.end method

.method public final K()V
    .locals 2

    iget-object v0, p0, Lb/b/c/m;->f:Landroid/view/Window;

    if-nez v0, :cond_0

    iget-object v0, p0, Lb/b/c/m;->d:Ljava/lang/Object;

    instance-of v1, v0, Landroid/app/Activity;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {p0, v0}, Lb/b/c/m;->C(Landroid/view/Window;)V

    :cond_0
    iget-object v0, p0, Lb/b/c/m;->f:Landroid/view/Window;

    if-eqz v0, :cond_1

    return-void

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "We have not been given a Window"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public L(Landroid/view/Menu;)Lb/b/c/m$j;
    .locals 5

    iget-object v0, p0, Lb/b/c/m;->F:[Lb/b/c/m$j;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    array-length v2, v0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    if-ge v1, v2, :cond_2

    aget-object v3, v0, v1

    if-eqz v3, :cond_1

    iget-object v4, v3, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    if-ne v4, p1, :cond_1

    return-object v3

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    return-object p1
.end method

.method public final M()Lb/b/c/m$g;
    .locals 4

    iget-object v0, p0, Lb/b/c/m;->Q:Lb/b/c/m$g;

    if-nez v0, :cond_1

    new-instance v0, Lb/b/c/m$h;

    iget-object v1, p0, Lb/b/c/m;->e:Landroid/content/Context;

    .line 1
    sget-object v2, Lb/b/c/v;->d:Lb/b/c/v;

    if-nez v2, :cond_0

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    new-instance v2, Lb/b/c/v;

    const-string v3, "location"

    invoke-virtual {v1, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/location/LocationManager;

    invoke-direct {v2, v1, v3}, Lb/b/c/v;-><init>(Landroid/content/Context;Landroid/location/LocationManager;)V

    sput-object v2, Lb/b/c/v;->d:Lb/b/c/v;

    :cond_0
    sget-object v1, Lb/b/c/v;->d:Lb/b/c/v;

    .line 2
    invoke-direct {v0, p0, v1}, Lb/b/c/m$h;-><init>(Lb/b/c/m;Lb/b/c/v;)V

    iput-object v0, p0, Lb/b/c/m;->Q:Lb/b/c/m$g;

    :cond_1
    iget-object v0, p0, Lb/b/c/m;->Q:Lb/b/c/m$g;

    return-object v0
.end method

.method public N(I)Lb/b/c/m$j;
    .locals 4

    iget-object v0, p0, Lb/b/c/m;->F:[Lb/b/c/m$j;

    if-eqz v0, :cond_0

    array-length v1, v0

    if-gt v1, p1, :cond_2

    :cond_0
    add-int/lit8 v1, p1, 0x1

    new-array v1, v1, [Lb/b/c/m$j;

    if-eqz v0, :cond_1

    array-length v2, v0

    const/4 v3, 0x0

    invoke-static {v0, v3, v1, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_1
    iput-object v1, p0, Lb/b/c/m;->F:[Lb/b/c/m$j;

    move-object v0, v1

    :cond_2
    aget-object v1, v0, p1

    if-nez v1, :cond_3

    new-instance v1, Lb/b/c/m$j;

    invoke-direct {v1, p1}, Lb/b/c/m$j;-><init>(I)V

    aput-object v1, v0, p1

    :cond_3
    return-object v1
.end method

.method public final O()Landroid/view/Window$Callback;
    .locals 1

    iget-object v0, p0, Lb/b/c/m;->f:Landroid/view/Window;

    invoke-virtual {v0}, Landroid/view/Window;->getCallback()Landroid/view/Window$Callback;

    move-result-object v0

    return-object v0
.end method

.method public final P()V
    .locals 3

    invoke-virtual {p0}, Lb/b/c/m;->J()V

    iget-boolean v0, p0, Lb/b/c/m;->z:Z

    if-eqz v0, :cond_3

    iget-object v0, p0, Lb/b/c/m;->i:Lb/b/c/a;

    if-eqz v0, :cond_0

    goto :goto_2

    :cond_0
    iget-object v0, p0, Lb/b/c/m;->d:Ljava/lang/Object;

    instance-of v1, v0, Landroid/app/Activity;

    if-eqz v1, :cond_1

    new-instance v0, Lb/b/c/w;

    iget-object v1, p0, Lb/b/c/m;->d:Ljava/lang/Object;

    check-cast v1, Landroid/app/Activity;

    iget-boolean v2, p0, Lb/b/c/m;->A:Z

    invoke-direct {v0, v1, v2}, Lb/b/c/w;-><init>(Landroid/app/Activity;Z)V

    :goto_0
    iput-object v0, p0, Lb/b/c/m;->i:Lb/b/c/a;

    goto :goto_1

    :cond_1
    instance-of v0, v0, Landroid/app/Dialog;

    if-eqz v0, :cond_2

    new-instance v0, Lb/b/c/w;

    iget-object v1, p0, Lb/b/c/m;->d:Ljava/lang/Object;

    check-cast v1, Landroid/app/Dialog;

    invoke-direct {v0, v1}, Lb/b/c/w;-><init>(Landroid/app/Dialog;)V

    goto :goto_0

    :cond_2
    :goto_1
    iget-object v0, p0, Lb/b/c/m;->i:Lb/b/c/a;

    if-eqz v0, :cond_3

    iget-boolean v1, p0, Lb/b/c/m;->V:Z

    invoke-virtual {v0, v1}, Lb/b/c/a;->l(Z)V

    :cond_3
    :goto_2
    return-void
.end method

.method public final Q(I)V
    .locals 3

    iget v0, p0, Lb/b/c/m;->T:I

    const/4 v1, 0x1

    shl-int p1, v1, p1

    or-int/2addr p1, v0

    iput p1, p0, Lb/b/c/m;->T:I

    iget-boolean p1, p0, Lb/b/c/m;->S:Z

    if-nez p1, :cond_0

    iget-object p1, p0, Lb/b/c/m;->f:Landroid/view/Window;

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    iget-object v0, p0, Lb/b/c/m;->U:Ljava/lang/Runnable;

    .line 1
    sget-object v2, Lb/h/j/m;->a:Ljava/util/WeakHashMap;

    invoke-virtual {p1, v0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 2
    iput-boolean v1, p0, Lb/b/c/m;->S:Z

    :cond_0
    return-void
.end method

.method public final R(Lb/b/c/m$j;Landroid/view/KeyEvent;)V
    .locals 12

    iget-boolean v0, p1, Lb/b/c/m$j;->m:Z

    if-nez v0, :cond_1c

    iget-boolean v0, p0, Lb/b/c/m;->L:Z

    if-eqz v0, :cond_0

    goto/16 :goto_c

    :cond_0
    iget v0, p1, Lb/b/c/m$j;->a:I

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez v0, :cond_2

    iget-object v0, p0, Lb/b/c/m;->e:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->screenLayout:I

    and-int/lit8 v0, v0, 0xf

    const/4 v3, 0x4

    if-ne v0, v3, :cond_1

    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    return-void

    :cond_2
    invoke-virtual {p0}, Lb/b/c/m;->O()Landroid/view/Window$Callback;

    move-result-object v0

    if-eqz v0, :cond_3

    iget v3, p1, Lb/b/c/m$j;->a:I

    iget-object v4, p1, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    invoke-interface {v0, v3, v4}, Landroid/view/Window$Callback;->onMenuOpened(ILandroid/view/Menu;)Z

    move-result v0

    if-nez v0, :cond_3

    invoke-virtual {p0, p1, v1}, Lb/b/c/m;->F(Lb/b/c/m$j;Z)V

    return-void

    :cond_3
    iget-object v0, p0, Lb/b/c/m;->e:Landroid/content/Context;

    const-string v3, "window"

    invoke-virtual {v0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/WindowManager;

    if-nez v0, :cond_4

    return-void

    :cond_4
    invoke-virtual {p0, p1, p2}, Lb/b/c/m;->T(Lb/b/c/m$j;Landroid/view/KeyEvent;)Z

    move-result p2

    if-nez p2, :cond_5

    return-void

    :cond_5
    iget-object p2, p1, Lb/b/c/m$j;->e:Landroid/view/ViewGroup;

    const/4 v3, -0x2

    const/4 v4, -0x1

    if-eqz p2, :cond_7

    iget-boolean v5, p1, Lb/b/c/m$j;->o:Z

    if-eqz v5, :cond_6

    goto :goto_1

    :cond_6
    iget-object p2, p1, Lb/b/c/m$j;->g:Landroid/view/View;

    if-eqz p2, :cond_1b

    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p2

    if-eqz p2, :cond_1b

    iget p2, p2, Landroid/view/ViewGroup$LayoutParams;->width:I

    if-ne p2, v4, :cond_1b

    const/4 v5, -0x1

    goto/16 :goto_b

    :cond_7
    :goto_1
    if-nez p2, :cond_c

    .line 1
    invoke-virtual {p0}, Lb/b/c/m;->P()V

    iget-object p2, p0, Lb/b/c/m;->i:Lb/b/c/a;

    if-eqz p2, :cond_8

    .line 2
    invoke-virtual {p2}, Lb/b/c/a;->e()Landroid/content/Context;

    move-result-object p2

    goto :goto_2

    :cond_8
    const/4 p2, 0x0

    :goto_2
    if-nez p2, :cond_9

    iget-object p2, p0, Lb/b/c/m;->e:Landroid/content/Context;

    .line 3
    :cond_9
    new-instance v4, Landroid/util/TypedValue;

    invoke-direct {v4}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/res/Resources;->newTheme()Landroid/content/res/Resources$Theme;

    move-result-object v5

    invoke-virtual {p2}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    const v6, 0x7f040002

    invoke-virtual {v5, v6, v4, v1}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v6, v4, Landroid/util/TypedValue;->resourceId:I

    if-eqz v6, :cond_a

    invoke-virtual {v5, v6, v1}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    :cond_a
    const v6, 0x7f040201

    invoke-virtual {v5, v6, v4, v1}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v4, v4, Landroid/util/TypedValue;->resourceId:I

    if-eqz v4, :cond_b

    goto :goto_3

    :cond_b
    const v4, 0x7f12019e

    :goto_3
    invoke-virtual {v5, v4, v1}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    new-instance v4, Lb/b/h/c;

    invoke-direct {v4, p2, v2}, Lb/b/h/c;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v4}, Lb/b/h/c;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p2

    invoke-virtual {p2, v5}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    iput-object v4, p1, Lb/b/c/m$j;->j:Landroid/content/Context;

    sget-object p2, Lb/b/b;->j:[I

    invoke-virtual {v4, p2}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object p2

    const/16 v4, 0x54

    invoke-virtual {p2, v4, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v4

    iput v4, p1, Lb/b/c/m$j;->b:I

    invoke-virtual {p2, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v4

    iput v4, p1, Lb/b/c/m$j;->d:I

    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 4
    new-instance p2, Lb/b/c/m$i;

    iget-object v4, p1, Lb/b/c/m$j;->j:Landroid/content/Context;

    invoke-direct {p2, p0, v4}, Lb/b/c/m$i;-><init>(Lb/b/c/m;Landroid/content/Context;)V

    iput-object p2, p1, Lb/b/c/m$j;->e:Landroid/view/ViewGroup;

    const/16 p2, 0x51

    iput p2, p1, Lb/b/c/m$j;->c:I

    goto :goto_4

    .line 5
    :cond_c
    iget-boolean v4, p1, Lb/b/c/m$j;->o:Z

    if-eqz v4, :cond_d

    invoke-virtual {p2}, Landroid/view/ViewGroup;->getChildCount()I

    move-result p2

    if-lez p2, :cond_d

    iget-object p2, p1, Lb/b/c/m$j;->e:Landroid/view/ViewGroup;

    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 6
    :cond_d
    :goto_4
    iget-object p2, p1, Lb/b/c/m$j;->g:Landroid/view/View;

    if-eqz p2, :cond_e

    iput-object p2, p1, Lb/b/c/m$j;->f:Landroid/view/View;

    goto :goto_5

    :cond_e
    iget-object p2, p1, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    if-nez p2, :cond_f

    goto :goto_6

    :cond_f
    iget-object p2, p0, Lb/b/c/m;->n:Lb/b/c/m$k;

    if-nez p2, :cond_10

    new-instance p2, Lb/b/c/m$k;

    invoke-direct {p2, p0}, Lb/b/c/m$k;-><init>(Lb/b/c/m;)V

    iput-object p2, p0, Lb/b/c/m;->n:Lb/b/c/m$k;

    :cond_10
    iget-object p2, p0, Lb/b/c/m;->n:Lb/b/c/m$k;

    .line 7
    iget-object v4, p1, Lb/b/c/m$j;->i:Lb/b/h/i/e;

    if-nez v4, :cond_11

    new-instance v4, Lb/b/h/i/e;

    iget-object v5, p1, Lb/b/c/m$j;->j:Landroid/content/Context;

    const v6, 0x7f0c0010

    invoke-direct {v4, v5, v6}, Lb/b/h/i/e;-><init>(Landroid/content/Context;I)V

    iput-object v4, p1, Lb/b/c/m$j;->i:Lb/b/h/i/e;

    .line 8
    iput-object p2, v4, Lb/b/h/i/e;->f:Lb/b/h/i/m$a;

    .line 9
    iget-object p2, p1, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    .line 10
    iget-object v5, p2, Lb/b/h/i/g;->a:Landroid/content/Context;

    invoke-virtual {p2, v4, v5}, Lb/b/h/i/g;->b(Lb/b/h/i/m;Landroid/content/Context;)V

    .line 11
    :cond_11
    iget-object p2, p1, Lb/b/c/m$j;->i:Lb/b/h/i/e;

    iget-object v4, p1, Lb/b/c/m$j;->e:Landroid/view/ViewGroup;

    .line 12
    iget-object v5, p2, Lb/b/h/i/e;->e:Landroidx/appcompat/view/menu/ExpandedMenuView;

    if-nez v5, :cond_13

    iget-object v5, p2, Lb/b/h/i/e;->c:Landroid/view/LayoutInflater;

    const v6, 0x7f0c000d

    invoke-virtual {v5, v6, v4, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroidx/appcompat/view/menu/ExpandedMenuView;

    iput-object v4, p2, Lb/b/h/i/e;->e:Landroidx/appcompat/view/menu/ExpandedMenuView;

    iget-object v4, p2, Lb/b/h/i/e;->g:Lb/b/h/i/e$a;

    if-nez v4, :cond_12

    new-instance v4, Lb/b/h/i/e$a;

    invoke-direct {v4, p2}, Lb/b/h/i/e$a;-><init>(Lb/b/h/i/e;)V

    iput-object v4, p2, Lb/b/h/i/e;->g:Lb/b/h/i/e$a;

    :cond_12
    iget-object v4, p2, Lb/b/h/i/e;->e:Landroidx/appcompat/view/menu/ExpandedMenuView;

    iget-object v5, p2, Lb/b/h/i/e;->g:Lb/b/h/i/e$a;

    invoke-virtual {v4, v5}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    iget-object v4, p2, Lb/b/h/i/e;->e:Landroidx/appcompat/view/menu/ExpandedMenuView;

    invoke-virtual {v4, p2}, Landroid/widget/ListView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    :cond_13
    iget-object p2, p2, Lb/b/h/i/e;->e:Landroidx/appcompat/view/menu/ExpandedMenuView;

    .line 13
    iput-object p2, p1, Lb/b/c/m$j;->f:Landroid/view/View;

    if-eqz p2, :cond_14

    :goto_5
    const/4 p2, 0x1

    goto :goto_7

    :cond_14
    :goto_6
    const/4 p2, 0x0

    :goto_7
    if-eqz p2, :cond_1c

    .line 14
    iget-object p2, p1, Lb/b/c/m$j;->f:Landroid/view/View;

    if-nez p2, :cond_15

    goto :goto_9

    :cond_15
    iget-object p2, p1, Lb/b/c/m$j;->g:Landroid/view/View;

    if-eqz p2, :cond_16

    goto :goto_8

    :cond_16
    iget-object p2, p1, Lb/b/c/m$j;->i:Lb/b/h/i/e;

    invoke-virtual {p2}, Lb/b/h/i/e;->b()Landroid/widget/ListAdapter;

    move-result-object p2

    check-cast p2, Lb/b/h/i/e$a;

    invoke-virtual {p2}, Lb/b/h/i/e$a;->getCount()I

    move-result p2

    if-lez p2, :cond_17

    :goto_8
    const/4 p2, 0x1

    goto :goto_a

    :cond_17
    :goto_9
    const/4 p2, 0x0

    :goto_a
    if-nez p2, :cond_18

    goto :goto_c

    .line 15
    :cond_18
    iget-object p2, p1, Lb/b/c/m$j;->f:Landroid/view/View;

    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p2

    if-nez p2, :cond_19

    new-instance p2, Landroid/view/ViewGroup$LayoutParams;

    invoke-direct {p2, v3, v3}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    :cond_19
    iget v4, p1, Lb/b/c/m$j;->b:I

    iget-object v5, p1, Lb/b/c/m$j;->e:Landroid/view/ViewGroup;

    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->setBackgroundResource(I)V

    iget-object v4, p1, Lb/b/c/m$j;->f:Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v4

    instance-of v5, v4, Landroid/view/ViewGroup;

    if-eqz v5, :cond_1a

    check-cast v4, Landroid/view/ViewGroup;

    iget-object v5, p1, Lb/b/c/m$j;->f:Landroid/view/View;

    invoke-virtual {v4, v5}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_1a
    iget-object v4, p1, Lb/b/c/m$j;->e:Landroid/view/ViewGroup;

    iget-object v5, p1, Lb/b/c/m$j;->f:Landroid/view/View;

    invoke-virtual {v4, v5, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    iget-object p2, p1, Lb/b/c/m$j;->f:Landroid/view/View;

    invoke-virtual {p2}, Landroid/view/View;->hasFocus()Z

    move-result p2

    if-nez p2, :cond_1b

    iget-object p2, p1, Lb/b/c/m$j;->f:Landroid/view/View;

    invoke-virtual {p2}, Landroid/view/View;->requestFocus()Z

    :cond_1b
    const/4 v5, -0x2

    :goto_b
    iput-boolean v2, p1, Lb/b/c/m$j;->l:Z

    new-instance p2, Landroid/view/WindowManager$LayoutParams;

    const/4 v6, -0x2

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/16 v9, 0x3ea

    const/high16 v10, 0x820000

    const/4 v11, -0x3

    move-object v4, p2

    invoke-direct/range {v4 .. v11}, Landroid/view/WindowManager$LayoutParams;-><init>(IIIIIII)V

    iget v2, p1, Lb/b/c/m$j;->c:I

    iput v2, p2, Landroid/view/WindowManager$LayoutParams;->gravity:I

    iget v2, p1, Lb/b/c/m$j;->d:I

    iput v2, p2, Landroid/view/WindowManager$LayoutParams;->windowAnimations:I

    iget-object v2, p1, Lb/b/c/m$j;->e:Landroid/view/ViewGroup;

    invoke-interface {v0, v2, p2}, Landroid/view/WindowManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    iput-boolean v1, p1, Lb/b/c/m$j;->m:Z

    :cond_1c
    :goto_c
    return-void
.end method

.method public final S(Lb/b/c/m$j;ILandroid/view/KeyEvent;I)Z
    .locals 2

    invoke-virtual {p3}, Landroid/view/KeyEvent;->isSystem()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return v1

    :cond_0
    iget-boolean v0, p1, Lb/b/c/m$j;->k:Z

    if-nez v0, :cond_1

    invoke-virtual {p0, p1, p3}, Lb/b/c/m;->T(Lb/b/c/m$j;Landroid/view/KeyEvent;)Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_1
    iget-object v0, p1, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    if-eqz v0, :cond_2

    invoke-virtual {v0, p2, p3, p4}, Lb/b/h/i/g;->performShortcut(ILandroid/view/KeyEvent;I)Z

    move-result v1

    :cond_2
    if-eqz v1, :cond_3

    const/4 p2, 0x1

    and-int/lit8 p3, p4, 0x1

    if-nez p3, :cond_3

    iget-object p3, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    if-nez p3, :cond_3

    invoke-virtual {p0, p1, p2}, Lb/b/c/m;->F(Lb/b/c/m$j;Z)V

    :cond_3
    return v1
.end method

.method public final T(Lb/b/c/m$j;Landroid/view/KeyEvent;)Z
    .locals 11

    iget-boolean v0, p0, Lb/b/c/m;->L:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return v1

    :cond_0
    iget-boolean v0, p1, Lb/b/c/m$j;->k:Z

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    return v2

    :cond_1
    iget-object v0, p0, Lb/b/c/m;->G:Lb/b/c/m$j;

    if-eqz v0, :cond_2

    if-eq v0, p1, :cond_2

    invoke-virtual {p0, v0, v1}, Lb/b/c/m;->F(Lb/b/c/m$j;Z)V

    :cond_2
    invoke-virtual {p0}, Lb/b/c/m;->O()Landroid/view/Window$Callback;

    move-result-object v0

    if-eqz v0, :cond_3

    iget v3, p1, Lb/b/c/m$j;->a:I

    invoke-interface {v0, v3}, Landroid/view/Window$Callback;->onCreatePanelView(I)Landroid/view/View;

    move-result-object v3

    iput-object v3, p1, Lb/b/c/m$j;->g:Landroid/view/View;

    :cond_3
    iget v3, p1, Lb/b/c/m$j;->a:I

    const/16 v4, 0x6c

    if-eqz v3, :cond_5

    if-ne v3, v4, :cond_4

    goto :goto_0

    :cond_4
    const/4 v3, 0x0

    goto :goto_1

    :cond_5
    :goto_0
    const/4 v3, 0x1

    :goto_1
    if-eqz v3, :cond_6

    iget-object v5, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    if-eqz v5, :cond_6

    invoke-interface {v5}, Lb/b/i/c0;->f()V

    :cond_6
    iget-object v5, p1, Lb/b/c/m$j;->g:Landroid/view/View;

    if-nez v5, :cond_19

    if-eqz v3, :cond_7

    .line 1
    iget-object v5, p0, Lb/b/c/m;->i:Lb/b/c/a;

    .line 2
    instance-of v5, v5, Lb/b/c/t;

    if-nez v5, :cond_19

    :cond_7
    iget-object v5, p1, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    const/4 v6, 0x0

    if-eqz v5, :cond_8

    iget-boolean v7, p1, Lb/b/c/m$j;->p:Z

    if-eqz v7, :cond_13

    :cond_8
    if-nez v5, :cond_e

    .line 3
    iget-object v5, p0, Lb/b/c/m;->e:Landroid/content/Context;

    iget v7, p1, Lb/b/c/m$j;->a:I

    if-eqz v7, :cond_9

    if-ne v7, v4, :cond_d

    :cond_9
    iget-object v4, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    if-eqz v4, :cond_d

    new-instance v4, Landroid/util/TypedValue;

    invoke-direct {v4}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {v5}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v7

    const v8, 0x7f040009

    invoke-virtual {v7, v8, v4, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v8, v4, Landroid/util/TypedValue;->resourceId:I

    const v9, 0x7f04000a

    if-eqz v8, :cond_a

    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    invoke-virtual {v8}, Landroid/content/res/Resources;->newTheme()Landroid/content/res/Resources$Theme;

    move-result-object v8

    invoke-virtual {v8, v7}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    iget v10, v4, Landroid/util/TypedValue;->resourceId:I

    invoke-virtual {v8, v10, v2}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    invoke-virtual {v8, v9, v4, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    goto :goto_2

    :cond_a
    invoke-virtual {v7, v9, v4, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    move-object v8, v6

    :goto_2
    iget v9, v4, Landroid/util/TypedValue;->resourceId:I

    if-eqz v9, :cond_c

    if-nez v8, :cond_b

    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    invoke-virtual {v8}, Landroid/content/res/Resources;->newTheme()Landroid/content/res/Resources$Theme;

    move-result-object v8

    invoke-virtual {v8, v7}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    :cond_b
    iget v4, v4, Landroid/util/TypedValue;->resourceId:I

    invoke-virtual {v8, v4, v2}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    :cond_c
    if-eqz v8, :cond_d

    new-instance v4, Lb/b/h/c;

    invoke-direct {v4, v5, v1}, Lb/b/h/c;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v4}, Lb/b/h/c;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v5

    invoke-virtual {v5, v8}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    move-object v5, v4

    :cond_d
    new-instance v4, Lb/b/h/i/g;

    invoke-direct {v4, v5}, Lb/b/h/i/g;-><init>(Landroid/content/Context;)V

    .line 4
    iput-object p0, v4, Lb/b/h/i/g;->e:Lb/b/h/i/g$a;

    .line 5
    invoke-virtual {p1, v4}, Lb/b/c/m$j;->a(Lb/b/h/i/g;)V

    .line 6
    iget-object v4, p1, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    if-nez v4, :cond_e

    return v1

    :cond_e
    if-eqz v3, :cond_10

    iget-object v4, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    if-eqz v4, :cond_10

    iget-object v5, p0, Lb/b/c/m;->m:Lb/b/c/m$c;

    if-nez v5, :cond_f

    new-instance v5, Lb/b/c/m$c;

    invoke-direct {v5, p0}, Lb/b/c/m$c;-><init>(Lb/b/c/m;)V

    iput-object v5, p0, Lb/b/c/m;->m:Lb/b/c/m$c;

    :cond_f
    iget-object v5, p1, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    iget-object v7, p0, Lb/b/c/m;->m:Lb/b/c/m$c;

    invoke-interface {v4, v5, v7}, Lb/b/i/c0;->a(Landroid/view/Menu;Lb/b/h/i/m$a;)V

    :cond_10
    iget-object v4, p1, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    invoke-virtual {v4}, Lb/b/h/i/g;->z()V

    iget v4, p1, Lb/b/c/m$j;->a:I

    iget-object v5, p1, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    invoke-interface {v0, v4, v5}, Landroid/view/Window$Callback;->onCreatePanelMenu(ILandroid/view/Menu;)Z

    move-result v4

    if-nez v4, :cond_12

    invoke-virtual {p1, v6}, Lb/b/c/m$j;->a(Lb/b/h/i/g;)V

    if-eqz v3, :cond_11

    iget-object p1, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    if-eqz p1, :cond_11

    iget-object p2, p0, Lb/b/c/m;->m:Lb/b/c/m$c;

    invoke-interface {p1, v6, p2}, Lb/b/i/c0;->a(Landroid/view/Menu;Lb/b/h/i/m$a;)V

    :cond_11
    return v1

    :cond_12
    iput-boolean v1, p1, Lb/b/c/m$j;->p:Z

    :cond_13
    iget-object v4, p1, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    invoke-virtual {v4}, Lb/b/h/i/g;->z()V

    iget-object v4, p1, Lb/b/c/m$j;->q:Landroid/os/Bundle;

    if-eqz v4, :cond_14

    iget-object v5, p1, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    invoke-virtual {v5, v4}, Lb/b/h/i/g;->v(Landroid/os/Bundle;)V

    iput-object v6, p1, Lb/b/c/m$j;->q:Landroid/os/Bundle;

    :cond_14
    iget-object v4, p1, Lb/b/c/m$j;->g:Landroid/view/View;

    iget-object v5, p1, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    invoke-interface {v0, v1, v4, v5}, Landroid/view/Window$Callback;->onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z

    move-result v0

    if-nez v0, :cond_16

    if-eqz v3, :cond_15

    iget-object p2, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    if-eqz p2, :cond_15

    iget-object v0, p0, Lb/b/c/m;->m:Lb/b/c/m$c;

    invoke-interface {p2, v6, v0}, Lb/b/i/c0;->a(Landroid/view/Menu;Lb/b/h/i/m$a;)V

    :cond_15
    iget-object p1, p1, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    invoke-virtual {p1}, Lb/b/h/i/g;->y()V

    return v1

    :cond_16
    if-eqz p2, :cond_17

    invoke-virtual {p2}, Landroid/view/KeyEvent;->getDeviceId()I

    move-result p2

    goto :goto_3

    :cond_17
    const/4 p2, -0x1

    :goto_3
    invoke-static {p2}, Landroid/view/KeyCharacterMap;->load(I)Landroid/view/KeyCharacterMap;

    move-result-object p2

    invoke-virtual {p2}, Landroid/view/KeyCharacterMap;->getKeyboardType()I

    move-result p2

    if-eq p2, v2, :cond_18

    const/4 p2, 0x1

    goto :goto_4

    :cond_18
    const/4 p2, 0x0

    :goto_4
    iput-boolean p2, p1, Lb/b/c/m$j;->n:Z

    iget-object v0, p1, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    invoke-virtual {v0, p2}, Lb/b/h/i/g;->setQwertyMode(Z)V

    iget-object p2, p1, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    invoke-virtual {p2}, Lb/b/h/i/g;->y()V

    :cond_19
    iput-boolean v2, p1, Lb/b/c/m$j;->k:Z

    iput-boolean v1, p1, Lb/b/c/m$j;->l:Z

    iput-object p1, p0, Lb/b/c/m;->G:Lb/b/c/m$j;

    return v2
.end method

.method public final U()Z
    .locals 2

    iget-boolean v0, p0, Lb/b/c/m;->t:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lb/b/c/m;->u:Landroid/view/ViewGroup;

    if-eqz v0, :cond_0

    .line 1
    sget-object v1, Lb/h/j/m;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v0}, Landroid/view/View;->isLaidOut()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final V()V
    .locals 2

    iget-boolean v0, p0, Lb/b/c/m;->t:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Landroid/util/AndroidRuntimeException;

    const-string v1, "Window feature must be requested before adding content"

    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public W(I)I
    .locals 8

    iget-object v0, p0, Lb/b/c/m;->p:Landroidx/appcompat/widget/ActionBarContextView;

    const/4 v1, 0x0

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    instance-of v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz v0, :cond_9

    iget-object v0, p0, Lb/b/c/m;->p:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    iget-object v2, p0, Lb/b/c/m;->p:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v2}, Landroid/view/ViewGroup;->isShown()Z

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_7

    iget-object v2, p0, Lb/b/c/m;->W:Landroid/graphics/Rect;

    if-nez v2, :cond_0

    new-instance v2, Landroid/graphics/Rect;

    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    iput-object v2, p0, Lb/b/c/m;->W:Landroid/graphics/Rect;

    new-instance v2, Landroid/graphics/Rect;

    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    iput-object v2, p0, Lb/b/c/m;->X:Landroid/graphics/Rect;

    :cond_0
    iget-object v2, p0, Lb/b/c/m;->W:Landroid/graphics/Rect;

    iget-object v4, p0, Lb/b/c/m;->X:Landroid/graphics/Rect;

    invoke-virtual {v2, v1, p1, v1, v1}, Landroid/graphics/Rect;->set(IIII)V

    iget-object v5, p0, Lb/b/c/m;->u:Landroid/view/ViewGroup;

    invoke-static {v5, v2, v4}, Lb/b/i/d1;->a(Landroid/view/View;Landroid/graphics/Rect;Landroid/graphics/Rect;)V

    iget v2, v4, Landroid/graphics/Rect;->top:I

    if-nez v2, :cond_1

    move v2, p1

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    iget v4, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    if-eq v4, v2, :cond_4

    iput p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget-object v2, p0, Lb/b/c/m;->w:Landroid/view/View;

    if-nez v2, :cond_2

    new-instance v2, Landroid/view/View;

    iget-object v4, p0, Lb/b/c/m;->e:Landroid/content/Context;

    invoke-direct {v2, v4}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    iput-object v2, p0, Lb/b/c/m;->w:Landroid/view/View;

    iget-object v4, p0, Lb/b/c/m;->e:Landroid/content/Context;

    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    const v5, 0x7f060007

    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getColor(I)I

    move-result v4

    invoke-virtual {v2, v4}, Landroid/view/View;->setBackgroundColor(I)V

    iget-object v2, p0, Lb/b/c/m;->u:Landroid/view/ViewGroup;

    iget-object v4, p0, Lb/b/c/m;->w:Landroid/view/View;

    new-instance v5, Landroid/view/ViewGroup$LayoutParams;

    const/4 v6, -0x1

    invoke-direct {v5, v6, p1}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v4, v6, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v2

    iget v4, v2, Landroid/view/ViewGroup$LayoutParams;->height:I

    if-eq v4, p1, :cond_3

    iput p1, v2, Landroid/view/ViewGroup$LayoutParams;->height:I

    iget-object v4, p0, Lb/b/c/m;->w:Landroid/view/View;

    invoke-virtual {v4, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_3
    :goto_1
    const/4 v2, 0x1

    goto :goto_2

    :cond_4
    const/4 v2, 0x0

    :goto_2
    iget-object v4, p0, Lb/b/c/m;->w:Landroid/view/View;

    if-eqz v4, :cond_5

    goto :goto_3

    :cond_5
    const/4 v3, 0x0

    :goto_3
    iget-boolean v4, p0, Lb/b/c/m;->B:Z

    if-nez v4, :cond_6

    if-eqz v3, :cond_6

    const/4 p1, 0x0

    :cond_6
    move v7, v3

    move v3, v2

    move v2, v7

    goto :goto_4

    :cond_7
    iget v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    if-eqz v2, :cond_8

    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    const/4 v2, 0x0

    goto :goto_4

    :cond_8
    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_4
    if-eqz v3, :cond_a

    iget-object v3, p0, Lb/b/c/m;->p:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v3, v0}, Landroid/view/ViewGroup;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_5

    :cond_9
    const/4 v2, 0x0

    :cond_a
    :goto_5
    iget-object v0, p0, Lb/b/c/m;->w:Landroid/view/View;

    if-eqz v0, :cond_c

    if-eqz v2, :cond_b

    goto :goto_6

    :cond_b
    const/16 v1, 0x8

    :goto_6
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    :cond_c
    return p1
.end method

.method public a(Lb/b/h/i/g;Landroid/view/MenuItem;)Z
    .locals 2

    invoke-virtual {p0}, Lb/b/c/m;->O()Landroid/view/Window$Callback;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-boolean v1, p0, Lb/b/c/m;->L:Z

    if-nez v1, :cond_0

    invoke-virtual {p1}, Lb/b/h/i/g;->k()Lb/b/h/i/g;

    move-result-object p1

    invoke-virtual {p0, p1}, Lb/b/c/m;->L(Landroid/view/Menu;)Lb/b/c/m$j;

    move-result-object p1

    if-eqz p1, :cond_0

    iget p1, p1, Lb/b/c/m$j;->a:I

    invoke-interface {v0, p1, p2}, Landroid/view/Window$Callback;->onMenuItemSelected(ILandroid/view/MenuItem;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public b(Lb/b/h/i/g;)V
    .locals 5

    .line 1
    iget-object p1, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eqz p1, :cond_3

    invoke-interface {p1}, Lb/b/i/c0;->g()Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, p0, Lb/b/c/m;->e:Landroid/content/Context;

    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->hasPermanentMenuKey()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    invoke-interface {p1}, Lb/b/i/c0;->b()Z

    move-result p1

    if-eqz p1, :cond_3

    :cond_0
    invoke-virtual {p0}, Lb/b/c/m;->O()Landroid/view/Window$Callback;

    move-result-object p1

    iget-object v2, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    invoke-interface {v2}, Lb/b/i/c0;->c()Z

    move-result v2

    const/16 v3, 0x6c

    if-eqz v2, :cond_1

    iget-object v0, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    invoke-interface {v0}, Lb/b/i/c0;->d()Z

    iget-boolean v0, p0, Lb/b/c/m;->L:Z

    if-nez v0, :cond_4

    invoke-virtual {p0, v1}, Lb/b/c/m;->N(I)Lb/b/c/m$j;

    move-result-object v0

    iget-object v0, v0, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    invoke-interface {p1, v3, v0}, Landroid/view/Window$Callback;->onPanelClosed(ILandroid/view/Menu;)V

    goto :goto_0

    :cond_1
    if-eqz p1, :cond_4

    iget-boolean v2, p0, Lb/b/c/m;->L:Z

    if-nez v2, :cond_4

    iget-boolean v2, p0, Lb/b/c/m;->S:Z

    if-eqz v2, :cond_2

    iget v2, p0, Lb/b/c/m;->T:I

    and-int/2addr v0, v2

    if-eqz v0, :cond_2

    iget-object v0, p0, Lb/b/c/m;->f:Landroid/view/Window;

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    iget-object v2, p0, Lb/b/c/m;->U:Ljava/lang/Runnable;

    invoke-virtual {v0, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    iget-object v0, p0, Lb/b/c/m;->U:Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    :cond_2
    invoke-virtual {p0, v1}, Lb/b/c/m;->N(I)Lb/b/c/m$j;

    move-result-object v0

    iget-object v2, v0, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    if-eqz v2, :cond_4

    iget-boolean v4, v0, Lb/b/c/m$j;->p:Z

    if-nez v4, :cond_4

    iget-object v4, v0, Lb/b/c/m$j;->g:Landroid/view/View;

    invoke-interface {p1, v1, v4, v2}, Landroid/view/Window$Callback;->onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z

    move-result v1

    if-eqz v1, :cond_4

    iget-object v0, v0, Lb/b/c/m$j;->h:Lb/b/h/i/g;

    invoke-interface {p1, v3, v0}, Landroid/view/Window$Callback;->onMenuOpened(ILandroid/view/Menu;)Z

    iget-object p1, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    invoke-interface {p1}, Lb/b/i/c0;->e()Z

    goto :goto_0

    :cond_3
    invoke-virtual {p0, v1}, Lb/b/c/m;->N(I)Lb/b/c/m$j;

    move-result-object p1

    iput-boolean v0, p1, Lb/b/c/m$j;->o:Z

    invoke-virtual {p0, p1, v1}, Lb/b/c/m;->F(Lb/b/c/m$j;Z)V

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lb/b/c/m;->R(Lb/b/c/m$j;Landroid/view/KeyEvent;)V

    :cond_4
    :goto_0
    return-void
.end method

.method public c(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 2

    invoke-virtual {p0}, Lb/b/c/m;->J()V

    iget-object v0, p0, Lb/b/c/m;->u:Landroid/view/ViewGroup;

    const v1, 0x1020002

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0, p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    iget-object p1, p0, Lb/b/c/m;->g:Lb/b/c/m$e;

    .line 1
    iget-object p1, p1, Lb/b/h/h;->b:Landroid/view/Window$Callback;

    .line 2
    invoke-interface {p1}, Landroid/view/Window$Callback;->onContentChanged()V

    return-void
.end method

.method public d(Landroid/content/Context;)V
    .locals 0

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Lb/b/c/m;->B(Z)Z

    const/4 p1, 0x1

    iput-boolean p1, p0, Lb/b/c/m;->I:Z

    return-void
.end method

.method public e(I)Landroid/view/View;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroid/view/View;",
            ">(I)TT;"
        }
    .end annotation

    invoke-virtual {p0}, Lb/b/c/m;->J()V

    iget-object v0, p0, Lb/b/c/m;->f:Landroid/view/Window;

    invoke-virtual {v0, p1}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public f()I
    .locals 1

    iget v0, p0, Lb/b/c/m;->M:I

    return v0
.end method

.method public g()Landroid/view/MenuInflater;
    .locals 2

    iget-object v0, p0, Lb/b/c/m;->j:Landroid/view/MenuInflater;

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lb/b/c/m;->P()V

    new-instance v0, Lb/b/h/f;

    iget-object v1, p0, Lb/b/c/m;->i:Lb/b/c/a;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lb/b/c/a;->e()Landroid/content/Context;

    move-result-object v1

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lb/b/c/m;->e:Landroid/content/Context;

    :goto_0
    invoke-direct {v0, v1}, Lb/b/h/f;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lb/b/c/m;->j:Landroid/view/MenuInflater;

    :cond_1
    iget-object v0, p0, Lb/b/c/m;->j:Landroid/view/MenuInflater;

    return-object v0
.end method

.method public h()Lb/b/c/a;
    .locals 1

    invoke-virtual {p0}, Lb/b/c/m;->P()V

    iget-object v0, p0, Lb/b/c/m;->i:Lb/b/c/a;

    return-object v0
.end method

.method public i()V
    .locals 2

    iget-object v0, p0, Lb/b/c/m;->e:Landroid/content/Context;

    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/LayoutInflater;->getFactory()Landroid/view/LayoutInflater$Factory;

    move-result-object v1

    if-nez v1, :cond_0

    invoke-static {v0, p0}, Lb/h/b/f;->N(Landroid/view/LayoutInflater;Landroid/view/LayoutInflater$Factory2;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Landroid/view/LayoutInflater;->getFactory2()Landroid/view/LayoutInflater$Factory2;

    move-result-object v0

    instance-of v0, v0, Lb/b/c/m;

    if-nez v0, :cond_1

    const-string v0, "AppCompatDelegate"

    const-string v1, "The Activity\'s LayoutInflater already has a Factory installed so we can not install AppCompat\'s"

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    :goto_0
    return-void
.end method

.method public j()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb/b/c/m;->P()V

    iget-object v0, p0, Lb/b/c/m;->i:Lb/b/c/a;

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lb/b/c/a;->f()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lb/b/c/m;->Q(I)V

    return-void
.end method

.method public k(Landroid/content/res/Configuration;)V
    .locals 3

    iget-boolean v0, p0, Lb/b/c/m;->z:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lb/b/c/m;->t:Z

    if-eqz v0, :cond_0

    .line 1
    invoke-virtual {p0}, Lb/b/c/m;->P()V

    iget-object v0, p0, Lb/b/c/m;->i:Lb/b/c/a;

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0, p1}, Lb/b/c/a;->g(Landroid/content/res/Configuration;)V

    :cond_0
    invoke-static {}, Lb/b/i/j;->a()Lb/b/i/j;

    move-result-object p1

    iget-object v0, p0, Lb/b/c/m;->e:Landroid/content/Context;

    .line 3
    monitor-enter p1

    :try_start_0
    iget-object v1, p1, Lb/b/i/j;->a:Lb/b/i/n0;

    .line 4
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v2, v1, Lb/b/i/n0;->d:Ljava/util/WeakHashMap;

    invoke-virtual {v2, v0}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb/e/e;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lb/e/e;->b()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_1
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 5
    monitor-exit p1

    const/4 p1, 0x0

    .line 6
    invoke-virtual {p0, p1}, Lb/b/c/m;->B(Z)Z

    return-void

    :catchall_0
    move-exception v0

    .line 7
    :try_start_3
    monitor-exit v1

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception v0

    monitor-exit p1

    throw v0
.end method

.method public l(Landroid/os/Bundle;)V
    .locals 3

    const/4 p1, 0x1

    iput-boolean p1, p0, Lb/b/c/m;->I:Z

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lb/b/c/m;->B(Z)Z

    invoke-virtual {p0}, Lb/b/c/m;->K()V

    iget-object v0, p0, Lb/b/c/m;->d:Ljava/lang/Object;

    instance-of v1, v0, Landroid/app/Activity;

    if-eqz v1, :cond_1

    const/4 v1, 0x0

    :try_start_0
    check-cast v0, Landroid/app/Activity;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1

    .line 1
    :try_start_1
    invoke-virtual {v0}, Landroid/app/Activity;->getComponentName()Landroid/content/ComponentName;

    move-result-object v2

    invoke-static {v0, v2}, Lb/h/b/f;->x(Landroid/content/Context;Landroid/content/ComponentName;)Ljava/lang/String;

    move-result-object v1
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    :catch_0
    move-exception v0

    :try_start_2
    new-instance v2, Ljava/lang/IllegalArgumentException;

    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    throw v2
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_1

    :catch_1
    nop

    :goto_0
    if-eqz v1, :cond_1

    .line 2
    iget-object v0, p0, Lb/b/c/m;->i:Lb/b/c/a;

    if-nez v0, :cond_0

    .line 3
    iput-boolean p1, p0, Lb/b/c/m;->V:Z

    goto :goto_1

    :cond_0
    invoke-virtual {v0, p1}, Lb/b/c/a;->l(Z)V

    :cond_1
    :goto_1
    iput-boolean p1, p0, Lb/b/c/m;->J:Z

    return-void
.end method

.method public m()V
    .locals 2

    .line 1
    sget-object v0, Lb/b/c/l;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-static {p0}, Lb/b/c/l;->s(Lb/b/c/l;)V

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    iget-boolean v0, p0, Lb/b/c/m;->S:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lb/b/c/m;->f:Landroid/view/Window;

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    iget-object v1, p0, Lb/b/c/m;->U:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, p0, Lb/b/c/m;->K:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Lb/b/c/m;->L:Z

    iget-object v0, p0, Lb/b/c/m;->i:Lb/b/c/a;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lb/b/c/a;->h()V

    .line 3
    :cond_1
    iget-object v0, p0, Lb/b/c/m;->Q:Lb/b/c/m$g;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lb/b/c/m$g;->a()V

    :cond_2
    iget-object v0, p0, Lb/b/c/m;->R:Lb/b/c/m$g;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lb/b/c/m$g;->a()V

    :cond_3
    return-void

    :catchall_0
    move-exception v1

    .line 4
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method public n(Landroid/os/Bundle;)V
    .locals 0

    invoke-virtual {p0}, Lb/b/c/m;->J()V

    return-void
.end method

.method public o()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lb/b/c/m;->P()V

    iget-object v0, p0, Lb/b/c/m;->i:Lb/b/c/a;

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    .line 2
    invoke-virtual {v0, v1}, Lb/b/c/a;->o(Z)V

    :cond_0
    return-void
.end method

.method public final onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 11

    .line 1
    iget-object v0, p0, Lb/b/c/m;->Y:Landroidx/appcompat/app/AppCompatViewInflater;

    const/4 v1, 0x0

    if-nez v0, :cond_2

    iget-object v0, p0, Lb/b/c/m;->e:Landroid/content/Context;

    sget-object v2, Lb/b/b;->j:[I

    invoke-virtual {v0, v2}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object v0

    const/16 v2, 0x72

    invoke-virtual {v0, v2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    const-class v2, Landroidx/appcompat/app/AppCompatViewInflater;

    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    new-array v3, v1, [Ljava/lang/Class;

    invoke-virtual {v2, v3}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v2

    new-array v3, v1, [Ljava/lang/Object;

    invoke-virtual {v2, v3}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/appcompat/app/AppCompatViewInflater;

    iput-object v2, p0, Lb/b/c/m;->Y:Landroidx/appcompat/app/AppCompatViewInflater;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Failed to instantiate custom view inflater "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ". Falling back to default."

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v3, "AppCompatDelegate"

    invoke-static {v3, v0, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    new-instance v0, Landroidx/appcompat/app/AppCompatViewInflater;

    invoke-direct {v0}, Landroidx/appcompat/app/AppCompatViewInflater;-><init>()V

    goto :goto_1

    :cond_1
    :goto_0
    new-instance v0, Landroidx/appcompat/app/AppCompatViewInflater;

    invoke-direct {v0}, Landroidx/appcompat/app/AppCompatViewInflater;-><init>()V

    :goto_1
    iput-object v0, p0, Lb/b/c/m;->Y:Landroidx/appcompat/app/AppCompatViewInflater;

    :cond_2
    :goto_2
    sget-boolean v0, Lb/b/c/m;->a0:Z

    if-eqz v0, :cond_8

    instance-of v0, p4, Lorg/xmlpull/v1/XmlPullParser;

    const/4 v2, 0x1

    if-eqz v0, :cond_3

    move-object v0, p4

    check-cast v0, Lorg/xmlpull/v1/XmlPullParser;

    invoke-interface {v0}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    move-result v0

    if-le v0, v2, :cond_7

    goto :goto_4

    :cond_3
    move-object v0, p1

    check-cast v0, Landroid/view/ViewParent;

    if-nez v0, :cond_4

    goto :goto_5

    .line 2
    :cond_4
    iget-object v3, p0, Lb/b/c/m;->f:Landroid/view/Window;

    invoke-virtual {v3}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v3

    :goto_3
    if-nez v0, :cond_5

    :goto_4
    const/4 v1, 0x1

    goto :goto_5

    :cond_5
    if-eq v0, v3, :cond_7

    instance-of v4, v0, Landroid/view/View;

    if-eqz v4, :cond_7

    move-object v4, v0

    check-cast v4, Landroid/view/View;

    .line 3
    sget-object v5, Lb/h/j/m;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v4}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v4

    if-eqz v4, :cond_6

    goto :goto_5

    .line 4
    :cond_6
    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    goto :goto_3

    :cond_7
    :goto_5
    move v7, v1

    goto :goto_6

    :cond_8
    const/4 v7, 0x0

    .line 5
    :goto_6
    iget-object v2, p0, Lb/b/c/m;->Y:Landroidx/appcompat/app/AppCompatViewInflater;

    sget-boolean v8, Lb/b/c/m;->a0:Z

    const/4 v9, 0x1

    invoke-static {}, Lb/b/i/c1;->a()Z

    move-result v10

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    move-object v6, p4

    invoke-virtual/range {v2 .. v10}, Landroidx/appcompat/app/AppCompatViewInflater;->createView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;ZZZZ)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0, p1, p2, p3}, Lb/b/c/m;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public p(Landroid/os/Bundle;)V
    .locals 2

    iget p1, p0, Lb/b/c/m;->M:I

    const/16 v0, -0x64

    if-eq p1, v0, :cond_0

    sget-object p1, Lb/b/c/m;->Z:Ljava/util/Map;

    iget-object v0, p0, Lb/b/c/m;->d:Ljava/lang/Object;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    iget v1, p0, Lb/b/c/m;->M:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    check-cast p1, Lb/e/h;

    invoke-virtual {p1, v0, v1}, Lb/e/h;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public q()V
    .locals 3

    const/4 v0, 0x1

    iput-boolean v0, p0, Lb/b/c/m;->K:Z

    invoke-virtual {p0}, Lb/b/c/m;->A()Z

    .line 1
    sget-object v0, Lb/b/c/l;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-static {p0}, Lb/b/c/l;->s(Lb/b/c/l;)V

    sget-object v1, Lb/b/c/l;->b:Lb/e/c;

    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Lb/e/c;->add(Ljava/lang/Object;)Z

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public r()V
    .locals 2

    const/4 v0, 0x0

    iput-boolean v0, p0, Lb/b/c/m;->K:Z

    .line 1
    sget-object v1, Lb/b/c/l;->c:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    invoke-static {p0}, Lb/b/c/l;->s(Lb/b/c/l;)V

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    invoke-virtual {p0}, Lb/b/c/m;->P()V

    iget-object v1, p0, Lb/b/c/m;->i:Lb/b/c/a;

    if-eqz v1, :cond_0

    .line 3
    invoke-virtual {v1, v0}, Lb/b/c/a;->o(Z)V

    :cond_0
    iget-object v0, p0, Lb/b/c/m;->d:Ljava/lang/Object;

    instance-of v0, v0, Landroid/app/Dialog;

    if-eqz v0, :cond_2

    .line 4
    iget-object v0, p0, Lb/b/c/m;->Q:Lb/b/c/m$g;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lb/b/c/m$g;->a()V

    :cond_1
    iget-object v0, p0, Lb/b/c/m;->R:Lb/b/c/m$g;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lb/b/c/m$g;->a()V

    :cond_2
    return-void

    :catchall_0
    move-exception v0

    .line 5
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public t(I)Z
    .locals 5

    const-string v0, "AppCompatDelegate"

    const/16 v1, 0x8

    const/16 v2, 0x6d

    const/16 v3, 0x6c

    if-ne p1, v1, :cond_0

    const-string p1, "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature."

    .line 1
    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    const/16 p1, 0x6c

    goto :goto_0

    :cond_0
    const/16 v1, 0x9

    if-ne p1, v1, :cond_1

    const-string p1, "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature."

    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    const/16 p1, 0x6d

    .line 2
    :cond_1
    :goto_0
    iget-boolean v0, p0, Lb/b/c/m;->D:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    if-ne p1, v3, :cond_2

    return v1

    :cond_2
    iget-boolean v0, p0, Lb/b/c/m;->z:Z

    const/4 v4, 0x1

    if-eqz v0, :cond_3

    if-ne p1, v4, :cond_3

    iput-boolean v1, p0, Lb/b/c/m;->z:Z

    :cond_3
    if-eq p1, v4, :cond_9

    const/4 v0, 0x2

    if-eq p1, v0, :cond_8

    const/4 v0, 0x5

    if-eq p1, v0, :cond_7

    const/16 v0, 0xa

    if-eq p1, v0, :cond_6

    if-eq p1, v3, :cond_5

    if-eq p1, v2, :cond_4

    iget-object v0, p0, Lb/b/c/m;->f:Landroid/view/Window;

    invoke-virtual {v0, p1}, Landroid/view/Window;->requestFeature(I)Z

    move-result p1

    return p1

    :cond_4
    invoke-virtual {p0}, Lb/b/c/m;->V()V

    iput-boolean v4, p0, Lb/b/c/m;->A:Z

    return v4

    :cond_5
    invoke-virtual {p0}, Lb/b/c/m;->V()V

    iput-boolean v4, p0, Lb/b/c/m;->z:Z

    return v4

    :cond_6
    invoke-virtual {p0}, Lb/b/c/m;->V()V

    iput-boolean v4, p0, Lb/b/c/m;->B:Z

    return v4

    :cond_7
    invoke-virtual {p0}, Lb/b/c/m;->V()V

    iput-boolean v4, p0, Lb/b/c/m;->y:Z

    return v4

    :cond_8
    invoke-virtual {p0}, Lb/b/c/m;->V()V

    iput-boolean v4, p0, Lb/b/c/m;->x:Z

    return v4

    :cond_9
    invoke-virtual {p0}, Lb/b/c/m;->V()V

    iput-boolean v4, p0, Lb/b/c/m;->D:Z

    return v4
.end method

.method public u(I)V
    .locals 2

    invoke-virtual {p0}, Lb/b/c/m;->J()V

    iget-object v0, p0, Lb/b/c/m;->u:Landroid/view/ViewGroup;

    const v1, 0x1020002

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    iget-object v1, p0, Lb/b/c/m;->e:Landroid/content/Context;

    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    invoke-virtual {v1, p1, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    iget-object p1, p0, Lb/b/c/m;->g:Lb/b/c/m$e;

    .line 1
    iget-object p1, p1, Lb/b/h/h;->b:Landroid/view/Window$Callback;

    .line 2
    invoke-interface {p1}, Landroid/view/Window$Callback;->onContentChanged()V

    return-void
.end method

.method public v(Landroid/view/View;)V
    .locals 2

    invoke-virtual {p0}, Lb/b/c/m;->J()V

    iget-object v0, p0, Lb/b/c/m;->u:Landroid/view/ViewGroup;

    const v1, 0x1020002

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    iget-object p1, p0, Lb/b/c/m;->g:Lb/b/c/m$e;

    .line 1
    iget-object p1, p1, Lb/b/h/h;->b:Landroid/view/Window$Callback;

    .line 2
    invoke-interface {p1}, Landroid/view/Window$Callback;->onContentChanged()V

    return-void
.end method

.method public w(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 2

    invoke-virtual {p0}, Lb/b/c/m;->J()V

    iget-object v0, p0, Lb/b/c/m;->u:Landroid/view/ViewGroup;

    const v1, 0x1020002

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    invoke-virtual {v0, p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    iget-object p1, p0, Lb/b/c/m;->g:Lb/b/c/m$e;

    .line 1
    iget-object p1, p1, Lb/b/h/h;->b:Landroid/view/Window$Callback;

    .line 2
    invoke-interface {p1}, Landroid/view/Window$Callback;->onContentChanged()V

    return-void
.end method

.method public x(Landroidx/appcompat/widget/Toolbar;)V
    .locals 3

    iget-object v0, p0, Lb/b/c/m;->d:Ljava/lang/Object;

    instance-of v0, v0, Landroid/app/Activity;

    if-nez v0, :cond_0

    return-void

    .line 1
    :cond_0
    invoke-virtual {p0}, Lb/b/c/m;->P()V

    iget-object v0, p0, Lb/b/c/m;->i:Lb/b/c/a;

    .line 2
    instance-of v1, v0, Lb/b/c/w;

    if-nez v1, :cond_4

    const/4 v1, 0x0

    iput-object v1, p0, Lb/b/c/m;->j:Landroid/view/MenuInflater;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lb/b/c/a;->h()V

    :cond_1
    if-eqz p1, :cond_3

    new-instance v0, Lb/b/c/t;

    .line 3
    iget-object v1, p0, Lb/b/c/m;->d:Ljava/lang/Object;

    instance-of v2, v1, Landroid/app/Activity;

    if-eqz v2, :cond_2

    check-cast v1, Landroid/app/Activity;

    invoke-virtual {v1}, Landroid/app/Activity;->getTitle()Ljava/lang/CharSequence;

    move-result-object v1

    goto :goto_0

    :cond_2
    iget-object v1, p0, Lb/b/c/m;->k:Ljava/lang/CharSequence;

    .line 4
    :goto_0
    iget-object v2, p0, Lb/b/c/m;->g:Lb/b/c/m$e;

    invoke-direct {v0, p1, v1, v2}, Lb/b/c/t;-><init>(Landroidx/appcompat/widget/Toolbar;Ljava/lang/CharSequence;Landroid/view/Window$Callback;)V

    iput-object v0, p0, Lb/b/c/m;->i:Lb/b/c/a;

    iget-object p1, p0, Lb/b/c/m;->f:Landroid/view/Window;

    .line 5
    iget-object v0, v0, Lb/b/c/t;->c:Landroid/view/Window$Callback;

    goto :goto_1

    .line 6
    :cond_3
    iput-object v1, p0, Lb/b/c/m;->i:Lb/b/c/a;

    iget-object p1, p0, Lb/b/c/m;->f:Landroid/view/Window;

    iget-object v0, p0, Lb/b/c/m;->g:Lb/b/c/m$e;

    :goto_1
    invoke-virtual {p1, v0}, Landroid/view/Window;->setCallback(Landroid/view/Window$Callback;)V

    invoke-virtual {p0}, Lb/b/c/m;->j()V

    return-void

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public y(I)V
    .locals 0

    iput p1, p0, Lb/b/c/m;->N:I

    return-void
.end method

.method public final z(Ljava/lang/CharSequence;)V
    .locals 1

    iput-object p1, p0, Lb/b/c/m;->k:Ljava/lang/CharSequence;

    iget-object v0, p0, Lb/b/c/m;->l:Lb/b/i/c0;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lb/b/i/c0;->setWindowTitle(Ljava/lang/CharSequence;)V

    goto :goto_0

    .line 1
    :cond_0
    iget-object v0, p0, Lb/b/c/m;->i:Lb/b/c/a;

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {v0, p1}, Lb/b/c/a;->r(Ljava/lang/CharSequence;)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lb/b/c/m;->v:Landroid/widget/TextView;

    if-eqz v0, :cond_2

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_2
    :goto_0
    return-void
.end method
