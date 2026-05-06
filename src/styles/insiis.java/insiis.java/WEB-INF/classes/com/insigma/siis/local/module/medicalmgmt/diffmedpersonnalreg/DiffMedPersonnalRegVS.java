/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.diffmedpersonnalreg;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diffmedpersonnalreg.bs.DiffMedPersonnalRegBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.diffmedpersonnalreg.DiffMedPersonnalRegDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.diffmedpersonnalreg.Kc70DTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class DiffMedPersonnalRegVS extends VSSupport {
/*    */   public List<Kc70DTO> getPersonnelInfos(Long aac001) throws AppException {
/* 14 */     DiffMedPersonnalRegBS bs = new DiffMedPersonnalRegBS();
/* 15 */     return bs.getPersonnelInfos(aac001);
/*    */   }
/*    */   
/*    */   public void save(DiffMedPersonnalRegDTO dto) throws AppException {
/*    */     Long aaz002;
/*    */     try {
/* 21 */       aaz002 = BusinessLogBS.initializeBusLog("K10072", "1");
/* 22 */     } catch (Exception e) {
/* 23 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 25 */     DiffMedPersonnalRegBS bs = new DiffMedPersonnalRegBS();
/* 26 */     dto.setAaz002(aaz002);
/*    */     
/* 28 */     bs.save(dto);
/* 29 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\diffmedpersonnalreg\DiffMedPersonnalRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
