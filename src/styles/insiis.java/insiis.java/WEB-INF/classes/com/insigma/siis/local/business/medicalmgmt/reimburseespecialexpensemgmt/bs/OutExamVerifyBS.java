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
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kcid;
/*     */ import com.insigma.siis.local.module.medicalmgmt.outexamverify.OutExamVerifyDTO;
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
/*     */ public class OutExamVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> retiredQuery(String eke054, String eke084, String eaz002, String aac001, String akc021, String aae015beg, String aae015end, String eaz051) throws AppException {
/*  36 */     HBSession sess = HBUtil.getHBSession();
/*  37 */     StringBuffer sql = new StringBuffer();
/*  38 */     if (eaz051.equals("1")) {
/*  39 */       sql.append(" select a.eac001,a.aac003,b.aab004,k.akc021,k.eke083,k.eke084,k.aaz308,k.aac001,k.aaz159,k.aaz002,  to_char(k.aae015,'yyyy-mm-dd hh12:mi:ss') aae015,k.aae016,c.aae008,a.aac003,c.aae010,c.eac014,c.aae116  from Ac01 a,Ae10 b,Kcid k,Ac60 c where a.aac001 = k.aac001   and k.aaz001 = b.aaz001 and k.aac001=c.aac001(+) and c.eae003(+) = '10' ");
/*     */ 
/*     */ 
/*     */       
/*  43 */       if (!eke054.equals("")) {
/*  44 */         sql.append("  and k.eke054 = '" + eke054 + "'");
/*     */       }
/*  46 */       if (!eke084.equals("")) {
/*  47 */         sql.append("  and k.eke084 = '" + eke084 + "'");
/*     */       }
/*  49 */       if (!eaz002.equals("")) {
/*  50 */         sql.append("  and k.aae016 = '" + eaz002 + "'");
/*     */       }
/*  52 */       if (!aac001.equals("")) {
/*  53 */         sql.append(" and k.aac001 = '" + aac001 + "'");
/*     */       }
/*  55 */       if (!akc021.equals("")) {
/*  56 */         sql.append(" and akc021 = '" + akc021 + "'");
/*     */       }
/*  58 */       if (!aae015beg.equals("")) {
/*  59 */         sql.append(" and  substr(to_char(k.aae015,'yyyymmdd'),1,8) >='" + aae015beg + "'");
/*     */       }
/*  61 */       if (!aae015end.equals("")) {
/*  62 */         sql.append(" and substr(to_char(k.aae015,'yyyymmdd'),1,8) <='" + aae015end + "'");
/*     */       }
/*     */     } else {
/*  65 */       sql.append(" select a.eac001,a.aac003,b.aab004,k.akc021,k.eke083,k.eke084,k.aaz308,k.aac001,k.aaz159,k.aaz002,  to_char(k.aae015,'yyyy-mm-dd hh12:mi:ss'),k.aae016,c.aae008,c.aae009,c.aae010,c.eac014,d.aae116  from Ac01 a,Ae10 b,Kcid k,Kc54 c,Ac60 d where a.aac001 = k.aac001 and k.aaz001 = b.aaz001  and k.aac001=c.aac001(+) and c.aae100(+)='1' and c.eaz050(+)='2' and k.aac001=d.aac001(+) and d.eae003(+)='10' ");
/*     */ 
/*     */ 
/*     */       
/*  69 */       if (!eke054.equals("")) {
/*  70 */         sql.append("  and k.eke054 = '" + eke054 + "'");
/*     */       }
/*  72 */       if (!eke084.equals("")) {
/*  73 */         sql.append("  and k.eke084 = '" + eke084 + "'");
/*     */       }
/*  75 */       if (!eaz002.equals("")) {
/*  76 */         sql.append("  and k.aae016 = '" + eaz002 + "'");
/*     */       }
/*  78 */       if (!aac001.equals("")) {
/*  79 */         sql.append(" and k.aac001 = '" + aac001 + "'");
/*     */       }
/*  81 */       if (!akc021.equals("")) {
/*  82 */         sql.append(" and akc021 = '" + akc021 + "'");
/*     */       }
/*  84 */       if (!aae015beg.equals("")) {
/*  85 */         sql.append(" and  substr(to_char(k.aae015,'yyyymmdd'),1,8) >='" + aae015beg + "'");
/*     */       }
/*  87 */       if (!aae015end.equals("")) {
/*  88 */         sql.append(" and substr(to_char(k.aae015,'yyyymmdd'),1,8) <='" + aae015end + "'");
/*     */       }
/*     */     } 
/*  91 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  92 */     List<?> queryList = sQLQuery.list();
/*  93 */     if (queryList.size() < 0) {
/*  94 */       throw new AppException("娌℃湁淇℃伅锛?);
/*     */     }
/*  96 */     return queryList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void retiredSave(OutExamVerifyDTO dto) throws AppException {
/* 101 */     HBSession sess = HBUtil.getHBSession();
/* 102 */     String eaz003 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 103 */     Date eaz004 = HBUtil.getSysdate();
/* 104 */     String flag = dto.getFlag();
/* 105 */     Long aaz002 = null;
/*     */     try {
/* 107 */       aaz002 = BusinessLogBS.initializeBusLog("K10059", "2");
/* 108 */     } catch (Exception e) {
/* 109 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 111 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 112 */     if (flag.equals(Long.toString(1L))) {
/* 113 */       for (int i = 0; i < jList.size(); i++) {
/* 114 */         JSONObject jo = jList.getJSONObject(i);
/* 115 */         if (jo.get("check") != null && jo.getBoolean("check")) {
/*     */           
/* 117 */           String eke084 = jList.getJSONObject(i).getString("eke084");
/* 118 */           Long aac001 = Long.valueOf(jList.getJSONObject(i).getLong("aac001"));
/* 119 */           String eaz051 = jList.getJSONObject(i).getString("eaz051");
/* 120 */           Long aaz308 = Long.valueOf(jList.getJSONObject(i).getLong("aaz308"));
/* 121 */           Kcid kcid = new Kcid();
/* 122 */           kcid = (Kcid)sess.load(Kcid.class, aaz308);
/* 123 */           StringBuffer sql = new StringBuffer();
/* 124 */           if (eke084.equals(Long.toString(1L))) {
/* 125 */             Ae02 ae02 = (Ae02)sess.load(Ae02.class, aaz002);
/*     */ 
/*     */             
/* 128 */             OrgInfoPublicBS oipbs = new OrgInfoPublicBS();
/* 129 */             PersonPublicBS ppbs = new PersonPublicBS();
/*     */             
/* 131 */             FinancePayDTO fp = new FinancePayDTO();
/* 132 */             fp.setAaa121("K10059");
/* 133 */             fp.setAaz002(ae02.getAaz002());
/* 134 */             fp.setAae002(ae02.getAae002());
/* 135 */             fp.setAae145("11");
/*     */             
/* 137 */             PersonPublicDTO personDTO = ppbs.findPersonInfo(kcid.getAac001());
/*     */             
/* 139 */             if (eaz051.equals("1")) {
/* 140 */               sql.append(" from Ac60 where eae003='10' and aac001=" + aac001);
/*     */               try {
/* 142 */                 Query query = sess.createQuery(sql.toString());
/* 143 */                 Ac60 k = query.list().get(0);
/*     */                 
/* 145 */                 if (k.getAae008().equals("") || k.getAae008() == null) {
/* 146 */                   fp.setAae008(k.getEaz049());
/*     */                 } else {
/* 148 */                   fp.setAae008(k.getAae008());
/*     */                 } 
/*     */                 
/* 151 */                 fp.setAae009(personDTO.getAac003());
/* 152 */                 fp.setAae010(k.getAae010());
/* 153 */               } catch (Exception e) {}
/*     */             }
/*     */             else {
/*     */               
/* 157 */               sql.append(" from Kc54 where eaz050='2' and aae100='1' and aac001=" + aac001 + "   ");
/*     */               try {
/* 159 */                 Query query = sess.createQuery(sql.toString());
/* 160 */                 Kc54 k = query.list().get(0);
/*     */                 
/* 162 */                 if (k.getAae008().equals("") || k.getAae008() == null) {
/* 163 */                   fp.setAae008(k.getEaz049());
/*     */                 } else {
/* 165 */                   fp.setAae008(k.getAae008());
/*     */                 } 
/* 167 */                 if (k.getAae009().equals("") || k.getAae009() == null) {
/* 168 */                   fp.setAae009(k.getEac014());
/*     */                 } else {
/* 170 */                   fp.setAae009(k.getAae009());
/*     */                 } 
/* 172 */                 fp.setAae010(k.getAae010());
/* 173 */               } catch (Exception e) {}
/*     */             } 
/*     */ 
/*     */ 
/*     */             
/* 178 */             fp.setEad031(kcid.getEke083());
/*     */             
/* 180 */             fp.setAac001(kcid.getAac001());
/*     */             
/* 182 */             fp.setAaz001(kcid.getAaz001());
/* 183 */             fp.setAae011(kcid.getAae011());
/*     */             
/* 185 */             FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/*     */             
/* 187 */             SaveOrgInsDTO orgDTO = oipbs.getInfoByAaz001(kcid.getAaz001());
/*     */             
/* 189 */             fpa.setAab019(orgDTO.getAab019());
/* 190 */             fpa.setAab020(orgDTO.getAab020());
/* 191 */             fpa.setAab004(orgDTO.getAab004());
/* 192 */             fpa.setAab001(orgDTO.getAab001());
/*     */             
/* 194 */             fpa.setEac001(personDTO.getEac001());
/* 195 */             fpa.setAac003(personDTO.getAac003());
/* 196 */             fpa.setEae021(kcid.getAaz159().toString());
/* 197 */             fpa.setAaa121(ae02.getAaa121());
/*     */             
/* 199 */             FinancePayItemDTO fpidto = new FinancePayItemDTO();
/*     */             
/* 201 */             fpidto.setAaa157("301001");
/*     */             
/* 203 */             fpidto.setEad018(kcid.getEke083());
/*     */             
/* 205 */             StringBuffer sb = new StringBuffer();
/* 206 */             JSONObject jsonin = JSONObject.fromObject(fp);
/* 207 */             sb.append(jsonin.toString());
/* 208 */             sb.append(";");
/* 209 */             JSONArray jsonarr = JSONArray.fromObject(fpidto);
/* 210 */             sb.append(jsonarr.toString());
/* 211 */             sb.append(";");
/* 212 */             jsonin = JSONObject.fromObject(fpa);
/* 213 */             sb.append(jsonin.toString());
/* 214 */             String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 215 */             JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 216 */             if (jsonobj.getInt("ri_ret") != 0) {
/* 217 */               throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */             }
/* 219 */             kcid.setEaz002(Long.toString(1L));
/* 220 */             kcid.setAae016("1");
/* 221 */             kcid.setAae014(eaz003);
/* 222 */             kcid.setAae015(eaz004);
/* 223 */             kcid.setAae016(Long.toString(1L));
/* 224 */             sess.update(kcid);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } else {
/* 229 */       for (int i = 0; i < jList.size(); i++) {
/* 230 */         JSONObject jo = jList.getJSONObject(i);
/* 231 */         if (jo.get("check") != null && jo.getBoolean("check")) {
/* 232 */           Kcid kcid = new Kcid();
/* 233 */           kcid = (Kcid)sess.load(Kcid.class, Long.valueOf(jList.getJSONObject(i).getLong("aaz308")));
/* 234 */           kcid.setAaz002(aaz002);
/* 235 */           kcid.setAae014(eaz003);
/* 236 */           kcid.setAae015(eaz004);
/* 237 */           kcid.setAae016("2");
/* 238 */           sess.update(kcid);
/*     */         } 
/*     */       } 
/*     */     } 
/* 242 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseespecialexpensemgmt\bs\OutExamVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
