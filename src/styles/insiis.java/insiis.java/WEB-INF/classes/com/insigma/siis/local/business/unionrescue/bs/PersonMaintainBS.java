/*    */ package WEB.com.insigma.siis.local.business.unionrescue.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.unionrescue.entity.Kc84;
/*    */ import com.insigma.siis.local.module.unionrescue.personmaintain.PersonMaintainDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PersonMaintainBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void goBack(PersonMaintainDTO dto) throws AppException {
/* 20 */     HBSession sess = HBUtil.getHBSession();
/* 21 */     Query query = sess.createQuery("from Kc84 where aaz308=:aaz308");
/* 22 */     query.setLong("aaz308", dto.getAaz308().longValue());
/* 23 */     List<Kc84> kc84List = query.list();
/* 24 */     Kc84 kc84 = kc84List.get(0);
/* 25 */     kc84.setAae100("0");
/* 26 */     kc84.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 27 */     kc84.setAae036(HBUtil.getSysdate());
/* 28 */     sess.update(kc84);
/*    */   }
/*    */ 
/*    */   
/*    */   public void doSave(PersonMaintainDTO dto) throws AppException {
/* 33 */     HBSession sess = HBUtil.getHBSession();
/* 34 */     Kc84 kc84 = new Kc84();
/* 35 */     CopyIgnoreProperty.copy(dto, kc84);
/* 36 */     kc84.setAaz308(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ308"))));
/* 37 */     kc84.setAae030(Long.valueOf(Long.parseLong(dto.getAae001() + "0101")));
/* 38 */     kc84.setAae031(Long.valueOf(Long.parseLong(dto.getAae001() + "1231")));
/* 39 */     kc84.setAae100("1");
/* 40 */     kc84.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 41 */     kc84.setAae036(HBUtil.getSysdate());
/* 42 */     sess.save(kc84);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void doUpdate(PersonMaintainDTO dto) throws AppException {
/* 48 */     HBSession sess = HBUtil.getHBSession();
/* 49 */     Query query = sess.createQuery("from Kc84 where aaz308=:aaz308");
/* 50 */     query.setLong("aaz308", dto.getAaz308().longValue());
/* 51 */     List<Kc84> kc84List = query.list();
/* 52 */     Kc84 kc84 = kc84List.get(0);
/* 53 */     CopyIgnoreProperty.copy(dto, kc84);
/* 54 */     kc84.setAae030(Long.valueOf(Long.parseLong(dto.getAae001() + "0101")));
/* 55 */     kc84.setAae031(Long.valueOf(Long.parseLong(dto.getAae001() + "1231")));
/* 56 */     kc84.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 57 */     kc84.setAae036(HBUtil.getSysdate());
/* 58 */     sess.update(kc84);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unionrescue\bs\PersonMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
