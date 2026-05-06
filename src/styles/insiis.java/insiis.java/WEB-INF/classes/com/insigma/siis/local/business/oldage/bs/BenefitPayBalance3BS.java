/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ace2;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitPayBalanceDTO;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitPayBalance3BS
/*    */   extends BSSupport
/*    */   implements IEvent
/*    */ {
/*    */   public void payBalance(BenefitPayBalanceDTO dto) throws AppException {
/* 24 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 26 */     String hql = "from Ace2 a where a.aae002=:aae002 and a.eae003 in ('11','91') and a.aaa036 in " + dto.getAaa036s();
/* 27 */     Query query = sess.createQuery(hql);
/* 28 */     query.setLong("aae002", dto.getAae002().longValue());
/* 29 */     List<Ace2> list = query.list();
/*    */     
/* 31 */     if (list.isEmpty()) {
/* 32 */       throw new AppException(dto.getAae002() + "鏃犺皟璧勯」鐩?涓嶇敤浜屾缁撶畻!");
/*    */     }
/*    */     
/* 35 */     String aaz308 = "";
/* 36 */     for (int i = 0; i < list.size(); i++) {
/* 37 */       Ace2 ace2 = list.get(i);
/* 38 */       if (i == 0) {
/* 39 */         aaz308 = String.valueOf(aaz308) + ace2.getAaz308();
/*    */       } else {
/* 41 */         aaz308 = String.valueOf(aaz308) + "," + ace2.getAaz308();
/*    */       } 
/* 43 */       ace2.setFlag("1");
/* 44 */       sess.update(ace2);
/*    */     } 
/* 46 */     sess.flush();
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 51 */     Connection conn = HBUtil.getHBSession().connection();
/*    */     try {
/* 53 */       CallableStatement proc = conn.prepareCall("{ call sbp_benefitpaybala_jg.P_PayBalanceTwice_Main(?) }");
/* 54 */       proc.setLong(1, dto.getAae002().longValue());
/* 55 */       proc.execute();
/* 56 */     } catch (Exception e) {
/* 57 */       e.printStackTrace();
/* 58 */       throw new AppException("寰呴亣鏀粯缁撶畻澶辫触锛?);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void rollback(BenefitPayBalanceDTO dto) throws AppException {
/* 70 */     Connection conn = HBUtil.getHBSession().connection();
/*    */     try {
/* 72 */       CallableStatement proc = conn.prepareCall("{ call sbp_benefitpaybala_jg.P_PayBalanceTw_Rollback_Main(?) }");
/* 73 */       proc.setLong(1, dto.getEaz035().longValue());
/* 74 */       proc.execute();
/* 75 */     } catch (Exception e) {
/* 76 */       e.printStackTrace();
/* 77 */       throw new AppException("寰呴亣缁撶畻鍥為€€澶辫触锛?);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit() throws AppException {}
/*    */ 
/*    */ 
/*    */   
/*    */   public void load(Long aaz308) throws AppException {}
/*    */ 
/*    */ 
/*    */   
/*    */   public Object save() throws AppException {
/* 93 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitPayBalance3BS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
