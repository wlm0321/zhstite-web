/*     */ package WEB.com.insigma.siis.local.module.transfer.Information;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageAccountBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.transfer.bs.InfomationTableDTO;
/*     */ import com.insigma.siis.local.business.transfer.bs.InformationTableUpBS;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC90;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC91;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.module.transfer.Information.InformationTableUpFrom;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InformationTableUpVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String checkIc03(Long aac001) throws AppException {
/*  30 */     InformationTableUpBS itub = new InformationTableUpBS();
/*  31 */     return itub.checkIc03(aac001);
/*     */   }
/*     */   public void calculatertOldAgeAccount(Long aac001, Long eac038, String eac040) throws AppException {
/*  34 */     OldageAccountBS bs = new OldageAccountBS();
/*  35 */     HBSession sess = HBUtil.getHBSession();
/*  36 */     List<Ac20> li_ac20 = sess.createQuery("from Ac20 where aae140='10' and aac001=" + aac001).list();
/*  37 */     if (li_ac20.size() > 0) {
/*  38 */       OldageAccountBS.calculatertAccount(((Ac20)li_ac20.get(0)).getAaz159(), Long.valueOf(eac038.longValue() / 100L), eac040);
/*     */     } else {
/*  40 */       throw new AppException("鏈壘鍒拌缁撴伅闄╃");
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<InfomationTableDTO> seleInfo(String aae270, String aae135) throws AppException {
/*  45 */     InformationTableUpBS itub = new InformationTableUpBS();
/*  46 */     return itub.seleInfo(aae270, aae135);
/*     */   }
/*     */   public String seleInfo2(String aac001) {
/*  49 */     return null;
/*     */   }
/*     */   public String save(InformationTableUpFrom from) throws AppException {
/*  52 */     IC90 ic90 = new IC90();
/*  53 */     CopyIgnoreProperty.copy(from, ic90);
/*  54 */     ic90.setAad109(from.getAad019());
/*  55 */     ic90.setAaz341((new StringBuilder(String.valueOf(Long.parseLong(from.getAaz341b())))).toString());
/*  56 */     String[] liic91 = from.getBaowen().split("\n");
/*  57 */     List<IC91> sbpzic91 = new ArrayList<IC91>();
/*  58 */     InfomationTableDTO dto = new InfomationTableDTO();
/*  59 */     for (int i = 0; i < liic91.length; i++) {
/*  60 */       String[] aa = liic91[i].split("\\|");
/*  61 */       IC91 ic91 = new IC91();
/*  62 */       ic91.setAaz341(aa[0]);
/*  63 */       ic91.setAac001(aa[1]);
/*  64 */       ic91.setAab301(aa[2]);
/*  65 */       ic91.setAab299(aa[3]);
/*  66 */       ic91.setAab300(aa[4]);
/*  67 */       if (!aa[5].equals("") && aa[5] != null && !aa[5].equals(" "))
/*  68 */         ic91.setAae001(Long.valueOf(Long.parseLong(aa[5]))); 
/*  69 */       if (!aa[6].equals("") && aa[6] != null && !aa[6].equals(" "))
/*  70 */         ic91.setAae041(Long.valueOf(Long.parseLong(aa[6]))); 
/*  71 */       if (!aa[7].equals("") && aa[7] != null && !aa[7].equals(" "))
/*  72 */         ic91.setAae042(Long.valueOf(Long.parseLong(aa[7]))); 
/*  73 */       if (!aa[8].equals("") && aa[8] != null && !aa[8].equals(" "))
/*  74 */         ic91.setAae202(Long.valueOf(Long.parseLong(aa[8]))); 
/*  75 */       if (!aa[9].equals("") && aa[9] != null && !aa[9].equals(" "))
/*  76 */         ic91.setAae180(Double.valueOf(Double.parseDouble(aa[9]))); 
/*  77 */       if (!aa[10].equals("") && aa[10] != null && !aa[10].equals(" "))
/*  78 */         ic91.setAaa042(Double.valueOf(Double.parseDouble(aa[10]))); 
/*  79 */       if (!aa[11].equals("") && aa[11] != null && !aa[11].equals(" "))
/*  80 */         ic91.setAaa043(Double.valueOf(Double.parseDouble(aa[11]))); 
/*  81 */       if (!aa[12].equals("") && aa[12] != null && !aa[12].equals(" "))
/*  82 */         ic91.setAaa041(Double.valueOf(Double.parseDouble(aa[12]))); 
/*  83 */       if (!aa[13].equals("") && aa[13] != null && !aa[13].equals(" "))
/*  84 */         ic91.setAae381(Double.valueOf(Double.parseDouble(aa[13]))); 
/*  85 */       if (!aa[14].equals("") && aa[14] != null && !aa[14].equals(" "))
/*  86 */         ic91.setAae264(Double.valueOf(Double.parseDouble(aa[14]))); 
/*  87 */       if (!aa[15].equals("") && aa[15] != null && !aa[15].equals(" "))
/*  88 */         ic91.setAae269(Double.valueOf(Double.parseDouble(aa[15]))); 
/*  89 */       if (!aa[16].equals("") && aa[16] != null && !aa[16].equals(" "))
/*  90 */         ic91.setAae265(Double.valueOf(Double.parseDouble(aa[16]))); 
/*  91 */       if (!aa[17].equals("") && aa[17] != null && !aa[17].equals(" "))
/*  92 */         ic91.setAae382(Double.valueOf(Double.parseDouble(aa[17]))); 
/*  93 */       if (!aa[18].equals("") && aa[18] != null && !aa[18].equals(" "))
/*  94 */         ic91.setAae273(Double.valueOf(Double.parseDouble(aa[18]))); 
/*  95 */       ic91.setAae013(aa[19].replace("\r", ""));
/*  96 */       ic91.setNump(DateFactory.getNump());
/*  97 */       sbpzic91.add(ic91);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 127 */     String aaa121 = "";
/* 128 */     if (from.getEac071().equalsIgnoreCase("2")) {
/* 129 */       aaa121 = "A20027";
/* 130 */     } else if (from.getEac071().equalsIgnoreCase("3")) {
/* 131 */       aaa121 = "A20029";
/*     */     } 
/* 133 */     Long aaz002 = null;
/*     */     
/* 135 */     aaz002 = BusinessLogBS.initializeBusLog(aaa121, "1");
/* 136 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "BPT_IC");
/*     */     
/* 138 */     CopyIgnoreProperty.copy(from, dto);
/* 139 */     CopyIgnoreProperty.copy(ic90, dto);
/* 140 */     dto.setAaz002(aaz002);
/* 141 */     dto.setIc91(sbpzic91);
/* 142 */     dto.setAaz308(aaz308);
/*     */     try {
/* 144 */       (new InformationTableUpBS()).save(dto);
/* 145 */     } catch (Exception e) {
/*     */       
/* 147 */       e.printStackTrace();
/*     */     } 
/* 149 */     AuditManager.addAudit(aaz002);
/* 150 */     return (String)aaz002;
/*     */   }
/*     */   public void audit(Long aaz002) throws AppException {
/* 153 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 171 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 172 */     } catch (Exception e) {
/* 173 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\transfer\Information\InformationTableUpVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
