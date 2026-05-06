/*     */ package WEB.com.insigma.siis.local.business.transfer.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC01B;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC89;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC89;
/*     */ import com.insigma.siis.local.business.transfer.util.CreatOne;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*     */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*     */ import com.insigma.siis.local.module.transfer.contactletter.ContactletterDownForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ContactLetterDownBS
/*     */ {
/*     */   public String save(ContactletterDownForm form) throws AppException {
/*  24 */     HBSession sess = HBUtil.getHBSession();
/*  25 */     String lxhlx = form.getLxhlx();
/*  26 */     if (form.getStr2().equals("") || form.getStr2() == null) throw new AppException("鏈€変笅杞戒汉鍛?); 
/*  27 */     CreatOne<IC89> co = new CreatOne();
/*  28 */     List<IC89> li = null;
/*     */     try {
/*  30 */       li = co.JSONCreate1(form.getStr2(), IC89.class, "f");
/*  31 */     } catch (Exception e) {
/*     */       
/*  33 */       throw new AppException("淇℃伅杞寲閿欒");
/*     */     } 
/*  35 */     for (int i = 0; i < li.size(); i++) {
/*  36 */       List<IC89> li_ic89 = sess.createQuery("from IC89 where aaz341 ='" + ((IC89)li.get(i)).getAaz341() + "'").list();
/*  37 */       if (li_ic89.size() > 0) throw new AppException(String.valueOf(((IC89)li.get(i)).getAaz341()) + "璇ョ郴缁熻窡韪彿宸茬粡涓嬭浇"); 
/*  38 */       Long aaz308 = BusinessLogBS.initializeBusEvent(form.getAaz002(), "BPT_IC");
/*  39 */       ((IC89)li.get(i)).setLxhlx2(lxhlx);
/*  40 */       ((IC89)li.get(i)).setAaz002(form.getAaz002());
/*  41 */       ((IC89)li.get(i)).setAaz308(aaz308);
/*  42 */       IC01B ic01 = new IC01B();
/*  43 */       CopyIgnoreProperty.copy(li.get(i), ic01);
/*  44 */       ic01.setAaz340("IC89");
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 108 */     HBSession sess = HBUtil.getHBSession();
/* 109 */     List<IC89> li_ic89 = sess.createQuery("from IC89 where aaz002=" + aaz002).list();
/* 110 */     jiaoyi(li_ic89);
/*     */   }
/*     */   public String jiaoyi(List<IC89> li_ic89) throws AppException {
/* 113 */     HBSession sess = HBUtil.getHBSession();
/* 114 */     SBPZ_IC89 ic89 = new SBPZ_IC89();
/* 115 */     for (int i = 0; i < li_ic89.size(); i++) {
/* 116 */       CopyIgnoreProperty.copy(li_ic89.get(i), ic89);
/* 117 */       String baowen = "downFile;,falgDown;!" + DateFactory.getAae140My(((IC89)li_ic89.get(i)).getAae140()) + 
/* 118 */         ";#" + DateFactory.getXuLieName("C03011") + ";#[HEAD]\n";
/* 119 */       HeadEntity he = new HeadEntity();
/* 120 */       he.setJilushu(1);
/* 121 */       he.setJiluzongshu(1);
/* 122 */       he.setGongneng("C03011");
/* 123 */       PingBaoWenTi<HeadEntity> head = new PingBaoWenTi();
/* 124 */       baowen = String.valueOf(baowen) + head.ping(he, "|") + "\n[AE90]\n" + DateFactory.getAaz341() + "|" + ((IC89)li_ic89.get(i)).getAab299() + "|" + ((IC89)li_ic89.get(i)).getAab301() + 
/* 125 */         "|" + ((IC89)li_ic89.get(i)).getLxhlx2() + "|" + ((IC89)li_ic89.get(i)).getAaz341() + "|" + ((IC89)li_ic89.get(i)).getAae011() + "|" + DateFactory.nowDate("yyyyMMdd") + "|涓嬭浇涓氬姟\n[SITRBEND]";
/* 126 */       TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/* 127 */       String tip = ttod.jiaoyi(45, baowen);
/* 128 */       if (!tip.equals("宸蹭笅杞絓n")) throw new AppException(String.valueOf(tip) + "閿欒绯荤粺鍙? + ((IC89)li_ic89.get(i)).getAaz341());
/*     */       
/* 130 */       sess.save(ic89);
/*     */     } 
/* 132 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfer\bs\ContactLetterDownBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
