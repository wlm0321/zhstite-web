/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Acda;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ public class BankBackBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private List<BankAccountInfoDTO> items;
/*     */   
/*     */   public List<BankAccountInfoDTO> getItems() {
/*  34 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BankAccountInfoDTO> items) {
/*  38 */     this.items = items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  56 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  58 */     String hql = "from Acda a where a.eaz047=:eaz047 ";
/*  59 */     Query query = session.createQuery(hql);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  64 */     Long aaz002 = BusinessLogBS.initializeBusLog("I20011", "2");
/*  65 */     Long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1");
/*     */     
/*  67 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*  68 */     BenefitItemDTO benefitItemDTO = new BenefitItemDTO();
/*     */ 
/*     */     
/*  71 */     Double eac046 = Double.valueOf(0.0D);
/*  72 */     Long aaz001 = Long.valueOf(0L);
/*  73 */     Long aac001 = Long.valueOf(0L);
/*  74 */     String eae003 = "";
/*  75 */     for (BankAccountInfoDTO dto : this.items) {
/*  76 */       query.setLong("eaz047", dto.getEaz047().longValue());
/*  77 */       List<Acda> list = query.list();
/*  78 */       aac001 = dto.getAac001();
/*     */       
/*  80 */       if (!list.isEmpty()) {
/*  81 */         Acda acda = list.get(0);
/*  82 */         acda.setEaz999("1");
/*     */         
/*  84 */         session.update(acda);
/*  85 */         session.flush();
/*     */       } else {
/*  87 */         Acda acda1 = new Acda();
/*  88 */         BeanUtil.propertyCopy(dto, acda1);
/*  89 */         acda1.setEae003("12");
/*  90 */         acda1.setEaz999("1");
/*  91 */         acda1.setAac001(dto.getAac001());
/*  92 */         session.save(acda1);
/*     */       } 
/*  94 */       Ac82 ac82 = (Ac82)session.load(Ac82.class, dto.getEaz047());
/*  95 */       aaz001 = ac82.getAaz001();
/*  96 */       eae003 = ac82.getEae003();
/*     */       
/*  98 */       String sql_ac83 = "select a.aaa036,sum(a.aae019) aae019,min(eac064) begin,max(eac064) end from Ac83 a where a.eaz047=" + dto.getEaz047() + " group by a.aaa036";
/*  99 */       SQLQuery sQLQuery = session.createSQLQuery(sql_ac83);
/* 100 */       String aaa036 = "";
/* 101 */       Double aae019 = Double.valueOf(0.0D);
/* 102 */       Long aae041 = Long.valueOf(0L);
/* 103 */       Long aae042 = Long.valueOf(0L);
/* 104 */       Iterator<Object[]> ite = sQLQuery.list().iterator();
/* 105 */       if (ite.hasNext()) {
/* 106 */         while (ite.hasNext()) {
/* 107 */           Object[] obj = ite.next();
/* 108 */           aaa036 = obj[0].toString();
/* 109 */           aae019 = new Double(obj[1].toString());
/* 110 */           aae041 = new Long(obj[2].toString());
/* 111 */           aae042 = new Long(obj[3].toString());
/* 112 */           OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 113 */           onceBenefitItemDTO.setAaa036(aaa036);
/* 114 */           onceBenefitItemDTO.setAaz308(one_benefit_aaz308);
/* 115 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 116 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 117 */           onceBenefitItemDTO.setAae019(Double.valueOf(0.0D));
/* 118 */           onceBenefitItemDTO.setAae041(aae041);
/* 119 */           onceBenefitItemDTO.setAae042(aae042);
/* 120 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 121 */           onceBenefitItemDTO.setEac063(Double.valueOf(0.0D));
/* 122 */           onceBenefitList.add(onceBenefitItemDTO);
/* 123 */           eac046 = Double.valueOf(eac046.doubleValue() - aae019.doubleValue() * DateUtil.monthsBetween_L(aae042, aae041));
/*     */         } 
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
/*     */ 
/*     */ 
/*     */     
/* 144 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 145 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 147 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 148 */     onceBenefitDTO.setAaz308(one_benefit_aaz308);
/* 149 */     onceBenefitDTO.setEae003(eae003);
/* 150 */     onceBenefitDTO.setAaz002(aaz002);
/* 151 */     onceBenefitDTO.setAae002((new SysCal()).getPyym());
/* 152 */     onceBenefitDTO.setAac001(aac001);
/* 153 */     onceBenefitDTO.setAaz001(aaz001);
/* 154 */     onceBenefitDTO.setAaz159(Long.valueOf(0L));
/* 155 */     onceBenefitDTO.setAae145("21");
/* 156 */     onceBenefitDTO.setEac046(eac046);
/* 157 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 158 */     onceBenefitEventBS.save();
/* 159 */     onceBenefitEventBS.load(one_benefit_aaz308);
/* 160 */     onceBenefitEventBS.audit();
/*     */     
/* 162 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\BankBackBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
