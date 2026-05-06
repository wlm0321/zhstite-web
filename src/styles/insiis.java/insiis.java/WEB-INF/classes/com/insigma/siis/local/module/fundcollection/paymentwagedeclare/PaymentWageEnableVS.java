/*     */ package WEB.com.insigma.siis.local.module.fundcollection.paymentwagedeclare;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.AC04Fb;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PaymentWageEnableBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.paymentwagedeclare.PaymentWageEnableForm;
/*     */ import com.insigma.siis.local.module.fundcollection.paymentwagedeclare.PaymentWageEnablesDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class PaymentWageEnableVS
/*     */   extends VSSupport
/*     */ {
/*     */   public KeyAndValueDTO getOrgFundPayBase() throws AppException {
/*  40 */     return (new PaymentWageEnableBS()).getOrgFundPayBase();
/*     */   }
/*     */   public void save2(PaymentWageEnableForm form) throws Exception {
/*  43 */     Long aaz002 = null;
/*     */     try {
/*  45 */       aaz002 = BusinessLogBS.initializeBusLog("A20046", "1");
/*  46 */     } catch (Exception e) {
/*  47 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  49 */     JSONArray ac01List = JSONArray.fromObject(form.getAc04Data());
/*  50 */     String str = "";
/*  51 */     for (int i = 0; i < ac01List.size(); i++) {
/*  52 */       JSONObject jObj = ac01List.getJSONObject(i);
/*  53 */       if (str.equals(""))
/*  54 */       { str = (new StringBuilder(String.valueOf(jObj.getLong("numid")))).toString(); }
/*  55 */       else { str = String.valueOf(str) + "," + jObj.getLong("numid"); }
/*     */     
/*  57 */     }  HBSession sess = HBUtil.getHBSession();
/*  58 */     YgBS bsb = new YgBS();
/*  59 */     YgDTO ygdto = new YgDTO();
/*  60 */     ygdto.setAaa121("A20046");
/*  61 */     ygdto.setFunctionid("7b8378a40f6420ff4d86beaca7c864fb");
/*     */     
/*  63 */     ygdto.setSyncStatus("I");
/*  64 */     ygdto.setSystemid("003");
/*  65 */     ygdto.setFromdata("0");
/*  66 */     ygdto.setEae024("0");
/*     */     
/*  68 */     List<AC04Fb> li = sess.createQuery(" from AC04Fb where numid in(" + str + ")").list();
/*  69 */     for (int j = 0; j < li.size(); j++) {
/*  70 */       ygdto.setAac001(((AC04Fb)li.get(j)).getAac001().toString());
/*  71 */       ((AC04Fb)li.get(j)).setFalg("2");
/*  72 */       sess.update(li.get(j));
/*  73 */       bsb.banli(ygdto);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save() throws AppException {
/*  82 */     PaymentWageEnablesDTO sdto = new PaymentWageEnablesDTO();
/*  83 */     Long aaz002 = null;
/*     */     try {
/*  85 */       aaz002 = BusinessLogBS.initializeBusLog("A20013", "1");
/*  86 */     } catch (Exception e) {
/*  87 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  89 */     sdto.setAaz002(aaz002);
/*  90 */     (new PaymentWageEnableBS()).save(sdto);
/*  91 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  98 */     PaymentWageEnableBS bs = new PaymentWageEnableBS();
/*  99 */     HBSession session = HBUtil.getHBSession();
/* 100 */     Query query_aa50 = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 101 */     query_aa50.setLong("aaz002", aaz002.longValue());
/* 102 */     List<Aa50> list_aa50 = query_aa50.list();
/* 103 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 104 */     for (int i = 0; i < list_aa50.size(); i++) {
/*     */       
/* 106 */       Aa50 aa50 = list_aa50.get(i);
/* 107 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/*     */         
/* 109 */         Ac20DTO ac20dto = bs.saveToAc20(aa50.getAaz308());
/* 110 */         ac20dto.setEaz132("2");
/* 111 */         list_ac20.add(ac20dto);
/*     */       } 
/*     */     } 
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
/* 128 */     (new ArchivesPublicBS()).entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     
/*     */     try {
/* 131 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 132 */     } catch (Exception e) {
/* 133 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\paymentwagedeclare\PaymentWageEnableVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
