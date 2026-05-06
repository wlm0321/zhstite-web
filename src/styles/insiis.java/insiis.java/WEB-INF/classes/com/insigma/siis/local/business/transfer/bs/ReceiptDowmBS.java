/*     */ package WEB.com.insigma.siis.local.business.transfer.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.transfer.entity.AE85;
/*     */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC01B;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_AE85;
/*     */ import com.insigma.siis.local.business.transfer.util.CreatOne;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*     */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*     */ import com.insigma.siis.local.module.transfer.receipt.ReceiptDowmForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ReceiptDowmBS
/*     */ {
/*     */   public String save2(ReceiptDowmForm form) throws AppException {
/*  24 */     HBSession sess = HBUtil.getHBSession();
/*  25 */     String lxhlx = form.getLxhlx();
/*  26 */     if (form.getStr2().equals("") || form.getStr2() == null) throw new AppException("鏈€変笅杞戒汉鍛?); 
/*  27 */     CreatOne<AE85> co = new CreatOne();
/*  28 */     List<AE85> li = null;
/*     */     try {
/*  30 */       li = co.JSONCreate1(form.getStr2(), AE85.class, "f");
/*  31 */     } catch (Exception e) {
/*     */       
/*  33 */       throw new AppException("淇℃伅杞寲閿欒");
/*     */     } 
/*  35 */     for (int i = 0; i < li.size(); i++) {
/*  36 */       List<AE85> li_ae85 = sess.createQuery("from AE85 where aaz341=" + ((AE85)li.get(i)).getAaz341()).list();
/*  37 */       if (li_ae85.size() > 0) throw new AppException(String.valueOf(((AE85)li.get(i)).getAaz341()) + "璇ョ郴缁熻窡韪彿宸茬粡涓嬭浇"); 
/*  38 */       Long aaz308 = BusinessLogBS.initializeBusEvent(form.getAaz002(), "BPT_IC");
/*  39 */       ((AE85)li.get(i)).setLxhlx2(lxhlx);
/*  40 */       ((AE85)li.get(i)).setAaz002(form.getAaz002());
/*  41 */       ((AE85)li.get(i)).setAaz308(aaz308);
/*  42 */       IC01B ic01 = new IC01B();
/*  43 */       CopyIgnoreProperty.copy(li.get(i), ic01);
/*  44 */       ic01.setAaz340("AE85");
/*  45 */       sess.save(ic01);
/*  46 */       sess.save(li.get(i));
/*     */     } 
/*     */     
/*  49 */     return null;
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
/*     */   public void audit(Long aaz002) throws AppException {
/*  81 */     HBSession sess = HBUtil.getHBSession();
/*  82 */     List<AE85> li_ae85 = sess.createQuery("from AE85 where aaz002=" + aaz002).list();
/*  83 */     jiaoyi(li_ae85);
/*     */   }
/*     */   public String jiaoyi(List<AE85> li_ae85) throws AppException {
/*  86 */     HBSession sess = HBUtil.getHBSession();
/*  87 */     for (int i = 0; i < li_ae85.size(); i++) {
/*  88 */       SBPZ_AE85 ae85 = new SBPZ_AE85();
/*  89 */       String baowen = "downFile;,falgDown;!" + DateFactory.getAae140My(((AE85)li_ae85.get(i)).getAae140()) + 
/*  90 */         ";#" + DateFactory.getXuLieName("C03011") + ";#[HEAD]\n";
/*  91 */       HeadEntity he = new HeadEntity();
/*  92 */       he.setJilushu(1);
/*  93 */       he.setJiluzongshu(1);
/*  94 */       he.setGongneng("C03011");
/*  95 */       PingBaoWenTi<HeadEntity> head = new PingBaoWenTi();
/*  96 */       baowen = String.valueOf(baowen) + head.ping(he, "|") + "\n[AE90]\n" + DateFactory.getAaz341() + "|" + "330499" + "|" + ((AE85)li_ae85.get(i)).getAab299() + 
/*  97 */         "|" + ((AE85)li_ae85.get(i)).getLxhlx2() + "|" + ((AE85)li_ae85.get(i)).getAaz341() + "|" + ((AE85)li_ae85.get(i)).getAae011() + "|" + DateFactory.nowDate("yyyyMMdd") + "|涓嬭浇涓氬姟\n[SITRBEND]";
/*  98 */       TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/*     */ 
/*     */       
/* 101 */       CopyIgnoreProperty.copy(li_ae85.get(i), ae85);
/* 102 */       sess.save(ae85);
/*     */     } 
/* 104 */     return null;
/*     */   }
/*     */   public String downAe85(String str1) throws AppException {
/* 107 */     String[] str2 = str1.split(";;");
/* 108 */     String lxhlx = str2[0];
/* 109 */     if (str2.length < 2) throw new AppException("鏈€変笅杞戒汉鍛?); 
/* 110 */     String str = str2[1];
/* 111 */     String[] ae = str.split("\n");
/* 112 */     String stri = "";
/* 113 */     for (int i = 0; i < ae.length; i++) {
/*     */       
/* 115 */       SBPZ_AE85 ae85 = new SBPZ_AE85();
/* 116 */       if (ae[i] != null && !ae[i].equals("") && !ae[i].equals("null") && !ae[i].equals("undefined\n")) {
/* 117 */         String[] aa = ae[i].split("\\|");
/* 118 */         if (!aa[0].equals("undefined"))
/* 119 */         { ae85.setAaz341(aa[0]);
/* 120 */           ae85.setAab301(aa[1]);
/* 121 */           ae85.setAab299(aa[2]);
/* 122 */           ae85.setAae270(aa[3]);
/* 123 */           ae85.setAae140(aa[4]);
/* 124 */           ae85.setAac001(aa[5]);
/* 125 */           ae85.setAac003(aa[6]);
/* 126 */           ae85.setAac002(aa[7]);
/* 127 */           ae85.setAae011(aa[8]);
/* 128 */           ae85.setAae036(Long.valueOf(Long.parseLong(aa[9])));
/* 129 */           ae85.setAae013(aa[10]);
/*     */           
/* 131 */           String baowen = "downFile;,falgDown;!" + aa[4] + 
/* 132 */             ";#" + DateFactory.getXuLieName("C03011") + ";#[HEAD]\n";
/* 133 */           HeadEntity he = new HeadEntity();
/* 134 */           he.setJilushu(1);
/* 135 */           he.setJiluzongshu(1);
/* 136 */           he.setGongneng("C03011");
/* 137 */           PingBaoWenTi<HeadEntity> head = new PingBaoWenTi();
/* 138 */           baowen = String.valueOf(baowen) + head.ping(he, "|") + "\n[AE90]\n" + DateFactory.getAaz341() + "|" + "330499" + "|" + aa[2] + 
/* 139 */             "|" + lxhlx + "|" + aa[0] + "|" + aa[8] + "|" + DateFactory.nowDate("yyyyMMdd") + "|涓嬭浇涓氬姟\n[SITRBEND]";
/* 140 */           TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/* 141 */           String tip = ttod.jiaoyi(45, baowen);
/* 142 */           if (tip.equals("涓嬭浇澶辫触\n")) throw new AppException(String.valueOf(tip) + "閿欒绯荤粺鍙? + aa[0]); 
/* 143 */           AE85 ae85f = new AE85();
/* 144 */           CopyIgnoreProperty.copy(ae85, ae85f);
/* 145 */           ae85f.setLxhlx2(lxhlx);
/* 146 */           HBSession sess = HBUtil.getHBSession();
/* 147 */           sess.save(ae85);
/* 148 */           sess.save(ae85f);
/* 149 */           stri = String.valueOf(stri) + tip; } 
/*     */       } 
/* 151 */     }  return stri;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfer\bs\ReceiptDowmBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
