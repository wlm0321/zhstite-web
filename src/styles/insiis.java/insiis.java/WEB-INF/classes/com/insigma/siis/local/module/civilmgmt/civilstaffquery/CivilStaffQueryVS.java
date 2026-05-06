/*     */ package WEB.com.insigma.siis.local.module.civilmgmt.civilstaffquery;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.entity.Aa10;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.civilstaffquery.CivilStaffQueryBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDataTypeDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.civilstaffquery.CivilStaffQueryDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.oldinforeg.OldInfoRegFormDTO;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ public class CivilStaffQueryVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<Aa10> getUserAreaList(String userid) throws AppException {
/*  25 */     return (new CivilStaffQueryBS()).takeUserAreaList(userid);
/*     */   }
/*     */   
/*     */   public List<Aa10> getElements(String aaa100, String aaa105) throws AppException {
/*  29 */     return (new CivilStaffQueryBS()).takeElements(aaa100, aaa105);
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
/*  42 */     HK25DTO dto = new HK25DTO();
/*  43 */     dto.setAac001(aac001);
/*  44 */     return (new CivilUtil()).takeHK20(dto, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CivilStaffQueryDTO> takePerson(String filter) throws AppException {
/*  54 */     return (new CivilStaffQueryBS()).takePerson(filter);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BatchAdjustDataTypeDTO queryCodeType(String eae003, String field) throws AppException {
/*  64 */     BatchAdjustDataTypeDTO dataTypeDTO = new BatchAdjustDataTypeDTO();
/*  65 */     dataTypeDTO.setEae003(eae003);
/*  66 */     dataTypeDTO.setEae015(field);
/*     */     
/*  68 */     BatchAdjustBS batchAdjustBS = new BatchAdjustBS();
/*  69 */     return batchAdjustBS.loadDataType(dataTypeDTO);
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
/*  80 */     BatchAdjustBS batchAdjustBS = new BatchAdjustBS();
/*     */     
/*  82 */     BatchAdjustDataTypeDTO dataTypeDTO = new BatchAdjustDataTypeDTO();
/*  83 */     dataTypeDTO.setEae003(batchAdjustDTO.getEae003());
/*     */     
/*  85 */     JSONArray jList = JSONArray.fromObject(batchAdjustDTO.getListData());
/*     */     
/*  87 */     if (jList.size() == 0) {
/*  88 */       return "";
/*     */     }
/*     */     
/*  91 */     StringBuffer sb = new StringBuffer();
/*     */     
/*  93 */     sb.append("(");
/*     */     
/*  95 */     for (int i = 0; i < jList.size(); i++) {
/*  96 */       JSONObject jObj = jList.getJSONObject(i);
/*     */       
/*  98 */       sb.append(" ");
/*  99 */       sb.append(jObj.getString("lbrackrt"));
/*     */       
/* 101 */       sb.append(" ");
/* 102 */       sb.append(jObj.getString("field"));
/*     */       
/* 104 */       sb.append(" ");
/* 105 */       sb.append(jObj.getString("operator"));
/*     */       
/* 107 */       String field = jObj.getString("field");
/* 108 */       if (field != null && !field.trim().equals("")) {
/* 109 */         dataTypeDTO.setEae015(jObj.getString("field"));
/* 110 */         dataTypeDTO = batchAdjustBS.loadDataType(dataTypeDTO);
/*     */         
/* 112 */         if (dataTypeDTO.getEae032().equals("1")) {
/* 113 */           sb.append(" '");
/* 114 */           sb.append(jObj.getString("value"));
/* 115 */           sb.append("'");
/* 116 */         } else if (dataTypeDTO.getEae032().equals("3")) {
/* 117 */           sb.append(" to_date('");
/* 118 */           sb.append(jObj.getString("value"));
/* 119 */           sb.append("','yyyymmdd')");
/*     */         } else {
/* 121 */           sb.append(" ");
/* 122 */           sb.append(jObj.getString("value"));
/*     */         } 
/*     */       } 
/*     */       
/* 126 */       sb.append(" ");
/* 127 */       sb.append(jObj.getString("rbracket"));
/*     */ 
/*     */       
/* 130 */       if (i < jList.size() - 1) {
/* 131 */         sb.append(" ");
/* 132 */         sb.append(jObj.getString("logic"));
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 137 */     sb.append(")");
/*     */     
/* 139 */     return sb.toString();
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
/* 150 */     OldInfoRegFormDTO dto = new OldInfoRegFormDTO();
/* 151 */     HBSession session = HBUtil.getHBSession();
/* 152 */     List<Object[]> it = session.createSQLQuery(sql).list();
/* 153 */     if (it != null && it.size() > 0) {
/* 154 */       Object[] obj = it.get(0);
/* 155 */       if (obj != null) {
/* 156 */         dto.setHkc014(obj[0].toString());
/* 157 */         dto.setHkc176(new Long(obj[1].toString()));
/* 158 */         dto.setHkc077(new Double(obj[2].toString()));
/*     */       } 
/*     */     } 
/* 161 */     return dto;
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
/* 172 */     return (new CivilStaffQueryBS()).checkFamilyInfo(hkc001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\civilstaffquery\CivilStaffQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
