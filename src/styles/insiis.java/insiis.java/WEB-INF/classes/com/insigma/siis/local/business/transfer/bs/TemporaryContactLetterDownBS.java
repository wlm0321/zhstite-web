/*     */ package WEB.com.insigma.siis.local.business.transfer.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC01B;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC93;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC93;
/*     */ import com.insigma.siis.local.business.transfer.util.CreatOne;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*     */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*     */ import com.insigma.siis.local.module.transfer.temporaryContactLetter.TemporaryContactLetterDownForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class TemporaryContactLetterDownBS
/*     */ {
/*     */   public String save2(TemporaryContactLetterDownForm form) throws AppException {
/*  23 */     HBSession sess = HBUtil.getHBSession();
/*  24 */     String lxhlx = form.getLxhlx();
/*  25 */     if (form.getStr2().equals("") || form.getStr2() == null) throw new AppException("鏈€変笅杞戒汉鍛?); 
/*  26 */     CreatOne<IC93> co = new CreatOne();
/*  27 */     List<IC93> li = null;
/*     */     try {
/*  29 */       li = co.JSONCreate1(form.getStr2(), IC93.class, "f");
/*  30 */     } catch (Exception e) {
/*     */       
/*  32 */       throw new AppException("淇℃伅杞寲閿欒");
/*     */     } 
/*  34 */     for (int i = 0; i < li.size(); i++) {
/*  35 */       List<IC93> li_ic93 = sess.createQuery("from IC93 where aaz341=" + ((IC93)li.get(0)).getAaz341()).list();
/*  36 */       if (li_ic93.size() > 0) throw new AppException(String.valueOf(((IC93)li.get(0)).getAaz341()) + "璇ョ郴缁熻窡韪彿宸茬粡涓嬭浇"); 
/*  37 */       Long aaz308 = BusinessLogBS.initializeBusEvent(form.getAaz002(), "BPT_IC");
/*  38 */       ((IC93)li.get(i)).setLxhlx2(lxhlx);
/*  39 */       ((IC93)li.get(i)).setAaz002(form.getAaz002());
/*  40 */       ((IC93)li.get(i)).setAaz308(aaz308);
/*  41 */       IC01B ic01 = new IC01B();
/*  42 */       CopyIgnoreProperty.copy(li.get(i), ic01);
/*  43 */       ic01.setAaz340("IC93");
/*  44 */       sess.save(ic01);
/*  45 */       sess.save(li.get(i));
/*     */     } 
/*  47 */     return null;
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
/*     */   public void audit(Long aaz002) throws AppException {
/*  78 */     HBSession sess = HBUtil.getHBSession();
/*  79 */     List<IC93> li_ic93 = sess.createQuery("from IC93 where aaz002=" + aaz002).list();
/*  80 */     jiaoyi(li_ic93);
/*     */   }
/*     */   public String jiaoyi(List<IC93> li_ic93) throws AppException {
/*  83 */     HBSession sess = HBUtil.getHBSession();
/*  84 */     SBPZ_IC93 ic93 = new SBPZ_IC93();
/*  85 */     for (int i = 0; i < li_ic93.size(); i++) {
/*  86 */       CopyIgnoreProperty.copy(li_ic93.get(i), ic93);
/*  87 */       String baowen = "downFile;,falgDown;!110;#" + 
/*  88 */         DateFactory.getXuLieName("C03011") + ";#[HEAD]\n";
/*  89 */       HeadEntity he = new HeadEntity();
/*  90 */       he.setJilushu(1);
/*  91 */       he.setJiluzongshu(1);
/*  92 */       he.setGongneng("C03011");
/*  93 */       PingBaoWenTi<HeadEntity> head = new PingBaoWenTi();
/*  94 */       baowen = String.valueOf(baowen) + head.ping(he, "|") + "\n[AE90]\n" + DateFactory.getAaz341() + "|" + "330499" + "|" + ic93.getAab301() + 
/*  95 */         "|T0401|" + ic93.getAaz341() + "|" + ic93.getAae011() + "|" + DateFactory.nowDate("yyyyMMdd") + "|涓嬭浇涓氬姟\n[SITRBEND]";
/*  96 */       TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/*  97 */       String tip = ttod.jiaoyi(45, baowen);
/*  98 */       if (!tip.equals("宸蹭笅杞絓n")) throw new AppException(String.valueOf(tip) + "閿欒绯荤粺鍙? + ic93.getAaz341()); 
/*  99 */       sess.save(ic93);
/*     */     } 
/* 101 */     return null;
/*     */   }
/*     */   
/*     */   public String downIc93(String str) throws AppException {
/* 105 */     HBSession sess = HBUtil.getHBSession();
/* 106 */     String[] ae = str.split("\n");
/* 107 */     String stri = "";
/* 108 */     SBPZ_IC93 sbpzic93 = new SBPZ_IC93();
/* 109 */     for (int i = 0; i < ae.length; i++) {
/* 110 */       IC93 ic93 = new IC93();
/* 111 */       String[] aa = ae[i].split("\\|");
/* 112 */       if (!aa[0].equals("") && aa[0] != null) {
/* 113 */         ic93.setAaz341(aa[0]);
/* 114 */         ic93.setAab301(aa[1]);
/* 115 */         ic93.setAab299(aa[2]);
/* 116 */         ic93.setAae270(aa[3]);
/* 117 */         ic93.setAac003(aa[4]);
/* 118 */         ic93.setAac004(aa[5]);
/* 119 */         ic93.setAac002(aa[6]);
/* 120 */         ic93.setAac001(aa[7]);
/* 121 */         ic93.setAab300(aa[8]);
/* 122 */         ic93.setAae005(aa[9]);
/* 123 */         ic93.setAae011(aa[10]);
/* 124 */         ic93.setAae036(Long.valueOf(Long.parseLong(aa[11])));
/* 125 */         ic93.setAae013(aa[12]);
/* 126 */         ic93.setLxhlx2("T0401");
/* 127 */         CopyIgnoreProperty.copy(ic93, sbpzic93);
/* 128 */         sess.save(ic93);
/* 129 */         sess.save(sbpzic93);
/* 130 */         sess.flush();
/*     */         
/* 132 */         String baowen = "downFile;,falgDown;!110;#" + 
/* 133 */           DateFactory.getXuLieName("C03011") + ";#[HEAD]\n";
/* 134 */         HeadEntity he = new HeadEntity();
/* 135 */         he.setJilushu(1);
/* 136 */         he.setJiluzongshu(1);
/* 137 */         he.setGongneng("C03011");
/* 138 */         PingBaoWenTi<HeadEntity> head = new PingBaoWenTi();
/* 139 */         baowen = String.valueOf(baowen) + head.ping(he, "|") + "\n[AE90]\n" + DateFactory.getAaz341() + "|" + "330499" + "|" + aa[1] + 
/* 140 */           "|T0401|" + aa[0] + "|" + aa[10] + "|" + DateFactory.nowDate("yyyyMMdd") + "|涓嬭浇涓氬姟\n[SITRBEND]";
/* 141 */         TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/* 142 */         String tip = ttod.jiaoyi(45, baowen);
/* 143 */         if (tip.equals("涓嬭浇澶辫触\n")) throw new AppException(String.valueOf(tip) + "閿欒绯荤粺鍙? + aa[0]); 
/* 144 */         stri = String.valueOf(stri) + tip;
/*     */       } 
/* 146 */     }  return stri;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfer\bs\TemporaryContactLetterDownBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
