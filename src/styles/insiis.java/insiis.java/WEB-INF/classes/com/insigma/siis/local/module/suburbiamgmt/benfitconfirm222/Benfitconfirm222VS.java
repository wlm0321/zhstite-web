/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.benfitconfirm222;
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
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.ListDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmDTO;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.oldagemgmt.chengxiangjubao.Icn8DTO;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.benfitconfirm222.Benfitconfirm222FormDTO;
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
/*     */ public class Benfitconfirm222VS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<HistoryPayInfoDTO> retrieveHisPayInfo(Long aac001, Long eaz047) throws AppException {
/*  41 */     return (new AllAroundQueryBS()).retrieveHisPayInfo(aac001, eaz047);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OldBenfitconfirmDTO> basicVerify(Long aac001) throws AppException {
/*  52 */     Benfitconfirm222BS bs = new Benfitconfirm222BS();
/*  53 */     return bs.basicVerify(aac001);
/*     */   }
/*     */   
/*     */   public OldBenfitconfirmDTO searchperson(Long aac001) throws AppException {
/*  57 */     Benfitconfirm222BS bs = new Benfitconfirm222BS();
/*  58 */     return bs.searchperson(aac001);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Icn8DTO> search222person(Long aac001) throws AppException {
/*  63 */     Benfitconfirm222BS bs = new Benfitconfirm222BS();
/*  64 */     return bs.search222person(aac001);
/*     */   }
/*     */   
/*     */   public OldBenfitconfirmDTO countcal(Long aac001, Long eae007, String aac013, String enc010, Long aae201) throws AppException {
/*  68 */     Benfitconfirm222BS bs = new Benfitconfirm222BS();
/*  69 */     return bs.calculateBenefit(aac001, eae007, aac013, enc010, aae201);
/*     */   }
/*     */   
/*     */   public void save(Benfitconfirm222FormDTO benefitConfirmFormDTO) throws AppException {
/*  73 */     Long now_time = (new SysCal()).getPyym();
/*  74 */     Benfitconfirm222SaveDTO saveDTO = new Benfitconfirm222SaveDTO();
/*  75 */     Long aaz002 = null;
/*  76 */     aaz002 = BusinessLogBS.initializeBusLog("T20029", "2");
/*  77 */     saveDTO.setEie002("1");
/*  78 */     List<ListDTO> list = new ArrayList<ListDTO>();
/*     */     
/*  80 */     JSONArray jList = JSONArray.fromObject(benefitConfirmFormDTO.getListData());
/*  81 */     for (int i = 0; i < jList.size(); i++) {
/*  82 */       JSONObject jo = jList.getJSONObject(i);
/*  83 */       ListDTO listDTO = new ListDTO();
/*  84 */       listDTO.setAaa036(jo.getString("aaa036"));
/*  85 */       listDTO.setAae019(Double.valueOf(jo.getDouble("aae019")));
/*  86 */       list.add(listDTO);
/*     */     } 
/*     */     
/*  89 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICN1");
/*     */     
/*  91 */     SysCal syscal = new SysCal();
/*  92 */     BeanUtil.propertyCopy(benefitConfirmFormDTO, saveDTO);
/*  93 */     saveDTO.setAaz002(aaz002);
/*  94 */     saveDTO.setAaz308(aaz308);
/*  95 */     saveDTO.setAae002(syscal.getPyym());
/*  96 */     saveDTO.setAae199(benefitConfirmFormDTO.getAaz001());
/*  97 */     saveDTO.setAae140("12");
/*  98 */     saveDTO.setEnc006(Double.valueOf(0.0D));
/*     */ 
/*     */     
/* 101 */     Benfitconfirm222BS bs = new Benfitconfirm222BS();
/* 102 */     bs.setSavedto(saveDTO);
/* 103 */     bs.checkJubaoStatus(saveDTO.getAac001());
/*     */     
/* 105 */     List<BenefitConfirmItemDTO> items = new ArrayList<BenefitConfirmItemDTO>();
/* 106 */     BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 107 */     for (int k = 0; k < list.size(); k++) {
/* 108 */       BenefitConfirmItemDTO dto1 = new BenefitConfirmItemDTO();
/* 109 */       dto1.setAaz308(aaz308);
/* 110 */       dto1.setAaa036(((ListDTO)list.get(k)).getAaa036());
/* 111 */       dto1.setAae019(((ListDTO)list.get(k)).getAae019());
/* 112 */       items.add(dto1);
/*     */     } 
/*     */     
/* 115 */     bs.setItems(items);
/*     */     
/* 117 */     bs.save();
/*     */ 
/*     */ 
/*     */     
/* 121 */     if (saveDTO.getEac063() != null) {
/*     */       
/* 123 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/* 124 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */       
/* 126 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 127 */       BeanUtil.propertyCopy(saveDTO, onceBenefitDTO);
/* 128 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 129 */       onceBenefitDTO.setEae003("12");
/* 130 */       onceBenefitDTO.setAaz001(saveDTO.getAae199());
/* 131 */       onceBenefitDTO.setEac046(benefitConfirmFormDTO.getEac063());
/* 132 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */ 
/*     */       
/* 136 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 137 */       for (int j = 0; j < list.size(); j++) {
/* 138 */         if (((ListDTO)list.get(j)).getAaa036().equals("122595") || (
/* 139 */           (ListDTO)list.get(j)).getAaa036().equals("122596") || (
/* 140 */           (ListDTO)list.get(j)).getAaa036().equals("122597") || (
/* 141 */           (ListDTO)list.get(j)).getAaa036().equals("122598") || (
/* 142 */           (ListDTO)list.get(j)).getAaa036().equals("122599") || (
/* 143 */           (ListDTO)list.get(j)).getAaa036().equals("122600") || (
/* 144 */           (ListDTO)list.get(j)).getAaa036().equals("122601") || (
/* 145 */           (ListDTO)list.get(j)).getAaa036().equals("122602") || (
/* 146 */           (ListDTO)list.get(j)).getAaa036().equals("122603") || (
/* 147 */           (ListDTO)list.get(j)).getAaa036().equals("122604")) {
/* 148 */           OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 149 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 150 */           onceBenefitItemDTO.setAaa036(((ListDTO)list.get(j)).getAaa036());
/* 151 */           onceBenefitItemDTO.setAae019(((ListDTO)list.get(j)).getAae019());
/* 152 */           onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 153 */           onceBenefitItemDTO.setAae042(null);
/* 154 */           onceBenefitItemDTO.setEac062(benefitConfirmFormDTO.getEac062());
/* 155 */           onceBenefitItemDTO.setEac063(benefitConfirmFormDTO.getEac063());
/* 156 */           onceBenefitList.add(onceBenefitItemDTO);
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 162 */       onceBenefitEventBS.setItems(onceBenefitList);
/* 163 */       onceBenefitEventBS.save();
/*     */     } 
/*     */     
/* 166 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 172 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 184 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */     
/* 186 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\benfitconfirm222\Benfitconfirm222VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
