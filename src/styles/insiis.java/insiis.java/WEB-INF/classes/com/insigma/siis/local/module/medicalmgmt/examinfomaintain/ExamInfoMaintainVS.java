/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.examinfomaintain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.MedicalSearchBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.ExamInfoMaintainBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.examinfomaintain.ExamInfoMaintainDTO;
/*    */ 
/*    */ 
/*    */ public class ExamInfoMaintainVS
/*    */   extends VSSupport
/*    */ {
/*    */   public String getEac101yb(Long aac001) throws AppException {
/* 14 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 15 */     return bs.getEac101yb(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getAae014yb(Long aac001) throws AppException {
/* 22 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 23 */     return bs.getAae014yb(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getTelToAcc001(Long aac001) throws AppException {
/* 30 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 31 */     return bs.getTelToAcc001(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getAae005dy(Long aac001) throws AppException {
/* 38 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 39 */     return bs.getAae005dy(aac001);
/*    */   }
/*    */   
/*    */   public String checkAae040(Long aac001, Long aae001, String aae040) throws AppException {
/* 43 */     return (new ExamInfoMaintainBS()).checkAae040(aac001, aae001, aae040);
/*    */   }
/*    */ 
/*    */   
/*    */   public void doSave(ExamInfoMaintainDTO dto) throws AppException {
/* 48 */     updateTelInfo(dto.getAac001(), dto.getEac101(), dto.getAae0142());
/* 49 */     ExamInfoMaintainBS eimbs = new ExamInfoMaintainBS();
/* 50 */     if (dto.getFlag().equals("1")) {
/* 51 */       eimbs.goBack(dto);
/* 52 */     } else if (dto.getFlag().equals("2")) {
/* 53 */       eimbs.doSave(dto);
/* 54 */       eimbs.saveAc50(dto);
/*    */     } else {
/* 56 */       eimbs.doUpdate(dto);
/* 57 */       eimbs.saveAc50(dto);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void updateTelInfo(Long aac001, String eac101, String aae014) throws AppException {
/* 70 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 71 */     bs.updateTelInfo(aac001, eac101, aae014);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\examinfomaintain\ExamInfoMaintainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
