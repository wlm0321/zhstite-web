/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.medtijiancalreverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.MedtijiancalreverifyBS;
/*     */ import com.insigma.siis.local.business.common.bs.MedtijiancalreverifyBSDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kcid;
/*     */ import com.insigma.siis.local.module.medicalmgmt.medtijiancalreverify.MetijiancalreverifyVSDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.HibernateException;
/*     */ import org.hibernate.Query;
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
/*     */ public class MedtijiancalreverifyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<?> queryByRetype(String eke054, String aae016, String aac001, String akc021) throws AppException {
/*  52 */     return (new MedtijiancalreverifyBS()).queryByRetype(eke054, aae016, aac001, akc021);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveRetype(MetijiancalreverifyVSDTO vsdto) throws AppException {
/*  58 */     String eaz003 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  59 */     Date eaz004 = HBUtil.getSysdate();
/*  60 */     Long aaz002 = BusinessLogBS.initializeBusLog("K10060", "2");
/*  61 */     HBSession sess = HBUtil.getHBSession();
/*  62 */     MedtijiancalreverifyBSDTO bsdto = new MedtijiancalreverifyBSDTO();
/*  63 */     CopyIgnoreProperty.copy(vsdto, bsdto);
/*  64 */     String aae014 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  65 */     Date aae015 = HBUtil.getSysdate();
/*  66 */     JSONArray jList = JSONArray.fromObject(bsdto.getGrid1Data());
/*  67 */     String falg = vsdto.getFalg();
/*  68 */     if (falg.equals(Long.toString(1L))) {
/*  69 */       for (int i = 0; i < jList.size(); i++) {
/*  70 */         JSONObject jo = jList.getJSONObject(i);
/*  71 */         if (!jo.get("check").equals("") && jo.getBoolean("check")) {
/*  72 */           Long aac001 = Long.valueOf(jList.getJSONObject(i).getLong("aac001"));
/*  73 */           Kcid kcid = new Kcid();
/*  74 */           Long aaz308 = Long.valueOf(jList.getJSONObject(i).getLong("aaz308"));
/*  75 */           kcid = (Kcid)sess.load(Kcid.class, aaz308);
/*  76 */           kcid.setAaz002(aaz002);
/*  77 */           kcid.setAae016(Long.toString(1L));
/*  78 */           kcid.setAae014(aae014);
/*  79 */           kcid.setAae015(aae015);
/*  80 */           sess.update(kcid);
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  85 */           String eke084 = jList.getJSONObject(i).getString("eke084");
/*  86 */           if (eke084.equals(Long.toString(1L))) {
/*  87 */             Ae02 ae02 = (Ae02)sess.load(Ae02.class, aaz002);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  97 */             OrgInfoPublicBS oipbs = new OrgInfoPublicBS();
/*     */             
/*  99 */             FinancePayDTO fp = new FinancePayDTO();
/* 100 */             fp.setAaa121(ae02.getAaa121());
/* 101 */             fp.setAaz002(ae02.getAaz002());
/* 102 */             fp.setAae002(ae02.getAae002());
/* 103 */             fp.setAae145("11");
/* 104 */             StringBuffer sql = new StringBuffer();
/* 105 */             sql.append(" from Ac60 where aac001=" + aac001 + "   ");
/*     */             try {
/* 107 */               Query query = sess.createQuery(sql.toString());
/* 108 */               Ac60 k = query.list().get(0);
/*     */               
/* 110 */               fp.setAae008(k.getAae008());
/* 111 */               fp.setAae009(k.getAae009());
/* 112 */               fp.setAae010(k.getAae010());
/* 113 */             } catch (HibernateException e) {
/*     */               
/* 115 */               throw new AppException("鎵句笉鍒拌浜哄憳鐨勯摱琛岃处鎴蜂俊鎭紒 绀句繚缂栫爜 " + jList.getJSONObject(i).getString("eac001"));
/*     */             } 
/*     */             
/* 118 */             fp.setEad031(kcid.getEke083());
/*     */             
/* 120 */             fp.setAac001(kcid.getAac001());
/*     */ 
/*     */             
/* 123 */             fp.setAaz001(kcid.getAaz001());
/* 124 */             fp.setAae011(kcid.getAae011());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 130 */             FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/* 131 */             PersonPublicBS ppbs = new PersonPublicBS();
/* 132 */             fpa.setAab019(oipbs.getInfoByAaz001(kcid.getAaz001()).getAab019());
/* 133 */             fpa.setAab020(oipbs.getInfoByAaz001(kcid.getAaz001()).getAab020());
/* 134 */             fpa.setAab004(oipbs.getInfoByAaz001(kcid.getAaz001()).getAab004());
/* 135 */             fpa.setAab001(oipbs.getInfoByAaz001(kcid.getAaz001()).getAab001());
/* 136 */             fpa.setEac001(ppbs.findPersonInfo(kcid.getAac001()).getEac001());
/* 137 */             fpa.setAac003(ppbs.findPersonInfo(kcid.getAac001()).getAac003());
/* 138 */             fpa.setEae021(kcid.getAaz159().toString());
/*     */ 
/*     */             
/* 141 */             fpa.setAaa121(ae02.getAaa121());
/*     */             
/* 143 */             FinancePayItemDTO fpidto = new FinancePayItemDTO();
/* 144 */             String subAab019 = fpa.getAab019().substring(0, 1);
/*     */             
/* 146 */             fpidto.setAaa157("100021");
/*     */             
/* 148 */             fpidto.setEad018(kcid.getEke083());
/*     */ 
/*     */ 
/*     */             
/* 152 */             StringBuffer sb = new StringBuffer();
/* 153 */             JSONObject jsonin = JSONObject.fromObject(fp);
/* 154 */             sb.append(jsonin.toString());
/* 155 */             sb.append(";");
/* 156 */             JSONArray jsonarr = JSONArray.fromObject(fpidto);
/* 157 */             sb.append(jsonarr.toString());
/* 158 */             sb.append(";");
/* 159 */             jsonin = JSONObject.fromObject(fpa);
/* 160 */             sb.append(jsonin.toString());
/* 161 */             String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 162 */             JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 163 */             if (jsonobj.getInt("ri_ret") != 0) {
/* 164 */               throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */             }
/* 166 */             kcid.setEaz002(Long.toString(1L));
/* 167 */             kcid.setEaz003(eaz003);
/* 168 */             kcid.setAaz002(aaz002);
/* 169 */             kcid.setEaz004(eaz004);
/* 170 */             kcid.setAae014(eaz003);
/* 171 */             kcid.setAae015(eaz004);
/* 172 */             kcid.setAae016(Long.toString(1L));
/* 173 */             sess.update(kcid);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } else {
/* 178 */       for (int i = 0; i < jList.size(); i++) {
/* 179 */         JSONObject jo = jList.getJSONObject(i);
/* 180 */         if (!jo.get("check").equals("") && jo.getBoolean("check")) {
/* 181 */           Kcid kcid = new Kcid();
/* 182 */           Long aaz308 = Long.valueOf(jList.getJSONObject(i).getLong("aaz308"));
/* 183 */           kcid = (Kcid)sess.load(Kcid.class, aaz308);
/* 184 */           kcid.setAaz002(aaz002);
/* 185 */           kcid.setAae016(Long.toString(0L));
/* 186 */           kcid.setAae014(aae014);
/* 187 */           kcid.setAae015(aae015);
/* 188 */           kcid.setEaz002(null);
/* 189 */           sess.update(kcid);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 194 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medtijiancalreverify\MedtijiancalreverifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
