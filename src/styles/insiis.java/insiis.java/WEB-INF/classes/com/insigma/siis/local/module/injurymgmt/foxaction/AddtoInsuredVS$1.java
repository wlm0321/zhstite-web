/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.foxaction;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.siis.local.business.common.bs.Aa1aBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.injury.bs.AddtoInsuredBS;
/*    */ import com.insigma.siis.local.module.injurymgmt.foxaction.AddtoInsuredFormDTO;
/*    */ import com.insigma.siis.local.module.injurymgmt.foxaction.AddtoInsuredVS;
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
/*    */ final class null
/*    */   implements IEventAudit
/*    */ {
/*    */   public void eventAudit(Long aaz308, String aaz309) throws AppException {
/* 42 */     String jsonStr = Aa1aBS.getForm(aaz002, aaz308).getJson();
/* 43 */     AddtoInsuredFormDTO dto = (AddtoInsuredFormDTO)JSONObject.toBean(JSONObject.fromObject(jsonStr), AddtoInsuredFormDTO.class);
/* 44 */     String eac001 = dto.getEac001();
/* 45 */     String aab001 = dto.getAab001();
/* 46 */     String biaoji = dto.getBiaoji();
/* 47 */     AddtoInsuredBS bs = new AddtoInsuredBS();
/* 48 */     bs.DoCounts(eac001, aab001, biaoji);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\foxaction\AddtoInsuredVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
