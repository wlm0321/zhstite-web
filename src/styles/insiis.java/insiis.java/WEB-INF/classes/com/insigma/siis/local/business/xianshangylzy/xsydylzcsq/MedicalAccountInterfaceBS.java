/*    */ package WEB.com.insigma.siis.local.business.xianshangylzy.xsydylzcsq;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.AccountJsonObjectDTO;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*    */ import net.sf.json.JSONArray;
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
/*    */ public class MedicalAccountInterfaceBS
/*    */   extends BSSupport
/*    */ {
/*    */   public static String medicalAccountCollectApply(AccountJsonObjectDTO accountJsonObjectDTO) throws AppException {
/* 24 */     JSONObject mainInfo = JSONObject.fromObject(accountJsonObjectDTO.getMainInfoPara());
/* 25 */     JSONArray finance = JSONArray.fromObject(accountJsonObjectDTO.getFinanceParaLst());
/* 26 */     JSONObject billOfDocument = JSONObject.fromObject(accountJsonObjectDTO.getBillOfDocumentPara());
/* 27 */     FinanceInterface fi = new FinanceInterface();
/* 28 */     String paraIn = String.valueOf(mainInfo.toString()) + ";" + finance.toString() + ";" + billOfDocument.toString();
/* 29 */     return fi.financeinterface(paraIn);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\xianshangylzy\xsydylzcsq\MedicalAccountInterfaceBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
