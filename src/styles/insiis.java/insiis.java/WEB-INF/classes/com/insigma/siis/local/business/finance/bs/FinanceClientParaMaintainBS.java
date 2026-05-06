/*    */ package WEB.com.insigma.siis.local.business.finance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceClientParaDTO;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad26;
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
/*    */ public class FinanceClientParaMaintainBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<FinanceClientParaDTO> getFinanceClientPara(String ead005) throws AppException {
/* 28 */     Query query = HBUtil.getHBSession().createQuery("from Ad26 a where a.ead005=:ead005");
/* 29 */     query.setString("ead005", ead005);
/* 30 */     List<Ad26> ad26list = query.list();
/* 31 */     if (ad26list.size() <= 0) {
/* 32 */       throw new AppException("鏈壘鍒扮浉搴旂殑璐㈠姟瀹㈡埛寰€鏉ユ牳绠楄鍒欏弬鏁颁俊鎭?);
/*    */     }
/* 34 */     List<FinanceClientParaDTO> list = new ArrayList<FinanceClientParaDTO>();
/* 35 */     for (Ad26 i : ad26list) {
/* 36 */       FinanceClientParaDTO financeclientparaDTO = new FinanceClientParaDTO();
/* 37 */       BeanUtil.propertyCopy(i, financeclientparaDTO);
/* 38 */       list.add(financeclientparaDTO);
/*    */     } 
/* 40 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(FinanceClientParaDTO financeclientparaDTO) throws AppException {
/* 48 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 50 */     if (financeclientparaDTO.getEad174().longValue() == 0L || financeclientparaDTO.getEad174() == null) {
/* 51 */       Ad26 ad26in = new Ad26();
/* 52 */       BeanUtil.propertyCopy(financeclientparaDTO, ad26in);
/* 53 */       ad26in.setEad174(Long.valueOf(HBUtil.getSequence("SQ_EAD174")));
/* 54 */       sess.save(ad26in);
/*    */     }
/*    */     else {
/*    */       
/* 58 */       Ad26 ad26update = (Ad26)sess.load(Ad26.class, financeclientparaDTO.getEad174());
/* 59 */       BeanUtil.propertyCopy(financeclientparaDTO, ad26update);
/* 60 */       sess.update(ad26update);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinanceClientParaMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
