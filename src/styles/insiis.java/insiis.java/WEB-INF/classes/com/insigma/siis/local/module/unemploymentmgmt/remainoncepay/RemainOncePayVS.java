/*     */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.remainoncepay;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.unemployment.bs.RelationDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.RemainOncePayDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.RemainOncePayEventBS;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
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
/*     */ public class RemainOncePayVS
/*     */   extends VSSupport
/*     */ {
/*     */   public RemainOncePayDTO retriveInfo(Long aac001) throws AppException {
/*  35 */     return (new RemainOncePayEventBS()).retriveInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(RemainOncePayDTO remainOncePayDTO) throws AppException {
/*  44 */     Long aaz002 = BusinessLogBS.initializeBusLog("J10014", "2");
/*  45 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "JCA6");
/*  46 */     Long aae002 = (new SysCal()).getPyym();
/*  47 */     remainOncePayDTO.setAaz308(aaz308);
/*  48 */     remainOncePayDTO.setAae002(aae002);
/*  49 */     remainOncePayDTO.setAaz002(aaz002);
/*  50 */     Long aaz159 = (new RemainOncePayEventBS()).retriveAaz159(remainOncePayDTO.getAac001());
/*  51 */     remainOncePayDTO.setAaz159(aaz159);
/*  52 */     RelationDTO relationDTO = new RelationDTO();
/*  53 */     BeanUtil.propertyCopy(remainOncePayDTO, relationDTO);
/*  54 */     RemainOncePayEventBS remainOncePayEventBS = new RemainOncePayEventBS();
/*  55 */     remainOncePayEventBS.setRemainOncePayDTO(remainOncePayDTO);
/*  56 */     remainOncePayEventBS.setRelationDTO(relationDTO);
/*     */     
/*  58 */     if (remainOncePayEventBS.checkAae116(remainOncePayDTO.getAac001()).booleanValue()) {
/*  59 */       BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/*  60 */       BeanUtil.propertyCopy(remainOncePayDTO, benefitChangeDTO);
/*  61 */       Long aaz308_acd7 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*  62 */       benefitChangeDTO.setAaz308(aaz308_acd7);
/*  63 */       benefitChangeDTO.setEae003("50");
/*  64 */       benefitChangeDTO.setEac059("4003");
/*  65 */       benefitChangeDTO.setEac060("400305");
/*  66 */       benefitChangeDTO.setEac061((new SysCal()).getPjym());
/*  67 */       remainOncePayEventBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */     } 
/*  69 */     remainOncePayEventBS.save();
/*     */ 
/*     */     
/*  72 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*  73 */     Long aaz308_once = BusinessLogBS.initializeBusEvent(aaz002, "ACD1");
/*  74 */     OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  75 */     onceBenefitItemDTO.setAaz308(aaz308_once);
/*     */     
/*  77 */     onceBenefitItemDTO.setAaa036("500001");
/*  78 */     onceBenefitItemDTO.setAae019(remainOncePayDTO.getAjc151());
/*     */     
/*  80 */     onceBenefitItemDTO.setAae041(remainOncePayDTO.getEae007());
/*     */     
/*  82 */     onceBenefitItemDTO.setAae042(remainOncePayDTO.getEae008());
/*     */     
/*  84 */     onceBenefitItemDTO.setEac062(remainOncePayDTO.getEjc011());
/*  85 */     onceBenefitItemDTO.setEac063(Double.valueOf(remainOncePayDTO.getAjc151().doubleValue() * remainOncePayDTO.getEjc011().longValue()));
/*  86 */     onceBenefitList.add(onceBenefitItemDTO);
/*  87 */     OnceBenefitItemDTO onceBenefitItemDTO1 = new OnceBenefitItemDTO();
/*  88 */     onceBenefitItemDTO1.setAaz308(aaz308_once);
/*  89 */     onceBenefitItemDTO1.setAaa036("500002");
/*  90 */     onceBenefitItemDTO1.setAae019(remainOncePayDTO.getAjc076());
/*     */     
/*  92 */     onceBenefitItemDTO1.setAae041(remainOncePayDTO.getEae007());
/*     */     
/*  94 */     onceBenefitItemDTO1.setAae042(remainOncePayDTO.getEae008());
/*     */     
/*  96 */     onceBenefitItemDTO1.setEac062(remainOncePayDTO.getEjc011());
/*  97 */     onceBenefitItemDTO1.setEac063(Double.valueOf(remainOncePayDTO.getAjc076().doubleValue() * remainOncePayDTO.getEjc011().longValue()));
/*  98 */     onceBenefitList.add(onceBenefitItemDTO1);
/*     */ 
/*     */ 
/*     */     
/* 102 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 103 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */     
/* 106 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 107 */     BeanUtil.propertyCopy(remainOncePayDTO, onceBenefitDTO);
/* 108 */     onceBenefitDTO.setAaz308(aaz308_once);
/* 109 */     onceBenefitDTO.setEae003("50");
/* 110 */     onceBenefitDTO.setEac046(remainOncePayDTO.getEac046());
/* 111 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 112 */     onceBenefitEventBS.save();
/* 113 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 121 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*     */     
/* 142 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\remainoncepay\RemainOncePayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
