/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.rebenfitconfirm222;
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
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.Benfitconfirm222SaveDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.ListDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.ReBenfitconfirm222BS;
/*     */ import com.insigma.siis.local.module.oldagemgmt.chengxiangjubao.Icn8DTO;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.rebenfitconfirm222.ReBenfitconfirm222FormDTO;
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
/*     */ public class ReBenfitconfirm222VS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<HistoryPayInfoDTO> retrieveHisPayInfo(Long aac001, Long eaz047) throws AppException {
/*  37 */     return (new AllAroundQueryBS()).retrieveHisPayInfo(aac001, eaz047);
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
/*  49 */     ReBenfitconfirm222BS bs = new ReBenfitconfirm222BS();
/*  50 */     return bs.basicVerify(aac001);
/*     */   }
/*     */   
/*     */   public OldBenfitconfirmDTO searchperson(Long aac001) throws AppException {
/*  54 */     ReBenfitconfirm222BS bs = new ReBenfitconfirm222BS();
/*  55 */     return bs.searchperson(aac001);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Icn8DTO> search222person(Long aac001) throws AppException {
/*  60 */     ReBenfitconfirm222BS bs = new ReBenfitconfirm222BS();
/*  61 */     return bs.search222person(aac001);
/*     */   }
/*     */   
/*     */   public OldBenfitconfirmDTO countcal(Long aac001, Long eae007, String aac013, String enc010, Long aae201) throws AppException {
/*  65 */     ReBenfitconfirm222BS bs = new ReBenfitconfirm222BS();
/*  66 */     return bs.calculateBenefit(aac001, eae007, aac013, enc010, aae201);
/*     */   }
/*     */   
/*     */   public void save(ReBenfitconfirm222FormDTO benefitConfirmFormDTO) throws AppException {
/*  70 */     Long now_time = (new SysCal()).getPyym();
/*  71 */     Benfitconfirm222SaveDTO saveDTO = new Benfitconfirm222SaveDTO();
/*  72 */     Long aaz002 = null;
/*  73 */     aaz002 = BusinessLogBS.initializeBusLog("T20029", "2");
/*  74 */     saveDTO.setEie002("1");
/*  75 */     List<ListDTO> list = new ArrayList<ListDTO>();
/*  76 */     JSONArray jList = JSONArray.fromObject(benefitConfirmFormDTO.getListData());
/*  77 */     for (int i = 0; i < jList.size(); i++) {
/*  78 */       JSONObject jo = jList.getJSONObject(i);
/*  79 */       ListDTO listDTO = new ListDTO();
/*  80 */       listDTO.setAaa036(jo.getString("aaa036"));
/*  81 */       listDTO.setAae019(Double.valueOf(jo.getDouble("aae019")));
/*  82 */       list.add(listDTO);
/*     */     } 
/*     */     
/*  85 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICN1");
/*     */     
/*  87 */     SysCal syscal = new SysCal();
/*  88 */     BeanUtil.propertyCopy(benefitConfirmFormDTO, saveDTO);
/*  89 */     saveDTO.setAaz002(aaz002);
/*  90 */     saveDTO.setAaz308(aaz308);
/*  91 */     saveDTO.setAae002(syscal.getPyym());
/*  92 */     saveDTO.setAae199(benefitConfirmFormDTO.getAaz001());
/*  93 */     saveDTO.setAae140("12");
/*  94 */     saveDTO.setEnc006(Double.valueOf(0.0D));
/*     */ 
/*     */     
/*  97 */     ReBenfitconfirm222BS bs = new ReBenfitconfirm222BS();
/*  98 */     bs.setSavedto(saveDTO);
/*     */     
/* 100 */     List<BenefitConfirmItemDTO> items = new ArrayList<BenefitConfirmItemDTO>();
/* 101 */     BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 102 */     for (int k = 0; k < list.size(); k++) {
/* 103 */       BenefitConfirmItemDTO dto1 = new BenefitConfirmItemDTO();
/* 104 */       dto1.setAaz308(aaz308);
/* 105 */       dto1.setAaa036(((ListDTO)list.get(k)).getAaa036());
/* 106 */       dto1.setAae019(((ListDTO)list.get(k)).getAae019());
/* 107 */       items.add(dto1);
/*     */     } 
/*     */     
/* 110 */     bs.setItems(items);
/*     */     
/* 112 */     bs.save();
/*     */ 
/*     */ 
/*     */     
/* 116 */     if (saveDTO.getEac063() != null) {
/*     */       
/* 118 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/* 119 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */       
/* 121 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 122 */       BeanUtil.propertyCopy(saveDTO, onceBenefitDTO);
/* 123 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 124 */       onceBenefitDTO.setEae003("12");
/* 125 */       onceBenefitDTO.setAaz001(saveDTO.getAae199());
/* 126 */       onceBenefitDTO.setEac046(benefitConfirmFormDTO.getEac063());
/* 127 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */ 
/*     */       
/* 131 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 132 */       for (int j = 0; j < list.size(); j++) {
/* 133 */         if (((ListDTO)list.get(j)).getAaa036().equals("122595") || (
/* 134 */           (ListDTO)list.get(j)).getAaa036().equals("122596") || (
/* 135 */           (ListDTO)list.get(j)).getAaa036().equals("122597") || (
/* 136 */           (ListDTO)list.get(j)).getAaa036().equals("122598") || (
/* 137 */           (ListDTO)list.get(j)).getAaa036().equals("122599") || (
/* 138 */           (ListDTO)list.get(j)).getAaa036().equals("122600") || (
/* 139 */           (ListDTO)list.get(j)).getAaa036().equals("122601") || (
/* 140 */           (ListDTO)list.get(j)).getAaa036().equals("122602") || (
/* 141 */           (ListDTO)list.get(j)).getAaa036().equals("122603") || (
/* 142 */           (ListDTO)list.get(j)).getAaa036().equals("122604")) {
/* 143 */           OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 144 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 145 */           onceBenefitItemDTO.setAaa036(((ListDTO)list.get(j)).getAaa036());
/* 146 */           onceBenefitItemDTO.setAae019(((ListDTO)list.get(j)).getAae019());
/* 147 */           onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 148 */           onceBenefitItemDTO.setAae042(null);
/* 149 */           onceBenefitItemDTO.setEac062(benefitConfirmFormDTO.getEac062());
/* 150 */           onceBenefitItemDTO.setEac063(benefitConfirmFormDTO.getEac063());
/* 151 */           onceBenefitList.add(onceBenefitItemDTO);
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 157 */       onceBenefitEventBS.setItems(onceBenefitList);
/* 158 */       onceBenefitEventBS.save();
/*     */     } 
/*     */     
/* 161 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 167 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 179 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\rebenfitconfirm222\ReBenfitconfirm222VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
