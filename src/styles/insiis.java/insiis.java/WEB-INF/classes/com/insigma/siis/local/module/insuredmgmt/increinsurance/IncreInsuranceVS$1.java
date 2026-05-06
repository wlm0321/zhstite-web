/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.increinsurance;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.IncreInsuranceBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.IncreInsuranceDTO;
/*    */ import com.insigma.siis.local.business.common.bs.Aa1aBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.module.insuredmgmt.increinsurance.IncreInsuranceVS;
/*    */ import net.sf.json.JSONObject;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class null
/*    */   implements IEventAudit
/*    */ {
/*    */   public void eventAudit(Long aaz308, String aaz309) throws AppException {
/* 46 */     String jsonStr = Aa1aBS.getForm(aaz002, aaz308).getJson();
/* 47 */     IncreInsuranceDTO dto = (IncreInsuranceDTO)JSONObject.toBean(JSONObject.fromObject(jsonStr), IncreInsuranceDTO.class);
/* 48 */     dto.setAaz002(aaz002);
/* 49 */     IncreInsuranceBS bs = new IncreInsuranceBS();
/* 50 */     bs.save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\increinsurance\IncreInsuranceVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
