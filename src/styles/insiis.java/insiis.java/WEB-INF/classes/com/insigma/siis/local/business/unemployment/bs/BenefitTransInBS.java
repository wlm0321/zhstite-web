/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitTransInDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.CalcUnemploymentBenefitOutDTO;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jca2;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitTransInBS
/*     */   extends BSSupport
/*     */ {
/*     */   private BenefitTransInDTO benefitTransInDTO;
/*     */   
/*     */   public CalcUnemploymentBenefitOutDTO retriveAjc151() throws AppException {
/*  41 */     CalcUnemploymentBenefitOutDTO dto = new CalcUnemploymentBenefitOutDTO();
/*  42 */     Double ajc151 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("12", new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue())));
/*  43 */     dto.setAjc151(ajc151);
/*  44 */     Double ajc076 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("13", new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue())));
/*  45 */     dto.setAjc076(ajc076);
/*  46 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  56 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  58 */     Long aaz159 = null;
/*  59 */     Long aaz157 = null;
/*  60 */     Boolean flag = Boolean.valueOf(true);
/*     */ 
/*     */     
/*  63 */     Query query = HBUtil.getHBSession().createQuery("from Ac02 t where t.aac001=:aac001 and t.aae140='50' ").setLong("aac001", this.benefitTransInDTO.getAac001().longValue());
/*  64 */     List<Ac02> list = query.list();
/*  65 */     if (!list.isEmpty()) {
/*  66 */       aaz159 = ((Ac02)list.get(0)).getAaz159();
/*  67 */       Query query1 = HBUtil.getHBSession().createQuery("from Ac20 t where t.aac001=:aac001 and t.aae140='50' ").setLong("aac001", this.benefitTransInDTO.getAac001().longValue());
/*  68 */       List<Ac20> list1 = query1.list();
/*  69 */       if (list1 != null && !list1.isEmpty()) {
/*  70 */         aaz157 = ((Ac20)list1.get(0)).getAaz157();
/*  71 */         ((Ac20)list1.get(0)).setAaz001(new Long(24661L));
/*  72 */         Ac20 ac20 = list1.get(0);
/*  73 */         sess.update(ac20);
/*  74 */         flag = Boolean.valueOf(false);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  80 */     if (flag.booleanValue()) {
/*     */       
/*  82 */       List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/*  83 */       List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/*  84 */       Ac02DTO ac02 = new Ac02DTO();
/*  85 */       ac02.setAac033(new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue()));
/*  86 */       ac02.setAic001(Long.valueOf(0L));
/*  87 */       ac02.setAaz159(Long.valueOf(HBUtil.getSequence("SQ_AAZ159")));
/*  88 */       aaz159 = ac02.getAaz159();
/*  89 */       ac02.setAaz308(this.benefitTransInDTO.getAaz308());
/*  90 */       ac02.setAac001(this.benefitTransInDTO.getAac001());
/*  91 */       ac02.setAae140("50");
/*  92 */       ac02.setAae031(this.benefitTransInDTO.getAae042());
/*  93 */       ac02.setAab050(new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue()));
/*  94 */       ac02.setAae036(HBUtil.getSysdate());
/*  95 */       ac02.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  96 */       ac02.setEaz132("1");
/*  97 */       ac02.setEac070("0");
/*  98 */       ac02.setAac008("1");
/*     */       
/* 100 */       list_ac02.add(ac02);
/* 101 */       Ac20DTO ac20 = new Ac20DTO();
/* 102 */       ac20.setAaz308(this.benefitTransInDTO.getAaz308());
/* 103 */       ac20.setAaz159(ac02.getAaz159());
/* 104 */       ac20.setAaz001(this.benefitTransInDTO.getAaz001());
/* 105 */       ac20.setAac001(this.benefitTransInDTO.getAac001());
/* 106 */       ac20.setAae140("50");
/* 107 */       ac20.setAaz289(new Long(5001L));
/* 108 */       ac20.setAab033("0");
/* 109 */       ac20.setAae031(this.benefitTransInDTO.getAae042());
/* 110 */       ac20.setAic020(Double.valueOf(0.0D));
/* 111 */       ac20.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 112 */       aaz157 = ac20.getAaz157();
/* 113 */       ac20.setAae036(HBUtil.getSysdate());
/* 114 */       ac20.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 115 */       ac20.setEaz132("1");
/* 116 */       ac20.setAac031("3");
/*     */       
/* 118 */       list_ac20.add(ac20);
/*     */       
/* 120 */       ArchivesPublicBS bs = new ArchivesPublicBS();
/* 121 */       bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 122 */       bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     } 
/*     */ 
/*     */     
/* 126 */     Jca2 jca2 = new Jca2();
/* 127 */     BeanUtil.propertyCopy(this.benefitTransInDTO, jca2);
/* 128 */     jca2.setAaz159(aaz159);
/* 129 */     sess.save(jca2);
/*     */ 
/*     */     
/* 132 */     PersonnelInsuranceBS personInsureBs = new PersonnelInsuranceBS();
/*     */     
/* 134 */     Long aae041 = this.benefitTransInDTO.getAae041();
/* 135 */     Long aae042 = this.benefitTransInDTO.getAae042();
/*     */     
/* 137 */     while (aae041.longValue() <= aae042.longValue()) {
/* 138 */       Ac43 ac43Dto = new Ac43();
/* 139 */       Long aaz223 = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/* 140 */       ac43Dto.setAaz223(aaz223);
/* 141 */       ac43Dto.setEaz058(Long.valueOf(0L));
/* 142 */       ac43Dto.setEaz035(Long.valueOf(0L));
/* 143 */       ac43Dto.setAae002(aae041);
/* 144 */       ac43Dto.setAae003(aae041);
/* 145 */       ac43Dto.setAab033("2");
/* 146 */       ac43Dto.setAac001(this.benefitTransInDTO.getAac001());
/* 147 */       ac43Dto.setAaz001(this.benefitTransInDTO.getAaz001());
/* 148 */       ac43Dto.setAae140("50");
/* 149 */       ac43Dto.setEzd001("00");
/* 150 */       ac43Dto.setEac002("0");
/* 151 */       ac43Dto.setEac003(Long.valueOf(1L));
/* 152 */       ac43Dto.setAic020(new Double(0.0D));
/* 153 */       ac43Dto.setAae020(new Double(0.0D));
/* 154 */       ac43Dto.setAae021(new Double(0.0D));
/* 155 */       ac43Dto.setAae022(new Double(0.0D));
/* 156 */       ac43Dto.setAae023(new Double(0.0D));
/* 157 */       ac43Dto.setAae024(Double.valueOf(0.0D));
/* 158 */       ac43Dto.setAae025(Double.valueOf(0.0D));
/* 159 */       ac43Dto.setAae026(Double.valueOf(0.0D));
/* 160 */       ac43Dto.setAae027(Double.valueOf(0.0D));
/* 161 */       ac43Dto.setAae028(Double.valueOf(0.0D));
/* 162 */       ac43Dto.setAae029(Double.valueOf(0.0D));
/* 163 */       ac43Dto.setAaz159(aaz159);
/* 164 */       ac43Dto.setAaz157(aaz157);
/* 165 */       ac43Dto.setAaz289(new Long(5001L));
/* 166 */       ac43Dto.setAaz308(this.benefitTransInDTO.getAaz308());
/* 167 */       ac43Dto.setAae078("1");
/* 168 */       ac43Dto.setAae079(DateUtil.stringToDate(String.valueOf(aae041.toString()) + "01", "yyyyMMdd"));
/* 169 */       ac43Dto.setAae058(Double.valueOf(0.0D));
/* 170 */       ac43Dto.setAae017("0");
/* 171 */       ArchiveQueryDTO aqdto = personInsureBs.getInsureCollectInfo(this.benefitTransInDTO.getAac001(), "50", aae041, aae041, null, null, "0");
/* 172 */       if (aqdto.getAc43Lst() != null && aqdto.getAc43Lst().size() > 0) {
/* 173 */         throw new AppException("璇ヤ汉鍛樺湪" + aae041 + "宸插瓨鍦ㄧ即璐硅褰曪紒");
/*     */       }
/* 175 */       sess.save(ac43Dto);
/* 176 */       aae041 = Long.valueOf(DateUtil.addMonths(aae041.intValue(), 1));
/*     */     } 
/*     */     
/* 179 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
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
/*     */   
/*     */   public BenefitTransInDTO getBenefitTransInDTO() {
/* 200 */     return this.benefitTransInDTO;
/*     */   }
/*     */   public void setBenefitTransInDTO(BenefitTransInDTO benefitTransInDTO) {
/* 203 */     this.benefitTransInDTO = benefitTransInDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\BenefitTransInBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
