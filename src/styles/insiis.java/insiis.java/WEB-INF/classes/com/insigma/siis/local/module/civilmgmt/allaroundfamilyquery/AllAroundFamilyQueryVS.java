/*     */ package WEB.com.insigma.siis.local.module.civilmgmt.allaroundfamilyquery;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.allaroundquery.AllAroundQueryBS;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDataTypeDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.allaroundquery.AllAroundQueryDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.oldinforeg.OldInfoRegFormDTO;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class AllAroundFamilyQueryVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<HK25DTO> takeHK25(Long aac001) throws AppException {
/*  35 */     HK25DTO dto = new HK25DTO();
/*  36 */     dto.setAac001(aac001);
/*  37 */     return (new CivilUtil()).takeHK20(dto, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<AllAroundQueryDTO> takePerson(String filter) throws AppException {
/*  47 */     return (new AllAroundQueryBS()).takePerson(filter);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BatchAdjustDataTypeDTO queryCodeType(String eae003, String field) throws AppException {
/*  57 */     BatchAdjustDataTypeDTO dataTypeDTO = new BatchAdjustDataTypeDTO();
/*  58 */     dataTypeDTO.setEae003(eae003);
/*  59 */     dataTypeDTO.setEae015(field);
/*     */     
/*  61 */     BatchAdjustBS batchAdjustBS = new BatchAdjustBS();
/*  62 */     return batchAdjustBS.loadDataType(dataTypeDTO);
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
/*  73 */     BatchAdjustBS batchAdjustBS = new BatchAdjustBS();
/*     */     
/*  75 */     BatchAdjustDataTypeDTO dataTypeDTO = new BatchAdjustDataTypeDTO();
/*  76 */     dataTypeDTO.setEae003(batchAdjustDTO.getEae003());
/*     */     
/*  78 */     JSONArray jList = JSONArray.fromObject(batchAdjustDTO.getListData());
/*     */     
/*  80 */     if (jList.size() == 0) {
/*  81 */       return "";
/*     */     }
/*     */     
/*  84 */     StringBuffer sb = new StringBuffer();
/*     */     
/*  86 */     sb.append("(");
/*     */     
/*  88 */     for (int i = 0; i < jList.size(); i++) {
/*  89 */       JSONObject jObj = jList.getJSONObject(i);
/*     */       
/*  91 */       sb.append(" ");
/*  92 */       sb.append(jObj.getString("lbrackrt"));
/*     */       
/*  94 */       sb.append(" ");
/*  95 */       sb.append(jObj.getString("field"));
/*     */       
/*  97 */       sb.append(" ");
/*  98 */       sb.append(jObj.getString("operator"));
/*     */       
/* 100 */       String field = jObj.getString("field");
/* 101 */       if (field != null && !field.trim().equals("")) {
/* 102 */         dataTypeDTO.setEae015(jObj.getString("field"));
/* 103 */         dataTypeDTO = batchAdjustBS.loadDataType(dataTypeDTO);
/*     */         
/* 105 */         if (dataTypeDTO.getEae032().equals("1")) {
/* 106 */           sb.append(" '");
/* 107 */           sb.append(jObj.getString("value"));
/* 108 */           sb.append("'");
/* 109 */         } else if (dataTypeDTO.getEae032().equals("3")) {
/* 110 */           sb.append(" to_date('");
/* 111 */           sb.append(jObj.getString("value"));
/* 112 */           sb.append("','yyyymmdd')");
/*     */         } else {
/* 114 */           sb.append(" ");
/* 115 */           sb.append(jObj.getString("value"));
/*     */         } 
/*     */       } 
/*     */       
/* 119 */       sb.append(" ");
/* 120 */       sb.append(jObj.getString("rbracket"));
/*     */ 
/*     */       
/* 123 */       if (i < jList.size() - 1) {
/* 124 */         sb.append(" ");
/* 125 */         sb.append(jObj.getString("logic"));
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 130 */     sb.append(")");
/*     */     
/* 132 */     return sb.toString();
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
/* 143 */     OldInfoRegFormDTO dto = new OldInfoRegFormDTO();
/* 144 */     HBSession session = HBUtil.getHBSession();
/* 145 */     List<Object[]> it = session.createSQLQuery(sql).list();
/* 146 */     if (it != null && it.size() > 0) {
/* 147 */       Object[] obj = it.get(0);
/* 148 */       if (obj != null) {
/* 149 */         dto.setHkc014(obj[0].toString());
/* 150 */         dto.setHkc176(new Long(obj[1].toString()));
/* 151 */         dto.setHkc077(new Double(obj[2].toString()));
/*     */       } 
/*     */     } 
/* 154 */     return dto;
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
/* 165 */     return (new AllAroundQueryBS()).checkFamilyInfo(hkc001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\allaroundfamilyquery\AllAroundFamilyQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
