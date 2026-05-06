/*    */ package WEB.com.insigma.siis.local.business.finance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.Adc1DTO;
/*    */ import com.insigma.siis.local.business.finance.entity.Adc1;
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
/*    */ public class FinancePayByCCBQueryBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<Adc1DTO> getPayInfo(String ead185, String aae140, String ead202) throws AppException {
/* 28 */     HBSession sess = HBUtil.getHBSession();
/* 29 */     Query query = sess.createQuery("from Adc1 a where a.aae117='1' and to_char(ead185,'yyyymmdd')=:ead185 and a.aae140=:aae140 and a.ead202=:ead202");
/*    */     
/* 31 */     query.setString("ead185", ead185);
/* 32 */     query.setString("aae140", aae140);
/* 33 */     query.setString("ead202", ead202);
/* 34 */     if (!query.list().isEmpty()) {
/* 35 */       throw new AppException("瀛樺湪瀵硅处澶辫触鏁版嵁锛岃涓庣郴缁熺鐞嗗憳鑱旂郴锛?);
/*    */     }
/* 37 */     query = sess.createQuery("from Adc1 a where a.aae117='2' and to_char(ead185,'yyyymmdd')=:ead185 and a.aae140=:aae140 and a.ead202=:ead202");
/*    */     
/* 39 */     query.setString("ead185", ead185);
/* 40 */     query.setString("aae140", aae140);
/* 41 */     query.setString("ead202", ead202);
/* 42 */     List<Adc1> list_Adc1 = query.list();
/* 43 */     if (list_Adc1.isEmpty()) {
/* 44 */       return null;
/*    */     }
/*    */     
/* 47 */     List<Adc1DTO> list = new ArrayList<Adc1DTO>();
/* 48 */     for (Adc1 adc1 : list_Adc1) {
/* 49 */       Adc1DTO dto = new Adc1DTO();
/* 50 */       BeanUtil.propertyCopy(adc1, dto);
/* 51 */       list.add(dto);
/*    */     } 
/* 53 */     return list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinancePayByCCBQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
