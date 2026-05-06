/*     */ package WEB.com.insigma.siis.local.business.dependant.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac83;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.dependant.bs.BankBackDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.ArchivesQueryPayDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Acda;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BankBackBS
/*     */   extends BSSupport
/*     */ {
/*     */   private BankBackDTO bankBackDTO;
/*     */   
/*     */   public BankBackDTO getBankBackDTO() {
/*  37 */     return this.bankBackDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBankBackDTO(BankBackDTO bankBackDTO) {
/*  42 */     this.bankBackDTO = bankBackDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public BankBackDTO loadPayInfo(Long aac001) throws AppException {
/*  47 */     HBSession sess = HBUtil.getHBSession();
/*  48 */     Query query = sess.createQuery("from Ac60 a where a.id.aac001=:aac001  and a.id.eae003 like '9%'").setLong("aac001", aac001.longValue());
/*  49 */     List<Ac60> list = query.list();
/*  50 */     if (list.size() < 1) {
/*  51 */       throw new AppException("鏈壘鍒扮ぞ浼氭晳鍔╃浉鍏冲緟閬囦俊鎭紒");
/*     */     }
/*  53 */     Ac60 ac60 = list.get(0);
/*  54 */     Ab01 ab01 = (Ab01)sess.load(Ab01.class, ac60.getAaz001());
/*  55 */     Ae10 ae10 = (Ae10)sess.load(Ae10.class, ac60.getAaz001());
/*  56 */     BankBackDTO dto = new BankBackDTO();
/*     */     
/*  58 */     dto.setAab001(ab01.getAab001());
/*  59 */     dto.setAab004(ae10.getAab004());
/*  60 */     dto.setEae007(ac60.getEae007().toString());
/*     */     
/*  62 */     query = sess.createQuery("from Ac82 a where a.aac001=:aac001 and a.eae003 like '9%'").setLong("aac001", aac001.longValue());
/*  63 */     List<Ac82> list_Ac82 = query.list();
/*  64 */     List<ArchivesQueryPayDTO> list_pay = new ArrayList<ArchivesQueryPayDTO>();
/*     */     
/*  66 */     for (Ac82 i : list_Ac82) {
/*  67 */       ArchivesQueryPayDTO PayDTO = new ArchivesQueryPayDTO();
/*  68 */       PayDTO.setEaz047(i.getEaz047());
/*  69 */       PayDTO.setAae002(i.getAae002());
/*  70 */       PayDTO.setEae003(i.getEae003());
/*  71 */       PayDTO.setEac046(i.getEac046());
/*  72 */       PayDTO.setAae008(i.getAae008());
/*  73 */       PayDTO.setAae010(i.getAae010());
/*  74 */       list_pay.add(PayDTO);
/*     */     } 
/*     */     
/*  77 */     dto.setList(list_pay);
/*  78 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  85 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  87 */     String hql = "from Acda a where a.eaz047=:eaz047 ";
/*  88 */     Query query = session.createQuery(hql);
/*  89 */     List<ArchivesQueryPayDTO> list_Back = this.bankBackDTO.getList();
/*     */ 
/*     */ 
/*     */     
/*  93 */     Long aaz002 = BusinessLogBS.initializeBusLog("I20011", "2");
/*  94 */     Long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1");
/*     */     
/*  96 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*  97 */     BenefitItemDTO benefitItemDTO = new BenefitItemDTO();
/*     */     
/*  99 */     String hql_ac83 = "from Ac83 a where a.eaz047=:eaz047 ";
/* 100 */     Query query_ac83 = session.createQuery(hql_ac83);
/* 101 */     Double eac046 = Double.valueOf(0.0D);
/* 102 */     Long aaz001 = Long.valueOf(0L);
/*     */     
/* 104 */     for (int i = 0; i < list_Back.size(); i++) {
/* 105 */       query.setLong("eaz047", ((ArchivesQueryPayDTO)list_Back.get(i)).getEaz047().longValue());
/* 106 */       List<Acda> list = query.list();
/*     */       
/* 108 */       if (!list.isEmpty()) {
/* 109 */         Acda acda = list.get(0);
/* 110 */         acda.setEaz999("1");
/* 111 */         session.update(acda);
/* 112 */         session.flush();
/*     */       } else {
/* 114 */         Acda acda1 = new Acda();
/* 115 */         acda1.setEaz047(((ArchivesQueryPayDTO)list_Back.get(i)).getEaz047());
/* 116 */         acda1.setAae002(((ArchivesQueryPayDTO)list_Back.get(i)).getAae002());
/* 117 */         acda1.setAac001(this.bankBackDTO.getAac001());
/* 118 */         acda1.setEae003(((ArchivesQueryPayDTO)list_Back.get(i)).getEae003());
/* 119 */         acda1.setEaz999("1");
/* 120 */         session.save(acda1);
/*     */       } 
/*     */ 
/*     */       
/* 124 */       query_ac83.setLong("eaz047", ((ArchivesQueryPayDTO)list_Back.get(i)).getEaz047().longValue());
/* 125 */       List<Ac83> list_ac83 = query_ac83.list();
/*     */       
/* 127 */       for (Ac83 ac83 : list_ac83) {
/* 128 */         OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 129 */         onceBenefitItemDTO.setAaa036(ac83.getAaa036());
/* 130 */         onceBenefitItemDTO.setAaz308(one_benefit_aaz308);
/* 131 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 132 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 133 */         onceBenefitItemDTO.setAae019(Double.valueOf(0.0D));
/* 134 */         onceBenefitItemDTO.setAae041(ac83.getEac064());
/* 135 */         onceBenefitItemDTO.setAae042(ac83.getEac064());
/* 136 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 137 */         onceBenefitItemDTO.setEac063(Double.valueOf(-ac83.getAae019().doubleValue()));
/* 138 */         onceBenefitList.add(onceBenefitItemDTO);
/* 139 */         eac046 = Double.valueOf(eac046.doubleValue() - ac83.getAae019().doubleValue());
/*     */       } 
/*     */       
/* 142 */       Ac82 ac82 = (Ac82)session.load(Ac82.class, ((ArchivesQueryPayDTO)list_Back.get(i)).getEaz047());
/* 143 */       aaz001 = ac82.getAaz001();
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 148 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 149 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 151 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 152 */     onceBenefitDTO.setAaz308(one_benefit_aaz308);
/* 153 */     onceBenefitDTO.setEae003("92");
/* 154 */     onceBenefitDTO.setAaz002(aaz002);
/* 155 */     onceBenefitDTO.setAae002((new SysCal()).getPyym());
/* 156 */     onceBenefitDTO.setAac001(this.bankBackDTO.getAac001());
/* 157 */     onceBenefitDTO.setAaz001(aaz001);
/* 158 */     onceBenefitDTO.setAaz159(Long.valueOf(0L));
/* 159 */     onceBenefitDTO.setAae145("21");
/* 160 */     onceBenefitDTO.setEac046(eac046);
/* 161 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 162 */     onceBenefitEventBS.save();
/* 163 */     onceBenefitEventBS.load(one_benefit_aaz308);
/* 164 */     onceBenefitEventBS.audit();
/*     */     
/* 166 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\dependant\bs\BankBackBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
