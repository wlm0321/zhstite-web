/*    */ package WEB.com.insigma.siis.local.business.finance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceAccountDTO;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad03;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FinanceAccountMaintainBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<FinanceAccountDTO> getFinanceAccount(String ead005) throws AppException {
/* 27 */     String hql = "from Ad03 a where 1=1";
/* 28 */     if (ead005 != null && !ead005.equals("")) {
/* 29 */       hql = String.valueOf(hql) + " and a.ead005='" + ead005 + "'";
/*    */     }
/* 31 */     Query query = HBUtil.getHBSession().createQuery(hql);
/* 32 */     List<Ad03> ad03list = query.list();
/* 33 */     if (ad03list.size() <= 0) {
/* 34 */       throw new AppException("鏈壘鍒扮浉搴旂殑璐㈠姟绀句繚璐︽埛淇℃伅");
/*    */     }
/* 36 */     List<FinanceAccountDTO> list = new ArrayList<FinanceAccountDTO>();
/* 37 */     for (Ad03 i : ad03list) {
/* 38 */       FinanceAccountDTO financeaccountDTO = new FinanceAccountDTO();
/* 39 */       BeanUtil.propertyCopy(i, financeaccountDTO);
/* 40 */       list.add(financeaccountDTO);
/*    */     } 
/* 42 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(FinanceAccountDTO financeaccountDTO) throws AppException {
/* 50 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 52 */     if (financeaccountDTO.getEad014().longValue() == 0L) {
/* 53 */       Ad03 ad03in = new Ad03();
/* 54 */       BeanUtil.propertyCopy(financeaccountDTO, ad03in);
/* 55 */       ad03in.setEad014(Long.valueOf(HBUtil.getSequence("SQ_EAD014")));
/* 56 */       sess.save(ad03in);
/*    */     }
/*    */     else {
/*    */       
/* 60 */       Ad03 ad03update = (Ad03)sess.load(Ad03.class, financeaccountDTO.getEad014());
/* 61 */       BeanUtil.propertyCopy(financeaccountDTO, ad03update);
/* 62 */       sess.update(ad03update);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinanceAccountMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
