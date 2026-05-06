/*    */ package WEB.com.insigma.siis.local.business.finance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceProviderParaDTO;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad25;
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
/*    */ 
/*    */ public class FinanceProviderParaMaintainBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<FinanceProviderParaDTO> getFinanceProviderPara(String ead005) throws AppException {
/* 28 */     Query query = HBUtil.getHBSession().createQuery("from Ad25 a where a.ead005=:ead005");
/* 29 */     query.setString("ead005", ead005);
/* 30 */     List<Ad25> ad25list = query.list();
/* 31 */     if (ad25list.size() <= 0) {
/* 32 */       throw new AppException("鏈壘鍒扮浉搴旂殑璐㈠姟渚涘簲鍟嗗線鏉ユ牳绠楄鍒欏弬鏁颁俊鎭?);
/*    */     }
/* 34 */     List<FinanceProviderParaDTO> list = new ArrayList<FinanceProviderParaDTO>();
/* 35 */     for (Ad25 i : ad25list) {
/* 36 */       FinanceProviderParaDTO financeproviderparaDTO = new FinanceProviderParaDTO();
/* 37 */       BeanUtil.propertyCopy(i, financeproviderparaDTO);
/* 38 */       list.add(financeproviderparaDTO);
/*    */     } 
/* 40 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(FinanceProviderParaDTO financeproviderparaDTO) throws AppException {
/* 49 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 51 */     if (financeproviderparaDTO.getEad174().longValue() == 0L) {
/* 52 */       Ad25 ad25in = new Ad25();
/* 53 */       BeanUtil.propertyCopy(financeproviderparaDTO, ad25in);
/* 54 */       ad25in.setEad174(Long.valueOf(HBUtil.getSequence("SQ_EAD174")));
/* 55 */       sess.save(ad25in);
/*    */     }
/*    */     else {
/*    */       
/* 59 */       Ad25 ad25update = (Ad25)sess.load(Ad25.class, financeproviderparaDTO.getEad174());
/* 60 */       BeanUtil.propertyCopy(financeproviderparaDTO, ad25update);
/* 61 */       sess.update(ad25update);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinanceProviderParaMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
