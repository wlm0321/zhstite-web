/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netcontinueaddverify;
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
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddRegVerifyBS;
/*     */ import com.insigma.siis.local.common.BatchOplog;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.task.taskzw20.oracle_jdbc;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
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
/*     */   public String getAaz001(String aab001) {
/*  58 */     NetContinueAddBS bs = new NetContinueAddBS();
/*     */     
/*  60 */     return bs.getAaz001(aab001);
/*     */   }
/*     */   public List getConAddRegInfo(String aaz001, String cae005) throws AppException {
/*  63 */     NetContinueAddBS bs = new NetContinueAddBS();
/*  64 */     return bs.getConAddRegInfo(aaz001, cae005);
/*     */   }
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/*  68 */     NetContinueAddBS bs = new NetContinueAddBS();
/*  69 */     return bs.getOrganizationInfo(aaz001, cae005);
/*     */   }
/*     */   public List getOrganizationInfo2(String aaz001, String cae005, String aab301) throws AppException {
/*  72 */     HBSession sess = HBUtil.getHBSession();
/*  73 */     StringBuffer buff = new StringBuffer(
/*  74 */         "SELECT distinct a.aab001 aaz001,c.aab001,d.aab004,c.eab009,d.aab301 FROM netrep_jxv6.net_ac21@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ab01 c,ae10 d WHERE a.cae001=b.cae001 AND b.cae002='44' AND b.cae006='2' and b.cae004='1' and a.aac050='2' and c.aaz001=a.aab001 and d.aaz001=c.aaz001");
/*  75 */     buff.append(" and 0<(select count(1) FROM netrep_jxv6.net_ac22@SB_NET_LINK  WHERE cae001=a.cae001 and aae140<>'30') ");
/*  76 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/*  77 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/*  79 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/*  80 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/*  82 */     if (aab301 != null && !"".equalsIgnoreCase(aab301)) {
/*  83 */       buff.append(" and d.aab301='" + aab301 + "'");
/*     */     }
/*  85 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/*  86 */     List list = sQLQuery.list();
/*  87 */     return list;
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
/*     */   public List<NetConAddReg2DTO> checkBarMSG(String data) throws AppException {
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
/*     */     //   43: aload_1
/*     */     //   44: invokestatic fromObject : (Ljava/lang/Object;)Lnet/sf/json/JSONArray;
/*     */     //   47: astore #7
/*     */     //   49: new java/util/ArrayList
/*     */     //   52: dup
/*     */     //   53: invokespecial <init> : ()V
/*     */     //   56: astore #8
/*     */     //   58: iconst_0
/*     */     //   59: istore #9
/*     */     //   61: ldc '00'
/*     */     //   63: astore #10
/*     */     //   65: aload #7
/*     */     //   67: ifnull -> 1315
/*     */     //   70: aload #7
/*     */     //   72: invokevirtual isEmpty : ()Z
/*     */     //   75: ifne -> 1315
/*     */     //   78: iconst_0
/*     */     //   79: istore #11
/*     */     //   81: goto -> 1305
/*     */     //   84: aload #7
/*     */     //   86: iload #11
/*     */     //   88: invokevirtual getJSONObject : (I)Lnet/sf/json/JSONObject;
/*     */     //   91: astore #12
/*     */     //   93: aconst_null
/*     */     //   94: astore #13
/*     */     //   96: aconst_null
/*     */     //   97: astore #14
/*     */     //   99: aconst_null
/*     */     //   100: astore #15
/*     */     //   102: new com/insigma/siis/local/business/netdeclare/bs/NetConAddReg2DTO
/*     */     //   105: dup
/*     */     //   106: invokespecial <init> : ()V
/*     */     //   109: astore #16
/*     */     //   111: aload #16
/*     */     //   113: aload #12
/*     */     //   115: ldc 'check'
/*     */     //   117: invokevirtual getBoolean : (Ljava/lang/String;)Z
/*     */     //   120: invokevirtual setCheck : (Z)V
/*     */     //   123: aload #16
/*     */     //   125: aload #12
/*     */     //   127: ldc 'cae001'
/*     */     //   129: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   132: invokevirtual setCae001 : (Ljava/lang/String;)V
/*     */     //   135: aload #16
/*     */     //   137: aload #12
/*     */     //   139: ldc 'cae003'
/*     */     //   141: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   144: invokevirtual setCae003 : (Ljava/lang/String;)V
/*     */     //   147: aload #16
/*     */     //   149: aload #12
/*     */     //   151: ldc 'cae0005'
/*     */     //   153: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   156: invokevirtual setCae0005 : (Ljava/lang/String;)V
/*     */     //   159: aload #16
/*     */     //   161: aload #12
/*     */     //   163: ldc 'aab001'
/*     */     //   165: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   168: invokevirtual setAab001 : (Ljava/lang/String;)V
/*     */     //   171: aload #16
/*     */     //   173: aload #12
/*     */     //   175: ldc 'aaz001'
/*     */     //   177: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   180: invokevirtual setAaz001 : (Ljava/lang/String;)V
/*     */     //   183: aload #16
/*     */     //   185: aload #12
/*     */     //   187: ldc 'aab002'
/*     */     //   189: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   192: invokevirtual setAab002 : (Ljava/lang/String;)V
/*     */     //   195: aload #16
/*     */     //   197: aload #12
/*     */     //   199: ldc 'aab004'
/*     */     //   201: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   204: invokevirtual setAab004 : (Ljava/lang/String;)V
/*     */     //   207: aload #16
/*     */     //   209: aload #12
/*     */     //   211: ldc 'aac001'
/*     */     //   213: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   216: invokevirtual setAac001 : (Ljava/lang/String;)V
/*     */     //   219: aload #16
/*     */     //   221: aload #12
/*     */     //   223: ldc 'aac003'
/*     */     //   225: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   228: invokevirtual setAac003 : (Ljava/lang/String;)V
/*     */     //   231: aload #16
/*     */     //   233: aload #12
/*     */     //   235: ldc 'aac002'
/*     */     //   237: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   240: invokevirtual setAac002 : (Ljava/lang/String;)V
/*     */     //   243: aload #16
/*     */     //   245: aload #12
/*     */     //   247: ldc 'aac004'
/*     */     //   249: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   252: invokevirtual setAac004 : (Ljava/lang/String;)V
/*     */     //   255: aload #16
/*     */     //   257: aload #12
/*     */     //   259: ldc 'aac006'
/*     */     //   261: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   264: invokevirtual setAac006 : (Ljava/lang/String;)V
/*     */     //   267: aload #16
/*     */     //   269: aload #12
/*     */     //   271: ldc 'aac009'
/*     */     //   273: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   276: invokevirtual setAac009 : (Ljava/lang/String;)V
/*     */     //   279: aload #16
/*     */     //   281: aload #12
/*     */     //   283: ldc 'aac039'
/*     */     //   285: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   288: invokevirtual setAac039 : (Ljava/lang/String;)V
/*     */     //   291: aload #16
/*     */     //   293: aload #12
/*     */     //   295: ldc 'aac013'
/*     */     //   297: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   300: invokevirtual setAac013 : (Ljava/lang/String;)V
/*     */     //   303: aload #16
/*     */     //   305: aload #12
/*     */     //   307: ldc 'aae035'
/*     */     //   309: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   312: invokevirtual setAae035 : (Ljava/lang/String;)V
/*     */     //   315: aload #16
/*     */     //   317: aload #12
/*     */     //   319: ldc 'aae160'
/*     */     //   321: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   324: invokevirtual setAae160 : (Ljava/lang/String;)V
/*     */     //   327: aload #16
/*     */     //   329: aload #12
/*     */     //   331: ldc 'aae147'
/*     */     //   333: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   336: invokevirtual setAae147 : (Ljava/lang/String;)V
/*     */     //   339: aload #12
/*     */     //   341: ldc 'check'
/*     */     //   343: invokevirtual getBoolean : (Ljava/lang/String;)Z
/*     */     //   346: istore #9
/*     */     //   348: iload #9
/*     */     //   350: ifeq -> 1144
/*     */     //   353: aload #10
/*     */     //   355: aload #16
/*     */     //   357: invokevirtual getAac001 : ()Ljava/lang/String;
/*     */     //   360: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   363: ifeq -> 407
/*     */     //   366: aload #16
/*     */     //   368: ldc '浜哄憳閲嶅!'
/*     */     //   370: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   373: aload #16
/*     */     //   375: ldc '浜哄憳閲嶅!'
/*     */     //   377: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   380: aload #16
/*     */     //   382: iconst_0
/*     */     //   383: invokevirtual setCheck : (Z)V
/*     */     //   386: aload #16
/*     */     //   388: ldc_w '1'
/*     */     //   391: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   394: aload #8
/*     */     //   396: aload #16
/*     */     //   398: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   403: pop
/*     */     //   404: goto -> 1302
/*     */     //   407: aload #16
/*     */     //   409: invokevirtual getAac001 : ()Ljava/lang/String;
/*     */     //   412: invokestatic parseLong : (Ljava/lang/String;)J
/*     */     //   415: invokestatic valueOf : (J)Ljava/lang/Long;
/*     */     //   418: astore #13
/*     */     //   420: aload #16
/*     */     //   422: invokevirtual getAac001 : ()Ljava/lang/String;
/*     */     //   425: astore #10
/*     */     //   427: aload #16
/*     */     //   429: invokevirtual getAaz001 : ()Ljava/lang/String;
/*     */     //   432: astore #14
/*     */     //   434: aload #16
/*     */     //   436: invokevirtual getAac002 : ()Ljava/lang/String;
/*     */     //   439: astore #15
/*     */     //   441: aload #5
/*     */     //   443: aload #15
/*     */     //   445: invokevirtual checkIdCard : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   448: astore #17
/*     */     //   450: aload #17
/*     */     //   452: ldc_w 'Error'
/*     */     //   455: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
/*     */     //   458: ifeq -> 504
/*     */     //   461: aload #16
/*     */     //   463: ldc_w '韬唤璇佹湁璇?
/*     */     //   466: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   469: aload #16
/*     */     //   471: ldc_w '韬唤璇佹湁璇?
/*     */     //   474: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   477: aload #16
/*     */     //   479: ldc_w '1'
/*     */     //   482: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   485: aload #16
/*     */     //   487: iconst_0
/*     */     //   488: invokevirtual setCheck : (Z)V
/*     */     //   491: aload #8
/*     */     //   493: aload #16
/*     */     //   495: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   500: pop
/*     */     //   501: goto -> 1302
/*     */     //   504: aload_0
/*     */     //   505: aload #16
/*     */     //   507: invokevirtual getAac001 : ()Ljava/lang/String;
/*     */     //   510: invokestatic valueOf : (Ljava/lang/String;)Ljava/lang/Long;
/*     */     //   513: ldc2_w 20
/*     */     //   516: invokestatic valueOf : (J)Ljava/lang/Long;
/*     */     //   519: lconst_1
/*     */     //   520: invokestatic valueOf : (J)Ljava/lang/Long;
/*     */     //   523: aload #16
/*     */     //   525: invokevirtual getAac002 : ()Ljava/lang/String;
/*     */     //   528: invokevirtual ybcbxy : (Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Ljava/lang/String;
/*     */     //   531: astore #18
/*     */     //   533: ldc ''
/*     */     //   535: aload #18
/*     */     //   537: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   540: ifne -> 584
/*     */     //   543: aload #16
/*     */     //   545: aload #18
/*     */     //   547: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   550: aload #16
/*     */     //   552: aload #18
/*     */     //   554: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   557: aload #16
/*     */     //   559: ldc_w '1'
/*     */     //   562: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   565: aload #16
/*     */     //   567: iconst_0
/*     */     //   568: invokevirtual setCheck : (Z)V
/*     */     //   571: aload #8
/*     */     //   573: aload #16
/*     */     //   575: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   580: pop
/*     */     //   581: goto -> 1302
/*     */     //   584: aload_2
/*     */     //   585: aload #13
/*     */     //   587: aload #14
/*     */     //   589: aload #17
/*     */     //   591: invokevirtual getError : (Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
/*     */     //   594: astore #19
/*     */     //   596: aload #19
/*     */     //   598: ldc_w '1'
/*     */     //   601: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   604: ifeq -> 703
/*     */     //   607: aload #16
/*     */     //   609: ldc_w '鑷皨鑱屼笟鍦ㄤ繚'
/*     */     //   612: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   615: aload #16
/*     */     //   617: ldc_w '鑷皨鑱屼笟鍦ㄤ繚'
/*     */     //   620: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   623: aload #16
/*     */     //   625: ldc_w '3'
/*     */     //   628: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   631: aload #16
/*     */     //   633: invokevirtual getAae147 : ()Ljava/lang/String;
/*     */     //   636: ldc_w '1'
/*     */     //   639: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   642: ifeq -> 1089
/*     */     //   645: aload_2
/*     */     //   646: aload #16
/*     */     //   648: invokevirtual getAac001 : ()Ljava/lang/String;
/*     */     //   651: invokestatic valueOf : (Ljava/lang/String;)Ljava/lang/Long;
/*     */     //   654: invokevirtual checkBujiao : (Ljava/lang/Long;)Ljava/lang/String;
/*     */     //   657: astore #20
/*     */     //   659: aload #20
/*     */     //   661: ldc_w '3'
/*     */     //   664: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   667: ifeq -> 1089
/*     */     //   670: aload #16
/*     */     //   672: ldc_w '宸叉湁鑷皨鑱屼笟缂磋垂璁板綍,涓嶅厑璁稿線鍓嶈ˉ缂翠竴涓湀'
/*     */     //   675: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   678: aload #16
/*     */     //   680: ldc_w '宸叉湁鑷皨鑱屼笟缂磋垂璁板綍,涓嶅厑璁稿線鍓嶈ˉ缂翠竴涓湀'
/*     */     //   683: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   686: aload #16
/*     */     //   688: ldc_w '1'
/*     */     //   691: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   694: aload #16
/*     */     //   696: iconst_0
/*     */     //   697: invokevirtual setCheck : (Z)V
/*     */     //   700: goto -> 1089
/*     */     //   703: aload #19
/*     */     //   705: ldc_w '2'
/*     */     //   708: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   711: ifeq -> 747
/*     */     //   714: aload #16
/*     */     //   716: ldc_w '姝や汉闇€绐楀彛鍔炵悊'
/*     */     //   719: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   722: aload #16
/*     */     //   724: ldc_w '姝や汉闇€绐楀彛鍔炵悊'
/*     */     //   727: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   730: aload #16
/*     */     //   732: ldc_w '1'
/*     */     //   735: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   738: aload #16
/*     */     //   740: iconst_0
/*     */     //   741: invokevirtual setCheck : (Z)V
/*     */     //   744: goto -> 1089
/*     */     //   747: aload #19
/*     */     //   749: ldc_w '4'
/*     */     //   752: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   755: ifeq -> 785
/*     */     //   758: aload #16
/*     */     //   760: ldc_w '鍩庝埂灞呬繚鍦ㄤ繚'
/*     */     //   763: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   766: aload #16
/*     */     //   768: ldc_w '鍩庝埂灞呬繚鍦ㄤ繚'
/*     */     //   771: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   774: aload #16
/*     */     //   776: ldc_w '4'
/*     */     //   779: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   782: goto -> 1089
/*     */     //   785: aload #19
/*     */     //   787: ldc_w '5'
/*     */     //   790: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   793: ifeq -> 823
/*     */     //   796: aload #16
/*     */     //   798: ldc_w '鍩庝埂灞呬繚鍦ㄤ繚鍜岃嚜璋嬭亴涓氬湪淇?
/*     */     //   801: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   804: aload #16
/*     */     //   806: ldc_w '鍩庝埂灞呬繚鍦ㄤ繚鍜岃嚜璋嬭亴涓氬湪淇?
/*     */     //   809: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   812: aload #16
/*     */     //   814: ldc_w '5'
/*     */     //   817: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   820: goto -> 1089
/*     */     //   823: aload #19
/*     */     //   825: ldc_w '7'
/*     */     //   828: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   831: ifeq -> 930
/*     */     //   834: aload #16
/*     */     //   836: ldc_w '997233鍖荤枟澶变笟鐧昏鍦ㄤ繚'
/*     */     //   839: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   842: aload #16
/*     */     //   844: ldc_w '997233鍖荤枟澶变笟鐧昏鍦ㄤ繚'
/*     */     //   847: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   850: aload #16
/*     */     //   852: ldc_w '7'
/*     */     //   855: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   858: aload #16
/*     */     //   860: invokevirtual getAae147 : ()Ljava/lang/String;
/*     */     //   863: ldc_w '1'
/*     */     //   866: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   869: ifeq -> 1089
/*     */     //   872: aload_2
/*     */     //   873: aload #16
/*     */     //   875: invokevirtual getAac001 : ()Ljava/lang/String;
/*     */     //   878: invokestatic valueOf : (Ljava/lang/String;)Ljava/lang/Long;
/*     */     //   881: invokevirtual checkBujiao : (Ljava/lang/Long;)Ljava/lang/String;
/*     */     //   884: astore #20
/*     */     //   886: aload #20
/*     */     //   888: ldc_w '3'
/*     */     //   891: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   894: ifeq -> 1089
/*     */     //   897: aload #16
/*     */     //   899: ldc_w '宸叉湁鑷皨鑱屼笟缂磋垂璁板綍,涓嶅厑璁稿線鍓嶈ˉ缂翠竴涓湀'
/*     */     //   902: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   905: aload #16
/*     */     //   907: ldc_w '宸叉湁鑷皨鑱屼笟缂磋垂璁板綍,涓嶅厑璁稿線鍓嶈ˉ缂翠竴涓湀'
/*     */     //   910: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   913: aload #16
/*     */     //   915: ldc_w '1'
/*     */     //   918: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   921: aload #16
/*     */     //   923: iconst_0
/*     */     //   924: invokevirtual setCheck : (Z)V
/*     */     //   927: goto -> 1089
/*     */     //   930: aload #19
/*     */     //   932: ldc_w '3'
/*     */     //   935: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   938: ifeq -> 1017
/*     */     //   941: aload #4
/*     */     //   943: aload #13
/*     */     //   945: ldc_w '20'
/*     */     //   948: invokevirtual medicalInsuranceInterrupt : (Ljava/lang/Long;Ljava/lang/String;)Ljava/lang/String;
/*     */     //   951: astore #20
/*     */     //   953: aload #20
/*     */     //   955: ldc_w 'false'
/*     */     //   958: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
/*     */     //   961: ifne -> 991
/*     */     //   964: aload #16
/*     */     //   966: ldc_w '鍖荤枟涓柇瓒呰繃3涓湀,鍖荤枟寰呴亣6涓湀鍚庝韩鍙楋紒'
/*     */     //   969: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   972: aload #16
/*     */     //   974: ldc_w '鍖荤枟涓柇瓒呰繃3涓湀,鍖荤枟寰呴亣鍋?涓湀鍚庝韩鍙楋紒'
/*     */     //   977: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   980: aload #16
/*     */     //   982: ldc_w '0'
/*     */     //   985: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   988: goto -> 1089
/*     */     //   991: aload #16
/*     */     //   993: ldc_w '鍙互瀹℃牳锛?
/*     */     //   996: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   999: aload #16
/*     */     //   1001: ldc_w '0'
/*     */     //   1004: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   1007: aload #16
/*     */     //   1009: ldc ''
/*     */     //   1011: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   1014: goto -> 1089
/*     */     //   1017: aload #16
/*     */     //   1019: new java/lang/StringBuilder
/*     */     //   1022: dup
/*     */     //   1023: ldc_w '鍦?
/*     */     //   1026: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1029: aload #19
/*     */     //   1031: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1034: ldc_w '鍗曚綅鍙備繚,涓嶈兘鐢虫姤!'
/*     */     //   1037: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1040: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   1043: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   1046: aload #16
/*     */     //   1048: new java/lang/StringBuilder
/*     */     //   1051: dup
/*     */     //   1052: ldc_w '鍦?
/*     */     //   1055: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1058: aload #19
/*     */     //   1060: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1063: ldc_w '鍗曚綅鍙備繚,涓嶈兘鐢虫姤!'
/*     */     //   1066: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1069: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   1072: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   1075: aload #16
/*     */     //   1077: iconst_0
/*     */     //   1078: invokevirtual setCheck : (Z)V
/*     */     //   1081: aload #16
/*     */     //   1083: ldc_w '1'
/*     */     //   1086: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   1089: aload_0
/*     */     //   1090: aload #16
/*     */     //   1092: invokevirtual getCae001 : ()Ljava/lang/String;
/*     */     //   1095: invokestatic valueOf : (Ljava/lang/String;)Ljava/lang/Long;
/*     */     //   1098: invokevirtual CheckInsurance : (Ljava/lang/Long;)Ljava/lang/String;
/*     */     //   1101: astore #20
/*     */     //   1103: aload #20
/*     */     //   1105: ldc ''
/*     */     //   1107: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   1110: ifne -> 1165
/*     */     //   1113: aload #16
/*     */     //   1115: aload #20
/*     */     //   1117: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   1120: aload #16
/*     */     //   1122: iconst_0
/*     */     //   1123: invokevirtual setCheck : (Z)V
/*     */     //   1126: aload #16
/*     */     //   1128: aload #20
/*     */     //   1130: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   1133: aload #16
/*     */     //   1135: ldc_w '1'
/*     */     //   1138: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   1141: goto -> 1165
/*     */     //   1144: aload #16
/*     */     //   1146: ldc ''
/*     */     //   1148: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   1151: aload #16
/*     */     //   1153: ldc ''
/*     */     //   1155: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   1158: aload #16
/*     */     //   1160: ldc ''
/*     */     //   1162: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   1165: aload #16
/*     */     //   1167: invokevirtual getFlag : ()Ljava/lang/String;
/*     */     //   1170: ldc_w '0'
/*     */     //   1173: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   1176: ifeq -> 1292
/*     */     //   1179: aload #16
/*     */     //   1181: invokevirtual getAae147 : ()Ljava/lang/String;
/*     */     //   1184: ldc_w '1'
/*     */     //   1187: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   1190: ifeq -> 1292
/*     */     //   1193: aload_2
/*     */     //   1194: aload #16
/*     */     //   1196: invokevirtual getAac001 : ()Ljava/lang/String;
/*     */     //   1199: invokestatic valueOf : (Ljava/lang/String;)Ljava/lang/Long;
/*     */     //   1202: invokevirtual checkBujiao : (Ljava/lang/Long;)Ljava/lang/String;
/*     */     //   1205: astore #17
/*     */     //   1207: aload #17
/*     */     //   1209: ldc_w '2'
/*     */     //   1212: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   1215: ifeq -> 1251
/*     */     //   1218: aload #16
/*     */     //   1220: ldc_w '姝や汉涓嶅厑璁稿悜鍓嶈ˉ缂翠竴涓湀,宸叉湁缂磋垂璁板綍'
/*     */     //   1223: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   1226: aload #16
/*     */     //   1228: ldc_w '姝や汉涓嶅厑璁稿悜鍓嶈ˉ缂翠竴涓湀,宸叉湁缂磋垂璁板綍'
/*     */     //   1231: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   1234: aload #16
/*     */     //   1236: ldc_w '1'
/*     */     //   1239: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   1242: aload #16
/*     */     //   1244: iconst_0
/*     */     //   1245: invokevirtual setCheck : (Z)V
/*     */     //   1248: goto -> 1292
/*     */     //   1251: aload #17
/*     */     //   1253: ldc_w '3'
/*     */     //   1256: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   1259: ifeq -> 1292
/*     */     //   1262: aload #16
/*     */     //   1264: ldc_w '宸叉湁鑷皨鑱屼笟缂磋垂璁板綍,涓嶅厑璁稿線鍓嶈ˉ缂翠竴涓湀'
/*     */     //   1267: invokevirtual setMsg : (Ljava/lang/String;)V
/*     */     //   1270: aload #16
/*     */     //   1272: ldc_w '宸叉湁鑷皨鑱屼笟缂磋垂璁板綍,涓嶅厑璁稿線鍓嶈ˉ缂翠竴涓湀'
/*     */     //   1275: invokevirtual setCae009 : (Ljava/lang/String;)V
/*     */     //   1278: aload #16
/*     */     //   1280: ldc_w '1'
/*     */     //   1283: invokevirtual setFlag : (Ljava/lang/String;)V
/*     */     //   1286: aload #16
/*     */     //   1288: iconst_0
/*     */     //   1289: invokevirtual setCheck : (Z)V
/*     */     //   1292: aload #8
/*     */     //   1294: aload #16
/*     */     //   1296: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   1301: pop
/*     */     //   1302: iinc #11, 1
/*     */     //   1305: iload #11
/*     */     //   1307: aload #7
/*     */     //   1309: invokevirtual size : ()I
/*     */     //   1312: if_icmplt -> 84
/*     */     //   1315: aload #8
/*     */     //   1317: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #90	-> 0
/*     */     //   #91	-> 8
/*     */     //   #92	-> 16
/*     */     //   #93	-> 25
/*     */     //   #94	-> 34
/*     */     //   #95	-> 43
/*     */     //   #96	-> 49
/*     */     //   #97	-> 58
/*     */     //   #98	-> 61
/*     */     //   #99	-> 65
/*     */     //   #100	-> 78
/*     */     //   #101	-> 84
/*     */     //   #102	-> 93
/*     */     //   #103	-> 96
/*     */     //   #104	-> 99
/*     */     //   #105	-> 102
/*     */     //   #106	-> 111
/*     */     //   #107	-> 123
/*     */     //   #108	-> 135
/*     */     //   #109	-> 147
/*     */     //   #110	-> 159
/*     */     //   #111	-> 171
/*     */     //   #112	-> 183
/*     */     //   #113	-> 195
/*     */     //   #114	-> 207
/*     */     //   #115	-> 219
/*     */     //   #116	-> 231
/*     */     //   #117	-> 243
/*     */     //   #118	-> 255
/*     */     //   #119	-> 267
/*     */     //   #120	-> 279
/*     */     //   #121	-> 291
/*     */     //   #122	-> 303
/*     */     //   #123	-> 315
/*     */     //   #124	-> 327
/*     */     //   #125	-> 339
/*     */     //   #126	-> 348
/*     */     //   #127	-> 353
/*     */     //   #128	-> 366
/*     */     //   #129	-> 373
/*     */     //   #130	-> 380
/*     */     //   #131	-> 386
/*     */     //   #132	-> 394
/*     */     //   #133	-> 404
/*     */     //   #135	-> 407
/*     */     //   #136	-> 420
/*     */     //   #137	-> 427
/*     */     //   #138	-> 434
/*     */     //   #139	-> 441
/*     */     //   #140	-> 450
/*     */     //   #141	-> 461
/*     */     //   #142	-> 469
/*     */     //   #143	-> 477
/*     */     //   #144	-> 485
/*     */     //   #145	-> 491
/*     */     //   #146	-> 501
/*     */     //   #149	-> 504
/*     */     //   #150	-> 533
/*     */     //   #151	-> 543
/*     */     //   #152	-> 550
/*     */     //   #153	-> 557
/*     */     //   #154	-> 565
/*     */     //   #155	-> 571
/*     */     //   #156	-> 581
/*     */     //   #158	-> 584
/*     */     //   #159	-> 596
/*     */     //   #160	-> 607
/*     */     //   #161	-> 615
/*     */     //   #162	-> 623
/*     */     //   #163	-> 631
/*     */     //   #164	-> 645
/*     */     //   #165	-> 659
/*     */     //   #166	-> 670
/*     */     //   #167	-> 678
/*     */     //   #168	-> 686
/*     */     //   #169	-> 694
/*     */     //   #173	-> 703
/*     */     //   #174	-> 714
/*     */     //   #175	-> 722
/*     */     //   #176	-> 730
/*     */     //   #177	-> 738
/*     */     //   #178	-> 747
/*     */     //   #179	-> 758
/*     */     //   #180	-> 766
/*     */     //   #181	-> 774
/*     */     //   #182	-> 785
/*     */     //   #183	-> 796
/*     */     //   #184	-> 804
/*     */     //   #185	-> 812
/*     */     //   #186	-> 823
/*     */     //   #187	-> 834
/*     */     //   #188	-> 842
/*     */     //   #189	-> 850
/*     */     //   #190	-> 858
/*     */     //   #191	-> 872
/*     */     //   #192	-> 886
/*     */     //   #193	-> 897
/*     */     //   #194	-> 905
/*     */     //   #195	-> 913
/*     */     //   #196	-> 921
/*     */     //   #199	-> 930
/*     */     //   #200	-> 941
/*     */     //   #202	-> 953
/*     */     //   #203	-> 964
/*     */     //   #204	-> 972
/*     */     //   #205	-> 980
/*     */     //   #207	-> 991
/*     */     //   #208	-> 999
/*     */     //   #209	-> 1007
/*     */     //   #216	-> 1017
/*     */     //   #217	-> 1046
/*     */     //   #218	-> 1075
/*     */     //   #219	-> 1081
/*     */     //   #230	-> 1089
/*     */     //   #232	-> 1103
/*     */     //   #233	-> 1113
/*     */     //   #234	-> 1120
/*     */     //   #235	-> 1126
/*     */     //   #236	-> 1133
/*     */     //   #242	-> 1144
/*     */     //   #243	-> 1151
/*     */     //   #244	-> 1158
/*     */     //   #246	-> 1165
/*     */     //   #247	-> 1179
/*     */     //   #248	-> 1193
/*     */     //   #249	-> 1207
/*     */     //   #250	-> 1218
/*     */     //   #251	-> 1226
/*     */     //   #252	-> 1234
/*     */     //   #253	-> 1242
/*     */     //   #254	-> 1251
/*     */     //   #255	-> 1262
/*     */     //   #256	-> 1270
/*     */     //   #257	-> 1278
/*     */     //   #258	-> 1286
/*     */     //   #262	-> 1292
/*     */     //   #100	-> 1302
/*     */     //   #265	-> 1315
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	1318	0	this	Lcom/insigma/siis/local/module/netdeclare/netcontinueaddverify/NetContinueAddVS;
/*     */     //   0	1318	1	data	Ljava/lang/String;
/*     */     //   8	1310	2	bs	Lcom/insigma/siis/local/business/netdeclare/bs/NetContinueAddBS;
/*     */     //   16	1302	3	syscal	Lcom/insigma/siis/local/util/SysCal;
/*     */     //   25	1293	4	alert	Lcom/insigma/siis/local/business/archivesmgmt/archivesbuild/bs/ShuXingAlterBS;
/*     */     //   34	1284	5	idCardManageBS	Lcom/insigma/siis/local/business/archivesmgmt/archivesbuild/bs/IdCardManageBS;
/*     */     //   43	1275	6	payBs	Lcom/insigma/siis/local/business/archivesmgmt/archivesbuild/bs/UnitsPublicBS;
/*     */     //   49	1269	7	list	Lnet/sf/json/JSONArray;
/*     */     //   58	1260	8	rtList	Ljava/util/List;
/*     */     //   61	1257	9	bool	Z
/*     */     //   65	1253	10	aac001_1	Ljava/lang/String;
/*     */     //   81	1234	11	i	I
/*     */     //   93	1209	12	jObj	Lnet/sf/json/JSONObject;
/*     */     //   96	1206	13	aac001	Ljava/lang/Long;
/*     */     //   99	1203	14	aaz001	Ljava/lang/String;
/*     */     //   102	1200	15	aae135	Ljava/lang/String;
/*     */     //   111	1191	16	dto	Lcom/insigma/siis/local/business/netdeclare/bs/NetConAddReg2DTO;
/*     */     //   450	694	17	aae135_new	Ljava/lang/String;
/*     */     //   533	611	18	retmsg	Ljava/lang/String;
/*     */     //   596	548	19	msg	Ljava/lang/String;
/*     */     //   659	41	20	bjbz	Ljava/lang/String;
/*     */     //   886	41	20	bjbz	Ljava/lang/String;
/*     */     //   953	64	20	rybm	Ljava/lang/String;
/*     */     //   1103	41	20	tempInsurance	Ljava/lang/String;
/*     */     //   1207	85	17	bjbz	Ljava/lang/String;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   58	1260	8	rtList	Ljava/util/List<Lcom/insigma/siis/local/business/netdeclare/bs/NetConAddReg2DTO;>;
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
/*     */   public void save(NetConAddRegDTO dto) throws AppException {
/* 269 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 270 */     logDto.setAaa121("A40008");
/* 271 */     Long aaz002 = null;
/*     */     try {
/* 273 */       aaz002 = BusinessLogBS.initializeBusLog("A40008", "1");
/* 274 */     } catch (Exception e) {
/* 275 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 277 */     dto.setAaz002(aaz002);
/* 278 */     NetContinueAddBS bs = new NetContinueAddBS();
/* 279 */     bs.save(dto);
/* 280 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 284 */     HBSession session = HBUtil.getHBSession();
/* 285 */     BatchOplog blog = new BatchOplog();
/* 286 */     SysCal syscal = new SysCal();
/* 287 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 288 */     Query query = session
/* 289 */       .createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 290 */     query.setLong("aaz002", aaz002.longValue());
/* 291 */     List<Aa50> listAa50 = query.list();
/* 292 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 293 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 294 */     Long aaz001 = null;
/* 295 */     Long aac001_1 = null;
/* 296 */     if (listAa50.size() <= 0) {
/* 297 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 299 */     for (int i = 0; i < listAa50.size(); i++) {
/* 300 */       Aa50 aa50 = listAa50.get(i);
/* 301 */       if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 302 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 303 */         Ac02DTO ac02 = new Ac02DTO();
/* 304 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 305 */         ac02.setEaz132("1");
/*     */         
/* 307 */         ac02.setAac008("1");
/* 308 */         ac02.setAae031(ac21.getAae030());
/* 309 */         list_ac02.add(ac02);
/* 310 */       } else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 311 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 312 */         Ac20DTO ac20 = new Ac20DTO();
/* 313 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 314 */         ac20.setEaz132("1");
/* 315 */         ac20.setAac031("1");
/* 316 */         ac20.setAae031(ac22.getAae030());
/* 317 */         list_ac20.add(ac20);
/*     */       } 
/*     */     } 
/* 320 */     bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 321 */     bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), 
/* 322 */         (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     
/* 324 */     session.flush();
/* 325 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*     */     try {
/* 327 */       CallableStatement proc = session.connection().prepareCall(
/* 328 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 329 */       proc.setLong(1, aaz002.longValue());
/* 330 */       proc.setLong(2, syscal.getOpym().longValue());
/* 331 */       proc.setString(3, "0");
/* 332 */       proc.setString(4, aae011);
/* 333 */       proc.registerOutParameter(5, 4);
/* 334 */       proc.registerOutParameter(6, 12);
/* 335 */       proc.execute();
/* 336 */       int return_ret = proc.getInt(5);
/* 337 */       String return_msg = proc.getString(6);
/* 338 */       proc.close();
/* 339 */       if (return_ret == -1) {
/* 340 */         throw new AppException(return_msg);
/*     */       }
/* 342 */     } catch (Exception e) {
/* 343 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */     
/* 346 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 347 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/*     */     
/* 349 */     PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(((Ac20DTO)list_ac20.get(0)).getAac001(), ((Ac20DTO)list_ac20.get(0)).getAaz001());
/* 350 */     DeferredContrApplyBS dcbs = new DeferredContrApplyBS();
/* 351 */     Long begin_bj = Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1));
/*     */     
/* 353 */     if (propertydto.getEab014().equals("0")) {
/* 354 */       for (int k = 0; k < list_ac20.size(); k++) {
/* 355 */         if (((Ac20DTO)list_ac20.get(k)).getAae140().equals("10") && (
/* 356 */           (Ac20DTO)list_ac20.get(k)).getAae030().longValue() == begin_bj.longValue()) {
/* 357 */           SubsequentCollectionDTO scdto = new SubsequentCollectionDTO();
/* 358 */           scdto.setEaa035("1");
/* 359 */           scdto.setAaa115("8");
/* 360 */           scdto.setAab033("2");
/* 361 */           scdto.setAaa121("A20107");
/* 362 */           if (propertydto.getEab014().equals("0")) {
/* 363 */             scdto.setEaz133("1");
/*     */           } else {
/* 365 */             scdto.setEaz133("2");
/*     */           } 
/* 367 */           scdto.setSno(aaz002);
/* 368 */           scdto.setParameters(((Ac20DTO)list_ac20.get(k)).getAaz159(), ((Ac20DTO)list_ac20.get(k)).getAaz157(), ((Ac20DTO)list_ac20.get(k)).getAaz001(), ((Ac20DTO)list_ac20.get(k)).getAac001(), propertydto.getAac003(), ((Ac20DTO)list_ac20.get(k)).getAae140(), ((Ac20DTO)list_ac20.get(k)).getEzd001(), ((Ac20DTO)list_ac20.get(k)).getAic020().doubleValue(), ((Ac20DTO)list_ac20.get(k)).getAic020().doubleValue(), "7", ((Ac20DTO)list_ac20.get(k)).getAae030(), begin_bj);
/* 369 */           dcbs.save(aaz002, scdto);
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 375 */     (new DeferredContrApplyBS(aaz002)).audit((SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS());
/*     */     
/* 377 */     int h = 0;
/* 378 */     for (int j = 0; j < list_ac20.size(); j++) {
/* 379 */       if (((Ac20DTO)list_ac20.get(j)).getAae140().substring(0, 1).equals("2")) {
/* 380 */         h = 1;
/*     */         break;
/*     */       } 
/*     */     } 
/* 384 */     if (h == 1) {
/* 385 */       Long time = Long.valueOf(String.valueOf(String.valueOf(syscal.getOpym())) + "01");
/* 386 */       List<Long> Lst = new ArrayList<Long>();
/* 387 */       for (int k = 0; k < list_ac20.size(); k++) {
/* 388 */         Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 389 */         aac001_1 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 390 */         if (Lst == null || Lst.isEmpty()) {
/* 391 */           Lst.add(aac001);
/* 392 */           PeopertyDTO dto_old = ppbs.getPeopertyDTO(aac001);
/* 393 */           Date aae035 = DateUtil.compactStringToDate(String.valueOf(time));
/*     */ 
/*     */           
/* 396 */           String eac070 = "0";
/* 397 */           Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 398 */           query_ac02.setLong("aac001", aac001.longValue());
/* 399 */           List<Ac02> ac02Lst = query_ac02.list();
/* 400 */           if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 401 */             Ac02 ac02 = ac02Lst.get(0);
/* 402 */             eac070 = ac02.getEac070();
/*     */           } 
/*     */           
/* 405 */           String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 406 */           if (!flag.equalsIgnoreCase("false")) {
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
/* 419 */               akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(1L));
/* 420 */             } catch (Exception e) {
/* 421 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */             } 
/* 423 */             sxbs.audit3(aac001, akc021);
/*     */           } else {
/*     */             String akc021; try {
/* 426 */               akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 427 */             } catch (Exception e) {
/* 428 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */             } 
/* 430 */             sxbs.audit3(aac001, akc021);
/*     */           } 
/*     */         } else {
/* 433 */           int m = 0;
/* 434 */           for (int n = 0; n < Lst.size(); n++) {
/* 435 */             if (((Long)Lst.get(n)).intValue() == aac001.intValue()) {
/* 436 */               m = 1;
/*     */               break;
/*     */             } 
/*     */           } 
/* 440 */           if (m == 0) {
/* 441 */             Lst.add(aac001);
/* 442 */             PeopertyDTO dto_old = ppbs.getPeopertyDTO(aac001);
/* 443 */             Date aae035 = DateUtil.compactStringToDate(String.valueOf(time));
/*     */ 
/*     */             
/* 446 */             String eac070 = "0";
/* 447 */             Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 448 */             query_ac02.setLong("aac001", aac001.longValue());
/* 449 */             List<Ac02> ac02Lst = query_ac02.list();
/* 450 */             if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 451 */               Ac02 ac02 = ac02Lst.get(0);
/* 452 */               eac070 = ac02.getEac070();
/*     */             } 
/*     */             
/* 455 */             String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 456 */             if (!flag.equalsIgnoreCase("false")) {
/*     */               String akc021;
/*     */               
/*     */               try {
/* 460 */                 akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(1L));
/* 461 */               } catch (Exception e) {
/* 462 */                 throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */               } 
/* 464 */               sxbs.audit3(aac001, akc021);
/*     */             } else {
/*     */               String akc021; try {
/* 467 */                 akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 468 */               } catch (Exception e) {
/* 469 */                 throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */               } 
/* 471 */               sxbs.audit3(aac001, akc021);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 479 */     session.flush();
/* 480 */     blog.writeSbdsUserLog(aaz001, aac001_1);
/* 481 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 482 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveFail(NetConAddRegDTO dto) throws AppException {
/* 487 */     NetContinueAddBS bs = new NetContinueAddBS();
/* 488 */     bs.saveFail(dto);
/*     */   }
/*     */ 
/*     */   
/*     */   public String CheckInsurance(Long cae001) throws AppException {
/* 493 */     String temp1 = "";
/* 494 */     int temp2 = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 499 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "20").equals("1")) {
/* 500 */       temp1 = String.valueOf(temp1) + "鑱屽伐鍖讳繚,";
/* 501 */       temp2++;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 507 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "40").equals("1")) {
/* 508 */       temp1 = String.valueOf(temp1) + "鐢熻偛,";
/* 509 */       temp2++;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 515 */     if (temp2 > 0) {
/* 516 */       return temp1;
/*     */     }
/* 518 */     return "";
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
/*     */   public String ybcbxy(Long aac001, Long aae140, Long flag, String aae135) throws AppException {
/* 531 */     String aae011 = null;
/*     */     try {
/* 533 */       aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 534 */     } catch (Exception e) {
/* 535 */       aae011 = "admin";
/*     */     } 
/*     */ 
/*     */     
/* 539 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 540 */     jdbc.getConnection();
/* 541 */     CallableStatement proc = null;
/* 542 */     String msg = "";
/*     */     try {
/* 544 */       proc = jdbc.getConn().prepareCall("{call ybcbxysfz(?,?,?,?,?,?)}");
/* 545 */       proc.setLong(1, aac001.longValue());
/* 546 */       proc.setLong(2, aae140.longValue());
/* 547 */       proc.setLong(3, flag.longValue());
/* 548 */       proc.setString(4, aae135);
/* 549 */       proc.registerOutParameter(5, 4);
/* 550 */       proc.registerOutParameter(6, 12);
/* 551 */       proc.execute();
/* 552 */       int ret = proc.getInt(5);
/* 553 */       msg = proc.getString(6);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 558 */       if (ret == 0) {
/* 559 */         msg = "";
/*     */       }
/*     */ 
/*     */       
/* 563 */       if (jdbc.getConn() != null) {
/* 564 */         jdbc.getConn().close();
/*     */       }
/* 566 */       if (proc != null) {
/* 567 */         proc.close();
/* 568 */         proc = null;
/*     */       }
/*     */     
/*     */     }
/* 572 */     catch (Exception e) {
/* 573 */       throw new AppException(e.getMessage());
/*     */     } finally {
/*     */ 
/*     */       
/*     */       try {
/* 578 */         if (jdbc.getConn() != null) {
/* 579 */           jdbc.getConn().close();
/*     */         }
/* 581 */         if (proc != null) {
/* 582 */           proc.close();
/* 583 */           proc = null;
/*     */         }
/*     */       
/* 586 */       } catch (Exception e) {
/* 587 */         System.out.println(e);
/*     */       } 
/*     */     } 
/*     */     
/* 591 */     return msg;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netcontinueaddverify\NetContinueAddVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
