/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.oldagemgmt.oldagemedadjust.OldageMedAdjustDTO;
/*    */ 
/*    */ public class OldageMedAdjustBS
/*    */ {
/*    */   public OldageMedAdjustDTO getOldageMedDto() {
/* 10 */     return this.oldageMedDto;
/*    */   } private OldageMedAdjustDTO oldageMedDto;
/*    */   public void setOldageMedDto(OldageMedAdjustDTO oldageMedDto) {
/* 13 */     this.oldageMedDto = oldageMedDto;
/*    */   }
/*    */   public void save() throws AppException {
/* 16 */     String sql = "update Ac61 a set a.aae019=a.aae019+" + this.oldageMedDto.getAae019() + " where a.aaa036='111072' and a.aac001 in (select aac001 from ac60 where eae003='11' and aae116='0')";
/*    */     
/* 18 */     HBUtil.executeUpdate(sql);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\OldageMedAdjustBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
