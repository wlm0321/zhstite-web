/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.employmentadd;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.unemployment.bs.ArchivesQueryEventBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.EmploymentAddBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.EmploymentAddDTO;
/*    */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentRegDTO;
/*    */ 
/*    */ public class EmploymentAddVS
/*    */   extends VSSupport
/*    */ {
/*    */   public UnemploymentRegDTO checkCanReg(Long aac001, Long aae002) throws AppException {
/* 15 */     EmploymentAddBS bs = new EmploymentAddBS();
/* 16 */     return bs.checkCanReg(aac001, aae002);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(EmploymentAddDTO dto) throws AppException {
/* 22 */     dto.setEaz036(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAZ036"))));
/* 23 */     EmploymentAddBS bs = new EmploymentAddBS();
/* 24 */     bs.setDto(dto);
/* 25 */     bs.save();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Long retriveAac001(String ejc001) throws AppException {
/* 31 */     return (new ArchivesQueryEventBS()).retriveAac001(ejc001);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\employmentadd\EmploymentAddVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
