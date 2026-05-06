/*     */ package WEB.com.insigma.siis.local.module.transfer.provisionalNotice;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.transfer.bs.ProvisionalNoticeDowmBS;
/*     */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC92;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC92;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.business.transfer.util.JieBaoWen;
/*     */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*     */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*     */ import com.insigma.siis.local.module.transfer.provisionalNotice.ProvisionalNoticeDTO;
/*     */ import com.insigma.siis.local.module.transfer.provisionalNotice.ProvisionalNoticeDowmForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ProvisionalNoticeDwonVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<ProvisionalNoticeDTO> seleIC92(String str) throws Exception {
/*  27 */     String baowen = "selectFile;,110;#T02012;#";
/*  28 */     if (str != null && !str.equals(""))
/*     */     {
/*  30 */       str = str.substring(0, str.length() - 1); } 
/*  31 */     if (str == null || str.equals(""))
/*  32 */     { baowen = String.valueOf(baowen) + " "; }
/*  33 */     else { baowen = String.valueOf(baowen) + str; }
/*  34 */      return jiaoyi(baowen);
/*     */   }
/*     */   public List<ProvisionalNoticeDTO> jiaoyi(String baowen) throws Exception {
/*  37 */     TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/*  38 */     String str = ttod.jiaoyi(180, baowen);
/*  39 */     JieBaoWen<ProvisionalNoticeDTO, Object> jbw = new JieBaoWen();
/*  40 */     List<ProvisionalNoticeDTO> li = jbw.JieOne(str, ProvisionalNoticeDTO.class);
/*  41 */     return li;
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
/*     */   public String save2(ProvisionalNoticeDowmForm form) throws AppException {
/*  73 */     Long aaz002 = BusinessLogBS.initializeBusLog("A14923", "1");
/*  74 */     form.setAaz002(aaz002);
/*  75 */     AuditManager.addAudit(aaz002);
/*  76 */     return (new ProvisionalNoticeDowmBS()).save2(form);
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  80 */     (new ProvisionalNoticeDowmBS()).audit(aaz002);
/*  81 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */   public String downIc92(String str) throws AppException {
/*  84 */     String[] ic = str.split("\n");
/*  85 */     String stri = "";
/*  86 */     for (int i = 0; i < ic.length; i++) {
/*  87 */       String[] aa = ic[i].split("\\|");
/*  88 */       IC92 ic92 = new IC92();
/*  89 */       ic92.setAaz341(aa[0]);
/*  90 */       ic92.setAab301(aa[1]);
/*  91 */       ic92.setAab299(aa[2]);
/*  92 */       ic92.setAae270(aa[3]);
/*  93 */       ic92.setAac003(aa[4]);
/*  94 */       ic92.setAac004(aa[5]);
/*  95 */       ic92.setAac002(aa[6]);
/*  96 */       ic92.setAac010(aa[7]);
/*  97 */       ic92.setAab004(aa[8]);
/*  98 */       ic92.setAac001(aa[9]);
/*  99 */       ic92.setAab300(aa[10]);
/* 100 */       ic92.setAae004(aa[11]);
/* 101 */       ic92.setAae005(aa[12]);
/* 102 */       ic92.setAae011(aa[13]);
/* 103 */       ic92.setAae036(Long.valueOf(Long.parseLong(aa[14])));
/* 104 */       ic92.setAae013(aa[15]);
/* 105 */       ic92.setLxhlx2("T0201");
/* 106 */       String baowen = "downFile;,falgDown;!110;#" + 
/* 107 */         DateFactory.getXuLieName("C03011") + ";#[HEAD]\n";
/* 108 */       HeadEntity he = new HeadEntity();
/* 109 */       he.setJilushu(1);
/* 110 */       he.setJiluzongshu(1);
/* 111 */       he.setGongneng("C03011");
/* 112 */       PingBaoWenTi<HeadEntity> head = new PingBaoWenTi();
/* 113 */       baowen = String.valueOf(baowen) + head.ping(he, "|") + "\n[AE90]\n" + DateFactory.getAaz341() + "|" + "330499" + "|" + aa[2] + 
/* 114 */         "|T0201|" + aa[0] + "|" + aa[13] + "|" + DateFactory.nowDate("yyyyMMdd") + "|涓嬭浇涓氬姟\n[SITRBEND]";
/* 115 */       TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/* 116 */       String tip = ttod.jiaoyi(45, baowen);
/* 117 */       if (tip.equals("涓嬭浇澶辫触\n")) throw new AppException(String.valueOf(tip) + "閿欒绯荤粺鍙? + aa[0]); 
/* 118 */       SBPZ_IC92 ic92f = new SBPZ_IC92();
/* 119 */       CopyIgnoreProperty.copy(ic92, ic92f);
/* 120 */       HBSession sess = HBUtil.getHBSession();
/* 121 */       sess.save(ic92);
/* 122 */       sess.save(ic92f);
/* 123 */       stri = String.valueOf(stri) + tip;
/*     */     } 
/* 125 */     return stri;
/*     */   }
/*     */   public String revoke(String str) throws AppException {
/* 128 */     return DateFactory.revoke(str);
/*     */   }
/*     */   public String refuse(String str) throws AppException {
/* 131 */     return DateFactory.refuse(str);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\transfer\provisionalNotice\ProvisionalNoticeDwonVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
