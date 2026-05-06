/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.batchAdjustAged;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustAgedBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDataTypeDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustQueryDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustSaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitBatchAdjustItemDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.batchAdjustAged.BatchAdjustAgedFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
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
/*     */ 
/*     */ public class BatchAdjustAgedVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BatchAdjustDataTypeDTO queryCodeType(String eae003, String field) throws AppException {
/*  43 */     BatchAdjustDataTypeDTO dataTypeDTO = new BatchAdjustDataTypeDTO();
/*  44 */     dataTypeDTO.setEae003(eae003);
/*  45 */     dataTypeDTO.setEae015(field);
/*     */     
/*  47 */     BatchAdjustBS batchAdjustBS = new BatchAdjustBS();
/*  48 */     return batchAdjustBS.loadDataType(dataTypeDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PageQueryData intelligentSearchOrgInfo(int start, int limit) throws AppException {
/*  59 */     SearchDTO searchDTO = new SearchDTO();
/*  60 */     searchDTO.setStart(start);
/*  61 */     searchDTO.setLimit(limit);
/*     */     
/*  63 */     PageQueryData data = (new BatchAdjustBS()).intelligentSearchOrgInfo(searchDTO);
/*     */     
/*  65 */     JSONArray jList = JSONArray.fromObject(data.getData());
/*  66 */     JSONArray jList_new = new JSONArray();
/*     */     
/*  68 */     BatchAdjustDTO dto = null;
/*     */     
/*  70 */     for (int i = 0; i < jList.size(); i++) {
/*  71 */       JSONObject jObj = jList.getJSONObject(i);
/*  72 */       dto = new BatchAdjustDTO();
/*  73 */       dto.setEae022(Long.valueOf(jObj.getLong("eae022")));
/*  74 */       dto.setEae023(jObj.getString("eae023"));
/*  75 */       dto.setEae024(jObj.getString("eae024"));
/*  76 */       String eae025 = (String)jObj.get("eae025");
/*  77 */       dto.setEae025s(eae025.substring(0, 10));
/*  78 */       jList_new.add(i, dto);
/*     */     } 
/*     */     
/*  81 */     data.setData(jList_new);
/*     */     
/*  83 */     return data;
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
/*     */   public BatchAdjustDTO loadPolicy(Long eae022) throws AppException {
/*  95 */     BatchAdjustDTO dto = new BatchAdjustDTO();
/*  96 */     dto.setEae022(eae022);
/*     */     
/*  98 */     BatchAdjustBS batchAdjustBS = new BatchAdjustBS();
/*  99 */     dto = batchAdjustBS.loadPolicy(dto);
/*     */     
/* 101 */     return dto;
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
/*     */   public List<BenefitItemDTO> loadAllBenefitItem(BenefitItemDTO benefitItemDTO) throws AppException {
/* 113 */     BatchAdjustBS batchAdjustBS = new BatchAdjustBS();
/* 114 */     return batchAdjustBS.loadAllBenefitItem(benefitItemDTO);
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
/* 125 */     BatchAdjustBS batchAdjustBS = new BatchAdjustBS();
/*     */     
/* 127 */     BatchAdjustDataTypeDTO dataTypeDTO = new BatchAdjustDataTypeDTO();
/* 128 */     dataTypeDTO.setEae003(batchAdjustDTO.getEae003());
/*     */     
/* 130 */     JSONArray jList = JSONArray.fromObject(batchAdjustDTO.getListData());
/*     */     
/* 132 */     if (jList.size() == 0) {
/* 133 */       return "";
/*     */     }
/*     */     
/* 136 */     StringBuffer sb = new StringBuffer();
/*     */     
/* 138 */     sb.append("(");
/*     */     
/* 140 */     for (int i = 0; i < jList.size(); i++) {
/* 141 */       JSONObject jObj = jList.getJSONObject(i);
/*     */       
/* 143 */       sb.append(" ");
/* 144 */       sb.append(jObj.getString("lbrackrt"));
/*     */       
/* 146 */       sb.append(" ");
/* 147 */       sb.append(jObj.getString("field"));
/*     */       
/* 149 */       sb.append(" ");
/* 150 */       sb.append(jObj.getString("operator"));
/*     */       
/* 152 */       String field = jObj.getString("field");
/* 153 */       if (field != null && !field.trim().equals("")) {
/* 154 */         dataTypeDTO.setEae015(jObj.getString("field"));
/* 155 */         dataTypeDTO = batchAdjustBS.loadDataType(dataTypeDTO);
/*     */         
/* 157 */         if (dataTypeDTO.getEae032().equals("1")) {
/* 158 */           sb.append(" '");
/* 159 */           sb.append(jObj.getString("value"));
/* 160 */           sb.append("'");
/* 161 */         } else if (dataTypeDTO.getEae032().equals("3")) {
/* 162 */           sb.append(" to_date('");
/* 163 */           sb.append(jObj.getString("value"));
/* 164 */           sb.append("','yyyymmdd')");
/*     */         } else {
/* 166 */           sb.append(" ");
/* 167 */           sb.append(jObj.getString("value"));
/*     */         } 
/*     */       } 
/*     */       
/* 171 */       sb.append(" ");
/* 172 */       sb.append(jObj.getString("rbracket"));
/*     */ 
/*     */       
/* 175 */       if (i < jList.size() - 1) {
/* 176 */         sb.append(" ");
/* 177 */         sb.append(jObj.getString("logic"));
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 182 */     sb.append(")");
/*     */     
/* 184 */     return sb.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   private static BatchAdjustQueryDTO getSignFromString(String str, int postion) throws AppException {
/* 189 */     BatchAdjustQueryDTO dto = new BatchAdjustQueryDTO();
/*     */     
/* 191 */     int pos1 = str.indexOf("ac61.a", postion);
/* 192 */     int pos2 = str.indexOf("tz", postion + 1);
/*     */ 
/*     */     
/* 195 */     if (pos1 >= 0 && pos2 >= 0 && pos2 > pos1) {
/* 196 */       String sign = str.substring(pos1 + 6, pos2);
/* 197 */       dto.setStr(sign);
/* 198 */       dto.setPos(pos2);
/*     */     } 
/* 200 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PageQueryData intelligentSearchPersonInfo(String eae003, String eae029, String aae041, String aae042, int start, int limit) throws AppException {
/* 211 */     SysCal syscal = new SysCal();
/*     */ 
/*     */ 
/*     */     
/* 215 */     StringBuffer sb = new StringBuffer();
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
/* 229 */     sb.append("select ac01.aac001,ac60.aaz001,ac01.eac001,ac01.aac003,ac01.aac004,ac01.aae135,ac01.aac007,ac61.txgz aae019,nvl(ac61.eac046,0) eac046,nvl((select aac156 from ac10 where aac001=ac01.aac001 and aac155='ZFY100'),0) zfy100,ac60.eae007,nvl((ac61.eac046 * nvl((select aac156 from ac10 where aac001=ac01.aac001 and aac155='ZFY100'),0)),0)  eae034, ab01.aab001,ae10.aab004 from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10,(select c.aac001,c.eae003,sum(a.aae019) txgz,sum(a.aae019) eac046");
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
/* 249 */     if (eae003.equals("11")) {
/* 250 */       sb.append(" from Ac61 a,aa17 b,ac60 c where a.aaa036 in ('111806','111807') and a.aaa036=b.aaa036 and a.aac001=c.aac001 and b.eae003=c.eae003 and c.eae003='" + eae003 + "' and " + aae041 + ">=a.aae041 and (" + aae042 + "<=a.aae042 or a.aae042 is null) group by c.aac001,c.eae003) ac61,");
/* 251 */       sb.append("Ic10 ic10 where ");
/* 252 */       sb.append("ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and ic10.aae140='");
/* 253 */       sb.append(eae003);
/* 254 */       sb.append("' and ic10.aic161 like '1_' ");
/* 255 */       sb.append(" and ac60.eae003='");
/* 256 */       sb.append(eae003);
/* 257 */       sb.append("' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 ");
/* 258 */     } else if (eae003.equals("10")) {
/* 259 */       sb.append(" from Ac61 a,aa17 b,ac60 c where a.aaa036 in ('103109', '103110','103111') and a.aaa036=b.aaa036 and a.aac001=c.aac001 and b.eae003=c.eae003 and c.eae003='" + eae003 + "' and " + aae041 + ">=a.aae041 and (" + aae042 + "<=a.aae042 or a.aae042 is null) group by c.aac001,c.eae003) ac61,");
/* 260 */       sb.append("Ic10 ic10,Ab03 ab03 where ");
/* 261 */       sb.append("ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and ic10.aae140='");
/* 262 */       sb.append(eae003);
/* 263 */       sb.append("' and ic10.aic161 like '1_' ");
/* 264 */       sb.append(" and ac60.eae003='");
/* 265 */       sb.append(eae003);
/* 266 */       sb.append("' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 and ab01.aaz001=ab03.aaz001 and ab03.aaz312='AAA111' ");
/*     */     } 
/* 268 */     sb.append(" order by ab01.aab001,ac01.eac001");
/*     */     
/* 270 */     System.out.println("绗﹀悎鏉′欢鐨勪汉鍛樻悳绱? " + sb.toString());
/*     */     
/* 272 */     SearchDTO searchDTO = new SearchDTO();
/* 273 */     searchDTO.setSearchText(sb.toString());
/* 274 */     searchDTO.setStart(start);
/* 275 */     searchDTO.setLimit(limit);
/*     */     
/* 277 */     PageQueryData data = (new BatchAdjustBS()).intelligentSearchPersonInfo(searchDTO);
/*     */     
/* 279 */     return data;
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
/*     */   public void save(BatchAdjustAgedFormDTO batchAdjustAgedFormDTO) throws AppException {
/* 293 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10015", "2");
/*     */     
/* 295 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACE2");
/*     */ 
/*     */     
/* 298 */     SysCal syscal = new SysCal();
/*     */     
/* 300 */     BatchAdjustSaveDTO batchAdjustSaveDTO = new BatchAdjustSaveDTO();
/* 301 */     BeanUtil.propertyCopy(batchAdjustAgedFormDTO, batchAdjustSaveDTO);
/* 302 */     batchAdjustSaveDTO.setAae002(syscal.getPyym());
/* 303 */     batchAdjustSaveDTO.setAaz002(aaz002);
/* 304 */     batchAdjustSaveDTO.setAaz308(aaz308);
/*     */     
/* 306 */     BatchAdjustAgedBS batchAdjustAgedBS = new BatchAdjustAgedBS();
/* 307 */     batchAdjustAgedBS.setBatchAdjustSaveDTO(batchAdjustSaveDTO);
/*     */ 
/*     */ 
/*     */     
/* 311 */     List<BenefitBatchAdjustItemDTO> items = new ArrayList<BenefitBatchAdjustItemDTO>();
/* 312 */     JSONArray jList = JSONArray.fromObject(batchAdjustAgedFormDTO.getItemsData());
/*     */     
/* 314 */     for (int i = 0; i < jList.size(); i++) {
/* 315 */       JSONObject jObj = jList.getJSONObject(i);
/* 316 */       BenefitBatchAdjustItemDTO dto = new BenefitBatchAdjustItemDTO();
/* 317 */       dto.setAaz308(aaz308);
/* 318 */       dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 319 */       dto.setEae034(Double.valueOf(jObj.getDouble("eae034")));
/* 320 */       items.add(dto);
/*     */     } 
/*     */     
/* 323 */     batchAdjustAgedBS.setItems(items);
/* 324 */     batchAdjustAgedBS.save();
/* 325 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 338 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\batchAdjustAged\BatchAdjustAgedVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
