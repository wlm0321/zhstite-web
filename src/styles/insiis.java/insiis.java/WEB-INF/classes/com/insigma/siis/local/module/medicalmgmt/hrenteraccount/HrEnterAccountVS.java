/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.hrenteraccount;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.HrEnterAccountBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.HrEnterAccountDTO;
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
/*    */ public class HrEnterAccountVS
/*    */   extends VSSupport
/*    */ {
/*    */   public HrEnterAccountDTO checkPeople(Long aac001) throws AppException {
/* 24 */     return (new HrEnterAccountBS()).checkPeople(aac001);
/*    */   }
/*    */   
/*    */   public HrEnterAccountDTO checkInfo(Long aac001) throws AppException {
/* 28 */     return (new HrEnterAccountBS()).checkInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(HrEnterAccountDTO heDTO) throws AppException {
/* 36 */     Long aaz002 = BusinessLogBS.initializeBusLog("K10006", "2");
/* 37 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KCIB");
/* 38 */     heDTO.setAaz002(aaz002);
/* 39 */     heDTO.setAaz308(aaz308);
/* 40 */     HrEnterAccountBS bs = new HrEnterAccountBS();
/* 41 */     bs.setHeDTO(heDTO);
/* 42 */     bs.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\hrenteraccount\HrEnterAccountVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
