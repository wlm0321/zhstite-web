/*     */ package WEB.com.insigma.siis.local.module.civilmedical.civilmedclaimsaudit;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.entity.Aa10;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.civilmedical.civilmedclaimsaudit.CivilMedClaimsAuditBS;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.InterfaceQueryDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.districtcheck.DistrictCheckBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDataTypeDTO;
/*     */ import com.insigma.siis.local.module.civilmedical.civilmedclaimsaudit.CivilMedClaimsAuditDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.oldinforeg.OldInfoRegFormDTO;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CivilMedClaimsAuditVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<CivilMedClaimsAuditDTO> checkPerson(String aac001) throws AppException {
/*  32 */     return (new CivilMedClaimsAuditBS()).checkPerson(aac001);
/*     */   }
/*     */   
/*     */   public List<Aa10> getUserAreaList(String userid) throws AppException {
/*  36 */     return (new CivilMedClaimsAuditBS()).takeUserAreaList(userid);
/*     */   }
/*     */   
/*     */   public List<Aa10> getElements(String aaa100, String aaa105) throws AppException {
/*  40 */     return (new CivilMedClaimsAuditBS()).takeElements(aaa100, aaa105);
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
/*     */   public List<HK25DTO> takeHK25(Long aac001) throws AppException {
/*  53 */     HK25DTO dto = new HK25DTO();
/*  54 */     dto.setAac001(aac001);
/*  55 */     return (new CivilUtil()).takeHK20(dto, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CivilMedClaimsAuditDTO> takePerson(String filter) throws AppException {
/*  65 */     return (new CivilMedClaimsAuditBS()).takePerson(filter);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BatchAdjustDataTypeDTO queryCodeType(String eae003, String field) throws AppException {
/*  75 */     BatchAdjustDataTypeDTO dataTypeDTO = new BatchAdjustDataTypeDTO();
/*  76 */     dataTypeDTO.setEae003(eae003);
/*  77 */     dataTypeDTO.setEae015(field);
/*     */     
/*  79 */     BatchAdjustBS batchAdjustBS = new BatchAdjustBS();
/*  80 */     return batchAdjustBS.loadDataType(dataTypeDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String patchUpSQL(BatchAdjustDTO batchAdjustDTO) throws AppException {
/*  91 */     BatchAdjustBS batchAdjustBS = new BatchAdjustBS();
/*     */     
/*  93 */     BatchAdjustDataTypeDTO dataTypeDTO = new BatchAdjustDataTypeDTO();
/*  94 */     dataTypeDTO.setEae003(batchAdjustDTO.getEae003());
/*     */     
/*  96 */     JSONArray jList = JSONArray.fromObject(batchAdjustDTO.getListData());
/*     */     
/*  98 */     if (jList.size() == 0) {
/*  99 */       return "";
/*     */     }
/*     */     
/* 102 */     StringBuffer sb = new StringBuffer();
/*     */     
/* 104 */     sb.append("(");
/*     */     
/* 106 */     for (int i = 0; i < jList.size(); i++) {
/* 107 */       JSONObject jObj = jList.getJSONObject(i);
/*     */       
/* 109 */       sb.append(" ");
/* 110 */       sb.append(jObj.getString("lbrackrt"));
/*     */       
/* 112 */       sb.append(" ");
/* 113 */       sb.append(jObj.getString("field"));
/*     */       
/* 115 */       sb.append(" ");
/* 116 */       sb.append(jObj.getString("operator"));
/*     */       
/* 118 */       String field = jObj.getString("field");
/* 119 */       if (field != null && !field.trim().equals("")) {
/* 120 */         dataTypeDTO.setEae015(jObj.getString("field"));
/* 121 */         dataTypeDTO = batchAdjustBS.loadDataType(dataTypeDTO);
/*     */         
/* 123 */         if (dataTypeDTO.getEae032().equals("1")) {
/* 124 */           sb.append(" '");
/* 125 */           sb.append(jObj.getString("value"));
/* 126 */           sb.append("'");
/* 127 */         } else if (dataTypeDTO.getEae032().equals("3")) {
/* 128 */           sb.append(" to_date('");
/* 129 */           sb.append(jObj.getString("value"));
/* 130 */           sb.append("','yyyymmdd')");
/*     */         } else {
/* 132 */           sb.append(" ");
/* 133 */           sb.append(jObj.getString("value"));
/*     */         } 
/*     */       } 
/*     */       
/* 137 */       sb.append(" ");
/* 138 */       sb.append(jObj.getString("rbracket"));
/*     */ 
/*     */       
/* 141 */       if (i < jList.size() - 1) {
/* 142 */         sb.append(" ");
/* 143 */         sb.append(jObj.getString("logic"));
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 148 */     sb.append(")");
/*     */     
/* 150 */     return sb.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OldInfoRegFormDTO calc(String sql) throws AppException {
/* 161 */     OldInfoRegFormDTO dto = new OldInfoRegFormDTO();
/* 162 */     HBSession session = HBUtil.getHBSession();
/* 163 */     List<Object[]> it = session.createSQLQuery(sql).list();
/* 164 */     if (it != null && it.size() > 0) {
/* 165 */       Object[] obj = it.get(0);
/* 166 */       if (obj != null) {
/* 167 */         dto.setHkc014(obj[0].toString());
/* 168 */         dto.setHkc176(new Long(obj[1].toString()));
/* 169 */         dto.setHkc077(new Double(obj[2].toString()));
/*     */       } 
/*     */     } 
/* 172 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AlterInfoDTO checkFamilyInfo(Long hkc001) throws AppException {
/* 183 */     return (new CivilMedClaimsAuditBS()).checkFamilyInfo(hkc001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CivilMedClaimsAuditDTO takeMedExpenses(CivilMedClaimsAuditDTO dto) throws AppException {
/* 193 */     return (new CivilMedClaimsAuditBS()).takeMedExpenses(dto);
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
/*     */   public AlterInfoDTO takeInfo(InterfaceQueryDTO dto) throws AppException {
/* 243 */     return (new DistrictCheckBS()).takeInfo(dto);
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
/*     */   public void save(CivilMedClaimsAuditDTO dto) throws AppException {
/* 255 */     Long aaz002 = BusinessLogBS.initializeBusLog("H50002", "2");
/* 256 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "HC25");
/* 257 */     dto.setAaz002(aaz002);
/* 258 */     dto.setHkc037((new CivilUtil()).takeUserArea());
/*     */     
/* 260 */     (new CivilMedClaimsAuditBS()).save(dto);
/* 261 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 271 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 279 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmedical\civilmedclaimsaudit\CivilMedClaimsAuditVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
