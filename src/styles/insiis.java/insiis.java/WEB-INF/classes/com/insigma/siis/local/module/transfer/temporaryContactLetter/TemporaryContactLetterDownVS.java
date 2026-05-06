/*     */ package WEB.com.insigma.siis.local.module.transfer.temporaryContactLetter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.transfer.bs.TemporaryContactLetterDownBS;
/*     */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC93;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC93;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.business.transfer.util.JieBaoWen;
/*     */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*     */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*     */ import com.insigma.siis.local.module.transfer.temporaryContactLetter.TemporaryContactLetterDownDTO;
/*     */ import com.insigma.siis.local.module.transfer.temporaryContactLetter.TemporaryContactLetterDownForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class TemporaryContactLetterDownVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<TemporaryContactLetterDownDTO> seleIC93(String str) throws Exception {
/*  27 */     String baowen = "selectFile;,110;#T04012;#";
/*  28 */     if (str != null && !str.equals(""))
/*     */     {
/*  30 */       str = str.substring(0, str.length() - 1); } 
/*  31 */     if (str == null || str.equals(""))
/*  32 */     { baowen = String.valueOf(baowen) + " "; }
/*  33 */     else { baowen = String.valueOf(baowen) + str; }
/*  34 */      return jiaoyi(baowen);
/*     */   }
/*     */   public List<TemporaryContactLetterDownDTO> jiaoyi(String baowen) throws Exception {
/*  37 */     TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/*  38 */     String str = ttod.jiaoyi(180, baowen);
/*  39 */     JieBaoWen<TemporaryContactLetterDownDTO, Object> jbw = new JieBaoWen();
/*  40 */     List<TemporaryContactLetterDownDTO> li_ic93 = jbw.JieOne(str, TemporaryContactLetterDownDTO.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  66 */     return li_ic93;
/*     */   }
/*     */   public String save2(TemporaryContactLetterDownForm form) throws AppException {
/*  69 */     Long aaz002 = BusinessLogBS.initializeBusLog("A14926", "1");
/*  70 */     form.setAaz002(aaz002);
/*  71 */     AuditManager.addAudit(aaz002);
/*  72 */     return (new TemporaryContactLetterDownBS()).save2(form);
/*     */   }
/*     */   public void audit(Long aaz002) throws AppException {
/*  75 */     (new TemporaryContactLetterDownBS()).audit(aaz002);
/*  76 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */   public String downIc93(String str) throws AppException {
/*  79 */     HBSession sess = HBUtil.getHBSession();
/*  80 */     String[] ae = str.split("\n");
/*  81 */     String stri = "";
/*  82 */     SBPZ_IC93 sbpzic93 = new SBPZ_IC93();
/*  83 */     for (int i = 0; i < ae.length; i++) {
/*  84 */       IC93 ic93 = new IC93();
/*  85 */       String[] aa = ae[i].split("\\|");
/*  86 */       if (!aa[0].equals("") && aa[0] != null) {
/*  87 */         ic93.setAaz341(aa[0]);
/*  88 */         ic93.setAab301(aa[1]);
/*  89 */         ic93.setAab299(aa[2]);
/*  90 */         ic93.setAae270(aa[3]);
/*  91 */         ic93.setAac003(aa[4]);
/*  92 */         ic93.setAac004(aa[5]);
/*  93 */         ic93.setAac002(aa[6]);
/*  94 */         ic93.setAac001(aa[7]);
/*  95 */         ic93.setAab300(aa[8]);
/*  96 */         ic93.setAae005(aa[9]);
/*  97 */         ic93.setAae011(aa[10]);
/*  98 */         ic93.setAae036(Long.valueOf(Long.parseLong(aa[11])));
/*  99 */         ic93.setAae013(aa[12]);
/* 100 */         ic93.setLxhlx2("T0401");
/* 101 */         CopyIgnoreProperty.copy(ic93, sbpzic93);
/* 102 */         sess.save(ic93);
/* 103 */         sess.save(sbpzic93);
/* 104 */         sess.flush();
/*     */         
/* 106 */         String baowen = "downFile;,falgDown;!110;#" + 
/* 107 */           DateFactory.getXuLieName("C03011") + ";#[HEAD]\n";
/* 108 */         HeadEntity he = new HeadEntity();
/* 109 */         he.setJilushu(1);
/* 110 */         he.setJiluzongshu(1);
/* 111 */         he.setGongneng("C03011");
/* 112 */         PingBaoWenTi<HeadEntity> head = new PingBaoWenTi();
/* 113 */         baowen = String.valueOf(baowen) + head.ping(he, "|") + "\n[AE90]\n" + DateFactory.getAaz341() + "|" + "330499" + "|" + aa[1] + 
/* 114 */           "|T0401|" + aa[0] + "|" + aa[10] + "|" + DateFactory.nowDate("yyyyMMdd") + "|涓嬭浇涓氬姟\n[SITRBEND]";
/* 115 */         TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/* 116 */         String tip = ttod.jiaoyi(45, baowen);
/* 117 */         if (tip.equals("涓嬭浇澶辫触\n")) throw new AppException(String.valueOf(tip) + "閿欒绯荤粺鍙? + aa[0]); 
/* 118 */         stri = String.valueOf(stri) + tip;
/*     */       } 
/* 120 */     }  return stri;
/*     */   }
/*     */   public Object check(String str) {
/* 123 */     return null;
/*     */   }
/*     */   public String revoke(String str) throws AppException {
/* 126 */     return DateFactory.revoke(str);
/*     */   }
/*     */   public String refuse(String str) throws AppException {
/* 129 */     return DateFactory.refuse(str);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\transfer\temporaryContactLetter\TemporaryContactLetterDownVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
