/*    */ package WEB.com.insigma.siis.local.module.financemgmt.chequeuse;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.ChequeUseBS;
/*    */ import com.insigma.siis.local.business.finance.bs.ChequeUseDTO;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad20;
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
/*    */ public class ChequeUseVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<ChequeUseDTO> query(String aaa121) throws AppException {
/* 28 */     String hql = null;
/* 29 */     if (aaa121 != null && !aaa121.equals("")) {
/* 30 */       aaa121 = aaa121.replaceAll("'", "'");
/* 31 */       hql = "select a from Ad20 a where a.aaa121 ='" + aaa121 + "'";
/*    */     } else {
/* 33 */       hql = "select a from Ad20 a ";
/* 34 */     }  return (new ChequeUseBS()).query(hql, ChequeUseDTO.class);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ChequeUseDTO load(Long ead133) throws AppException {
/* 44 */     return (new ChequeUseBS()).load(ead133);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object saveAndUpdate(ChequeUseDTO dto) throws AppException {
/* 54 */     ChequeUseBS bs = new ChequeUseBS();
/* 55 */     if (dto.getEad133() != null && dto.getEad133().longValue() != 0L) {
/* 56 */       bs.update(dto, Ad20.class);
/*    */     } else {
/* 58 */       if (bs.gemination(dto.getAaa121(), dto.getEaz056()))
/* 59 */         throw new AppException("宸插瓨鍦ㄨ鏀エ鐢ㄩ€斾俊鎭?); 
/* 60 */       dto.setEad133(Long.valueOf(HBUtil.getSequence("SQ_EAD133")));
/* 61 */       bs.save(dto, Ad20.class);
/*    */     } 
/* 63 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\chequeuse\ChequeUseVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
