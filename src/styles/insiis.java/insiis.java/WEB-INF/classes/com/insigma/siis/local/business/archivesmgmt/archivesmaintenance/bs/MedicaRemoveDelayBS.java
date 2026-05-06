/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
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
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.MedicaRemoveDelayDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.common.BatchOplog;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.Ab02DTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class MedicaRemoveDelayBS extends BSSupport {
/*     */   private List<Ac05> ac05List;
/*     */   
/*     */   public MedicaRemoveDelayBS() {
/*  30 */     if (this.ac05List == null) {
/*  31 */       this.ac05List = new ArrayList<Ac05>();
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
/*     */   public Object save(BatchInsureAndTerminateDTO ac01dto, MedicaRemoveDelayDTO dto, BatchOplog blog) throws AppException {
/*  45 */     HBSession sess = HBUtil.getHBSession();
/*  46 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  47 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  48 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  49 */     SysCal syscal = new SysCal();
/*  50 */     eventDto.setAaz002(dto.getAaz002());
/*  51 */     List<Ab02DTO> listLst = dto.getListData();
/*  52 */     Long aac001 = ac01dto.getAac001();
/*  53 */     for (int i = 0; i < listLst.size(); i++) {
/*  54 */       String aae140 = ((Ab02DTO)listLst.get(i)).getAae140();
/*  55 */       List<Ac20DTO> list = bs.checkPerson(aac001, aae140);
/*  56 */       Long aaz159 = Long.valueOf(0L);
/*  57 */       if (list != null && !list.isEmpty()) {
/*  58 */         if (((Ac20DTO)list.get(0)).getAac008().equalsIgnoreCase("4")) {
/*  59 */           eventDto.setAaz309("AC21");
/*  60 */           Long aaz308 = null;
/*     */           try {
/*  62 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  63 */           } catch (Exception e) {
/*  64 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/*  66 */           Ac21 ac21 = new Ac21();
/*  67 */           ac21.setAac033(dto.getAae035());
/*  68 */           ac21.setAic001(Long.valueOf(0L));
/*  69 */           aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  70 */           ac21.setAaz159(aaz159);
/*  71 */           ac21.setAaz308(aaz308);
/*  72 */           ac21.setAac001(aac001);
/*  73 */           ac21.setAae140(aae140);
/*  74 */           ac21.setAac050(dto.getAac050());
/*  75 */           ac21.setAae030(Long.valueOf(DateUtil.addMonths(DateUtil.sysDateToNum().intValue() / 100, 0)));
/*  76 */           ac21.setAab050(dto.getAae035());
/*  77 */           ac21.setEac086(((Ab02DTO)listLst.get(i)).getEac086());
/*  78 */           ac21.setAae206(dto.getAae035());
/*  79 */           ac21.setEac070(dto.getEac070());
/*  80 */           ac21.setAae036(HBUtil.getSysdate());
/*  81 */           ac21.setAae011(name);
/*  82 */           ac21.setAae002(syscal.getOpym());
/*  83 */           sess.save(ac21);
/*     */           
/*  85 */           eventDto.setAaz309("AC22");
/*  86 */           Long aaz308_ac22 = null;
/*     */           try {
/*  88 */             aaz308_ac22 = 
/*  89 */               BusinessLogBS.initializeBusEvent(eventDto);
/*  90 */           } catch (Exception e) {
/*  91 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/*  93 */           Ac22 ac22 = new Ac22();
/*  94 */           ac22.setAaz308(aaz308_ac22);
/*  95 */           ac22.setAaz159(aaz159);
/*  96 */           ac22.setAaa027("330499");
/*  97 */           ac22.setAac013("2");
/*  98 */           ac22.setAaz001(dto.getAaz001());
/*  99 */           ac22.setAac001(aac001);
/* 100 */           ac22.setAae140(aae140);
/* 101 */           ac22.setEzd001(((Ab02DTO)listLst.get(i)).getEzd001());
/* 102 */           ac22.setEac066("110");
/* 103 */           ac22.setAae030(Long.valueOf(DateUtil.addMonths(DateUtil.sysDateToNum().intValue() / 100, 0)));
/* 104 */           ac22.setAac050(dto.getAac050());
/* 105 */           ac22.setAaz289(Long.valueOf(((Ab02DTO)listLst.get(i)).getAaz289().longValue()));
/* 106 */           ac22.setAab033(((Ab02DTO)listLst.get(i)).getAab033());
/* 107 */           ac22.setAic020(((Ab02DTO)listLst.get(i)).getAae180_lower());
/* 108 */           ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 109 */           ac22.setAae036(HBUtil.getSysdate());
/* 110 */           ac22.setAae002(syscal.getOpym());
/* 111 */           ac22.setAae011(name);
/* 112 */           sess.save(ac22);
/*     */         } else {
/*     */           
/* 115 */           aaz159 = ((Ac20DTO)list.get(0)).getAaz159();
/* 116 */           Ac02 ac02 = (Ac02)sess.load(Ac02.class, aaz159);
/* 117 */           ac02.setEac070(dto.getEac070());
/* 118 */           ac02.setEac086(((Ab02DTO)listLst.get(i)).getEac086());
/* 119 */           sess.update(ac02);
/*     */           
/* 121 */           eventDto.setAaz309("AC22");
/* 122 */           Long aaz308_ac22 = null;
/*     */           try {
/* 124 */             aaz308_ac22 = 
/* 125 */               BusinessLogBS.initializeBusEvent(eventDto);
/* 126 */           } catch (Exception e) {
/* 127 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 129 */           Ac22 ac22 = new Ac22();
/* 130 */           ac22.setAaz308(aaz308_ac22);
/* 131 */           ac22.setAaz159(aaz159);
/* 132 */           ac22.setAaa027(((Ac20DTO)list.get(0)).getAaa027());
/* 133 */           ac22.setAac013(((Ac20DTO)list.get(0)).getAac013());
/* 134 */           ac22.setAaz001(dto.getAaz001());
/* 135 */           ac22.setAac001(aac001);
/* 136 */           ac22.setAae140(aae140);
/* 137 */           ac22.setEzd001(((Ab02DTO)listLst.get(i)).getEzd001());
/* 138 */           ac22.setEac066("110");
/* 139 */           ac22.setAae030(Long.valueOf(DateUtil.addMonths(DateUtil.sysDateToNum().intValue() / 100, 0)));
/* 140 */           ac22.setAac050(dto.getAac050());
/* 141 */           ac22.setAaz289(Long.valueOf(((Ab02DTO)listLst.get(i)).getAaz289().longValue()));
/* 142 */           ac22.setAab033(((Ab02DTO)listLst.get(i)).getAab033());
/* 143 */           ac22.setAic020(((Ab02DTO)listLst.get(i)).getAae180_lower());
/* 144 */           ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 145 */           ac22.setAae036(HBUtil.getSysdate());
/* 146 */           ac22.setAae002(syscal.getOpym());
/* 147 */           ac22.setAae011(name);
/* 148 */           sess.save(ac22);
/*     */           
/* 150 */           if (((Ac20DTO)list.get(0)).getAac031().equalsIgnoreCase("1")) {
/* 151 */             Long aaz308 = null;
/* 152 */             eventDto.setAaz309("AC05");
/*     */             try {
/* 154 */               aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 155 */             } catch (Exception e) {
/* 156 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 158 */             Ac05 ac05 = new Ac05();
/* 159 */             ac05.setAaz308(aaz308);
/* 160 */             ac05.setAac050(dto.getAac050());
/* 161 */             ac05.setAaz159(Long.valueOf(((Ac20DTO)list.get(0)).getAaz159().longValue()));
/* 162 */             ac05.setAaz157(Long.valueOf(((Ac20DTO)list.get(0)).getAaz157().longValue()));
/* 163 */             ac05.setAae035(Long.valueOf(DateUtil.addMonths(DateUtil.sysDateToNum().intValue() / 100, 0)));
/* 164 */             ac05.setAae160(dto.getAae160());
/* 165 */             ac05.setAae036(HBUtil.getSysdate());
/* 166 */             ac05.setAae011(name);
/* 167 */             sess.save(ac05);
/*     */             
/* 169 */             Ac24 ac24 = new Ac24();
/* 170 */             ac24.setAaz308(aaz308);
/* 171 */             ac24.setEae001("AC20");
/* 172 */             ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 173 */             ac24.setAae122("AAC031");
/* 174 */             ac24.setAae123(((Ac20DTO)list.get(0)).getAac031());
/* 175 */             ac24.setAae124("3");
/* 176 */             ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 177 */             sess.save(ac24);
/*     */           } 
/*     */         } 
/*     */       } else {
/*     */         
/* 182 */         eventDto.setAaz309("AC21");
/* 183 */         Long aaz308 = null;
/*     */         try {
/* 185 */           aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 186 */         } catch (Exception e) {
/* 187 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 189 */         Ac21 ac21 = new Ac21();
/* 190 */         ac21.setAac033(dto.getAae035());
/* 191 */         ac21.setAic001(Long.valueOf(0L));
/* 192 */         aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 193 */         ac21.setAaz159(aaz159);
/* 194 */         ac21.setAaz308(aaz308);
/* 195 */         ac21.setAac001(aac001);
/* 196 */         ac21.setAae140(aae140);
/* 197 */         ac21.setAac050(dto.getAac050());
/* 198 */         ac21.setAae030(Long.valueOf(DateUtil.addMonths(DateUtil.sysDateToNum().intValue() / 100, 0)));
/* 199 */         ac21.setAab050(dto.getAae035());
/* 200 */         ac21.setEac086(((Ab02DTO)listLst.get(i)).getEac086());
/* 201 */         ac21.setAae206(dto.getAae035());
/* 202 */         ac21.setEac070(dto.getEac070());
/* 203 */         ac21.setAae036(HBUtil.getSysdate());
/* 204 */         ac21.setAae011(name);
/* 205 */         ac21.setAae002(syscal.getOpym());
/* 206 */         sess.save(ac21);
/*     */         
/* 208 */         eventDto.setAaz309("AC22");
/* 209 */         Long aaz308_ac22 = null;
/*     */         try {
/* 211 */           aaz308_ac22 = 
/* 212 */             BusinessLogBS.initializeBusEvent(eventDto);
/* 213 */         } catch (Exception e) {
/* 214 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 216 */         Ac22 ac22 = new Ac22();
/* 217 */         ac22.setAaz308(aaz308_ac22);
/* 218 */         ac22.setAaz159(aaz159);
/* 219 */         ac22.setAaa027("330499");
/* 220 */         ac22.setAac013("2");
/* 221 */         ac22.setAaz001(dto.getAaz001());
/* 222 */         ac22.setAac001(aac001);
/* 223 */         ac22.setAae140(aae140);
/* 224 */         ac22.setEzd001(((Ab02DTO)listLst.get(i)).getEzd001());
/* 225 */         ac22.setEac066("110");
/* 226 */         ac22.setAae030(Long.valueOf(DateUtil.addMonths(DateUtil.sysDateToNum().intValue() / 100, 0)));
/* 227 */         ac22.setAac050(dto.getAac050());
/* 228 */         ac22.setAaz289(Long.valueOf(((Ab02DTO)listLst.get(i)).getAaz289().longValue()));
/* 229 */         ac22.setAab033(((Ab02DTO)listLst.get(i)).getAab033());
/* 230 */         ac22.setAic020(((Ab02DTO)listLst.get(i)).getAae180_lower());
/* 231 */         ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 232 */         ac22.setAae036(HBUtil.getSysdate());
/* 233 */         ac22.setAae002(syscal.getOpym());
/* 234 */         ac22.setAae011(name);
/* 235 */         sess.save(ac22);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 240 */     blog.writeSbdsUserLog(dto.getAaz001(), aac001);
/* 241 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\MedicaRemoveDelayBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
