/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.retireactivefee;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.DateUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.oldage.bs.RetireactivefeeBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.RetireactivefeeDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.RetireactivefeeSaveDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.retireactivefee.RetireactivefeeFormDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.List;
/*    */ 
/*    */ public class RetireactivefeeVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<RetireactivefeeDTO> findOldageInfo(Long aaz001, String aae001) throws AppException {
/* 20 */     return (new RetireactivefeeBS()).findOldageInfo(aaz001, aae001);
/*    */   }
/*    */   
/*    */   public void save(RetireactivefeeFormDTO rfFormDTO) throws AppException {
/* 24 */     RetireactivefeeSaveDTO saveDTO = new RetireactivefeeSaveDTO();
/*    */ 
/*    */     
/* 27 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10018", "2");
/*    */ 
/*    */     
/* 30 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICA6");
/*    */ 
/*    */     
/* 33 */     SysCal syscal = new SysCal();
/* 34 */     saveDTO.setAaz308(aaz308);
/* 35 */     saveDTO.setAaz002(aaz002);
/* 36 */     saveDTO.setAae002(syscal.getPyym());
/* 37 */     saveDTO.setAae001(rfFormDTO.getAae001());
/* 38 */     saveDTO.setAae013(rfFormDTO.getAae013());
/* 39 */     saveDTO.setAaz001(rfFormDTO.getAaz001());
/* 40 */     saveDTO.setEib001(rfFormDTO.getEib001());
/* 41 */     saveDTO.setAae133(rfFormDTO.getAae133());
/* 42 */     saveDTO.setAae136(rfFormDTO.getAae136());
/* 43 */     saveDTO.setEic007(rfFormDTO.getEic007());
/* 44 */     saveDTO.setEic008(rfFormDTO.getEic008());
/* 45 */     saveDTO.setEib002(DateUtil.parseDate(rfFormDTO.getEib002()));
/* 46 */     saveDTO.setEac046(rfFormDTO.getEac046());
/*    */     
/* 48 */     saveDTO.setAae008(rfFormDTO.getAae008());
/* 49 */     saveDTO.setAae009(rfFormDTO.getAae009());
/* 50 */     saveDTO.setAae010(rfFormDTO.getAae010());
/*    */     
/* 52 */     RetireactivefeeBS retireactivefeeBS = new RetireactivefeeBS();
/*    */     
/* 54 */     retireactivefeeBS.setRetireactivefeeSaveDTO(saveDTO);
/*    */     
/* 56 */     retireactivefeeBS.setItems(rfFormDTO.getList());
/*    */     
/* 58 */     retireactivefeeBS.save();
/*    */     
/* 60 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 67 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 80 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\retireactivefee\RetireactivefeeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
