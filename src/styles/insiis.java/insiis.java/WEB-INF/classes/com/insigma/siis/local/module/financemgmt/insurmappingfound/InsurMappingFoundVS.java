/*    */ package WEB.com.insigma.siis.local.module.financemgmt.insurmappingfound;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.finance.bs.InsurMappingFoundBS;
/*    */ import com.insigma.siis.local.business.finance.bs.InsurMappingFoundDTO;
/*    */ import java.util.List;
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
/*    */ 
/*    */ 
/*    */ public class InsurMappingFoundVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Object saveAndUpdate(InsurMappingFoundDTO dto) throws AppException {
/* 25 */     InsurMappingFoundBS bs = new InsurMappingFoundBS();
/* 26 */     if (bs.gemination(dto.getAae140(), dto.getAaa007(), dto.getAae100())) {
/* 27 */       throw new AppException("宸插瓨鍦ㄨ鏈夋晥淇濋櫓闄╃瀵瑰簲鍩洪噾鍙傛暟");
/*    */     }
/* 29 */     if (dto.getAaz072() == null || dto.getAaz072().longValue() == 0L) {
/* 30 */       bs.save(dto);
/*    */     } else {
/*    */       
/* 33 */       bs.update(dto);
/*    */     } 
/*    */     
/* 36 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<InsurMappingFoundDTO> query() throws AppException {
/* 46 */     return (new InsurMappingFoundBS()).query();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public InsurMappingFoundDTO load(Long aaz072) throws AppException {
/* 56 */     return (new InsurMappingFoundBS()).load(aaz072);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\insurmappingfound\InsurMappingFoundVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
