/*     */ package WEB.com.insigma.siis.local.module.ruralmgmt.benefitoncepays;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOncePaySaveDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitOncePayDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitOncePaysBS;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.RuralAccountDetailDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Icn3;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbagricquery.JBAgricQueryDTO;
/*     */ import com.insigma.siis.local.module.ruralmgmt.benefitoncepays.BenefitOncePaysFormDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/*     */ public class BenefitOncePaysVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String settip(Long aac001) {
/*  44 */     String tip = null;
/*  45 */     HBSession sess = HBUtil.getHBSession();
/*  46 */     List<Object> li = sess.createSQLQuery("select * from sbds_userlog where functionid in('75106998606d44e47a37d3aabef42d6a','317338c0b4ce863c536ffcad907f54c0') and eae024='0' and aac001='" + 
/*  47 */         aac001 + "'").list();
/*  48 */     if (li.size() > 0) {
/*  49 */       tip = "璇ヤ汉鍛樺弬鍔犱簡鍐滀繚鎶樼畻鑱屽伐鎴栬€呭啘淇濇姌绠楀眳淇濅笟鍔?;
/*     */     }
/*  51 */     List<Icn3> li2 = sess.createQuery("from Icn3 where aae140='14' and aac001=" + aac001).list();
/*  52 */     if (li2.size() > 0) {
/*  53 */       tip = String.valueOf(tip) + "璇ヤ汉鍛樺凡鍋氳繃鍐滀繚寰呴亣鏍稿畾";
/*     */     }
/*  55 */     return tip;
/*     */   }
/*     */   public String daiYuCheck(Long aac001) {
/*  58 */     String tip = null;
/*  59 */     HBSession sess = HBUtil.getHBSession();
/*  60 */     List<Ac60> li = sess.createQuery("from Ac60 where eae003='14' and aae116='1' and aac001=" + aac001).list();
/*  61 */     if (li.size() > 0) {
/*  62 */       return "璇ヤ汉鍛樺凡缁忎韩鍙楀啘淇濆緟閬?;
/*     */     }
/*  64 */     return null;
/*     */   }
/*     */   public Double takeCalParam() throws AppException {
/*  67 */     return (new BenefitOncePaysBS()).takeCalParam();
/*     */   }
/*     */   
/*     */   public List<JBAgricQueryDTO> acn1info(Long aac001) throws AppException {
/*  71 */     BenefitOncePaysBS benefitOncePayBS = new BenefitOncePaysBS();
/*  72 */     benefitOncePayBS.acn1info(aac001);
/*  73 */     List<JBAgricQueryDTO> list = new ArrayList<JBAgricQueryDTO>();
/*  74 */     list = benefitOncePayBS.acn1info(aac001);
/*  75 */     return list;
/*     */   }
/*     */   
/*     */   public BenefitChangedDTO basicVerify(Long aac001, Long aac006, String aac004) throws AppException {
/*  79 */     BenefitChangedDTO dto = new BenefitChangedDTO();
/*  80 */     BenefitOncePaysBS benefitOncePayBS = new BenefitOncePaysBS();
/*  81 */     dto = benefitOncePayBS.loadBasicMessage(aac001);
/*     */     
/*  83 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitOncePaySaveDTO getBankAcc(String aae136) throws AppException {
/*  92 */     return (new BenefitOncePaysBS()).getBankAcc(aae136);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<RuralAccountDetailDTO> calculateBenefit(Long aac001, Long eac061) throws AppException {
/* 100 */     BenefitOncePaysBS benefitOncePayBS = new BenefitOncePaysBS();
/* 101 */     List<RuralAccountDetailDTO> list = new ArrayList<RuralAccountDetailDTO>();
/* 102 */     list = benefitOncePayBS.calculateBenefit(aac001, eac061);
/* 103 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(BenefitOncePaysFormDTO benefitOncePayFormDTO) throws AppException {
/* 111 */     List<BenefitOncePayDTO> items = new ArrayList<BenefitOncePayDTO>();
/* 112 */     JSONArray jList = JSONArray.fromObject(benefitOncePayFormDTO.getSaveData());
/*     */     
/* 114 */     SysCal syscal = new SysCal();
/* 115 */     for (int i = 0; i < jList.size(); i++) {
/* 116 */       JSONObject jObj = jList.getJSONObject(i);
/* 117 */       BenefitOncePayDTO dtos = new BenefitOncePayDTO();
/*     */ 
/*     */       
/* 120 */       dtos.setAac001(benefitOncePayFormDTO.getAac001());
/* 121 */       dtos.setAaz001(benefitOncePayFormDTO.getAaz001());
/* 122 */       dtos.setEnc110(benefitOncePayFormDTO.getEnc110());
/* 123 */       dtos.setEac060(benefitOncePayFormDTO.getEac060());
/* 124 */       dtos.setEac157(DateUtil.getYM(syscal.getSysdate()).toString());
/*     */       
/* 126 */       if (jObj.containsKey("enc110")) {
/* 127 */         dtos.setEnc110(jObj.getString("enc110"));
/*     */       }
/* 129 */       if (jObj.containsKey("eae046")) {
/* 130 */         dtos.setEae046(jObj.getString("eae046"));
/*     */       }
/* 132 */       if (jObj.containsKey("aae058")) {
/* 133 */         dtos.setAae058(Double.valueOf(jObj.getDouble("aae058")));
/*     */       }
/* 135 */       if (jObj.containsKey("pay")) {
/* 136 */         dtos.setPay(Double.valueOf(jObj.getDouble("pay")));
/*     */       }
/* 138 */       if (jObj.containsKey("eac060")) {
/* 139 */         dtos.setEac060(jObj.getString("eac060"));
/*     */       }
/* 141 */       if (jObj.containsKey("eac157")) {
/* 142 */         dtos.setEac157(jObj.getString("eac157"));
/*     */       }
/* 144 */       if (jObj.containsKey("month")) {
/* 145 */         dtos.setMonth(Long.valueOf(jObj.getLong("month")));
/*     */       }
/* 147 */       items.add(dtos);
/*     */     } 
/* 149 */     BenefitOncePaysBS benefitOncePayBS = new BenefitOncePaysBS();
/* 150 */     benefitOncePayBS.setItems(items);
/*     */ 
/*     */ 
/*     */     
/* 154 */     Long aaz002 = BusinessLogBS.initializeBusLog("T30015", "1");
/*     */     
/* 156 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICT2");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 161 */     BenefitOncePayDTO benefitOncePayDTO = new BenefitOncePayDTO();
/* 162 */     BeanUtil.propertyCopy(benefitOncePayFormDTO, benefitOncePayDTO);
/* 163 */     benefitOncePayDTO.setAaz308(aaz308);
/* 164 */     benefitOncePayDTO.setAaz002(aaz002);
/* 165 */     benefitOncePayDTO.setAae002(syscal.getPyym());
/* 166 */     benefitOncePayDTO.setAaz001(benefitOncePayFormDTO.getAaz001());
/* 167 */     benefitOncePayDTO.setAaz159(benefitOncePayFormDTO.getAaz159());
/* 168 */     benefitOncePayDTO.setEac059("9003");
/*     */     
/* 170 */     benefitOncePayBS.setBenefitOncePayDTO(benefitOncePayDTO);
/* 171 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 172 */     CopyIgnoreProperty.copy(benefitOncePayDTO, benefitChangeDTO);
/* 173 */     benefitChangeDTO.setEae003("14");
/* 174 */     benefitOncePayBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */ 
/*     */     
/* 177 */     benefitOncePayBS.save();
/*     */ 
/*     */     
/* 180 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */     
/* 182 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 184 */     if (benefitOncePayFormDTO.getEac046().doubleValue() != 0.0D) {
/* 185 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 186 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 187 */       onceBenefitItemDTO.setAaa036("140002");
/* 188 */       BenefitItemDTO benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 189 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 190 */       onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEac046());
/* 191 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 192 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 193 */       onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 194 */       onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEac046());
/* 195 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 198 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 199 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 201 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 202 */     BeanUtil.propertyCopy(benefitOncePayDTO, onceBenefitDTO);
/* 203 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 204 */     onceBenefitDTO.setEae003("14");
/* 205 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 206 */     onceBenefitEventBS.save();
/* 207 */     PrintManager.addBillPrint("JX01019036", "", "sno " + aaz002, true, 1);
/* 208 */     AuditManager.addAudit(aaz002);
/* 209 */     return aaz002;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 221 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 233 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\benefitoncepays\BenefitOncePaysVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
