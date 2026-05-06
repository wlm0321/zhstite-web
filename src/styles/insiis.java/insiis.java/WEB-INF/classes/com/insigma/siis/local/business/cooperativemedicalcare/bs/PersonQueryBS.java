/*    */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.civilmedical.entity.Hkm1;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLBackDTO;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn2;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.text.SimpleDateFormat;
/*    */ import java.util.Date;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class PersonQueryBS
/*    */   extends BSSupport {
/*    */   public HZYLBackDTO getBasicInformation(Long aac001) throws AppException {
/* 20 */     HZYLBackDTO dto = new HZYLBackDTO();
/* 21 */     HBSession sess = HBUtil.getHBSession();
/* 22 */     Query queryAcn2 = sess.createQuery("from Acn2 where aac001=:aac001");
/* 23 */     queryAcn2.setLong("aac001", aac001.longValue());
/* 24 */     List<Acn2> acn2List = queryAcn2.list();
/* 25 */     if (acn2List.size() > 0) {
/* 26 */       CopyIgnoreProperty.copy(acn2List.get(0), dto);
/*    */       
/* 28 */       Query queryAc01 = sess.createQuery("from Ac01 where aac001=:aac001");
/* 29 */       queryAc01.setLong("aac001", aac001.longValue());
/* 30 */       List<Ac01> ac01List = queryAc01.list();
/* 31 */       if (ac01List.size() > 0) {
/* 32 */         CopyIgnoreProperty.copy(ac01List.get(0), dto);
/*    */       } else {
/* 34 */         throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍩烘湰淇℃伅");
/*    */       } 
/*    */     } else {
/* 37 */       throw new AppException("璇ヤ汉鍛樹笉鏄悎浣滃尰鐤楀弬淇濅汉鍛?);
/*    */     } 
/* 39 */     Query queryhkm1 = sess.createQuery("from Hkm1 where aac001=:aac001 and AAE031>=:nowtime");
/* 40 */     SimpleDateFormat df = new SimpleDateFormat("yyyyMMdd");
/* 41 */     String str = df.format(new Date());
/* 42 */     Long nt = Long.valueOf(Long.parseLong(str));
/* 43 */     queryhkm1.setLong("nowtime", nt.longValue());
/* 44 */     queryhkm1.setLong("aac001", aac001.longValue());
/* 45 */     List<Hkm1> li_Hkm1 = queryhkm1.list();
/* 46 */     if (li_Hkm1.size() > 0) {
/* 47 */       dto.setHkc326(((Hkm1)li_Hkm1.get(0)).getHkc326());
/* 48 */       dto.setHkc327(((Hkm1)li_Hkm1.get(0)).getHkc327());
/*    */     } 
/* 50 */     return dto;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\PersonQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
