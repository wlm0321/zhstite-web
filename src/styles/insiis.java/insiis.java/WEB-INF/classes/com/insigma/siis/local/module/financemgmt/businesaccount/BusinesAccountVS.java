/*    */ package WEB.com.insigma.siis.local.module.financemgmt.businesaccount;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.BusinesAccountBS;
/*    */ import com.insigma.siis.local.business.finance.bs.BusinesAccountDTO;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad04;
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
/*    */ 
/*    */ public class BusinesAccountVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<BusinesAccountDTO> query(String aaa121) throws AppException {
/* 28 */     return (new BusinesAccountBS()).query(aaa121);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public BusinesAccountDTO load(Long ead016) throws AppException {
/* 38 */     return (new BusinesAccountBS()).load(ead016);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object saveAndUpdate(BusinesAccountDTO dto) throws AppException {
/* 48 */     BusinesAccountBS bs = new BusinesAccountBS();
/* 49 */     if (bs.gemination(dto.getAaa121(), dto.getEad014())) {
/* 50 */       throw new AppException("涓氬姟绫诲瀷绀句繚甯愭埛鍏崇郴淇℃伅宸插瓨鍦?);
/*    */     }
/* 52 */     if (dto.getEad016() == null || dto.getEad016().longValue() == 0L) {
/* 53 */       dto.setEad016(Long.valueOf(HBUtil.getSequence("SQ_EAD016")));
/* 54 */       bs.save(dto, Ad04.class);
/*    */     } else {
/*    */       
/* 57 */       bs.update(dto, Ad04.class);
/*    */     } 
/*    */ 
/*    */     
/* 61 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\businesaccount\BusinesAccountVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
