/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.retireactivefeeorg;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.DateUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.oldage.bs.RetireactivefeeBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.RetireactivefeeSaveDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.retireactivefeeorg.RetireactivefeeorgFormDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ 
/*    */ public class RetireactivefeeorgVS extends VSSupport {
/*    */   public void save(RetireactivefeeorgFormDTO rfFormDTO) throws AppException {
/* 16 */     RetireactivefeeSaveDTO saveDTO = new RetireactivefeeSaveDTO();
/*    */ 
/*    */     
/* 19 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10018", "2");
/*    */ 
/*    */     
/* 22 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICA6");
/*    */ 
/*    */     
/* 25 */     SysCal syscal = new SysCal();
/* 26 */     saveDTO.setAaz308(aaz308);
/* 27 */     saveDTO.setAaz002(aaz002);
/* 28 */     saveDTO.setAae002(syscal.getPyym());
/* 29 */     saveDTO.setAae001(rfFormDTO.getAae001());
/* 30 */     saveDTO.setAae013(rfFormDTO.getAae013());
/* 31 */     saveDTO.setAaz001(rfFormDTO.getAaz001());
/* 32 */     saveDTO.setEib001(rfFormDTO.getEib001());
/* 33 */     saveDTO.setAae133(rfFormDTO.getAae133());
/* 34 */     saveDTO.setAae136(rfFormDTO.getAae136());
/* 35 */     saveDTO.setEic007(Double.valueOf(0.0D));
/* 36 */     saveDTO.setEic008(Double.valueOf(0.0D));
/* 37 */     saveDTO.setEic009(rfFormDTO.getEic009());
/* 38 */     saveDTO.setEib002(DateUtil.parseDate(rfFormDTO.getEib002()));
/* 39 */     saveDTO.setEac046(rfFormDTO.getEac046());
/*    */     
/* 41 */     saveDTO.setAae008(rfFormDTO.getAae008());
/* 42 */     saveDTO.setAae009(rfFormDTO.getAae009());
/* 43 */     saveDTO.setAae010(rfFormDTO.getAae010());
/* 44 */     RetireactivefeeBS retireactivefeeBS = new RetireactivefeeBS();
/*    */     
/* 46 */     retireactivefeeBS.setRetireactivefeeSaveDTO(saveDTO);
/*    */ 
/*    */     
/* 49 */     retireactivefeeBS.save();
/*    */     
/* 51 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 58 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 71 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\retireactivefeeorg\RetireactivefeeorgVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
