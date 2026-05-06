/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.injuryegresshospitalize;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryEgressHospitalizeBS;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryEgressHospitalizeDTO;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.sql.SQLException;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InjuryEgressHospitalizeVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void audit(Long aaz002) throws AppException {
/* 24 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*    */     try {
/* 43 */       BusinessLogBS.auditBusLog(aaz002, "1", "2");
/* 44 */     } catch (Exception e) {
/* 45 */       throw new AppException("瀹℃牳鍑洪敊", e);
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
/*    */   public Long save(InjuryEgressHospitalizeDTO ehDTO) throws AppException {
/* 58 */     Long aaz002 = null;
/* 59 */     Long aaz308 = null;
/* 60 */     InjuryEgressHospitalizeBS eBS = new InjuryEgressHospitalizeBS();
/* 61 */     if (ehDTO.getFlag().equals("2")) {
/* 62 */       eBS.goBack(ehDTO);
/*    */     } else {
/* 64 */       BusinessLogDTO logDto = new BusinessLogDTO();
/* 65 */       logDto.setAaa121("L10028");
/*    */       try {
/* 67 */         aaz002 = BusinessLogBS.initializeBusLog("L10028", "2");
/* 68 */         aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "LC16");
/* 69 */       } catch (Exception e) {
/* 70 */         throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */       } 
/*    */       
/* 73 */       ehDTO.setAaz002(aaz002);
/* 74 */       ehDTO.setAaz308(aaz308);
/* 75 */       ehDTO.setAae002((new SysCal()).getOpym());
/* 76 */       ehDTO.setAae030(DateUtil.strDateToNum(ehDTO.getAae030s()));
/* 77 */       if (ehDTO.getAae031s() != null && !ehDTO.getAae031s().equals("")) {
/* 78 */         ehDTO.setAae031(DateUtil.strDateToNum(ehDTO.getAae031s()));
/*    */       }
/*    */       
/* 81 */       eBS.setDto(ehDTO);
/* 82 */       eBS.save();
/*    */     } 
/* 84 */     AuditManager.addAudit(aaz002);
/* 85 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<?> queryInfo(Long aac001, Long aaz127) throws AppException, SQLException {
/* 95 */     InjuryEgressHospitalizeBS bs = new InjuryEgressHospitalizeBS();
/* 96 */     return bs.queryInfo(aac001, aaz127);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\injuryegresshospitalize\InjuryEgressHospitalizeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
