/*     */ package WEB.com.insigma.siis.local.business.transfer.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC01B;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC94;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC94;
/*     */ import com.insigma.siis.local.business.transfer.util.CreatOne;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*     */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*     */ import com.insigma.siis.local.module.transfer.temporaryReceipt.TemporaryReceiptDownForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TemporaryReceiptDownBS
/*     */ {
/*     */   public String save2(TemporaryReceiptDownForm form) throws AppException {
/*  24 */     HBSession sess = HBUtil.getHBSession();
/*  25 */     String lxhlx = form.getLxhlx();
/*  26 */     if (form.getStr2().equals("") || form.getStr2() == null) throw new AppException("鏈€変笅杞戒汉鍛?); 
/*  27 */     CreatOne<IC94> co = new CreatOne();
/*  28 */     List<IC94> li = null;
/*     */     try {
/*  30 */       li = co.JSONCreate1(form.getStr2(), IC94.class, "f");
/*  31 */     } catch (Exception e) {
/*     */       
/*  33 */       throw new AppException("淇℃伅杞寲閿欒");
/*     */     } 
/*  35 */     for (int i = 0; i < li.size(); i++) {
/*  36 */       List<IC94> li_ic94 = sess.createQuery("from IC94 where aaz341=" + ((IC94)li.get(i)).getAaz341()).list();
/*  37 */       if (li_ic94.size() > 0) throw new AppException(String.valueOf(((IC94)li.get(i)).getAaz341()) + "璇ョ郴缁熻窡韪彿宸茬粡涓嬭浇"); 
/*  38 */       Long aaz308 = BusinessLogBS.initializeBusEvent(form.getAaz002(), "BPT_IC");
/*  39 */       ((IC94)li.get(i)).setLxhlx2(lxhlx);
/*  40 */       ((IC94)li.get(i)).setAaz002(form.getAaz002());
/*  41 */       ((IC94)li.get(i)).setAaz308(aaz308);
/*  42 */       IC01B ic01 = new IC01B();
/*  43 */       CopyIgnoreProperty.copy(li.get(i), ic01);
/*  44 */       ic01.setAaz340("IC94");
/*  45 */       sess.save(ic01);
/*  46 */       sess.save(li.get(i));
/*     */     } 
/*  48 */     return null;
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
/*     */   public void audit(Long aaz002) throws AppException {
/*  82 */     HBSession sess = HBUtil.getHBSession();
/*  83 */     List<IC94> li_ic94 = sess.createQuery("from IC94 where aaz002=" + aaz002).list();
/*  84 */     jiaoyi(li_ic94);
/*     */   }
/*     */   public String jiaoyi(List<IC94> li_ic94) throws AppException {
/*  87 */     HBSession sess = HBUtil.getHBSession();
/*  88 */     for (int i = 0; i < li_ic94.size(); i++) {
/*  89 */       SBPZ_IC94 ic94 = new SBPZ_IC94();
/*  90 */       CopyIgnoreProperty.copy(li_ic94.get(i), ic94);
/*  91 */       String baowen = "downFile;,falgDown;!110;#" + 
/*  92 */         DateFactory.getXuLieName("C03011") + ";#[HEAD]\n";
/*  93 */       HeadEntity he = new HeadEntity();
/*  94 */       he.setJilushu(1);
/*  95 */       he.setJiluzongshu(1);
/*  96 */       he.setGongneng("C03011");
/*  97 */       PingBaoWenTi<HeadEntity> head = new PingBaoWenTi();
/*  98 */       baowen = String.valueOf(baowen) + head.ping(he, "|") + "\n[AE90]\n" + DateFactory.getAaz341() + "|" + "330499" + "|" + ic94.getAab301() + 
/*  99 */         "|T0402|" + ic94.getAaz341() + "|" + ic94.getAae011() + "|" + DateFactory.nowDate("yyyyMMdd") + "|涓嬭浇涓氬姟\n[SITRBEND]";
/* 100 */       TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/* 101 */       String tip = ttod.jiaoyi(45, baowen);
/* 102 */       if (!tip.equals("宸蹭笅杞絓n")) throw new AppException(String.valueOf(tip) + "閿欒绯荤粺鍙? + ic94.getAaz341()); 
/* 103 */       sess.save(ic94);
/*     */     } 
/* 105 */     return null;
/*     */   }
/*     */   public String downIC94(String str) throws AppException {
/* 108 */     HBSession sess = HBUtil.getHBSession();
/* 109 */     String[] ae = str.split("\n");
/* 110 */     String stri = "";
/* 111 */     SBPZ_IC94 sbpzic94 = new SBPZ_IC94();
/* 112 */     for (int i = 0; i < ae.length; i++) {
/* 113 */       String[] aa = ae[i].split("\\|");
/* 114 */       if (!aa[0].equals("") && aa[0] != null) {
/* 115 */         IC94 ic94 = new IC94();
/* 116 */         ic94.setAaz341(aa[0]);
/* 117 */         ic94.setAab301(aa[1]);
/* 118 */         ic94.setAab299(aa[2]);
/* 119 */         ic94.setAae270(aa[3]);
/* 120 */         ic94.setAac003(aa[4]);
/* 121 */         ic94.setAac004(aa[5]);
/* 122 */         ic94.setAac002(aa[6]);
/* 123 */         ic94.setAac001(aa[7]);
/* 124 */         ic94.setAae009(aa[8]);
/* 125 */         ic94.setAac080(aa[9]);
/* 126 */         ic94.setAac155(aa[10]);
/* 127 */         ic94.setAac078(aa[11]);
/* 128 */         ic94.setAae005(aa[12]);
/* 129 */         ic94.setAae011(aa[13]);
/* 130 */         ic94.setAae036(Long.valueOf(Long.parseLong(aa[14])));
/* 131 */         ic94.setAae013(aa[15]);
/* 132 */         ic94.setLxhlx2("T0402");
/* 133 */         CopyIgnoreProperty.copy(ic94, sbpzic94);
/* 134 */         sess.save(ic94);
/* 135 */         sess.save(sbpzic94);
/* 136 */         String baowen = "downFile;,falgDown;!110;#" + 
/* 137 */           DateFactory.getXuLieName("C03011") + ";#[HEAD]\n";
/* 138 */         HeadEntity he = new HeadEntity();
/* 139 */         he.setJilushu(1);
/* 140 */         he.setJiluzongshu(1);
/* 141 */         he.setGongneng("C03011");
/* 142 */         PingBaoWenTi<HeadEntity> head = new PingBaoWenTi();
/* 143 */         baowen = String.valueOf(baowen) + head.ping(he, "|") + "\n[AE90]\n" + DateFactory.getAaz341() + "|" + "330499" + "|" + aa[1] + 
/* 144 */           "|T0402|" + aa[0] + "|" + aa[13] + "|" + DateFactory.nowDate("yyyyMMdd") + "|涓嬭浇涓氬姟\n[SITRBEND]";
/* 145 */         TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/* 146 */         String tip = ttod.jiaoyi(45, baowen);
/* 147 */         if (tip.equals("涓嬭浇澶辫触\n")) throw new AppException(String.valueOf(tip) + "閿欒绯荤粺鍙? + aa[0]); 
/* 148 */         SBPZ_IC94 ic94f = new SBPZ_IC94();
/* 149 */         CopyIgnoreProperty.copy(ic94, ic94f);
/* 150 */         sess.save(ic94);
/* 151 */         sess.save(ic94f);
/* 152 */         stri = String.valueOf(stri) + tip;
/*     */       } 
/* 154 */     }  return stri;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfer\bs\TemporaryReceiptDownBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
