/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.module.fundcollection.landpaymenttwo.landpaymenttwoDto;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class landpaymenttwoBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Long load(Long aac001) throws AppException {
/*  36 */     HBSession sess = HBUtil.getHBSession();
/*  37 */     Query queryAc10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='EAC311'");
/*  38 */     queryAc10.setLong("aac001", aac001.longValue());
/*  39 */     List<Ac10> ac10List = queryAc10.list();
/*  40 */     if (ac10List.size() > 0) {
/*  41 */       return Long.valueOf(((Ac10)ac10List.get(0)).getAac156());
/*     */     }
/*  43 */     return Long.valueOf(0L);
/*     */   }
/*     */   
/*     */   public void save(landpaymenttwoDto dto) throws AppException {
/*  47 */     SysCal syscal = new SysCal();
/*  48 */     HBSession sess = HBUtil.getHBSession();
/*  49 */     Query queryAc43 = sess.createQuery("from Ac43 where aac001=:aac001 and aaz001=:aaz001 and eac002='0' and aae003>=200611 and aae003 <=201108 and aae140='10' ");
/*  50 */     queryAc43.setLong("aac001", dto.getAac001().longValue());
/*  51 */     queryAc43.setLong("aaz001", dto.getAaz001().longValue());
/*  52 */     List<Ac43> ac43List = queryAc43.list();
/*     */     
/*  54 */     if (ac43List.size() > 0)
/*     */     {
/*     */ 
/*     */ 
/*     */       
/*  59 */       for (int i = 0; i < ac43List.size(); i++) {
/*  60 */         ((Ac43)ac43List.get(i)).setAae017("1");
/*  61 */         sess.update(ac43List.get(i));
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*  66 */     Long sj = dto.getSj();
/*     */     
/*  68 */     Query queryAc10 = sess.createQuery("from Ac10 where aac001=:aac001 and aac155='EAC311'");
/*  69 */     queryAc10.setLong("aac001", dto.getAac001().longValue());
/*  70 */     List<Ac10> ac10List = queryAc10.list();
/*  71 */     if (ac10List.size() > 0) {
/*  72 */       Ac10 ac10 = ac10List.get(0);
/*  73 */       ac10.setAac156(sj.toString());
/*  74 */       sess.update(ac10);
/*     */     } else {
/*  76 */       Ac10 ac10 = new Ac10();
/*  77 */       Long aaz305 = Long.valueOf(HBUtil.getSequence("SQ_AAZ305"));
/*  78 */       ac10.setAaz305(aaz305);
/*  79 */       ac10.setAac001(dto.getAac001());
/*  80 */       ac10.setAac155("EAC311");
/*  81 */       ac10.setAac156(sj.toString());
/*  82 */       sess.save(ac10);
/*     */     } 
/*     */     
/*  85 */     String aae135 = null;
/*  86 */     Query queryAc01 = sess.createQuery("from Ac01 where aac001=:aac001");
/*  87 */     queryAc01.setLong("aac001", dto.getAac001().longValue());
/*  88 */     List<Ac01> ac01List = queryAc01.list();
/*  89 */     if (ac01List.size() > 0) {
/*  90 */       aae135 = ((Ac01)ac01List.get(0)).getAae135();
/*     */     } else {
/*     */     
/*     */     } 
/*  94 */     String aac006 = aae135.substring(6, 12);
/*  95 */     Long sjtotx = null;
/*  96 */     if ("1".equals(((Ac01)ac01List.get(0)).getAac004()))
/*     */     {
/*  98 */       sjtotx = Long.valueOf(Long.valueOf(DateUtil.monthsBetween_D(Long.valueOf(String.valueOf(DateUtil.addMonths(Integer.valueOf(aac006).intValue(), 720)) + "01"), Long.valueOf(sj + "01"))).longValue() + 1L);
/*     */     }
/* 100 */     if ("2".equals(((Ac01)ac01List.get(0)).getAac004()))
/*     */     {
/* 102 */       sjtotx = Long.valueOf(Long.valueOf(DateUtil.monthsBetween_D(Long.valueOf(String.valueOf(DateUtil.addMonths(Integer.valueOf(aac006).intValue(), 600)) + "01"), Long.valueOf(sj + "01"))).longValue() + 1L);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 108 */     Long aac156 = null;
/*     */     
/* 110 */     queryAc10 = sess.createQuery("from Ac10  where aac001=:aac001 and aac155='EAC304'");
/* 111 */     queryAc10.setLong("aac001", dto.getAac001().longValue());
/* 112 */     ac10List = queryAc10.list();
/* 113 */     if (ac10List.size() > 0) {
/* 114 */       aac156 = Long.valueOf(((Ac10)ac10List.get(0)).getAac156());
/*     */     } else {
/*     */     
/*     */     } 
/*     */     
/* 119 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 120 */     List<Ac02> ac02Lst = bs.checkInsureInfotwo(dto.getAac001(), "10");
/*     */     
/* 122 */     if (ac02Lst != null && !ac02Lst.isEmpty())
/* 123 */       if (sjtotx.longValue() < aac156.longValue() + 180L) {
/*     */         
/* 125 */         for (int i = 0; i < sjtotx.longValue() - aac156.longValue(); i++) {
/* 126 */           Ac43 ac43 = new Ac43();
/* 127 */           ac43.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223").toString()));
/* 128 */           ac43.setEaz058(Long.valueOf(0L));
/* 129 */           ac43.setEaz035(Long.valueOf(0L));
/* 130 */           ac43.setAaa027("330400");
/* 131 */           ac43.setAae002(syscal.getOpym());
/* 132 */           Long aae003 = Long.valueOf(DateUtil.addMonths(201108, -i));
/* 133 */           ac43.setAae003(aae003);
/* 134 */           ac43.setAaa115("1");
/* 135 */           ac43.setEac066(null);
/* 136 */           ac43.setAac013(null);
/* 137 */           ac43.setAab033("0");
/* 138 */           ac43.setAac001(dto.getAac001());
/* 139 */           ac43.setAaz001(dto.getAaz001());
/* 140 */           ac43.setAae140("10");
/* 141 */           ac43.setEac003(Long.valueOf(1L));
/* 142 */           ac43.setEac002("0");
/* 143 */           ac43.setAaz289(Long.valueOf(1001L));
/* 144 */           ac43.setAic020(Double.valueOf(1532.5D));
/* 145 */           ac43.setAae020(Double.valueOf(0.0D));
/* 146 */           ac43.setAae021(Double.valueOf(0.0D));
/* 147 */           ac43.setAae022(Double.valueOf(0.0D));
/*     */           
/* 149 */           ac43.setAae024(Double.valueOf(0.0D));
/* 150 */           ac43.setAae025(Double.valueOf(0.0D));
/* 151 */           ac43.setAae026(Double.valueOf(0.0D));
/* 152 */           ac43.setAae027(Double.valueOf(0.0D));
/* 153 */           ac43.setAae028(Double.valueOf(0.0D));
/* 154 */           ac43.setAae029(Double.valueOf(0.0D));
/* 155 */           ac43.setAae023(Double.valueOf(49.38D));
/*     */           
/* 157 */           ac43.setAae058(Double.valueOf(49.38D));
/* 158 */           ac43.setAae017("0");
/* 159 */           ac43.setAae078("1");
/* 160 */           ac43.setAaz159(((Ac02)ac02Lst.get(0)).getAaz159());
/* 161 */           ac43.setAaz157(Long.valueOf(0L));
/* 162 */           ac43.setEzd001("00");
/* 163 */           ac43.setAaz308(Long.valueOf(0L));
/* 164 */           ac43.setAae079(DateUtil.stringToDate("2011-8-1", "yyyy-MM-dd"));
/* 165 */           ac43.setAaa121("A21099");
/* 166 */           sess.save(ac43);
/*     */         } 
/* 168 */         if (sjtotx.longValue() - aac156.longValue() < 180L) {
/* 169 */           Long zsys = Long.valueOf(180L - sjtotx.longValue() - aac156.longValue());
/*     */           
/* 171 */           Double je = Double.valueOf(20000.0D - 20000.0D * (sjtotx.longValue() - aac156.longValue()) / 180.0D);
/* 172 */           Ac43 ac43 = new Ac43();
/* 173 */           ac43.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223").toString()));
/* 174 */           ac43.setEaz058(Long.valueOf(0L));
/* 175 */           ac43.setEaz035(Long.valueOf(0L));
/* 176 */           ac43.setAaa027("330400");
/* 177 */           ac43.setAae002(syscal.getOpym());
/*     */           
/* 179 */           ac43.setAae003(Long.valueOf(201108L));
/* 180 */           ac43.setAaa115("1");
/* 181 */           ac43.setEac066(null);
/* 182 */           ac43.setAac013(null);
/* 183 */           ac43.setAab033("0");
/* 184 */           ac43.setAac001(dto.getAac001());
/* 185 */           ac43.setAaz001(dto.getAaz001());
/* 186 */           ac43.setAae140("10");
/* 187 */           ac43.setEac003(Long.valueOf(0L));
/* 188 */           ac43.setEac002("0");
/* 189 */           ac43.setAaz289(Long.valueOf(1001L));
/* 190 */           ac43.setAic020(Double.valueOf(0.0D));
/* 191 */           ac43.setAae020(Double.valueOf(0.0D));
/* 192 */           ac43.setAae021(Double.valueOf(0.0D));
/* 193 */           ac43.setAae022(Double.valueOf(0.0D));
/*     */           
/* 195 */           ac43.setAae024(Double.valueOf(0.0D));
/* 196 */           ac43.setAae025(Double.valueOf(0.0D));
/* 197 */           ac43.setAae026(Double.valueOf(0.0D));
/* 198 */           ac43.setAae027(Double.valueOf(0.0D));
/* 199 */           ac43.setAae028(Double.valueOf(0.0D));
/* 200 */           ac43.setAae029(Double.valueOf(0.0D));
/* 201 */           ac43.setAae023(je);
/*     */           
/* 203 */           ac43.setAae058(je);
/* 204 */           ac43.setAae017("0");
/* 205 */           ac43.setAae078("1");
/* 206 */           ac43.setAaz159(((Ac02)ac02Lst.get(0)).getAaz159());
/* 207 */           ac43.setAaz157(Long.valueOf(0L));
/* 208 */           ac43.setEzd001("00");
/* 209 */           ac43.setAaz308(Long.valueOf(0L));
/* 210 */           ac43.setAae079(DateUtil.stringToDate("2011-8-1", "yyyy-MM-dd"));
/* 211 */           ac43.setAaa121("A21099");
/* 212 */           sess.save(ac43);
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/* 217 */         for (int i = 0; i < 180; i++) {
/* 218 */           Ac43 ac43 = new Ac43();
/* 219 */           ac43.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223").toString()));
/* 220 */           ac43.setEaz058(Long.valueOf(0L));
/* 221 */           ac43.setEaz035(Long.valueOf(0L));
/* 222 */           ac43.setAaa027("330400");
/* 223 */           ac43.setAae002(syscal.getOpym());
/* 224 */           Long aae003 = Long.valueOf(DateUtil.addMonths(201108, -i));
/* 225 */           ac43.setAae003(aae003);
/* 226 */           ac43.setAaa115("1");
/* 227 */           ac43.setEac066(null);
/* 228 */           ac43.setAac013(null);
/* 229 */           ac43.setAab033("0");
/* 230 */           ac43.setAac001(dto.getAac001());
/* 231 */           ac43.setAaz001(dto.getAaz001());
/* 232 */           ac43.setAae140("10");
/* 233 */           ac43.setEac003(Long.valueOf(1L));
/* 234 */           ac43.setEac002("0");
/* 235 */           ac43.setAaz289(Long.valueOf(1001L));
/* 236 */           ac43.setAic020(Double.valueOf(1532.5D));
/* 237 */           ac43.setAae020(Double.valueOf(0.0D));
/* 238 */           ac43.setAae021(Double.valueOf(0.0D));
/* 239 */           ac43.setAae022(Double.valueOf(0.0D));
/*     */           
/* 241 */           ac43.setAae024(Double.valueOf(0.0D));
/* 242 */           ac43.setAae025(Double.valueOf(0.0D));
/* 243 */           ac43.setAae026(Double.valueOf(0.0D));
/* 244 */           ac43.setAae027(Double.valueOf(0.0D));
/* 245 */           ac43.setAae028(Double.valueOf(0.0D));
/* 246 */           ac43.setAae029(Double.valueOf(0.0D));
/* 247 */           ac43.setAae023(Double.valueOf(49.38D));
/*     */           
/* 249 */           ac43.setAae058(Double.valueOf(49.38D));
/* 250 */           ac43.setAae017("0");
/* 251 */           ac43.setAae078("1");
/* 252 */           ac43.setAaz159(((Ac02)ac02Lst.get(0)).getAaz159());
/* 253 */           ac43.setAaz157(Long.valueOf(0L));
/* 254 */           ac43.setEzd001("00");
/* 255 */           ac43.setAaz308(Long.valueOf(0L));
/* 256 */           ac43.setAae079(DateUtil.stringToDate("2011-8-1", "yyyy-MM-dd"));
/* 257 */           ac43.setAaa121("A21099");
/* 258 */           sess.save(ac43);
/*     */         } 
/*     */       }  
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\landpaymenttwoBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
