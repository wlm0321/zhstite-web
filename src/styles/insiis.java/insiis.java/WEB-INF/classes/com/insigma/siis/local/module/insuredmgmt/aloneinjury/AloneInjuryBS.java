/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.aloneinjury;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.UmemploymentInsureDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AloneInjuryBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Object save(UmemploymentInsureDTO dto) throws AppException {
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*  41 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  42 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  43 */     SysCal syscal = new SysCal();
/*  44 */     eventDto.setAaz002(dto.getAaz002());
/*  45 */     List<AB02DTO> ab02Lst = dto.getList2Data();
/*  46 */     for (int i = 0; i < dto.getList2Data().size(); i++) {
/*     */       
/*  48 */       Query query_ac02 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and aae140=:aae140 and aac008='1' ");
/*  49 */       query_ac02.setLong("aac001", dto.getAac001().longValue());
/*  50 */       query_ac02.setString("aae140", ((AB02DTO)dto.getList2Data().get(i)).getAae140());
/*  51 */       List<Ac02> ac02Lst = query_ac02.list();
/*  52 */       Long aaz159 = Long.valueOf(0L);
/*  53 */       if (ac02Lst != null && !ac02Lst.isEmpty()) {
/*  54 */         aaz159 = ((Ac02)ac02Lst.get(0)).getAaz159();
/*     */       } else {
/*  56 */         eventDto.setAaz309("AC21");
/*  57 */         Long aaz308 = null;
/*     */         try {
/*  59 */           aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  60 */         } catch (Exception e) {
/*  61 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/*  63 */         Ac21 ac21 = new Ac21();
/*  64 */         ac21.setAac033(dto.getAae035());
/*  65 */         ac21.setAic001(Long.valueOf(0L));
/*  66 */         aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  67 */         ac21.setAaz159(aaz159);
/*  68 */         ac21.setAaz308(aaz308);
/*  69 */         ac21.setAaa027(((AB02DTO)ab02Lst.get(i)).getAaa027());
/*  70 */         ac21.setAac001(dto.getAac001());
/*  71 */         ac21.setAae140(((AB02DTO)ab02Lst.get(i)).getAae140());
/*  72 */         ac21.setAac050("33");
/*  73 */         ac21.setAae030(Long.valueOf(dto.getAae035().longValue() * 100L + 1L));
/*  74 */         ac21.setAae002(syscal.getOpym());
/*  75 */         ac21.setAab050(dto.getAae035());
/*  76 */         ac21.setEac086(((AB02DTO)ab02Lst.get(i)).getEac086());
/*  77 */         ac21.setAae036(DateUtil.compactStringToDate(String.valueOf(dto.getAae036())));
/*  78 */         ac21.setAae011(name);
/*  79 */         sess.save(ac21);
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  87 */       eventDto.setAaz309("AC22");
/*  88 */       Long aaz308_ac22 = null;
/*     */       try {
/*  90 */         aaz308_ac22 = 
/*  91 */           BusinessLogBS.initializeBusEvent(eventDto);
/*  92 */       } catch (Exception e) {
/*  93 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/*  95 */       Ac22 ac22 = new Ac22();
/*  96 */       ac22.setAaz308(aaz308_ac22);
/*  97 */       ac22.setAaz159(aaz159);
/*  98 */       ac22.setAaa027(((AB02DTO)ab02Lst.get(i)).getAaa027());
/*  99 */       ac22.setAaz001(Long.valueOf(dto.getAaz001_1()));
/* 100 */       ac22.setAac001(dto.getAac001());
/* 101 */       ac22.setAae140(((AB02DTO)ab02Lst.get(i)).getAae140());
/* 102 */       ac22.setEzd001(((AB02DTO)ab02Lst.get(i)).getEzd001());
/* 103 */       ac22.setAic020(((AB02DTO)ab02Lst.get(i)).getAic020());
/* 104 */       ac22.setAac050("33");
/* 105 */       ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(i)).getAaz289()));
/* 106 */       ac22.setAab033(((AB02DTO)ab02Lst.get(i)).getAab033());
/* 107 */       ac22.setAae030(dto.getAae035());
/* 108 */       ac22.setAae002(syscal.getOpym());
/* 109 */       ac22.setEac066(dto.getEac066());
/* 110 */       ac22.setAac013(dto.getAac013());
/* 111 */       ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 112 */       ac22.setAae036(DateUtil.compactStringToDate(String.valueOf(dto.getAae036())));
/* 113 */       ac22.setAae011(name);
/* 114 */       sess.save(ac22);
/*     */     } 
/*     */ 
/*     */     
/* 118 */     PeopertyDTO ssdto = new PeopertyDTO();
/* 119 */     ssdto.setAab301(dto.getAab301());
/* 120 */     ssdto.setEab009(dto.getEab009());
/* 121 */     ssdto.setEab030(dto.getEab030());
/* 122 */     ssdto.setAac012(dto.getAac012());
/* 123 */     eventDto.setAaz309("AC30");
/* 124 */     Long aaz308_ac30 = null;
/*     */     try {
/* 126 */       aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/* 127 */     } catch (Exception e) {
/* 128 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 130 */     Long aaz308_final = aaz308_ac30;
/* 131 */     ShuXingAlterBS sxbs = new ShuXingAlterBS();
/* 132 */     PeopertyDTO dto_old = sxbs.getPeopertyDTO(Long.valueOf(dto.getAac001().longValue()));
/* 133 */     List<Ac31> ac31Lst = null;
/*     */     try {
/* 135 */       ac31Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, dto_old, 
/* 136 */           ssdto, Ac31.class, 
/* 137 */           (CopyEventBeanInterfaceTwo)new Object(this, aaz308_final));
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
/* 155 */     catch (Exception e) {
/* 156 */       throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿檣" + e.getMessage() + "}!");
/*     */     } 
/* 158 */     Ac30 ac30 = new Ac30();
/* 159 */     ac30.setAaz308(aaz308_ac30);
/* 160 */     ac30.setAac001(Long.valueOf(dto.getAac001().longValue()));
/* 161 */     ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/* 162 */     ac30.setAae160("102");
/* 163 */     ac30.setAae036(HBUtil.getSysdate());
/* 164 */     ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 165 */     sess.save(ac30);
/* 166 */     for (int j = 0; j < ac31Lst.size(); j++) {
/* 167 */       Ac31 ac31 = ac31Lst.get(j);
/* 168 */       if (ac31.getAaz205() != null)
/*     */       {
/*     */         
/* 171 */         sess.save(ac31);
/*     */       }
/*     */     } 
/*     */     
/* 175 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\aloneinjury\AloneInjuryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
