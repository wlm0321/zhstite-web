/*    */ package WEB.com.insigma.siis.local.business.retireesocializemanage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.business.retireesocializemanage.bs.If02Dto;
/*    */ import com.insigma.siis.local.business.retireesocializemanage.entity.If01;
/*    */ import com.insigma.siis.local.business.retireesocializemanage.entity.If02;
/*    */ import com.insigma.siis.local.business.retireesocializemanage.entity.If03;
/*    */ import com.insigma.siis.local.business.retireesocializemanage.entity.If04;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RetireeSocializeManageBS
/*    */   extends BSSupport
/*    */ {
/*    */   public If01 getIf01(Long aac001) throws AppException {
/* 26 */     HBSession sess = HBUtil.getHBSession();
/* 27 */     Query queryIf01 = sess.createQuery("from If01 where aac001=:aac001");
/* 28 */     queryIf01.setLong("aac001", aac001.longValue());
/* 29 */     List<If01> if01List = queryIf01.list();
/* 30 */     if (if01List.size() > 0) {
/* 31 */       return if01List.get(0);
/*    */     }
/* 33 */     return null;
/*    */   }
/*    */   
/*    */   public List<If02> getIf02s(Long aac001) throws AppException {
/* 37 */     HBSession sess = HBUtil.getHBSession();
/* 38 */     Query queryIf02 = sess.createQuery("from If02 where aac001=:aac001");
/* 39 */     queryIf02.setLong("aac001", aac001.longValue());
/* 40 */     List<If02> if02List = queryIf02.list();
/* 41 */     if (if02List.size() > 0) {
/* 42 */       return if02List;
/*    */     }
/* 44 */     return null;
/*    */   }
/*    */   
/*    */   public List<If02Dto> getIf02s_2(Long aac001) throws AppException {
/* 48 */     HBSession sess = HBUtil.getHBSession();
/* 49 */     List<If02Dto> lists = new ArrayList<If02Dto>();
/* 50 */     Query queryIf02 = sess.createQuery("from If02 where aac001=:aac001");
/* 51 */     queryIf02.setLong("aac001", aac001.longValue());
/* 52 */     List<If02> if02List = queryIf02.list();
/* 53 */     if (if02List.size() > 0) {
/* 54 */       for (int i = 0; i < if02List.size(); i++) {
/* 55 */         If02Dto dto = new If02Dto();
/* 56 */         CopyIgnoreProperty.copy(if02List.get(i), dto);
/* 57 */         Query queryAc01 = sess.createQuery("from Ac01 where aac001=:aac001");
/* 58 */         queryAc01.setLong("aac001", dto.getAac001_2().longValue());
/* 59 */         List<Ac01> ac01List = queryAc01.list();
/* 60 */         if (ac01List.size() > 0) {
/* 61 */           dto.setAac003(((Ac01)ac01List.get(0)).getAac003());
/* 62 */           lists.add(dto);
/*    */         } else {
/* 64 */           throw new AppException("鑾峰彇浜哄憳淇℃伅鍑洪敊");
/*    */         } 
/*    */       } 
/*    */     }
/*    */     
/* 69 */     return lists;
/*    */   }
/*    */   
/*    */   public If03 getIf03(Long aac001) throws AppException {
/* 73 */     HBSession sess = HBUtil.getHBSession();
/* 74 */     Query queryIf03 = sess.createQuery("from If03 where aac001=:aac001");
/* 75 */     queryIf03.setLong("aac001", aac001.longValue());
/* 76 */     List<If03> if03List = queryIf03.list();
/* 77 */     if (if03List.size() > 0) {
/* 78 */       return if03List.get(0);
/*    */     }
/* 80 */     return null;
/*    */   }
/*    */   
/*    */   public List<If04> getIf04s(Long aac001) throws AppException {
/* 84 */     HBSession sess = HBUtil.getHBSession();
/* 85 */     Query queryIf04 = sess.createQuery("from If04 where aac001=:aac001");
/* 86 */     queryIf04.setLong("aac001", aac001.longValue());
/* 87 */     List<If04> if04List = queryIf04.list();
/* 88 */     if (if04List.size() > 0) {
/* 89 */       return if04List;
/*    */     }
/* 91 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\retireesocializemanage\bs\RetireeSocializeManageBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
