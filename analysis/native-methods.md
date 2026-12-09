# native 方法清单（方法体在 libadbhelper.so）

共 **90 个方法**，分布在 **35 个类**；so 中对应 91 个 `Java_*` 导出符号。

## 涉及类一览

| 类 | native 方法数 |
|---|---|
| `b.s.m` | 5 |
| `c.a.a.a.a` | 1 |
| `c.c.a.d2` | 1 |
| `c.c.a.m0` | 1 |
| `c.c.a.m2` | 1 |
| `c.c.a.r3` | 6 |
| `c.c.a.s3` | 1 |
| `c.c.a.x3.g0` | 1 |
| `c.c.a.x3.i0.p` | 1 |
| `c.c.a.z3.a` | 2 |
| `c.c.a.z3.f` | 3 |
| `c.c.a.z3.g` | 1 |
| `com.didjdk.adbhelper.AboutActivity` | 1 |
| `com.didjdk.adbhelper.AppPickerActivity` | 1 |
| `com.didjdk.adbhelper.ConnectActivity` | 14 |
| `com.didjdk.adbhelper.ConnectActivity.a` | 1 |
| `com.didjdk.adbhelper.ConnectActivity.b` | 1 |
| `com.didjdk.adbhelper.ConnectActivity.c` | 1 |
| `com.didjdk.adbhelper.ConnectActivity.d` | 1 |
| `com.didjdk.adbhelper.FastbootActivity` | 14 |
| `com.didjdk.adbhelper.FastbootActivity.a` | 1 |
| `com.didjdk.adbhelper.FastbootActivity.b` | 1 |
| `com.didjdk.adbhelper.FastbootActivity.c` | 1 |
| `com.didjdk.adbhelper.FastbootActivity.d` | 1 |
| `com.didjdk.adbhelper.FastbootActivity.e` | 1 |
| `com.didjdk.adbhelper.FeedbackActivity` | 1 |
| `com.didjdk.adbhelper.FilePickerActivity` | 1 |
| `com.didjdk.adbhelper.MainActivity` | 12 |
| `com.didjdk.adbhelper.MainActivity.a` | 1 |
| `com.didjdk.adbhelper.MainActivity.b` | 1 |
| `com.didjdk.adbhelper.MainActivity.c` | 1 |
| `com.didjdk.adbhelper.RemoteActivity` | 1 |
| `com.didjdk.adbhelper.SettingsActivity` | 1 |
| `com.didjdk.adbhelper.UnlockActivity` | 5 |
| `com.didjdk.adbhelper.UnlockActivity.a` | 3 |

## 全部方法

| # | 类 | 方法 |
|---|---|---|
| 1 | `b.s.m` | `static native K(java.lang.String, java.lang.String) : boolean` |
| 2 | `b.s.m` | `static native a(int, byte[]) : byte[]` |
| 3 | `b.s.m` | `static native h(android.content.Context, boolean, int, java.lang.String) : boolean` |
| 4 | `b.s.m` | `static native s(java.lang.String) : void` |
| 5 | `b.s.m` | `static native x(android.content.Context) : java.lang.String` |
| 6 | `c.a.a.a.a` | `static native g(java.lang.StringBuilder, java.lang.String, c.c.a.r3) : void` |
| 7 | `c.c.a.d2` | `final native run() : void` |
| 8 | `c.c.a.m0` | `final native handleMessage(android.os.Message) : boolean` |
| 9 | `c.c.a.m2` | `final native run() : void` |
| 10 | `c.c.a.r3` | `final native b() : void` |
| 11 | `c.c.a.r3` | `native a() : void` |
| 12 | `c.c.a.r3` | `native c(java.lang.String) : void` |
| 13 | `c.c.a.r3` | `native d() : void` |
| 14 | `c.c.a.r3` | `native e() : void` |
| 15 | `c.c.a.r3` | `native run() : void` |
| 16 | `c.c.a.s3` | `native run() : void` |
| 17 | `c.c.a.x3.g0` | `native G0() : com.didjdk.adbhelper.MainActivity` |
| 18 | `c.c.a.x3.i0.p` | `native c(c.c.a.r3) : void` |
| 19 | `c.c.a.z3.a` | `native a(java.lang.String) : java.lang.String` |
| 20 | `c.c.a.z3.a` | `native b(android.content.Context) : void` |
| 21 | `c.c.a.z3.f` | `native toString() : java.lang.String` |
| 22 | `c.c.a.z3.f` | `static native a(java.lang.String) : java.lang.String` |
| 23 | `c.c.a.z3.f` | `static native b() : java.lang.String` |
| 24 | `c.c.a.z3.g` | `static native a(java.lang.String) : byte[]` |
| 25 | `com.didjdk.adbhelper.AboutActivity` | `native onCreate(android.os.Bundle) : void` |
| 26 | `com.didjdk.adbhelper.AppPickerActivity` | `native onCreate(android.os.Bundle) : void` |
| 27 | `com.didjdk.adbhelper.ConnectActivity` | `final native A(android.hardware.usb.UsbDevice) : boolean` |
| 28 | `com.didjdk.adbhelper.ConnectActivity` | `final native B() : void` |
| 29 | `com.didjdk.adbhelper.ConnectActivity` | `final native C(java.lang.String) : void` |
| 30 | `com.didjdk.adbhelper.ConnectActivity` | `final native y(android.hardware.usb.UsbDevice) : void` |
| 31 | `com.didjdk.adbhelper.ConnectActivity` | `final native z() : void` |
| 32 | `com.didjdk.adbhelper.ConnectActivity` | `native onActivityResult(int, int, android.content.Intent) : void` |
| 33 | `com.didjdk.adbhelper.ConnectActivity` | `native onBackPressed() : void` |
| 34 | `com.didjdk.adbhelper.ConnectActivity` | `native onCreate(android.os.Bundle) : void` |
| 35 | `com.didjdk.adbhelper.ConnectActivity` | `native onCreateOptionsMenu(android.view.Menu) : boolean` |
| 36 | `com.didjdk.adbhelper.ConnectActivity` | `native onDestroy() : void` |
| 37 | `com.didjdk.adbhelper.ConnectActivity` | `native onOptionsItemSelected(android.view.MenuItem) : boolean` |
| 38 | `com.didjdk.adbhelper.ConnectActivity` | `native onResume() : void` |
| 39 | `com.didjdk.adbhelper.ConnectActivity` | `native onStop() : void` |
| 40 | `com.didjdk.adbhelper.ConnectActivity` | `static native x(com.didjdk.adbhelper.ConnectActivity, android.hardware.usb.UsbDevice, android.hardware.usb.UsbInterface) : boolean` |
| 41 | `com.didjdk.adbhelper.ConnectActivity.a` | `native run() : void` |
| 42 | `com.didjdk.adbhelper.ConnectActivity.b` | `native getView(int, android.view.View, android.view.ViewGroup) : android.view.View` |
| 43 | `com.didjdk.adbhelper.ConnectActivity.c` | `native getView(int, android.view.View, android.view.ViewGroup) : android.view.View` |
| 44 | `com.didjdk.adbhelper.ConnectActivity.d` | `native onReceive(android.content.Context, android.content.Intent) : void` |
| 45 | `com.didjdk.adbhelper.FastbootActivity` | `final native B(android.hardware.usb.UsbDevice) : boolean` |
| 46 | `com.didjdk.adbhelper.FastbootActivity` | `final native C() : void` |
| 47 | `com.didjdk.adbhelper.FastbootActivity` | `final native E(byte[], int) : void` |
| 48 | `com.didjdk.adbhelper.FastbootActivity` | `final native z(java.lang.String, int) : android.text.SpannableString` |
| 49 | `com.didjdk.adbhelper.FastbootActivity` | `native A() : void` |
| 50 | `com.didjdk.adbhelper.FastbootActivity` | `native D() : void` |
| 51 | `com.didjdk.adbhelper.FastbootActivity` | `native onActivityResult(int, int, android.content.Intent) : void` |
| 52 | `com.didjdk.adbhelper.FastbootActivity` | `native onCreate(android.os.Bundle) : void` |
| 53 | `com.didjdk.adbhelper.FastbootActivity` | `native onCreateOptionsMenu(android.view.Menu) : boolean` |
| 54 | `com.didjdk.adbhelper.FastbootActivity` | `native onDestroy() : void` |
| 55 | `com.didjdk.adbhelper.FastbootActivity` | `native onOptionsItemSelected(android.view.MenuItem) : boolean` |
| 56 | `com.didjdk.adbhelper.FastbootActivity` | `native onRequestPermissionsResult(int, java.lang.String[], int[]) : void` |
| 57 | `com.didjdk.adbhelper.FastbootActivity` | `native y(android.hardware.usb.UsbDevice) : void` |
| 58 | `com.didjdk.adbhelper.FastbootActivity` | `static native x(com.didjdk.adbhelper.FastbootActivity, android.hardware.usb.UsbDevice, android.hardware.usb.UsbInterface) : boolean` |
| 59 | `com.didjdk.adbhelper.FastbootActivity.a` | `native run() : void` |
| 60 | `com.didjdk.adbhelper.FastbootActivity.b` | `native run() : void` |
| 61 | `com.didjdk.adbhelper.FastbootActivity.c` | `native run() : void` |
| 62 | `com.didjdk.adbhelper.FastbootActivity.d` | `native onReceive(android.content.Context, android.content.Intent) : void` |
| 63 | `com.didjdk.adbhelper.FastbootActivity.e` | `native handleMessage(android.os.Message) : void` |
| 64 | `com.didjdk.adbhelper.FeedbackActivity` | `native onCreate(android.os.Bundle) : void` |
| 65 | `com.didjdk.adbhelper.FilePickerActivity` | `native onCreate(android.os.Bundle) : void` |
| 66 | `com.didjdk.adbhelper.MainActivity` | `final native y() : void` |
| 67 | `com.didjdk.adbhelper.MainActivity` | `native onActivityResult(int, int, android.content.Intent) : void` |
| 68 | `com.didjdk.adbhelper.MainActivity` | `native onBackPressed() : void` |
| 69 | `com.didjdk.adbhelper.MainActivity` | `native onConfigurationChanged(android.content.res.Configuration) : void` |
| 70 | `com.didjdk.adbhelper.MainActivity` | `native onCreate(android.os.Bundle) : void` |
| 71 | `com.didjdk.adbhelper.MainActivity` | `native onCreateOptionsMenu(android.view.Menu) : boolean` |
| 72 | `com.didjdk.adbhelper.MainActivity` | `native onDestroy() : void` |
| 73 | `com.didjdk.adbhelper.MainActivity` | `native onKeyDown(int, android.view.KeyEvent) : boolean` |
| 74 | `com.didjdk.adbhelper.MainActivity` | `native onSaveInstanceState(android.os.Bundle) : void` |
| 75 | `com.didjdk.adbhelper.MainActivity` | `native onStop() : void` |
| 76 | `com.didjdk.adbhelper.MainActivity` | `native x() : void` |
| 77 | `com.didjdk.adbhelper.MainActivity` | `native z(int) : void` |
| 78 | `com.didjdk.adbhelper.MainActivity.a` | `native onReceive(android.content.Context, android.content.Intent) : void` |
| 79 | `com.didjdk.adbhelper.MainActivity.b` | `native onClick(android.view.View) : void` |
| 80 | `com.didjdk.adbhelper.MainActivity.c` | `native c() : int` |
| 81 | `com.didjdk.adbhelper.RemoteActivity` | `native onCreate(android.os.Bundle) : void` |
| 82 | `com.didjdk.adbhelper.SettingsActivity` | `native onCreate(android.os.Bundle) : void` |
| 83 | `com.didjdk.adbhelper.UnlockActivity` | `final native x(java.lang.String) : java.lang.String` |
| 84 | `com.didjdk.adbhelper.UnlockActivity` | `final native y(java.lang.String) : void` |
| 85 | `com.didjdk.adbhelper.UnlockActivity` | `final native z(javax.net.ssl.HttpsURLConnection) : void` |
| 86 | `com.didjdk.adbhelper.UnlockActivity` | `native onCreate(android.os.Bundle) : void` |
| 87 | `com.didjdk.adbhelper.UnlockActivity` | `native onOptionsItemSelected(android.view.MenuItem) : boolean` |
| 88 | `com.didjdk.adbhelper.UnlockActivity.a` | `native checkClientTrusted(java.security.cert.X509Certificate[], java.lang.String) : void` |
| 89 | `com.didjdk.adbhelper.UnlockActivity.a` | `native checkServerTrusted(java.security.cert.X509Certificate[], java.lang.String) : void` |
| 90 | `com.didjdk.adbhelper.UnlockActivity.a` | `native getAcceptedIssuers() : java.security.cert.X509Certificate[]` |
