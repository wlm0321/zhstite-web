/*    */ package WEB.com.insigma.siis.local.module.financemgmt.financesubject;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceSubjectBS;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceSubjectDTO;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad02;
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
/*    */ public class FinanceSubjectVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Object saveAndUpdate(FinanceSubjectDTO dto) throws AppException {
/* 28 */     FinanceSubjectBS bs = new FinanceSubjectBS();
/* 29 */     if (dto.getEad003() == null || dto.getEad003().longValue() == 0L) {
/* 30 */       if (bs.gemination(dto))
/* 31 */         throw new AppException("璐㈠姟鍙栫敤鍙嬬鐩鍒欏弬鏁颁俊鎭凡瀛樺湪"); 
/* 32 */       dto.setEad003(Long.valueOf(HBUtil.getSequence("SQ_EAD003")));
/* 33 */       if (dto.getAaz107() != null && dto.getAaz107().longValue() == 0L)
/* 34 */         dto.setAaz107(null); 
/* 35 */       bs.save(dto, Ad02.class);
/*    */     } else {
/*    */       
/* 38 */       bs.update(dto, Ad02.class);
/*    */     } 
/* 40 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<FinanceSubjectDTO> query(String ead005) throws AppException {
/* 50 */     return (new FinanceSubjectBS()).query(ead005);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public FinanceSubjectDTO load(Long ead003) throws AppException {
/* 61 */     return (new FinanceSubjectBS()).load(ead003);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\financesubject\FinanceSubjectVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
