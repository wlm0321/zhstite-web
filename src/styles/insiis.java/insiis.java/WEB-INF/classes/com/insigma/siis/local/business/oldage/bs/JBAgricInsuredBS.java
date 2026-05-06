/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbagricinsured.JBAgricInsuredDTO;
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
/*     */ 
/*     */ public class JBAgricInsuredBS
/*     */   extends BSSupport
/*     */ {
/*     */   public JBAgricInsuredDTO getpersoninfo(Long aac001) throws AppException {
/*  39 */     Query query = HBUtil.getHBSession().createQuery("from Ac01 a where a.aac001=:aac001");
/*  40 */     query.setLong("aac001", aac001.longValue());
/*  41 */     List<Ac01> ac01Lst = query.list();
/*  42 */     JBAgricInsuredDTO dto = new JBAgricInsuredDTO();
/*  43 */     if (ac01Lst.isEmpty()) {
/*  44 */       return null;
/*     */     }
/*     */     
/*  47 */     BeanUtil.propertyCopy(ac01Lst.get(0), dto);
/*  48 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getAc02Info(Long aac001) throws AppException {
/*  58 */     HBSession sess = HBUtil.getHBSession();
/*  59 */     Query query = sess.createQuery("from Ac02 where aae140 ='14' and aac001 = :aac001");
/*  60 */     query.setLong("aac001", aac001.longValue());
/*  61 */     List<Ac02> ac02list = query.list();
/*  62 */     if (ac02list.isEmpty()) {
/*  63 */       return false;
/*     */     }
/*  65 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(JBAgricInsuredDTO dto) throws AppException {
/*  72 */     HBSession sess = HBUtil.getHBSession();
/*  73 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  74 */     SysCal syscal = new SysCal();
/*  75 */     long ywq = syscal.getOpym().longValue();
/*  76 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  77 */     eventDto.setAaz002(dto.getAaz002());
/*  78 */     List<Ac02DTO> list = new ArrayList<Ac02DTO>();
/*  79 */     InsuranceRelationDTO relationdto = new InsuranceRelationDTO();
/*     */ 
/*     */     
/*  82 */     Ac02DTO ac02dto = new Ac02DTO();
/*  83 */     ac02dto.setAae140("14");
/*  84 */     ac02dto.setAaa027(dto.getAab301());
/*  85 */     ac02dto.setAac001(dto.getAac001());
/*  86 */     ac02dto.setAic001(Long.valueOf(0L));
/*     */     
/*  88 */     list.add(ac02dto);
/*  89 */     relationdto.setAc02(list);
/*     */ 
/*     */     
/*  92 */     eventDto.setAaz309("AC21");
/*  93 */     Long aaz308 = null;
/*     */     try {
/*  95 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  96 */     } catch (Exception e) {
/*  97 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*  99 */     Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 100 */     Ac21 ac21 = new Ac21();
/* 101 */     ac21.setAaz159(aaz159);
/* 102 */     ac21.setAaz308(aaz308);
/* 103 */     ac21.setAaa027(dto.getAab301());
/* 104 */     ac21.setAac001(dto.getAac001());
/* 105 */     ac21.setAae140("14");
/* 106 */     ac21.setAac050(dto.getAac050());
/* 107 */     ac21.setAae030(Long.valueOf(ywq));
/* 108 */     ac21.setAab050(Long.valueOf(dto.getAae002()));
/* 109 */     ac21.setAic001(Long.valueOf(0L));
/* 110 */     ac21.setAac033(Long.valueOf(dto.getAae002()));
/*     */     
/* 112 */     ac21.setAae206(Long.valueOf(ywq));
/* 113 */     ac21.setAae036(HBUtil.getSysdate());
/* 114 */     ac21.setAae011(name);
/* 115 */     ac21.setAae002(Long.valueOf(ywq));
/* 116 */     if (Long.valueOf(dto.getAae036()).longValue() > DateUtil.sysDateToNum().longValue()) {
/* 117 */       throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*     */     }
/* 119 */     sess.save(ac21);
/*     */ 
/*     */     
/* 122 */     eventDto.setAaz309("AC22");
/* 123 */     Long aaz308_ac22 = null;
/*     */     try {
/* 125 */       aaz308_ac22 = 
/* 126 */         BusinessLogBS.initializeBusEvent(eventDto);
/* 127 */     } catch (Exception e) {
/* 128 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 130 */     Ac22 ac22 = new Ac22();
/* 131 */     ac22.setAaz308(aaz308_ac22);
/* 132 */     ac22.setAaz159(aaz159);
/* 133 */     ac22.setAaa027(dto.getAab301());
/* 134 */     ac22.setAac001(dto.getAac001());
/* 135 */     ac22.setAae140("14");
/* 136 */     ac22.setEzd001("00");
/* 137 */     ac22.setEac066("80");
/* 138 */     ac22.setAae030(Long.valueOf(dto.getAae036().toString().substring(0, 6)));
/* 139 */     ac22.setAac050(dto.getAac050());
/* 140 */     ac22.setAaz289(Long.valueOf(1401L));
/* 141 */     ac22.setAab033("3");
/* 142 */     ac22.setAic020(Double.valueOf(0.0D));
/* 143 */     ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 144 */     ac22.setAae036(HBUtil.getSysdate());
/* 145 */     ac22.setAae011(name);
/* 146 */     ac22.setAae002(Long.valueOf(ywq));
/* 147 */     ac22.setAaz001(dto.getAaz001());
/*     */     
/* 149 */     sess.save(ac22);
/*     */ 
/*     */     
/* 152 */     eventDto.setAaz309("AC30");
/* 153 */     Long aaz308_ac30 = null;
/*     */     try {
/* 155 */       aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/* 156 */     } catch (Exception e) {
/* 157 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 159 */     ShuXingAlterBS sxbs = new ShuXingAlterBS();
/* 160 */     PeopertyDTO dto_old = sxbs.getPeopertyDTO1(Long.valueOf(dto.getAac001().longValue()));
/* 161 */     Ac30 ac30 = new Ac30();
/* 162 */     ac30.setAaz308(aaz308_ac30);
/* 163 */     ac30.setAac001(Long.valueOf(dto.getAac001().longValue()));
/* 164 */     ac30.setAae035(Long.valueOf(dto.getAae036()));
/* 165 */     ac30.setAae160("C3");
/* 166 */     ac30.setAae036(HBUtil.getSysdate());
/* 167 */     ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 168 */     sess.save(ac30);
/*     */     
/* 170 */     if (dto_old.getEnc110() == null || !dto_old.getEnc110().equals(dto.getEnc110())) {
/* 171 */       Ac31 ac31 = new Ac31();
/* 172 */       ac31.setAae122("ENC110");
/* 173 */       ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 174 */       ac31.setAae123(dto_old.getEnc110());
/* 175 */       ac31.setAae124(dto.getEnc110());
/* 176 */       ac31.setAaz308(aaz308_ac30);
/* 177 */       sess.save(ac31);
/*     */     } 
/* 179 */     if (dto_old.getAab301() == null || !dto_old.getAab301().equals(dto.getAab301())) {
/* 180 */       Ac31 ac31 = new Ac31();
/* 181 */       ac31.setAae122("AAB301");
/* 182 */       ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 183 */       ac31.setAae123(dto_old.getAab301());
/* 184 */       ac31.setAae124(dto.getAab301());
/* 185 */       ac31.setAaz308(aaz308_ac30);
/* 186 */       sess.save(ac31);
/*     */     } 
/* 188 */     if (dto_old.getEab030() == null || !dto_old.getEab030().equals(dto.getEab030())) {
/* 189 */       Ac31 ac31 = new Ac31();
/* 190 */       ac31.setAae122("EAB030");
/* 191 */       ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 192 */       ac31.setAae123(dto_old.getEab030());
/* 193 */       ac31.setAae124(dto.getEab030());
/* 194 */       ac31.setAaz308(aaz308_ac30);
/* 195 */       sess.save(ac31);
/*     */     } 
/* 197 */     if (dto_old.getEab009() == null || !dto_old.getEab009().equals(dto.getEab009())) {
/* 198 */       Ac31 ac31 = new Ac31();
/* 199 */       ac31.setAae122("EAB009");
/* 200 */       ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 201 */       ac31.setAae123(dto_old.getEab009());
/* 202 */       ac31.setAae124(dto.getEab009());
/* 203 */       ac31.setAaz308(aaz308_ac30);
/* 204 */       sess.save(ac31);
/*     */     } 
/* 206 */     if (dto.getAae006() != null && dto.getAae006() != "" && (
/* 207 */       dto_old.getAae006() == null || !dto_old.getAae006().equals(dto.getAae006()))) {
/* 208 */       Ac31 ac31 = new Ac31();
/* 209 */       ac31.setAae122("AAE006");
/* 210 */       ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 211 */       ac31.setAae123(dto_old.getAae006());
/* 212 */       ac31.setAae124(dto.getAae006());
/* 213 */       ac31.setAaz308(aaz308_ac30);
/* 214 */       sess.save(ac31);
/*     */     } 
/* 216 */     if (dto.getEac101() != null && dto.getEac101() != "" && (
/* 217 */       dto_old.getEac101() == null || !dto_old.getEac101().equals(dto.getEac101()))) {
/* 218 */       Ac31 ac31 = new Ac31();
/* 219 */       ac31.setAae122("EAC101");
/* 220 */       ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 221 */       ac31.setAae123(dto_old.getEac101());
/* 222 */       ac31.setAae124(dto.getEac101());
/* 223 */       ac31.setAaz308(aaz308_ac30);
/* 224 */       sess.save(ac31);
/*     */     } 
/* 226 */     if (dto.getEac068() != null && dto.getEac068() != "" && (
/* 227 */       dto_old.getEac068() == null || !dto_old.getEac068().equals(dto.getEac068()))) {
/* 228 */       Ac31 ac31 = new Ac31();
/* 229 */       ac31.setAae122("EAC068");
/* 230 */       ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 231 */       ac31.setAae123(dto_old.getEac068());
/* 232 */       ac31.setAae124(dto.getEac068());
/* 233 */       ac31.setAaz308(aaz308_ac30);
/* 234 */       sess.save(ac31);
/*     */     } 
/*     */ 
/*     */     
/* 238 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\JBAgricInsuredBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
