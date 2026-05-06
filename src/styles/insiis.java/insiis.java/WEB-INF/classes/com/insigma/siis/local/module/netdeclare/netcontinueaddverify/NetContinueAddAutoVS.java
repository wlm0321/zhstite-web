/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netcontinueaddverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccountBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearCal;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.common.entity.Ea30;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffSubsequentCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalAccountBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NetContinueAddAutoVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void AutoSave() {
/*     */     // Byte code:
/*     */     //   0: invokestatic getHBSession : ()Lcom/insigma/odin/framework/persistence/HBSession;
/*     */     //   3: astore_1
/*     */     //   4: new com/insigma/siis/local/module/netdeclare/netcontinueaddverify/NetContinueAddVS
/*     */     //   7: dup
/*     */     //   8: invokespecial <init> : ()V
/*     */     //   11: astore_2
/*     */     //   12: new com/insigma/siis/local/business/netdeclare/bs/NetContinueAddBS
/*     */     //   15: dup
/*     */     //   16: invokespecial <init> : ()V
/*     */     //   19: astore_3
/*     */     //   20: aload_3
/*     */     //   21: aconst_null
/*     */     //   22: aconst_null
/*     */     //   23: invokevirtual getConAddRegInfo : (Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;
/*     */     //   26: astore #4
/*     */     //   28: new com/insigma/siis/local/util/SysCal
/*     */     //   31: dup
/*     */     //   32: invokespecial <init> : ()V
/*     */     //   35: astore #5
/*     */     //   37: new com/insigma/siis/local/business/archivesmgmt/archivesbuild/bs/ShuXingAlterBS
/*     */     //   40: dup
/*     */     //   41: invokespecial <init> : ()V
/*     */     //   44: astore #6
/*     */     //   46: new com/insigma/siis/local/business/archivesmgmt/archivesbuild/bs/IdCardManageBS
/*     */     //   49: dup
/*     */     //   50: invokespecial <init> : ()V
/*     */     //   53: astore #7
/*     */     //   55: new com/insigma/siis/local/business/archivesmgmt/archivesbuild/bs/UnitsPublicBS
/*     */     //   58: dup
/*     */     //   59: invokespecial <init> : ()V
/*     */     //   62: astore #8
/*     */     //   64: new com/insigma/siis/local/business/netdeclare/bs/NetDeclarePublicBS
/*     */     //   67: dup
/*     */     //   68: invokespecial <init> : ()V
/*     */     //   71: astore #9
/*     */     //   73: new com/insigma/siis/local/business/netdeclare/bs/NetNewAddRegVerifyBS
/*     */     //   76: dup
/*     */     //   77: invokespecial <init> : ()V
/*     */     //   80: astore #10
/*     */     //   82: new java/util/ArrayList
/*     */     //   85: dup
/*     */     //   86: invokespecial <init> : ()V
/*     */     //   89: astore #11
/*     */     //   91: new java/util/ArrayList
/*     */     //   94: dup
/*     */     //   95: invokespecial <init> : ()V
/*     */     //   98: astore #12
/*     */     //   100: iconst_0
/*     */     //   101: istore #13
/*     */     //   103: ldc '00'
/*     */     //   105: astore #14
/*     */     //   107: iconst_0
/*     */     //   108: istore #15
/*     */     //   110: goto -> 1144
/*     */     //   113: aload #4
/*     */     //   115: iload #15
/*     */     //   117: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   122: astore #16
/*     */     //   124: aconst_null
/*     */     //   125: astore #17
/*     */     //   127: aconst_null
/*     */     //   128: astore #18
/*     */     //   130: aconst_null
/*     */     //   131: astore #19
/*     */     //   133: new com/insigma/siis/local/business/netdeclare/bs/NetConAddReg2DTO
/*     */     //   136: dup
/*     */     //   137: invokespecial <init> : ()V
/*     */     //   140: astore #20
/*     */     //   142: aload #20
/*     */     //   144: iconst_1
/*     */     //   145: invokevirtual setCheck : (Z)V
/*     */     //   148: aload #16
/*     */     //   150: checkcast [Ljava/lang/Object;
/*     */     //   153: iconst_0
/*     */     //   154: aaload
/*     */     //   155: checkcast java/math/BigDecimal
/*     */     //   158: astore #21
/*     */     //   160: aload #20
/*     */     //   162: aload #21
/*     */     //   164: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   167: invokevirtual setCae001 : (Ljava/lang/String;)V
/*     */     //   170: aload #20
/*     */     //   172: aload #16
/*     */     //   174: checkcast [Ljava/lang/Object;
/*     */     //   177: iconst_1
/*     */     //   178: aaload
/*     */     //   179: checkcast java/lang/String
/*     */     //   182: invokevirtual setCae003 : (Ljava/lang/String;)V
/*     */     //   185: aload #20
/*     */     //   187: aload #16
/*     */     //   189: checkcast [Ljava/lang/Object;
/*     */     //   192: iconst_2
/*     */     //   193: aaload
/*     */     //   194: checkcast java/lang/String
/*     */     //   197: invokevirtual setCae0005 : (Ljava/lang/String;)V
/*     */     //   200: aload #20
/*     */     //   202: aload #16
/*     */     //   204: checkcast [Ljava/lang/Object;
/*     */     //   207: iconst_3
/*     */     //   208: aaload
/*     */     //   209: checkcast java/lang/String
/*     */     //   212: invokevirtual setAab001 : (Ljava/lang/String;)V
/*     */     //   215: aload #20
/*     */     //   217: aload #16
/*     */     //   219: checkcast [Ljava/lang/Object;
/*     */     //   222: iconst_4
/*     */     //   223: aaload
/*     */     //   224: checkcast java/lang/String
/*     */     //   227: invokevirtual setAab004 : (Ljava/lang/String;)V
/*     */     //   230: aload #20
/*     */     //   232: aload #16
/*     */     //   234: checkcast [Ljava/lang/Object;
/*     */     //   237: iconst_5
/*     */     //   238: aaload
/*     */     //   239: checkcast java/lang/String
/*     */     //   242: invokevirtual setAab002 : (Ljava/lang/String;)V
/*     */     //   245: aload #20
/*     */     //   247: aload #16
/*     */     //   249: checkcast [Ljava/lang/Object;
/*     */     //   252: bipush #6
/*     */     //   254: aaload
/*     */     //   255: checkcast java/lang/String
/*     */     //   258: invokevirtual setAac001 : (Ljava/lang/String;)V
/*     */     //   261: aload #20
/*     */     //   263: aload #16
/*     */     //   265: checkcast [Ljava/lang/Object;
/*     */     //   268: bipush #7
/*     */     //   270: aaload
/*     */     //   271: checkcast java/lang/String
/*     */     //   274: invokevirtual setAac002 : (Ljava/lang/String;)V
/*     */     //   277: aload #20
/*     */     //   279: aload #16
/*     */     //   281: checkcast [Ljava/lang/Object;
/*     */     //   284: bipush #8
/*     */     //   286: aaload
/*     */     //   287: checkcast java/lang/String
/*     */     //   290: invokevirtual setAac003 : (Ljava/lang/String;)V
/*     */     //   293: aload #20
/*     */     //   295: aload #16
/*     */     //   297: checkcast [Ljava/lang/Object;
/*     */     //   300: bipush #9
/*     */     //   302: aaload
/*     */     //   303: checkcast java/lang/String
/*     */     //   306: invokevirtual setAac004 : (Ljava/lang/String;)V
/*     */     //   309: aload #20
/*     */     //   311: aload #16
/*     */     //   313: checkcast [Ljava/lang/Object;
/*     */     //   316: bipush #10
/*     */     //   318: aaload
/*     */     //   319: checkcast java/lang/String
/*     */     //   322: invokevirtual setAac006 : (Ljava/lang/String;)V
/*     */     //   325: aload #20
/*     */     //   327: aload #16
/*     */     //   329: checkcast [Ljava/lang/Object;
/*     */     //   332: bipush #12
/*     */     //   334: aaload
/*     */     //   335: checkcast java/lang/String
/*     */     //   338: invokevirtual setAac009 : (Ljava/lang/String;)V
/*     */     //   341: aload #16
/*     */     //   343: checkcast [Ljava/lang/Object;
/*     */     //   346: bipush #16
/*     */     //   348: aaload
/*     */     //   349: checkcast java/math/BigDecimal
/*     */     //   352: astore #22
/*     */     //   354: aload #20
/*     */     //   356: aload #22
/*     */     //   358: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   361: invokevirtual setAac039 : (Ljava/lang/String;)V
/*     */     //   364: aload #20
/*     */     //   366: aload #16
/*     */     //   368: checkcast [Ljava/lang/Object;
/*     */     //   371: bipush #17
/*     */     //   373: aaload
/*     */     //   374: checkcast java/lang/String
/*     */     //   377: invokevirtual setAac013 : (Ljava/lang/String;)V
/*     */     //   380: aload #20
/*     */     //   382: aload #16
/*     */     //   384: checkcast [Ljava/lang/Object;
/*     */     //   387: bipush #18
/*     */     //   389: aaload
/*     */     //   390: checkcast java/lang/String
/*     */     //   393: invokevirtual setAae035 : (Ljava/lang/String;)V
/*     */     //   396: aload #20
/*     */     //   398: aload #16
/*     */     //   400: checkcast [Ljava/lang/Object;
/*     */     //   403: bipush #19
/*     */     //   405: aaload
/*     */     //   406: checkcast java/lang/String
/*     */     //   409: invokevirtual setAae160 : (Ljava/lang/String;)V
/*     */     //   412: aload #20
/*     */     //   414: aload #16
/*     */     //   416: checkcast [Ljava/lang/Object;
/*     */     //   419: bipush #20
/*     */     //   421: aaload
/*     */     //   422: checkcast java/lang/String
/*     */     //   425: invokevirtual setAaz001 : (Ljava/lang/String;)V
/*     */     //   428: aload #20
/*     */     //   430: aload #16
/*     */     //   432: checkcast [Ljava/lang/Object;
/*     */     //   435: bipush #21
/*     */     //   437: aaload
/*     */     //   438: checkcast java/lang/String
/*     */     //   441: invokevirtual setAae147 : (Ljava/lang/String;)V
/*     */     //   444: iconst_1
/*     */     //   445: istore #13
/*     */     //   447: iload #13
/*     */     //   449: ifeq -> 968
/*     */     //   452: aload #14
/*     */     //   454: aload #20
/*     */     //   456: invokevirtual getAac001 : ()Ljava/lang/String;
/*     */     //   459: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   462: ifeq -> 505
/*     */     //   465: aload #20
/*     */     //   467: ldc '浜哄憳閲嶅!'
/*     */     //   469: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   472: aload #20
/*     */     //   474: ldc '浜哄憳閲嶅!'
/*     */     //   476: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   479: aload #20
/*     */     //   481: iconst_0
/*     */     //   482: invokevirtual setCheck : (Z)V
/*     */     //   485: aload #20
/*     */     //   487: ldc '1'
/*     */     //   489: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   492: aload #12
/*     */     //   494: aload #20
/*     */     //   496: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   501: pop
/*     */     //   502: goto -> 1141
/*     */     //   505: aload #20
/*     */     //   507: invokevirtual getAac001 : ()Ljava/lang/String;
/*     */     //   510: invokestatic parseLong : (Ljava/lang/String;)J
/*     */     //   513: invokestatic valueOf : (J)Ljava/lang/Long;
/*     */     //   516: astore #17
/*     */     //   518: aload #20
/*     */     //   520: invokevirtual getAac001 : ()Ljava/lang/String;
/*     */     //   523: astore #14
/*     */     //   525: aload #20
/*     */     //   527: invokevirtual getAaz001 : ()Ljava/lang/String;
/*     */     //   530: astore #18
/*     */     //   532: aload #20
/*     */     //   534: invokevirtual getAac002 : ()Ljava/lang/String;
/*     */     //   537: astore #19
/*     */     //   539: aload #7
/*     */     //   541: aload #19
/*     */     //   543: invokevirtual checkIdCard : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   546: astore #23
/*     */     //   548: aload #23
/*     */     //   550: ldc 'Error'
/*     */     //   552: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
/*     */     //   555: ifeq -> 598
/*     */     //   558: aload #20
/*     */     //   560: ldc '韬唤璇佹湁璇?
/*     */     //   562: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   565: aload #20
/*     */     //   567: ldc '韬唤璇佹湁璇?
/*     */     //   569: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   572: aload #20
/*     */     //   574: ldc '1'
/*     */     //   576: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   579: aload #20
/*     */     //   581: iconst_0
/*     */     //   582: invokevirtual setCheck : (Z)V
/*     */     //   585: aload #12
/*     */     //   587: aload #20
/*     */     //   589: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   594: pop
/*     */     //   595: goto -> 1141
/*     */     //   598: aload_3
/*     */     //   599: aload #17
/*     */     //   601: aload #18
/*     */     //   603: aload #23
/*     */     //   605: invokevirtual getError : (Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
/*     */     //   608: astore #24
/*     */     //   610: aload #24
/*     */     //   612: ldc '1'
/*     */     //   614: if_acmpne -> 641
/*     */     //   617: aload #20
/*     */     //   619: ldc '鑷皨鑱屼笟鍦ㄤ繚'
/*     */     //   621: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   624: aload #20
/*     */     //   626: ldc '鑷皨鑱屼笟鍦ㄤ繚'
/*     */     //   628: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   631: aload #20
/*     */     //   633: ldc '3'
/*     */     //   635: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   638: goto -> 914
/*     */     //   641: aload #24
/*     */     //   643: ldc '2'
/*     */     //   645: if_acmpne -> 678
/*     */     //   648: aload #20
/*     */     //   650: ldc '姝や汉闇€绐楀彛鍔炵悊'
/*     */     //   652: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   655: aload #20
/*     */     //   657: ldc '姝や汉闇€绐楀彛鍔炵悊'
/*     */     //   659: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   662: aload #20
/*     */     //   664: ldc '1'
/*     */     //   666: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   669: aload #20
/*     */     //   671: iconst_0
/*     */     //   672: invokevirtual setCheck : (Z)V
/*     */     //   675: goto -> 914
/*     */     //   678: aload #24
/*     */     //   680: ldc '4'
/*     */     //   682: if_acmpne -> 709
/*     */     //   685: aload #20
/*     */     //   687: ldc '鍩庝埂灞呬繚鍦ㄤ繚'
/*     */     //   689: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   692: aload #20
/*     */     //   694: ldc '鍩庝埂灞呬繚鍦ㄤ繚'
/*     */     //   696: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   699: aload #20
/*     */     //   701: ldc '4'
/*     */     //   703: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   706: goto -> 914
/*     */     //   709: aload #24
/*     */     //   711: ldc '5'
/*     */     //   713: if_acmpne -> 740
/*     */     //   716: aload #20
/*     */     //   718: ldc '鍩庝埂灞呬繚鍦ㄤ繚鍜岃嚜璋嬭亴涓氬湪淇?
/*     */     //   720: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   723: aload #20
/*     */     //   725: ldc '鍩庝埂灞呬繚鍦ㄤ繚鍜岃嚜璋嬭亴涓氬湪淇?
/*     */     //   727: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   730: aload #20
/*     */     //   732: ldc '5'
/*     */     //   734: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   737: goto -> 914
/*     */     //   740: aload #24
/*     */     //   742: ldc '7'
/*     */     //   744: if_acmpne -> 771
/*     */     //   747: aload #20
/*     */     //   749: ldc '997233鍖荤枟澶变笟鐧昏鍦ㄤ繚'
/*     */     //   751: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   754: aload #20
/*     */     //   756: ldc '997233鍖荤枟澶变笟鐧昏鍦ㄤ繚'
/*     */     //   758: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   761: aload #20
/*     */     //   763: ldc '7'
/*     */     //   765: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   768: goto -> 914
/*     */     //   771: aload #24
/*     */     //   773: ldc '3'
/*     */     //   775: if_acmpne -> 847
/*     */     //   778: aload #6
/*     */     //   780: aload #17
/*     */     //   782: ldc '20'
/*     */     //   784: invokevirtual medicalInsuranceInterrupt : (Ljava/lang/Long;Ljava/lang/String;)Ljava/lang/String;
/*     */     //   787: astore #25
/*     */     //   789: aload #25
/*     */     //   791: ldc 'false'
/*     */     //   793: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
/*     */     //   796: ifne -> 823
/*     */     //   799: aload #20
/*     */     //   801: ldc '鍖荤枟涓柇瓒呰繃3涓湀,鍖荤枟寰呴亣6涓湀鍚庝韩鍙楋紒'
/*     */     //   803: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   806: aload #20
/*     */     //   808: ldc '鍖荤枟涓柇瓒呰繃3涓湀,鍖荤枟寰呴亣鍋?涓湀鍚庝韩鍙楋紒'
/*     */     //   810: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   813: aload #20
/*     */     //   815: ldc '0'
/*     */     //   817: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   820: goto -> 914
/*     */     //   823: aload #20
/*     */     //   825: ldc '鍙互瀹℃牳锛?
/*     */     //   827: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   830: aload #20
/*     */     //   832: ldc '0'
/*     */     //   834: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   837: aload #20
/*     */     //   839: ldc ''
/*     */     //   841: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   844: goto -> 914
/*     */     //   847: aload #20
/*     */     //   849: new java/lang/StringBuilder
/*     */     //   852: dup
/*     */     //   853: ldc '鍦?
/*     */     //   855: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   858: aload #24
/*     */     //   860: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   863: ldc '鍗曚綅鍙備繚,涓嶈兘鐢虫姤!'
/*     */     //   865: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   868: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   871: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   874: aload #20
/*     */     //   876: new java/lang/StringBuilder
/*     */     //   879: dup
/*     */     //   880: ldc '鍦?
/*     */     //   882: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   885: aload #24
/*     */     //   887: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   890: ldc '鍗曚綅鍙備繚,涓嶈兘鐢虫姤!'
/*     */     //   892: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   895: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   898: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   901: aload #20
/*     */     //   903: iconst_0
/*     */     //   904: invokevirtual setCheck : (Z)V
/*     */     //   907: aload #20
/*     */     //   909: ldc '1'
/*     */     //   911: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   914: aload #8
/*     */     //   916: aload #17
/*     */     //   918: aload #20
/*     */     //   920: invokevirtual getAab001 : ()Ljava/lang/String;
/*     */     //   923: aload #5
/*     */     //   925: invokevirtual getOpym : ()Ljava/lang/Long;
/*     */     //   928: invokevirtual checkAac001 : (Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;)Z
/*     */     //   931: istore #25
/*     */     //   933: iload #25
/*     */     //   935: ifne -> 989
/*     */     //   938: aload #20
/*     */     //   940: ldc '鍦ㄥ悓涓€涓笟鍔℃湡鍚屼竴涓崟浣嶅仛杩囧鍑忓彉鍔紒'
/*     */     //   942: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   945: aload #20
/*     */     //   947: iconst_0
/*     */     //   948: invokevirtual setCheck : (Z)V
/*     */     //   951: aload #20
/*     */     //   953: ldc '1'
/*     */     //   955: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   958: aload #20
/*     */     //   960: ldc '鍦ㄥ悓涓€涓笟鍔℃湡鍚屼竴涓崟浣嶅仛杩囧鍑忓彉鍔紒'
/*     */     //   962: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   965: goto -> 989
/*     */     //   968: aload #20
/*     */     //   970: ldc ''
/*     */     //   972: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   975: aload #20
/*     */     //   977: ldc ''
/*     */     //   979: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   982: aload #20
/*     */     //   984: ldc ''
/*     */     //   986: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   989: aload #20
/*     */     //   991: invokevirtual getFlag : ()Ljava/lang/String;
/*     */     //   994: ldc '0'
/*     */     //   996: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   999: ifeq -> 1110
/*     */     //   1002: aload #20
/*     */     //   1004: invokevirtual getAae147 : ()Ljava/lang/String;
/*     */     //   1007: ldc '1'
/*     */     //   1009: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   1012: ifeq -> 1110
/*     */     //   1015: aload_3
/*     */     //   1016: aload #20
/*     */     //   1018: invokevirtual getAac001 : ()Ljava/lang/String;
/*     */     //   1021: invokestatic valueOf : (Ljava/lang/String;)Ljava/lang/Long;
/*     */     //   1024: invokevirtual checkBujiao : (Ljava/lang/Long;)Ljava/lang/String;
/*     */     //   1027: astore #23
/*     */     //   1029: aload #23
/*     */     //   1031: ldc '2'
/*     */     //   1033: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   1036: ifeq -> 1071
/*     */     //   1039: aload #20
/*     */     //   1041: ldc_w '宸叉湁缂磋垂璁板綍,涓嶅厑璁稿線鍓嶈ˉ缂翠竴涓湀'
/*     */     //   1044: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   1047: aload #20
/*     */     //   1049: ldc_w '宸叉湁缂磋垂璁板綍,涓嶅厑璁稿線鍓嶈ˉ缂翠竴涓湀'
/*     */     //   1052: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   1055: aload #20
/*     */     //   1057: ldc '1'
/*     */     //   1059: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   1062: aload #20
/*     */     //   1064: iconst_0
/*     */     //   1065: invokevirtual setCheck : (Z)V
/*     */     //   1068: goto -> 1110
/*     */     //   1071: aload #23
/*     */     //   1073: ldc '3'
/*     */     //   1075: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   1078: ifeq -> 1110
/*     */     //   1081: aload #20
/*     */     //   1083: ldc_w '宸叉湁鑷皨鑱屼笟缂磋垂璁板綍,涓嶅厑璁稿線鍓嶈ˉ缂翠竴涓湀'
/*     */     //   1086: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   1089: aload #20
/*     */     //   1091: ldc_w '宸叉湁鑷皨鑱屼笟缂磋垂璁板綍,涓嶅厑璁稿線鍓嶈ˉ缂翠竴涓湀'
/*     */     //   1094: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   1097: aload #20
/*     */     //   1099: ldc '1'
/*     */     //   1101: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   1104: aload #20
/*     */     //   1106: iconst_0
/*     */     //   1107: invokevirtual setCheck : (Z)V
/*     */     //   1110: aload #20
/*     */     //   1112: invokevirtual isCheck : ()Z
/*     */     //   1115: ifne -> 1131
/*     */     //   1118: aload #12
/*     */     //   1120: aload #20
/*     */     //   1122: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   1127: pop
/*     */     //   1128: goto -> 1141
/*     */     //   1131: aload #11
/*     */     //   1133: aload #20
/*     */     //   1135: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   1140: pop
/*     */     //   1141: iinc #15, 1
/*     */     //   1144: iload #15
/*     */     //   1146: aload #4
/*     */     //   1148: invokeinterface size : ()I
/*     */     //   1153: if_icmplt -> 113
/*     */     //   1156: ldc_w 'hzzdsh'
/*     */     //   1159: astore #15
/*     */     //   1161: aload #12
/*     */     //   1163: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   1168: astore #17
/*     */     //   1170: goto -> 1291
/*     */     //   1173: aload #17
/*     */     //   1175: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   1180: checkcast com/insigma/siis/local/business/netdeclare/bs/NetConAddReg2DTO
/*     */     //   1183: astore #16
/*     */     //   1185: aload_1
/*     */     //   1186: ldc_w com/insigma/siis/local/business/netdeclare/entity/NETAE10
/*     */     //   1189: aload #16
/*     */     //   1191: invokevirtual getCae001 : ()Ljava/lang/String;
/*     */     //   1194: invokestatic valueOf : (Ljava/lang/String;)Ljava/lang/Long;
/*     */     //   1197: invokevirtual get : (Ljava/lang/Class;Ljava/io/Serializable;)Ljava/lang/Object;
/*     */     //   1200: checkcast com/insigma/siis/local/business/netdeclare/entity/NETAE10
/*     */     //   1203: astore #18
/*     */     //   1205: aload #18
/*     */     //   1207: ldc_w '6'
/*     */     //   1210: invokevirtual setCAE006 : (Ljava/lang/String;)V
/*     */     //   1213: aload #18
/*     */     //   1215: aload #16
/*     */     //   1217: invokevirtual getCae009 : ()Ljava/lang/String;
/*     */     //   1220: invokevirtual setCAE009 : (Ljava/lang/String;)V
/*     */     //   1223: aload_1
/*     */     //   1224: aload #18
/*     */     //   1226: invokevirtual update : (Ljava/lang/Object;)V
/*     */     //   1229: new com/insigma/siis/local/business/netdeclare/entity/NETAE11
/*     */     //   1232: dup
/*     */     //   1233: invokespecial <init> : ()V
/*     */     //   1236: astore #19
/*     */     //   1238: aload #19
/*     */     //   1240: aload #16
/*     */     //   1242: invokevirtual getCae001 : ()Ljava/lang/String;
/*     */     //   1245: invokestatic valueOf : (Ljava/lang/String;)Ljava/lang/Long;
/*     */     //   1248: invokevirtual setCae001 : (Ljava/lang/Long;)V
/*     */     //   1251: aload #19
/*     */     //   1253: ldc_w '6'
/*     */     //   1256: invokevirtual setCae006 : (Ljava/lang/String;)V
/*     */     //   1259: aload #19
/*     */     //   1261: aload #15
/*     */     //   1263: invokevirtual setCae007 : (Ljava/lang/String;)V
/*     */     //   1266: aload #19
/*     */     //   1268: invokestatic getSysdate : ()Ljava/util/Date;
/*     */     //   1271: invokevirtual setCae008 : (Ljava/util/Date;)V
/*     */     //   1274: aload #19
/*     */     //   1276: aload #16
/*     */     //   1278: invokevirtual getCae009 : ()Ljava/lang/String;
/*     */     //   1281: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   1284: aload_1
/*     */     //   1285: aload #19
/*     */     //   1287: invokevirtual save : (Ljava/lang/Object;)Ljava/io/Serializable;
/*     */     //   1290: pop
/*     */     //   1291: aload #17
/*     */     //   1293: invokeinterface hasNext : ()Z
/*     */     //   1298: ifne -> 1173
/*     */     //   1301: new com/insigma/siis/local/business/netdeclare/bs/NetContinueAddAutoBS
/*     */     //   1304: dup
/*     */     //   1305: invokespecial <init> : ()V
/*     */     //   1308: astore #16
/*     */     //   1310: aload #11
/*     */     //   1312: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   1317: astore #18
/*     */     //   1319: goto -> 2627
/*     */     //   1322: aload #18
/*     */     //   1324: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   1329: checkcast com/insigma/siis/local/business/netdeclare/bs/NetConAddReg2DTO
/*     */     //   1332: astore #17
/*     */     //   1334: aload #17
/*     */     //   1336: invokevirtual getFlag : ()Ljava/lang/String;
/*     */     //   1339: astore #19
/*     */     //   1341: new com/insigma/siis/local/business/common/bs/BusinessLogDTO
/*     */     //   1344: dup
/*     */     //   1345: invokespecial <init> : ()V
/*     */     //   1348: astore #20
/*     */     //   1350: aload #20
/*     */     //   1352: ldc_w 'A40008'
/*     */     //   1355: invokevirtual setAaa121 : (Ljava/lang/String;)V
/*     */     //   1358: ldc_w 'SQ_AAZ002'
/*     */     //   1361: invokestatic getSequence : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1364: invokestatic valueOf : (Ljava/lang/String;)Ljava/lang/Long;
/*     */     //   1367: astore #21
/*     */     //   1369: new com/insigma/siis/local/business/common/entity/Ae02
/*     */     //   1372: dup
/*     */     //   1373: invokespecial <init> : ()V
/*     */     //   1376: astore #22
/*     */     //   1378: aload #22
/*     */     //   1380: aload #21
/*     */     //   1382: invokevirtual setAaz002 : (Ljava/lang/Long;)V
/*     */     //   1385: aload #22
/*     */     //   1387: ldc_w 'A40008'
/*     */     //   1390: invokevirtual setAaa121 : (Ljava/lang/String;)V
/*     */     //   1393: aload #22
/*     */     //   1395: aload #5
/*     */     //   1397: invokevirtual getOpym : ()Ljava/lang/Long;
/*     */     //   1400: invokevirtual setAae002 : (Ljava/lang/Long;)V
/*     */     //   1403: aload #22
/*     */     //   1405: aload #15
/*     */     //   1407: invokevirtual setAae011 : (Ljava/lang/String;)V
/*     */     //   1410: aload #22
/*     */     //   1412: invokestatic getSysdate : ()Ljava/util/Date;
/*     */     //   1415: invokevirtual setAae217 : (Ljava/util/Date;)V
/*     */     //   1418: aload #22
/*     */     //   1420: ldc '0'
/*     */     //   1422: invokevirtual setAae016 : (Ljava/lang/String;)V
/*     */     //   1425: aload_1
/*     */     //   1426: aload #22
/*     */     //   1428: invokevirtual save : (Ljava/lang/Object;)Ljava/io/Serializable;
/*     */     //   1431: pop
/*     */     //   1432: new com/insigma/odin/framework/sys/entity/Operationaudit
/*     */     //   1435: dup
/*     */     //   1436: invokespecial <init> : ()V
/*     */     //   1439: astore #23
/*     */     //   1441: ldc_w 'SB_OPSENO'
/*     */     //   1444: invokestatic getSequence : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1447: invokestatic valueOf : (Ljava/lang/String;)Ljava/lang/Long;
/*     */     //   1450: astore #24
/*     */     //   1452: aload #23
/*     */     //   1454: aload #24
/*     */     //   1456: invokevirtual setOpseno : (Ljava/lang/Long;)V
/*     */     //   1459: aload #23
/*     */     //   1461: aload #21
/*     */     //   1463: invokevirtual setSeno : (Ljava/lang/Long;)V
/*     */     //   1466: aload #23
/*     */     //   1468: ldc '0'
/*     */     //   1470: invokevirtual setAuflag : (Ljava/lang/String;)V
/*     */     //   1473: aload #23
/*     */     //   1475: aload #15
/*     */     //   1477: invokevirtual setAuuser : (Ljava/lang/String;)V
/*     */     //   1480: aload #23
/*     */     //   1482: invokestatic getSysdate : ()Ljava/util/Date;
/*     */     //   1485: invokevirtual setAudate : (Ljava/util/Date;)V
/*     */     //   1488: aload_1
/*     */     //   1489: aload #23
/*     */     //   1491: invokevirtual save : (Ljava/lang/Object;)Ljava/io/Serializable;
/*     */     //   1494: pop
/*     */     //   1495: new com/insigma/odin/framework/sys/entity/SbdsUserlog
/*     */     //   1498: dup
/*     */     //   1499: invokespecial <init> : ()V
/*     */     //   1502: astore #25
/*     */     //   1504: aload #25
/*     */     //   1506: aload #24
/*     */     //   1508: invokevirtual setOpseno : (Ljava/lang/Long;)V
/*     */     //   1511: aload #25
/*     */     //   1513: ldc_w 'wangshangshenbaozidongshenhe'
/*     */     //   1516: invokevirtual setFunctionid : (Ljava/lang/String;)V
/*     */     //   1519: aload #25
/*     */     //   1521: aload #5
/*     */     //   1523: invokevirtual getOpym : ()Ljava/lang/Long;
/*     */     //   1526: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   1529: invokestatic valueOf : (Ljava/lang/String;)Ljava/lang/Integer;
/*     */     //   1532: invokevirtual setAae002 : (Ljava/lang/Integer;)V
/*     */     //   1535: aload #25
/*     */     //   1537: aload #17
/*     */     //   1539: invokevirtual getAac001 : ()Ljava/lang/String;
/*     */     //   1542: invokevirtual setAac001 : (Ljava/lang/String;)V
/*     */     //   1545: aload #25
/*     */     //   1547: aload #17
/*     */     //   1549: invokevirtual getAaz001 : ()Ljava/lang/String;
/*     */     //   1552: invokevirtual setAab001 : (Ljava/lang/String;)V
/*     */     //   1555: aload #25
/*     */     //   1557: aload #15
/*     */     //   1559: invokevirtual setAae011 : (Ljava/lang/String;)V
/*     */     //   1562: aload #25
/*     */     //   1564: invokestatic getSysdate : ()Ljava/util/Date;
/*     */     //   1567: invokevirtual setAae036 : (Ljava/util/Date;)V
/*     */     //   1570: aload #25
/*     */     //   1572: ldc '0'
/*     */     //   1574: invokevirtual setEae024 : (Ljava/lang/String;)V
/*     */     //   1577: aload_1
/*     */     //   1578: aload #25
/*     */     //   1580: invokevirtual save : (Ljava/lang/Object;)Ljava/io/Serializable;
/*     */     //   1583: pop
/*     */     //   1584: aload #17
/*     */     //   1586: invokevirtual getCae001 : ()Ljava/lang/String;
/*     */     //   1589: invokestatic valueOf : (Ljava/lang/String;)Ljava/lang/Long;
/*     */     //   1592: astore #26
/*     */     //   1594: aload #19
/*     */     //   1596: ldc '0'
/*     */     //   1598: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
/*     */     //   1601: ifne -> 1655
/*     */     //   1604: aload #19
/*     */     //   1606: ldc '3'
/*     */     //   1608: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
/*     */     //   1611: ifne -> 1655
/*     */     //   1614: aload #19
/*     */     //   1616: ldc '4'
/*     */     //   1618: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
/*     */     //   1621: ifne -> 1655
/*     */     //   1624: aload #19
/*     */     //   1626: ldc '5'
/*     */     //   1628: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
/*     */     //   1631: ifne -> 1655
/*     */     //   1634: aload #19
/*     */     //   1636: ldc_w '6'
/*     */     //   1639: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
/*     */     //   1642: ifne -> 1655
/*     */     //   1645: aload #19
/*     */     //   1647: ldc '7'
/*     */     //   1649: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
/*     */     //   1652: ifeq -> 2532
/*     */     //   1655: aload #17
/*     */     //   1657: invokevirtual getAac001 : ()Ljava/lang/String;
/*     */     //   1660: invokestatic valueOf : (Ljava/lang/String;)Ljava/lang/Long;
/*     */     //   1663: astore #27
/*     */     //   1665: aload #17
/*     */     //   1667: invokevirtual getAaz001 : ()Ljava/lang/String;
/*     */     //   1670: invokestatic valueOf : (Ljava/lang/String;)Ljava/lang/Long;
/*     */     //   1673: astore #28
/*     */     //   1675: aload #19
/*     */     //   1677: ldc '3'
/*     */     //   1679: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
/*     */     //   1682: ifeq -> 1695
/*     */     //   1685: aload #16
/*     */     //   1687: aload #27
/*     */     //   1689: invokevirtual updateAc20Ea31 : (Ljava/lang/Long;)V
/*     */     //   1692: goto -> 1780
/*     */     //   1695: aload #19
/*     */     //   1697: ldc '4'
/*     */     //   1699: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
/*     */     //   1702: ifeq -> 1715
/*     */     //   1705: aload #16
/*     */     //   1707: aload #27
/*     */     //   1709: invokevirtual updatePersonInfo : (Ljava/lang/Long;)V
/*     */     //   1712: goto -> 1780
/*     */     //   1715: aload #19
/*     */     //   1717: ldc '5'
/*     */     //   1719: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
/*     */     //   1722: ifeq -> 1742
/*     */     //   1725: aload #16
/*     */     //   1727: aload #27
/*     */     //   1729: invokevirtual updateAc20Ea31 : (Ljava/lang/Long;)V
/*     */     //   1732: aload #16
/*     */     //   1734: aload #27
/*     */     //   1736: invokevirtual updatePersonInfo : (Ljava/lang/Long;)V
/*     */     //   1739: goto -> 1780
/*     */     //   1742: aload #19
/*     */     //   1744: ldc_w '6'
/*     */     //   1747: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
/*     */     //   1750: ifeq -> 1763
/*     */     //   1753: aload #16
/*     */     //   1755: aload #27
/*     */     //   1757: invokevirtual modifyAc20Ea31 : (Ljava/lang/Long;)V
/*     */     //   1760: goto -> 1780
/*     */     //   1763: aload #19
/*     */     //   1765: ldc '7'
/*     */     //   1767: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
/*     */     //   1770: ifeq -> 1780
/*     */     //   1773: aload #16
/*     */     //   1775: aload #27
/*     */     //   1777: invokevirtual alertAc20Ea31 : (Ljava/lang/Long;)V
/*     */     //   1780: ldc '5'
/*     */     //   1782: astore #29
/*     */     //   1784: aload #9
/*     */     //   1786: aload #26
/*     */     //   1788: aload #29
/*     */     //   1790: aload #15
/*     */     //   1792: aload #24
/*     */     //   1794: invokevirtual updateNet_ae02 : (Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V
/*     */     //   1797: aload #17
/*     */     //   1799: invokevirtual getAac013 : ()Ljava/lang/String;
/*     */     //   1802: astore #30
/*     */     //   1804: aload #17
/*     */     //   1806: invokevirtual getAae147 : ()Ljava/lang/String;
/*     */     //   1809: astore #31
/*     */     //   1811: aload #17
/*     */     //   1813: invokevirtual getAac039 : ()Ljava/lang/String;
/*     */     //   1816: invokestatic valueOf : (Ljava/lang/String;)Ljava/lang/Double;
/*     */     //   1819: astore #32
/*     */     //   1821: aload #10
/*     */     //   1823: aload #26
/*     */     //   1825: invokevirtual getRegInfo : (Ljava/lang/Long;)Ljava/util/List;
/*     */     //   1828: astore #33
/*     */     //   1830: iconst_0
/*     */     //   1831: istore #36
/*     */     //   1833: goto -> 2520
/*     */     //   1836: aload #33
/*     */     //   1838: iload #36
/*     */     //   1840: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   1845: checkcast com/insigma/siis/local/business/netdeclare/entity/NetAc22
/*     */     //   1848: invokevirtual getAAE140 : ()Ljava/lang/String;
/*     */     //   1851: astore #37
/*     */     //   1853: aload #37
/*     */     //   1855: ldc_w '50'
/*     */     //   1858: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   1861: ifeq -> 1885
/*     */     //   1864: aload #30
/*     */     //   1866: ldc '2'
/*     */     //   1868: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   1871: ifeq -> 1885
/*     */     //   1874: ldc2_w 5001
/*     */     //   1877: invokestatic valueOf : (J)Ljava/lang/Long;
/*     */     //   1880: astore #34
/*     */     //   1882: goto -> 1934
/*     */     //   1885: aload #37
/*     */     //   1887: ldc_w '50'
/*     */     //   1890: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   1893: ifeq -> 1917
/*     */     //   1896: aload #30
/*     */     //   1898: ldc '3'
/*     */     //   1900: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   1903: ifeq -> 1917
/*     */     //   1906: ldc2_w 5002
/*     */     //   1909: invokestatic valueOf : (J)Ljava/lang/Long;
/*     */     //   1912: astore #34
/*     */     //   1914: goto -> 1934
/*     */     //   1917: aload #33
/*     */     //   1919: iload #36
/*     */     //   1921: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   1926: checkcast com/insigma/siis/local/business/netdeclare/entity/NetAc22
/*     */     //   1929: invokevirtual getAAA042 : ()Ljava/lang/Long;
/*     */     //   1932: astore #34
/*     */     //   1934: aload_3
/*     */     //   1935: aload #34
/*     */     //   1937: invokevirtual getEzd001 : (Ljava/lang/Long;)Ljava/lang/String;
/*     */     //   1940: astore #35
/*     */     //   1942: aload_3
/*     */     //   1943: aload #27
/*     */     //   1945: aload #37
/*     */     //   1947: invokevirtual getAaz159 : (Ljava/lang/Long;Ljava/lang/String;)Ljava/lang/Long;
/*     */     //   1950: astore #38
/*     */     //   1952: aload #33
/*     */     //   1954: iload #36
/*     */     //   1956: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   1961: checkcast com/insigma/siis/local/business/netdeclare/entity/NetAc22
/*     */     //   1964: invokevirtual getAAC030 : ()Ljava/lang/String;
/*     */     //   1967: astore #39
/*     */     //   1969: aload #39
/*     */     //   1971: ldc_w '-'
/*     */     //   1974: invokevirtual split : (Ljava/lang/String;)[Ljava/lang/String;
/*     */     //   1977: astore #40
/*     */     //   1979: new java/lang/StringBuilder
/*     */     //   1982: dup
/*     */     //   1983: aload #40
/*     */     //   1985: iconst_0
/*     */     //   1986: aaload
/*     */     //   1987: invokestatic valueOf : (Ljava/lang/Object;)Ljava/lang/String;
/*     */     //   1990: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1993: aload #40
/*     */     //   1995: iconst_1
/*     */     //   1996: aaload
/*     */     //   1997: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   2000: aload #40
/*     */     //   2002: iconst_2
/*     */     //   2003: aaload
/*     */     //   2004: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   2007: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   2010: astore #41
/*     */     //   2012: aload_3
/*     */     //   2013: aload #27
/*     */     //   2015: aload #37
/*     */     //   2017: invokevirtual CheckPersonInfo : (Ljava/lang/Long;Ljava/lang/String;)Z
/*     */     //   2020: ifne -> 2218
/*     */     //   2023: ldc_w 'SQ_AAZ308'
/*     */     //   2026: invokestatic getSequence : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2029: invokestatic valueOf : (Ljava/lang/String;)Ljava/lang/Long;
/*     */     //   2032: astore #42
/*     */     //   2034: new com/insigma/siis/local/business/common/entity/Aa50
/*     */     //   2037: dup
/*     */     //   2038: invokespecial <init> : ()V
/*     */     //   2041: astore #43
/*     */     //   2043: aload #43
/*     */     //   2045: aload #42
/*     */     //   2047: invokevirtual setAaz308 : (Ljava/lang/Long;)V
/*     */     //   2050: aload #43
/*     */     //   2052: aload #21
/*     */     //   2054: invokevirtual setAaz002 : (Ljava/lang/Long;)V
/*     */     //   2057: aload #43
/*     */     //   2059: ldc_w 'AC21'
/*     */     //   2062: invokevirtual setAaz309 : (Ljava/lang/String;)V
/*     */     //   2065: aload #43
/*     */     //   2067: aload #15
/*     */     //   2069: invokevirtual setAae011 : (Ljava/lang/String;)V
/*     */     //   2072: aload #43
/*     */     //   2074: invokestatic getSysdate : ()Ljava/util/Date;
/*     */     //   2077: invokevirtual setAae036 : (Ljava/util/Date;)V
/*     */     //   2080: aload_1
/*     */     //   2081: aload #43
/*     */     //   2083: invokevirtual save : (Ljava/lang/Object;)Ljava/io/Serializable;
/*     */     //   2086: pop
/*     */     //   2087: new com/insigma/siis/local/business/archivesmgmt/archivesbuild/entity/Ac21
/*     */     //   2090: dup
/*     */     //   2091: invokespecial <init> : ()V
/*     */     //   2094: astore #44
/*     */     //   2096: aload #44
/*     */     //   2098: aload #38
/*     */     //   2100: invokevirtual setAaz159 : (Ljava/lang/Long;)V
/*     */     //   2103: aload #44
/*     */     //   2105: aload #42
/*     */     //   2107: invokevirtual setAaz308 : (Ljava/lang/Long;)V
/*     */     //   2110: aload #44
/*     */     //   2112: aload #27
/*     */     //   2114: invokevirtual setAac001 : (Ljava/lang/Long;)V
/*     */     //   2117: aload #44
/*     */     //   2119: aload #37
/*     */     //   2121: invokevirtual setAae140 : (Ljava/lang/String;)V
/*     */     //   2124: aload #44
/*     */     //   2126: ldc_w '330400'
/*     */     //   2129: invokevirtual setAaa027 : (Ljava/lang/String;)V
/*     */     //   2132: aload #44
/*     */     //   2134: ldc_w '01'
/*     */     //   2137: invokevirtual setAac050 : (Ljava/lang/String;)V
/*     */     //   2140: aload #44
/*     */     //   2142: ldc '0'
/*     */     //   2144: invokevirtual setEac070 : (Ljava/lang/String;)V
/*     */     //   2147: aload #44
/*     */     //   2149: lconst_0
/*     */     //   2150: invokestatic valueOf : (J)Ljava/lang/Long;
/*     */     //   2153: invokevirtual setAic001 : (Ljava/lang/Long;)V
/*     */     //   2156: aload #44
/*     */     //   2158: aload #5
/*     */     //   2160: invokevirtual getOpym : ()Ljava/lang/Long;
/*     */     //   2163: invokevirtual setAac033 : (Ljava/lang/Long;)V
/*     */     //   2166: aload #44
/*     */     //   2168: aload #5
/*     */     //   2170: invokevirtual getOpym : ()Ljava/lang/Long;
/*     */     //   2173: invokevirtual setAae030 : (Ljava/lang/Long;)V
/*     */     //   2176: aload #44
/*     */     //   2178: aload #5
/*     */     //   2180: invokevirtual getOpym : ()Ljava/lang/Long;
/*     */     //   2183: invokevirtual setAab050 : (Ljava/lang/Long;)V
/*     */     //   2186: aload #44
/*     */     //   2188: aload #5
/*     */     //   2190: invokevirtual getOpym : ()Ljava/lang/Long;
/*     */     //   2193: invokevirtual setAae206 : (Ljava/lang/Long;)V
/*     */     //   2196: aload #44
/*     */     //   2198: invokestatic getSysdate : ()Ljava/util/Date;
/*     */     //   2201: invokevirtual setAae036 : (Ljava/util/Date;)V
/*     */     //   2204: aload #44
/*     */     //   2206: aload #15
/*     */     //   2208: invokevirtual setAae011 : (Ljava/lang/String;)V
/*     */     //   2211: aload_1
/*     */     //   2212: aload #44
/*     */     //   2214: invokevirtual save : (Ljava/lang/Object;)Ljava/io/Serializable;
/*     */     //   2217: pop
/*     */     //   2218: ldc_w 'SQ_AAZ308'
/*     */     //   2221: invokestatic getSequence : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2224: invokestatic valueOf : (Ljava/lang/String;)Ljava/lang/Long;
/*     */     //   2227: astore #42
/*     */     //   2229: new com/insigma/siis/local/business/common/entity/Aa50
/*     */     //   2232: dup
/*     */     //   2233: invokespecial <init> : ()V
/*     */     //   2236: astore #43
/*     */     //   2238: aload #43
/*     */     //   2240: aload #42
/*     */     //   2242: invokevirtual setAaz308 : (Ljava/lang/Long;)V
/*     */     //   2245: aload #43
/*     */     //   2247: aload #21
/*     */     //   2249: invokevirtual setAaz002 : (Ljava/lang/Long;)V
/*     */     //   2252: aload #43
/*     */     //   2254: ldc_w 'AC22'
/*     */     //   2257: invokevirtual setAaz309 : (Ljava/lang/String;)V
/*     */     //   2260: aload #43
/*     */     //   2262: aload #15
/*     */     //   2264: invokevirtual setAae011 : (Ljava/lang/String;)V
/*     */     //   2267: aload #43
/*     */     //   2269: invokestatic getSysdate : ()Ljava/util/Date;
/*     */     //   2272: invokevirtual setAae036 : (Ljava/util/Date;)V
/*     */     //   2275: aload_1
/*     */     //   2276: aload #43
/*     */     //   2278: invokevirtual save : (Ljava/lang/Object;)Ljava/io/Serializable;
/*     */     //   2281: pop
/*     */     //   2282: new com/insigma/siis/local/business/archivesmgmt/archivesbuild/entity/Ac22
/*     */     //   2285: dup
/*     */     //   2286: invokespecial <init> : ()V
/*     */     //   2289: astore #44
/*     */     //   2291: aload #44
/*     */     //   2293: aload #42
/*     */     //   2295: invokevirtual setAaz308 : (Ljava/lang/Long;)V
/*     */     //   2298: aload #44
/*     */     //   2300: aload #38
/*     */     //   2302: invokevirtual setAaz159 : (Ljava/lang/Long;)V
/*     */     //   2305: aload #44
/*     */     //   2307: ldc_w '330400'
/*     */     //   2310: invokevirtual setAaa027 : (Ljava/lang/String;)V
/*     */     //   2313: aload #44
/*     */     //   2315: aload #28
/*     */     //   2317: invokevirtual setAaz001 : (Ljava/lang/Long;)V
/*     */     //   2320: aload #44
/*     */     //   2322: aload #27
/*     */     //   2324: invokevirtual setAac001 : (Ljava/lang/Long;)V
/*     */     //   2327: aload #44
/*     */     //   2329: aload #37
/*     */     //   2331: invokevirtual setAae140 : (Ljava/lang/String;)V
/*     */     //   2334: aload #44
/*     */     //   2336: aload #35
/*     */     //   2338: invokevirtual setEzd001 : (Ljava/lang/String;)V
/*     */     //   2341: aload #44
/*     */     //   2343: ldc_w '02'
/*     */     //   2346: invokevirtual setAac050 : (Ljava/lang/String;)V
/*     */     //   2349: aload #44
/*     */     //   2351: aload #30
/*     */     //   2353: invokevirtual setAac013 : (Ljava/lang/String;)V
/*     */     //   2356: aload #44
/*     */     //   2358: aload #34
/*     */     //   2360: invokevirtual setAaz289 : (Ljava/lang/Long;)V
/*     */     //   2363: aload #44
/*     */     //   2365: ldc '2'
/*     */     //   2367: invokevirtual setAab033 : (Ljava/lang/String;)V
/*     */     //   2370: aload #31
/*     */     //   2372: ifnull -> 2426
/*     */     //   2375: aload #31
/*     */     //   2377: ldc '1'
/*     */     //   2379: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   2382: ifeq -> 2426
/*     */     //   2385: aload #44
/*     */     //   2387: invokevirtual getAae140 : ()Ljava/lang/String;
/*     */     //   2390: ldc_w '10'
/*     */     //   2393: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   2396: ifeq -> 2426
/*     */     //   2399: aload #44
/*     */     //   2401: aload #5
/*     */     //   2403: invokevirtual getOpym : ()Ljava/lang/Long;
/*     */     //   2406: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   2409: invokestatic parseInt : (Ljava/lang/String;)I
/*     */     //   2412: iconst_m1
/*     */     //   2413: invokestatic addMonths : (II)I
/*     */     //   2416: i2l
/*     */     //   2417: invokestatic valueOf : (J)Ljava/lang/Long;
/*     */     //   2420: invokevirtual setAae030 : (Ljava/lang/Long;)V
/*     */     //   2423: goto -> 2436
/*     */     //   2426: aload #44
/*     */     //   2428: aload #5
/*     */     //   2430: invokevirtual getOpym : ()Ljava/lang/Long;
/*     */     //   2433: invokevirtual setAae030 : (Ljava/lang/Long;)V
/*     */     //   2436: aload #37
/*     */     //   2438: iconst_0
/*     */     //   2439: iconst_1
/*     */     //   2440: invokevirtual substring : (II)Ljava/lang/String;
/*     */     //   2443: ldc '2'
/*     */     //   2445: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
/*     */     //   2448: ifeq -> 2474
/*     */     //   2451: aload #44
/*     */     //   2453: aload #8
/*     */     //   2455: aload #34
/*     */     //   2457: aload #5
/*     */     //   2459: invokevirtual getOpym : ()Ljava/lang/Long;
/*     */     //   2462: invokevirtual getAic020ByPayBaseControl : (Ljava/lang/Long;Ljava/lang/Long;)Lcom/insigma/siis/local/business/archivesmgmt/archivesbuild/bs/CollectRuleDTO;
/*     */     //   2465: invokevirtual getAae180_lower : ()Ljava/lang/Double;
/*     */     //   2468: invokevirtual setAic020 : (Ljava/lang/Double;)V
/*     */     //   2471: goto -> 2481
/*     */     //   2474: aload #44
/*     */     //   2476: aload #32
/*     */     //   2478: invokevirtual setAic020 : (Ljava/lang/Double;)V
/*     */     //   2481: aload #44
/*     */     //   2483: ldc_w 'SQ_AAZ157'
/*     */     //   2486: invokestatic getSequence : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2489: invokestatic valueOf : (Ljava/lang/String;)Ljava/lang/Long;
/*     */     //   2492: invokevirtual setAaz157 : (Ljava/lang/Long;)V
/*     */     //   2495: aload #44
/*     */     //   2497: invokestatic getSysdate : ()Ljava/util/Date;
/*     */     //   2500: invokevirtual setAae036 : (Ljava/util/Date;)V
/*     */     //   2503: aload #44
/*     */     //   2505: aload #15
/*     */     //   2507: invokevirtual setAae011 : (Ljava/lang/String;)V
/*     */     //   2510: aload_1
/*     */     //   2511: aload #44
/*     */     //   2513: invokevirtual save : (Ljava/lang/Object;)Ljava/io/Serializable;
/*     */     //   2516: pop
/*     */     //   2517: iinc #36, 1
/*     */     //   2520: iload #36
/*     */     //   2522: aload #33
/*     */     //   2524: invokeinterface size : ()I
/*     */     //   2529: if_icmplt -> 1836
/*     */     //   2532: aload_1
/*     */     //   2533: ldc_w com/insigma/siis/local/business/netdeclare/entity/NETAE10
/*     */     //   2536: aload #26
/*     */     //   2538: invokevirtual get : (Ljava/lang/Class;Ljava/io/Serializable;)Ljava/lang/Object;
/*     */     //   2541: checkcast com/insigma/siis/local/business/netdeclare/entity/NETAE10
/*     */     //   2544: astore #27
/*     */     //   2546: aload #27
/*     */     //   2548: ldc '5'
/*     */     //   2550: invokevirtual setCAE006 : (Ljava/lang/String;)V
/*     */     //   2553: aload #27
/*     */     //   2555: ldc_w '瀹℃牳閫氳繃锛?
/*     */     //   2558: invokevirtual setCAE009 : (Ljava/lang/String;)V
/*     */     //   2561: aload_1
/*     */     //   2562: aload #27
/*     */     //   2564: invokevirtual update : (Ljava/lang/Object;)V
/*     */     //   2567: new com/insigma/siis/local/business/netdeclare/entity/NETAE11
/*     */     //   2570: dup
/*     */     //   2571: invokespecial <init> : ()V
/*     */     //   2574: astore #28
/*     */     //   2576: aload #28
/*     */     //   2578: aload #26
/*     */     //   2580: invokevirtual setCae001 : (Ljava/lang/Long;)V
/*     */     //   2583: aload #28
/*     */     //   2585: ldc '5'
/*     */     //   2587: invokevirtual setCae006 : (Ljava/lang/String;)V
/*     */     //   2590: aload #28
/*     */     //   2592: aload #15
/*     */     //   2594: invokevirtual setCae007 : (Ljava/lang/String;)V
/*     */     //   2597: aload #28
/*     */     //   2599: invokestatic getSysdate : ()Ljava/util/Date;
/*     */     //   2602: invokevirtual setCae008 : (Ljava/util/Date;)V
/*     */     //   2605: aload_1
/*     */     //   2606: aload #28
/*     */     //   2608: invokevirtual save : (Ljava/lang/Object;)Ljava/io/Serializable;
/*     */     //   2611: pop
/*     */     //   2612: aload_1
/*     */     //   2613: invokevirtual flush : ()V
/*     */     //   2616: goto -> 2627
/*     */     //   2619: astore #21
/*     */     //   2621: aload #21
/*     */     //   2623: invokevirtual getMessage : ()Ljava/lang/String;
/*     */     //   2626: pop
/*     */     //   2627: aload #18
/*     */     //   2629: invokeinterface hasNext : ()Z
/*     */     //   2634: ifne -> 1322
/*     */     //   2637: goto -> 2646
/*     */     //   2640: astore_3
/*     */     //   2641: aload_3
/*     */     //   2642: invokevirtual getMessage : ()Ljava/lang/String;
/*     */     //   2645: pop
/*     */     //   2646: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #59	-> 0
/*     */     //   #60	-> 4
/*     */     //   #63	-> 12
/*     */     //   #64	-> 20
/*     */     //   #66	-> 28
/*     */     //   #67	-> 37
/*     */     //   #68	-> 46
/*     */     //   #69	-> 55
/*     */     //   #70	-> 64
/*     */     //   #71	-> 73
/*     */     //   #72	-> 82
/*     */     //   #73	-> 91
/*     */     //   #74	-> 100
/*     */     //   #75	-> 103
/*     */     //   #76	-> 107
/*     */     //   #77	-> 113
/*     */     //   #78	-> 124
/*     */     //   #79	-> 127
/*     */     //   #80	-> 130
/*     */     //   #81	-> 133
/*     */     //   #82	-> 142
/*     */     //   #84	-> 148
/*     */     //   #85	-> 160
/*     */     //   #87	-> 170
/*     */     //   #88	-> 185
/*     */     //   #89	-> 200
/*     */     //   #90	-> 215
/*     */     //   #91	-> 230
/*     */     //   #93	-> 245
/*     */     //   #94	-> 261
/*     */     //   #95	-> 277
/*     */     //   #96	-> 293
/*     */     //   #97	-> 309
/*     */     //   #98	-> 325
/*     */     //   #100	-> 341
/*     */     //   #101	-> 354
/*     */     //   #103	-> 364
/*     */     //   #104	-> 380
/*     */     //   #105	-> 396
/*     */     //   #106	-> 412
/*     */     //   #107	-> 428
/*     */     //   #108	-> 444
/*     */     //   #109	-> 447
/*     */     //   #110	-> 452
/*     */     //   #111	-> 465
/*     */     //   #112	-> 472
/*     */     //   #113	-> 479
/*     */     //   #114	-> 485
/*     */     //   #115	-> 492
/*     */     //   #116	-> 502
/*     */     //   #118	-> 505
/*     */     //   #119	-> 518
/*     */     //   #120	-> 525
/*     */     //   #121	-> 532
/*     */     //   #122	-> 539
/*     */     //   #123	-> 548
/*     */     //   #124	-> 558
/*     */     //   #125	-> 565
/*     */     //   #126	-> 572
/*     */     //   #127	-> 579
/*     */     //   #128	-> 585
/*     */     //   #129	-> 595
/*     */     //   #131	-> 598
/*     */     //   #132	-> 610
/*     */     //   #133	-> 617
/*     */     //   #134	-> 624
/*     */     //   #135	-> 631
/*     */     //   #136	-> 641
/*     */     //   #137	-> 648
/*     */     //   #138	-> 655
/*     */     //   #139	-> 662
/*     */     //   #140	-> 669
/*     */     //   #141	-> 678
/*     */     //   #142	-> 685
/*     */     //   #143	-> 692
/*     */     //   #144	-> 699
/*     */     //   #145	-> 709
/*     */     //   #146	-> 716
/*     */     //   #147	-> 723
/*     */     //   #148	-> 730
/*     */     //   #149	-> 740
/*     */     //   #150	-> 747
/*     */     //   #151	-> 754
/*     */     //   #152	-> 761
/*     */     //   #153	-> 771
/*     */     //   #154	-> 778
/*     */     //   #156	-> 789
/*     */     //   #157	-> 799
/*     */     //   #158	-> 806
/*     */     //   #159	-> 813
/*     */     //   #161	-> 823
/*     */     //   #162	-> 830
/*     */     //   #163	-> 837
/*     */     //   #166	-> 847
/*     */     //   #167	-> 874
/*     */     //   #168	-> 901
/*     */     //   #169	-> 907
/*     */     //   #171	-> 914
/*     */     //   #172	-> 933
/*     */     //   #173	-> 938
/*     */     //   #174	-> 945
/*     */     //   #175	-> 951
/*     */     //   #176	-> 958
/*     */     //   #179	-> 968
/*     */     //   #180	-> 975
/*     */     //   #181	-> 982
/*     */     //   #183	-> 989
/*     */     //   #184	-> 1002
/*     */     //   #185	-> 1015
/*     */     //   #186	-> 1029
/*     */     //   #187	-> 1039
/*     */     //   #188	-> 1047
/*     */     //   #189	-> 1055
/*     */     //   #190	-> 1062
/*     */     //   #191	-> 1071
/*     */     //   #192	-> 1081
/*     */     //   #193	-> 1089
/*     */     //   #194	-> 1097
/*     */     //   #195	-> 1104
/*     */     //   #200	-> 1110
/*     */     //   #202	-> 1118
/*     */     //   #205	-> 1131
/*     */     //   #76	-> 1141
/*     */     //   #211	-> 1156
/*     */     //   #212	-> 1161
/*     */     //   #213	-> 1185
/*     */     //   #214	-> 1205
/*     */     //   #215	-> 1213
/*     */     //   #216	-> 1223
/*     */     //   #217	-> 1229
/*     */     //   #219	-> 1238
/*     */     //   #220	-> 1251
/*     */     //   #221	-> 1259
/*     */     //   #222	-> 1266
/*     */     //   #223	-> 1274
/*     */     //   #224	-> 1284
/*     */     //   #212	-> 1291
/*     */     //   #226	-> 1301
/*     */     //   #227	-> 1310
/*     */     //   #228	-> 1334
/*     */     //   #229	-> 1341
/*     */     //   #230	-> 1350
/*     */     //   #238	-> 1358
/*     */     //   #239	-> 1369
/*     */     //   #240	-> 1378
/*     */     //   #241	-> 1385
/*     */     //   #242	-> 1393
/*     */     //   #243	-> 1403
/*     */     //   #244	-> 1410
/*     */     //   #245	-> 1418
/*     */     //   #246	-> 1425
/*     */     //   #248	-> 1432
/*     */     //   #249	-> 1441
/*     */     //   #250	-> 1452
/*     */     //   #251	-> 1459
/*     */     //   #252	-> 1466
/*     */     //   #253	-> 1473
/*     */     //   #254	-> 1480
/*     */     //   #255	-> 1488
/*     */     //   #257	-> 1495
/*     */     //   #259	-> 1504
/*     */     //   #260	-> 1511
/*     */     //   #261	-> 1519
/*     */     //   #262	-> 1535
/*     */     //   #263	-> 1545
/*     */     //   #264	-> 1555
/*     */     //   #265	-> 1562
/*     */     //   #266	-> 1570
/*     */     //   #267	-> 1577
/*     */     //   #269	-> 1584
/*     */     //   #270	-> 1594
/*     */     //   #271	-> 1634
/*     */     //   #273	-> 1655
/*     */     //   #274	-> 1665
/*     */     //   #275	-> 1675
/*     */     //   #276	-> 1685
/*     */     //   #277	-> 1695
/*     */     //   #278	-> 1705
/*     */     //   #279	-> 1715
/*     */     //   #280	-> 1725
/*     */     //   #281	-> 1732
/*     */     //   #282	-> 1742
/*     */     //   #283	-> 1753
/*     */     //   #284	-> 1763
/*     */     //   #285	-> 1773
/*     */     //   #288	-> 1780
/*     */     //   #289	-> 1784
/*     */     //   #290	-> 1797
/*     */     //   #291	-> 1804
/*     */     //   #292	-> 1811
/*     */     //   #293	-> 1821
/*     */     //   #296	-> 1830
/*     */     //   #297	-> 1836
/*     */     //   #298	-> 1853
/*     */     //   #299	-> 1874
/*     */     //   #300	-> 1885
/*     */     //   #301	-> 1906
/*     */     //   #303	-> 1917
/*     */     //   #306	-> 1934
/*     */     //   #307	-> 1942
/*     */     //   #308	-> 1952
/*     */     //   #309	-> 1969
/*     */     //   #310	-> 1979
/*     */     //   #312	-> 2012
/*     */     //   #313	-> 2023
/*     */     //   #314	-> 2034
/*     */     //   #315	-> 2043
/*     */     //   #316	-> 2050
/*     */     //   #317	-> 2057
/*     */     //   #318	-> 2065
/*     */     //   #319	-> 2072
/*     */     //   #320	-> 2080
/*     */     //   #322	-> 2087
/*     */     //   #323	-> 2096
/*     */     //   #324	-> 2103
/*     */     //   #325	-> 2110
/*     */     //   #326	-> 2117
/*     */     //   #327	-> 2124
/*     */     //   #328	-> 2132
/*     */     //   #329	-> 2140
/*     */     //   #330	-> 2147
/*     */     //   #331	-> 2156
/*     */     //   #332	-> 2166
/*     */     //   #333	-> 2176
/*     */     //   #334	-> 2186
/*     */     //   #335	-> 2196
/*     */     //   #336	-> 2204
/*     */     //   #337	-> 2211
/*     */     //   #340	-> 2218
/*     */     //   #341	-> 2229
/*     */     //   #342	-> 2238
/*     */     //   #343	-> 2245
/*     */     //   #344	-> 2252
/*     */     //   #345	-> 2260
/*     */     //   #346	-> 2267
/*     */     //   #347	-> 2275
/*     */     //   #349	-> 2282
/*     */     //   #350	-> 2291
/*     */     //   #351	-> 2298
/*     */     //   #352	-> 2305
/*     */     //   #353	-> 2313
/*     */     //   #354	-> 2320
/*     */     //   #355	-> 2327
/*     */     //   #356	-> 2334
/*     */     //   #357	-> 2341
/*     */     //   #358	-> 2349
/*     */     //   #359	-> 2356
/*     */     //   #360	-> 2363
/*     */     //   #361	-> 2370
/*     */     //   #362	-> 2399
/*     */     //   #364	-> 2426
/*     */     //   #367	-> 2436
/*     */     //   #368	-> 2451
/*     */     //   #370	-> 2474
/*     */     //   #373	-> 2481
/*     */     //   #374	-> 2483
/*     */     //   #373	-> 2489
/*     */     //   #375	-> 2495
/*     */     //   #376	-> 2503
/*     */     //   #377	-> 2510
/*     */     //   #296	-> 2517
/*     */     //   #384	-> 2532
/*     */     //   #385	-> 2546
/*     */     //   #386	-> 2553
/*     */     //   #387	-> 2561
/*     */     //   #388	-> 2567
/*     */     //   #389	-> 2576
/*     */     //   #390	-> 2583
/*     */     //   #391	-> 2590
/*     */     //   #392	-> 2597
/*     */     //   #393	-> 2605
/*     */     //   #394	-> 2612
/*     */     //   #398	-> 2619
/*     */     //   #399	-> 2621
/*     */     //   #227	-> 2627
/*     */     //   #406	-> 2640
/*     */     //   #408	-> 2641
/*     */     //   #411	-> 2646
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	2647	0	this	Lcom/insigma/siis/local/module/netdeclare/netcontinueaddverify/NetContinueAddAutoVS;
/*     */     //   4	2643	1	sess	Lcom/insigma/odin/framework/persistence/HBSession;
/*     */     //   12	2635	2	vs	Lcom/insigma/siis/local/module/netdeclare/netcontinueaddverify/NetContinueAddVS;
/*     */     //   20	2620	3	bs	Lcom/insigma/siis/local/business/netdeclare/bs/NetContinueAddBS;
/*     */     //   28	2612	4	listaddinfo	Ljava/util/List;
/*     */     //   37	2603	5	syscal	Lcom/insigma/siis/local/util/SysCal;
/*     */     //   46	2594	6	alert	Lcom/insigma/siis/local/business/archivesmgmt/archivesbuild/bs/ShuXingAlterBS;
/*     */     //   55	2585	7	idCardManageBS	Lcom/insigma/siis/local/business/archivesmgmt/archivesbuild/bs/IdCardManageBS;
/*     */     //   64	2576	8	payBs	Lcom/insigma/siis/local/business/archivesmgmt/archivesbuild/bs/UnitsPublicBS;
/*     */     //   73	2567	9	ndpbs	Lcom/insigma/siis/local/business/netdeclare/bs/NetDeclarePublicBS;
/*     */     //   82	2558	10	netbs	Lcom/insigma/siis/local/business/netdeclare/bs/NetNewAddRegVerifyBS;
/*     */     //   91	2549	11	rtList_Succ	Ljava/util/List;
/*     */     //   100	2540	12	rtList_Fail	Ljava/util/List;
/*     */     //   103	2537	13	bool	Z
/*     */     //   107	2533	14	aac001_1	Ljava/lang/String;
/*     */     //   110	1046	15	i	I
/*     */     //   124	1017	16	obj	Ljava/lang/Object;
/*     */     //   127	1014	17	aac001	Ljava/lang/Long;
/*     */     //   130	1011	18	aaz001	Ljava/lang/String;
/*     */     //   133	1008	19	aae135	Ljava/lang/String;
/*     */     //   142	999	20	dto	Lcom/insigma/siis/local/business/netdeclare/bs/NetConAddReg2DTO;
/*     */     //   160	981	21	cae001_	Ljava/math/BigDecimal;
/*     */     //   354	787	22	aac039	Ljava/math/BigDecimal;
/*     */     //   548	420	23	aae135_new	Ljava/lang/String;
/*     */     //   610	358	24	msg	Ljava/lang/String;
/*     */     //   789	58	25	rybm	Ljava/lang/String;
/*     */     //   933	35	25	flag	Z
/*     */     //   1029	81	23	bjbz	Ljava/lang/String;
/*     */     //   1161	1479	15	name	Ljava/lang/String;
/*     */     //   1185	106	16	conaddDTO	Lcom/insigma/siis/local/business/netdeclare/bs/NetConAddReg2DTO;
/*     */     //   1205	86	18	net	Lcom/insigma/siis/local/business/netdeclare/entity/NETAE10;
/*     */     //   1238	53	19	ae11	Lcom/insigma/siis/local/business/netdeclare/entity/NETAE11;
/*     */     //   1310	1330	16	autobs	Lcom/insigma/siis/local/business/netdeclare/bs/NetContinueAddAutoBS;
/*     */     //   1334	1293	17	conaddDTO	Lcom/insigma/siis/local/business/netdeclare/bs/NetConAddReg2DTO;
/*     */     //   1341	1286	19	flag	Ljava/lang/String;
/*     */     //   1350	1277	20	logDto	Lcom/insigma/siis/local/business/common/bs/BusinessLogDTO;
/*     */     //   1369	1250	21	aaz002	Ljava/lang/Long;
/*     */     //   1378	1241	22	ae02	Lcom/insigma/siis/local/business/common/entity/Ae02;
/*     */     //   1441	1178	23	audit	Lcom/insigma/odin/framework/sys/entity/Operationaudit;
/*     */     //   1452	1167	24	opseno	Ljava/lang/Long;
/*     */     //   1504	1115	25	log	Lcom/insigma/odin/framework/sys/entity/SbdsUserlog;
/*     */     //   1594	1025	26	cae001	Ljava/lang/Long;
/*     */     //   1665	867	27	aac001	Ljava/lang/Long;
/*     */     //   1675	857	28	aab001	Ljava/lang/Long;
/*     */     //   1784	748	29	cae006	Ljava/lang/String;
/*     */     //   1804	728	30	aac013	Ljava/lang/String;
/*     */     //   1811	721	31	aae147	Ljava/lang/String;
/*     */     //   1821	711	32	aic020	Ljava/lang/Double;
/*     */     //   1830	702	33	netList	Ljava/util/List;
/*     */     //   1882	3	34	aaz289	Ljava/lang/Long;
/*     */     //   1914	3	34	aaz289	Ljava/lang/Long;
/*     */     //   1934	586	34	aaz289	Ljava/lang/Long;
/*     */     //   1942	578	35	ezd001	Ljava/lang/String;
/*     */     //   1833	699	36	j	I
/*     */     //   1853	664	37	aae140	Ljava/lang/String;
/*     */     //   1952	565	38	aaz159	Ljava/lang/Long;
/*     */     //   1969	548	39	aac0300	Ljava/lang/String;
/*     */     //   1979	538	40	aae	[Ljava/lang/String;
/*     */     //   2012	505	41	aac030	Ljava/lang/String;
/*     */     //   2034	184	42	aaz308_ac21	Ljava/lang/Long;
/*     */     //   2043	175	43	aa50	Lcom/insigma/siis/local/business/common/entity/Aa50;
/*     */     //   2096	122	44	ac21	Lcom/insigma/siis/local/business/archivesmgmt/archivesbuild/entity/Ac21;
/*     */     //   2229	288	42	aaz308_ac22	Ljava/lang/Long;
/*     */     //   2238	279	43	aa50	Lcom/insigma/siis/local/business/common/entity/Aa50;
/*     */     //   2291	226	44	ac22	Lcom/insigma/siis/local/business/archivesmgmt/archivesbuild/entity/Ac22;
/*     */     //   2546	73	27	net	Lcom/insigma/siis/local/business/netdeclare/entity/NETAE10;
/*     */     //   2576	43	28	ae11	Lcom/insigma/siis/local/business/netdeclare/entity/NETAE11;
/*     */     //   2621	6	21	e	Ljava/lang/Exception;
/*     */     //   2641	5	3	e	Ljava/lang/Exception;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   91	2549	11	rtList_Succ	Ljava/util/List<Lcom/insigma/siis/local/business/netdeclare/bs/NetConAddReg2DTO;>;
/*     */     //   100	2540	12	rtList_Fail	Ljava/util/List<Lcom/insigma/siis/local/business/netdeclare/bs/NetConAddReg2DTO;>;
/*     */     //   1830	702	33	netList	Ljava/util/List<Lcom/insigma/siis/local/business/netdeclare/entity/NetAc22;>;
/*     */     // Exception table:
/*     */     //   from	to	target	type
/*     */     //   12	2637	2640	java/lang/Exception
/*     */     //   1358	2616	2619	java/lang/Exception
/*     */   }
/*     */   
/*     */   public void AutoAudit() {
/* 415 */     HBSession session = HBUtil.getHBSession();
/* 416 */     UnemploymentBS ubs = new UnemploymentBS();
/* 417 */     Query query_Ae02 = session.createQuery(" from Ae02 a where a.aaa121='A40008' and a.aae002=201403 and a.aae016='0' and a.aae011='hzzdsh'");
/* 418 */     List<Ae02> list_ae02 = query_Ae02.list();
/* 419 */     if (!list_ae02.isEmpty())
/*     */     {
/* 421 */       for (Ae02 ae02 : list_ae02) {
/*     */         try {
/* 423 */           Long aaz002 = ae02.getAaz002();
/* 424 */           SysCal syscal = new SysCal();
/* 425 */           ArchivesPublicBS bs = new ArchivesPublicBS();
/* 426 */           Query query = session
/* 427 */             .createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 428 */           query.setLong("aaz002", aaz002.longValue());
/* 429 */           List<Aa50> listAa50 = query.list();
/* 430 */           List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 431 */           List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 432 */           Long aaz001 = null;
/* 433 */           Long aac001_1 = null;
/* 434 */           if (listAa50.size() <= 0) {
/* 435 */             throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */           }
/* 437 */           for (int i = 0; i < listAa50.size(); i++) {
/* 438 */             Aa50 aa50 = listAa50.get(i);
/* 439 */             if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 440 */               Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 441 */               Ac02DTO ac02 = new Ac02DTO();
/* 442 */               CopyEventBeanExtends.copy(ac21, ac02);
/* 443 */               ac02.setEaz132("1");
/* 444 */               ac02.setAac008("1");
/* 445 */               ac02.setAae031(ac21.getAae030());
/* 446 */               list_ac02.add(ac02);
/* 447 */             } else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 448 */               Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 449 */               Ac20DTO ac20 = new Ac20DTO();
/* 450 */               CopyEventBeanExtends.copy(ac22, ac20);
/* 451 */               ac20.setEaz132("1");
/* 452 */               ac20.setAac031("1");
/* 453 */               ac20.setAae031(ac22.getAae030());
/* 454 */               list_ac20.add(ac20);
/*     */             } 
/*     */           } 
/*     */           
/* 458 */           if (!list_ac02.isEmpty()) {
/* 459 */             Long aac001 = ((Ac02DTO)list_ac02.get(0)).getAac001();
/* 460 */             Query query_Ac02 = session.createQuery("from Ac02 a where  a.aac008='4' and a.aac001=:aac001").setLong("aac001", aac001.longValue());
/* 461 */             List<Ac02> list_Ac02Old = query_Ac02.list();
/* 462 */             for (Ac02 ac02 : list_Ac02Old) {
/* 463 */               Ea30 ea30 = new Ea30();
/* 464 */               CopyEventBeanExtends.copy(ac02, ea30);
/* 465 */               ea30.setEac124(Long.valueOf(HBUtil.getSequence("SQ_EAC124")));
/* 466 */               ea30.setAae031(syscal.getOpym());
/* 467 */               session.save(ea30);
/* 468 */               session.delete(ac02);
/*     */             } 
/*     */           } 
/* 471 */           for (Ac02DTO ac02dto : list_ac02) {
/* 472 */             Ac02 ac02 = new Ac02();
/* 473 */             CopyEventBeanExtends.copy(ac02dto, ac02);
/* 474 */             session.save(ac02);
/* 475 */             if ("1".equalsIgnoreCase(ac02.getEaz132()) && 
/* 476 */               "1".equalsIgnoreCase(ac02.getEac086()) && 
/* 477 */               "1".equalsIgnoreCase(ac02.getAac008()) && !"21".equalsIgnoreCase(ac02.getAae140())) {
/* 478 */               if (ac02.getAae206() == null)
/* 479 */                 ac02.setAae206(syscal.getOpym()); 
/* 480 */               AccountBS.createAccount(ac02);
/*     */             } 
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 490 */           if (!list_ac20.isEmpty()) {
/* 491 */             Long aac001 = ((Ac20DTO)list_ac20.get(0)).getAac001();
/* 492 */             Query query_Ac20 = session.createQuery("from Ac20 a where  a.aac031='3' and a.aac001=:aac001").setLong("aac001", aac001.longValue());
/* 493 */             List<Ac20> list_Ac20Old = query_Ac20.list();
/* 494 */             for (Ac20 ac20 : list_Ac20Old) {
/* 495 */               Ea31 ea31 = new Ea31();
/* 496 */               CopyEventBeanExtends.copy(ac20, ea31);
/* 497 */               ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 498 */               ea31.setAae031(syscal.getOpym());
/* 499 */               session.save(ea31);
/* 500 */               session.delete(ac20);
/*     */             } 
/*     */           } 
/* 503 */           for (Ac20DTO ac20dto : list_ac20) {
/* 504 */             Ac20 ac20 = new Ac20();
/* 505 */             CopyEventBeanExtends.copy(ac20dto, ac20);
/* 506 */             session.save(ac20);
/* 507 */             if ("1".equalsIgnoreCase(ac20.getEaz132()) && ac20.getAae140().equalsIgnoreCase("20") && 
/* 508 */               "1".equalsIgnoreCase(ac20.getAac031())) {
/* 509 */               YearCal year = new YearCal();
/* 510 */               Long aae001 = year.getYear("20", (new SysCal()).getOpym());
/* 511 */               MedicalAccountBS.initMeAccuInfo(aae001, ac20.getAac001(), ac20.getAaz159(), ac20.getEzd001());
/*     */             } 
/* 513 */             if ("50".equalsIgnoreCase(ac20.getAae140()) && (
/* 514 */               "1".equalsIgnoreCase(ac20.getAac031()) || "2".equalsIgnoreCase(ac20.getAac031())) && 
/* 515 */               "1".equalsIgnoreCase(ac20.getEaz132())) {
/* 516 */               ubs.terminate(ac20.getAaz308(), ac20.getAac001());
/*     */             }
/*     */           } 
/*     */ 
/*     */           
/* 521 */           session.flush();
/* 522 */           String aae011 = "hzzdsh";
/*     */           try {
/* 524 */             CallableStatement proc = session.connection().prepareCall(
/* 525 */                 "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 526 */             proc.setLong(1, aaz002.longValue());
/* 527 */             proc.setLong(2, syscal.getOpym().longValue());
/* 528 */             proc.setString(3, "0");
/* 529 */             proc.setString(4, aae011);
/* 530 */             proc.registerOutParameter(5, 4);
/* 531 */             proc.registerOutParameter(6, 12);
/* 532 */             proc.execute();
/* 533 */             int return_ret = proc.getInt(5);
/* 534 */             String return_msg = proc.getString(6);
/* 535 */             proc.close();
/* 536 */             if (return_ret == -1) {
/* 537 */               throw new AppException(return_msg);
/*     */             }
/* 539 */           } catch (Exception e) {
/* 540 */             throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */           } 
/*     */           
/* 543 */           ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 544 */           ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/*     */           
/* 546 */           PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(((Ac20DTO)list_ac20.get(0)).getAac001(), ((Ac20DTO)list_ac20.get(0)).getAaz001());
/* 547 */           DeferredContrApplyBS dcbs = new DeferredContrApplyBS();
/* 548 */           Long begin_bj = Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1));
/*     */           
/* 550 */           if (propertydto.getEab014().equals("0")) {
/* 551 */             for (int k = 0; k < list_ac20.size(); k++) {
/* 552 */               if (((Ac20DTO)list_ac20.get(k)).getAae140().equals("10") && (
/* 553 */                 (Ac20DTO)list_ac20.get(k)).getAae030().longValue() == begin_bj.longValue()) {
/* 554 */                 SubsequentCollectionDTO scdto = new SubsequentCollectionDTO();
/* 555 */                 scdto.setEaa035("1");
/* 556 */                 scdto.setAaa115("8");
/* 557 */                 scdto.setAab033("2");
/* 558 */                 scdto.setAaa121("A20107");
/* 559 */                 if (propertydto.getEab014().equals("0")) {
/* 560 */                   scdto.setEaz133("1");
/*     */                 } else {
/* 562 */                   scdto.setEaz133("2");
/*     */                 } 
/* 564 */                 scdto.setSno(aaz002);
/* 565 */                 scdto.setParameters(((Ac20DTO)list_ac20.get(k)).getAaz159(), ((Ac20DTO)list_ac20.get(k)).getAaz157(), ((Ac20DTO)list_ac20.get(k)).getAaz001(), ((Ac20DTO)list_ac20.get(k)).getAac001(), propertydto.getAac003(), ((Ac20DTO)list_ac20.get(k)).getAae140(), ((Ac20DTO)list_ac20.get(k)).getEzd001(), ((Ac20DTO)list_ac20.get(k)).getAic020().doubleValue(), ((Ac20DTO)list_ac20.get(k)).getAic020().doubleValue(), "7", ((Ac20DTO)list_ac20.get(k)).getAae030(), begin_bj);
/* 566 */                 dcbs.save(aaz002, scdto);
/*     */               } 
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/* 572 */           (new DeferredContrApplyBS(aaz002)).audit((SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS());
/*     */           
/* 574 */           int h = 0;
/* 575 */           for (int j = 0; j < list_ac20.size(); j++) {
/* 576 */             if (((Ac20DTO)list_ac20.get(j)).getAae140().substring(0, 1).equals("2")) {
/* 577 */               h = 1;
/*     */               break;
/*     */             } 
/*     */           } 
/* 581 */           if (h == 1) {
/* 582 */             Long time = Long.valueOf(String.valueOf(String.valueOf(syscal.getOpym())) + "01");
/* 583 */             List<Long> Lst = new ArrayList<Long>();
/* 584 */             for (int k = 0; k < list_ac20.size(); k++) {
/* 585 */               Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 586 */               aac001_1 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 587 */               if (Lst == null || Lst.isEmpty()) {
/* 588 */                 Lst.add(aac001);
/* 589 */                 PeopertyDTO dto_old = ppbs.getPeopertyDTO(aac001);
/* 590 */                 Date aae035 = DateUtil.compactStringToDate(String.valueOf(time));
/*     */ 
/*     */                 
/* 593 */                 String eac070 = "0";
/* 594 */                 Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 595 */                 query_ac02.setLong("aac001", aac001.longValue());
/* 596 */                 List<Ac02> ac02Lst = query_ac02.list();
/* 597 */                 if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 598 */                   Ac02 ac02 = ac02Lst.get(0);
/* 599 */                   eac070 = ac02.getEac070();
/*     */                 } 
/*     */                 
/* 602 */                 String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 603 */                 if (!flag.equalsIgnoreCase("false")) {
/*     */                   String akc021; try {
/* 605 */                     akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, aae011, Long.valueOf(1L));
/* 606 */                   } catch (Exception e) {
/* 607 */                     throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */                   } 
/* 609 */                   sxbs.audit3(aac001, akc021);
/*     */                 } else {
/*     */                   String akc021; try {
/* 612 */                     akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, aae011, Long.valueOf(0L));
/* 613 */                   } catch (Exception e) {
/* 614 */                     throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */                   } 
/* 616 */                   sxbs.audit3(aac001, akc021);
/*     */                 } 
/*     */               } else {
/* 619 */                 int m = 0;
/* 620 */                 for (int n = 0; n < Lst.size(); n++) {
/* 621 */                   if (((Long)Lst.get(n)).intValue() == aac001.intValue()) {
/* 622 */                     m = 1;
/*     */                     break;
/*     */                   } 
/*     */                 } 
/* 626 */                 if (m == 0) {
/* 627 */                   Lst.add(aac001);
/* 628 */                   PeopertyDTO dto_old = ppbs.getPeopertyDTO(aac001);
/* 629 */                   Date aae035 = DateUtil.compactStringToDate(String.valueOf(time));
/*     */ 
/*     */                   
/* 632 */                   String eac070 = "0";
/* 633 */                   Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 634 */                   query_ac02.setLong("aac001", aac001.longValue());
/* 635 */                   List<Ac02> ac02Lst = query_ac02.list();
/* 636 */                   if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 637 */                     Ac02 ac02 = ac02Lst.get(0);
/* 638 */                     eac070 = ac02.getEac070();
/*     */                   } 
/*     */                   
/* 641 */                   String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 642 */                   if (!flag.equalsIgnoreCase("false")) {
/*     */                     String akc021;
/*     */                     
/*     */                     try {
/* 646 */                       akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, aae011, Long.valueOf(1L));
/* 647 */                     } catch (Exception e) {
/* 648 */                       throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */                     } 
/* 650 */                     sxbs.audit3(aac001, akc021);
/*     */                   } else {
/*     */                     String akc021; try {
/* 653 */                       akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, aae011, Long.valueOf(0L));
/* 654 */                     } catch (Exception e) {
/* 655 */                       throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */                     } 
/* 657 */                     sxbs.audit3(aac001, akc021);
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */ 
/*     */           
/* 665 */           ae02.setAae016("1");
/* 666 */           session.update(ae02);
/* 667 */         } catch (Exception e) {
/* 668 */           e.getMessage();
/* 669 */           ae02.setAae016("2");
/* 670 */           session.update(ae02);
/* 671 */           session.flush();
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netcontinueaddverify\NetContinueAddAutoVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
