/*     */ package WEB.com.insigma.siis.local.module.transfer.temporaryReceipt;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.transfer.bs.TemporaryReceiptDownBS;
/*     */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC94;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC94;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.business.transfer.util.JieBaoWen;
/*     */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*     */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*     */ import com.insigma.siis.local.module.transfer.temporaryReceipt.TemporaryReceiptDownDTO;
/*     */ import com.insigma.siis.local.module.transfer.temporaryReceipt.TemporaryReceiptDownForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ 
/*     */ public class TemporaryReceiptDownVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<TemporaryReceiptDownDTO> seleIC94(String str) throws Exception {
/*  26 */     String baowen = "selectFile;,110;#T04022;#";
/*  27 */     if (str != null && !str.equals(""))
/*     */     {
/*  29 */       str = str.substring(0, str.length() - 1); } 
/*  30 */     if (str == null || str.equals(""))
/*  31 */     { baowen = String.valueOf(baowen) + " "; }
/*  32 */     else { baowen = String.valueOf(baowen) + str; }
/*  33 */      return jiaoyi(baowen);
/*     */   }
/*     */   public List<TemporaryReceiptDownDTO> jiaoyi(String baowen) throws Exception {
/*  36 */     TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/*  37 */     String str = ttod.jiaoyi(180, baowen);
/*  38 */     JieBaoWen<TemporaryReceiptDownDTO, Object> jbw = new JieBaoWen();
/*  39 */     return jbw.JieOne(str, TemporaryReceiptDownDTO.class);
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
/*     */   public String save2(TemporaryReceiptDownForm form) throws AppException {
/*  72 */     Long aaz002 = BusinessLogBS.initializeBusLog("A14927", "1");
/*  73 */     form.setAaz002(aaz002);
/*  74 */     AuditManager.addAudit(aaz002);
/*  75 */     return (new TemporaryReceiptDownBS()).save2(form);
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  79 */     (new TemporaryReceiptDownBS()).audit(aaz002);
/*  80 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */   public String downIC94(String str) throws AppException {
/*  83 */     HBSession sess = HBUtil.getHBSession();
/*  84 */     String[] ae = str.split("\n");
/*  85 */     String stri = "";
/*  86 */     SBPZ_IC94 sbpzic94 = new SBPZ_IC94();
/*  87 */     for (int i = 0; i < ae.length; i++) {
/*  88 */       String[] aa = ae[i].split("\\|");
/*  89 */       if (!aa[0].equals("") && aa[0] != null) {
/*  90 */         IC94 ic94 = new IC94();
/*  91 */         ic94.setAaz341(aa[0]);
/*  92 */         ic94.setAab301(aa[1]);
/*  93 */         ic94.setAab299(aa[2]);
/*  94 */         ic94.setAae270(aa[3]);
/*  95 */         ic94.setAac003(aa[4]);
/*  96 */         ic94.setAac004(aa[5]);
/*  97 */         ic94.setAac002(aa[6]);
/*  98 */         ic94.setAac001(aa[7]);
/*  99 */         ic94.setAae009(aa[8]);
/* 100 */         ic94.setAac080(aa[9]);
/* 101 */         ic94.setAac155(aa[10]);
/* 102 */         ic94.setAac078(aa[11]);
/* 103 */         ic94.setAae005(aa[12]);
/* 104 */         ic94.setAae011(aa[13]);
/* 105 */         ic94.setAae036(Long.valueOf(Long.parseLong(aa[14])));
/* 106 */         ic94.setAae013(aa[15]);
/* 107 */         ic94.setLxhlx2("T0402");
/* 108 */         CopyIgnoreProperty.copy(ic94, sbpzic94);
/* 109 */         sess.save(ic94);
/* 110 */         sess.save(sbpzic94);
/* 111 */         String baowen = "downFile;,falgDown;!110;#" + 
/* 112 */           DateFactory.getXuLieName("C03011") + ";#[HEAD]\n";
/* 113 */         HeadEntity he = new HeadEntity();
/* 114 */         he.setJilushu(1);
/* 115 */         he.setJiluzongshu(1);
/* 116 */         he.setGongneng("C03011");
/* 117 */         PingBaoWenTi<HeadEntity> head = new PingBaoWenTi();
/* 118 */         baowen = String.valueOf(baowen) + head.ping(he, "|") + "\n[AE90]\n" + DateFactory.getAaz341() + "|" + "330499" + "|" + aa[1] + 
/* 119 */           "|T0402|" + aa[0] + "|" + aa[13] + "|" + DateFactory.nowDate("yyyyMMdd") + "|涓嬭浇涓氬姟\n[SITRBEND]";
/* 120 */         TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/* 121 */         String tip = ttod.jiaoyi(45, baowen);
/* 122 */         if (tip.equals("涓嬭浇澶辫触\n")) throw new AppException(String.valueOf(tip) + "閿欒绯荤粺鍙? + aa[0]); 
/* 123 */         SBPZ_IC94 ic94f = new SBPZ_IC94();
/* 124 */         CopyIgnoreProperty.copy(ic94, ic94f);
/* 125 */         sess.save(ic94);
/* 126 */         sess.save(ic94f);
/* 127 */         stri = String.valueOf(stri) + tip;
/*     */       } 
/* 129 */     }  return stri;
/*     */   }
/*     */   public String revoke(String str) throws AppException {
/* 132 */     return DateFactory.revoke(str);
/*     */   }
/*     */   public String refuse(String str) throws AppException {
/* 135 */     return DateFactory.refuse(str);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\transfer\temporaryReceipt\TemporaryReceiptDownVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
