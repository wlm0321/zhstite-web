/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.benfitconfirmresignagain;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.HistoryPayInfoDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.AllAroundQueryBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.Benfitconfirm222BS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.Benfitconfirm222SaveDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenfitconfirmResignAgainBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.IcncDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.ListDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmDTO;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.benfitconfirmresignagain.BenfitconfirmResignAgainFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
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
/*     */ public class BenfitconfirmResignAgainVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<HistoryPayInfoDTO> retrieveHisPayInfo(Long aac001, Long eaz047) throws AppException {
/*  42 */     return (new AllAroundQueryBS()).retrieveHisPayInfo(aac001, eaz047);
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
/*     */   public List<OldBenfitconfirmDTO> basicVerify(Long aac001) throws AppException {
/*  54 */     Benfitconfirm222BS bs = new Benfitconfirm222BS();
/*  55 */     return bs.basicVerify(aac001);
/*     */   }
/*     */   
/*     */   public OldBenfitconfirmDTO searchperson(Long aac001) throws AppException {
/*  59 */     BenfitconfirmResignAgainBS bs = new BenfitconfirmResignAgainBS();
/*  60 */     return bs.searchperson(aac001);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<IcncDTO> search222person(Long aac001) throws AppException {
/*  65 */     BenfitconfirmResignAgainBS bs = new BenfitconfirmResignAgainBS();
/*  66 */     return bs.searchresignperson(aac001);
/*     */   }
/*     */   
/*     */   public OldBenfitconfirmDTO countcal(Long aac001, Long eae007, String aac013, String enc010, Long aae201) throws AppException {
/*  70 */     BenfitconfirmResignAgainBS bs = new BenfitconfirmResignAgainBS();
/*  71 */     return bs.calculateBenefit(aac001, eae007, aac013, enc010, aae201);
/*     */   }
/*     */   
/*     */   public void save(BenfitconfirmResignAgainFormDTO benefitConfirmFormDTO) throws AppException {
/*  75 */     Long now_time = (new SysCal()).getPyym();
/*  76 */     Benfitconfirm222SaveDTO saveDTO = new Benfitconfirm222SaveDTO();
/*  77 */     Long aaz002 = null;
/*  78 */     aaz002 = BusinessLogBS.initializeBusLog("T20034", "2");
/*  79 */     saveDTO.setEie002("1");
/*  80 */     List<ListDTO> list = new ArrayList<ListDTO>();
/*  81 */     Long eae007 = Long.valueOf(benefitConfirmFormDTO.getEae007());
/*     */     
/*  83 */     if (eae007.longValue() < 201201L) {
/*  84 */       eae007 = Long.valueOf(201201L);
/*     */     }
/*  86 */     JSONArray jList = JSONArray.fromObject(benefitConfirmFormDTO.getListData());
/*  87 */     for (int i = 0; i < jList.size(); i++) {
/*  88 */       JSONObject jo = jList.getJSONObject(i);
/*  89 */       ListDTO listDTO = new ListDTO();
/*  90 */       listDTO.setAaa036(jo.getString("aaa036"));
/*  91 */       listDTO.setAae019(Double.valueOf(jo.getDouble("aae019")));
/*  92 */       list.add(listDTO);
/*     */     } 
/*     */     
/*  95 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICN1");
/*     */     
/*  97 */     SysCal syscal = new SysCal();
/*  98 */     BeanUtil.propertyCopy(benefitConfirmFormDTO, saveDTO);
/*  99 */     saveDTO.setAaz002(aaz002);
/* 100 */     saveDTO.setAaz308(aaz308);
/* 101 */     saveDTO.setAae002(syscal.getPyym());
/* 102 */     saveDTO.setAae199(benefitConfirmFormDTO.getAaz001());
/* 103 */     saveDTO.setAae140("12");
/* 104 */     saveDTO.setEnc006(Double.valueOf(0.0D));
/*     */ 
/*     */     
/* 107 */     BenfitconfirmResignAgainBS bs = new BenfitconfirmResignAgainBS();
/* 108 */     bs.setSavedto(saveDTO);
/* 109 */     bs.checkJubaoStatus(saveDTO.getAac001());
/*     */     
/* 111 */     List<BenefitConfirmItemDTO> items = new ArrayList<BenefitConfirmItemDTO>();
/* 112 */     BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 113 */     for (int k = 0; k < list.size(); k++) {
/* 114 */       BenefitConfirmItemDTO dto1 = new BenefitConfirmItemDTO();
/* 115 */       dto1.setAaz308(aaz308);
/* 116 */       dto1.setAaa036(((ListDTO)list.get(k)).getAaa036());
/* 117 */       dto1.setAae019(((ListDTO)list.get(k)).getAae019());
/* 118 */       items.add(dto1);
/*     */     } 
/*     */     
/* 121 */     bs.setItems(items);
/*     */     
/* 123 */     bs.save();
/*     */ 
/*     */ 
/*     */     
/* 127 */     if (saveDTO.getEac063() != null) {
/*     */       
/* 129 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/* 130 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */       
/* 132 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 133 */       BeanUtil.propertyCopy(saveDTO, onceBenefitDTO);
/* 134 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 135 */       onceBenefitDTO.setEae003("12");
/* 136 */       onceBenefitDTO.setAaz001(saveDTO.getAae199());
/* 137 */       onceBenefitDTO.setEac046(benefitConfirmFormDTO.getEac063());
/* 138 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */ 
/*     */       
/* 142 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 143 */       for (int j = 0; j < list.size(); j++) {
/* 144 */         if (((ListDTO)list.get(j)).getAaa036().equals("122904") || (
/* 145 */           (ListDTO)list.get(j)).getAaa036().equals("122609") || (
/* 146 */           (ListDTO)list.get(j)).getAaa036().equals("122901") || (
/* 147 */           (ListDTO)list.get(j)).getAaa036().equals("122902") || (
/* 148 */           (ListDTO)list.get(j)).getAaa036().equals("122903")) {
/*     */           
/* 150 */           OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 151 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 152 */           onceBenefitItemDTO.setAaa036(((ListDTO)list.get(j)).getAaa036());
/* 153 */           onceBenefitItemDTO.setAae019(((ListDTO)list.get(j)).getAae019());
/* 154 */           onceBenefitItemDTO.setAae041(eae007);
/* 155 */           onceBenefitItemDTO.setAae042(null);
/* 156 */           onceBenefitItemDTO.setEac062(benefitConfirmFormDTO.getEac062());
/* 157 */           onceBenefitItemDTO.setEac063(benefitConfirmFormDTO.getEac063());
/* 158 */           onceBenefitList.add(onceBenefitItemDTO);
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 164 */       onceBenefitEventBS.setItems(onceBenefitList);
/* 165 */       onceBenefitEventBS.save();
/*     */     } 
/*     */     
/* 168 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 174 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 186 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\benfitconfirmresignagain\BenfitconfirmResignAgainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
