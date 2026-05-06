/*     */ package WEB.com.insigma.siis.local.module.landtransmgmt.incumbencybenefitterminate;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BenefitTerminateDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.IncumbencyBenefitTerminateBS;
/*     */ import com.insigma.siis.local.module.landtransmgmt.incumbencybenefitterminate.IncumbencyBenefitTerminateVS;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class null
/*     */   implements IEventAudit
/*     */ {
/*     */   public void eventAudit(Long aaz308, String aaz309) throws AppException {
/* 196 */     if (aaz309.equalsIgnoreCase("ACD7")) {
/* 197 */       IncumbencyBenefitTerminateBS benefitTerminateBS = new IncumbencyBenefitTerminateBS();
/* 198 */       benefitTerminateBS.load(aaz308);
/* 199 */       benefitTerminateBS.audit();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 205 */       BenefitTerminateDTO dto = benefitTerminateBS.getBenefitTerminateSaveDTO();
/* 206 */       if (dto.getAae145().trim().equals("0") && (
/* 207 */         dto.getAae010() == null || dto.getAae010().trim().equals("") || 
/* 208 */         dto.getEaz049() == null || dto.getEaz049().trim().equals("") || 
/* 209 */         dto.getAae009() == null || dto.getAae009().trim().equals("")))
/*     */       {
/*     */ 
/*     */ 
/*     */         
/* 214 */         PrintManager.addBillPrint("YW02010026", "", "YWRZID " + dto.getAaz002(), true, 1);
/*     */       }
/*     */     }
/* 217 */     else if (aaz309.equalsIgnoreCase("ACD1")) {
/* 218 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 219 */       onceBenefitEventBS.load(aaz308);
/* 220 */       onceBenefitEventBS.audit();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landtransmgmt\incumbencybenefitterminate\IncumbencyBenefitTerminateVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
