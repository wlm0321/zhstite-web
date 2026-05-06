/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insurealterverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurealterverify.PensionInsuredDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class PensionInsuredBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Object save(PensionInsuredDTO dto) throws AppException {
/*  31 */     HBSession sess = HBUtil.getHBSession();
/*  32 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  33 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  34 */     SysCal syscal = new SysCal();
/*  35 */     eventDto.setAaz002(dto.getAaz002());
/*  36 */     List<AB02DTO> ab02Lst = dto.getList2Data();
/*  37 */     for (int i = 0; i < dto.getList2Data().size(); i++) {
/*     */       
/*  39 */       Query query_ac02 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1' ");
/*  40 */       query_ac02.setLong("aac001", dto.getAac001().longValue());
/*  41 */       query_ac02.setString("aae140", ((AB02DTO)ab02Lst.get(i)).getAae140());
/*  42 */       List<Ac02> ac02Lst = query_ac02.list();
/*  43 */       if (ac02Lst != null && !ac02Lst.isEmpty()) {
/*     */         
/*  45 */         Query query_ac20 = sess.createQuery("from Ac20 a where a.aaz159=:aaz159 and  a.aac031='1' ");
/*  46 */         query_ac20.setLong("aaz159", ((Ac02)ac02Lst.get(0)).getAaz159().longValue());
/*  47 */         List<Ac20> ac20Lst = query_ac20.list();
/*  48 */         if (ac20Lst != null && !ac20Lst.isEmpty()) {
/*  49 */           throw new AppException("璇ヤ汉鍦ㄥ弬鍔犱紒涓氬吇鑰佸湪淇濆拰鍦ㄧ即璐逛笉闇€瑕佸仛璇ユā鍧楃洿鎺ュ幓鍋氳ˉ缂翠笟鍔?);
/*     */         }
/*     */         
/*  52 */         eventDto.setAaz309("AC22");
/*  53 */         Long aaz308_ac22 = null;
/*     */         try {
/*  55 */           aaz308_ac22 = 
/*  56 */             BusinessLogBS.initializeBusEvent(eventDto);
/*  57 */         } catch (Exception e) {
/*  58 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/*  60 */         Ac22 ac22 = new Ac22();
/*  61 */         ac22.setAaz308(aaz308_ac22);
/*  62 */         ac22.setAaz159(((Ac02)ac02Lst.get(0)).getAaz159());
/*  63 */         ac22.setAaa027(((AB02DTO)ab02Lst.get(i)).getAaa027());
/*  64 */         ac22.setAaz001(Long.valueOf(dto.getAaz001_1()));
/*  65 */         ac22.setAac001(dto.getAac001());
/*  66 */         ac22.setAae140(((AB02DTO)ab02Lst.get(i)).getAae140());
/*  67 */         ac22.setEzd001(((AB02DTO)ab02Lst.get(i)).getEzd001());
/*  68 */         ac22.setAic020(((AB02DTO)ab02Lst.get(i)).getAic020());
/*  69 */         ac22.setAac050("01");
/*  70 */         ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(i)).getAaz289()));
/*  71 */         ac22.setAab033(((AB02DTO)ab02Lst.get(i)).getAab033());
/*  72 */         ac22.setAae030(dto.getAae035());
/*  73 */         ac22.setAae002(syscal.getOpym());
/*  74 */         ac22.setEac066(dto.getEac066());
/*  75 */         ac22.setAac013(dto.getAac013());
/*  76 */         ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  77 */         ac22.setAae036(HBUtil.getSysdate());
/*  78 */         ac22.setAae011(name);
/*  79 */         sess.save(ac22);
/*     */       }
/*     */       else {
/*     */         
/*  83 */         Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  84 */         eventDto.setAaz309("AC21");
/*  85 */         Long aaz308 = null;
/*     */         try {
/*  87 */           aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  88 */         } catch (Exception e) {
/*  89 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/*  91 */         Ac21 ac21 = new Ac21();
/*  92 */         ac21.setAac033(dto.getAae035());
/*  93 */         if (!dto.getAac022().equalsIgnoreCase("0")) {
/*  94 */           ac21.setAic001(Long.valueOf(dto.getAac022()));
/*     */         } else {
/*  96 */           ac21.setAic001(Long.valueOf(0L));
/*     */         } 
/*     */         
/*  99 */         ac21.setAaz159(aaz159);
/* 100 */         ac21.setAaz308(aaz308);
/* 101 */         ac21.setAaa027(((AB02DTO)ab02Lst.get(i)).getAaa027());
/* 102 */         ac21.setAac001(dto.getAac001());
/* 103 */         ac21.setAae140(((AB02DTO)ab02Lst.get(i)).getAae140());
/* 104 */         ac21.setAac050("01");
/* 105 */         ac21.setEac070("0");
/* 106 */         ac21.setAae030(syscal.getOpym());
/* 107 */         ac21.setAae002(syscal.getOpym());
/* 108 */         ac21.setAab050(syscal.getOpym());
/* 109 */         ac21.setEac086(((AB02DTO)ab02Lst.get(i)).getEac086());
/* 110 */         ac21.setAae036(HBUtil.getSysdate());
/* 111 */         ac21.setAae011(name);
/* 112 */         sess.save(ac21);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 117 */         eventDto.setAaz309("AC22");
/* 118 */         Long aaz308_ac22 = null;
/*     */         try {
/* 120 */           aaz308_ac22 = 
/* 121 */             BusinessLogBS.initializeBusEvent(eventDto);
/* 122 */         } catch (Exception e) {
/* 123 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 125 */         Ac22 ac22 = new Ac22();
/* 126 */         ac22.setAaz308(aaz308_ac22);
/* 127 */         ac22.setAaz159(aaz159);
/* 128 */         ac22.setAaa027(((AB02DTO)ab02Lst.get(i)).getAaa027());
/* 129 */         ac22.setAaz001(Long.valueOf(dto.getAaz001_1()));
/* 130 */         ac22.setAac001(dto.getAac001());
/* 131 */         ac22.setAae140(((AB02DTO)ab02Lst.get(i)).getAae140());
/* 132 */         ac22.setEzd001(((AB02DTO)ab02Lst.get(i)).getEzd001());
/* 133 */         ac22.setAic020(((AB02DTO)ab02Lst.get(i)).getAic020());
/* 134 */         ac22.setAac050("01");
/* 135 */         ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(i)).getAaz289()));
/* 136 */         ac22.setAab033(((AB02DTO)ab02Lst.get(i)).getAab033());
/* 137 */         ac22.setAae030(dto.getAae035());
/* 138 */         ac22.setAae002(syscal.getOpym());
/* 139 */         ac22.setEac066(dto.getEac066());
/* 140 */         ac22.setAac013(dto.getAac013());
/* 141 */         ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 142 */         ac22.setAae036(HBUtil.getSysdate());
/* 143 */         ac22.setAae011(name);
/* 144 */         sess.save(ac22);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 153 */     PeopertyDTO ssdto = new PeopertyDTO();
/* 154 */     ssdto.setAab301(dto.getAab301());
/* 155 */     ssdto.setEab009(dto.getEab009());
/* 156 */     ssdto.setEab030(dto.getEab030());
/* 157 */     ssdto.setEac300(dto.getEac300());
/* 158 */     ssdto.setEac301(dto.getEac301());
/* 159 */     ssdto.setEac302(dto.getEac302());
/* 160 */     ssdto.setEac303(dto.getEac303());
/* 161 */     ssdto.setEac304(dto.getEac304());
/* 162 */     ssdto.setAac022(dto.getAac022());
/* 163 */     ssdto.setAae005(dto.getAae005());
/* 164 */     ssdto.setAae006(dto.getAae006());
/* 165 */     ssdto.setEac101(dto.getEac101());
/*     */     
/* 167 */     eventDto.setAaz309("AC30");
/* 168 */     Long aaz308_ac30 = null;
/*     */     try {
/* 170 */       aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/* 171 */     } catch (Exception e) {
/* 172 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 174 */     Long aaz308_final = aaz308_ac30;
/* 175 */     ShuXingAlterBS sxbs = new ShuXingAlterBS();
/* 176 */     PeopertyDTO dto_old = sxbs.getPeopertyDTO(Long.valueOf(dto.getAac001().longValue()));
/* 177 */     List<Ac31> ac31Lst = null;
/*     */     try {
/* 179 */       ac31Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, dto_old, 
/* 180 */           ssdto, Ac31.class, 
/* 181 */           (CopyEventBeanInterfaceTwo)new Object(this, aaz308_final));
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
/*     */     }
/* 199 */     catch (Exception e) {
/* 200 */       throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿檣" + e.getMessage() + "}!");
/*     */     } 
/* 202 */     Ac30 ac30 = new Ac30();
/* 203 */     ac30.setAaz308(aaz308_ac30);
/* 204 */     ac30.setAac001(Long.valueOf(dto.getAac001().longValue()));
/* 205 */     ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/* 206 */     ac30.setAae160("102");
/* 207 */     ac30.setAae036(HBUtil.getSysdate());
/* 208 */     ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 209 */     sess.save(ac30);
/* 210 */     for (int j = 0; j < ac31Lst.size(); j++) {
/* 211 */       Ac31 ac31 = ac31Lst.get(j);
/* 212 */       if (ac31.getAaz205() != null)
/*     */       {
/*     */         
/* 215 */         sess.save(ac31);
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 220 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object savesc(SubsequentCollectionDTO dto) throws AppException {
/* 227 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 228 */     HBSession sess = HBUtil.getHBSession();
/* 229 */     SysCal syscal = new SysCal();
/* 230 */     eventDto.setAaz002(dto.getSno());
/* 231 */     PeopertyDTO ssdto = new PeopertyDTO();
/* 232 */     ssdto.setEac300(dto.getEac300());
/* 233 */     ssdto.setEac301(dto.getEac301());
/* 234 */     ssdto.setEac302(dto.getEac302());
/* 235 */     ssdto.setEac303(dto.getEac303());
/* 236 */     eventDto.setAaz309("AC30");
/* 237 */     Long aaz308_ac30 = null;
/*     */     try {
/* 239 */       aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/* 240 */     } catch (Exception e) {
/* 241 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 243 */     Long aaz308_final = aaz308_ac30;
/* 244 */     ShuXingAlterBS sxbs = new ShuXingAlterBS();
/* 245 */     PeopertyDTO dto_old = sxbs.getPeopertyDTO(Long.valueOf(((SubsequentCollectionDTO.Inner)dto.getList().get(0)).getAac001().longValue()));
/* 246 */     List<Ac31> ac31Lst = null;
/*     */     try {
/* 248 */       ac31Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, dto_old, 
/* 249 */           ssdto, Ac31.class, 
/* 250 */           (CopyEventBeanInterfaceTwo)new Object(this, aaz308_final));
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
/*     */     }
/* 268 */     catch (Exception e) {
/* 269 */       throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿檣" + e.getMessage() + "}!");
/*     */     } 
/* 271 */     Ac30 ac30 = new Ac30();
/* 272 */     ac30.setAaz308(aaz308_ac30);
/* 273 */     ac30.setAac001(Long.valueOf(((SubsequentCollectionDTO.Inner)dto.getList().get(0)).getAac001().longValue()));
/* 274 */     ac30.setAae035(Long.valueOf(syscal.getOpym().longValue()));
/* 275 */     ac30.setAae160("102");
/* 276 */     ac30.setAae036(HBUtil.getSysdate());
/* 277 */     ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 278 */     sess.save(ac30);
/* 279 */     for (int j = 0; j < ac31Lst.size(); j++) {
/* 280 */       Ac31 ac31 = ac31Lst.get(j);
/* 281 */       if (ac31.getAaz205() != null)
/*     */       {
/*     */         
/* 284 */         sess.save(ac31);
/*     */       }
/*     */     } 
/* 287 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insurealterverify\PensionInsuredBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
