/*     */ package WEB.com.insigma.siis.local.module.transfer.receipt;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.transfer.bs.ReceiptDowmBS;
/*     */ import com.insigma.siis.local.business.transfer.entity.AE85;
/*     */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_AE85;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.business.transfer.util.JieBaoWen;
/*     */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*     */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*     */ import com.insigma.siis.local.module.transfer.receipt.ReceiptDowmForm;
/*     */ import com.insigma.siis.local.module.transfer.receipt.ReceiptDownDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ 
/*     */ public class ReceiptDownVS extends VSSupport {
/*     */   public List<ReceiptDownDTO> seleAe85(String str1) throws Exception {
/*  24 */     String[] str2 = str1.split(";;");
/*  25 */     String str3 = str2[0];
/*  26 */     String baowen = "selectFile;,110;#" + str3 + "2;#";
/*  27 */     if (str2.length > 1)
/*  28 */     { String str = str2[1];
/*  29 */       if (str != null && !str.equals(""))
/*     */       {
/*  31 */         str = str.substring(0, str.length() - 1); } 
/*  32 */       if (str == null || str.equals(""))
/*  33 */       { baowen = String.valueOf(baowen) + " "; }
/*  34 */       else { baowen = String.valueOf(baowen) + str; }  }
/*  35 */     else { baowen = String.valueOf(baowen) + " "; }
/*  36 */      return jiaoyi(baowen);
/*     */   }
/*     */   public List<ReceiptDownDTO> jiaoyi(String baowen) throws Exception {
/*  39 */     TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/*  40 */     String str = ttod.jiaoyi(180, baowen);
/*  41 */     JieBaoWen<ReceiptDownDTO, Object> jbw = new JieBaoWen();
/*  42 */     List<ReceiptDownDTO> li = jbw.JieOne(str, ReceiptDownDTO.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  66 */     return li;
/*     */   }
/*     */   public String save2(ReceiptDowmForm form) throws AppException {
/*  69 */     Long aaz002 = BusinessLogBS.initializeBusLog("A14924", "1");
/*  70 */     form.setAaz002(aaz002);
/*  71 */     AuditManager.addAudit(aaz002);
/*  72 */     return (new ReceiptDowmBS()).save2(form);
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  76 */     (new ReceiptDowmBS()).audit(aaz002);
/*  77 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */   public String downAe85(String str1) throws AppException {
/*  80 */     String[] str2 = str1.split(";;");
/*  81 */     String lxhlx = str2[0];
/*  82 */     if (str2.length < 2) throw new AppException("鏈€変笅杞戒汉鍛?); 
/*  83 */     String str = str2[1];
/*  84 */     String[] ae = str.split("\n");
/*  85 */     String stri = "";
/*  86 */     for (int i = 0; i < ae.length; i++) {
/*     */       
/*  88 */       SBPZ_AE85 ae85 = new SBPZ_AE85();
/*  89 */       if (ae[i] != null && !ae[i].equals("") && !ae[i].equals("null") && !ae[i].equals("undefined\n")) {
/*  90 */         String[] aa = ae[i].split("\\|");
/*  91 */         if (!aa[0].equals("undefined"))
/*  92 */         { ae85.setAaz341(aa[0]);
/*  93 */           ae85.setAab301(aa[1]);
/*  94 */           ae85.setAab299(aa[2]);
/*  95 */           ae85.setAae270(aa[3]);
/*  96 */           ae85.setAae140(aa[4]);
/*  97 */           ae85.setAac001(aa[5]);
/*  98 */           ae85.setAac003(aa[6]);
/*  99 */           ae85.setAac002(aa[7]);
/* 100 */           ae85.setAae011(aa[8]);
/* 101 */           ae85.setAae036(Long.valueOf(Long.parseLong(aa[9])));
/* 102 */           ae85.setAae013(aa[10]);
/*     */           
/* 104 */           String baowen = "downFile;,falgDown;!" + aa[4] + 
/* 105 */             ";#" + DateFactory.getXuLieName("C03011") + ";#[HEAD]\n";
/* 106 */           HeadEntity he = new HeadEntity();
/* 107 */           he.setJilushu(1);
/* 108 */           he.setJiluzongshu(1);
/* 109 */           he.setGongneng("C03011");
/* 110 */           PingBaoWenTi<HeadEntity> head = new PingBaoWenTi();
/* 111 */           baowen = String.valueOf(baowen) + head.ping(he, "|") + "\n[AE90]\n" + DateFactory.getAaz341() + "|" + "330499" + "|" + aa[2] + 
/* 112 */             "|" + lxhlx + "|" + aa[0] + "|" + aa[8] + "|" + DateFactory.nowDate("yyyyMMdd") + "|涓嬭浇涓氬姟\n[SITRBEND]";
/* 113 */           TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/* 114 */           String tip = ttod.jiaoyi(45, baowen);
/* 115 */           if (tip.equals("涓嬭浇澶辫触\n")) throw new AppException(String.valueOf(tip) + "閿欒绯荤粺鍙? + aa[0]); 
/* 116 */           AE85 ae85f = new AE85();
/* 117 */           CopyIgnoreProperty.copy(ae85, ae85f);
/* 118 */           ae85f.setLxhlx2(lxhlx);
/* 119 */           HBSession sess = HBUtil.getHBSession();
/* 120 */           sess.save(ae85);
/* 121 */           sess.save(ae85f);
/* 122 */           stri = String.valueOf(stri) + tip; } 
/*     */       } 
/* 124 */     }  return stri;
/*     */   }
/*     */   public String revoke(String str) throws AppException {
/* 127 */     return DateFactory.revoke(str);
/*     */   }
/*     */   public String refuse(String str) throws AppException {
/* 130 */     return DateFactory.refuse(str);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\transfer\receipt\ReceiptDownVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
