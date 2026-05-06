/*     */ package WEB.com.insigma.siis.local.business.transfer.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC01B;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC92;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC92;
/*     */ import com.insigma.siis.local.business.transfer.util.CreatOne;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*     */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*     */ import com.insigma.siis.local.module.transfer.provisionalNotice.ProvisionalNoticeDowmForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ProvisionalNoticeDowmBS
/*     */ {
/*     */   public String save2(ProvisionalNoticeDowmForm form) throws AppException {
/*  25 */     HBSession sess = HBUtil.getHBSession();
/*  26 */     String lxhlx = form.getLxhlx();
/*  27 */     if (form.getStr2().equals("") || form.getStr2() == null) throw new AppException("鏈€変笅杞戒汉鍛?); 
/*  28 */     CreatOne<IC92> co = new CreatOne();
/*  29 */     List<IC92> li = null;
/*     */     try {
/*  31 */       li = co.JSONCreate1(form.getStr2(), IC92.class, "f");
/*  32 */     } catch (Exception e) {
/*     */       
/*  34 */       throw new AppException("淇℃伅杞寲閿欒");
/*     */     } 
/*  36 */     for (int i = 0; i < li.size(); i++) {
/*  37 */       List<IC92> li_ic92 = sess.createQuery("from IC92 where aaz341=" + ((IC92)li.get(i)).getAaz341()).list();
/*  38 */       if (li_ic92.size() > 0) throw new AppException(String.valueOf(((IC92)li.get(i)).getAaz341()) + "璇ョ郴缁熻窡韪彿宸茬粡涓嬭浇"); 
/*  39 */       Long aaz308 = BusinessLogBS.initializeBusEvent(form.getAaz002(), "BPT_IC");
/*  40 */       ((IC92)li.get(i)).setLxhlx2(lxhlx);
/*  41 */       ((IC92)li.get(i)).setAaz002(form.getAaz002());
/*  42 */       ((IC92)li.get(i)).setAaz308(aaz308);
/*  43 */       IC01B ic01 = new IC01B();
/*  44 */       CopyIgnoreProperty.copy(li.get(i), ic01);
/*  45 */       ic01.setAaz340("IC92");
/*  46 */       sess.save(ic01);
/*  47 */       sess.save(li.get(i));
/*     */     } 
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
/*     */   public void audit(Long aaz002) throws AppException {
/*  80 */     HBSession sess = HBUtil.getHBSession();
/*  81 */     List<IC92> li_ic92 = sess.createQuery("from IC92 where aaz002=" + aaz002).list();
/*  82 */     jiaoyi(li_ic92);
/*     */   }
/*     */   public String jiaoyi(List<IC92> li_ic92) throws AppException {
/*  85 */     for (int i = 0; i < li_ic92.size(); i++) {
/*  86 */       SBPZ_IC92 ic92 = new SBPZ_IC92();
/*  87 */       CopyIgnoreProperty.copy(li_ic92.get(i), ic92);
/*  88 */       String baowen = "downFile;,falgDown;!110;#" + 
/*  89 */         DateFactory.getXuLieName("C03011") + ";#[HEAD]\n";
/*  90 */       HeadEntity he = new HeadEntity();
/*  91 */       he.setJilushu(1);
/*  92 */       he.setJiluzongshu(1);
/*  93 */       he.setGongneng("C03011");
/*  94 */       PingBaoWenTi<HeadEntity> head = new PingBaoWenTi();
/*  95 */       baowen = String.valueOf(baowen) + head.ping(he, "|") + "\n[AE90]\n" + DateFactory.getAaz341() + "|" + "330499" + "|" + ic92.getAab299() + 
/*  96 */         "|T0201|" + ic92.getAaz341() + "|" + ic92.getAae011() + "|" + DateFactory.nowDate("yyyyMMdd") + "|涓嬭浇涓氬姟\n[SITRBEND]";
/*  97 */       TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/*  98 */       String tip = ttod.jiaoyi(45, baowen);
/*  99 */       if (!tip.equals("宸蹭笅杞絓n")) throw new AppException(String.valueOf(tip) + "閿欒绯荤粺鍙? + ic92.getAaz341()); 
/* 100 */       HBSession sess = HBUtil.getHBSession();
/* 101 */       sess.save(ic92);
/*     */     } 
/* 103 */     return null;
/*     */   }
/*     */   public String downIc92(String str) throws AppException {
/* 106 */     String[] ic = str.split("\n");
/* 107 */     String stri = "";
/* 108 */     for (int i = 0; i < ic.length; i++) {
/* 109 */       String[] aa = ic[i].split("\\|");
/* 110 */       IC92 ic92 = new IC92();
/* 111 */       ic92.setAaz341(aa[0]);
/* 112 */       ic92.setAab301(aa[1]);
/* 113 */       ic92.setAab299(aa[2]);
/* 114 */       ic92.setAae270(aa[3]);
/* 115 */       ic92.setAac003(aa[4]);
/* 116 */       ic92.setAac004(aa[5]);
/* 117 */       ic92.setAac002(aa[6]);
/* 118 */       ic92.setAac010(aa[7]);
/* 119 */       ic92.setAab004(aa[8]);
/* 120 */       ic92.setAac001(aa[9]);
/* 121 */       ic92.setAab300(aa[10]);
/* 122 */       ic92.setAae004(aa[11]);
/* 123 */       ic92.setAae005(aa[12]);
/* 124 */       ic92.setAae011(aa[13]);
/* 125 */       ic92.setAae036(Long.valueOf(Long.parseLong(aa[14])));
/* 126 */       ic92.setAae013(aa[15]);
/* 127 */       ic92.setLxhlx2("T0201");
/* 128 */       String baowen = "downFile;,falgDown;!110;#" + 
/* 129 */         DateFactory.getXuLieName("C03011") + ";#[HEAD]\n";
/* 130 */       HeadEntity he = new HeadEntity();
/* 131 */       he.setJilushu(1);
/* 132 */       he.setJiluzongshu(1);
/* 133 */       he.setGongneng("C03011");
/* 134 */       PingBaoWenTi<HeadEntity> head = new PingBaoWenTi();
/* 135 */       baowen = String.valueOf(baowen) + head.ping(he, "|") + "\n[AE90]\n" + DateFactory.getAaz341() + "|" + "330499" + "|" + aa[2] + 
/* 136 */         "|T0201|" + aa[0] + "|" + aa[13] + "|" + DateFactory.nowDate("yyyyMMdd") + "|涓嬭浇涓氬姟\n[SITRBEND]";
/* 137 */       TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/* 138 */       String tip = ttod.jiaoyi(45, baowen);
/* 139 */       if (tip.equals("涓嬭浇澶辫触\n")) throw new AppException(String.valueOf(tip) + "閿欒绯荤粺鍙? + aa[0]); 
/* 140 */       SBPZ_IC92 ic92f = new SBPZ_IC92();
/* 141 */       CopyIgnoreProperty.copy(ic92, ic92f);
/* 142 */       HBSession sess = HBUtil.getHBSession();
/* 143 */       sess.save(ic92);
/* 144 */       sess.save(ic92f);
/* 145 */       stri = String.valueOf(stri) + tip;
/*     */     } 
/* 147 */     return stri;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfer\bs\ProvisionalNoticeDowmBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
