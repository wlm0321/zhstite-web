/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.swbatchadjust;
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
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDataTypeDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustQueryDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustSaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.SWBatchAdjustBS;
/*     */ import com.insigma.siis.local.module.oldagemgmt.swbatchadjust.SWBatchAdjustFormDTO;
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
/*     */ 
/*     */ public class SWBatchAdjustVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BatchAdjustDataTypeDTO queryCodeType(String eae003, String field) throws AppException {
/*  39 */     BatchAdjustDataTypeDTO dataTypeDTO = new BatchAdjustDataTypeDTO();
/*  40 */     dataTypeDTO.setEae003(eae003);
/*  41 */     dataTypeDTO.setEae015(field);
/*     */     
/*  43 */     SWBatchAdjustBS SWBatchAdjustBS = new SWBatchAdjustBS();
/*  44 */     return SWBatchAdjustBS.loadDataType(dataTypeDTO);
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
/*  55 */     SearchDTO searchDTO = new SearchDTO();
/*  56 */     searchDTO.setStart(start);
/*  57 */     searchDTO.setLimit(limit);
/*     */     
/*  59 */     PageQueryData data = (new SWBatchAdjustBS()).intelligentSearchOrgInfo(searchDTO);
/*     */     
/*  61 */     JSONArray jList = JSONArray.fromObject(data.getData());
/*  62 */     JSONArray jList_new = new JSONArray();
/*     */     
/*  64 */     BatchAdjustDTO dto = null;
/*     */     
/*  66 */     for (int i = 0; i < jList.size(); i++) {
/*  67 */       JSONObject jObj = jList.getJSONObject(i);
/*  68 */       dto = new BatchAdjustDTO();
/*  69 */       dto.setEae022(Long.valueOf(jObj.getLong("eae022")));
/*  70 */       dto.setEae023(jObj.getString("eae023"));
/*  71 */       dto.setEae024(jObj.getString("eae024"));
/*  72 */       String eae025 = (String)jObj.get("eae025");
/*  73 */       dto.setEae025s(eae025.substring(0, 10));
/*  74 */       jList_new.add(i, dto);
/*     */     } 
/*     */     
/*  77 */     data.setData(jList_new);
/*     */     
/*  79 */     return data;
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
/*  91 */     BatchAdjustDTO dto = new BatchAdjustDTO();
/*  92 */     dto.setEae022(eae022);
/*     */     
/*  94 */     SWBatchAdjustBS SWBatchAdjustBS = new SWBatchAdjustBS();
/*  95 */     dto = SWBatchAdjustBS.loadPolicy(dto);
/*     */     
/*  97 */     return dto;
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
/* 109 */     SWBatchAdjustBS SWBatchAdjustBS = new SWBatchAdjustBS();
/* 110 */     return SWBatchAdjustBS.loadAllBenefitItem(benefitItemDTO);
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
/* 121 */     SWBatchAdjustBS SWBatchAdjustBS = new SWBatchAdjustBS();
/*     */     
/* 123 */     BatchAdjustDataTypeDTO dataTypeDTO = new BatchAdjustDataTypeDTO();
/* 124 */     dataTypeDTO.setEae003(batchAdjustDTO.getEae003());
/*     */     
/* 126 */     JSONArray jList = JSONArray.fromObject(batchAdjustDTO.getListData());
/*     */     
/* 128 */     if (jList.size() == 0) {
/* 129 */       return "";
/*     */     }
/*     */     
/* 132 */     StringBuffer sb = new StringBuffer();
/*     */     
/* 134 */     sb.append("(");
/*     */     
/* 136 */     for (int i = 0; i < jList.size(); i++) {
/* 137 */       JSONObject jObj = jList.getJSONObject(i);
/*     */       
/* 139 */       sb.append(" ");
/* 140 */       sb.append(jObj.getString("lbrackrt"));
/*     */       
/* 142 */       sb.append(" ");
/* 143 */       sb.append(jObj.getString("field"));
/*     */       
/* 145 */       sb.append(" ");
/* 146 */       sb.append(jObj.getString("operator"));
/*     */       
/* 148 */       String field = jObj.getString("field");
/* 149 */       if (field != null && !field.trim().equals("")) {
/* 150 */         dataTypeDTO.setEae015(jObj.getString("field"));
/* 151 */         dataTypeDTO = SWBatchAdjustBS.loadDataType(dataTypeDTO);
/*     */         
/* 153 */         if (dataTypeDTO.getEae032().equals("1")) {
/* 154 */           sb.append(" '");
/* 155 */           sb.append(jObj.getString("value"));
/* 156 */           sb.append("'");
/* 157 */         } else if (dataTypeDTO.getEae032().equals("3")) {
/* 158 */           sb.append(" to_date('");
/* 159 */           sb.append(jObj.getString("value"));
/* 160 */           sb.append("','yyyymmdd')");
/*     */         } else {
/* 162 */           sb.append(" ");
/* 163 */           sb.append(jObj.getString("value"));
/*     */         } 
/*     */       } 
/*     */       
/* 167 */       sb.append(" ");
/* 168 */       sb.append(jObj.getString("rbracket"));
/*     */ 
/*     */       
/* 171 */       if (i < jList.size() - 1) {
/* 172 */         sb.append(" ");
/* 173 */         sb.append(jObj.getString("logic"));
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 178 */     sb.append(")");
/*     */     
/* 180 */     return sb.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   private static BatchAdjustQueryDTO getSignFromString(String str, int postion) throws AppException {
/* 185 */     BatchAdjustQueryDTO dto = new BatchAdjustQueryDTO();
/*     */     
/* 187 */     int pos1 = str.indexOf("ac61.a", postion);
/* 188 */     int pos2 = str.indexOf("tz", postion + 1);
/*     */ 
/*     */     
/* 191 */     if (pos1 >= 0 && pos2 >= 0 && pos2 > pos1) {
/* 192 */       String sign = str.substring(pos1 + 6, pos2);
/* 193 */       dto.setStr(sign);
/* 194 */       dto.setPos(pos2);
/*     */     } 
/* 196 */     return dto;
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
/* 207 */     SysCal syscal = new SysCal();
/*     */     
/* 209 */     int temp_date = DateUtil.addMonths(syscal.getPjym().intValue(), 1);
/*     */     
/* 211 */     StringBuffer sb = new StringBuffer();
/* 212 */     sb.append("select ac01.eac001,ac01.aac003,ac01.aac004,ac01.aaa029,ac01.aae135,ac01.aac006,ac01.aac007,ab01.aab001,ae10.aab004,ac60.eae007,ac61.txgz,ac61.tcn,ic05.aae042,ic05.eac157 from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10,(select c.aac001,c.eae003,sum(a.aae019) txgz,sum(decode(b.eae005,'0',a.aae019,0)) tcn,sum(decode(b.aaa036,'101131',0,'101132',0,'101334',0,'102064',0,'102065',0,'105042',0,'101345',0,a.aae019)) yjbylj");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 218 */     BatchAdjustQueryDTO dto = getSignFromString(searchText, 0);
/* 219 */     while (dto.getStr() != null) {
/* 220 */       sb.append(",sum(decode(a.aaa036,'" + dto.getStr() + "',a.aae019,0)) a" + dto.getStr() + "tz");
/* 221 */       int pos = dto.getPos();
/* 222 */       dto = getSignFromString(searchText, pos);
/*     */     } 
/* 224 */     sb.append(" from Ac61 a,aa17 b,ac60 c where a.aaa036=b.aaa036 and a.aac001=c.aac001 and b.eae003=c.eae003 and c.eae003='" + eae003 + "' and " + temp_date + ">=a.aae041 and (" + temp_date + "<=a.aae042 or a.aae042 is null) group by c.aac001,c.eae003) ac61,");
/*     */     
/* 226 */     if (eae003.equals("10") || eae003.equals("11") || eae003.equals("13") || eae003.equals("16")) {
/* 227 */       sb.append("Ic10 ic10,(select aac001,eac044,aae042,to_char(eac157,'yyyy-mm-dd') eac157,to_char(b.aae218,'yyyymmdd') aae218  from ic05 a,ae02 b where eac044 in ('01','05','07','13') and a.aaz002=b.aaz002 and to_char(eac157, 'yyyymmdd')>=to_char(sysdate,'yyyy')||'0101') ic05 where ");
/*     */       
/* 229 */       sb.append("ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and ic10.aae140='");
/* 230 */       sb.append(eae003);
/* 231 */       sb.append("' and ac60.eae003='");
/* 232 */       sb.append(eae003);
/* 233 */       sb.append("' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aac001 = ic05.aac001  and ac60.aae116<>'0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 and to_char(ic10.aic162,'yyyymmdd')<to_char(sysdate,'yyyy')||'0101' AND IC10.AIC161 NOT IN (10,61,60) /* and ac60.aac001 not in (select distinct b.aac001 from ace2 a,ace3 b where a.aaz308=b.aaz308 and a.aaa036 in (select aaa036 from aa17 where aaa037 like '%锛?019锛?8鍙?') and a.aae002 <to_char(sysdate,'yyyymm') )*/ ");
/* 234 */       sb.append(" and exists(select 1 from acd7 where aac001=ac60.aac001 and eae003='" + eae003 + "' and eac059='1003' and eac060='100301' ) ");
/*     */     } 
/* 236 */     if (searchText != null && !searchText.trim().equals("")) {
/* 237 */       sb.append(" and ");
/* 238 */       sb.append(searchText);
/*     */     } 
/* 240 */     sb.append(" order by ab01.aab001,ac01.eac001");
/*     */     
/* 242 */     System.out.println("绗﹀悎鏉′欢鐨勪汉鍛樻悳绱? " + sb.toString());
/*     */     
/* 244 */     SearchDTO searchDTO = new SearchDTO();
/* 245 */     searchDTO.setSearchText(sb.toString());
/* 246 */     searchDTO.setStart(start);
/* 247 */     searchDTO.setLimit(limit);
/*     */     
/* 249 */     PageQueryData data = (new SWBatchAdjustBS()).intelligentSearchPersonInfo(searchDTO);
/*     */     
/* 251 */     return data;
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
/*     */   public void save(SWBatchAdjustFormDTO batchAdjustFormDTO) throws AppException {
/* 265 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10015", "2");
/*     */     
/* 267 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACE2");
/*     */ 
/*     */     
/* 270 */     SysCal syscal = new SysCal();
/*     */     
/* 272 */     BatchAdjustSaveDTO batchAdjustSaveDTO = new BatchAdjustSaveDTO();
/* 273 */     BeanUtil.propertyCopy(batchAdjustFormDTO, batchAdjustSaveDTO);
/* 274 */     batchAdjustSaveDTO.setAae002(syscal.getPyym());
/* 275 */     batchAdjustSaveDTO.setAaz002(aaz002);
/* 276 */     batchAdjustSaveDTO.setAaz308(aaz308);
/*     */     
/* 278 */     SWBatchAdjustBS SWBatchAdjustBS = new SWBatchAdjustBS();
/* 279 */     SWBatchAdjustBS.setBatchAdjustSaveDTO(batchAdjustSaveDTO);
/*     */     
/* 281 */     SWBatchAdjustBS.save();
/*     */     
/* 283 */     AuditManager.addAudit(aaz002);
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
/* 296 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 304 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\swbatchadjust\SWBatchAdjustVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
