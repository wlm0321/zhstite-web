/*     */ package WEB.com.insigma.siis.local.module.civilmgmt.batchadjust;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDataTypeDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.batchadjust.BatchAdjustFormDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.oldinforeg.OldInfoRegFormDTO;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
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
/*     */ 
/*     */ 
/*     */ public class BatchAdjustVS
/*     */   extends VSSupport
/*     */ {
/*     */   public OldInfoRegFormDTO calc(String sql) throws AppException {
/*  36 */     OldInfoRegFormDTO dto = new OldInfoRegFormDTO();
/*  37 */     HBSession session = HBUtil.getHBSession();
/*  38 */     List<Object[]> it = session.createSQLQuery(sql).list();
/*  39 */     if (it != null && it.size() > 0) {
/*  40 */       Object[] obj = it.get(0);
/*  41 */       if (obj != null) {
/*  42 */         dto.setHkc014(obj[0].toString());
/*  43 */         dto.setHkc176(new Long(obj[1].toString()));
/*  44 */         dto.setHkc077(new Double(obj[2].toString()));
/*     */       } 
/*     */     } 
/*  47 */     return dto;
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
/*     */   public void save(BatchAdjustFormDTO dto) throws AppException {
/* 142 */     HBSession sess = HBUtil.getHBSession();
/* 143 */     if (dto.getEae003().equals("80")) {
/* 144 */       dto.setAaz002(BusinessLogBS.initializeBusLog("H00035", "2"));
/*     */     } else {
/* 146 */       dto.setAaz002(BusinessLogBS.initializeBusLog("H00036", "2"));
/*     */     } 
/* 148 */     dto.setAaz308(BusinessLogBS.initializeBusEvent(dto.getAaz002(), "ACE2"));
/*     */     
/* 150 */     Connection conn = sess.connection();
/*     */     try {
/* 152 */       CallableStatement proc = conn.prepareCall("{ call Sbp_Mz.P_Save(?,?,?,?,?,?,?,?,?,?,?,?) }");
/* 153 */       proc.setLong(1, dto.getAaz002().longValue());
/*     */       
/* 155 */       proc.setLong(2, dto.getAaz308().longValue());
/* 156 */       proc.setString(3, (dto.getFilter() == null) ? "" : dto.getFilter());
/* 157 */       proc.setLong(4, dto.getHkc077().longValue());
/* 158 */       proc.setDouble(5, dto.getHkc176().doubleValue());
/* 159 */       proc.setString(6, dto.getEae029());
/* 160 */       proc.setString(7, dto.getAaa036());
/* 161 */       proc.setLong(8, dto.getAae041().longValue());
/* 162 */       proc.setLong(9, dto.getAae042().longValue());
/* 163 */       proc.setString(10, dto.getEae003());
/* 164 */       proc.setDouble(11, dto.getEae030().doubleValue());
/* 165 */       proc.setString(12, dto.getEae060());
/* 166 */       proc.execute();
/* 167 */       if (proc != null) {
/* 168 */         proc.close();
/*     */       }
/* 170 */     } catch (Exception e) {
/* 171 */       e.printStackTrace();
/* 172 */       throw new AppException(e.toString());
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\batchadjust\BatchAdjustVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
