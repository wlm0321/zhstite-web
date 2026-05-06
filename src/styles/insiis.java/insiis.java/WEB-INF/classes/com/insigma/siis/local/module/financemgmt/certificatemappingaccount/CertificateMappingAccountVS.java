/*    */ package WEB.com.insigma.siis.local.module.financemgmt.certificatemappingaccount;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.CertificateMappingAccountBS;
/*    */ import com.insigma.siis.local.business.finance.bs.CertificateMappingAccountDTO;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad21;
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
/*    */ public class CertificateMappingAccountVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<CertificateMappingAccountDTO> query(String aaa121) throws AppException {
/* 28 */     String hql = null;
/* 29 */     if (aaa121 != null && !aaa121.equals("")) {
/* 30 */       aaa121 = aaa121.replaceAll("'", "'");
/* 31 */       hql = "select a from Ad21 a where a.aaa121 ='" + aaa121 + "'";
/*    */     } else {
/* 33 */       hql = "select a from Ad21 a ";
/* 34 */     }  return (new CertificateMappingAccountBS()).query(hql, CertificateMappingAccountDTO.class);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public CertificateMappingAccountDTO load(Long ead171) throws AppException {
/* 44 */     return (new CertificateMappingAccountBS()).load(ead171);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object save(CertificateMappingAccountDTO dto) throws AppException {
/* 54 */     CertificateMappingAccountBS bs = new CertificateMappingAccountBS();
/* 55 */     if (dto.getEad171() != null && dto.getEad171().longValue() != 0L) {
/* 56 */       bs.update(dto, Ad21.class);
/*    */     } else {
/* 58 */       if (bs.gemination(dto.getAaa121(), dto.getEad172(), dto.getEad014()))
/* 59 */         throw new AppException("宸插瓨鍦ㄨ鍑瘉鐢熸垚璐﹀瑙勫垯鍙傛暟淇℃伅"); 
/* 60 */       dto.setEad171(Long.valueOf(HBUtil.getSequence("SQ_EAD171")));
/* 61 */       bs.save(dto, Ad21.class);
/*    */     } 
/* 63 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\certificatemappingaccount\CertificateMappingAccountVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
