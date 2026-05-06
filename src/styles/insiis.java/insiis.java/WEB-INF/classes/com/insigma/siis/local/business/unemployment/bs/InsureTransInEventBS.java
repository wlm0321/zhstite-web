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
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.unemployment.bs.InsureTransInDTO;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jca2;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class InsureTransInEventBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   InsureTransInDTO insureTransInDTO;
/*     */   
/*     */   public InsureTransInDTO getInsureTransInDTO() {
/*  35 */     return this.insureTransInDTO;
/*     */   }
/*     */   
/*     */   public void setInsureTransInDTO(InsureTransInDTO insureTransInDTO) {
/*  39 */     this.insureTransInDTO = insureTransInDTO;
/*     */   }
/*     */ 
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
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  60 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  62 */     Long aaz159 = null;
/*  63 */     Long aaz157 = null;
/*  64 */     Boolean flag = Boolean.valueOf(true);
/*     */ 
/*     */     
/*  67 */     Query query = HBUtil.getHBSession().createQuery("from Ac02 t where t.aac001=:aac001 and t.aae140='50' ").setLong("aac001", this.insureTransInDTO.getAac001().longValue());
/*  68 */     List<Ac02> list = query.list();
/*  69 */     if (!list.isEmpty()) {
/*  70 */       aaz159 = ((Ac02)list.get(0)).getAaz159();
/*  71 */       Query query1 = HBUtil.getHBSession().createQuery("from Ac20 t where t.aac001=:aac001 and t.aae140='50' ").setLong("aac001", this.insureTransInDTO.getAac001().longValue());
/*  72 */       List<Ac20> list1 = query1.list();
/*  73 */       if (!list1.isEmpty()) {
/*  74 */         aaz157 = ((Ac20)list1.get(0)).getAaz157();
/*  75 */         flag = Boolean.valueOf(false);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  81 */     if (flag.booleanValue()) {
/*     */ 
/*     */       
/*  84 */       List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/*  85 */       List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/*  86 */       Ac02DTO ac02 = new Ac02DTO();
/*  87 */       ac02.setAac033(new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue()));
/*  88 */       ac02.setAic001(Long.valueOf(0L));
/*  89 */       aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  90 */       ac02.setAaz159(aaz159);
/*  91 */       ac02.setAaz308(this.insureTransInDTO.getAaz308());
/*  92 */       ac02.setAac001(this.insureTransInDTO.getAac001());
/*  93 */       ac02.setAae140("50");
/*  94 */       ac02.setAae031(this.insureTransInDTO.getAae042());
/*  95 */       ac02.setAab050(new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue()));
/*  96 */       ac02.setAae036(HBUtil.getSysdate());
/*  97 */       ac02.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  98 */       ac02.setEaz132("1");
/*  99 */       ac02.setEac070("0");
/* 100 */       ac02.setAac008("1");
/*     */       
/* 102 */       list_ac02.add(ac02);
/*     */       
/* 104 */       Ac20DTO ac20 = new Ac20DTO();
/* 105 */       ac20.setAaz308(this.insureTransInDTO.getAaz308());
/* 106 */       ac20.setAaz159(aaz159);
/* 107 */       ac20.setAaz001(this.insureTransInDTO.getAaz001());
/* 108 */       ac20.setAac001(this.insureTransInDTO.getAac001());
/* 109 */       ac20.setAae140("50");
/* 110 */       ac20.setAaz289(new Long(5001L));
/* 111 */       ac20.setAab033("0");
/* 112 */       ac20.setAae031(this.insureTransInDTO.getAae042());
/* 113 */       ac20.setAic020(Double.valueOf(0.0D));
/* 114 */       aaz157 = Long.valueOf(HBUtil.getSequence("SQ_AAZ157"));
/* 115 */       ac20.setAaz157(aaz157);
/* 116 */       ac20.setAae036(HBUtil.getSysdate());
/* 117 */       ac20.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 118 */       ac20.setEaz132("1");
/* 119 */       ac20.setAac031("3");
/* 120 */       ac20.setEzd001("00");
/*     */       
/* 122 */       list_ac20.add(ac20);
/*     */       
/* 124 */       ArchivesPublicBS bs = new ArchivesPublicBS();
/* 125 */       bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 126 */       bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 134 */     Jca2 jca2 = new Jca2();
/* 135 */     BeanUtil.propertyCopy(this.insureTransInDTO, jca2);
/* 136 */     jca2.setAaz159(aaz159);
/* 137 */     sess.save(jca2);
/*     */     
/* 139 */     PersonnelInsuranceBS personInsureBs = new PersonnelInsuranceBS();
/*     */     
/* 141 */     Long aae041 = this.insureTransInDTO.getAae041();
/* 142 */     Long aae042 = this.insureTransInDTO.getAae042();
/*     */     
/* 144 */     while (aae041.longValue() <= aae042.longValue()) {
/* 145 */       Ac43 ac43Dto = new Ac43();
/* 146 */       Long aaz223 = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/* 147 */       ac43Dto.setAaz223(aaz223);
/* 148 */       ac43Dto.setEaz058(Long.valueOf(0L));
/* 149 */       ac43Dto.setEaz035(Long.valueOf(0L));
/* 150 */       ac43Dto.setAae002(aae041);
/* 151 */       ac43Dto.setAae003(aae041);
/* 152 */       ac43Dto.setAab033("2");
/* 153 */       ac43Dto.setAac001(this.insureTransInDTO.getAac001());
/* 154 */       ac43Dto.setAaz001(this.insureTransInDTO.getAaz001());
/* 155 */       ac43Dto.setAae140("50");
/* 156 */       ac43Dto.setEzd001("00");
/* 157 */       ac43Dto.setEac002("0");
/* 158 */       ac43Dto.setEac003(Long.valueOf(1L));
/* 159 */       ac43Dto.setAic020(new Double(0.0D));
/* 160 */       ac43Dto.setAae020(new Double(0.0D));
/* 161 */       ac43Dto.setAae021(new Double(0.0D));
/* 162 */       ac43Dto.setAae022(new Double(0.0D));
/* 163 */       ac43Dto.setAae023(new Double(0.0D));
/* 164 */       ac43Dto.setAae024(Double.valueOf(0.0D));
/* 165 */       ac43Dto.setAae025(Double.valueOf(0.0D));
/* 166 */       ac43Dto.setAae026(Double.valueOf(0.0D));
/* 167 */       ac43Dto.setAae027(Double.valueOf(0.0D));
/* 168 */       ac43Dto.setAae028(Double.valueOf(0.0D));
/* 169 */       ac43Dto.setAae029(Double.valueOf(0.0D));
/* 170 */       ac43Dto.setAaz159(aaz159);
/* 171 */       ac43Dto.setAaz157(aaz157);
/* 172 */       ac43Dto.setAaz289(new Long(5001L));
/* 173 */       ac43Dto.setAaz308(this.insureTransInDTO.getAaz308());
/* 174 */       ac43Dto.setAae078("1");
/* 175 */       ac43Dto.setAae079(DateUtil.stringToDate(String.valueOf(aae041.toString()) + "01", "yyyyMMdd"));
/* 176 */       ac43Dto.setAae058(Double.valueOf(0.0D));
/* 177 */       ac43Dto.setAae017("0");
/* 178 */       ac43Dto.setEzd001("00");
/* 179 */       ArchiveQueryDTO aqdto = personInsureBs.getInsureCollectInfo(this.insureTransInDTO.getAac001(), "50", aae041, aae041, null, null, "0");
/* 180 */       if (aqdto.getAc43Lst() != null && aqdto.getAc43Lst().size() > 0) {
/* 181 */         throw new AppException("璇ヤ汉鍛樺湪" + aae041 + "宸插瓨鍦ㄧ即璐硅褰曪紒");
/*     */       }
/* 183 */       sess.save(ac43Dto);
/* 184 */       aae041 = Long.valueOf(DateUtil.addMonths(aae041.intValue(), 1));
/*     */     } 
/* 186 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\InsureTransInEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
