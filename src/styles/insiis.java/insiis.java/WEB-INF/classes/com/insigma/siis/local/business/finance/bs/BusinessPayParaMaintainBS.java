/*    */ package WEB.com.insigma.siis.local.business.finance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.finance.bs.BusinessPayParaDTO;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad27;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.LinkedList;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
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
/*    */ public class BusinessPayParaMaintainBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<BusinessPayParaDTO> search() throws AppException {
/* 30 */     HBSession sess = HBUtil.getHBSession();
/* 31 */     CommonQueryBS query = new CommonQueryBS();
/* 32 */     query.setConnection(sess.connection());
/* 33 */     String sql = null;
/* 34 */     sql = "Select a.ead186, a.aaa121, a.ead040, a.ead017,SBP_PUBLIC.f_Get_Codeview('AAA121',a.aaa121) aaa121_s From Ad27 a";
/*    */ 
/*    */     
/* 37 */     query.setQuerySQL(sql);
/* 38 */     Vector<?> vector = query.query();
/* 39 */     Iterator<?> iterator = vector.iterator();
/* 40 */     List<BusinessPayParaDTO> list = new LinkedList<BusinessPayParaDTO>();
/* 41 */     if (iterator.hasNext()) {
/* 42 */       while (iterator.hasNext()) {
/* 43 */         BusinessPayParaDTO dto = new BusinessPayParaDTO();
/* 44 */         HashMap tmp = (HashMap)iterator.next();
/* 45 */         if (tmp.get("ead186") != null)
/* 46 */           dto.setEad186(Long.valueOf(tmp.get("ead186").toString())); 
/* 47 */         if (tmp.get("aaa121") != null)
/* 48 */           dto.setAaa121(tmp.get("aaa121").toString()); 
/* 49 */         if (tmp.get("aaa121_s") != null)
/* 50 */           dto.setAaa121_s(tmp.get("aaa121_s").toString()); 
/* 51 */         if (tmp.get("ead040") != null)
/* 52 */           dto.setEad040(tmp.get("ead040").toString()); 
/* 53 */         if (tmp.get("ead017") != null)
/* 54 */           dto.setEad017(Long.valueOf(tmp.get("ead017").toString())); 
/* 55 */         list.add(dto);
/*    */       } 
/*    */     } else {
/* 58 */       throw new AppException("鏈壘鍒颁笟鍔＄被鍨嬫敮浠樻柟寮忓弬鏁颁俊鎭?);
/*    */     } 
/* 60 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(BusinessPayParaDTO businesspayparaDTO) throws AppException {
/* 69 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 71 */     if (businesspayparaDTO.getEad186().longValue() == 0L) {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 78 */       Ad27 ad27in = new Ad27();
/* 79 */       BeanUtil.propertyCopy(businesspayparaDTO, ad27in);
/* 80 */       ad27in.setEad186(Long.valueOf(HBUtil.getSequence("SQ_EAD186")));
/* 81 */       sess.save(ad27in);
/*    */     }
/*    */     else {
/*    */       
/* 85 */       Ad27 ad27update = (Ad27)sess.load(Ad27.class, businesspayparaDTO.getEad186());
/* 86 */       BeanUtil.propertyCopy(businesspayparaDTO, ad27update);
/* 87 */       sess.update(ad27update);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\BusinessPayParaMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
