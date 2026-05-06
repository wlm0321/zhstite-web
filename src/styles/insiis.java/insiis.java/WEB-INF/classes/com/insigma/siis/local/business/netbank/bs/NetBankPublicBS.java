/*    */ package WEB.com.insigma.siis.local.business.netbank.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad18;
/*    */ import com.insigma.siis.local.business.netbank.entity.Adb1;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class NetBankPublicBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void payByNetBank(Long ead001) throws AppException {
/* 21 */     if (ead001 == null) {
/* 22 */       throw new AppException("缃戦摱鍑洪敊,浼犲叆鐨勮储鍔″簲寰佸簲浠業D涓虹┖锛?);
/*    */     }
/*    */     
/* 25 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 27 */     String hql = "from Ad11 a where a.ead001=:ead001";
/* 28 */     Query query = sess.createQuery(hql);
/* 29 */     query.setLong("ead001", ead001.longValue());
/* 30 */     Ad11 ad11 = (Ad11)query.uniqueResult();
/*    */     
/* 32 */     if (ad11 == null) {
/* 33 */       throw new AppException("缃戦摱鍑洪敊,鎵句笉鍒拌储鍔″簲寰佸簲浠業D鎵€瀵瑰簲鐨勬暟鎹紒");
/*    */     }
/*    */     
/* 36 */     Adb1 adb1 = new Adb1();
/* 37 */     adb1.setEad001(ead001);
/* 38 */     adb1.setAaa121(ad11.getAaa121());
/*    */     
/* 40 */     String aaa121 = ad11.getAaa121();
/* 41 */     if (aaa121.equals("M10001")) {
/* 42 */       adb1.setEad014(new Long(46L));
/* 43 */     } else if (aaa121.equals("L10002") || aaa121.equals("L10003") || aaa121.equals("L10009") || aaa121.equals("L10004")) {
/* 44 */       adb1.setEad014(new Long(47L));
/* 45 */     } else if (aaa121.equals("I10009") || aaa121.equals("A20027")) {
/* 46 */       adb1.setEad014(new Long(43L));
/* 47 */     } else if (aaa121.equals("I10014") || aaa121.equals("A20028")) {
/* 48 */       adb1.setEad014(new Long(49L));
/*    */     } else {
/* 50 */       throw new AppException("缃戦摱鍑洪敊,璇ヤ笟鍔＄被鍨嬩笉鏀寔缃戦摱鏀粯锛?);
/*    */     } 
/*    */     
/* 53 */     adb1.setAae008(ad11.getAae008());
/* 54 */     adb1.setAae010(ad11.getAae010());
/* 55 */     adb1.setAae009(ad11.getAae009());
/* 56 */     adb1.setEad031(ad11.getEad031());
/* 57 */     adb1.setEae054("0");
/* 58 */     adb1.setEaz111("0");
/* 59 */     adb1.setEaz112("0");
/* 60 */     adb1.setEaz113("1");
/* 61 */     adb1.setAae011(ad11.getAae011());
/* 62 */     adb1.setAae036(ad11.getAae036());
/*    */     
/* 64 */     hql = "from Ad18 a where a.ead001=:ead001 and a.aaz312='EAE055'";
/* 65 */     query = sess.createQuery(hql);
/* 66 */     query.setLong("ead001", ead001.longValue());
/* 67 */     Ad18 ad18 = (Ad18)query.uniqueResult();
/*    */     
/* 69 */     if (ad18 == null) {
/* 70 */       throw new AppException("缃戦摱鍑洪敊,鍙栧簲鏀跺簲浠樿緟鍔╂槑缁嗗け璐ワ紒");
/*    */     }
/*    */     
/* 73 */     adb1.setEae055(ad18.getAaz313());
/*    */     
/* 75 */     ad18 = null;
/* 76 */     hql = "from Ad18 a where a.ead001=:ead001 and a.aaz312='EAE056'";
/* 77 */     query = sess.createQuery(hql);
/* 78 */     query.setLong("ead001", ead001.longValue());
/* 79 */     ad18 = (Ad18)query.uniqueResult();
/*    */     
/* 81 */     if (ad18 == null) {
/* 82 */       throw new AppException("缃戦摱鍑洪敊,鍙栧簲鏀跺簲浠樿緟鍔╂槑缁嗗け璐ワ紒");
/*    */     }
/*    */     
/* 85 */     adb1.setEae056(ad18.getAaz313());
/*    */     
/* 87 */     if (adb1.getAae009().trim().length() <= 3) {
/* 88 */       adb1.setEaz122("1");
/*    */     } else {
/* 90 */       adb1.setEaz122("0");
/*    */     } 
/*    */     
/* 93 */     sess.save(adb1);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netbank\bs\NetBankPublicBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
