/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.batchadjust;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDataTypeDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustQueryDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustSaveDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.batchadjust.BatchAdjustFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class BatchAdjustVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BatchAdjustDataTypeDTO queryCodeType(String eae003, String field) throws AppException {
/*  38 */     BatchAdjustDataTypeDTO dataTypeDTO = new BatchAdjustDataTypeDTO();
/*  39 */     dataTypeDTO.setEae003(eae003);
/*  40 */     dataTypeDTO.setEae015(field);
/*     */     
/*  42 */     BatchAdjustBS batchAdjustBS = new BatchAdjustBS();
/*  43 */     return batchAdjustBS.loadDataType(dataTypeDTO);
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
/*  54 */     SearchDTO searchDTO = new SearchDTO();
/*  55 */     searchDTO.setStart(start);
/*  56 */     searchDTO.setLimit(limit);
/*     */     
/*  58 */     PageQueryData data = (new BatchAdjustBS()).intelligentSearchOrgInfo(searchDTO);
/*     */     
/*  60 */     JSONArray jList = JSONArray.fromObject(data.getData());
/*  61 */     JSONArray jList_new = new JSONArray();
/*     */     
/*  63 */     BatchAdjustDTO dto = null;
/*     */     
/*  65 */     for (int i = 0; i < jList.size(); i++) {
/*  66 */       JSONObject jObj = jList.getJSONObject(i);
/*  67 */       dto = new BatchAdjustDTO();
/*  68 */       dto.setEae022(Long.valueOf(jObj.getLong("eae022")));
/*  69 */       dto.setEae023(jObj.getString("eae023"));
/*  70 */       dto.setEae024(jObj.getString("eae024"));
/*  71 */       String eae025 = (String)jObj.get("eae025");
/*  72 */       dto.setEae025s(eae025.substring(0, 10));
/*  73 */       jList_new.add(i, dto);
/*     */     } 
/*     */     
/*  76 */     data.setData(jList_new);
/*     */     
/*  78 */     return data;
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
/*  90 */     BatchAdjustDTO dto = new BatchAdjustDTO();
/*  91 */     dto.setEae022(eae022);
/*     */     
/*  93 */     BatchAdjustBS batchAdjustBS = new BatchAdjustBS();
/*  94 */     dto = batchAdjustBS.loadPolicy(dto);
/*     */     
/*  96 */     return dto;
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
/* 108 */     BatchAdjustBS batchAdjustBS = new BatchAdjustBS();
/* 109 */     return batchAdjustBS.loadAllBenefitItem(benefitItemDTO);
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
/* 120 */     BatchAdjustBS batchAdjustBS = new BatchAdjustBS();
/*     */     
/* 122 */     BatchAdjustDataTypeDTO dataTypeDTO = new BatchAdjustDataTypeDTO();
/* 123 */     dataTypeDTO.setEae003(batchAdjustDTO.getEae003());
/*     */     
/* 125 */     JSONArray jList = JSONArray.fromObject(batchAdjustDTO.getListData());
/*     */     
/* 127 */     if (jList.size() == 0) {
/* 128 */       return "";
/*     */     }
/*     */     
/* 131 */     StringBuffer sb = new StringBuffer();
/*     */     
/* 133 */     sb.append("(");
/*     */     
/* 135 */     for (int i = 0; i < jList.size(); i++) {
/* 136 */       JSONObject jObj = jList.getJSONObject(i);
/*     */       
/* 138 */       sb.append(" ");
/* 139 */       sb.append(jObj.getString("lbrackrt"));
/*     */       
/* 141 */       sb.append(" ");
/* 142 */       sb.append(jObj.getString("field"));
/*     */       
/* 144 */       sb.append(" ");
/* 145 */       sb.append(jObj.getString("operator"));
/*     */       
/* 147 */       String field = jObj.getString("field");
/* 148 */       if (field != null && !field.trim().equals("")) {
/* 149 */         dataTypeDTO.setEae015(jObj.getString("field"));
/* 150 */         dataTypeDTO = batchAdjustBS.loadDataType(dataTypeDTO);
/*     */         
/* 152 */         if (dataTypeDTO.getEae032().equals("1")) {
/* 153 */           sb.append(" '");
/* 154 */           sb.append(jObj.getString("value"));
/* 155 */           sb.append("'");
/* 156 */         } else if (dataTypeDTO.getEae032().equals("3")) {
/* 157 */           sb.append(" to_date('");
/* 158 */           sb.append(jObj.getString("value"));
/* 159 */           sb.append("','yyyymmdd')");
/*     */         } else {
/* 161 */           sb.append(" ");
/* 162 */           sb.append(jObj.getString("value"));
/*     */         } 
/*     */       } 
/*     */       
/* 166 */       sb.append(" ");
/* 167 */       sb.append(jObj.getString("rbracket"));
/*     */ 
/*     */       
/* 170 */       if (i < jList.size() - 1) {
/* 171 */         sb.append(" ");
/* 172 */         sb.append(jObj.getString("logic"));
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 177 */     sb.append(")");
/*     */     
/* 179 */     return sb.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   private static BatchAdjustQueryDTO getSignFromString(String str, int postion) throws AppException {
/* 184 */     BatchAdjustQueryDTO dto = new BatchAdjustQueryDTO();
/*     */     
/* 186 */     int pos1 = str.indexOf("ac61.a", postion);
/* 187 */     int pos2 = str.indexOf("tz", postion + 1);
/*     */ 
/*     */     
/* 190 */     if (pos1 >= 0 && pos2 >= 0 && pos2 > pos1) {
/* 191 */       String sign = str.substring(pos1 + 6, pos2);
/* 192 */       dto.setStr(sign);
/* 193 */       dto.setPos(pos2);
/*     */     } 
/* 195 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PageQueryData intelligentSearchPersonInfo(String eae003, String searchText, int start, int limit) throws AppException {
/* 206 */     SysCal syscal = new SysCal();
/*     */     
/* 208 */     int temp_date = DateUtil.addMonths(syscal.getPjym().intValue(), 1);
/*     */     
/* 210 */     StringBuffer sb = new StringBuffer();
/* 211 */     sb.append("select ac01.eac001,ac01.aac003,ac01.aac004,ac01.aaa029,ac01.aae135,ac01.aac006,ac01.aac007,ab01.aab001,ae10.aab004,ac60.eae007,ac61.txgz,ac61.tcn from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10,(select c.aac001,c.eae003,sum(a.aae019) txgz,sum(decode(b.eae005,'0',a.aae019,0)) tcn,sum(decode(b.aaa036,'101131',0,'101132',0,'101334',0,'102064',0,'102065',0,'105042',0,'101345',0,a.aae019)) yjbylj");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 217 */     BatchAdjustQueryDTO dto = getSignFromString(searchText, 0);
/* 218 */     while (dto.getStr() != null) {
/* 219 */       sb.append(",sum(decode(a.aaa036,'" + dto.getStr() + "',a.aae019,0)) a" + dto.getStr() + "tz");
/* 220 */       int pos = dto.getPos();
/* 221 */       dto = getSignFromString(searchText, pos);
/*     */     } 
/* 223 */     sb.append(" from Ac61 a,aa17 b,ac60 c where a.aaa036=b.aaa036 and a.aac001=c.aac001 and b.eae003=c.eae003 and c.eae003='" + eae003 + "' and " + temp_date + ">=a.aae041 and (" + temp_date + "<=a.aae042 or a.aae042 is null) group by c.aac001,c.eae003) ac61,");
/*     */     
/* 225 */     if (eae003.equals("30")) {
/* 226 */       sb.append("Lc01 lc01 where ");
/* 227 */       sb.append("ac01.aac001=ac60.aac001 and ac60.aac001=lc01.aac001 and ac60.eae003='");
/* 228 */       sb.append(eae003);
/* 229 */       sb.append("' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 ");
/*     */     }
/* 231 */     else if (eae003.equals("10") || eae003.equals("11") || eae003.equals("13") || eae003.equals("16")) {
/* 232 */       sb.append("Ic10 ic10 where ");
/*     */       
/* 234 */       sb.append("ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and ic10.aae140='");
/* 235 */       sb.append(eae003);
/* 236 */       sb.append("' and ac60.eae003='");
/* 237 */       sb.append(eae003);
/* 238 */       sb.append("' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 ");
/* 239 */     } else if (eae003.equals("12")) {
/* 240 */       sb.append("Icn2 icn2 where ");
/* 241 */       sb.append("ac01.aac001=ac60.aac001 and ac60.aac001=icn2.aac001 and ac60.eae003='");
/* 242 */       sb.append(eae003);
/* 243 */       sb.append("' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 ");
/*     */     } else {
/* 245 */       sb.append("Ac62 ac62 where ");
/*     */       
/* 247 */       sb.append("ac01.aac001=ac60.aac001 and ac60.aac001=ac62.aac001 and ac60.eae003='");
/* 248 */       sb.append(eae003);
/* 249 */       sb.append("' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 ");
/*     */     } 
/*     */ 
/*     */     
/* 253 */     if (searchText != null && !searchText.trim().equals("")) {
/* 254 */       sb.append(" and ");
/* 255 */       sb.append(searchText);
/*     */     } 
/* 257 */     sb.append(" order by ab01.aab001,ac01.eac001");
/*     */     
/* 259 */     System.out.println("绗﹀悎鏉′欢鐨勪汉鍛樻悳绱? " + sb.toString());
/*     */     
/* 261 */     SearchDTO searchDTO = new SearchDTO();
/* 262 */     searchDTO.setSearchText(sb.toString());
/* 263 */     searchDTO.setStart(start);
/* 264 */     searchDTO.setLimit(limit);
/*     */     
/* 266 */     PageQueryData data = (new BatchAdjustBS()).intelligentSearchPersonInfo(searchDTO);
/*     */     
/* 268 */     return data;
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
/*     */   public void save(BatchAdjustFormDTO batchAdjustFormDTO) throws AppException {
/* 282 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10015", "2");
/*     */     
/* 284 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACE2");
/*     */ 
/*     */     
/* 287 */     SysCal syscal = new SysCal();
/*     */     
/* 289 */     BatchAdjustSaveDTO batchAdjustSaveDTO = new BatchAdjustSaveDTO();
/* 290 */     BeanUtil.propertyCopy(batchAdjustFormDTO, batchAdjustSaveDTO);
/* 291 */     batchAdjustSaveDTO.setAae002(syscal.getPyym());
/* 292 */     batchAdjustSaveDTO.setAaz002(aaz002);
/* 293 */     batchAdjustSaveDTO.setAaz308(aaz308);
/*     */     
/* 295 */     BatchAdjustBS batchAdjustBS = new BatchAdjustBS();
/* 296 */     batchAdjustBS.setBatchAdjustSaveDTO(batchAdjustSaveDTO);
/*     */     
/* 298 */     batchAdjustBS.save();
/*     */     
/* 300 */     AuditManager.addAudit(aaz002);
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
/* 313 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 321 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\batchadjust\BatchAdjustVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
