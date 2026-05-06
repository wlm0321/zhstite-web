/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.StringUtil;
/*     */ import com.insigma.siis.local.business.finance.bs.CCBSocket;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad77;
/*     */ import com.insigma.siis.local.business.finance.entity.Adc1;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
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
/*     */ public class CCBSrevice
/*     */ {
/*     */   static final String SEPARATOR = "|";
/*     */   static final String SPACE = "#";
/*     */   
/*     */   public static void sCCB03(Long aaz304) throws AppException {
/*  30 */     String send = "";
/*  31 */     HBSession sess = HBUtil.getHBSession();
/*  32 */     Ad77 ad77 = (Ad77)sess.load(Ad77.class, aaz304);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  38 */     send = "03|#|#|#|#|#|#|#|#|#|#|#|#|#|#|#|#|#|" + 
/*     */ 
/*     */       
/*  41 */       ad77.getAae136() + 
/*  42 */       "|" + ad77.getEad184() + "|" + ad77.getAae009() + "|" + "#" + "|" + ad77.getAae010() + 
/*  43 */       "|" + "#" + "|" + "#" + "|" + "#" + "|" + "#" + "|";
/*  44 */     String linkID = HBUtil.getSequence("SEQ_LINKID");
/*  45 */     int length = linkID.length();
/*  46 */     for (int i = 0; i < 12 - length; i++) {
/*  47 */       linkID = "0" + linkID;
/*     */     }
/*  49 */     send = String.valueOf(linkID) + "|" + send;
/*  50 */     String receive = CCBSocket.request(send);
/*  51 */     String[] rtn = StringUtil.split(receive, "|");
/*  52 */     if (!rtn[5].equals("00")) {
/*  53 */       throw new AppException("寤鸿璐﹀彿纭澶辫触(" + rtn[6] + ")锛岃涓庣郴缁熺鐞嗗憳鑱旂郴!");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void sCCB04(String ead184) throws AppException {
/*  64 */     String send = "";
/*  65 */     HBSession sess = HBUtil.getHBSession();
/*  66 */     Adc1 adc1 = (Adc1)sess.load(Adc1.class, ead184);
/*     */ 
/*     */ 
/*     */     
/*  70 */     String hukuan = "";
/*  71 */     if (adc1.getAae140().equals("20")) {
/*  72 */       hukuan = "33001676235050009787";
/*     */     } else {
/*  74 */       hukuan = "33001676235053013218";
/*     */     } 
/*  76 */     send = "04|#|#|#|#|#|#|#|#|#|#|#|#|#|#|#|#|#|" + 
/*     */ 
/*     */       
/*  79 */       adc1.getAae136() + 
/*  80 */       "|" + adc1.getEad184() + "|" + adc1.getAae009() + "|" + hukuan + "|" + adc1.getAae010() + 
/*  81 */       "|" + adc1.getEaz106() + "|" + adc1.getEaz106() + "|" + "#" + "|" + "#" + "|";
/*     */     
/*  83 */     String linkID = HBUtil.getSequence("SEQ_LINKID");
/*  84 */     int length = linkID.length();
/*  85 */     for (int i = 0; i < 12 - length; i++) {
/*  86 */       linkID = "0" + linkID;
/*     */     }
/*  88 */     send = String.valueOf(linkID) + "|" + send;
/*  89 */     String receive = CCBSocket.request(send);
/*  90 */     String[] rtn = StringUtil.split(receive, "|");
/*  91 */     if (!rtn[5].equals("00") && !rtn[5].equals("02")) {
/*     */       
/*     */       try {
/*  94 */         adc1.setAae117("3");
/*  95 */         Date date = HBUtil.getSysdate();
/*  96 */         adc1.setEad185(date);
/*  97 */         String eaz110 = "";
/*  98 */         if (rtn[6].length() > 100) {
/*  99 */           eaz110 = rtn[6].substring(0, 100);
/*     */         } else {
/*     */           
/* 102 */           eaz110 = rtn[6];
/*     */         } 
/* 104 */         adc1.setEaz110(eaz110);
/* 105 */         sess.update(adc1);
/* 106 */       } catch (Exception e) {
/* 107 */         adc1.setAae117("3");
/* 108 */         Date date = HBUtil.getSysdate();
/* 109 */         adc1.setEad185(date);
/* 110 */         String eaz110 = "";
/* 111 */         if (e.toString().length() > 100) {
/* 112 */           eaz110 = e.toString().substring(0, 100);
/*     */         } else {
/*     */           
/* 115 */           eaz110 = e.toString();
/*     */         } 
/* 117 */         adc1.setEaz110(eaz110);
/* 118 */         sess.update(adc1);
/*     */       } 
/*     */     } else {
/*     */       
/*     */       try {
/* 123 */         adc1.setAae117("1");
/* 124 */         if (adc1.getEad204().equals("1")) {
/* 125 */           adc1.setEad204("2");
/*     */         }
/* 127 */         Date date = HBUtil.getSysdate();
/* 128 */         adc1.setEad185(date);
/* 129 */         adc1.setAae008b("3000");
/* 130 */         adc1.setEad187(rtn[2]);
/* 131 */         adc1.setEad188(rtn[3]);
/* 132 */         Query query = sess.createQuery("select a from Ad11 a, Adc2 b, Adc1 c where a.ead001=b.ead001 and b.ead184=c.ead184 and c.ead184=:ead184");
/*     */         
/* 134 */         query.setString("ead184", adc1.getEad184());
/* 135 */         List<Ad11> list = query.list();
/* 136 */         if (list.size() > 0) {
/* 137 */           for (Ad11 ad11 : list) {
/* 138 */             ad11.setAae117("1");
/* 139 */             ad11.setEad185(date);
/* 140 */             ad11.setEad187(rtn[2]);
/* 141 */             ad11.setEad188(rtn[3]);
/* 142 */             sess.update(ad11);
/*     */           } 
/*     */         }
/* 145 */         sess.update(adc1);
/* 146 */       } catch (Exception e) {
/* 147 */         adc1.setAae117("3");
/* 148 */         Date date = HBUtil.getSysdate();
/* 149 */         adc1.setEad185(date);
/* 150 */         String eaz110 = "";
/* 151 */         if (e.toString().length() > 100) {
/* 152 */           eaz110 = e.toString().substring(0, 100);
/*     */         } else {
/*     */           
/* 155 */           eaz110 = e.toString();
/*     */         } 
/* 157 */         adc1.setEaz110(eaz110);
/* 158 */         sess.update(adc1);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\CCBSrevice.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
