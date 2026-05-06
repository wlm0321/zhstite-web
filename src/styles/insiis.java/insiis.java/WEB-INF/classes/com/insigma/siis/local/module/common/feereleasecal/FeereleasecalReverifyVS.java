/*     */ package WEB.com.insigma.siis.local.module.common.feereleasecal;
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
/*     */ import com.insigma.siis.local.business.benefitpay.bs.MedicalOnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.MedicalOnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.MedicalOnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.FeereleasecalReverifyBS;
/*     */ import com.insigma.siis.local.business.common.bs.FeereleasecalReverifyBSDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kc40;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kcic;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kc54;
/*     */ import com.insigma.siis.local.module.common.feereleasecal.FeereleasecalReverifyVSDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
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
/*     */ public class FeereleasecalReverifyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<?> queryByRetype(String eke054, String aae016) throws AppException {
/*  51 */     return (new FeereleasecalReverifyBS()).queryByRetype(eke054, aae016);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveRetype(FeereleasecalReverifyVSDTO vsdto) throws AppException {
/*  57 */     Long aaz002 = BusinessLogBS.initializeBusLog("K10003", "2");
/*  58 */     HBSession sess = HBUtil.getHBSession();
/*  59 */     FeereleasecalReverifyBSDTO bsdto = new FeereleasecalReverifyBSDTO();
/*  60 */     CopyIgnoreProperty.copy(vsdto, bsdto);
/*  61 */     String aae014 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  62 */     Date aae015 = HBUtil.getSysdate();
/*  63 */     JSONArray jList = JSONArray.fromObject(bsdto.getGrid1Data());
/*  64 */     String falg = vsdto.getFalg();
/*  65 */     if (falg.equals(Long.toString(1L))) {
/*  66 */       for (int i = 0; i < jList.size(); i++) {
/*  67 */         JSONObject jo = jList.getJSONObject(i);
/*  68 */         if (!jo.get("check").equals("") && jo.getBoolean("check")) {
/*  69 */           Kcic kcic = new Kcic();
/*  70 */           Long aaz308 = Long.valueOf(jList.getJSONObject(i).getLong("aaz308"));
/*  71 */           kcic = (Kcic)sess.load(Kcic.class, aaz308);
/*  72 */           kcic.setAaz002(aaz002);
/*  73 */           kcic.setAae016(Long.toString(1L));
/*  74 */           kcic.setAae014(aae014);
/*  75 */           kcic.setAae015(aae015);
/*  76 */           sess.update(kcic);
/*     */           
/*  78 */           Kc40 kc40 = new Kc40();
/*  79 */           Long aac001 = Long.valueOf(jList.getJSONObject(i).getLong("aac001"));
/*  80 */           Double eke083 = Double.valueOf(jList.getJSONObject(i).getDouble("eke083"));
/*  81 */           kc40 = sess.createQuery("from Kc40 t where t.aac001 = '" + aac001 + "'  and aae001= " + kcic.getEke054()).list().get(0);
/*  82 */           kc40.setEkc096(eke083);
/*  83 */           sess.update(kc40);
/*     */ 
/*     */           
/*  86 */           String eke084 = jList.getJSONObject(i).getString("eke084");
/*  87 */           if (eke084.equals(Long.toString(2L))) {
/*  88 */             MedicalOnceBenefitEventBS bs = new MedicalOnceBenefitEventBS();
/*  89 */             MedicalOnceBenefitDTO DTO = new MedicalOnceBenefitDTO();
/*  90 */             MedicalOnceBenefitItemDTO itemDTO = new MedicalOnceBenefitItemDTO();
/*  91 */             itemDTO.setAac001(Long.valueOf(jList.getJSONObject(i).getLong("aac001")));
/*  92 */             itemDTO.setEac046(Double.valueOf(jList.getJSONObject(i).getDouble("eke083")));
/*  93 */             List<MedicalOnceBenefitItemDTO> list = new ArrayList<MedicalOnceBenefitItemDTO>();
/*  94 */             list.add(itemDTO);
/*  95 */             DTO.setAaz002(aaz002);
/*  96 */             itemDTO.setAaa111("1");
/*  97 */             itemDTO.setAaa036("101346");
/*  98 */             DTO.setList(list);
/*  99 */             bs.setMedicalOnceBenefitDTO(DTO);
/* 100 */             bs.save();
/* 101 */             StringBuffer sql = new StringBuffer();
/* 102 */             sql.append(" update aa50 set aae016='1' where aaz002=" + aaz002);
/* 103 */             HBUtil.executeUpdate(sql.toString());
/*     */           
/*     */           }
/*     */           else {
/*     */ 
/*     */             
/* 109 */             Ae02 ae02 = (Ae02)sess.load(Ae02.class, aaz002);
/* 110 */             OrgInfoPublicBS oipbs = new OrgInfoPublicBS();
/* 111 */             FinancePayDTO fp = new FinancePayDTO();
/* 112 */             fp.setAaa121(ae02.getAaa121());
/* 113 */             fp.setAae002(ae02.getAae002());
/* 114 */             StringBuffer sql = new StringBuffer();
/* 115 */             if (eke084.equals(Long.toString(1L))) {
/* 116 */               fp.setAae145("11");
/* 117 */               sql.append(" from Kc54 where aac001=" + aac001 + " and aae100='1' order by eaz050 asc,eke100 desc");
/*     */               
/*     */               try {
/* 120 */                 Query query = sess.createQuery(sql.toString());
/* 121 */                 if (query.list().size() == 0) {
/* 122 */                   throw new AppException("鎵句笉鍒拌浜哄憳鐨勯摱琛岃处鎴蜂俊鎭紒" + aac001);
/*     */                 }
/* 124 */                 Kc54 k = query.list().get(0);
/*     */                 
/* 126 */                 fp.setAae008(k.getAae008());
/* 127 */                 fp.setAae009(k.getAae009());
/* 128 */                 fp.setAae010(k.getAae010());
/* 129 */               } catch (HibernateException e) {
/*     */                 
/* 131 */                 throw new AppException("鎵句笉鍒拌浜哄憳鐨勯摱琛岃处鎴蜂俊鎭紒" + aac001);
/*     */               } 
/*     */             } else {
/* 134 */               fp.setAae145("12");
/*     */             } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 144 */             fp.setEad031(kcic.getEke083());
/* 145 */             fp.setAaz001(kcic.getAaz001());
/* 146 */             fp.setAac001(kcic.getAac001());
/* 147 */             fp.setAae011(kcic.getAae011());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 156 */             FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/* 157 */             PersonPublicBS ppbs = new PersonPublicBS();
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 162 */             fpa.setEae021(kcic.getAaz159().toString());
/* 163 */             fpa.setAab019(oipbs.getInfoByAaz001(kcic.getAaz001()).getAab019());
/* 164 */             if (oipbs.getInfoByAaz001(kcic.getAaz001()).getAab019().equals("00")) {
/* 165 */               fpa.setAab019("10");
/*     */             }
/* 167 */             fpa.setAaa121(ae02.getAaa121());
/*     */ 
/*     */             
/* 170 */             fpa.setAab004(oipbs.getInfoByAaz001(kcic.getAaz001()).getAab004());
/* 171 */             fpa.setAab001(oipbs.getInfoByAaz001(kcic.getAaz001()).getAab001());
/* 172 */             fpa.setEac001(ppbs.findPersonInfo(kcic.getAac001()).getEac001());
/* 173 */             fpa.setAac003(ppbs.findPersonInfo(kcic.getAac001()).getAac003());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 179 */             FinancePayItemDTO fpidto = new FinancePayItemDTO();
/*     */ 
/*     */             
/* 182 */             fpidto.setEad018(kcic.getEke083());
/* 183 */             fpidto.setAaa157("100021");
/*     */ 
/*     */             
/* 186 */             StringBuffer sb = new StringBuffer();
/* 187 */             JSONObject jsonin = JSONObject.fromObject(fp);
/* 188 */             sb.append(jsonin.toString());
/* 189 */             sb.append(";");
/* 190 */             JSONArray jsonarr = JSONArray.fromObject(fpidto);
/* 191 */             sb.append(jsonarr.toString());
/* 192 */             sb.append(";");
/* 193 */             jsonin = JSONObject.fromObject(fpa);
/* 194 */             sb.append(jsonin.toString());
/* 195 */             String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 196 */             JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 197 */             if (jsonobj.getInt("ri_ret") != 0) {
/* 198 */               throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } else {
/* 204 */       for (int i = 0; i < jList.size(); i++) {
/* 205 */         JSONObject jo = jList.getJSONObject(i);
/* 206 */         if (!jo.get("check").equals("") && jo.getBoolean("check")) {
/* 207 */           Kcic kcic = new Kcic();
/* 208 */           Long aaz308 = Long.valueOf(jList.getJSONObject(i).getLong("aaz308"));
/* 209 */           kcic = (Kcic)sess.load(Kcic.class, aaz308);
/* 210 */           kcic.setAaz002(aaz002);
/* 211 */           kcic.setAae016(Long.toString(0L));
/* 212 */           kcic.setAae014(aae014);
/* 213 */           kcic.setAae015(aae015);
/* 214 */           kcic.setEaz002(null);
/* 215 */           sess.update(kcic);
/*     */         } 
/*     */       } 
/*     */     } 
/* 219 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\feereleasecal\FeereleasecalReverifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
