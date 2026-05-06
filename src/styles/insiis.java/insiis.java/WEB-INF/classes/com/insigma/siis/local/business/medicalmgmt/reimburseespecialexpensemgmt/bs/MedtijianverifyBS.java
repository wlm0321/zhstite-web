/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kc54;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.MedtijianverifyBSDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kcid;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedtijianverifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> retiredQuery(String eke054, String eke084, String eaz002, String aac001, String akc021, String aae015beg, String aae015end, String eaz051) throws AppException {
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*  51 */     StringBuffer sql = new StringBuffer();
/*  52 */     if (eaz051.equals("1")) {
/*  53 */       sql.append(" select a.eac001,a.aac003,b.aab004,k.akc021,k.eke083,k.eke084,k.aaz308,k.aac001, k.aaz159 ,k.aaz002,to_char(k.aae015,'yyyy-mm-dd hh12:mi:ss') aae015,k.aae016,  c.aae008,a.aac003,c.aae010,c.eac014,c.aae116 from Ac01 a,Ae10 b,Kcid k,Ac60 c where a.aac001 = k.aac001   and k.aaz001 = b.aaz001 and k.aac001=c.aac001(+) and c.eae003(+) = '10' ");
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  58 */       if (!eke054.equals("")) {
/*  59 */         sql.append("  and k.eke054 = '" + eke054 + "'");
/*     */       }
/*  61 */       if (!eke084.equals("")) {
/*  62 */         sql.append("  and k.eke084 = '" + eke084 + "'");
/*     */       }
/*  64 */       if (!eaz002.equals("")) {
/*  65 */         sql.append("  and k.aae016 = '" + eaz002 + "'");
/*     */       }
/*  67 */       if (!aac001.equals("")) {
/*  68 */         sql.append(" and k.aac001 = '" + aac001 + "'");
/*     */       }
/*  70 */       if (!akc021.equals("")) {
/*  71 */         sql.append(" and akc021 = '" + akc021 + "'");
/*     */       }
/*  73 */       if (!aae015beg.equals("")) {
/*  74 */         sql.append(" and  substr(to_char(k.aae015,'yyyymmdd'),1,8) >='" + 
/*  75 */             aae015beg + "'");
/*     */       }
/*  77 */       if (!aae015end.equals("")) {
/*  78 */         sql.append(" and substr(to_char(k.aae015,'yyyymmdd'),1,8) <='" + 
/*  79 */             aae015end + "'");
/*     */       }
/*     */     } else {
/*  82 */       sql.append(" select a.eac001,a.aac003,b.aab004,k.akc021,k.eke083,k.eke084,k.aaz308,k.aac001, k.aaz159 ,k.aaz002,to_char(k.aae015,'yyyy-mm-dd hh12:mi:ss'),k.aae016,  c.aae008,c.aae009,c.aae010,c.eac014,d.aae116  from Ac01 a,Ae10 b,Kcid k,Kc54 c,Ac60 d  where a.aac001 = k.aac001 and k.aaz001 = b.aaz001   and k.aac001=c.aac001(+) and c.aae100(+) = '1' and c.eaz050(+) = '2'  and k.aac001=d.aac001(+) and d.eae003(+) = '10' ");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  89 */       if (!eke054.equals("")) {
/*  90 */         sql.append("  and k.eke054 = '" + eke054 + "'");
/*     */       }
/*  92 */       if (!eke084.equals("")) {
/*  93 */         sql.append("  and k.eke084 = '" + eke084 + "'");
/*     */       }
/*  95 */       if (!eaz002.equals("")) {
/*  96 */         sql.append("  and k.aae016 = '" + eaz002 + "'");
/*     */       }
/*  98 */       if (!aac001.equals("")) {
/*  99 */         sql.append(" and k.aac001 = '" + aac001 + "'");
/*     */       }
/* 101 */       if (!akc021.equals("")) {
/* 102 */         sql.append(" and k.akc021 = '" + akc021 + "'");
/*     */       }
/* 104 */       if (!aae015beg.equals("")) {
/* 105 */         sql.append(" and  substr(to_char(k.aae015,'yyyymmdd'),1,8) >='" + 
/* 106 */             aae015beg + "'");
/*     */       }
/* 108 */       if (!aae015end.equals("")) {
/* 109 */         sql.append(" and substr(to_char(k.aae015,'yyyymmdd'),1,8) <='" + 
/* 110 */             aae015end + "'");
/*     */       }
/*     */     } 
/* 113 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/* 114 */     List<?> queryList = sQLQuery.list();
/* 115 */     if (queryList.size() < 0) {
/* 116 */       throw new AppException("娌℃湁淇℃伅锛?);
/*     */     }
/* 118 */     return queryList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void retiredSave(MedtijianverifyBSDTO bsdto) throws AppException {
/* 123 */     HBSession sess = HBUtil.getHBSession();
/* 124 */     String eaz003 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 125 */     Date eaz004 = HBUtil.getSysdate();
/*     */     
/* 127 */     String flag = bsdto.getFlag();
/* 128 */     Long aaz002 = null;
/*     */     try {
/* 130 */       aaz002 = BusinessLogBS.initializeBusLog("K10059", "2");
/* 131 */     } catch (Exception e) {
/* 132 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 134 */     JSONArray jList = JSONArray.fromObject(bsdto.getGrid1Data());
/* 135 */     if (flag.equals(Long.toString(1L))) {
/* 136 */       for (int i = 0; i < jList.size(); i++) {
/* 137 */         JSONObject jo = jList.getJSONObject(i);
/* 138 */         if (jo.get("check") != null && jo.getBoolean("check")) {
/*     */           
/* 140 */           String eke084 = jList.getJSONObject(i).getString("eke084");
/* 141 */           Long aac001 = Long.valueOf(jList.getJSONObject(i).getLong("aac001"));
/*     */ 
/*     */           
/* 144 */           String eaz051 = jList.getJSONObject(i).getString("eaz051");
/* 145 */           Long aaz308 = Long.valueOf(jList.getJSONObject(i).getLong("aaz308"));
/* 146 */           Kcid kcid = new Kcid();
/* 147 */           kcid = (Kcid)sess.load(Kcid.class, aaz308);
/* 148 */           StringBuffer sql = new StringBuffer();
/* 149 */           if (eke084.equals(Long.toString(1L))) {
/* 150 */             Ae02 ae02 = (Ae02)sess.load(Ae02.class, aaz002);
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
/* 163 */             OrgInfoPublicBS oipbs = new OrgInfoPublicBS();
/* 164 */             PersonPublicBS ppbs = new PersonPublicBS();
/*     */             
/* 166 */             FinancePayDTO fp = new FinancePayDTO();
/* 167 */             fp.setAaa121("K10059");
/* 168 */             fp.setAaz002(ae02.getAaz002());
/* 169 */             fp.setAae002(ae02.getAae002());
/* 170 */             fp.setAae145("11");
/*     */             
/* 172 */             PersonPublicDTO personDTO = ppbs.findPersonInfo(kcid.getAac001());
/*     */             
/* 174 */             if (eaz051.equals("1")) {
/* 175 */               sql
/* 176 */                 .append(" from Ac60 where eae003='10' and aac001=" + 
/* 177 */                   aac001);
/*     */               try {
/* 179 */                 Query query = sess.createQuery(sql.toString());
/* 180 */                 Ac60 k = query.list().get(0);
/*     */                 
/* 182 */                 if (k.getAae008().equals("") || 
/* 183 */                   k.getAae008() == null) {
/* 184 */                   fp.setAae008(k.getEaz049());
/*     */                 } else {
/* 186 */                   fp.setAae008(k.getAae008());
/*     */                 } 
/*     */                 
/* 189 */                 fp.setAae009(personDTO.getAac003());
/* 190 */                 fp.setAae010(k.getAae010());
/* 191 */               } catch (Exception e) {
/* 192 */                 throw new AppException("鎵句笉鍒拌浜哄憳鐨勯摱琛岃处鎴蜂俊鎭紒 绀句繚缂栫爜" + 
/* 193 */                     jList.getJSONObject(i).getString(
/* 194 */                       "eac001"));
/*     */               } 
/*     */             } else {
/* 197 */               sql
/* 198 */                 .append(" from Kc54 where eaz050='2' and aae100='1' and aac001=" + 
/* 199 */                   aac001 + "   ");
/*     */               try {
/* 201 */                 Query query = sess.createQuery(sql.toString());
/* 202 */                 Kc54 k = query.list().get(0);
/*     */                 
/* 204 */                 if (k.getAae008().equals("") || 
/* 205 */                   k.getAae008() == null) {
/* 206 */                   fp.setAae008(k.getEaz049());
/*     */                 } else {
/* 208 */                   fp.setAae008(k.getAae008());
/*     */                 } 
/* 210 */                 if (k.getAae009().equals("") || 
/* 211 */                   k.getAae009() == null) {
/* 212 */                   fp.setAae009(k.getEac014());
/*     */                 } else {
/* 214 */                   fp.setAae009(k.getAae009());
/*     */                 } 
/* 216 */                 fp.setAae010(k.getAae010());
/* 217 */               } catch (Exception e) {
/* 218 */                 throw new AppException("鎵句笉鍒拌浜哄憳鐨勯摱琛岃处鎴蜂俊鎭紒 绀句繚缂栫爜" + 
/* 219 */                     jList.getJSONObject(i).getString(
/* 220 */                       "eac001"));
/*     */               } 
/*     */             } 
/*     */             
/* 224 */             fp.setEad031(kcid.getEke083());
/*     */             
/* 226 */             fp.setAac001(kcid.getAac001());
/*     */             
/* 228 */             fp.setAaz001(kcid.getAaz001());
/* 229 */             fp.setAae011(kcid.getAae011());
/*     */             
/* 231 */             FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/*     */             
/* 233 */             SaveOrgInsDTO orgDTO = oipbs.getInfoByAaz001(kcid.getAaz001());
/*     */             
/* 235 */             fpa.setAab019(orgDTO.getAab019());
/* 236 */             fpa.setAab020(orgDTO.getAab020());
/* 237 */             fpa.setAab004(orgDTO.getAab004());
/* 238 */             fpa.setAab001(orgDTO.getAab001());
/*     */ 
/*     */ 
/*     */             
/* 242 */             fpa.setEac001(personDTO.getEac001());
/* 243 */             fpa.setAac003(personDTO.getAac003());
/* 244 */             fpa.setEae021(kcid.getAaz159().toString());
/*     */ 
/*     */             
/* 247 */             fpa.setAaa121(ae02.getAaa121());
/*     */             
/* 249 */             FinancePayItemDTO fpidto = new FinancePayItemDTO();
/*     */ 
/*     */             
/* 252 */             fpidto.setAaa157("301001");
/*     */             
/* 254 */             fpidto.setEad018(kcid.getEke083());
/*     */             
/* 256 */             StringBuffer sb = new StringBuffer();
/* 257 */             JSONObject jsonin = JSONObject.fromObject(fp);
/* 258 */             sb.append(jsonin.toString());
/* 259 */             sb.append(";");
/* 260 */             JSONArray jsonarr = JSONArray.fromObject(fpidto);
/* 261 */             sb.append(jsonarr.toString());
/* 262 */             sb.append(";");
/* 263 */             jsonin = JSONObject.fromObject(fpa);
/* 264 */             sb.append(jsonin.toString());
/* 265 */             String jsonout = (new FinanceInterface())
/* 266 */               .financeinterface(sb.toString());
/* 267 */             JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 268 */             if (jsonobj.getInt("ri_ret") != 0) {
/* 269 */               throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + 
/* 270 */                   jsonobj.getString("rv_msg"));
/*     */             }
/* 272 */             kcid.setEaz002(Long.toString(1L));
/* 273 */             kcid.setAae016("1");
/* 274 */             kcid.setAae014(eaz003);
/* 275 */             kcid.setAae015(eaz004);
/* 276 */             kcid.setAae016(Long.toString(1L));
/* 277 */             sess.update(kcid);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } else {
/* 282 */       for (int i = 0; i < jList.size(); i++) {
/* 283 */         JSONObject jo = jList.getJSONObject(i);
/* 284 */         if (jo.get("check") != null && jo.getBoolean("check")) {
/* 285 */           Kcid kcid = new Kcid();
/* 286 */           kcid = (Kcid)sess.load(Kcid.class, 
/* 287 */               Long.valueOf(jList.getJSONObject(i).getLong("aaz308")));
/* 288 */           kcid.setAaz002(aaz002);
/*     */ 
/*     */           
/* 291 */           kcid.setAae014(eaz003);
/* 292 */           kcid.setAae015(eaz004);
/* 293 */           kcid.setAae016("0");
/* 294 */           sess.update(kcid);
/*     */         } 
/*     */       } 
/*     */     } 
/* 298 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseespecialexpensemgmt\bs\MedtijianverifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
