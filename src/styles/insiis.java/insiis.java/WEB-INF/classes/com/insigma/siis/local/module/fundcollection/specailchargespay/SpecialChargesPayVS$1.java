/*    */ package WEB.com.insigma.siis.local.module.fundcollection.specailchargespay;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.Aa1aBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.SpecialChargesPayBS;
/*    */ import com.insigma.siis.local.module.fundcollection.specailchargespay.SpecialChargesPayDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.specailchargespay.SpecialChargesPayVS;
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
/* 59 */     String jsonStr = Aa1aBS.getForm(aaz002, aaz308).getJson();
/* 60 */     SpecialChargesPayDTO dto = (SpecialChargesPayDTO)JSONObject.toBean(JSONObject.fromObject(jsonStr), SpecialChargesPayDTO.class);
/* 61 */     dto.setAaz002(aaz002);
/* 62 */     SpecialChargesPayBS bs = new SpecialChargesPayBS();
/* 63 */     Long ead001 = bs.save(dto);
/* 64 */     PrintManager.addBillPrint("JX01051607", "", " ead001 " + ead001, true, 1);
/* 65 */     PrintManager.addBillPrint("JX01051608", "", " ead001 " + ead001, true, 1);
/* 66 */     PrintManager.addBillPrint("JX01051609", "", " ead001 " + ead001, true, 1);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\specailchargespay\SpecialChargesPayVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
