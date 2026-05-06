/*     */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.civilmedreimbursed;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.entity.Aa10;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.CivilMedReimbursedBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDataTypeDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.oldinforeg.OldInfoRegFormDTO;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.civilmedreimbursed.CivilMedReimbursedDTO;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CivilMedReimbursedVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<Aa10> getUserAreaList(String userid) throws AppException {
/*  31 */     return (new CivilMedReimbursedBS()).takeUserAreaList(userid);
/*     */   }
/*     */   
/*     */   public List<Aa10> getElements(String aaa100, String aaa105) throws AppException {
/*  35 */     return (new CivilMedReimbursedBS()).takeElements(aaa100, aaa105);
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
/*  48 */     HK25DTO dto = new HK25DTO();
/*  49 */     dto.setAac001(aac001);
/*  50 */     return (new CivilUtil()).takeHK20(dto, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CivilMedReimbursedDTO> takePerson(String filter) throws AppException {
/*  60 */     return (new CivilMedReimbursedBS()).takePerson(filter);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BatchAdjustDataTypeDTO queryCodeType(String eae003, String field) throws AppException {
/*  70 */     BatchAdjustDataTypeDTO dataTypeDTO = new BatchAdjustDataTypeDTO();
/*  71 */     dataTypeDTO.setEae003(eae003);
/*  72 */     dataTypeDTO.setEae015(field);
/*     */     
/*  74 */     BatchAdjustBS batchAdjustBS = new BatchAdjustBS();
/*  75 */     return batchAdjustBS.loadDataType(dataTypeDTO);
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
/*  86 */     BatchAdjustBS batchAdjustBS = new BatchAdjustBS();
/*     */     
/*  88 */     BatchAdjustDataTypeDTO dataTypeDTO = new BatchAdjustDataTypeDTO();
/*  89 */     dataTypeDTO.setEae003(batchAdjustDTO.getEae003());
/*     */     
/*  91 */     JSONArray jList = JSONArray.fromObject(batchAdjustDTO.getListData());
/*     */     
/*  93 */     if (jList.size() == 0) {
/*  94 */       return "";
/*     */     }
/*     */     
/*  97 */     StringBuffer sb = new StringBuffer();
/*     */     
/*  99 */     sb.append("(");
/*     */     
/* 101 */     for (int i = 0; i < jList.size(); i++) {
/* 102 */       JSONObject jObj = jList.getJSONObject(i);
/*     */       
/* 104 */       sb.append(" ");
/* 105 */       sb.append(jObj.getString("lbrackrt"));
/*     */       
/* 107 */       sb.append(" ");
/* 108 */       sb.append(jObj.getString("field"));
/*     */       
/* 110 */       sb.append(" ");
/* 111 */       sb.append(jObj.getString("operator"));
/*     */       
/* 113 */       String field = jObj.getString("field");
/* 114 */       if (field != null && !field.trim().equals("")) {
/* 115 */         dataTypeDTO.setEae015(jObj.getString("field"));
/* 116 */         dataTypeDTO = batchAdjustBS.loadDataType(dataTypeDTO);
/*     */         
/* 118 */         if (dataTypeDTO.getEae032().equals("1")) {
/* 119 */           sb.append(" '");
/* 120 */           sb.append(jObj.getString("value"));
/* 121 */           sb.append("'");
/* 122 */         } else if (dataTypeDTO.getEae032().equals("3")) {
/* 123 */           sb.append(" to_date('");
/* 124 */           sb.append(jObj.getString("value"));
/* 125 */           sb.append("','yyyymmdd')");
/*     */         } else {
/* 127 */           sb.append(" ");
/* 128 */           sb.append(jObj.getString("value"));
/*     */         } 
/*     */       } 
/*     */       
/* 132 */       sb.append(" ");
/* 133 */       sb.append(jObj.getString("rbracket"));
/*     */ 
/*     */       
/* 136 */       if (i < jList.size() - 1) {
/* 137 */         sb.append(" ");
/* 138 */         sb.append(jObj.getString("logic"));
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 143 */     sb.append(")");
/*     */     
/* 145 */     return sb.toString();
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
/* 156 */     OldInfoRegFormDTO dto = new OldInfoRegFormDTO();
/* 157 */     HBSession session = HBUtil.getHBSession();
/* 158 */     List<Object[]> it = session.createSQLQuery(sql).list();
/* 159 */     if (it != null && it.size() > 0) {
/* 160 */       Object[] obj = it.get(0);
/* 161 */       if (obj != null) {
/* 162 */         dto.setHkc014(obj[0].toString());
/* 163 */         dto.setHkc176(new Long(obj[1].toString()));
/* 164 */         dto.setHkc077(new Double(obj[2].toString()));
/*     */       } 
/*     */     } 
/* 167 */     return dto;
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
/* 178 */     return (new CivilMedReimbursedBS()).checkFamilyInfo(hkc001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CivilMedReimbursedDTO takeMedExpenses(CivilMedReimbursedDTO dto) throws AppException {
/* 188 */     return (new CivilMedReimbursedBS()).takeMedExpenses(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(CivilMedReimbursedDTO saveDTO) throws AppException {
/* 194 */     CivilMedReimbursedBS bs = new CivilMedReimbursedBS();
/* 195 */     Long aaz002 = BusinessLogBS.initializeBusLog("N20019", "1");
/* 196 */     bs.setAaz002(aaz002);
/* 197 */     bs.save(saveDTO);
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
/* 225 */     AuditManager.addAudit(aaz002);
/*     */ 
/*     */     
/* 228 */     return aaz002;
/*     */   }
/*     */   
/*     */   public void audit(Long businessID) throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\civilmedreimbursed\CivilMedReimbursedVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
