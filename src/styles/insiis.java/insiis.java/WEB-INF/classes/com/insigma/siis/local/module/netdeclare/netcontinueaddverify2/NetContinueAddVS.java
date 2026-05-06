/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netcontinueaddverify2;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffSubsequentCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetConAddReg2DTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetConAddRegDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetContinueAddBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetContinueAddTwoBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddRegVerifyBS;
/*     */ import com.insigma.siis.local.common.BatchOplog;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class NetContinueAddVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List getConAddRegInfo(String aaz001, String cae005) throws AppException {
/*  62 */     NetContinueAddTwoBS bs = new NetContinueAddTwoBS();
/*  63 */     return bs.getConAddRegInfo(aaz001, cae005);
/*     */   }
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/*  67 */     NetContinueAddBS bs = new NetContinueAddBS();
/*  68 */     return bs.getOrganizationInfo(aaz001, cae005);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<NetConAddReg2DTO> checkBarMSG(List<Object[]> list) throws AppException {
/*     */     // Byte code:
/*     */     //   0: new com/insigma/siis/local/business/netdeclare/bs/NetContinueAddBS
/*     */     //   3: dup
/*     */     //   4: invokespecial <init> : ()V
/*     */     //   7: astore_2
/*     */     //   8: new com/insigma/siis/local/util/SysCal
/*     */     //   11: dup
/*     */     //   12: invokespecial <init> : ()V
/*     */     //   15: astore_3
/*     */     //   16: new com/insigma/siis/local/business/archivesmgmt/archivesbuild/bs/ShuXingAlterBS
/*     */     //   19: dup
/*     */     //   20: invokespecial <init> : ()V
/*     */     //   23: astore #4
/*     */     //   25: new com/insigma/siis/local/business/archivesmgmt/archivesbuild/bs/IdCardManageBS
/*     */     //   28: dup
/*     */     //   29: invokespecial <init> : ()V
/*     */     //   32: astore #5
/*     */     //   34: new com/insigma/siis/local/business/archivesmgmt/archivesbuild/bs/UnitsPublicBS
/*     */     //   37: dup
/*     */     //   38: invokespecial <init> : ()V
/*     */     //   41: astore #6
/*     */     //   43: new java/util/ArrayList
/*     */     //   46: dup
/*     */     //   47: invokespecial <init> : ()V
/*     */     //   50: astore #7
/*     */     //   52: iconst_0
/*     */     //   53: istore #8
/*     */     //   55: ldc '00'
/*     */     //   57: astore #9
/*     */     //   59: iconst_0
/*     */     //   60: istore #10
/*     */     //   62: aload_1
/*     */     //   63: ifnull -> 1497
/*     */     //   66: aload_1
/*     */     //   67: invokeinterface isEmpty : ()Z
/*     */     //   72: ifne -> 1497
/*     */     //   75: iconst_0
/*     */     //   76: istore #11
/*     */     //   78: goto -> 1486
/*     */     //   81: aload_1
/*     */     //   82: iload #11
/*     */     //   84: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   89: checkcast [Ljava/lang/Object;
/*     */     //   92: astore #12
/*     */     //   94: aconst_null
/*     */     //   95: astore #13
/*     */     //   97: aconst_null
/*     */     //   98: astore #14
/*     */     //   100: aconst_null
/*     */     //   101: astore #15
/*     */     //   103: new com/insigma/siis/local/business/netdeclare/bs/NetConAddReg2DTO
/*     */     //   106: dup
/*     */     //   107: invokespecial <init> : ()V
/*     */     //   110: astore #16
/*     */     //   112: aload #16
/*     */     //   114: iconst_1
/*     */     //   115: invokevirtual setCheck : (Z)V
/*     */     //   118: aload #12
/*     */     //   120: iconst_0
/*     */     //   121: aaload
/*     */     //   122: ifnull -> 140
/*     */     //   125: aload #16
/*     */     //   127: aload #12
/*     */     //   129: iconst_0
/*     */     //   130: aaload
/*     */     //   131: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   134: invokevirtual setCae001 : (Ljava/lang/String;)V
/*     */     //   137: goto -> 147
/*     */     //   140: aload #16
/*     */     //   142: ldc ''
/*     */     //   144: invokevirtual setCae001 : (Ljava/lang/String;)V
/*     */     //   147: aload #12
/*     */     //   149: iconst_1
/*     */     //   150: aaload
/*     */     //   151: ifnull -> 169
/*     */     //   154: aload #16
/*     */     //   156: aload #12
/*     */     //   158: iconst_1
/*     */     //   159: aaload
/*     */     //   160: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   163: invokevirtual setCae003 : (Ljava/lang/String;)V
/*     */     //   166: goto -> 176
/*     */     //   169: aload #16
/*     */     //   171: ldc ''
/*     */     //   173: invokevirtual setCae003 : (Ljava/lang/String;)V
/*     */     //   176: aload #12
/*     */     //   178: iconst_2
/*     */     //   179: aaload
/*     */     //   180: ifnull -> 198
/*     */     //   183: aload #16
/*     */     //   185: aload #12
/*     */     //   187: iconst_2
/*     */     //   188: aaload
/*     */     //   189: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   192: invokevirtual setCae0005 : (Ljava/lang/String;)V
/*     */     //   195: goto -> 205
/*     */     //   198: aload #16
/*     */     //   200: ldc ''
/*     */     //   202: invokevirtual setCae0005 : (Ljava/lang/String;)V
/*     */     //   205: aload #12
/*     */     //   207: iconst_3
/*     */     //   208: aaload
/*     */     //   209: ifnull -> 227
/*     */     //   212: aload #16
/*     */     //   214: aload #12
/*     */     //   216: iconst_3
/*     */     //   217: aaload
/*     */     //   218: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   221: invokevirtual setAab001 : (Ljava/lang/String;)V
/*     */     //   224: goto -> 234
/*     */     //   227: aload #16
/*     */     //   229: ldc ''
/*     */     //   231: invokevirtual setAab001 : (Ljava/lang/String;)V
/*     */     //   234: aload #12
/*     */     //   236: iconst_4
/*     */     //   237: aaload
/*     */     //   238: ifnull -> 256
/*     */     //   241: aload #16
/*     */     //   243: aload #12
/*     */     //   245: iconst_4
/*     */     //   246: aaload
/*     */     //   247: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   250: invokevirtual setAab004 : (Ljava/lang/String;)V
/*     */     //   253: goto -> 263
/*     */     //   256: aload #16
/*     */     //   258: ldc ''
/*     */     //   260: invokevirtual setAab004 : (Ljava/lang/String;)V
/*     */     //   263: aload #12
/*     */     //   265: iconst_5
/*     */     //   266: aaload
/*     */     //   267: ifnull -> 285
/*     */     //   270: aload #16
/*     */     //   272: aload #12
/*     */     //   274: iconst_5
/*     */     //   275: aaload
/*     */     //   276: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   279: invokevirtual setAab002 : (Ljava/lang/String;)V
/*     */     //   282: goto -> 292
/*     */     //   285: aload #16
/*     */     //   287: ldc ''
/*     */     //   289: invokevirtual setAab002 : (Ljava/lang/String;)V
/*     */     //   292: aload #12
/*     */     //   294: bipush #6
/*     */     //   296: aaload
/*     */     //   297: ifnull -> 316
/*     */     //   300: aload #16
/*     */     //   302: aload #12
/*     */     //   304: bipush #6
/*     */     //   306: aaload
/*     */     //   307: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   310: invokevirtual setAac001 : (Ljava/lang/String;)V
/*     */     //   313: goto -> 323
/*     */     //   316: aload #16
/*     */     //   318: ldc ''
/*     */     //   320: invokevirtual setAac001 : (Ljava/lang/String;)V
/*     */     //   323: aload #12
/*     */     //   325: bipush #7
/*     */     //   327: aaload
/*     */     //   328: ifnull -> 347
/*     */     //   331: aload #16
/*     */     //   333: aload #12
/*     */     //   335: bipush #7
/*     */     //   337: aaload
/*     */     //   338: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   341: invokevirtual setAac002 : (Ljava/lang/String;)V
/*     */     //   344: goto -> 354
/*     */     //   347: aload #16
/*     */     //   349: ldc ''
/*     */     //   351: invokevirtual setAac002 : (Ljava/lang/String;)V
/*     */     //   354: aload #12
/*     */     //   356: bipush #8
/*     */     //   358: aaload
/*     */     //   359: ifnull -> 378
/*     */     //   362: aload #16
/*     */     //   364: aload #12
/*     */     //   366: bipush #8
/*     */     //   368: aaload
/*     */     //   369: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   372: invokevirtual setAac003 : (Ljava/lang/String;)V
/*     */     //   375: goto -> 385
/*     */     //   378: aload #16
/*     */     //   380: ldc ''
/*     */     //   382: invokevirtual setAac003 : (Ljava/lang/String;)V
/*     */     //   385: aload #12
/*     */     //   387: bipush #9
/*     */     //   389: aaload
/*     */     //   390: ifnull -> 409
/*     */     //   393: aload #16
/*     */     //   395: aload #12
/*     */     //   397: bipush #9
/*     */     //   399: aaload
/*     */     //   400: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   403: invokevirtual setAac004 : (Ljava/lang/String;)V
/*     */     //   406: goto -> 416
/*     */     //   409: aload #16
/*     */     //   411: ldc ''
/*     */     //   413: invokevirtual setAac004 : (Ljava/lang/String;)V
/*     */     //   416: aload #12
/*     */     //   418: bipush #10
/*     */     //   420: aaload
/*     */     //   421: ifnull -> 440
/*     */     //   424: aload #16
/*     */     //   426: aload #12
/*     */     //   428: bipush #10
/*     */     //   430: aaload
/*     */     //   431: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   434: invokevirtual setAac006 : (Ljava/lang/String;)V
/*     */     //   437: goto -> 447
/*     */     //   440: aload #16
/*     */     //   442: ldc ''
/*     */     //   444: invokevirtual setAac006 : (Ljava/lang/String;)V
/*     */     //   447: aload #12
/*     */     //   449: bipush #12
/*     */     //   451: aaload
/*     */     //   452: ifnull -> 471
/*     */     //   455: aload #16
/*     */     //   457: aload #12
/*     */     //   459: bipush #12
/*     */     //   461: aaload
/*     */     //   462: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   465: invokevirtual setAac009 : (Ljava/lang/String;)V
/*     */     //   468: goto -> 478
/*     */     //   471: aload #16
/*     */     //   473: ldc ''
/*     */     //   475: invokevirtual setAac009 : (Ljava/lang/String;)V
/*     */     //   478: aload #12
/*     */     //   480: bipush #16
/*     */     //   482: aaload
/*     */     //   483: ifnull -> 502
/*     */     //   486: aload #16
/*     */     //   488: aload #12
/*     */     //   490: bipush #16
/*     */     //   492: aaload
/*     */     //   493: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   496: invokevirtual setAac039 : (Ljava/lang/String;)V
/*     */     //   499: goto -> 509
/*     */     //   502: aload #16
/*     */     //   504: ldc ''
/*     */     //   506: invokevirtual setAac039 : (Ljava/lang/String;)V
/*     */     //   509: aload #12
/*     */     //   511: bipush #17
/*     */     //   513: aaload
/*     */     //   514: ifnull -> 533
/*     */     //   517: aload #16
/*     */     //   519: aload #12
/*     */     //   521: bipush #17
/*     */     //   523: aaload
/*     */     //   524: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   527: invokevirtual setAac013 : (Ljava/lang/String;)V
/*     */     //   530: goto -> 540
/*     */     //   533: aload #16
/*     */     //   535: ldc ''
/*     */     //   537: invokevirtual setAac013 : (Ljava/lang/String;)V
/*     */     //   540: aload #12
/*     */     //   542: bipush #18
/*     */     //   544: aaload
/*     */     //   545: ifnull -> 564
/*     */     //   548: aload #16
/*     */     //   550: aload #12
/*     */     //   552: bipush #18
/*     */     //   554: aaload
/*     */     //   555: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   558: invokevirtual setAae035 : (Ljava/lang/String;)V
/*     */     //   561: goto -> 571
/*     */     //   564: aload #16
/*     */     //   566: ldc ''
/*     */     //   568: invokevirtual setAae035 : (Ljava/lang/String;)V
/*     */     //   571: aload #12
/*     */     //   573: bipush #19
/*     */     //   575: aaload
/*     */     //   576: ifnull -> 595
/*     */     //   579: aload #16
/*     */     //   581: aload #12
/*     */     //   583: bipush #19
/*     */     //   585: aaload
/*     */     //   586: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   589: invokevirtual setAae160 : (Ljava/lang/String;)V
/*     */     //   592: goto -> 602
/*     */     //   595: aload #16
/*     */     //   597: ldc ''
/*     */     //   599: invokevirtual setAae160 : (Ljava/lang/String;)V
/*     */     //   602: aload #12
/*     */     //   604: bipush #20
/*     */     //   606: aaload
/*     */     //   607: ifnull -> 626
/*     */     //   610: aload #16
/*     */     //   612: aload #12
/*     */     //   614: bipush #20
/*     */     //   616: aaload
/*     */     //   617: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   620: invokevirtual setAaz001 : (Ljava/lang/String;)V
/*     */     //   623: goto -> 633
/*     */     //   626: aload #16
/*     */     //   628: ldc ''
/*     */     //   630: invokevirtual setAaz001 : (Ljava/lang/String;)V
/*     */     //   633: aload #12
/*     */     //   635: bipush #21
/*     */     //   637: aaload
/*     */     //   638: ifnull -> 657
/*     */     //   641: aload #16
/*     */     //   643: aload #12
/*     */     //   645: bipush #21
/*     */     //   647: aaload
/*     */     //   648: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   651: invokevirtual setAae147 : (Ljava/lang/String;)V
/*     */     //   654: goto -> 664
/*     */     //   657: aload #16
/*     */     //   659: ldc ''
/*     */     //   661: invokevirtual setAae147 : (Ljava/lang/String;)V
/*     */     //   664: aload #16
/*     */     //   666: invokevirtual isCheck : ()Z
/*     */     //   669: istore #8
/*     */     //   671: iload #8
/*     */     //   673: ifeq -> 1310
/*     */     //   676: ldc '1'
/*     */     //   678: aload #16
/*     */     //   680: invokevirtual getAae147 : ()Ljava/lang/String;
/*     */     //   683: invokevirtual trim : ()Ljava/lang/String;
/*     */     //   686: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   689: ifeq -> 712
/*     */     //   692: aload #16
/*     */     //   694: ldc '鍏昏€佽ˉ缂翠汉鍛?
/*     */     //   696: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   699: aload #16
/*     */     //   701: ldc '鍏昏€佽ˉ缂翠汉鍛?
/*     */     //   703: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   706: aload #16
/*     */     //   708: iconst_0
/*     */     //   709: invokevirtual setCheck : (Z)V
/*     */     //   712: aload #9
/*     */     //   714: aload #16
/*     */     //   716: invokevirtual getAac001 : ()Ljava/lang/String;
/*     */     //   719: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   722: ifeq -> 765
/*     */     //   725: aload #16
/*     */     //   727: ldc '浜哄憳閲嶅!'
/*     */     //   729: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   732: aload #16
/*     */     //   734: ldc '浜哄憳閲嶅!'
/*     */     //   736: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   739: aload #16
/*     */     //   741: iconst_0
/*     */     //   742: invokevirtual setCheck : (Z)V
/*     */     //   745: aload #16
/*     */     //   747: ldc '1'
/*     */     //   749: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   752: aload #7
/*     */     //   754: aload #16
/*     */     //   756: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   761: pop
/*     */     //   762: goto -> 1483
/*     */     //   765: aload #16
/*     */     //   767: invokevirtual getAac001 : ()Ljava/lang/String;
/*     */     //   770: invokestatic parseLong : (Ljava/lang/String;)J
/*     */     //   773: invokestatic valueOf : (J)Ljava/lang/Long;
/*     */     //   776: astore #13
/*     */     //   778: aload #16
/*     */     //   780: invokevirtual getAac001 : ()Ljava/lang/String;
/*     */     //   783: astore #9
/*     */     //   785: aload #16
/*     */     //   787: invokevirtual getAaz001 : ()Ljava/lang/String;
/*     */     //   790: astore #14
/*     */     //   792: aload #16
/*     */     //   794: invokevirtual getAac002 : ()Ljava/lang/String;
/*     */     //   797: astore #15
/*     */     //   799: aload #5
/*     */     //   801: aload #15
/*     */     //   803: invokevirtual checkIdCard : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   806: astore #17
/*     */     //   808: aload #17
/*     */     //   810: ldc 'Error'
/*     */     //   812: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
/*     */     //   815: ifeq -> 858
/*     */     //   818: aload #16
/*     */     //   820: ldc '韬唤璇佹湁璇?
/*     */     //   822: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   825: aload #16
/*     */     //   827: ldc '韬唤璇佹湁璇?
/*     */     //   829: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   832: aload #16
/*     */     //   834: ldc '1'
/*     */     //   836: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   839: aload #16
/*     */     //   841: iconst_0
/*     */     //   842: invokevirtual setCheck : (Z)V
/*     */     //   845: aload #7
/*     */     //   847: aload #16
/*     */     //   849: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   854: pop
/*     */     //   855: goto -> 1483
/*     */     //   858: aload_2
/*     */     //   859: aload #13
/*     */     //   861: aload #14
/*     */     //   863: aload #17
/*     */     //   865: invokevirtual getError : (Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
/*     */     //   868: astore #18
/*     */     //   870: aload #18
/*     */     //   872: ldc '1'
/*     */     //   874: if_acmpne -> 907
/*     */     //   877: aload #16
/*     */     //   879: ldc '鑷皨鑱屼笟鍦ㄤ繚'
/*     */     //   881: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   884: aload #16
/*     */     //   886: ldc '鑷皨鑱屼笟鍦ㄤ繚'
/*     */     //   888: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   891: aload #16
/*     */     //   893: ldc '3'
/*     */     //   895: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   898: aload #16
/*     */     //   900: iconst_0
/*     */     //   901: invokevirtual setCheck : (Z)V
/*     */     //   904: goto -> 1204
/*     */     //   907: aload #18
/*     */     //   909: ldc '2'
/*     */     //   911: if_acmpne -> 944
/*     */     //   914: aload #16
/*     */     //   916: ldc '姝や汉闇€绐楀彛鍔炵悊'
/*     */     //   918: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   921: aload #16
/*     */     //   923: ldc '姝や汉闇€绐楀彛鍔炵悊'
/*     */     //   925: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   928: aload #16
/*     */     //   930: ldc '1'
/*     */     //   932: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   935: aload #16
/*     */     //   937: iconst_0
/*     */     //   938: invokevirtual setCheck : (Z)V
/*     */     //   941: goto -> 1204
/*     */     //   944: aload #18
/*     */     //   946: ldc '4'
/*     */     //   948: if_acmpne -> 981
/*     */     //   951: aload #16
/*     */     //   953: ldc '鍩庝埂灞呬繚鍦ㄤ繚'
/*     */     //   955: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   958: aload #16
/*     */     //   960: ldc '鍩庝埂灞呬繚鍦ㄤ繚'
/*     */     //   962: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   965: aload #16
/*     */     //   967: ldc '4'
/*     */     //   969: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   972: aload #16
/*     */     //   974: iconst_0
/*     */     //   975: invokevirtual setCheck : (Z)V
/*     */     //   978: goto -> 1204
/*     */     //   981: aload #18
/*     */     //   983: ldc '5'
/*     */     //   985: if_acmpne -> 1018
/*     */     //   988: aload #16
/*     */     //   990: ldc '鍩庝埂灞呬繚鍦ㄤ繚鍜岃嚜璋嬭亴涓氬湪淇?
/*     */     //   992: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   995: aload #16
/*     */     //   997: ldc '鍩庝埂灞呬繚鍦ㄤ繚鍜岃嚜璋嬭亴涓氬湪淇?
/*     */     //   999: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   1002: aload #16
/*     */     //   1004: ldc '5'
/*     */     //   1006: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   1009: aload #16
/*     */     //   1011: iconst_0
/*     */     //   1012: invokevirtual setCheck : (Z)V
/*     */     //   1015: goto -> 1204
/*     */     //   1018: aload #18
/*     */     //   1020: ldc '7'
/*     */     //   1022: if_acmpne -> 1055
/*     */     //   1025: aload #16
/*     */     //   1027: ldc '997233鍖荤枟澶变笟鐧昏鍦ㄤ繚'
/*     */     //   1029: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   1032: aload #16
/*     */     //   1034: ldc '997233鍖荤枟澶变笟鐧昏鍦ㄤ繚'
/*     */     //   1036: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   1039: aload #16
/*     */     //   1041: ldc '7'
/*     */     //   1043: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   1046: aload #16
/*     */     //   1048: iconst_0
/*     */     //   1049: invokevirtual setCheck : (Z)V
/*     */     //   1052: goto -> 1204
/*     */     //   1055: aload #18
/*     */     //   1057: ldc '3'
/*     */     //   1059: if_acmpne -> 1137
/*     */     //   1062: aload #4
/*     */     //   1064: aload #13
/*     */     //   1066: ldc '20'
/*     */     //   1068: invokevirtual medicalInsuranceInterrupt : (Ljava/lang/Long;Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1071: astore #19
/*     */     //   1073: aload #19
/*     */     //   1075: ldc 'false'
/*     */     //   1077: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
/*     */     //   1080: ifne -> 1113
/*     */     //   1083: aload #16
/*     */     //   1085: ldc '鍖荤枟涓柇瓒呰繃3涓湀,鍖荤枟寰呴亣6涓湀鍚庝韩鍙楋紒'
/*     */     //   1087: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   1090: aload #16
/*     */     //   1092: ldc '鍖荤枟涓柇瓒呰繃3涓湀,鍖荤枟寰呴亣鍋?涓湀鍚庝韩鍙楋紒'
/*     */     //   1094: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   1097: aload #16
/*     */     //   1099: ldc '0'
/*     */     //   1101: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   1104: aload #16
/*     */     //   1106: iconst_0
/*     */     //   1107: invokevirtual setCheck : (Z)V
/*     */     //   1110: goto -> 1204
/*     */     //   1113: aload #16
/*     */     //   1115: ldc '鍙互瀹℃牳锛?
/*     */     //   1117: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   1120: aload #16
/*     */     //   1122: ldc '0'
/*     */     //   1124: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   1127: aload #16
/*     */     //   1129: ldc ''
/*     */     //   1131: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   1134: goto -> 1204
/*     */     //   1137: aload #16
/*     */     //   1139: new java/lang/StringBuilder
/*     */     //   1142: dup
/*     */     //   1143: ldc '鍦?
/*     */     //   1145: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1148: aload #18
/*     */     //   1150: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1153: ldc '鍗曚綅鍙備繚,涓嶈兘鐢虫姤!'
/*     */     //   1155: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1158: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   1161: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   1164: aload #16
/*     */     //   1166: new java/lang/StringBuilder
/*     */     //   1169: dup
/*     */     //   1170: ldc '鍦?
/*     */     //   1172: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1175: aload #18
/*     */     //   1177: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1180: ldc '鍗曚綅鍙備繚,涓嶈兘鐢虫姤!'
/*     */     //   1182: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1185: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   1188: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   1191: aload #16
/*     */     //   1193: iconst_0
/*     */     //   1194: invokevirtual setCheck : (Z)V
/*     */     //   1197: aload #16
/*     */     //   1199: ldc '1'
/*     */     //   1201: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   1204: aload #6
/*     */     //   1206: aload #13
/*     */     //   1208: aload #16
/*     */     //   1210: invokevirtual getAab001 : ()Ljava/lang/String;
/*     */     //   1213: aload_3
/*     */     //   1214: invokevirtual getOpym : ()Ljava/lang/Long;
/*     */     //   1217: invokevirtual checkAac001 : (Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;)Z
/*     */     //   1220: istore #19
/*     */     //   1222: iload #19
/*     */     //   1224: ifne -> 1256
/*     */     //   1227: aload #16
/*     */     //   1229: ldc_w '鍦ㄥ悓涓€涓笟鍔℃湡鍚屼竴涓崟浣嶅仛杩囧鍑忓彉鍔紒'
/*     */     //   1232: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   1235: aload #16
/*     */     //   1237: iconst_0
/*     */     //   1238: invokevirtual setCheck : (Z)V
/*     */     //   1241: aload #16
/*     */     //   1243: ldc '1'
/*     */     //   1245: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   1248: aload #16
/*     */     //   1250: ldc_w '鍦ㄥ悓涓€涓笟鍔℃湡鍚屼竴涓崟浣嶅仛杩囧鍑忓彉鍔紒'
/*     */     //   1253: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   1256: aload_0
/*     */     //   1257: aload #16
/*     */     //   1259: invokevirtual getCae001 : ()Ljava/lang/String;
/*     */     //   1262: invokestatic valueOf : (Ljava/lang/String;)Ljava/lang/Long;
/*     */     //   1265: invokevirtual CheckInsurance : (Ljava/lang/Long;)Ljava/lang/String;
/*     */     //   1268: astore #20
/*     */     //   1270: aload #20
/*     */     //   1272: ldc ''
/*     */     //   1274: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   1277: ifne -> 1331
/*     */     //   1280: aload #16
/*     */     //   1282: aload #20
/*     */     //   1284: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   1287: aload #16
/*     */     //   1289: iconst_0
/*     */     //   1290: invokevirtual setCheck : (Z)V
/*     */     //   1293: aload #16
/*     */     //   1295: aload #20
/*     */     //   1297: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   1300: aload #16
/*     */     //   1302: ldc '1'
/*     */     //   1304: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   1307: goto -> 1331
/*     */     //   1310: aload #16
/*     */     //   1312: ldc ''
/*     */     //   1314: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   1317: aload #16
/*     */     //   1319: ldc ''
/*     */     //   1321: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   1324: aload #16
/*     */     //   1326: ldc ''
/*     */     //   1328: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   1331: aload #16
/*     */     //   1333: invokevirtual getFlag : ()Ljava/lang/String;
/*     */     //   1336: ldc '0'
/*     */     //   1338: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   1341: ifeq -> 1452
/*     */     //   1344: aload #16
/*     */     //   1346: invokevirtual getAae147 : ()Ljava/lang/String;
/*     */     //   1349: ldc '1'
/*     */     //   1351: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   1354: ifeq -> 1452
/*     */     //   1357: aload_2
/*     */     //   1358: aload #16
/*     */     //   1360: invokevirtual getAac001 : ()Ljava/lang/String;
/*     */     //   1363: invokestatic valueOf : (Ljava/lang/String;)Ljava/lang/Long;
/*     */     //   1366: invokevirtual checkBujiao : (Ljava/lang/Long;)Ljava/lang/String;
/*     */     //   1369: astore #17
/*     */     //   1371: aload #17
/*     */     //   1373: ldc '2'
/*     */     //   1375: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   1378: ifeq -> 1413
/*     */     //   1381: aload #16
/*     */     //   1383: ldc_w '姝や汉涓嶅厑璁稿悜鍓嶈ˉ缂翠竴涓湀,宸叉湁缂磋垂璁板綍'
/*     */     //   1386: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   1389: aload #16
/*     */     //   1391: ldc_w '姝や汉涓嶅厑璁稿悜鍓嶈ˉ缂翠竴涓湀,宸叉湁缂磋垂璁板綍'
/*     */     //   1394: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   1397: aload #16
/*     */     //   1399: ldc '1'
/*     */     //   1401: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   1404: aload #16
/*     */     //   1406: iconst_0
/*     */     //   1407: invokevirtual setCheck : (Z)V
/*     */     //   1410: goto -> 1452
/*     */     //   1413: aload #17
/*     */     //   1415: ldc '3'
/*     */     //   1417: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   1420: ifeq -> 1452
/*     */     //   1423: aload #16
/*     */     //   1425: ldc_w '宸叉湁鑷皨鑱屼笟缂磋垂璁板綍,涓嶅厑璁稿線鍓嶈ˉ缂翠竴涓湀'
/*     */     //   1428: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   1431: aload #16
/*     */     //   1433: ldc_w '宸叉湁鑷皨鑱屼笟缂磋垂璁板綍,涓嶅厑璁稿線鍓嶈ˉ缂翠竴涓湀'
/*     */     //   1436: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   1439: aload #16
/*     */     //   1441: ldc '1'
/*     */     //   1443: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   1446: aload #16
/*     */     //   1448: iconst_0
/*     */     //   1449: invokevirtual setCheck : (Z)V
/*     */     //   1452: aload #16
/*     */     //   1454: invokevirtual isCheck : ()Z
/*     */     //   1457: ifeq -> 1483
/*     */     //   1460: iinc #10, 1
/*     */     //   1463: iload #10
/*     */     //   1465: bipush #100
/*     */     //   1467: if_icmple -> 1473
/*     */     //   1470: goto -> 1497
/*     */     //   1473: aload #7
/*     */     //   1475: aload #16
/*     */     //   1477: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   1482: pop
/*     */     //   1483: iinc #11, 1
/*     */     //   1486: iload #11
/*     */     //   1488: aload_1
/*     */     //   1489: invokeinterface size : ()I
/*     */     //   1494: if_icmplt -> 81
/*     */     //   1497: aload #7
/*     */     //   1499: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #72	-> 0
/*     */     //   #73	-> 8
/*     */     //   #74	-> 16
/*     */     //   #75	-> 25
/*     */     //   #76	-> 34
/*     */     //   #77	-> 43
/*     */     //   #78	-> 52
/*     */     //   #79	-> 55
/*     */     //   #80	-> 59
/*     */     //   #81	-> 62
/*     */     //   #82	-> 75
/*     */     //   #83	-> 81
/*     */     //   #84	-> 94
/*     */     //   #85	-> 97
/*     */     //   #86	-> 100
/*     */     //   #87	-> 103
/*     */     //   #88	-> 112
/*     */     //   #89	-> 118
/*     */     //   #90	-> 125
/*     */     //   #92	-> 140
/*     */     //   #94	-> 147
/*     */     //   #95	-> 154
/*     */     //   #97	-> 169
/*     */     //   #99	-> 176
/*     */     //   #100	-> 183
/*     */     //   #102	-> 198
/*     */     //   #104	-> 205
/*     */     //   #105	-> 212
/*     */     //   #107	-> 227
/*     */     //   #109	-> 234
/*     */     //   #110	-> 241
/*     */     //   #112	-> 256
/*     */     //   #114	-> 263
/*     */     //   #115	-> 270
/*     */     //   #117	-> 285
/*     */     //   #119	-> 292
/*     */     //   #120	-> 300
/*     */     //   #122	-> 316
/*     */     //   #124	-> 323
/*     */     //   #125	-> 331
/*     */     //   #127	-> 347
/*     */     //   #129	-> 354
/*     */     //   #130	-> 362
/*     */     //   #132	-> 378
/*     */     //   #134	-> 385
/*     */     //   #135	-> 393
/*     */     //   #137	-> 409
/*     */     //   #139	-> 416
/*     */     //   #140	-> 424
/*     */     //   #142	-> 440
/*     */     //   #144	-> 447
/*     */     //   #145	-> 455
/*     */     //   #147	-> 471
/*     */     //   #149	-> 478
/*     */     //   #150	-> 486
/*     */     //   #152	-> 502
/*     */     //   #154	-> 509
/*     */     //   #155	-> 517
/*     */     //   #157	-> 533
/*     */     //   #159	-> 540
/*     */     //   #160	-> 548
/*     */     //   #162	-> 564
/*     */     //   #164	-> 571
/*     */     //   #165	-> 579
/*     */     //   #167	-> 595
/*     */     //   #169	-> 602
/*     */     //   #170	-> 610
/*     */     //   #172	-> 626
/*     */     //   #174	-> 633
/*     */     //   #175	-> 641
/*     */     //   #177	-> 657
/*     */     //   #179	-> 664
/*     */     //   #180	-> 671
/*     */     //   #183	-> 676
/*     */     //   #184	-> 692
/*     */     //   #185	-> 699
/*     */     //   #186	-> 706
/*     */     //   #190	-> 712
/*     */     //   #191	-> 725
/*     */     //   #192	-> 732
/*     */     //   #193	-> 739
/*     */     //   #194	-> 745
/*     */     //   #195	-> 752
/*     */     //   #196	-> 762
/*     */     //   #198	-> 765
/*     */     //   #199	-> 778
/*     */     //   #200	-> 785
/*     */     //   #201	-> 792
/*     */     //   #202	-> 799
/*     */     //   #203	-> 808
/*     */     //   #204	-> 818
/*     */     //   #205	-> 825
/*     */     //   #206	-> 832
/*     */     //   #207	-> 839
/*     */     //   #208	-> 845
/*     */     //   #209	-> 855
/*     */     //   #211	-> 858
/*     */     //   #212	-> 870
/*     */     //   #213	-> 877
/*     */     //   #214	-> 884
/*     */     //   #215	-> 891
/*     */     //   #217	-> 898
/*     */     //   #218	-> 907
/*     */     //   #219	-> 914
/*     */     //   #220	-> 921
/*     */     //   #221	-> 928
/*     */     //   #222	-> 935
/*     */     //   #223	-> 944
/*     */     //   #224	-> 951
/*     */     //   #225	-> 958
/*     */     //   #226	-> 965
/*     */     //   #227	-> 972
/*     */     //   #228	-> 981
/*     */     //   #229	-> 988
/*     */     //   #230	-> 995
/*     */     //   #231	-> 1002
/*     */     //   #232	-> 1009
/*     */     //   #233	-> 1018
/*     */     //   #234	-> 1025
/*     */     //   #235	-> 1032
/*     */     //   #236	-> 1039
/*     */     //   #237	-> 1046
/*     */     //   #238	-> 1055
/*     */     //   #239	-> 1062
/*     */     //   #241	-> 1073
/*     */     //   #242	-> 1083
/*     */     //   #243	-> 1090
/*     */     //   #244	-> 1097
/*     */     //   #245	-> 1104
/*     */     //   #247	-> 1113
/*     */     //   #248	-> 1120
/*     */     //   #249	-> 1127
/*     */     //   #252	-> 1137
/*     */     //   #253	-> 1164
/*     */     //   #254	-> 1191
/*     */     //   #255	-> 1197
/*     */     //   #257	-> 1204
/*     */     //   #258	-> 1222
/*     */     //   #259	-> 1227
/*     */     //   #260	-> 1235
/*     */     //   #261	-> 1241
/*     */     //   #262	-> 1248
/*     */     //   #266	-> 1256
/*     */     //   #268	-> 1270
/*     */     //   #269	-> 1280
/*     */     //   #270	-> 1287
/*     */     //   #271	-> 1293
/*     */     //   #272	-> 1300
/*     */     //   #277	-> 1310
/*     */     //   #278	-> 1317
/*     */     //   #279	-> 1324
/*     */     //   #281	-> 1331
/*     */     //   #282	-> 1344
/*     */     //   #283	-> 1357
/*     */     //   #284	-> 1371
/*     */     //   #285	-> 1381
/*     */     //   #286	-> 1389
/*     */     //   #287	-> 1397
/*     */     //   #288	-> 1404
/*     */     //   #289	-> 1413
/*     */     //   #290	-> 1423
/*     */     //   #291	-> 1431
/*     */     //   #292	-> 1439
/*     */     //   #293	-> 1446
/*     */     //   #297	-> 1452
/*     */     //   #298	-> 1460
/*     */     //   #299	-> 1463
/*     */     //   #300	-> 1470
/*     */     //   #302	-> 1473
/*     */     //   #82	-> 1483
/*     */     //   #306	-> 1497
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	1500	0	this	Lcom/insigma/siis/local/module/netdeclare/netcontinueaddverify2/NetContinueAddVS;
/*     */     //   0	1500	1	list	Ljava/util/List;
/*     */     //   8	1492	2	bs	Lcom/insigma/siis/local/business/netdeclare/bs/NetContinueAddBS;
/*     */     //   16	1484	3	syscal	Lcom/insigma/siis/local/util/SysCal;
/*     */     //   25	1475	4	alert	Lcom/insigma/siis/local/business/archivesmgmt/archivesbuild/bs/ShuXingAlterBS;
/*     */     //   34	1466	5	idCardManageBS	Lcom/insigma/siis/local/business/archivesmgmt/archivesbuild/bs/IdCardManageBS;
/*     */     //   43	1457	6	payBs	Lcom/insigma/siis/local/business/archivesmgmt/archivesbuild/bs/UnitsPublicBS;
/*     */     //   52	1448	7	rtList	Ljava/util/List;
/*     */     //   55	1445	8	bool	Z
/*     */     //   59	1441	9	aac001_1	Ljava/lang/String;
/*     */     //   62	1438	10	count	I
/*     */     //   78	1419	11	i	I
/*     */     //   94	1389	12	obj	[Ljava/lang/Object;
/*     */     //   97	1386	13	aac001	Ljava/lang/Long;
/*     */     //   100	1383	14	aaz001	Ljava/lang/String;
/*     */     //   103	1380	15	aae135	Ljava/lang/String;
/*     */     //   112	1371	16	dto	Lcom/insigma/siis/local/business/netdeclare/bs/NetConAddReg2DTO;
/*     */     //   808	502	17	aae135_new	Ljava/lang/String;
/*     */     //   870	440	18	msg	Ljava/lang/String;
/*     */     //   1073	64	19	rybm	Ljava/lang/String;
/*     */     //   1222	88	19	flag	Z
/*     */     //   1270	40	20	tempInsurance	Ljava/lang/String;
/*     */     //   1371	81	17	bjbz	Ljava/lang/String;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   52	1448	7	rtList	Ljava/util/List<Lcom/insigma/siis/local/business/netdeclare/bs/NetConAddReg2DTO;>;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save() throws AppException {
/* 311 */     List list = getConAddRegInfo("", "");
/* 312 */     List<NetConAddReg2DTO> list1 = checkBarMSG(list);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 323 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 324 */     logDto.setAaa121("A40011");
/* 325 */     Long aaz002 = null;
/*     */     try {
/* 327 */       aaz002 = BusinessLogBS.initializeBusLog("A40011", "1");
/* 328 */     } catch (Exception e) {
/* 329 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*     */     
/* 332 */     NetContinueAddTwoBS bs = new NetContinueAddTwoBS();
/*     */     
/* 334 */     bs.save(list1, aaz002);
/* 335 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 339 */     HBSession session = HBUtil.getHBSession();
/* 340 */     BatchOplog blog = new BatchOplog();
/* 341 */     SysCal syscal = new SysCal();
/* 342 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 343 */     Query query = session
/* 344 */       .createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 345 */     query.setLong("aaz002", aaz002.longValue());
/* 346 */     List<Aa50> listAa50 = query.list();
/* 347 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 348 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 349 */     Long aaz001 = null;
/* 350 */     Long aac001_1 = null;
/* 351 */     if (listAa50.size() <= 0) {
/* 352 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 354 */     for (int i = 0; i < listAa50.size(); i++) {
/* 355 */       Aa50 aa50 = listAa50.get(i);
/* 356 */       if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 357 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 358 */         Ac02DTO ac02 = new Ac02DTO();
/* 359 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 360 */         ac02.setEaz132("1");
/*     */         
/* 362 */         ac02.setAac008("1");
/* 363 */         ac02.setAae031(ac21.getAae030());
/* 364 */         list_ac02.add(ac02);
/* 365 */       } else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 366 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 367 */         Ac20DTO ac20 = new Ac20DTO();
/* 368 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 369 */         ac20.setEaz132("1");
/* 370 */         ac20.setAac031("1");
/* 371 */         ac20.setAae031(ac22.getAae030());
/* 372 */         list_ac20.add(ac20);
/*     */       } 
/*     */     } 
/* 375 */     bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 376 */     bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), 
/* 377 */         (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     
/* 379 */     session.flush();
/* 380 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*     */     try {
/* 382 */       CallableStatement proc = session.connection().prepareCall(
/* 383 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 384 */       proc.setLong(1, aaz002.longValue());
/* 385 */       proc.setLong(2, syscal.getOpym().longValue());
/* 386 */       proc.setString(3, "0");
/* 387 */       proc.setString(4, aae011);
/* 388 */       proc.registerOutParameter(5, 4);
/* 389 */       proc.registerOutParameter(6, 12);
/* 390 */       proc.execute();
/* 391 */       int return_ret = proc.getInt(5);
/* 392 */       String return_msg = proc.getString(6);
/* 393 */       proc.close();
/* 394 */       if (return_ret == -1) {
/* 395 */         throw new AppException(return_msg);
/*     */       }
/* 397 */     } catch (Exception e) {
/* 398 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */     
/* 401 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 402 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/*     */     
/* 404 */     PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(((Ac20DTO)list_ac20.get(0)).getAac001(), ((Ac20DTO)list_ac20.get(0)).getAaz001());
/* 405 */     DeferredContrApplyBS dcbs = new DeferredContrApplyBS();
/* 406 */     Long begin_bj = Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1));
/*     */     
/* 408 */     if (propertydto.getEab014().equals("0")) {
/* 409 */       for (int k = 0; k < list_ac20.size(); k++) {
/* 410 */         if (((Ac20DTO)list_ac20.get(k)).getAae140().equals("10") && (
/* 411 */           (Ac20DTO)list_ac20.get(k)).getAae030().longValue() == begin_bj.longValue()) {
/* 412 */           SubsequentCollectionDTO scdto = new SubsequentCollectionDTO();
/* 413 */           scdto.setEaa035("1");
/* 414 */           scdto.setAaa115("8");
/* 415 */           scdto.setAab033("2");
/* 416 */           scdto.setAaa121("A20107");
/* 417 */           if (propertydto.getEab014().equals("0")) {
/* 418 */             scdto.setEaz133("1");
/*     */           } else {
/* 420 */             scdto.setEaz133("2");
/*     */           } 
/* 422 */           scdto.setSno(aaz002);
/* 423 */           scdto.setParameters(((Ac20DTO)list_ac20.get(k)).getAaz159(), ((Ac20DTO)list_ac20.get(k)).getAaz157(), ((Ac20DTO)list_ac20.get(k)).getAaz001(), ((Ac20DTO)list_ac20.get(k)).getAac001(), propertydto.getAac003(), ((Ac20DTO)list_ac20.get(k)).getAae140(), ((Ac20DTO)list_ac20.get(k)).getEzd001(), ((Ac20DTO)list_ac20.get(k)).getAic020().doubleValue(), ((Ac20DTO)list_ac20.get(k)).getAic020().doubleValue(), "7", ((Ac20DTO)list_ac20.get(k)).getAae030(), begin_bj);
/* 424 */           dcbs.save(aaz002, scdto);
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 430 */     (new DeferredContrApplyBS(aaz002)).audit((SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS());
/*     */     
/* 432 */     int h = 0;
/* 433 */     for (int j = 0; j < list_ac20.size(); j++) {
/* 434 */       if (((Ac20DTO)list_ac20.get(j)).getAae140().substring(0, 1).equals("2")) {
/* 435 */         h = 1;
/*     */         break;
/*     */       } 
/*     */     } 
/* 439 */     if (h == 1) {
/* 440 */       Long time = Long.valueOf(String.valueOf(String.valueOf(syscal.getOpym())) + "01");
/* 441 */       List<Long> Lst = new ArrayList<Long>();
/* 442 */       for (int k = 0; k < list_ac20.size(); k++) {
/* 443 */         Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 444 */         aac001_1 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 445 */         if (Lst == null || Lst.isEmpty()) {
/* 446 */           Lst.add(aac001);
/* 447 */           PeopertyDTO dto_old = ppbs.getPeopertyDTO(aac001);
/* 448 */           Date aae035 = DateUtil.compactStringToDate(String.valueOf(time));
/*     */ 
/*     */           
/* 451 */           String eac070 = "0";
/* 452 */           Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 453 */           query_ac02.setLong("aac001", aac001.longValue());
/* 454 */           List<Ac02> ac02Lst = query_ac02.list();
/* 455 */           if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 456 */             Ac02 ac02 = ac02Lst.get(0);
/* 457 */             eac070 = ac02.getEac070();
/*     */           } 
/*     */           
/* 460 */           String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 461 */           if (!flag.equalsIgnoreCase("false")) {
/*     */             String akc021;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             try {
/* 474 */               akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(1L));
/* 475 */             } catch (Exception e) {
/* 476 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */             } 
/* 478 */             sxbs.audit3(aac001, akc021);
/*     */           } else {
/*     */             String akc021; try {
/* 481 */               akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 482 */             } catch (Exception e) {
/* 483 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */             } 
/* 485 */             sxbs.audit3(aac001, akc021);
/*     */           } 
/*     */         } else {
/* 488 */           int m = 0;
/* 489 */           for (int n = 0; n < Lst.size(); n++) {
/* 490 */             if (((Long)Lst.get(n)).intValue() == aac001.intValue()) {
/* 491 */               m = 1;
/*     */               break;
/*     */             } 
/*     */           } 
/* 495 */           if (m == 0) {
/* 496 */             Lst.add(aac001);
/* 497 */             PeopertyDTO dto_old = ppbs.getPeopertyDTO(aac001);
/* 498 */             Date aae035 = DateUtil.compactStringToDate(String.valueOf(time));
/*     */ 
/*     */             
/* 501 */             String eac070 = "0";
/* 502 */             Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 503 */             query_ac02.setLong("aac001", aac001.longValue());
/* 504 */             List<Ac02> ac02Lst = query_ac02.list();
/* 505 */             if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 506 */               Ac02 ac02 = ac02Lst.get(0);
/* 507 */               eac070 = ac02.getEac070();
/*     */             } 
/*     */             
/* 510 */             String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 511 */             if (!flag.equalsIgnoreCase("false")) {
/*     */               String akc021;
/*     */               
/*     */               try {
/* 515 */                 akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(1L));
/* 516 */               } catch (Exception e) {
/* 517 */                 throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */               } 
/* 519 */               sxbs.audit3(aac001, akc021);
/*     */             } else {
/*     */               String akc021; try {
/* 522 */                 akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 523 */               } catch (Exception e) {
/* 524 */                 throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */               } 
/* 526 */               sxbs.audit3(aac001, akc021);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 534 */     blog.writeSbdsUserLog(aaz001, aac001_1);
/* 535 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 536 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveFail(NetConAddRegDTO dto) throws AppException {
/* 541 */     NetContinueAddBS bs = new NetContinueAddBS();
/* 542 */     bs.saveFail(dto);
/*     */   }
/*     */   
/*     */   public String CheckInsurance(Long cae001) throws AppException {
/* 546 */     String temp1 = "";
/* 547 */     int temp2 = 0;
/* 548 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "10").equals("1")) {
/* 549 */       temp1 = String.valueOf(temp1) + "浼佷笟鍏昏€?";
/* 550 */       temp2++;
/*     */     } 
/* 552 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "20").equals("1")) {
/* 553 */       temp1 = String.valueOf(temp1) + "鑱屽伐鍖讳繚,";
/* 554 */       temp2++;
/*     */     } 
/* 556 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "30").equals("1")) {
/* 557 */       temp1 = String.valueOf(temp1) + "宸ヤ激,";
/* 558 */       temp2++;
/*     */     } 
/* 560 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "40").equals("1")) {
/* 561 */       temp1 = String.valueOf(temp1) + "鐢熻偛,";
/* 562 */       temp2++;
/*     */     } 
/* 564 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "50").equals("1")) {
/* 565 */       temp1 = String.valueOf(temp1) + "澶变笟,";
/* 566 */       temp2++;
/*     */     } 
/* 568 */     if (temp2 > 0) {
/* 569 */       return temp1;
/*     */     }
/* 571 */     return "";
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netcontinueaddverify2\NetContinueAddVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
