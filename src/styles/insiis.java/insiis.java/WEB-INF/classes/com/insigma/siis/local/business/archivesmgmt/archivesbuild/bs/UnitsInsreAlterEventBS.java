/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ac01DataDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CollectRuleDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurealter.UnitsInsreAlterDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class UnitsInsreAlterEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void save(UnitsInsreAlterDTO dto) throws AppException {
/*  35 */     HBSession sess = HBUtil.getHBSession();
/*  36 */     UnitsPublicBS upbs = new UnitsPublicBS();
/*  37 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  38 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  39 */     SysCal syscal = new SysCal();
/*  40 */     eventDto.setAaz002(dto.getAaz002());
/*  41 */     List<Ac01DataDTO> ac01List = dto.getAc01List();
/*  42 */     List<InsureDTO> ab02List = dto.getAb02List();
/*  43 */     List<InsureDTO> ab03List = dto.getAb03List();
/*  44 */     for (int i = 0; i < ac01List.size(); i++) {
/*  45 */       Long aac001 = ((Ac01DataDTO)ac01List.get(i)).getAac001();
/*  46 */       eventDto.setAaz309("AC05");
/*  47 */       Long aaz308 = null;
/*  48 */       for (int j = 0; j < ab02List.size(); j++) {
/*  49 */         String aae140 = ((InsureDTO)ab02List.get(j)).getAae140();
/*  50 */         String ezd001 = ((InsureDTO)ab02List.get(j)).getEzd001();
/*  51 */         String aab033 = ((InsureDTO)ab02List.get(j)).getAab033();
/*  52 */         Long aaz289 = ((InsureDTO)ab02List.get(j)).getAaz289();
/*  53 */         Query query_ac20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140=:aae140 and  a.aaz289=:aaz289");
/*  54 */         query_ac20.setLong("aac001", aac001.longValue());
/*  55 */         query_ac20.setLong("aaz289", aaz289.longValue());
/*  56 */         query_ac20.setString("aae140", aae140);
/*  57 */         List<Ac20> ac20Lst = query_ac20.list();
/*  58 */         if (ac20Lst != null && !ac20Lst.isEmpty()) {
/*     */           try {
/*  60 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  61 */           } catch (Exception e) {
/*  62 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/*  64 */           Ac05 ac05 = new Ac05();
/*  65 */           ac05.setAaz308(aaz308);
/*  66 */           ac05.setAac050(dto.getAac050());
/*  67 */           ac05.setAaz159(Long.valueOf(((Ac20)ac20Lst.get(0)).getAaz159().longValue()));
/*  68 */           ac05.setAaz157(Long.valueOf(((Ac20)ac20Lst.get(0)).getAaz157().longValue()));
/*  69 */           ac05.setAae035(dto.getAae035());
/*  70 */           ac05.setAae160(dto.getAae160());
/*  71 */           ac05.setAae036(HBUtil.getSysdate());
/*  72 */           ac05.setAae011(name);
/*  73 */           sess.save(ac05);
/*     */           
/*  75 */           if (aae140.equals("22") && aae140.equals("23")) {
/*  76 */             Ac24 ac24 = new Ac24();
/*  77 */             ac24.setAaz308(aaz308);
/*  78 */             ac24.setEae001("AC20");
/*  79 */             ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/*  80 */             ac24.setAae122("AAC031");
/*  81 */             ac24.setAae124("3");
/*  82 */             ac24.setAae121("涓汉缂磋垂鐘舵€?);
/*  83 */             sess.save(ac24);
/*     */           } else {
/*  85 */             Long aaz289new = Long.valueOf(0L);
/*  86 */             String ezd001new = null;
/*  87 */             String aab033new = null;
/*  88 */             for (int n = 0; n < ab03List.size(); n++) {
/*  89 */               if (((InsureDTO)ab03List.get(n)).getAae140().equals(aae140)) {
/*  90 */                 aaz289new = ((InsureDTO)ab03List.get(n)).getAaz289();
/*  91 */                 ezd001new = ((InsureDTO)ab03List.get(n)).getEzd001();
/*  92 */                 aab033new = ((InsureDTO)ab03List.get(n)).getAab033();
/*     */                 break;
/*     */               } 
/*     */             } 
/*  96 */             if (aaz289new.longValue() != 0L && ezd001new != null && aab033new != null) {
/*  97 */               Ac24 ac24 = new Ac24();
/*  98 */               ac24.setAaz308(aaz308);
/*  99 */               ac24.setEae001("AC20");
/* 100 */               ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 101 */               ac24.setAae122("AAZ289");
/* 102 */               ac24.setAae123((String)aaz289);
/* 103 */               ac24.setAae124((String)aaz289new);
/* 104 */               ac24.setAae121("寰佺即瑙勫垯鍙傛暟ID");
/* 105 */               sess.save(ac24);
/* 106 */               if (!ezd001new.equalsIgnoreCase(ezd001)) {
/* 107 */                 Ac24 ac24_1 = new Ac24();
/* 108 */                 ac24_1.setAaz308(aaz308);
/* 109 */                 ac24_1.setEae001("AC20");
/* 110 */                 ac24_1.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 111 */                 ac24_1.setAae122("EZD001");
/* 112 */                 ac24_1.setAae123(ezd001);
/* 113 */                 ac24_1.setAae124(ezd001new);
/* 114 */                 ac24_1.setAae121("鐗规畩鏍囧織");
/* 115 */                 sess.save(ac24_1);
/*     */               } 
/*     */               
/* 118 */               if (!aab033new.equalsIgnoreCase(aab033)) {
/* 119 */                 Ac24 ac24_2 = new Ac24();
/* 120 */                 ac24_2.setAaz308(aaz308);
/* 121 */                 ac24_2.setEae001("AC20");
/* 122 */                 ac24_2.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 123 */                 ac24_2.setAae122("AAB033");
/* 124 */                 ac24_2.setAae123(aab033);
/* 125 */                 ac24_2.setAae124(aab033new);
/* 126 */                 ac24_2.setAae121("寰佹敹鏂瑰紡");
/* 127 */                 sess.save(ac24_2);
/*     */               } 
/*     */               
/* 130 */               if (aaz289new.longValue() == 1002L || aaz289new.longValue() == 1003L || aaz289new.longValue() == 1004L || aaz289new.longValue() == 1006L) {
/* 131 */                 Long aae035 = syscal.getOpym();
/* 132 */                 CollectRuleDTO ruledto = upbs.getAic020ByPayBaseControl(aaz289new, aae035);
/* 133 */                 Ac24 ac24_1 = new Ac24();
/* 134 */                 ac24_1.setAaz308(aaz308);
/* 135 */                 ac24_1.setEae001("AC20");
/* 136 */                 ac24_1.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 137 */                 ac24_1.setAae122("AIC020");
/* 138 */                 ac24_1.setAae124((String)ruledto.getAae180_lower());
/* 139 */                 ac24_1.setAae121("缂磋垂鍩烘暟");
/* 140 */                 sess.save(ac24_1);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 148 */       List<Ac02DTO> list = new ArrayList<Ac02DTO>();
/* 149 */       InsuranceRelationDTO relationdto = new InsuranceRelationDTO();
/* 150 */       InsuranceRelation insurance = new InsuranceRelation();
/* 151 */       String aaa027 = null;
/* 152 */       String eac066 = null;
/* 153 */       String aac013 = null;
/* 154 */       Double aic020 = Double.valueOf(0.0D);
/* 155 */       int flag1 = 0;
/* 156 */       for (int k = 0; k < ab02List.size(); k++) {
/* 157 */         if (((InsureDTO)ab02List.get(k)).getAae140().equals("20")) {
/* 158 */           String aae140 = ((InsureDTO)ab02List.get(k)).getAae140();
/* 159 */           Long aaz289 = ((InsureDTO)ab02List.get(k)).getAaz289();
/* 160 */           Query query_ac20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140=:aae140 and  a.aaz289=:aaz289");
/* 161 */           query_ac20.setLong("aac001", aac001.longValue());
/* 162 */           query_ac20.setLong("aaz289", aaz289.longValue());
/* 163 */           query_ac20.setString("aae140", aae140);
/* 164 */           List<Ac20> ac20Lst = query_ac20.list();
/* 165 */           if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 166 */             aaa027 = ((Ac20)ac20Lst.get(0)).getAaa027();
/* 167 */             eac066 = ((Ac20)ac20Lst.get(0)).getEac066();
/* 168 */             aac013 = ((Ac20)ac20Lst.get(0)).getAac013();
/* 169 */             aic020 = ((Ac20)ac20Lst.get(0)).getAic020();
/*     */           } 
/*     */         } 
/*     */       } 
/* 173 */       for (int m = 0; m < ab03List.size(); m++) {
/*     */ 
/*     */         
/* 176 */         Query query_ac02 = sess.createQuery("from Ac02 a where a.aae140=:aae140 and a.aac001=:aac001 and a.aac008='1'");
/* 177 */         query_ac02.setString("aae140", ((InsureDTO)ab03List.get(m)).getAae140());
/* 178 */         query_ac02.setLong("aac001", aac001.longValue());
/* 179 */         List<Ac02> ac02Lst = query_ac02.list();
/*     */         
/* 181 */         Ac02DTO ac02dto = new Ac02DTO();
/* 182 */         ac02dto.setAae140(((InsureDTO)ab03List.get(m)).getAae140());
/* 183 */         ac02dto.setAaa027(aaa027);
/* 184 */         ac02dto.setAac001(aac001);
/* 185 */         ac02dto.setEac086("1");
/* 186 */         list.add(ac02dto);
/* 187 */         relationdto.setAc02(list);
/*     */         
/* 189 */         Long aaz159 = Long.valueOf(0L);
/* 190 */         if (ac02Lst == null || ac02Lst.isEmpty()) {
/* 191 */           eventDto.setAaz309("AC21");
/* 192 */           Long aaz308_ac21 = null;
/*     */           try {
/* 194 */             aaz308_ac21 = BusinessLogBS.initializeBusEvent(eventDto);
/* 195 */           } catch (Exception e) {
/* 196 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 198 */           Ac21 ac21 = new Ac21();
/* 199 */           ac21.setAaa027(aaa027);
/* 200 */           ac21.setAac001(aac001);
/* 201 */           ac21.setAae140(((InsureDTO)ab03List.get(m)).getAae140());
/* 202 */           ac21.setAac050(dto.getAac050());
/* 203 */           ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 204 */           ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/* 205 */           ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/* 206 */           ac21.setAic001(Long.valueOf(0L));
/* 207 */           ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/* 208 */           ac21.setEac086("1");
/* 209 */           ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/* 210 */           aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 211 */           ac21.setAaz159(aaz159);
/* 212 */           ac21.setAaz308(aaz308_ac21);
/* 213 */           ac21.setAae036(HBUtil.getSysdate());
/* 214 */           ac21.setAae011(name);
/* 215 */           ac21.setEac070("0");
/* 216 */           if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/* 217 */             throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*     */           }
/* 219 */           sess.save(ac21);
/*     */         } else {
/* 221 */           aaz159 = ((Ac02)ac02Lst.get(0)).getAaz159();
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 226 */         eventDto.setAaz309("AC22");
/* 227 */         Long aaz308_ac22 = null;
/*     */         try {
/* 229 */           aaz308_ac22 = 
/* 230 */             BusinessLogBS.initializeBusEvent(eventDto);
/* 231 */         } catch (Exception e) {
/* 232 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 234 */         Ac22 ac22 = new Ac22();
/* 235 */         ac22.setAaa027(aaa027);
/* 236 */         ac22.setAaz001(dto.getAaz001());
/* 237 */         ac22.setAac001(aac001);
/* 238 */         ac22.setAae140(((InsureDTO)ab03List.get(m)).getAae140());
/* 239 */         ac22.setEzd001(((InsureDTO)ab03List.get(m)).getEzd001());
/* 240 */         ac22.setEac066(eac066);
/* 241 */         ac22.setAac050(dto.getAac050());
/* 242 */         ac22.setAac013(aac013);
/* 243 */         ac22.setAaz289(Long.valueOf(((InsureDTO)ab03List.get(m)).getAaz289().longValue()));
/* 244 */         ac22.setAab033(((InsureDTO)ab03List.get(m)).getAab033());
/* 245 */         ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*     */         
/* 247 */         if (((InsureDTO)ab03List.get(m)).getAae140().substring(0, 1).equalsIgnoreCase("2")) {
/*     */           
/* 249 */           CollectRuleDTO ruledto = (new UnitsPublicBS()).getAic020ByPayBaseControl(Long.valueOf(((InsureDTO)ab03List.get(m)).getAaz289().longValue()), syscal.getOpym());
/* 250 */           if (ruledto != null) {
/* 251 */             ac22.setAic020(ruledto.getAae180_lower());
/*     */           } else {
/* 253 */             ac22.setAic020(Double.valueOf(0.0D));
/*     */           } 
/*     */         } else {
/*     */           
/* 257 */           ac22.setAic020(aic020);
/*     */         } 
/*     */         
/* 260 */         ac22.setAaz308(aaz308_ac22);
/* 261 */         ac22.setAaz159(aaz159);
/* 262 */         ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 263 */         ac22.setAae036(HBUtil.getSysdate());
/* 264 */         ac22.setAae011(name);
/* 265 */         sess.save(ac22);
/* 266 */         flag1 = 1;
/*     */       } 
/*     */       
/* 269 */       if (flag1 == 1)
/* 270 */         insurance.Relation(relationdto, eac066); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\UnitsInsreAlterEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
