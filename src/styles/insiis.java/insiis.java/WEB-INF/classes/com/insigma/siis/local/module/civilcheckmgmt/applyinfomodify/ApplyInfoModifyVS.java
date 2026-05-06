/*     */ package WEB.com.insigma.siis.local.module.civilcheckmgmt.applyinfomodify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.cap.businesssys.util.HttpConnection;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.civilcheckmgmt.applyinfomodify.ApplyInfoModifyBS;
/*     */ import com.insigma.siis.local.business.civilcheckmgmt.checkapply.ConResultDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.InterfaceQueryDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Ea50;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Ea51;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.yewuyingxiang.ImanDTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.applyinfomodify.ApplyInfoModifyFormDTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.HK11DTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.HK12DTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforegmodify.AlterInfoDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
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
/*     */ public class ApplyInfoModifyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public ImanDTO getImanAcceptNo(String businessType) {
/*  42 */     ImanDTO imandto = new ImanDTO();
/*     */     try {
/*  44 */       JSONObject js = new JSONObject();
/*  45 */       js.put("businessType", businessType);
/*  46 */       String param = js.toString();
/*  47 */       Map<String, String> params = new HashMap<String, String>();
/*  48 */       params.put("param", param);
/*  49 */       HBSession session = HBUtil.getHBSession();
/*  50 */       String queryString = "select aaa005 from aa01 where aaa001 = 'IMAN_SYS_ADDR'";
/*  51 */       String IMAN_SYS_ADDR = (String)session.createSQLQuery(queryString).uniqueResult();
/*  52 */       String url = String.valueOf(IMAN_SYS_ADDR) + "/BusinessAction.do?method=accept";
/*  53 */       HttpConnection con = new HttpConnection();
/*  54 */       imandto.setReturn_ImanSYSADD(IMAN_SYS_ADDR);
/*  55 */       con.doPost(url, params, "GBK");
/*  56 */       String res = con.getResponseText("GBK");
/*  57 */       JSONObject jsObject = JSONObject.fromObject(res);
/*  58 */       JSONObject jSONObject1 = jsObject;
/*  59 */       String messageCode = jSONObject1.get("messageCode").toString();
/*  60 */       if ("1".equals(messageCode)) {
/*  61 */         imandto.setReturn_messageCode(jSONObject1.get("messageCode").toString());
/*  62 */         imandto.setReturn_mainMessage(jSONObject1.get("mainMessage").toString());
/*  63 */         imandto.setReturn_detailMessage(jSONObject1.get("detailMessage").toString());
/*     */       } 
/*     */       
/*  66 */       String resdata = jSONObject1.get("data").toString();
/*  67 */       imandto.setReturn_data(jSONObject1.get("data").toString());
/*  68 */       Map<String, String> m = new HashMap<String, String>();
/*  69 */       resdata.substring(1, resdata.length() - 1);
/*  70 */       String[] kvs = resdata.split(",");
/*  71 */       m.put(kvs[0].substring(2, kvs[0].indexOf(":") - 1), kvs[0].substring(kvs[0].indexOf(":") + 2, kvs[0].length() - 2));
/*  72 */       imandto.setReturn_acceptNO(((String)m.get("acceptNO")).toString());
/*     */     }
/*  74 */     catch (Exception e) {
/*  75 */       imandto.setReturn_messageCode("1");
/*  76 */       imandto.setReturn_detailMessage("鑾峰彇涓氬姟褰卞儚鍙楃悊鍙峰け璐ワ紒璇疯仈绯荤郴缁熷紑鍙戝晢锛?);
/*     */     } 
/*  78 */     return imandto;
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
/*     */   public AlterInfoDTO checkPerson(InterfaceQueryDTO dto) throws AppException {
/*  91 */     return (new ApplyInfoModifyBS()).checkPerson(dto);
/*     */   }
/*     */ 
/*     */   
/*     */   public ConResultDTO checkCondition(InterfaceQueryDTO dto) throws AppException {
/*  96 */     return (new ApplyInfoModifyBS()).checkCondition(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ApplyInfoModifyFormDTO aomdto) throws AppException {
/* 102 */     Long aaz002 = BusinessLogBS.initializeBusLog("H10011", "2");
/*     */     
/* 104 */     List<HKC2DTO> items = new ArrayList<HKC2DTO>();
/* 105 */     JSONArray jList = JSONArray.fromObject(aomdto.getHkc2Data());
/* 106 */     for (int i = 0; i < jList.size(); i++) {
/* 107 */       JSONObject jObj = jList.getJSONObject(i);
/* 108 */       HKC2DTO dto = new HKC2DTO();
/* 109 */       dto.setAac001(Long.valueOf(Long.parseLong(jObj.getString("aac001"))));
/* 110 */       dto.setHkc023(jObj.getString("hkc023"));
/* 111 */       dto.setAae044(jObj.getString("aae044"));
/* 112 */       dto.setEac149(jObj.getString("eac149"));
/* 113 */       dto.setHkc024(Short.valueOf(Short.parseShort(jObj.getString("age").equals("") ? "0" : jObj.getString("age"))));
/* 114 */       dto.setHkc025(jObj.getString("hkc025"));
/* 115 */       dto.setHkc026(jObj.getString("hkc026"));
/* 116 */       dto.setHkc027(jObj.getString("hkc027"));
/* 117 */       dto.setHkc028(jObj.getString("hkc028"));
/* 118 */       dto.setHkc029(jObj.getString("hkc029"));
/* 119 */       dto.setHkc030(jObj.getString("hkc030"));
/* 120 */       dto.setHkc031(Double.valueOf(Double.parseDouble(jObj.getString("hkc031").equals("") ? "0" : jObj.getString("hkc031"))));
/* 121 */       dto.setHkc032(jObj.getString("hkc032"));
/* 122 */       dto.setHkc033(jObj.getString("hkc033"));
/* 123 */       dto.setHkc034(jObj.getString("hkc034"));
/* 124 */       dto.setHkc072(jObj.getString("aae144"));
/* 125 */       dto.setHkc073(jObj.getString("hkc073"));
/* 126 */       dto.setHkc167(jObj.getString("hkc167"));
/* 127 */       dto.setHkc168(jObj.getString("hkc168"));
/* 128 */       dto.setAac011(jObj.getString("aac011"));
/* 129 */       items.add(dto);
/*     */     } 
/* 131 */     List<HK11DTO> items2 = new ArrayList<HK11DTO>();
/* 132 */     if (aomdto.getHk11Data() != null && !aomdto.getHk11Data().equals("")) {
/* 133 */       JSONArray jList2 = JSONArray.fromObject(aomdto.getHk11Data());
/* 134 */       for (int j = 0; j < jList2.size(); j++) {
/* 135 */         JSONObject jObj = jList2.getJSONObject(j);
/* 136 */         HK11DTO dto = new HK11DTO();
/* 137 */         Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "HK11");
/* 138 */         dto.setAaz308(aaz308);
/* 139 */         dto.setHkc001(aomdto.getHkc001());
/* 140 */         dto.setHkc307(jObj.getString("hkc307"));
/* 141 */         dto.setHkc308(jObj.getString("hkc308"));
/* 142 */         dto.setHkc058(jObj.getString("hkc058"));
/* 143 */         dto.setAae019(Double.valueOf(Double.parseDouble(jObj.getString("aae019").equals("") ? "0" : jObj.getString("aae019"))));
/* 144 */         dto.setHkc331(jObj.getString("hkc331"));
/* 145 */         dto.setHkc332(jObj.getString("hkc332"));
/* 146 */         items2.add(dto);
/*     */       } 
/*     */     } 
/* 149 */     List<HK12DTO> items3 = new ArrayList<HK12DTO>();
/* 150 */     if (aomdto.getHk12Data() != null && !aomdto.getHk12Data().equals("")) {
/* 151 */       JSONArray jList3 = JSONArray.fromObject(aomdto.getHk12Data());
/* 152 */       for (int j = 0; j < jList3.size(); j++) {
/* 153 */         JSONObject jObj = jList3.getJSONObject(j);
/* 154 */         HK12DTO dto = new HK12DTO();
/* 155 */         Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "HK12");
/* 156 */         dto.setAaz308(aaz308);
/* 157 */         dto.setHkc001(aomdto.getHkc001());
/* 158 */         dto.setHkc060(jObj.getString("hkc060"));
/* 159 */         dto.setHkc061(jObj.getString("hkc061"));
/* 160 */         dto.setHkc062(jObj.getString("hkc062"));
/* 161 */         dto.setAae019(Double.valueOf(Double.parseDouble(jObj.getString("aae019").equals("") ? "0" : jObj.getString("aae019"))));
/* 162 */         dto.setHkc333(jObj.getString("hkc333"));
/* 163 */         dto.setHkc334(jObj.getString("hkc334"));
/* 164 */         items3.add(dto);
/*     */       } 
/*     */     } 
/*     */     
/* 168 */     HBSession sess = HBUtil.getHBSession();
/* 169 */     if (aomdto.getAcceptno() != null && !aomdto.getAcceptno().equals("")) {
/* 170 */       Ea51 ea51_1 = (Ea51)sess.createQuery("from Ea51 where hkc001 = '" + aomdto.getHkc001() + "'").uniqueResult();
/* 171 */       if (ea51_1 != null) {
/* 172 */         sess.delete(ea51_1);
/* 173 */         Ea50 ea50_1 = (Ea50)sess.createQuery("from Ea50 where ekc001 = '" + ea51_1.getEkc001() + "'").uniqueResult();
/* 174 */         if (ea50_1 != null) {
/* 175 */           sess.delete(ea50_1);
/*     */         }
/* 177 */         sess.flush();
/*     */       } 
/* 179 */       Ea50 ea50 = new Ea50();
/* 180 */       ea50.setAcceptno(aomdto.getAcceptno());
/* 181 */       ea50.setEkc001(Long.valueOf(Long.parseLong(HBUtil.getSequence("SEQ_EKC001"))));
/* 182 */       sess.save(ea50);
/*     */       
/* 184 */       Ea51 ea51 = new Ea51();
/* 185 */       ea51.setAaa121("H10011");
/* 186 */       ea51.setAac001(aomdto.getAac001());
/* 187 */       ea51.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 188 */       ea51.setAae036(HBUtil.getSysdate());
/* 189 */       ea51.setAaz002(aaz002);
/* 190 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "EA51");
/* 191 */       ea51.setAaz308(aaz308);
/* 192 */       ea51.setEkc001(ea50.getEkc001());
/* 193 */       ea51.setHkc001(aomdto.getHkc001());
/* 194 */       sess.save(ea51);
/*     */     } 
/*     */ 
/*     */     
/* 198 */     ApplyInfoModifyBS bs = new ApplyInfoModifyBS();
/* 199 */     aomdto.setHkc037((new CivilUtil()).takeUserArea());
/* 200 */     bs.setItems(items);
/* 201 */     bs.setItems2(items2);
/* 202 */     bs.setItems3(items3);
/* 203 */     bs.save(aomdto);
/* 204 */     PrintManager.addBillPrint("JX04010104", " ", "hkc001 " + aomdto.getHkc001(), true, 1);
/* 205 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilcheckmgmt\applyinfomodify\ApplyInfoModifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
