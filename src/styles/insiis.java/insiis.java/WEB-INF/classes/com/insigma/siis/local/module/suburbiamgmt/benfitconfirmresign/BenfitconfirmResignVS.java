/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.benfitconfirmresign;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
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
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenfitconfirmResignBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.IcncDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.ListDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmDTO;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.benfitconfirmresign.BenfitconfirmResignFormDTO;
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
/*     */ public class BenfitconfirmResignVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<HistoryPayInfoDTO> retrieveHisPayInfo(Long aac001, Long eaz047) throws AppException {
/*  43 */     return (new AllAroundQueryBS()).retrieveHisPayInfo(aac001, eaz047);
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
/*  55 */     Benfitconfirm222BS bs = new Benfitconfirm222BS();
/*  56 */     return bs.basicVerify(aac001);
/*     */   }
/*     */   
/*     */   public OldBenfitconfirmDTO searchperson(Long aac001) throws AppException {
/*  60 */     BenfitconfirmResignBS bs = new BenfitconfirmResignBS();
/*  61 */     return bs.searchperson(aac001);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<IcncDTO> search222person(Long aac001) throws AppException {
/*  66 */     BenfitconfirmResignBS bs = new BenfitconfirmResignBS();
/*  67 */     return bs.searchresignperson(aac001);
/*     */   }
/*     */   
/*     */   public OldBenfitconfirmDTO countcal(Long aac001, Long eae007, String aac013, String enc010, Long aae201) throws AppException {
/*  71 */     BenfitconfirmResignBS bs = new BenfitconfirmResignBS();
/*  72 */     return bs.calculateBenefit(aac001, eae007, aac013, enc010, aae201);
/*     */   }
/*     */   
/*     */   public void save(BenfitconfirmResignFormDTO benefitConfirmFormDTO) throws AppException {
/*  76 */     Long now_time = (new SysCal()).getPyym();
/*  77 */     Benfitconfirm222SaveDTO saveDTO = new Benfitconfirm222SaveDTO();
/*  78 */     Long aaz002 = null;
/*  79 */     aaz002 = BusinessLogBS.initializeBusLog("T20034", "2");
/*  80 */     saveDTO.setEie002("1");
/*  81 */     List<ListDTO> list = new ArrayList<ListDTO>();
/*  82 */     Long eae007 = Long.valueOf(benefitConfirmFormDTO.getEae007());
/*     */     
/*  84 */     if (eae007.longValue() < 201201L) {
/*  85 */       eae007 = Long.valueOf(201201L);
/*     */     }
/*  87 */     JSONArray jList = JSONArray.fromObject(benefitConfirmFormDTO.getListData());
/*  88 */     for (int i = 0; i < jList.size(); i++) {
/*  89 */       JSONObject jo = jList.getJSONObject(i);
/*  90 */       ListDTO listDTO = new ListDTO();
/*  91 */       listDTO.setAaa036(jo.getString("aaa036"));
/*  92 */       listDTO.setAae019(Double.valueOf(jo.getDouble("aae019")));
/*  93 */       list.add(listDTO);
/*     */     } 
/*     */     
/*  96 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICN1");
/*     */     
/*  98 */     SysCal syscal = new SysCal();
/*  99 */     BeanUtil.propertyCopy(benefitConfirmFormDTO, saveDTO);
/* 100 */     saveDTO.setAaz002(aaz002);
/* 101 */     saveDTO.setAaz308(aaz308);
/* 102 */     saveDTO.setAae002(syscal.getPyym());
/* 103 */     saveDTO.setAae199(benefitConfirmFormDTO.getAaz001());
/* 104 */     saveDTO.setAae140("12");
/* 105 */     saveDTO.setEnc006(Double.valueOf(0.0D));
/*     */ 
/*     */     
/* 108 */     BenfitconfirmResignBS bs = new BenfitconfirmResignBS();
/* 109 */     bs.setSavedto(saveDTO);
/* 110 */     bs.checkJubaoStatus(saveDTO.getAac001());
/*     */     
/* 112 */     List<BenefitConfirmItemDTO> items = new ArrayList<BenefitConfirmItemDTO>();
/* 113 */     BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 114 */     for (int k = 0; k < list.size(); k++) {
/* 115 */       BenefitConfirmItemDTO dto1 = new BenefitConfirmItemDTO();
/* 116 */       dto1.setAaz308(aaz308);
/* 117 */       dto1.setAaa036(((ListDTO)list.get(k)).getAaa036());
/* 118 */       dto1.setAae019(((ListDTO)list.get(k)).getAae019());
/* 119 */       items.add(dto1);
/*     */     } 
/*     */     
/* 122 */     bs.setItems(items);
/*     */     
/* 124 */     bs.save();
/*     */ 
/*     */ 
/*     */     
/* 128 */     if (saveDTO.getEac063() != null) {
/*     */       
/* 130 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/* 131 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */       
/* 133 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 134 */       BeanUtil.propertyCopy(saveDTO, onceBenefitDTO);
/* 135 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 136 */       onceBenefitDTO.setEae003("12");
/* 137 */       onceBenefitDTO.setAaz001(saveDTO.getAae199());
/* 138 */       onceBenefitDTO.setEac046(benefitConfirmFormDTO.getEac063());
/* 139 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */ 
/*     */       
/* 143 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 144 */       for (int j = 0; j < list.size(); j++) {
/* 145 */         if (((ListDTO)list.get(j)).getAaa036().equals("122904") || (
/* 146 */           (ListDTO)list.get(j)).getAaa036().equals("122609") || (
/* 147 */           (ListDTO)list.get(j)).getAaa036().equals("122901") || (
/* 148 */           (ListDTO)list.get(j)).getAaa036().equals("122902") || (
/* 149 */           (ListDTO)list.get(j)).getAaa036().equals("122903")) {
/*     */           
/* 151 */           OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 152 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 153 */           onceBenefitItemDTO.setAaa036(((ListDTO)list.get(j)).getAaa036());
/* 154 */           onceBenefitItemDTO.setAae019(((ListDTO)list.get(j)).getAae019());
/* 155 */           onceBenefitItemDTO.setAae041(eae007);
/* 156 */           onceBenefitItemDTO.setAae042(null);
/* 157 */           onceBenefitItemDTO.setEac062(benefitConfirmFormDTO.getEac062());
/* 158 */           onceBenefitItemDTO.setEac063(benefitConfirmFormDTO.getEac063());
/* 159 */           onceBenefitList.add(onceBenefitItemDTO);
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 165 */       onceBenefitEventBS.setItems(onceBenefitList);
/* 166 */       onceBenefitEventBS.save();
/*     */     } 
/*     */     
/* 169 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 175 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 187 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */     
/* 189 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\benfitconfirmresign\BenfitconfirmResignVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
