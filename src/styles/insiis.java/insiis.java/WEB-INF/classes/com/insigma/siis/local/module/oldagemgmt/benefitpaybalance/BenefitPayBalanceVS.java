/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitpaybalance;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitPayBalanceBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitPayBalanceDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class BenefitPayBalanceVS
/*    */   extends VSSupport {
/*    */   public String checkData(String aae002) {
/* 14 */     String tip = null;
/* 15 */     HBSession sess = HBUtil.getHBSession();
/* 16 */     List<Object> li = sess.createSQLQuery("select count(distinct aac001) from (select aac001, sum(eac046) eac046 from ac82 where eaz035 in (select eaz035 from aa62new where aae002 = " + 
/* 17 */         aae002 + 
/* 18 */         " and aae140 = 10) group by aac001) where eac046<0").list();
/* 19 */     if (li.size() > 0 && 
/* 20 */       Long.parseLong(li.get(0).toString()) > 0L) {
/* 21 */       tip = "鏈璁＄畻鏁版嵁瀛樺湪璐熸暟";
/*    */     }
/*    */     
/* 24 */     return tip;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void payBalance(Long aae002) throws AppException {
/* 33 */     BenefitPayBalanceDTO dto = new BenefitPayBalanceDTO();
/* 34 */     dto.setAae002(aae002);
/*    */     
/* 36 */     BenefitPayBalanceBS bs = new BenefitPayBalanceBS();
/* 37 */     bs.payBalance(dto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void rollback(Long eaz035) throws AppException {
/* 47 */     BenefitPayBalanceDTO dto = new BenefitPayBalanceDTO();
/* 48 */     dto.setEaz035(eaz035);
/*    */     
/* 50 */     BenefitPayBalanceBS bs = new BenefitPayBalanceBS();
/* 51 */     bs.rollback(dto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void transfer(Long aae002) throws AppException {
/* 62 */     BenefitPayBalanceDTO dto = new BenefitPayBalanceDTO();
/* 63 */     dto.setAae002(aae002);
/*    */     
/* 65 */     BenefitPayBalanceBS bs = new BenefitPayBalanceBS();
/* 66 */     bs.transfer(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitpaybalance\BenefitPayBalanceVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
