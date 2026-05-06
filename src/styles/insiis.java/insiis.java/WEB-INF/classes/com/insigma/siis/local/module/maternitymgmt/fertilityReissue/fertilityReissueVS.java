/*     */ package WEB.com.insigma.siis.local.module.maternitymgmt.fertilityReissue;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.module.maternitymgmt.fertilityReissue.fertilityReissueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ public class fertilityReissueVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String getTxxx(String aac001) {
/*  29 */     HBSession sess = HBUtil.getHBSession();
/*  30 */     String sql = "select a.eaz047 from ac82 a,ac83 b where aac001='" + aac001 + "' and a.eaz047=b.eaz047 and eae003=40";
/*  31 */     List<E> list = sess.createSQLQuery(sql).list();
/*  32 */     if (list.size() > 0) {
/*  33 */       return list.get(0).toString();
/*     */     }
/*  35 */     return "";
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
/*     */   public BankAccountInfoDTO getBankAccountInfo(Long aaz001) throws AppException {
/*  47 */     return BankAccountInfoBS.getBankAccountInfo(aaz001, "240");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getBankAcc(String aae136) throws AppException {
/*  57 */     return BankAccountPublic.getBankAcc(aae136);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(fertilityReissueDTO fertilityReissuedto) throws Exception {
/*  63 */     Long aaz002 = BusinessLogBS.initializeBusLog("M10013", "2");
/*  64 */     JSONArray jList = JSONArray.fromObject(fertilityReissuedto.getBenefitList2Data());
/*     */ 
/*     */     
/*  67 */     SysCal syscal = new SysCal();
/*     */     
/*  69 */     fertilityReissuedto.setAae002(syscal.getPyym());
/*  70 */     fertilityReissuedto.setAaz002(aaz002);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  75 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */     
/*  77 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*  78 */     for (int i = 0; i < jList.size(); i++) {
/*  79 */       JSONObject jObj = jList.getJSONObject(i);
/*  80 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/*     */       
/*  82 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  83 */       if (jObj.getString("aaa036Name").equals("鐢熻偛娲ヨ创(璋冩暣)")) {
/*  84 */         onceBenefitItemDTO.setAaa036("400006");
/*  85 */       } else if (jObj.getString("aaa036Name").equals("鐢熻偛鍖荤枟璐?锛堣皟鏁达級")) {
/*     */         
/*  87 */         onceBenefitItemDTO.setAaa036("400007");
/*  88 */       } else if (jObj.getString("aaa036Name").equals("璁″垝鐢熻偛鎵嬫湳璐癸紙璋冩暣锛?)) {
/*  89 */         onceBenefitItemDTO.setAaa036("400008");
/*     */       } else {
/*     */         
/*  92 */         onceBenefitItemDTO.setAaa036("400009");
/*     */       } 
/*  94 */       onceBenefitItemDTO.setAae019(Double.valueOf(jObj.getDouble("benefit")));
/*  95 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/*  96 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/*  97 */       onceBenefitItemDTO.setEac062(new Long(1L));
/*  98 */       onceBenefitItemDTO.setEac063(Double.valueOf(jObj.getDouble("benefit")));
/*  99 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 102 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 103 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 105 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 106 */     BeanUtil.propertyCopy(fertilityReissuedto, onceBenefitDTO);
/* 107 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 108 */     onceBenefitDTO.setEae003("40");
/* 109 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 110 */     onceBenefitEventBS.save();
/*     */     
/* 112 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 116 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 127 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\fertilityReissue\fertilityReissueVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
