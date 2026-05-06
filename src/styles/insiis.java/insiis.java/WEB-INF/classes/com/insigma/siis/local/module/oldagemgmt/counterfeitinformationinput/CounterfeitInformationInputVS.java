/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.counterfeitinformationinput;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.CounterfeitInformationInputBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.CounterfeitInformationInputDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.CounterfeitInformationInputSaveDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.counterfeitinformationinput.CounterfeitInformationInputFormDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ 
/*    */ public class CounterfeitInformationInputVS extends VSSupport {
/*    */   public CounterfeitInformationInputDTO checkperson(Long aac001) throws AppException {
/* 15 */     CounterfeitInformationInputBS bs = new CounterfeitInformationInputBS();
/* 16 */     return bs.checkperson(aac001);
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(CounterfeitInformationInputFormDTO dto) throws AppException {
/* 21 */     CounterfeitInformationInputSaveDTO savedto = new CounterfeitInformationInputSaveDTO();
/* 22 */     SysCal syscal = new SysCal();
/*    */     
/* 24 */     Long aaz002 = null;
/* 25 */     aaz002 = BusinessLogBS.initializeBusLog("I10027", "2");
/* 26 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICA7");
/* 27 */     savedto.setAae002(syscal.getPyym());
/* 28 */     savedto.setAaz002(aaz002);
/* 29 */     savedto.setAaz308(aaz308);
/* 30 */     CopyIgnoreProperty.copy(dto, savedto);
/* 31 */     CounterfeitInformationInputBS bs = new CounterfeitInformationInputBS();
/* 32 */     bs.setSavedto(savedto);
/* 33 */     bs.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\counterfeitinformationinput\CounterfeitInformationInputVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
