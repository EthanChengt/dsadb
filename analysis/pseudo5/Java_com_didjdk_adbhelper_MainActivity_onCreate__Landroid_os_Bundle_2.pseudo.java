// Java_com_didjdk_adbhelper_MainActivity_onCreate__Landroid_os_Bundle_2  4068 insns, 785 blocks, 13 个异常处理块
//   异常 L_f7504: catch java.lang.Throwable
//   异常 L_f8168: catch java.lang.Exception
//   异常 L_f8434: catch java.lang.Throwable
// [cov] f48a4..f4a00 insns=88 stmt=0
// [cov] f4a04..f4a08 insns=2 stmt=0
// [cov] f4a0c..f4a30 insns=10 stmt=0
// [cov] f4a34..f4a34 insns=1 stmt=0
// [cov] f4a38..f4a38 insns=1 stmt=0
// [cov] f4a3c..f4a70 insns=14 stmt=1
L_f4a3c:
CallNonvirtualVoidMethodA(this, l70)
// [cov] f4a74..f4a78 insns=2 stmt=0
// [cov] f4a7c..f4aa4 insns=11 stmt=0
// [cov] f4aa8..f4aa8 insns=1 stmt=0
// [cov] f4aac..f4aac insns=1 stmt=0
// [cov] f4ab0..f4adc insns=12 stmt=1
L_f4ab0:
l78.b = 1
// [cov] f4ae0..f4ae0 insns=1 stmt=1
if (? == 0) goto L_f6990
// [cov] f4ae4..f4b04 insns=9 stmt=1
String v254 = "ADB"
// [cov] f4b08..f4b30 insns=11 stmt=0
// [cov] f4b34..f4b34 insns=1 stmt=0
// [cov] f4b38..f4b38 insns=1 stmt=0
// [cov] f4b3c..f4b70 insns=14 stmt=1
L_f4b3c:
Object v2b0 = ?.getString(v254)
// [cov] f4b74..f4b74 insns=1 stmt=1
if (v254 == 0) goto L_f4b8c
// [cov] f4b78..f4b88 insns=5 stmt=0
// [cov] f4b8c..f4b90 insns=2 stmt=0
L_f4b8c:
// [cov] f4b94..f4bbc insns=11 stmt=0
// [cov] f4bc0..f4bc0 insns=1 stmt=0
// [cov] f4bc4..f4bc4 insns=1 stmt=0
// [cov] f4bc8..f4bf4 insns=12 stmt=1
L_f4bc8:
this.u = v2b0
// [cov] f4bf8..f4bf8 insns=1 stmt=1
if (v2b0 == 0) goto L_f4c10
// [cov] f4bfc..f4c0c insns=5 stmt=0
// [cov] f4c10..f4c30 insns=9 stmt=1
L_f4c10:
String v380 = "deviceFromUSB"
// [cov] f4c34..f4c5c insns=11 stmt=0
// [cov] f4c60..f4c60 insns=1 stmt=0
// [cov] f4c64..f4c64 insns=1 stmt=0
// [cov] f4c68..f4c9c insns=14 stmt=1
L_f4c68:
boolean v3dc = ?.getBoolean(v380)
// [cov] f4ca0..f4ca4 insns=2 stmt=0
// [cov] f4ca8..f4cd0 insns=11 stmt=0
// [cov] f4cd4..f4cd4 insns=1 stmt=0
// [cov] f4cd8..f4cd8 insns=1 stmt=0
// [cov] f4cdc..f4d08 insns=12 stmt=1
L_f4cdc:
this.v = v3dc
// [cov] f4d0c..f4d0c insns=1 stmt=1
if (v380 == 0) goto L_f4d24
// [cov] f4d10..f4d20 insns=5 stmt=0
// [cov] f4d24..f4d44 insns=9 stmt=1
L_f4d24:
String v494 = "API_LEVEL"
// [cov] f4d48..f4d70 insns=11 stmt=0
// [cov] f4d74..f4d74 insns=1 stmt=0
// [cov] f4d78..f4d78 insns=1 stmt=0
// [cov] f4d7c..f4db0 insns=14 stmt=1
L_f4d7c:
Object v4f0 = ?.getString(v494)
// [cov] f4db4..f4db4 insns=1 stmt=1
if (v494 == 0) goto L_f4dcc
// [cov] f4db8..f4dc8 insns=5 stmt=0
// [cov] f4dcc..f4dd0 insns=2 stmt=0
L_f4dcc:
// [cov] f4dd4..f4dfc insns=11 stmt=0
// [cov] f4e00..f4e00 insns=1 stmt=0
// [cov] f4e04..f4e04 insns=1 stmt=0
// [cov] f4e08..f4e34 insns=12 stmt=1
L_f4e08:
this.y = v4f0
// [cov] f4e38..f4e38 insns=1 stmt=0
// [cov] f4e3c..f4e40 insns=2 stmt=0
L_f4e3c:
// [cov] f4e44..f4e6c insns=11 stmt=0
// [cov] f4e70..f4e70 insns=1 stmt=0
// [cov] f4e74..f4e74 insns=1 stmt=0
// [cov] f4e78..f4eb0 insns=15 stmt=1
L_f4e78:
this.setContentView(2131492898)
// [cov] f4eb4..f4eb8 insns=2 stmt=0
// [cov] f4ebc..f4ee4 insns=11 stmt=0
// [cov] f4ee8..f4ee8 insns=1 stmt=0
// [cov] f4eec..f4eec insns=1 stmt=0
// [cov] f4ef0..f4f24 insns=14 stmt=1
L_f4ef0:
this.setRequestedOrientation(1)
// [cov] f4f28..f4f2c insns=2 stmt=0
// [cov] f4f30..f4f58 insns=11 stmt=0
// [cov] f4f5c..f4f5c insns=1 stmt=0
// [cov] f4f60..f4f60 insns=1 stmt=0
// [cov] f4f64..f4f90 insns=12 stmt=1
L_f4f64:
this.y()
// [cov] f4f94..f4f98 insns=2 stmt=0
// [cov] f4f9c..f4fc4 insns=11 stmt=0
// [cov] f4fc8..f4fc8 insns=1 stmt=0
// [cov] f4fcc..f4fcc insns=1 stmt=0
// [cov] f4fd0..f5010 insns=17 stmt=1
L_f4fd0:
Object v750 = this.findViewById(2131296675)
// [cov] f5014..f5014 insns=1 stmt=1
if (x23 == 0) goto L_f502c
// [cov] f5018..f5028 insns=5 stmt=0
// [cov] f502c..f5030 insns=2 stmt=0
L_f502c:
// [cov] f5034..f5044 insns=5 stmt=0
// [cov] f5048..f5048 insns=1 stmt=0
// [cov] f504c..f504c insns=1 stmt=0
// [cov] f5050..f5060 insns=5 stmt=1
L_f5050:
v750 = (com.google.android.material.navigation.NavigationView) v750
// [cov] f5064..f5064 insns=1 stmt=0
// [cov] f5068..f507c insns=6 stmt=0
// [cov] f5080..f5084 insns=2 stmt=0
// [cov] f5088..f50b0 insns=11 stmt=0
// [cov] f50b4..f50b4 insns=1 stmt=0
// [cov] f50b8..f50b8 insns=1 stmt=0
// [cov] f50bc..f50f4 insns=15 stmt=1
L_f50bc:
Object v834 = this.findViewById(2131296431)
// [cov] f50f8..f50f8 insns=1 stmt=1
if (x24 == 0) goto L_f5110
// [cov] f50fc..f510c insns=5 stmt=0
// [cov] f5110..f5114 insns=2 stmt=0
L_f5110:
// [cov] f5118..f5128 insns=5 stmt=0
// [cov] f512c..f512c insns=1 stmt=0
// [cov] f5130..f5130 insns=1 stmt=0
// [cov] f5134..f5144 insns=5 stmt=1
L_f5134:
v834 = (androidx.drawerlayout.widget.DrawerLayout) v834
// [cov] f5148..f5148 insns=1 stmt=0
// [cov] f514c..f5160 insns=6 stmt=0
// [cov] f5164..f5164 insns=1 stmt=1
if (v750 == 0) goto L_f87e4
// [cov] f5168..f516c insns=2 stmt=0
// [cov] f5170..f5198 insns=11 stmt=0
// [cov] f519c..f519c insns=1 stmt=0
// [cov] f51a0..f51a0 insns=1 stmt=0
// [cov] f51a4..f51d8 insns=14 stmt=1
L_f51a4:
Object v918 = v750.c()
// [cov] f51dc..f51dc insns=1 stmt=1
if (v918 == 0) goto L_f87e4
// [cov] f51e0..f51e4 insns=2 stmt=0
// [cov] f51e8..f5210 insns=11 stmt=0
// [cov] f5214..f5214 insns=1 stmt=0
// [cov] f5218..f5218 insns=1 stmt=0
// [cov] f521c..f5254 insns=15 stmt=1
L_f521c:
Object v994 = v918.findViewById(2131296899)
// [cov] f5258..f5270 insns=7 stmt=0
// [cov] f5274..f5284 insns=5 stmt=0
// [cov] f5288..f5288 insns=1 stmt=0
// [cov] f528c..f528c insns=1 stmt=0
// [cov] f5290..f52a0 insns=5 stmt=1
L_f5290:
v994 = (android.widget.TextView) v994
// [cov] f52a4..f52a4 insns=1 stmt=0
// [cov] f52a8..f52bc insns=6 stmt=0
// [cov] f52c0..f52c4 insns=2 stmt=0
// [cov] f52c8..f52f0 insns=11 stmt=0
// [cov] f52f4..f52f4 insns=1 stmt=0
// [cov] f52f8..f52f8 insns=1 stmt=0
// [cov] f52fc..f5328 insns=12 stmt=1
L_f52fc:
this.C = v994
// [cov] f532c..f5330 insns=2 stmt=0
// [cov] f5334..f535c insns=11 stmt=0
// [cov] f5360..f5360 insns=1 stmt=0
// [cov] f5364..f5364 insns=1 stmt=0
// [cov] f5368..f539c insns=14 stmt=1
L_f5368:
Object vadc = v750.c()
// [cov] f53a0..f53a0 insns=1 stmt=1
if (v994 == 0) goto L_f53b8
// [cov] f53a4..f53b4 insns=5 stmt=0
// [cov] f53b8..f53b8 insns=1 stmt=1
L_f53b8:
if (vadc == 0) goto L_f87e4
// [cov] f53bc..f53c0 insns=2 stmt=0
// [cov] f53c4..f53ec insns=11 stmt=0
// [cov] f53f0..f53f0 insns=1 stmt=0
// [cov] f53f4..f53f4 insns=1 stmt=0
// [cov] f53f8..f5430 insns=15 stmt=1
L_f53f8:
Object vb70 = vadc.findViewById(2131296898)
// [cov] f5434..f544c insns=7 stmt=0
// [cov] f5450..f5460 insns=5 stmt=0
// [cov] f5464..f5464 insns=1 stmt=0
// [cov] f5468..f5468 insns=1 stmt=0
// [cov] f546c..f547c insns=5 stmt=1
L_f546c:
vb70 = (android.widget.TextView) vb70
// [cov] f5480..f5480 insns=1 stmt=0
// [cov] f5484..f5498 insns=6 stmt=0
// [cov] f549c..f54a0 insns=2 stmt=0
// [cov] f54a4..f54cc insns=11 stmt=0
// [cov] f54d0..f54d0 insns=1 stmt=0
// [cov] f54d4..f54d4 insns=1 stmt=0
// [cov] f54d8..f5504 insns=12 stmt=1
L_f54d8:
this.D = vb70
// [cov] f5508..f550c insns=2 stmt=0
// [cov] f5510..f5538 insns=11 stmt=0
// [cov] f553c..f553c insns=1 stmt=0
// [cov] f5540..f5540 insns=1 stmt=0
// [cov] f5544..f5570 insns=12 stmt=0
L_f5544:
// [cov] f5574..f5574 insns=1 stmt=1
if (vb70 == 0) goto L_f558c
// [cov] f5578..f5588 insns=5 stmt=0
// [cov] f558c..f5590 insns=2 stmt=0
L_f558c:
// [cov] f5594..f55bc insns=11 stmt=0
// [cov] f55c0..f55c0 insns=1 stmt=0
// [cov] f55c4..f55c4 insns=1 stmt=0
// [cov] f55c8..f55f8 insns=13 stmt=1
L_f55c8:
Object vd38 = this.getIntent()
// [cov] f55fc..f5618 insns=8 stmt=2
String vd6c = "model"
if (vd38 == 0) goto L_f87e4
// [cov] f561c..f5620 insns=2 stmt=0
// [cov] f5624..f564c insns=11 stmt=0
// [cov] f5650..f5650 insns=1 stmt=0
// [cov] f5654..f5654 insns=1 stmt=0
// [cov] f5658..f568c insns=14 stmt=1
L_f5658:
Object vdcc = vd38.getStringExtra(vd6c)
// [cov] f5690..f56a4 insns=6 stmt=1
if (this.C == 0) goto L_f87e4
// [cov] f56a8..f56ac insns=2 stmt=0
// [cov] f56b0..f56d8 insns=11 stmt=0
// [cov] f56dc..f56dc insns=1 stmt=0
// [cov] f56e0..f56e0 insns=1 stmt=0
// [cov] f56e4..f5714 insns=13 stmt=1
L_f56e4:
this.C.setText(vdcc)
// [cov] f5718..f571c insns=2 stmt=0
// [cov] f5720..f5748 insns=11 stmt=0
// [cov] f574c..f574c insns=1 stmt=0
// [cov] f5750..f5750 insns=1 stmt=0
// [cov] f5754..f5780 insns=12 stmt=0
L_f5754:
// [cov] f5784..f579c insns=7 stmt=0
// [cov] f57a0..f57c8 insns=11 stmt=0
// [cov] f57cc..f57cc insns=1 stmt=0
// [cov] f57d0..f57d0 insns=1 stmt=0
// [cov] f57d4..f5804 insns=13 stmt=1
L_f57d4:
Object vf44 = this.getIntent()
// [cov] f5808..f5808 insns=1 stmt=1
if (vdcc == 0) goto L_f5820
// [cov] f580c..f581c insns=5 stmt=0
// [cov] f5820..f5820 insns=1 stmt=1
L_f5820:
if (vd6c == 0) goto L_f5838
// [cov] f5824..f5834 insns=5 stmt=0
// [cov] f5838..f5854 insns=8 stmt=2
L_f5838:
String vfa8 = "address"
if (vf44 == 0) goto L_f87e4
// [cov] f5858..f585c insns=2 stmt=0
// [cov] f5860..f5888 insns=11 stmt=0
// [cov] f588c..f588c insns=1 stmt=0
// [cov] f5890..f5890 insns=1 stmt=0
// [cov] f5894..f58c8 insns=14 stmt=1
L_f5894:
Object v1008 = vf44.getStringExtra(vfa8)
// [cov] f58cc..f58e0 insns=6 stmt=1
if (this.D == 0) goto L_f87e4
// [cov] f58e4..f58e8 insns=2 stmt=0
// [cov] f58ec..f5914 insns=11 stmt=0
// [cov] f5918..f5918 insns=1 stmt=0
// [cov] f591c..f591c insns=1 stmt=0
// [cov] f5920..f5950 insns=13 stmt=1
L_f5920:
this.D.setText(v1008)
// [cov] f5954..f5958 insns=2 stmt=0
// [cov] f595c..f5984 insns=11 stmt=0
// [cov] f5988..f5988 insns=1 stmt=0
// [cov] f598c..f598c insns=1 stmt=0
// [cov] f5990..f59c4 insns=14 stmt=1
L_f5990:
Object v1104 = v750.c()
// [cov] f59c8..f59e0 insns=7 stmt=1
if (v1104 == 0) goto L_f87e4
// [cov] f59e4..f59e8 insns=2 stmt=0
// [cov] f59ec..f5a14 insns=11 stmt=0
// [cov] f5a18..f5a18 insns=1 stmt=0
// [cov] f5a1c..f5a1c insns=1 stmt=0
// [cov] f5a20..f5a54 insns=14 stmt=1
L_f5a20:
Object v1194 = v1104.findViewById(2131296354)
// [cov] f5a58..f5a6c insns=6 stmt=1
if (v1008 == 0) goto L_f5a84
// [cov] f5a70..f5a80 insns=5 stmt=0
// [cov] f5a84..f5a88 insns=2 stmt=0
L_f5a84:
// [cov] f5a8c..f5a9c insns=5 stmt=0
// [cov] f5aa0..f5aa0 insns=1 stmt=0
// [cov] f5aa4..f5aa4 insns=1 stmt=0
// [cov] f5aa8..f5ad0 insns=11 stmt=1
L_f5aa8:
Object v1210 = new c.c.a.d1
// [cov] f5ad4..f5ad4 insns=1 stmt=1
if (v1210 == 0) goto L_f87e4
// [cov] f5ad8..f5adc insns=2 stmt=0
// [cov] f5ae0..f5b08 insns=11 stmt=0
// [cov] f5b0c..f5b0c insns=1 stmt=0
// [cov] f5b10..f5b10 insns=1 stmt=0
// [cov] f5b14..f5b44 insns=13 stmt=1
L_f5b14:
v1210.<init>(this)
// [cov] f5b48..f5b48 insns=1 stmt=1
if (v1194 == 0) goto L_f87e4
// [cov] f5b4c..f5b50 insns=2 stmt=0
// [cov] f5b54..f5b7c insns=11 stmt=0
// [cov] f5b80..f5b80 insns=1 stmt=0
// [cov] f5b84..f5b84 insns=1 stmt=0
// [cov] f5b88..f5bb8 insns=13 stmt=1
L_f5b88:
v1194.setOnClickListener(v1210)
// [cov] f5bbc..f5bc0 insns=2 stmt=0
// [cov] f5bc4..f5bec insns=11 stmt=0
// [cov] f5bf0..f5bf0 insns=1 stmt=0
// [cov] f5bf4..f5bf4 insns=1 stmt=0
// [cov] f5bf8..f5c30 insns=15 stmt=1
L_f5bf8:
Object v1370 = this.findViewById(2131296847)
// [cov] f5c34..f5c4c insns=7 stmt=0
// [cov] f5c50..f5c60 insns=5 stmt=0
// [cov] f5c64..f5c64 insns=1 stmt=0
// [cov] f5c68..f5c68 insns=1 stmt=0
// [cov] f5c6c..f5c7c insns=5 stmt=1
L_f5c6c:
v1370 = (androidx.appcompat.widget.Toolbar) v1370
// [cov] f5c80..f5c80 insns=1 stmt=0
// [cov] f5c84..f5c98 insns=6 stmt=0
// [cov] f5c9c..f5ca0 insns=2 stmt=0
// [cov] f5ca4..f5ccc insns=11 stmt=0
// [cov] f5cd0..f5cd0 insns=1 stmt=0
// [cov] f5cd4..f5cd4 insns=1 stmt=0
// [cov] f5cd8..f5d08 insns=13 stmt=1
L_f5cd8:
this.w(v1370)
// [cov] f5d0c..f5d24 insns=7 stmt=0
// [cov] f5d28..f5d38 insns=5 stmt=0
// [cov] f5d3c..f5d3c insns=1 stmt=0
// [cov] f5d40..f5d40 insns=1 stmt=0
// [cov] f5d44..f5d6c insns=11 stmt=1
L_f5d44:
Object v14ac = new c.c.a.c1
// [cov] f5d70..f5d70 insns=1 stmt=1
if (v14ac == 0) goto L_f87e4
// [cov] f5d74..f5d78 insns=2 stmt=0
// [cov] f5d7c..f5da4 insns=11 stmt=0
// [cov] f5da8..f5da8 insns=1 stmt=0
// [cov] f5dac..f5dac insns=1 stmt=0
// [cov] f5db0..f5de0 insns=13 stmt=1
L_f5db0:
v14ac.<init>(v834)
// [cov] f5de4..f5de4 insns=1 stmt=1
if (v1370 == 0) goto L_f87e4
// [cov] f5de8..f5dec insns=2 stmt=0
// [cov] f5df0..f5e18 insns=11 stmt=0
// [cov] f5e1c..f5e1c insns=1 stmt=0
// [cov] f5e20..f5e20 insns=1 stmt=0
// [cov] f5e24..f5e54 insns=13 stmt=1
L_f5e24:
v1370.setNavigationOnClickListener(v14ac)
// [cov] f5e58..f5e5c insns=2 stmt=0
// [cov] f5e60..f5e88 insns=11 stmt=0
// [cov] f5e8c..f5e8c insns=1 stmt=0
// [cov] f5e90..f5e90 insns=1 stmt=0
// [cov] f5e94..f5ec8 insns=14 stmt=1
L_f5e94:
Object v1608 = v750.c()
// [cov] f5ecc..f5ee0 insns=6 stmt=1
if (v1608 == 0) goto L_f87e4
// [cov] f5ee4..f5ee8 insns=2 stmt=0
// [cov] f5eec..f5f14 insns=11 stmt=0
// [cov] f5f18..f5f18 insns=1 stmt=0
// [cov] f5f1c..f5f1c insns=1 stmt=0
// [cov] f5f20..f5f58 insns=15 stmt=1
L_f5f20:
Object v1698 = v1608.findViewById(2131296504)
// [cov] f5f5c..f5f74 insns=7 stmt=0
// [cov] f5f78..f5f88 insns=5 stmt=0
// [cov] f5f8c..f5f8c insns=1 stmt=0
// [cov] f5f90..f5f90 insns=1 stmt=0
// [cov] f5f94..f5fa4 insns=5 stmt=1
L_f5f94:
v1698 = (android.widget.ImageView) v1698
// [cov] f5fa8..f5fa8 insns=1 stmt=0
// [cov] f5fac..f5fc0 insns=6 stmt=0
// [cov] f5fc4..f5fdc insns=7 stmt=0
// [cov] f5fe0..f5ff0 insns=5 stmt=0
// [cov] f5ff4..f5ff4 insns=1 stmt=0
// [cov] f5ff8..f5ff8 insns=1 stmt=0
// [cov] f5ffc..f6024 insns=11 stmt=1
L_f5ffc:
Object v1764 = new c.c.a.f1
// [cov] f6028..f6028 insns=1 stmt=1
if (v1764 == 0) goto L_f87e4
// [cov] f602c..f6030 insns=2 stmt=0
// [cov] f6034..f605c insns=11 stmt=0
// [cov] f6060..f6060 insns=1 stmt=0
// [cov] f6064..f6064 insns=1 stmt=0
// [cov] f6068..f6098 insns=13 stmt=1
L_f6068:
v1764.<init>(v834)
// [cov] f609c..f60a0 insns=2 stmt=1
if (v1698 == 0) goto L_f87e4
// [cov] f60a4..f60a8 insns=2 stmt=0
// [cov] f60ac..f60d4 insns=11 stmt=0
// [cov] f60d8..f60d8 insns=1 stmt=0
// [cov] f60dc..f60dc insns=1 stmt=0
// [cov] f60e0..f6110 insns=13 stmt=1
L_f60e0:
v1698.setOnClickListener(v1764)
// [cov] f6114..f6114 insns=1 stmt=1
if (v834 == 0) goto L_f612c
// [cov] f6118..f6128 insns=5 stmt=0
// [cov] f612c..f6130 insns=2 stmt=0
L_f612c:
// [cov] f6134..f6144 insns=5 stmt=0
// [cov] f6148..f6148 insns=1 stmt=0
// [cov] f614c..f614c insns=1 stmt=0
// [cov] f6150..f6178 insns=11 stmt=1
L_f6150:
Object v18b8 = new c.c.a.g1
// [cov] f617c..f617c insns=1 stmt=1
if (v18b8 == 0) goto L_f87e4
// [cov] f6180..f6184 insns=2 stmt=0
// [cov] f6188..f61b0 insns=11 stmt=0
// [cov] f61b4..f61b4 insns=1 stmt=0
// [cov] f61b8..f61b8 insns=1 stmt=0
// [cov] f61bc..f61ec insns=13 stmt=1
L_f61bc:
v18b8.<init>(this)
// [cov] f61f0..f61f4 insns=2 stmt=0
// [cov] f61f8..f6220 insns=11 stmt=0
// [cov] f6224..f6224 insns=1 stmt=0
// [cov] f6228..f6228 insns=1 stmt=0
// [cov] f622c..f625c insns=13 stmt=1
L_f622c:
v750.setNavigationItemSelectedListener(v18b8)
// [cov] f6260..f6278 insns=7 stmt=0
// [cov] f627c..f628c insns=5 stmt=0
// [cov] f6290..f6290 insns=1 stmt=0
// [cov] f6294..f6294 insns=1 stmt=0
// [cov] f6298..f62c0 insns=11 stmt=1
L_f6298:
Object v1a00 = new android.content.IntentFilter
// [cov] f62c4..f62c8 insns=2 stmt=1
if (v1a00 == 0) goto L_f87e4
// [cov] f62cc..f62d0 insns=2 stmt=0
// [cov] f62d4..f62fc insns=11 stmt=0
// [cov] f6300..f6300 insns=1 stmt=0
// [cov] f6304..f6304 insns=1 stmt=0
// [cov] f6308..f6334 insns=12 stmt=1
L_f6308:
v1a00.<init>()
// [cov] f6338..f636c insns=14 stmt=1
String v1abc = "com.didjdk.adbhelper.USB_DEVICE_DETACHED"
// [cov] f6370..f6398 insns=11 stmt=0
// [cov] f639c..f639c insns=1 stmt=0
// [cov] f63a0..f63a0 insns=1 stmt=0
// [cov] f63a4..f63d4 insns=13 stmt=1
L_f63a4:
v1a00.addAction(v1abc)
// [cov] f63d8..f63d8 insns=1 stmt=1
if (v1abc == 0) goto L_f63f0
// [cov] f63dc..f63ec insns=5 stmt=0
// [cov] f63f0..f63f4 insns=2 stmt=0
L_f63f0:
// [cov] f63f8..f6408 insns=5 stmt=0
// [cov] f640c..f640c insns=1 stmt=0
// [cov] f6410..f6410 insns=1 stmt=0
// [cov] f6414..f643c insns=11 stmt=1
L_f6414:
Object v1b7c = new com.didjdk.adbhelper.MainActivity$a
// [cov] f6440..f6440 insns=1 stmt=1
if (v1b7c == 0) goto L_f87e4
// [cov] f6444..f6448 insns=2 stmt=0
// [cov] f644c..f6474 insns=11 stmt=0
// [cov] f6478..f6478 insns=1 stmt=0
// [cov] f647c..f647c insns=1 stmt=0
// [cov] f6480..f64b0 insns=13 stmt=1
L_f6480:
v1b7c.<init>(this)
// [cov] f64b4..f64b8 insns=2 stmt=0
// [cov] f64bc..f64e4 insns=11 stmt=0
// [cov] f64e8..f64e8 insns=1 stmt=0
// [cov] f64ec..f64ec insns=1 stmt=0
// [cov] f64f0..f651c insns=12 stmt=1
L_f64f0:
this.K = v1b7c
// [cov] f6520..f6524 insns=2 stmt=0
// [cov] f6528..f6550 insns=11 stmt=0
// [cov] f6554..f6554 insns=1 stmt=0
// [cov] f6558..f6558 insns=1 stmt=0
// [cov] f655c..f6590 insns=14 stmt=1
L_f655c:
Object v1cd0 = l268.a(this)
// [cov] f6594..f65ac insns=7 stmt=0
// [cov] f65b0..f65d8 insns=11 stmt=0
// [cov] f65dc..f65dc insns=1 stmt=0
// [cov] f65e0..f65e0 insns=1 stmt=0
// [cov] f65e4..f6610 insns=12 stmt=1
L_f65e4:
this.L = v1cd0
// [cov] f6614..f6618 insns=2 stmt=0
// [cov] f661c..f6644 insns=11 stmt=0
// [cov] f6648..f6648 insns=1 stmt=0
// [cov] f664c..f664c insns=1 stmt=0
// [cov] f6650..f667c insns=12 stmt=0
L_f6650:
// [cov] f6680..f6694 insns=6 stmt=1
if (v1cd0 == 0) goto L_f87e4
// [cov] f6698..f669c insns=2 stmt=0
// [cov] f66a0..f66c8 insns=11 stmt=0
// [cov] f66cc..f66cc insns=1 stmt=0
// [cov] f66d0..f66d0 insns=1 stmt=0
// [cov] f66d4..f6700 insns=12 stmt=0
L_f66d4:
// [cov] f6704..f671c insns=7 stmt=1
if (v1cd0.b == 0) goto L_f87e4
// [cov] f6720..f6748 insns=11 stmt=0
// [cov] f674c..f674c insns=1 stmt=1
if (vfa8 == 0) goto L_f6764
// [cov] f6750..f6760 insns=5 stmt=0
// [cov] f6764..f6768 insns=2 stmt=0
L_f6764:
// [cov] f676c..f677c insns=5 stmt=0
    try {   // 受检区间 f6780..f6974，handler L_f7504
        // [cov] f6780..f6780 insns=1 stmt=0
        // [cov] f6784..f6784 insns=1 stmt=0
        // [cov] f6788..f67b0 insns=11 stmt=1
L_f6788:
        Object v1ef0 = new b.q.a.a$c
        // [cov] f67b4..f67b8 insns=2 stmt=1
        if (v1ef0 == 0) goto L_f74ec
        // [cov] f67bc..f67c0 insns=2 stmt=0
        // [cov] f67c4..f67ec insns=11 stmt=0
        // [cov] f67f0..f67f0 insns=1 stmt=0
        // [cov] f67f4..f67f4 insns=1 stmt=0
        // [cov] f67f8..f682c insns=14 stmt=1
L_f67f8:
        v1ef0.<init>(v1a00, this.K)
        // [cov] f6830..f6834 insns=2 stmt=0
        // [cov] f6838..f6860 insns=11 stmt=0
        // [cov] f6864..f6864 insns=1 stmt=0
        // [cov] f6868..f6868 insns=1 stmt=0
        // [cov] f686c..f6898 insns=12 stmt=0
L_f686c:
        // [cov] f689c..f689c insns=1 stmt=1
        if (v1cd0.b == 0) goto L_f74ec
        // [cov] f68a0..f68a4 insns=2 stmt=0
        // [cov] f68a8..f68d0 insns=11 stmt=0
        // [cov] f68d4..f68d4 insns=1 stmt=0
        // [cov] f68d8..f68d8 insns=1 stmt=0
        // [cov] f68dc..f6910 insns=14 stmt=1
L_f68dc:
        Object v2050 = v1cd0.b.get(this.K)
        // [cov] f6914..f692c insns=7 stmt=0
        // [cov] f6930..f6940 insns=5 stmt=0
        // [cov] f6944..f6944 insns=1 stmt=0
        // [cov] f6948..f6948 insns=1 stmt=0
        // [cov] f694c..f695c insns=5 stmt=1
L_f694c:
        v2050 = (java.util.ArrayList) v2050
        // [cov] f6960..f6960 insns=1 stmt=0
        // [cov] f6964..f6978 insns=6 stmt=0
    } catch (java.lang.Throwable e) {   // f6780
        goto L_f7504;
    }
// [cov] f697c..f697c insns=1 stmt=1
if (v2050 == 0) goto L_f6cbc
// [cov] f6980..f6988 insns=3 stmt=0
// [cov] f698c..f698c insns=1 stmt=1
goto L_f6e88
// [cov] f6990..f6994 insns=2 stmt=0
L_f6990:
// [cov] f6998..f69c0 insns=11 stmt=0
// [cov] f69c4..f69c4 insns=1 stmt=0
// [cov] f69c8..f69c8 insns=1 stmt=0
// [cov] f69cc..f69fc insns=13 stmt=1
L_f69cc:
Object v213c = this.getIntent()
// [cov] f6a00..f6a1c insns=8 stmt=2
String v2170 = "ADB"
if (v213c == 0) goto L_f87e4
// [cov] f6a20..f6a24 insns=2 stmt=0
// [cov] f6a28..f6a50 insns=11 stmt=0
// [cov] f6a54..f6a54 insns=1 stmt=0
// [cov] f6a58..f6a58 insns=1 stmt=0
// [cov] f6a5c..f6a90 insns=14 stmt=1
L_f6a5c:
Object v21d0 = v213c.getStringExtra(v2170)
// [cov] f6a94..f6aac insns=7 stmt=0
// [cov] f6ab0..f6ad8 insns=11 stmt=0
// [cov] f6adc..f6adc insns=1 stmt=0
// [cov] f6ae0..f6ae0 insns=1 stmt=0
// [cov] f6ae4..f6b10 insns=12 stmt=1
L_f6ae4:
this.u = v21d0
// [cov] f6b14..f6b18 insns=2 stmt=0
// [cov] f6b1c..f6b44 insns=11 stmt=0
// [cov] f6b48..f6b48 insns=1 stmt=0
// [cov] f6b4c..f6b4c insns=1 stmt=0
// [cov] f6b50..f6b80 insns=13 stmt=1
L_f6b50:
Object v22c0 = this.getIntent()
// [cov] f6b84..f6b84 insns=1 stmt=1
if (v21d0 == 0) goto L_f6b9c
// [cov] f6b88..f6b98 insns=5 stmt=0
// [cov] f6b9c..f6b9c insns=1 stmt=1
L_f6b9c:
if (v2170 == 0) goto L_f6bb4
// [cov] f6ba0..f6bb0 insns=5 stmt=0
// [cov] f6bb4..f6bd0 insns=8 stmt=2
L_f6bb4:
String v2324 = "deviceFromUSB"
if (v22c0 == 0) goto L_f87e4
// [cov] f6bd4..f6bd8 insns=2 stmt=0
// [cov] f6bdc..f6c04 insns=11 stmt=0
// [cov] f6c08..f6c08 insns=1 stmt=0
// [cov] f6c0c..f6c0c insns=1 stmt=0
// [cov] f6c10..f6c48 insns=15 stmt=1
L_f6c10:
boolean v2388 = v22c0.getBooleanExtra(v2324)
// [cov] f6c4c..f6c50 insns=2 stmt=0
// [cov] f6c54..f6c7c insns=11 stmt=0
// [cov] f6c80..f6c80 insns=1 stmt=0
// [cov] f6c84..f6c84 insns=1 stmt=0
// [cov] f6c88..f6cb4 insns=12 stmt=1
L_f6c88:
this.v = v2388
// [cov] f6cb8..f6cb8 insns=1 stmt=1
goto L_f4e3c
// [cov] f6cbc..f6cc0 insns=2 stmt=0
L_f6cbc:
// [cov] f6cc4..f6cd4 insns=5 stmt=0
    try {   // 受检区间 f6cd8..f73e0，handler L_f7504
        // [cov] f6cd8..f6cd8 insns=1 stmt=0
        // [cov] f6cdc..f6cdc insns=1 stmt=0
        // [cov] f6ce0..f6d08 insns=11 stmt=1
L_f6ce0:
        Object v2448 = new java.util.ArrayList
        // [cov] f6d0c..f6d0c insns=1 stmt=1
        if (v2448 == 0) goto L_f74ec
        // [cov] f6d10..f6d14 insns=2 stmt=0
        // [cov] f6d18..f6d40 insns=11 stmt=0
        // [cov] f6d44..f6d44 insns=1 stmt=0
        // [cov] f6d48..f6d48 insns=1 stmt=0
        // [cov] f6d4c..f6d80 insns=14 stmt=1
L_f6d4c:
        v2448.<init>(1)
        // [cov] f6d84..f6d88 insns=2 stmt=0
        // [cov] f6d8c..f6db4 insns=11 stmt=0
        // [cov] f6db8..f6db8 insns=1 stmt=0
        // [cov] f6dbc..f6dbc insns=1 stmt=0
        // [cov] f6dc0..f6dec insns=12 stmt=0
L_f6dc0:
        // [cov] f6df0..f6df0 insns=1 stmt=1
        if (v1cd0.b == 0) goto L_f74ec
        // [cov] f6df4..f6df8 insns=2 stmt=0
        // [cov] f6dfc..f6e24 insns=11 stmt=0
        // [cov] f6e28..f6e28 insns=1 stmt=0
        // [cov] f6e2c..f6e2c insns=1 stmt=0
        // [cov] f6e30..f6e64 insns=14 stmt=1
L_f6e30:
        Object v25a4 = v1cd0.b.put(this.K, v2448)
        // [cov] f6e68..f6e68 insns=1 stmt=1
        if (v25a4 == 0) goto L_f6e80
        // [cov] f6e6c..f6e7c insns=5 stmt=0
        // [cov] f6e80..f6e84 insns=2 stmt=0
L_f6e80:
        // [cov] f6e88..f6eb0 insns=11 stmt=0
L_f6e88:
        // [cov] f6eb4..f6eb4 insns=1 stmt=0
        // [cov] f6eb8..f6eb8 insns=1 stmt=0
        // [cov] f6ebc..f6ef0 insns=14 stmt=1
L_f6ebc:
        boolean v2634 = x26.add(v1ef0)
        // [cov] f6ef4..f6efc insns=3 stmt=0
        // [cov] f6f00..f6f04 insns=2 stmt=0
L_f6f00:
        // [cov] f6f08..f6f30 insns=11 stmt=0
        // [cov] f6f34..f6f34 insns=1 stmt=0
        // [cov] f6f38..f6f38 insns=1 stmt=0
        // [cov] f6f3c..f6f6c insns=13 stmt=1
L_f6f3c:
        int v26ac = v1a00.countActions()
        // [cov] f6f70..f6f74 insns=2 stmt=1
        if (x23 >= v26ac) goto L_f73b8
        // [cov] f6f78..f6f7c insns=2 stmt=0
        // [cov] f6f80..f6fa8 insns=11 stmt=0
        // [cov] f6fac..f6fac insns=1 stmt=0
        // [cov] f6fb0..f6fb0 insns=1 stmt=0
        // [cov] f6fb4..f6fe8 insns=14 stmt=1
L_f6fb4:
        Object v2728 = v1a00.getAction(x23)
        // [cov] f6fec..f6fec insns=1 stmt=1
        if (x28 == 0) goto L_f7004
        // [cov] f6ff0..f7000 insns=5 stmt=0
        // [cov] f7004..f7008 insns=2 stmt=0
L_f7004:
        // [cov] f700c..f7034 insns=11 stmt=0
        // [cov] f7038..f7038 insns=1 stmt=0
        // [cov] f703c..f703c insns=1 stmt=0
        // [cov] f7040..f706c insns=12 stmt=0
L_f7040:
        // [cov] f7070..f7070 insns=1 stmt=1
        if (x26 == 0) goto L_f7088
        // [cov] f7074..f7084 insns=5 stmt=0
        // [cov] f7088..f7088 insns=1 stmt=1
L_f7088:
        if (v1cd0.c == 0) goto L_f74ec
        // [cov] f708c..f7090 insns=2 stmt=0
        // [cov] f7094..f70bc insns=11 stmt=0
        // [cov] f70c0..f70c0 insns=1 stmt=0
        // [cov] f70c4..f70c4 insns=1 stmt=0
        // [cov] f70c8..f70fc insns=14 stmt=1
L_f70c8:
        Object v283c = v1cd0.c.get(v2728)
        // [cov] f7100..f7118 insns=7 stmt=0
        // [cov] f711c..f7128 insns=4 stmt=0
        // [cov] f712c..f712c insns=1 stmt=0
        // [cov] f7130..f7130 insns=1 stmt=0
        // [cov] f7134..f7140 insns=4 stmt=1
L_f7134:
        v283c = (java.util.ArrayList) v283c
        // [cov] f7144..f7144 insns=1 stmt=0
        // [cov] f7148..f715c insns=6 stmt=0
        // [cov] f7160..f7160 insns=1 stmt=1
        if (v283c != 0) goto L_f733c
        // [cov] f7164..f7168 insns=2 stmt=0
        // [cov] f716c..f7178 insns=4 stmt=0
        // [cov] f717c..f717c insns=1 stmt=0
        // [cov] f7180..f7180 insns=1 stmt=0
        // [cov] f7184..f71ac insns=11 stmt=1
L_f7184:
        Object v28ec = new java.util.ArrayList
        // [cov] f71b0..f71b0 insns=1 stmt=1
        if (v28ec == 0) goto L_f74ec
        // [cov] f71b4..f71b8 insns=2 stmt=0
        // [cov] f71bc..f71e0 insns=10 stmt=0
        // [cov] f71e4..f71e4 insns=1 stmt=0
        // [cov] f71e8..f71e8 insns=1 stmt=0
        // [cov] f71ec..f7220 insns=14 stmt=1
L_f71ec:
        v28ec.<init>(1)
        // [cov] f7224..f7228 insns=2 stmt=0
        // [cov] f722c..f7254 insns=11 stmt=0
        // [cov] f7258..f7258 insns=1 stmt=0
        // [cov] f725c..f725c insns=1 stmt=0
        // [cov] f7260..f728c insns=12 stmt=0
L_f7260:
        // [cov] f7290..f7290 insns=1 stmt=1
        if (x27 == 0) goto L_f72a8
        // [cov] f7294..f72a4 insns=5 stmt=0
        // [cov] f72a8..f72a8 insns=1 stmt=1
L_f72a8:
        if (v1cd0.c == 0) goto L_f74ec
        // [cov] f72ac..f72b0 insns=2 stmt=0
        // [cov] f72b4..f72dc insns=11 stmt=0
        // [cov] f72e0..f72e0 insns=1 stmt=0
        // [cov] f72e4..f72e4 insns=1 stmt=0
        // [cov] f72e8..f731c insns=14 stmt=1
L_f72e8:
        Object v2a5c = v1cd0.c.put(v2728, v28ec)
        // [cov] f7320..f7320 insns=1 stmt=1
        if (v2a5c == 0) goto L_f7338
        // [cov] f7324..f7334 insns=5 stmt=0
        // [cov] f7338..f7338 insns=1 stmt=0
L_f7338:
        // [cov] f733c..f7340 insns=2 stmt=0
L_f733c:
        // [cov] f7344..f7368 insns=10 stmt=0
        // [cov] f736c..f736c insns=1 stmt=0
        // [cov] f7370..f7370 insns=1 stmt=0
        // [cov] f7374..f73b0 insns=16 stmt=1
L_f7374:
        boolean v2aec = x26.add(v1ef0)
        // [cov] f73b4..f73b4 insns=1 stmt=1
        goto L_f7504
        // [cov] f73b8..f73cc insns=6 stmt=0
L_f73b8:
        // [cov] f73d0..f73e4 insns=6 stmt=0
    } catch (java.lang.Throwable e) {   // f6cd8
        goto L_f7504;
    }
// [cov] f73e8..f73e8 insns=1 stmt=1
L_f73e8:
if (? == 0) goto L_f7548
// [cov] f73ec..f740c insns=9 stmt=1
String v2b5c = "FragmentIndex"
// [cov] f7410..f7438 insns=11 stmt=0
// [cov] f743c..f743c insns=1 stmt=0
// [cov] f7440..f7440 insns=1 stmt=0
// [cov] f7444..f7478 insns=14 stmt=1
L_f7444:
int v2bb8 = ?.getInt(v2b5c)
// [cov] f747c..f7480 insns=2 stmt=0
// [cov] f7484..f74ac insns=11 stmt=0
// [cov] f74b0..f74b0 insns=1 stmt=0
// [cov] f74b4..f74b4 insns=1 stmt=0
// [cov] f74b8..f74e4 insns=12 stmt=1
L_f74b8:
this.z = v2bb8
// [cov] f74e8..f74e8 insns=1 stmt=1
goto L_f8230
// [cov] f74ec..f7500 insns=6 stmt=1
L_f74ec:
throw new NullPointerException()
// [cov] f7504..f7538 insns=14 stmt=1
L_f7504:
Object v2c6c = exception
// [cov] f753c..f753c insns=1 stmt=1
if (!v2c6c instanceof java.lang.Throwable) goto L_f8784
// [cov] f7540..f7544 insns=2 stmt=1
goto L_f86f8
// [cov] f7548..f754c insns=2 stmt=0
L_f7548:
// [cov] f7550..f7560 insns=5 stmt=0
// [cov] f7564..f7564 insns=1 stmt=0
// [cov] f7568..f7568 insns=1 stmt=0
// [cov] f756c..f7594 insns=11 stmt=1
L_f756c:
Object v2cd4 = new c.c.a.r3
// [cov] f7598..f7598 insns=1 stmt=1
if (v2cd4 == 0) goto L_f87e4
// [cov] f759c..f75a0 insns=2 stmt=0
// [cov] f75a4..f75cc insns=11 stmt=0
// [cov] f75d0..f75d0 insns=1 stmt=0
// [cov] f75d4..f75d4 insns=1 stmt=0
// [cov] f75d8..f7608 insns=13 stmt=1
L_f75d8:
v2cd4.<init>(this)
// [cov] f760c..f7610 insns=2 stmt=0
// [cov] f7614..f763c insns=11 stmt=0
// [cov] f7640..f7640 insns=1 stmt=0
// [cov] f7644..f7644 insns=1 stmt=0
// [cov] f7648..f7674 insns=12 stmt=1
L_f7648:
this.J = v2cd4
// [cov] f7678..f767c insns=2 stmt=0
// [cov] f7680..f76a8 insns=11 stmt=0
// [cov] f76ac..f76ac insns=1 stmt=0
// [cov] f76b0..f76b0 insns=1 stmt=0
// [cov] f76b4..f76e0 insns=12 stmt=1
L_f76b4:
v2cd4.h = 1
// [cov] f76e4..f76e8 insns=2 stmt=0
// [cov] f76ec..f76fc insns=5 stmt=0
// [cov] f7700..f7700 insns=1 stmt=0
// [cov] f7704..f7704 insns=1 stmt=0
// [cov] f7708..f7730 insns=11 stmt=1
L_f7708:
Object v2e70 = new android.os.Handler
// [cov] f7734..f774c insns=7 stmt=0
// [cov] f7750..f7760 insns=5 stmt=0
// [cov] f7764..f7764 insns=1 stmt=0
// [cov] f7768..f7768 insns=1 stmt=0
// [cov] f776c..f7794 insns=11 stmt=1
L_f776c:
Object v2ed4 = new c.c.a.e1
// [cov] f7798..f7798 insns=1 stmt=1
if (v2ed4 == 0) goto L_f87e4
// [cov] f779c..f77a0 insns=2 stmt=0
// [cov] f77a4..f77cc insns=11 stmt=0
// [cov] f77d0..f77d0 insns=1 stmt=0
// [cov] f77d4..f77d4 insns=1 stmt=0
// [cov] f77d8..f7808 insns=13 stmt=1
L_f77d8:
v2ed4.<init>(this)
// [cov] f780c..f780c insns=1 stmt=1
if (v2e70 == 0) goto L_f87e4
// [cov] f7810..f7814 insns=2 stmt=0
// [cov] f7818..f7840 insns=11 stmt=0
// [cov] f7844..f7844 insns=1 stmt=0
// [cov] f7848..f7848 insns=1 stmt=0
// [cov] f784c..f787c insns=13 stmt=1
L_f784c:
v2e70.<init>(v2ed4)
// [cov] f7880..f7884 insns=2 stmt=0
// [cov] f7888..f78b0 insns=11 stmt=0
// [cov] f78b4..f78b4 insns=1 stmt=0
// [cov] f78b8..f78b8 insns=1 stmt=0
// [cov] f78bc..f78e8 insns=12 stmt=1
L_f78bc:
v2cd4.j = v2e70
// [cov] f78ec..f78f0 insns=2 stmt=0
// [cov] f78f4..f791c insns=11 stmt=0
// [cov] f7920..f7920 insns=1 stmt=0
// [cov] f7924..f7924 insns=1 stmt=0
// [cov] f7928..f7954 insns=12 stmt=0
L_f7928:
// [cov] f7958..f7984 insns=12 stmt=0
// [cov] f7988..f7998 insns=5 stmt=0
// [cov] f799c..f799c insns=1 stmt=0
// [cov] f79a0..f79a0 insns=1 stmt=0
// [cov] f79a4..f79cc insns=11 stmt=1
L_f79a4:
Object v310c = new java.lang.StringBuilder
// [cov] f79d0..f79d0 insns=1 stmt=1
if (v310c == 0) goto L_f87e4
// [cov] f79d4..f79d8 insns=2 stmt=0
// [cov] f79dc..f7a04 insns=11 stmt=0
// [cov] f7a08..f7a08 insns=1 stmt=0
// [cov] f7a0c..f7a0c insns=1 stmt=0
// [cov] f7a10..f7a3c insns=12 stmt=1
L_f7a10:
v310c.<init>()
// [cov] f7a40..f7a44 insns=2 stmt=0
// [cov] f7a48..f7a70 insns=11 stmt=0
// [cov] f7a74..f7a74 insns=1 stmt=0
// [cov] f7a78..f7a78 insns=1 stmt=0
// [cov] f7a7c..f7aa8 insns=12 stmt=0
L_f7a7c:
// [cov] f7aac..f7ac4 insns=7 stmt=0
// [cov] f7ac8..f7af0 insns=11 stmt=0
// [cov] f7af4..f7af4 insns=1 stmt=0
// [cov] f7af8..f7af8 insns=1 stmt=0
// [cov] f7afc..f7b30 insns=14 stmt=1
L_f7afc:
Object v3270 = v310c.append(this.u)
// [cov] f7b34..f7b34 insns=1 stmt=1
if (v3270 == 0) goto L_f7b4c
// [cov] f7b38..f7b48 insns=5 stmt=0
// [cov] f7b4c..f7b4c insns=1 stmt=1
L_f7b4c:
if (this.u == 0) goto L_f7b64
// [cov] f7b50..f7b60 insns=5 stmt=0
// [cov] f7b64..f7b84 insns=9 stmt=1
L_f7b64:
String v32d4 = "shell"
// [cov] f7b88..f7bb0 insns=11 stmt=0
// [cov] f7bb4..f7bb4 insns=1 stmt=0
// [cov] f7bb8..f7bb8 insns=1 stmt=0
// [cov] f7bbc..f7bf0 insns=14 stmt=1
L_f7bbc:
Object v3330 = v310c.append(v32d4)
// [cov] f7bf4..f7bf4 insns=1 stmt=1
if (v3330 == 0) goto L_f7c0c
// [cov] f7bf8..f7c08 insns=5 stmt=0
// [cov] f7c0c..f7c10 insns=2 stmt=0
L_f7c0c:
// [cov] f7c14..f7c3c insns=11 stmt=0
// [cov] f7c40..f7c40 insns=1 stmt=0
// [cov] f7c44..f7c44 insns=1 stmt=0
// [cov] f7c48..f7c78 insns=13 stmt=1
L_f7c48:
Object v33b8 = v310c.toString()
// [cov] f7c7c..f7c90 insns=6 stmt=1
if (this.J == 0) goto L_f87e4
// [cov] f7c94..f7c98 insns=2 stmt=0
// [cov] f7c9c..f7cc4 insns=11 stmt=0
// [cov] f7cc8..f7cc8 insns=1 stmt=0
// [cov] f7ccc..f7ccc insns=1 stmt=0
// [cov] f7cd0..f7d00 insns=13 stmt=1
L_f7cd0:
this.J.c(v33b8)
// [cov] f7d04..f7d1c insns=7 stmt=0
// [cov] f7d20..f7d30 insns=5 stmt=0
// [cov] f7d34..f7d34 insns=1 stmt=0
// [cov] f7d38..f7d38 insns=1 stmt=0
// [cov] f7d3c..f7d64 insns=11 stmt=1
L_f7d3c:
Object v34a4 = new android.os.Handler
// [cov] f7d68..f7d68 insns=1 stmt=1
if (v34a4 == 0) goto L_f87e4
// [cov] f7d6c..f7d70 insns=2 stmt=0
// [cov] f7d74..f7d9c insns=11 stmt=0
// [cov] f7da0..f7da0 insns=1 stmt=0
// [cov] f7da4..f7da4 insns=1 stmt=0
// [cov] f7da8..f7dd4 insns=12 stmt=1
L_f7da8:
v34a4.<init>()
// [cov] f7dd8..f7dd8 insns=1 stmt=1
if (v33b8 == 0) goto L_f7df0
// [cov] f7ddc..f7dec insns=5 stmt=0
// [cov] f7df0..f7df4 insns=2 stmt=0
L_f7df0:
// [cov] f7df8..f7e08 insns=5 stmt=0
// [cov] f7e0c..f7e0c insns=1 stmt=0
// [cov] f7e10..f7e10 insns=1 stmt=0
// [cov] f7e14..f7e3c insns=11 stmt=1
L_f7e14:
Object v357c = new c.c.a.b1
// [cov] f7e40..f7e40 insns=1 stmt=1
if (v357c == 0) goto L_f87e4
// [cov] f7e44..f7e48 insns=2 stmt=0
// [cov] f7e4c..f7e74 insns=11 stmt=0
// [cov] f7e78..f7e78 insns=1 stmt=0
// [cov] f7e7c..f7e7c insns=1 stmt=0
// [cov] f7e80..f7eb0 insns=13 stmt=1
L_f7e80:
v357c.<init>(this)
// [cov] f7eb4..f7eb8 insns=2 stmt=0
// [cov] f7ebc..f7ee4 insns=11 stmt=0
// [cov] f7ee8..f7ee8 insns=1 stmt=0
// [cov] f7eec..f7eec insns=1 stmt=0
// [cov] f7ef0..f7f24 insns=14 stmt=1
L_f7ef0:
boolean v3668 = v34a4.postDelayed(v357c, 1000)
// [cov] f7f28..f7f2c insns=2 stmt=0
// [cov] f7f30..f7f58 insns=11 stmt=0
// [cov] f7f5c..f7f5c insns=1 stmt=0
// [cov] f7f60..f7f60 insns=1 stmt=0
// [cov] f7f64..f7f98 insns=14 stmt=1
L_f7f64:
Object v36d8 = l220.a(this)
// [cov] f7f9c..f7ffc insns=25 stmt=3
String v3720 = "default_fragment"
String v3750 = "0"
if (v36d8 == 0) goto L_f87e4
// [cov] f8000..f8004 insns=2 stmt=0
// [cov] f8008..f8030 insns=11 stmt=0
// [cov] f8034..f8034 insns=1 stmt=0
// [cov] f8038..f8038 insns=1 stmt=0
// [cov] f803c..f8070 insns=14 stmt=1
L_f803c:
Object v37b0 = v36d8.getString(v3720, v3750)
// [cov] f8074..f808c insns=7 stmt=0
// [cov] f8090..f80b8 insns=11 stmt=0
    try {   // 受检区间 f80bc..f8134，handler L_f8168
        // [cov] f80bc..f80bc insns=1 stmt=0
        // [cov] f80c0..f80c0 insns=1 stmt=0
        // [cov] f80c4..f80f8 insns=14 stmt=1
L_f80c4:
        int v3838 = l210.parseInt(v37b0)
        // [cov] f80fc..f8100 insns=2 stmt=0
        // [cov] f8104..f812c insns=11 stmt=0
        // [cov] f8130..f8130 insns=1 stmt=0
    } catch (java.lang.Exception e) {   // f80bc
        goto L_f8168;
    }
// [cov] f8134..f8134 insns=1 stmt=0
// [cov] f8138..f8164 insns=12 stmt=1
L_f8138:
this.z = v3838
// [cov] f8168..f819c insns=14 stmt=1
L_f8168:
Object v38d0 = exception
// [cov] f81a0..f81a0 insns=1 stmt=1
if (!v38d0 instanceof java.lang.Exception) goto L_f8358
// [cov] f81a4..f81a4 insns=1 stmt=1
if (v37b0 == 0) goto L_f81bc
// [cov] f81a8..f81b8 insns=5 stmt=0
// [cov] f81bc..f81bc insns=1 stmt=1
L_f81bc:
if (v38d0 == 0) goto L_f87e4
// [cov] f81c0..f81c4 insns=2 stmt=0
// [cov] f81c8..f81f0 insns=11 stmt=0
// [cov] f81f4..f81f4 insns=1 stmt=0
// [cov] f81f8..f81f8 insns=1 stmt=0
// [cov] f81fc..f8228 insns=12 stmt=1
L_f81fc:
v38d0.printStackTrace()
// [cov] f822c..f822c insns=1 stmt=0
// [cov] f8230..f8234 insns=2 stmt=0
L_f8230:
// [cov] f8238..f8260 insns=11 stmt=0
// [cov] f8264..f8264 insns=1 stmt=0
// [cov] f8268..f8268 insns=1 stmt=0
// [cov] f826c..f8298 insns=12 stmt=0
L_f826c:
// [cov] f829c..f829c insns=1 stmt=1
if (x21 == 0) goto L_f82b4
// [cov] f82a0..f82b0 insns=5 stmt=0
// [cov] f82b4..f82b4 insns=1 stmt=1
L_f82b4:
if (this.I == 0) goto L_f87e4
// [cov] f82b8..f82e0 insns=11 stmt=0
// [cov] f82e4..f82e8 insns=2 stmt=0
// [cov] f82ec..f8314 insns=11 stmt=0
// [cov] f8318..f8318 insns=1 stmt=0
// [cov] f831c..f831c insns=1 stmt=0
// [cov] f8320..f834c insns=12 stmt=0
L_f8320:
// [cov] f8350..f8354 insns=2 stmt=1
L_f8350:
goto L_f8434
// [cov] f8358..f8378 insns=9 stmt=2
L_f8358:
throw v38d0
goto L_f87a4
// [cov] f837c..f837c insns=1 stmt=1
L_f837c:
if (x22 == 0) goto L_f8394
// [cov] f8380..f8390 insns=5 stmt=0
// [cov] f8394..f8394 insns=1 stmt=1
L_f8394:
if (this.I.b == 0) goto L_f8404
// [cov] f8398..f839c insns=2 stmt=0
// [cov] f83a0..f83c8 insns=11 stmt=0
    try {   // 受检区间 f83cc..f83fc，handler L_f8434
        // [cov] f83cc..f83cc insns=1 stmt=0
        // [cov] f83d0..f83d0 insns=1 stmt=0
        // [cov] f83d4..f8400 insns=12 stmt=1
L_f83d4:
        this.I.b.onChanged()
    } catch (java.lang.Throwable e) {   // f83cc
        goto L_f8434;
    }
// [cov] f8404..f8418 insns=6 stmt=0
L_f8404:
// [cov] f841c..f8430 insns=6 stmt=0
// [cov] f8434..f8468 insns=14 stmt=1
L_f8434:
Object v3b9c = exception
// [cov] f846c..f846c insns=1 stmt=1
if (!v3b9c instanceof java.lang.Throwable) goto L_f8784
// [cov] f8470..f8474 insns=2 stmt=0
// [cov] f8478..f8478 insns=1 stmt=1
L_f8478:
if (x21 == 0) goto L_f8490
// [cov] f847c..f848c insns=5 stmt=0
// [cov] f8490..f84a4 insns=6 stmt=0
L_f8490:
// [cov] f84a8..f84bc insns=6 stmt=0
// [cov] f84c0..f84f4 insns=14 stmt=1
Object v3c2c = exception
// [cov] f84f8..f84f8 insns=1 stmt=1
if (v3c2c instanceof java.lang.Throwable) goto L_f8478
// [cov] f84fc..f84fc insns=1 stmt=1
goto L_f8784
// [cov] f8500..f8504 insns=2 stmt=0
L_f8500:
// [cov] f8508..f8530 insns=11 stmt=0
// [cov] f8534..f8534 insns=1 stmt=0
// [cov] f8538..f8538 insns=1 stmt=0
// [cov] f853c..f8568 insns=12 stmt=0
L_f853c:
// [cov] f856c..f8580 insns=6 stmt=1
if (this.I.a == 0) goto L_f87e4
// [cov] f8584..f8588 insns=2 stmt=0
// [cov] f858c..f85b4 insns=11 stmt=0
// [cov] f85b8..f85b8 insns=1 stmt=0
// [cov] f85bc..f85bc insns=1 stmt=0
// [cov] f85c0..f85ec insns=12 stmt=1
L_f85c0:
this.I.a.notifyChanged()
// [cov] f85f0..f85f4 insns=2 stmt=0
// [cov] f85f8..f8620 insns=11 stmt=0
// [cov] f8624..f8624 insns=1 stmt=0
// [cov] f8628..f8628 insns=1 stmt=0
// [cov] f862c..f8658 insns=12 stmt=0
L_f862c:
// [cov] f865c..f8660 insns=2 stmt=0
// [cov] f8664..f868c insns=11 stmt=0
// [cov] f8690..f8690 insns=1 stmt=0
// [cov] f8694..f8694 insns=1 stmt=0
// [cov] f8698..f86c4 insns=12 stmt=2
L_f8698:
this.z(this.z)
goto L_f87fc
// [cov] f86c8..f86c8 insns=1 stmt=1
L_f86c8:
if (x20 == 0) goto L_f87e4
// [cov] f86cc..f86f4 insns=11 stmt=1
throw x20
// [cov] f86f8..f86fc insns=2 stmt=0
L_f86f8:
// [cov] f8700..f8700 insns=1 stmt=1
L_f8700:
if (x23 == 0) goto L_f8718
// [cov] f8704..f8714 insns=5 stmt=0
// [cov] f8718..f872c insns=6 stmt=0
L_f8718:
// [cov] f8730..f8744 insns=6 stmt=0
// [cov] f8748..f877c insns=14 stmt=1
Object v3eb4 = exception
// [cov] f8780..f8780 insns=1 stmt=1
if (v3eb4 instanceof java.lang.Throwable) goto L_f8700
// [cov] f8784..f87a0 insns=8 stmt=1
L_f8784:
throw x20
// [cov] f87a4..f87ac insns=3 stmt=1
L_f87a4:
goto L_f87fc
// [cov] f87b0..f87b0 insns=1 stmt=1
L_f87b0:
if (x20 == 0) goto L_f87e4
// [cov] f87b4..f87dc insns=11 stmt=1
L_f87b4:
throw x20
// [cov] f87e0..f87e0 insns=1 stmt=1
goto L_f87fc
// [cov] f87e4..f87f8 insns=6 stmt=1
L_f87e4:
throw new NullPointerException()
// [cov] f87fc..f880c insns=5 stmt=0
L_f87fc:
// [cov] f8810..f882c insns=8 stmt=1
return
// [cov] f8830..f8830 insns=1 stmt=0
L_f8830:
