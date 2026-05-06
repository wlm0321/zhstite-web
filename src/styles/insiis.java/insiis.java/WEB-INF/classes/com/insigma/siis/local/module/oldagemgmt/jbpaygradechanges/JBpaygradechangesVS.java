/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbpaygradechanges;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.oldage.bs.JBpaygradechangesBS;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbpaygradechanges.JBpaygradechangesDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JBpaygradechangesVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<PersonInsuranceDTO> getPersonReg(Long aac001) throws AppException {
/*  64 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  65 */     return bs.getPeopleQTInsureInfo(aac001);
/*     */   }
/*     */   public String getPersonhk(Long aac001) throws AppException {
/*  68 */     JBpaygradechangesBS bs = new JBpaygradechangesBS();
/*  69 */     return bs.findPersonHK(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ab01 checkaaz001_bzd(Long aaz001) throws AppException {
/*  78 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  79 */     return bs.checkaaz001(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<UnitsInsureDTO> getJBUnits(Long aaz001, String eac066) throws AppException {
/*  89 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  90 */     SysCal syscal = new SysCal();
/*  91 */     Long aae035 = syscal.getOpym();
/*  92 */     List<UnitsInsureDTO> unitList = bs.findUnitsJB(aaz001, eac066, aae035);
/*  93 */     List<UnitsInsureDTO> unitInsureList = new ArrayList<UnitsInsureDTO>();
/*  94 */     for (int i = 0; i < unitList.size(); i++) {
/*  95 */       UnitsInsureDTO dto = new UnitsInsureDTO();
/*  96 */       if (((UnitsInsureDTO)unitList.get(i)).getAae140().equals("12") || ((UnitsInsureDTO)unitList.get(i)).getAae140().equals("17")) {
/*  97 */         CopyIgnoreProperty.copy(unitList.get(i), dto);
/*  98 */         unitInsureList.add(dto);
/*     */       } 
/*     */     } 
/* 101 */     return unitInsureList;
/*     */   }
/*     */   
/*     */   public Long save(JBpaygradechangesDTO dto) throws AppException {
/* 105 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 106 */     logDto.setAaa121(dto.getAaa121());
/* 107 */     Long aaz002 = null;
/*     */     try {
/* 109 */       aaz002 = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 110 */     } catch (Exception e) {
/* 111 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 113 */     dto.setAaz002(aaz002);
/* 114 */     JBpaygradechangesBS bs = new JBpaygradechangesBS();
/* 115 */     bs.save(dto);
/*     */ 
/*     */     
/* 118 */     int high = bs.updateICN10(Long.valueOf(dto.getAac001()));
/*     */     
/* 120 */     AuditManager.addAudit(aaz002);
/*     */ 
/*     */     
/* 123 */     Long code = Long.valueOf(0L);
/* 124 */     if (high > 0) {
/* 125 */       String type = bs.getPersonType(Long.valueOf(dto.getAac001()));
/* 126 */       if (type != null)
/*     */       {
/* 128 */         if (type.equals("C") || type.equals("G")) {
/* 129 */           code = Long.valueOf(20120704L);
/* 130 */         } else if (type.equals("E") || type.equals("F") || type.equals("H")) {
/* 131 */           code = Long.valueOf(20120705L);
/*     */         } 
/*     */       }
/*     */     } 
/* 135 */     return code;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 154 */     JBpaygradechangesBS bs = new JBpaygradechangesBS();
/* 155 */     bs.audit(aaz002);
/* 156 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAab001(Long aaz001) throws AppException {
/* 163 */     JBpaygradechangesBS bs = new JBpaygradechangesBS();
/* 164 */     return bs.getAab001(aaz001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbpaygradechanges\JBpaygradechangesVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
