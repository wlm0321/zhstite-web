/*     */ package WEB.com.insigma.siis.local.business.common.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.MedicalOnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.MedicalOnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.MedicalOnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.RetiredfeereleaseverifyBSDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kc40;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kcic;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.SQLQuery;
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
/*     */ public class RetiredfeereleaseverifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> retiredQuery(String eke054, String eke084, String eaz002) throws AppException {
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*  51 */     StringBuffer sql = new StringBuffer();
/*  52 */     sql.append("select a.eac001,a.aac003,b.aab004,k.akc021,k.eke083,k.eke084,k.aaz308,k.aac001,k.aaz159 ,k.aaz002 ,x.aae044 ,x.aab004 aab0041 from Ac01 a,Ae10 b,Kcic k,ke10_lx x where  a.aac001=x.aac001 and a.aac001 = k.aac001 and k.aaz001 = b.aaz001 and k.akc021 = '31'");
/*     */     
/*  54 */     if (!eke054.equals("")) {
/*  55 */       sql.append("  and k.eke054 = '" + eke054 + "'");
/*     */     }
/*  57 */     if (!eke084.equals("")) {
/*  58 */       sql.append("  and k.eke084 = '" + eke084 + "'");
/*     */     }
/*  60 */     if (!eaz002.equals("")) {
/*  61 */       sql.append("  and k.eaz002 = '" + eaz002 + "'");
/*     */     }
/*  63 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  64 */     List<?> queryList = sQLQuery.list();
/*  65 */     if (queryList.size() < 0) {
/*  66 */       throw new AppException("娌℃湁淇℃伅锛?);
/*     */     }
/*  68 */     return queryList;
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
/*     */   public List<?> retiredQuery(String eke054, String eke084, String eaz002, String eac001) throws AppException {
/*  82 */     HBSession sess = HBUtil.getHBSession();
/*  83 */     StringBuffer sql = new StringBuffer();
/*  84 */     sql.append("select a.eac001,a.aac003,b.aab004,k.akc021,k.eke083,k.eke084,k.aaz308,k.aac001,k.aaz159 ,k.aaz002 ,x.aae044 ,x.aab004 aab0041 from Ac01 a,Ae10 b,Kcic k,ke10_lx x where  a.aac001=x.aac001 and a.aac001 = k.aac001 and k.aaz001 = b.aaz001 and k.akc021 = '31'");
/*     */     
/*  86 */     if (!eke054.equals("")) {
/*  87 */       sql.append("  and k.eke054 = '" + eke054 + "'");
/*     */     }
/*  89 */     if (!eke084.equals("")) {
/*  90 */       sql.append("  and k.eke084 = '" + eke084 + "'");
/*     */     }
/*  92 */     if (!eaz002.equals("")) {
/*  93 */       sql.append("  and k.eaz002 = '" + eaz002 + "'");
/*     */     }
/*  95 */     if (!eac001.equals("")) {
/*  96 */       sql.append("  and a.eac001 = '" + eac001 + "'");
/*     */     }
/*  98 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  99 */     List<?> queryList = sQLQuery.list();
/* 100 */     if (queryList.size() < 0) {
/* 101 */       throw new AppException("娌℃湁淇℃伅锛?);
/*     */     }
/* 103 */     return queryList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void retiredSave(RetiredfeereleaseverifyBSDTO bsdto) throws AppException {
/* 108 */     HBSession sess = HBUtil.getHBSession();
/* 109 */     String eaz003 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 110 */     Date eaz004 = HBUtil.getSysdate();
/* 111 */     String eke054 = bsdto.getEke054();
/* 112 */     String falg = bsdto.getFalg();
/* 113 */     Long aaz002 = null;
/*     */     try {
/* 115 */       aaz002 = BusinessLogBS.initializeBusLog("K10004", "2");
/* 116 */     } catch (Exception e) {
/* 117 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 119 */     JSONArray jList = JSONArray.fromObject(bsdto.getGrid1Data());
/* 120 */     if (falg.equals(Long.toString(1L))) {
/* 121 */       for (int i = 0; i < jList.size(); i++) {
/* 122 */         JSONObject jo = jList.getJSONObject(i);
/* 123 */         if (jo.get("check") != null && jo.getBoolean("check")) {
/* 124 */           String eke084 = jList.getJSONObject(i).getString("eke084");
/* 125 */           Long aac001 = Long.valueOf(jList.getJSONObject(i).getLong("aac001"));
/* 126 */           Double eke083 = Double.valueOf(jList.getJSONObject(i).getDouble("eke083"));
/* 127 */           Long aaz159 = Long.valueOf(jList.getJSONObject(i).getLong("aaz159"));
/* 128 */           Long aaz308 = Long.valueOf(jList.getJSONObject(i).getLong("aaz308"));
/* 129 */           Kcic kcic = new Kcic();
/* 130 */           kcic = (Kcic)sess.load(Kcic.class, aaz308);
/* 131 */           if (eke084.equals(Long.toString(4L))) {
/* 132 */             Ae02 ae02 = (Ae02)sess.load(Ae02.class, aaz002);
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 137 */             OrgInfoPublicBS oipbs = new OrgInfoPublicBS();
/*     */             
/* 139 */             FinancePayDTO fp = new FinancePayDTO();
/* 140 */             fp.setAaa121(ae02.getAaa121());
/* 141 */             fp.setAaz002(ae02.getAaz002());
/* 142 */             fp.setAae002(ae02.getAae002());
/* 143 */             fp.setAae145("21");
/* 144 */             fp.setEad031(kcic.getEke083());
/*     */             
/* 146 */             fp.setAac001(kcic.getAac001());
/*     */ 
/*     */             
/* 149 */             fp.setAaz001(kcic.getAaz001());
/* 150 */             fp.setAae011(kcic.getAae011());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 156 */             FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/* 157 */             PersonPublicBS ppbs = new PersonPublicBS();
/* 158 */             fpa.setAab019(oipbs.getInfoByAaz001(kcic.getAaz001()).getAab019());
/* 159 */             fpa.setAab020(oipbs.getInfoByAaz001(kcic.getAaz001()).getAab020());
/* 160 */             fpa.setAab004(oipbs.getInfoByAaz001(kcic.getAaz001()).getAab004());
/* 161 */             fpa.setAab001(oipbs.getInfoByAaz001(kcic.getAaz001()).getAab001());
/* 162 */             fpa.setEac001(ppbs.findPersonInfo(kcic.getAac001()).getEac001());
/* 163 */             fpa.setAac003(ppbs.findPersonInfo(kcic.getAac001()).getAac003());
/* 164 */             fpa.setEae021(kcic.getAaz159().toString());
/*     */ 
/*     */             
/* 167 */             fpa.setAaa121(ae02.getAaa121());
/*     */             
/* 169 */             FinancePayItemDTO fpidto = new FinancePayItemDTO();
/* 170 */             String subAab019 = fpa.getAab019().substring(0, 1);
/* 171 */             if (subAab019.equals("1") || subAab019.equals("2") || 
/* 172 */               subAab019.equals("3")) {
/*     */               
/* 174 */               if (subAab019.equals("2")) {
/* 175 */                 fpidto.setAaa157("203125");
/*     */               }
/* 177 */               if (subAab019.equals("3")) {
/* 178 */                 fpidto.setAaa157("203124");
/*     */               }
/* 180 */               if (subAab019.equals("1"))
/*     */               {
/* 182 */                 if (fpa.getAab020().substring(0, 1).equals("1") || 
/* 183 */                   fpa.getAab020().substring(0, 1).equals("2") || 
/* 184 */                   fpa.getAab020().substring(0, 1).equals("3")) {
/* 185 */                   if (fpa.getAab020().substring(0, 1).equals("1") || 
/* 186 */                     fpa.getAab020().substring(0, 1).equals("2")) {
/* 187 */                     fpidto.setAaa157("203121");
/*     */                   }
/* 189 */                   if (fpa.getAab020().substring(0, 1).equals("3")) {
/* 190 */                     fpidto.setAaa157("203122");
/*     */                   }
/*     */                 } else {
/* 193 */                   fpidto.setAaa157("203126");
/*     */                 } 
/*     */               }
/*     */             } else {
/*     */               
/* 198 */               fpidto.setAaa157("203126");
/*     */             } 
/* 200 */             fpidto.setEad018(kcic.getEke083());
/*     */ 
/*     */ 
/*     */             
/* 204 */             StringBuffer sb = new StringBuffer();
/* 205 */             JSONObject jsonin = JSONObject.fromObject(fp);
/* 206 */             sb.append(jsonin.toString());
/* 207 */             sb.append(";");
/* 208 */             JSONArray jsonarr = JSONArray.fromObject(fpidto);
/* 209 */             sb.append(jsonarr.toString());
/* 210 */             sb.append(";");
/* 211 */             jsonin = JSONObject.fromObject(fpa);
/* 212 */             sb.append(jsonin.toString());
/* 213 */             String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 214 */             JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 215 */             if (jsonobj.getInt("ri_ret") != 0) {
/* 216 */               throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */             }
/* 218 */             kcic.setEaz002(Long.toString(1L));
/* 219 */             kcic.setEaz003(eaz003);
/* 220 */             kcic.setAaz002(aaz002);
/* 221 */             kcic.setEaz004(eaz004);
/* 222 */             kcic.setAae014(eaz003);
/* 223 */             kcic.setAae015(eaz004);
/* 224 */             kcic.setAae016(Long.toString(1L));
/* 225 */             sess.update(kcic);
/*     */             
/* 227 */             Kc40 kc40 = new Kc40();
/* 228 */             kc40 = sess.createQuery("from Kc40 t where t.aac001 = '" + aac001 + "' and t.aae001 = '" + eke054 + "'").list().get(0);
/* 229 */             kc40.setEkc096(eke083);
/*     */           }
/* 231 */           else if (eke084.equals(Long.toString(2L))) {
/* 232 */             if (eke084.equals(Long.toString(2L))) {
/* 233 */               MedicalOnceBenefitEventBS bs = new MedicalOnceBenefitEventBS();
/* 234 */               MedicalOnceBenefitDTO DTO = new MedicalOnceBenefitDTO();
/* 235 */               MedicalOnceBenefitItemDTO itemDTO = new MedicalOnceBenefitItemDTO();
/* 236 */               itemDTO.setAac001(Long.valueOf(jList.getJSONObject(i).getLong("aac001")));
/* 237 */               itemDTO.setEac046(Double.valueOf(jList.getJSONObject(i).getDouble("eke083")));
/* 238 */               itemDTO.setAaa111("2");
/* 239 */               itemDTO.setAaa036("101449");
/* 240 */               List<MedicalOnceBenefitItemDTO> list = new ArrayList<MedicalOnceBenefitItemDTO>();
/* 241 */               list.add(itemDTO);
/* 242 */               DTO.setAaz002(aaz002);
/* 243 */               DTO.setList(list);
/* 244 */               bs.setMedicalOnceBenefitDTO(DTO);
/* 245 */               bs.save();
/* 246 */               StringBuffer sql = new StringBuffer();
/* 247 */               sql.append(" update aa50 set aae016='1' where aaz002=" + aaz002);
/* 248 */               HBUtil.executeUpdate(sql.toString());
/*     */             } 
/* 250 */             Kc40 kc40 = new Kc40();
/* 251 */             kc40 = sess.createQuery(
/* 252 */                 "from Kc40 t where t.aac001 = '" + aac001 + "' and t.aae001 = '" + eke054 + "'").list().get(0);
/* 253 */             kc40.setEkc096(eke083);
/* 254 */             sess.update(kc40);
/* 255 */             kcic.setAaz002(aaz002);
/* 256 */             kcic.setEaz002(Long.toString(1L));
/* 257 */             kcic.setEaz003(eaz003);
/* 258 */             kcic.setEaz004(eaz004);
/* 259 */             kcic.setAae014(eaz003);
/* 260 */             kcic.setAae015(eaz004);
/* 261 */             kcic.setAae016(Long.toString(1L));
/* 262 */             sess.update(kcic);
/*     */           } else {
/*     */             try {
/* 265 */               Date sqlDate = new Date(eaz004.getTime());
/*     */               
/* 267 */               Connection conn = HBUtil.getHBSession().connection();
/* 268 */               CallableStatement proc = conn.prepareCall("{ call sim_medicare.P_Medaccounttransfer(?,?,?,?,?,?,?,?,?,?,?,?) }");
/* 269 */               proc.setLong(1, aac001.longValue());
/* 270 */               proc.setLong(2, aaz159.longValue());
/* 271 */               proc.setString(3, Long.toString(20L));
/* 272 */               proc.setString(4, Long.toString(20L));
/* 273 */               proc.setString(5, Long.toString(103L));
/* 274 */               proc.setDouble(6, eke083.doubleValue());
/* 275 */               proc.setString(7, eaz003);
/* 276 */               proc.setDate(8, sqlDate);
/* 277 */               proc.setLong(9, aaz308.longValue());
/* 278 */               proc.setLong(10, 0L);
/* 279 */               proc.registerOutParameter(11, 4);
/* 280 */               proc.registerOutParameter(12, 12);
/* 281 */               proc.execute();
/* 282 */               Integer retcode = Integer.valueOf(proc.getInt(11));
/* 283 */               if (retcode.intValue() < 0) {
/* 284 */                 throw new AppException(proc.getString(12));
/*     */               }
/* 286 */               kcic.setEaz002(Long.toString(1L));
/* 287 */               kcic.setEaz003(eaz003);
/* 288 */               kcic.setAaz002(aaz002);
/* 289 */               kcic.setEaz004(eaz004);
/* 290 */               kcic.setAae014(eaz003);
/* 291 */               kcic.setAae015(eaz004);
/* 292 */               kcic.setAae016(Long.toString(1L));
/* 293 */               sess.update(kcic);
/* 294 */             } catch (Exception e) {
/* 295 */               if (e instanceof AppException) {
/* 296 */                 throw (AppException)e;
/*     */               }
/* 298 */               throw new AppException("鑾峰彇浜哄憳鍖呭共璐逛俊鎭け璐?, e);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/* 305 */       for (int i = 0; i < jList.size(); i++) {
/* 306 */         JSONObject jo = jList.getJSONObject(i);
/* 307 */         if (jo.get("check") != null && jo.getBoolean("check")) {
/* 308 */           Kcic kcic = new Kcic();
/* 309 */           kcic = (Kcic)sess.load(Kcic.class, 
/* 310 */               Long.valueOf(jList.getJSONObject(i).getLong("aaz308")));
/* 311 */           kcic.setAaz002(aaz002);
/* 312 */           kcic.setEaz002(null);
/* 313 */           kcic.setEaz003(eaz003);
/* 314 */           kcic.setEaz004(eaz004);
/* 315 */           kcic.setAae014(eaz003);
/* 316 */           kcic.setAae015(eaz004);
/* 317 */           kcic.setAae016("0");
/* 318 */           sess.update(kcic);
/*     */         } 
/*     */       } 
/*     */     } 
/* 322 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\RetiredfeereleaseverifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
