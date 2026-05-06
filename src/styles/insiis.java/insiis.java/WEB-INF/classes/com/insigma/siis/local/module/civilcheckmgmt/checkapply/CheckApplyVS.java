/*     */ package WEB.com.insigma.siis.local.module.civilcheckmgmt.checkapply;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.cap.businesssys.util.HttpConnection;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.civilcheckmgmt.checkapply.CheckApplyBS;
/*     */ import com.insigma.siis.local.business.civilcheckmgmt.checkapply.ConResultDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.InterfaceQueryDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Ea50;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Ea51;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.personInfoDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.oldinforeg.OldInfoRegBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.yewuyingxiang.ImanDTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.ACN6_7TDTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.CheckApplyFormDTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.HK11DTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.HK12DTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.text.ParseException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.GregorianCalendar;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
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
/*     */ public class CheckApplyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public ImanDTO getImanAcceptNo(String businessType) {
/*  50 */     ImanDTO imandto = new ImanDTO();
/*     */     try {
/*  52 */       JSONObject js = new JSONObject();
/*  53 */       js.put("businessType", businessType);
/*  54 */       String param = js.toString();
/*  55 */       Map<String, String> params = new HashMap<String, String>();
/*  56 */       params.put("param", param);
/*  57 */       HBSession session = HBUtil.getHBSession();
/*  58 */       String queryString = "select aaa005 from aa01 where aaa001 = 'IMAN_SYS_ADDR'";
/*  59 */       String IMAN_SYS_ADDR = (String)session.createSQLQuery(queryString).uniqueResult();
/*  60 */       String url = String.valueOf(IMAN_SYS_ADDR) + "/BusinessAction.do?method=accept";
/*  61 */       HttpConnection con = new HttpConnection();
/*  62 */       imandto.setReturn_ImanSYSADD(IMAN_SYS_ADDR);
/*  63 */       con.doPost(url, params, "GBK");
/*  64 */       String res = con.getResponseText("GBK");
/*  65 */       JSONObject jsObject = JSONObject.fromObject(res);
/*  66 */       JSONObject jSONObject1 = jsObject;
/*  67 */       String messageCode = jSONObject1.get("messageCode").toString();
/*  68 */       if ("1".equals(messageCode)) {
/*  69 */         imandto.setReturn_messageCode(jSONObject1.get("messageCode").toString());
/*  70 */         imandto.setReturn_mainMessage(jSONObject1.get("mainMessage").toString());
/*  71 */         imandto.setReturn_detailMessage(jSONObject1.get("detailMessage").toString());
/*     */       } 
/*     */       
/*  74 */       String resdata = jSONObject1.get("data").toString();
/*  75 */       imandto.setReturn_data(jSONObject1.get("data").toString());
/*  76 */       Map<String, String> m = new HashMap<String, String>();
/*  77 */       resdata.substring(1, resdata.length() - 1);
/*  78 */       String[] kvs = resdata.split(",");
/*  79 */       m.put(kvs[0].substring(2, kvs[0].indexOf(":") - 1), kvs[0].substring(kvs[0].indexOf(":") + 2, kvs[0].length() - 2));
/*  80 */       imandto.setReturn_acceptNO(((String)m.get("acceptNO")).toString());
/*     */     }
/*  82 */     catch (Exception e) {
/*  83 */       imandto.setReturn_messageCode("1");
/*  84 */       imandto.setReturn_detailMessage("鑾峰彇涓氬姟褰卞儚鍙楃悊鍙峰け璐ワ紒璇疯仈绯荤郴缁熷紑鍙戝晢锛?);
/*     */     } 
/*  86 */     return imandto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public personInfoDTO checkPerson(String aac001) throws AppException {
/*  92 */     return (new CheckApplyBS()).checkPerson(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CheckApplyFormDTO takeMedExpenses(CheckApplyFormDTO dto) throws AppException {
/* 102 */     return (new CheckApplyBS()).takeMedExpenses(dto);
/*     */   }
/*     */ 
/*     */   
/*     */   public CheckApplyFormDTO jttakeMedExpenses(CheckApplyFormDTO dto) throws AppException {
/* 107 */     return (new CheckApplyBS()).jttakeMedExpenses(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AlterInfoDTO takeInfo(String aac001) throws AppException {
/* 117 */     return (new CheckApplyBS()).takeInfo(aac001);
/*     */   }
/*     */   
/*     */   public ConResultDTO checkCondition(InterfaceQueryDTO dto) throws AppException {
/* 121 */     return (new CheckApplyBS()).checkCondition(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public personInfoDTO changeHkc009(String hkc009) throws AppException {
/* 130 */     return (new OldInfoRegBS()).changeHkc009(hkc009);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(CheckApplyFormDTO cafdto) throws AppException {
/* 136 */     Long hkc001 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC001")));
/* 137 */     cafdto.setHkc001(hkc001);
/* 138 */     Long aaz002 = BusinessLogBS.initializeBusLog("H10001", "2");
/*     */     
/* 140 */     List<HKC2DTO> items = new ArrayList<HKC2DTO>();
/* 141 */     JSONArray jList = JSONArray.fromObject(cafdto.getHkc2Data());
/* 142 */     for (int i = 0; i < jList.size(); i++) {
/* 143 */       JSONObject jObj = jList.getJSONObject(i);
/* 144 */       HKC2DTO dto = new HKC2DTO();
/* 145 */       dto.setAac001(Long.valueOf(Long.parseLong(jObj.getString("aac001"))));
/* 146 */       dto.setHkc023(jObj.getString("hkc023"));
/* 147 */       dto.setAae044(jObj.getString("aae044"));
/* 148 */       dto.setEac149(jObj.getString("eac149"));
/* 149 */       dto.setHkc024(Short.valueOf(Short.parseShort(jObj.getString("age").equals("") ? "0" : jObj.getString("age"))));
/* 150 */       dto.setHkc025(jObj.getString("hkc025"));
/* 151 */       dto.setHkc026(jObj.getString("hkc026"));
/* 152 */       dto.setHkc027(jObj.getString("hkc027"));
/* 153 */       dto.setHkc028(jObj.getString("hkc028"));
/* 154 */       dto.setHkc029(jObj.getString("hkc029"));
/* 155 */       dto.setHkc030(jObj.getString("hkc030"));
/* 156 */       dto.setHkc031(Double.valueOf(Double.parseDouble(jObj.getString("hkc031").equals("") ? "0" : jObj.getString("hkc031"))));
/* 157 */       dto.setHkc032(jObj.getString("hkc032"));
/* 158 */       dto.setHkc033(jObj.getString("hkc033"));
/* 159 */       dto.setHkc034(jObj.getString("hkc034"));
/* 160 */       dto.setHkc072(jObj.getString("aae144"));
/* 161 */       dto.setHkc073(jObj.getString("hkc073"));
/* 162 */       dto.setHkc167(jObj.getString("hkc167"));
/* 163 */       dto.setHkc168(jObj.getString("hkc168"));
/* 164 */       dto.setAac011(jObj.getString("aac011"));
/* 165 */       items.add(dto);
/*     */     } 
/* 167 */     List<HK11DTO> items2 = new ArrayList<HK11DTO>();
/* 168 */     if (cafdto.getHk11Data() != null && !cafdto.getHk11Data().equals("")) {
/* 169 */       JSONArray jList2 = JSONArray.fromObject(cafdto.getHk11Data());
/* 170 */       for (int j = 0; j < jList2.size(); j++) {
/* 171 */         JSONObject jObj = jList2.getJSONObject(j);
/* 172 */         HK11DTO dto = new HK11DTO();
/* 173 */         Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "HK11");
/* 174 */         dto.setAaz308(aaz308);
/* 175 */         dto.setHkc001(cafdto.getHkc001());
/* 176 */         dto.setHkc307(jObj.getString("hkc307"));
/* 177 */         dto.setHkc308(jObj.getString("hkc308"));
/* 178 */         dto.setHkc058(jObj.getString("hkc058"));
/* 179 */         dto.setAae019(Double.valueOf(Double.parseDouble(jObj.getString("aae019").equals("") ? "0" : jObj.getString("aae019"))));
/* 180 */         dto.setHkc331(jObj.getString("hkc331"));
/* 181 */         dto.setHkc332(jObj.getString("hkc332"));
/* 182 */         items2.add(dto);
/*     */       } 
/*     */     } 
/* 185 */     List<HK12DTO> items3 = new ArrayList<HK12DTO>();
/* 186 */     if (cafdto.getHk12Data() != null && !cafdto.getHk12Data().equals("")) {
/* 187 */       JSONArray jList3 = JSONArray.fromObject(cafdto.getHk12Data());
/* 188 */       for (int j = 0; j < jList3.size(); j++) {
/* 189 */         JSONObject jObj = jList3.getJSONObject(j);
/* 190 */         HK12DTO dto = new HK12DTO();
/* 191 */         Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "HK12");
/* 192 */         dto.setAaz308(aaz308);
/* 193 */         dto.setHkc001(cafdto.getHkc001());
/* 194 */         dto.setHkc060(jObj.getString("hkc060"));
/* 195 */         dto.setHkc061(jObj.getString("hkc061"));
/* 196 */         dto.setHkc062(jObj.getString("hkc062"));
/* 197 */         dto.setAae019(Double.valueOf(Double.parseDouble(jObj.getString("aae019").equals("") ? "0" : jObj.getString("aae019"))));
/* 198 */         dto.setHkc333(jObj.getString("hkc333"));
/* 199 */         dto.setHkc334(jObj.getString("hkc334"));
/* 200 */         items3.add(dto);
/*     */       } 
/*     */     } 
/* 203 */     Long aaz308_hk25 = BusinessLogBS.initializeBusEvent(aaz002, "HK25");
/* 204 */     Long aae030 = Long.valueOf(99999999L);
/* 205 */     Long aae031 = Long.valueOf(0L);
/* 206 */     List<ACN6_7TDTO> items4 = new ArrayList<ACN6_7TDTO>();
/* 207 */     if (cafdto.getAcn67Data() != null && !cafdto.getAcn67Data().equals("")) {
/* 208 */       JSONArray jList4 = JSONArray.fromObject(cafdto.getAcn67Data());
/* 209 */       for (int j = 0; j < jList4.size(); j++) {
/* 210 */         JSONObject jObj = jList4.getJSONObject(j);
/* 211 */         ACN6_7TDTO dto = new ACN6_7TDTO();
/* 212 */         Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACN7T");
/* 213 */         dto.setAaz308(aaz308);
/* 214 */         dto.setHkc001(cafdto.getHkc001());
/* 215 */         dto.setAaz308_hk25(aaz308_hk25);
/* 216 */         dto.setAac001(Long.valueOf(Long.parseLong(jObj.getString("aac001"))));
/* 217 */         dto.setAaz001(Long.valueOf(Long.parseLong(jObj.getString("aaz001"))));
/* 218 */         dto.setEkb065(Double.valueOf(Double.parseDouble(jObj.getString("ekb065").equals("") ? "0" : jObj.getString("ekb065"))));
/* 219 */         if (cafdto.getHkc142().equals("5") || cafdto.getHkc142().equals("10")) {
/* 220 */           if (jObj.getBoolean("checked")) {
/* 221 */             dto.setBxbl(jObj.getString("bxbl"));
/*     */           } else {
/* 223 */             dto.setBxbl(null);
/*     */           } 
/*     */         }
/* 226 */         dto.setAab004(jObj.getString("aab004"));
/* 227 */         dto.setAae044(jObj.getString("aae044"));
/* 228 */         dto.setAaz216(Long.valueOf(Long.parseLong(jObj.getString("aaz216"))));
/* 229 */         dto.setAaz217(Long.valueOf(Long.parseLong(jObj.getString("aaz217"))));
/*     */         
/* 231 */         dto.setAaz308_kc25(Long.valueOf(jObj.getLong("aaz308")));
/* 232 */         String aae100 = "0";
/* 233 */         boolean checked = jObj.getBoolean("checked");
/* 234 */         if (checked) {
/* 235 */           aae100 = "1";
/*     */         }
/* 237 */         dto.setAae100(aae100);
/* 238 */         String akc194 = jObj.getString("akc194");
/*     */         
/* 240 */         Long aae030t = Long.valueOf(Long.parseLong(String.valueOf(akc194.substring(0, 4)) + akc194.substring(5, 7) + akc194.substring(8, 10)));
/* 241 */         dto.setAkc194(String.valueOf(akc194.substring(0, 4)) + akc194.substring(5, 7) + akc194.substring(8, 10));
/* 242 */         if (aae030t.longValue() < aae030.longValue()) {
/* 243 */           aae030 = aae030t;
/*     */         }
/* 245 */         items4.add(dto);
/*     */       } 
/*     */     } 
/* 248 */     if (cafdto.getHkc142().equals("4") || cafdto.getHkc142().equals("8")) {
/*     */       
/*     */       try {
/* 251 */         SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
/* 252 */         Date date = sdf.parse(aae030.toString());
/* 253 */         GregorianCalendar gc = new GregorianCalendar();
/* 254 */         gc.setTime(date);
/* 255 */         gc.add(1, 1);
/* 256 */         gc.add(5, -1);
/* 257 */         Date dateadd = gc.getTime();
/* 258 */         aae031 = Long.valueOf(Long.parseLong((new SimpleDateFormat("yyyyMMdd")).format(dateadd)));
/*     */       }
/* 260 */       catch (ParseException e) {
/*     */         
/* 262 */         throw new AppException("鏃堕棿鏍煎紡涓嶆纭紒<" + e.getMessage() + ">");
/*     */       } 
/* 264 */       cafdto.setAaz308_hk25(aaz308_hk25);
/* 265 */       cafdto.setAae030(aae030);
/* 266 */       cafdto.setAae031(aae031);
/*     */     } 
/* 268 */     cafdto.setAaa121("H10001");
/*     */     
/* 270 */     HBSession sess = HBUtil.getHBSession();
/* 271 */     if (cafdto.getAcceptno() != null && !cafdto.getAcceptno().equals("")) {
/* 272 */       Ea50 ea50_1 = (Ea50)sess.createQuery("from Ea50 where ACCEPTNO = '" + cafdto.getAcceptno() + "'").uniqueResult();
/* 273 */       if (ea50_1 == null) {
/* 274 */         Ea50 ea50 = new Ea50();
/* 275 */         ea50.setAcceptno(cafdto.getAcceptno());
/* 276 */         ea50.setEkc001(Long.valueOf(Long.parseLong(HBUtil.getSequence("SEQ_EKC001"))));
/* 277 */         sess.save(ea50);
/*     */         
/* 279 */         Ea51 ea51 = new Ea51();
/* 280 */         ea51.setAaa121(cafdto.getAaa121());
/* 281 */         ea51.setAac001(cafdto.getAac001());
/* 282 */         ea51.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 283 */         ea51.setAae036(HBUtil.getSysdate());
/* 284 */         ea51.setAaz002(aaz002);
/* 285 */         Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "EA51");
/* 286 */         ea51.setAaz308(aaz308);
/* 287 */         ea51.setEkc001(ea50.getEkc001());
/* 288 */         ea51.setHkc001(cafdto.getHkc001());
/* 289 */         sess.save(ea51);
/*     */       } 
/*     */     } 
/* 292 */     cafdto.setAaz002(aaz002);
/* 293 */     cafdto.setHkc037((new CivilUtil()).takeUserArea());
/* 294 */     CheckApplyBS bs = new CheckApplyBS();
/* 295 */     bs.setItems(items);
/* 296 */     bs.setItems2(items2);
/* 297 */     bs.setItems3(items3);
/* 298 */     bs.setItems4(items4);
/* 299 */     bs.save(cafdto);
/* 300 */     PrintManager.addBillPrint("JX04010104", " ", "hkc001 " + hkc001, true, 1);
/* 301 */     AuditManager.addAudit(aaz002);
/* 302 */     return hkc001;
/*     */   }
/*     */   
/*     */   public String produceHdpc() throws AppException {
/* 306 */     CheckApplyBS bs = new CheckApplyBS();
/* 307 */     return bs.produceHdpc();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilcheckmgmt\checkapply\CheckApplyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
