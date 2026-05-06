/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.medicaremove;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.common.BatchOplog;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.Ab02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.medicaremove.MedicareMoveDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class MedicareMoveBS extends BSSupport {
/*     */   private List<Ac05> ac05List;
/*     */   
/*     */   public MedicareMoveBS() {
/*  29 */     if (this.ac05List == null) {
/*  30 */       this.ac05List = new ArrayList<Ac05>();
/*     */     }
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
/*     */   
/*     */   public Object save(BatchInsureAndTerminateDTO ac01dto, MedicareMoveDTO dto, BatchOplog blog) throws AppException {
/*  44 */     HBSession sess = HBUtil.getHBSession();
/*  45 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  46 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  47 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  48 */     SysCal syscal = new SysCal();
/*  49 */     eventDto.setAaz002(dto.getAaz002());
/*  50 */     List<Ab02DTO> listLst = dto.getListData();
/*  51 */     Long aac001 = ac01dto.getAac001();
/*  52 */     for (int i = 0; i < listLst.size(); i++) {
/*  53 */       String aae140 = ((Ab02DTO)listLst.get(i)).getAae140();
/*  54 */       List<Ac20DTO> list = bs.checkPerson(aac001, aae140);
/*  55 */       Long aaz159 = Long.valueOf(0L);
/*  56 */       if (list != null && !list.isEmpty()) {
/*  57 */         if (((Ac20DTO)list.get(0)).getAac008().equalsIgnoreCase("4")) {
/*  58 */           eventDto.setAaz309("AC21");
/*  59 */           Long aaz308 = null;
/*     */           try {
/*  61 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  62 */           } catch (Exception e) {
/*  63 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/*  65 */           Ac21 ac21 = new Ac21();
/*  66 */           ac21.setAac033(dto.getAae035());
/*  67 */           ac21.setAic001(Long.valueOf(0L));
/*  68 */           aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  69 */           ac21.setAaz159(aaz159);
/*  70 */           ac21.setAaz308(aaz308);
/*  71 */           ac21.setAac001(aac001);
/*  72 */           ac21.setAae140(aae140);
/*  73 */           ac21.setAac050(dto.getAac050());
/*  74 */           ac21.setAae030(dto.getAae035());
/*  75 */           ac21.setAab050(dto.getAae035());
/*  76 */           ac21.setEac086(((Ab02DTO)listLst.get(i)).getEac086());
/*  77 */           ac21.setAae206(dto.getAae035());
/*  78 */           ac21.setEac070(dto.getEac070());
/*  79 */           ac21.setAae036(HBUtil.getSysdate());
/*  80 */           ac21.setAae011(name);
/*  81 */           ac21.setAae002(syscal.getOpym());
/*  82 */           sess.save(ac21);
/*     */           
/*  84 */           eventDto.setAaz309("AC22");
/*  85 */           Long aaz308_ac22 = null;
/*     */           try {
/*  87 */             aaz308_ac22 = 
/*  88 */               BusinessLogBS.initializeBusEvent(eventDto);
/*  89 */           } catch (Exception e) {
/*  90 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/*  92 */           Ac22 ac22 = new Ac22();
/*  93 */           ac22.setAaz308(aaz308_ac22);
/*  94 */           ac22.setAaz159(aaz159);
/*  95 */           ac22.setAaa027("330499");
/*  96 */           ac22.setAac013("2");
/*  97 */           ac22.setAaz001(dto.getAaz001());
/*  98 */           ac22.setAac001(aac001);
/*  99 */           ac22.setAae140(aae140);
/* 100 */           ac22.setEzd001(((Ab02DTO)listLst.get(i)).getEzd001());
/* 101 */           ac22.setEac066("110");
/* 102 */           ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 103 */           ac22.setAac050(dto.getAac050());
/* 104 */           ac22.setAaz289(Long.valueOf(((Ab02DTO)listLst.get(i)).getAaz289().longValue()));
/* 105 */           ac22.setAab033(((Ab02DTO)listLst.get(i)).getAab033());
/* 106 */           ac22.setAic020(((Ab02DTO)listLst.get(i)).getAae180_lower());
/* 107 */           ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 108 */           ac22.setAae036(HBUtil.getSysdate());
/* 109 */           ac22.setAae002(syscal.getOpym());
/* 110 */           ac22.setAae011(name);
/* 111 */           sess.save(ac22);
/*     */         } else {
/*     */           
/* 114 */           aaz159 = ((Ac20DTO)list.get(0)).getAaz159();
/* 115 */           Ac02 ac02 = (Ac02)sess.load(Ac02.class, aaz159);
/* 116 */           ac02.setEac070(dto.getEac070());
/* 117 */           ac02.setEac086(((Ab02DTO)listLst.get(i)).getEac086());
/* 118 */           sess.update(ac02);
/*     */           
/* 120 */           eventDto.setAaz309("AC22");
/* 121 */           Long aaz308_ac22 = null;
/*     */           try {
/* 123 */             aaz308_ac22 = 
/* 124 */               BusinessLogBS.initializeBusEvent(eventDto);
/* 125 */           } catch (Exception e) {
/* 126 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 128 */           Ac22 ac22 = new Ac22();
/* 129 */           ac22.setAaz308(aaz308_ac22);
/* 130 */           ac22.setAaz159(aaz159);
/* 131 */           ac22.setAaa027(((Ac20DTO)list.get(0)).getAaa027());
/* 132 */           ac22.setAac013(((Ac20DTO)list.get(0)).getAac013());
/* 133 */           ac22.setAaz001(dto.getAaz001());
/* 134 */           ac22.setAac001(aac001);
/* 135 */           ac22.setAae140(aae140);
/* 136 */           ac22.setEzd001(((Ab02DTO)listLst.get(i)).getEzd001());
/* 137 */           ac22.setEac066("110");
/* 138 */           ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 139 */           ac22.setAac050(dto.getAac050());
/* 140 */           ac22.setAaz289(Long.valueOf(((Ab02DTO)listLst.get(i)).getAaz289().longValue()));
/* 141 */           ac22.setAab033(((Ab02DTO)listLst.get(i)).getAab033());
/* 142 */           ac22.setAic020(((Ab02DTO)listLst.get(i)).getAae180_lower());
/* 143 */           ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 144 */           ac22.setAae036(HBUtil.getSysdate());
/* 145 */           ac22.setAae002(syscal.getOpym());
/* 146 */           ac22.setAae011(name);
/* 147 */           sess.save(ac22);
/*     */           
/* 149 */           if (((Ac20DTO)list.get(0)).getAac031().equalsIgnoreCase("1")) {
/* 150 */             Long aaz308 = null;
/* 151 */             eventDto.setAaz309("AC05");
/*     */             try {
/* 153 */               aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 154 */             } catch (Exception e) {
/* 155 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 157 */             Ac05 ac05 = new Ac05();
/* 158 */             ac05.setAaz308(aaz308);
/* 159 */             ac05.setAac050(dto.getAac050());
/* 160 */             ac05.setAaz159(Long.valueOf(((Ac20DTO)list.get(0)).getAaz159().longValue()));
/* 161 */             ac05.setAaz157(Long.valueOf(((Ac20DTO)list.get(0)).getAaz157().longValue()));
/* 162 */             ac05.setAae035(Long.valueOf(dto.getAae035().longValue()));
/* 163 */             ac05.setAae160(dto.getAae160());
/* 164 */             ac05.setAae036(HBUtil.getSysdate());
/* 165 */             ac05.setAae011(name);
/* 166 */             sess.save(ac05);
/*     */             
/* 168 */             Ac24 ac24 = new Ac24();
/* 169 */             ac24.setAaz308(aaz308);
/* 170 */             ac24.setEae001("AC20");
/* 171 */             ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 172 */             ac24.setAae122("AAC031");
/* 173 */             ac24.setAae123(((Ac20DTO)list.get(0)).getAac031());
/* 174 */             ac24.setAae124("3");
/* 175 */             ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 176 */             sess.save(ac24);
/*     */           } 
/*     */         } 
/*     */       } else {
/*     */         
/* 181 */         eventDto.setAaz309("AC21");
/* 182 */         Long aaz308 = null;
/*     */         try {
/* 184 */           aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 185 */         } catch (Exception e) {
/* 186 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 188 */         Ac21 ac21 = new Ac21();
/* 189 */         ac21.setAac033(dto.getAae035());
/* 190 */         ac21.setAic001(Long.valueOf(0L));
/* 191 */         aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 192 */         ac21.setAaz159(aaz159);
/* 193 */         ac21.setAaz308(aaz308);
/* 194 */         ac21.setAac001(aac001);
/* 195 */         ac21.setAae140(aae140);
/* 196 */         ac21.setAac050(dto.getAac050());
/* 197 */         ac21.setAae030(dto.getAae035());
/* 198 */         ac21.setAab050(dto.getAae035());
/* 199 */         ac21.setEac086(((Ab02DTO)listLst.get(i)).getEac086());
/* 200 */         ac21.setAae206(dto.getAae035());
/* 201 */         ac21.setEac070(dto.getEac070());
/* 202 */         ac21.setAae036(HBUtil.getSysdate());
/* 203 */         ac21.setAae011(name);
/* 204 */         ac21.setAae002(syscal.getOpym());
/* 205 */         sess.save(ac21);
/*     */         
/* 207 */         eventDto.setAaz309("AC22");
/* 208 */         Long aaz308_ac22 = null;
/*     */         try {
/* 210 */           aaz308_ac22 = 
/* 211 */             BusinessLogBS.initializeBusEvent(eventDto);
/* 212 */         } catch (Exception e) {
/* 213 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 215 */         Ac22 ac22 = new Ac22();
/* 216 */         ac22.setAaz308(aaz308_ac22);
/* 217 */         ac22.setAaz159(aaz159);
/* 218 */         ac22.setAaa027("330499");
/* 219 */         ac22.setAac013("2");
/* 220 */         ac22.setAaz001(dto.getAaz001());
/* 221 */         ac22.setAac001(aac001);
/* 222 */         ac22.setAae140(aae140);
/* 223 */         ac22.setEzd001(((Ab02DTO)listLst.get(i)).getEzd001());
/* 224 */         ac22.setEac066("110");
/* 225 */         ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 226 */         ac22.setAac050(dto.getAac050());
/* 227 */         ac22.setAaz289(Long.valueOf(((Ab02DTO)listLst.get(i)).getAaz289().longValue()));
/* 228 */         ac22.setAab033(((Ab02DTO)listLst.get(i)).getAab033());
/* 229 */         ac22.setAic020(((Ab02DTO)listLst.get(i)).getAae180_lower());
/* 230 */         ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 231 */         ac22.setAae036(HBUtil.getSysdate());
/* 232 */         ac22.setAae002(syscal.getOpym());
/* 233 */         ac22.setAae011(name);
/* 234 */         sess.save(ac22);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 239 */     blog.writeSbdsUserLog(dto.getAaz001(), aac001);
/* 240 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\medicaremove\MedicareMoveBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
