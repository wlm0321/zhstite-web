/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn2;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn3;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acp2;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.specialPersonConfirm.SpecialPersonConfirmDTO;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.specialPersonConfirm.specialPersonConfirmSaveDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ public class SpecialPersonConfirmBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<SpecialPersonConfirmDTO> getPersonInfo(Long jfnd, String lx, String eac130, String eac131) throws AppException {
/*  29 */     HBSession sess = HBUtil.getHBSession();
/*  30 */     List<SpecialPersonConfirmDTO> dtos = new ArrayList<SpecialPersonConfirmDTO>();
/*  31 */     String sql = "";
/*  32 */     if (lx == null || lx.equals(""))
/*  33 */       throw new AppException(""); 
/*  34 */     if (lx.equals("01")) {
/*  35 */       sql = String.valueOf(sql) + " select aac001,eac130,eac131,eac001,aac003,aac004,aae135,eac133,hkc009 eac1332,(select  bbb.aaa103 from ac20 aaa,aa10 bbb where aaa.aac001=t.aac001 and aaa.aae140 in ('25') and aaa.aac031='1' and bbb.aaa100='AAE140' and bbb.aaa102=aaa.aae140) || (select ','||bbb.aaa103 from ac20ac25 aaa,aa10 bbb where aaa.aac001=t.aac001 and aaa.aae140 in ('20') and aaa.aac031='1' and bbb.aaa100='AAE140' and bbb.aaa102=aaa.aae140) aae140";
/*  36 */       sql = String.valueOf(sql) + " from ( ";
/*  37 */       sql = String.valueOf(sql) + " select a.aac001," + 
/*     */ 
/*     */         
/*  40 */         "(select aaa103 from aa10 where aaa100='EAB009' and aaa102=c.eab009) eac130," + 
/*  41 */         "(select aaa103 from aa10 where aaa100='EAB030' and aaa102=c.eab030) eac131," + 
/*  42 */         " a.eac001," + 
/*  43 */         " a.aac003," + 
/*  44 */         " (select aaa103 from aa10 where aaa100='AAC004' and aaa102=a.aac004) aac004," + 
/*  45 */         " a.aae135," + 
/*  46 */         " (select aaa103 from aa10 where aaa100='EAC133' and aaa102=b.eac133) eac133," + 
/*  47 */         " (select aaa103 from aa10 where aaa100='HKC009' and aaa102=c.hkc009) hkc009" + 
/*  48 */         " from ac01 a,acn2 b right join (select bb.aac001,aa.hkc009,aa.eab009,aa.eab030 from hkc1 aa,hkc2 bb where aa.hkc001=bb.hkc001 and aa.aae100='1' and (bb.hkc305 is null or bb.hkc305='1') and bb.hkc023 != '2' ";
/*  49 */       if (eac130 != null && !eac130.equals("")) {
/*  50 */         sql = String.valueOf(sql) + " and aa.eab009='" + eac130 + "'";
/*     */       }
/*  52 */       if (eac131 != null && !eac131.equals("")) {
/*  53 */         sql = String.valueOf(sql) + " and aa.eab030='" + eac131 + "'";
/*     */       }
/*  55 */       sql = String.valueOf(sql) + " ) c on b.aac001=c.aac001 and c.hkc009 in ('1','2')" + 
/*  56 */         " where a.aac001=b.aac001" + 
/*  57 */         " and not exists(select 1 from adf6 aaa where aaa.de_cardid = a.aae135)" + 
/*  58 */         " and a.aac001 not in (select aac001 from rujh_temp_sw_20141023)" + 
/*  59 */         "and a.aac001 not in (select aac001 from acp2 bbb where a.aac001=bbb.aac001 and bbb.aae100='1' and bbb.eac177='" + jfnd + "' and bbb.eac181='01' and bbb.eac182='1')";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  66 */       sql = String.valueOf(sql) + " ) t" + 
/*  67 */         " order by eac130,eac131,aac003";
/*     */     }
/*  69 */     else if (lx.equals("02")) {
/*  70 */       sql = String.valueOf(sql) + " select aac001,eac130,eac131,eac001,aac003,aac004,aae135,eac133,hkc009 eac1332,(select  bbb.aaa103 from ac20 aaa,aa10 bbb where aaa.aac001=t.aac001 and aaa.aae140 in ('25') and aaa.aac031='1' and bbb.aaa100='AAE140' and bbb.aaa102=aaa.aae140) || (select ','||bbb.aaa103 from ac20ac25 aaa,aa10 bbb where aaa.aac001=t.aac001 and aaa.aae140 in ('20') and aaa.aac031='1' and bbb.aaa100='AAE140' and bbb.aaa102=aaa.aae140) aae140";
/*  71 */       sql = String.valueOf(sql) + " from ( ";
/*  72 */       sql = String.valueOf(sql) + " select a.aac001," + 
/*     */ 
/*     */         
/*  75 */         "(select aaa103 from aa10 where aaa100='EAB009' and aaa102=c.eab009) eac130," + 
/*  76 */         "(select aaa103 from aa10 where aaa100='EAB030' and aaa102=c.eab030) eac131," + 
/*  77 */         " a.eac001," + 
/*  78 */         " a.aac003," + 
/*  79 */         " (select aaa103 from aa10 where aaa100='AAC004' and aaa102=a.aac004) aac004," + 
/*  80 */         " a.aae135," + 
/*  81 */         " (select aaa103 from aa10 where aaa100='EAC133' and aaa102=b.eac133) eac133," + 
/*  82 */         " (select aaa103 from aa10 where aaa100='HKC009' and aaa102=c.hkc009) hkc009" + 
/*  83 */         " from ac01 a,acn2 b right join (select bb.aac001,aa.hkc009,aa.eab009,aa.eab030 from hkc1 aa,hkc2 bb where aa.hkc001=bb.hkc001 and aa.aae100='1' and (bb.hkc305 is null or bb.hkc305='1')";
/*  84 */       if (eac130 != null && !eac130.equals("")) {
/*  85 */         sql = String.valueOf(sql) + " and aa.eab009='" + eac130 + "'";
/*     */       }
/*  87 */       if (eac131 != null && !eac131.equals("")) {
/*  88 */         sql = String.valueOf(sql) + " and aa.eab030='" + eac131 + "'";
/*     */       }
/*  90 */       Long nd = Long.valueOf(jfnd.longValue() - 1L);
/*  91 */       sql = String.valueOf(sql) + "\t) c on b.aac001=c.aac001 and c.hkc009 in ('3','4')" + 
/*  92 */         " where a.aac001=b.aac001" + 
/*  93 */         " and not exists(select 1 from adf6 aaa where aaa.de_cardid = a.aae135)" + 
/*  94 */         " and a.aac001 not in (select aac001 from rujh_temp_sw_20141023)" + 
/*  95 */         "and a.aac001 not in (select aac001 from acp2 bbb where a.aac001=bbb.aac001 and bbb.aae100='1' and bbb.eac177='" + jfnd + "' and bbb.eac181='02' and bbb.eac182='1')" + 
/*     */         
/*  97 */         " and (" + nd + "1231-a.aac006 <160000 or " + nd + "1231-a.aac006 >600000)" + 
/*  98 */         " and (b.eac133 not in ('04') or b.eac133 is null)";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 105 */       sql = String.valueOf(sql) + " ) t" + 
/* 106 */         " order by eac130,eac131,aac003";
/*     */     }
/* 108 */     else if (lx.equals("03")) {
/* 109 */       sql = String.valueOf(sql) + " select aac001,eac130,eac131,eac001,aac003,aac004,aae135,eac133,hkc009 eac1332,(select  bbb.aaa103 from ac20 aaa,aa10 bbb where aaa.aac001=t.aac001 and aaa.aae140 in ('25') and aaa.aac031='1' and bbb.aaa100='AAE140' and bbb.aaa102=aaa.aae140) || (select ','||bbb.aaa103 from ac20ac25 aaa,aa10 bbb where aaa.aac001=t.aac001 and aaa.aae140 in ('20') and aaa.aac031='1' and bbb.aaa100='AAE140' and bbb.aaa102=aaa.aae140) aae140";
/* 110 */       sql = String.valueOf(sql) + " from ( ";
/* 111 */       sql = String.valueOf(sql) + " select a.aac001," + 
/*     */ 
/*     */         
/* 114 */         "(select aaa103 from aa10 where aaa100='EAB009' and aaa102=c.eab009) eac130," + 
/* 115 */         "(select aaa103 from aa10 where aaa100='EAB030' and aaa102=c.eab030) eac131," + 
/* 116 */         " a.eac001," + 
/* 117 */         " a.aac003," + 
/* 118 */         " (select aaa103 from aa10 where aaa100='AAC004' and aaa102=a.aac004) aac004," + 
/* 119 */         " a.aae135," + 
/* 120 */         " (select aaa103 from aa10 where aaa100='EAC133' and aaa102=b.eac133) eac133," + 
/* 121 */         " (select aaa103 from aa10 where aaa100='HKC009' and aaa102=c.hkc009) hkc009" + 
/* 122 */         " from ac01 a,acn2 b right join (select bb.aac001,aa.hkc009,aa.eab009,aa.eab030 from hkc1 aa,hkc2 bb where aa.hkc001=bb.hkc001 and aa.aae100='1' and (bb.hkc305 is null or bb.hkc305='1')";
/* 123 */       if (eac130 != null && !eac130.equals("")) {
/* 124 */         sql = String.valueOf(sql) + " and aa.eab009='" + eac130 + "'";
/*     */       }
/* 126 */       if (eac131 != null && !eac131.equals("")) {
/* 127 */         sql = String.valueOf(sql) + " and aa.eab030='" + eac131 + "'";
/*     */       }
/* 129 */       sql = String.valueOf(sql) + " ) c on b.aac001=c.aac001 and c.hkc009 in ('3','4')" + 
/* 130 */         " where a.aac001=b.aac001" + 
/* 131 */         " and not exists (select 1 from adf6 aaa where aaa.de_cardid = a.aae135)" + 
/* 132 */         " and a.aac001 not in (select aac001 from rujh_temp_sw_20141023)" + 
/* 133 */         "and a.aac001 not in (select aac001 from acp2 bbb where a.aac001=bbb.aac001 and bbb.aae100='1' and bbb.eac177='" + jfnd + "' and bbb.eac181='03' and bbb.eac182='1')" + 
/* 134 */         " and (b.eac133 not in ('02') or b.eac133 is null)";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 141 */       sql = String.valueOf(sql) + " ) t" + 
/* 142 */         " order by eac130,eac131,aac003";
/* 143 */     } else if (!lx.equals("04")) {
/*     */       
/* 145 */       if (lx.equals("05")) {
/* 146 */         sql = String.valueOf(sql) + " select distinct aac001,eac130,eac131,eac001,aac003,aac004,aae135,eac134,cjr eac1342,(select  bbb.aaa103 from ac20 aaa,aa10 bbb where aaa.aac001=t.aac001 and aaa.aae140 in ('25') and aaa.aac031='1' and bbb.aaa100='AAE140' and bbb.aaa102=aaa.aae140) || (select ','||bbb.aaa103 from ac20ac25 aaa,aa10 bbb where aaa.aac001=t.aac001 and aaa.aae140 in ('20') and aaa.aac031='1' and bbb.aaa100='AAE140' and bbb.aaa102=aaa.aae140) aae140" + 
/* 147 */           " from (" + 
/* 148 */           " select a.aac001,(select aaa103 from aa10 where aaa100='EAC130' and aaa102=b.eac130) eac130," + 
/* 149 */           " (select aaa103 from aa10 where aaa100='EAC131' and aaa102=b.eac131) eac131," + 
/* 150 */           " a.eac001," + 
/* 151 */           " a.aac003," + 
/* 152 */           " (select aaa103 from aa10 where aaa100='AAC004' and aaa102=a.aac004) aac004," + 
/* 153 */           " a.aae135," + 
/* 154 */           " (select aaa103 from aa10 where aaa100='EAC134' and aaa102=b.eac134) eac134," + 
/* 155 */           " decode(c.aac001,null,'鏃?,'娈嬬柧浜?) cjr" + 
/* 156 */           " from ac01 a,acn2 b left join acp1 c on c.aac001=b.aac001" + 
/* 157 */           " where a.aac001=b.aac001" + 
/* 158 */           " and b.eac134='02'" + 
/* 159 */           " and not exists(select 1 from adf6 aaa where aaa.de_cardid = a.aae135)" + 
/* 160 */           " and a.aac001!= 3011687800 " + 
/* 161 */           " and a.aac001 not in (select aac001 from rujh_temp_sw_20141023)" + 
/* 162 */           "and a.aac001 not in (select aac001 from acp2 bbb where a.aac001=bbb.aac001 and bbb.aae100='1' and bbb.eac177='" + jfnd + "' and bbb.eac181='05' and bbb.eac182='1')";
/* 163 */         if (eac130 != null && !eac130.equals("")) {
/* 164 */           sql = String.valueOf(sql) + " and b.eac130='" + eac130 + "'";
/*     */         }
/* 166 */         if (eac131 != null && !eac131.equals("")) {
/* 167 */           sql = String.valueOf(sql) + " and b.eac131='" + eac131 + "'";
/*     */         }
/* 169 */         sql = String.valueOf(sql) + " union all" + 
/* 170 */           " select a.aac001,(select aaa103 from aa10 where aaa100='EAC130' and aaa102=b.eac130) eac130," + 
/* 171 */           " (select aaa103 from aa10 where aaa100='EAC131' and aaa102=b.eac131) eac131," + 
/* 172 */           " a.eac001," + 
/* 173 */           " a.aac003," + 
/* 174 */           " (select aaa103 from aa10 where aaa100='AAC004' and aaa102=a.aac004) aac004," + 
/* 175 */           " a.aae135," + 
/* 176 */           " (select aaa103 from aa10 where aaa100='EAC134' and aaa102=b.eac134) eac134," + 
/* 177 */           " decode(c.aac001,null,'鏃?,'娈嬬柧浜?) cjr" + 
/* 178 */           " from ac01 a,acn2 b right join acp1 c on c.aac001=b.aac001" + 
/* 179 */           " where a.aac001=b.aac001" + 
/* 180 */           " and not exists(select 1 from adf6 aaa where aaa.de_cardid = a.aae135)" + 
/* 181 */           " and a.aac001!= 3011687800 " + 
/* 182 */           " and a.aac001 not in (select aac001 from rujh_temp_sw_20141023)" + 
/* 183 */           "and a.aac001 not in (select aac001 from acp2 bbb where a.aac001=bbb.aac001 and bbb.aae100='1' and bbb.eac177='" + jfnd + "' and bbb.eac181='05' and bbb.eac182='1')" + 
/* 184 */           "and a.aac001 not in (3011628285,3011539845)";
/* 185 */         if (eac130 != null && !eac130.equals("")) {
/* 186 */           sql = String.valueOf(sql) + " and b.eac130='" + eac130 + "'";
/*     */         }
/* 188 */         if (eac131 != null && !eac131.equals("")) {
/* 189 */           sql = String.valueOf(sql) + " and b.eac131='" + eac131 + "'";
/*     */         }
/* 191 */         sql = String.valueOf(sql) + " ) t" + 
/* 192 */           " order by eac130,eac131,aac003";
/* 193 */       } else if (!lx.equals("06")) {
/*     */         
/* 195 */         if (lx.equals("20"))
/* 196 */         { sql = String.valueOf(sql) + " select aac001,eac130,eac131,eac001,aac003,aac004,aae135,eac133,hkc009 eac1332,(select  bbb.aaa103 from ac20 aaa,aa10 bbb where aaa.aac001=t.aac001 and aaa.aae140 in ('25') and aaa.aac031='1' and bbb.aaa100='AAE140' and bbb.aaa102=aaa.aae140) || (select ','||bbb.aaa103 from ac20ac25 aaa,aa10 bbb where aaa.aac001=t.aac001 and aaa.aae140 in ('20') and aaa.aac031='1' and bbb.aaa100='AAE140' and bbb.aaa102=aaa.aae140) aae140";
/* 197 */           sql = String.valueOf(sql) + " from ( ";
/* 198 */           sql = String.valueOf(sql) + " select a.aac001," + 
/*     */ 
/*     */             
/* 201 */             "(select aaa103 from aa10 where aaa100='EAB009' and aaa102=c.eab009) eac130," + 
/* 202 */             "(select aaa103 from aa10 where aaa100='EAB030' and aaa102=c.eab030) eac131," + 
/* 203 */             " a.eac001," + 
/* 204 */             " a.aac003," + 
/* 205 */             " (select aaa103 from aa10 where aaa100='AAC004' and aaa102=a.aac004) aac004," + 
/* 206 */             " a.aae135," + 
/* 207 */             " (select aaa103 from aa10 where aaa100='EAC133' and aaa102=b.eac133) eac133," + 
/* 208 */             " (select aaa103 from aa10 where aaa100='HKC009' and aaa102=c.hkc009) hkc009" + 
/* 209 */             " from ac01 a,acn2 b right join (select bb.aac001,aa.hkc009,aa.eab009,aa.eab030 from hkc1 aa,hkc2 bb where aa.hkc001=bb.hkc001 and aa.aae100='1' and (bb.hkc305 is null or bb.hkc305='1')";
/* 210 */           if (eac130 != null && !eac130.equals("")) {
/* 211 */             sql = String.valueOf(sql) + " and aa.eab009='" + eac130 + "'";
/*     */           }
/* 213 */           if (eac131 != null && !eac131.equals("")) {
/* 214 */             sql = String.valueOf(sql) + " and aa.eab030='" + eac131 + "'";
/*     */           }
/* 216 */           sql = String.valueOf(sql) + " and aa.aab301='330411' ";
/* 217 */           sql = String.valueOf(sql) + "\t) c on b.aac001=c.aac001 and c.hkc009 in ('3','4')" + 
/* 218 */             " where a.aac001=b.aac001" + 
/* 219 */             " and not exists(select 1 from adf6 aaa where aaa.de_cardid = a.aae135)" + 
/* 220 */             " and a.aac001 not in (select aac001 from rujh_temp_sw_20141023)" + 
/* 221 */             "and a.aac001 not in (select aac001 from acp2 bbb where a.aac001=bbb.aac001 and bbb.aae100='1' and bbb.eac177='" + jfnd + "' and bbb.eac181='20' and bbb.eac182='1')" + 
/*     */             
/* 223 */             " and (b.eac133 not in ('04') or b.eac133 is null)";
/* 224 */           sql = String.valueOf(sql) + " ) t" + 
/* 225 */             " order by eac130,eac131,aac003"; } 
/*     */       } 
/* 227 */     }  SQLQuery sQLQuery = sess.createSQLQuery(sql);
/*     */     
/* 229 */     Iterator<Object[]> ite1 = sQLQuery.list().iterator();
/* 230 */     while (ite1.hasNext()) {
/* 231 */       SpecialPersonConfirmDTO dto = new SpecialPersonConfirmDTO();
/* 232 */       Object[] obj = ite1.next();
/* 233 */       if (obj[0] != null) {
/* 234 */         dto.setAac001(Long.valueOf(obj[0].toString()));
/*     */       }
/* 236 */       if (obj[1] != null) {
/* 237 */         dto.setEac130(obj[1].toString());
/*     */       }
/* 239 */       if (obj[2] != null) {
/* 240 */         dto.setEac131(obj[2].toString());
/*     */       }
/* 242 */       if (obj[3] != null) {
/* 243 */         dto.setEac001(obj[3].toString());
/*     */       }
/* 245 */       if (obj[4] != null) {
/* 246 */         dto.setAac003(obj[4].toString());
/*     */       }
/* 248 */       if (obj[5] != null) {
/* 249 */         dto.setAac004(obj[5].toString());
/*     */       }
/* 251 */       if (obj[6] != null) {
/* 252 */         dto.setAae135(obj[6].toString());
/*     */       }
/* 254 */       if (obj[7] != null) {
/* 255 */         if (lx.equals("01") || lx.equals("02") || lx.equals("03")) {
/* 256 */           dto.setEac133(obj[7].toString());
/* 257 */         } else if (lx.equals("05")) {
/* 258 */           dto.setEac134(obj[7].toString());
/*     */         } 
/*     */       }
/* 261 */       if (obj[8] != null) {
/* 262 */         if (lx.equals("01") || lx.equals("02") || lx.equals("03")) {
/*     */           
/* 264 */           dto.setEac1332(obj[8].toString());
/* 265 */         } else if (lx.equals("05")) {
/* 266 */           dto.setEac1342(obj[8].toString());
/*     */         } 
/*     */       }
/*     */       
/* 270 */       if (obj[9] != null) {
/* 271 */         dto.setAae140(obj[9].toString());
/*     */       }
/* 273 */       dtos.add(dto);
/*     */     } 
/*     */ 
/*     */     
/* 277 */     return dtos;
/*     */   }
/*     */   
/*     */   public void save(specialPersonConfirmSaveDTO dto) throws AppException {
/* 281 */     HBSession sess = HBUtil.getHBSession();
/* 282 */     for (int i = 0; i < dto.getGridList().size(); i++) {
/* 283 */       SpecialPersonConfirmDTO sp = dto.getGridList().get(i);
/*     */       
/* 285 */       Query queryAcp2 = sess.createQuery("from Acp2 where aac001=:aac001 and aae100='1' and eac181=:eac181 and eac182='1'");
/* 286 */       queryAcp2.setLong("aac001", sp.getAac001().longValue());
/* 287 */       queryAcp2.setString("eac181", dto.getLx());
/* 288 */       List<Acp2> acp2List = queryAcp2.list();
/* 289 */       if (acp2List.size() > 0) {
/*     */ 
/*     */ 
/*     */         
/* 293 */         Acp2 acp21 = acp2List.get(0);
/* 294 */         Query queryAcn3 = sess.createQuery("from Acn3 where aaz308=:aaz308");
/* 295 */         queryAcn3.setLong("aaz308", acp21.getAaz308().longValue());
/* 296 */         List<Acn3> acn3List = queryAcn3.list();
/* 297 */         if (acn3List.size() > 0) {
/* 298 */           Acn3 acn3 = acn3List.get(0);
/*     */           
/* 300 */           Query queryAcn2 = sess.createQuery("from Acn2 where aac001=:aac001");
/* 301 */           queryAcn2.setLong("aac001", acp21.getAac001().longValue());
/* 302 */           List<Acn2> acn2List = queryAcn2.list();
/* 303 */           if (acn2List.size() > 0) {
/* 304 */             Acn2 acn2 = acn2List.get(0);
/* 305 */             BeanUtil.propertyCopy(acn3, acn2);
/* 306 */             sess.update(acn2);
/*     */           } 
/*     */         } 
/*     */         
/* 310 */         acp21.setAae100("0");
/* 311 */         sess.update(acp21);
/* 312 */         sess.flush();
/*     */       } 
/*     */ 
/*     */       
/* 316 */       Long aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "ACP2");
/* 317 */       Acp2 acp2 = new Acp2();
/* 318 */       acp2.setAaz308(aaz308);
/* 319 */       acp2.setEac177(dto.getJfnd());
/* 320 */       acp2.setAac001(sp.getAac001());
/* 321 */       acp2.setAae036(HBUtil.getSysdate());
/* 322 */       acp2.setAae100("1");
/* 323 */       acp2.setEac182("1");
/* 324 */       if (dto.getLx().equals("01")) {
/* 325 */         acp2.setEac133("01");
/* 326 */         acp2.setEac1332(sp.getEac1332());
/* 327 */         acp2.setEac181("01");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/* 334 */       else if (dto.getLx().equals("02")) {
/* 335 */         acp2.setEac133("02");
/* 336 */         acp2.setEac1332(sp.getEac1332());
/* 337 */         acp2.setEac181("02");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/* 344 */       else if (dto.getLx().equals("03")) {
/* 345 */         acp2.setEac133("04");
/* 346 */         acp2.setEac1332(sp.getEac1332());
/* 347 */         acp2.setEac181("03");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/* 354 */       else if (dto.getLx().equals("04")) {
/* 355 */         acp2.setEac133("03");
/* 356 */         acp2.setEac1332(sp.getEac1332());
/* 357 */         acp2.setEac181("04");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/* 364 */       else if (dto.getLx().equals("05")) {
/*     */ 
/*     */         
/* 367 */         if (sp.getEac1343() != null && sp.getEac1343().equals("鍚?)) {
/* 368 */           acp2.setEac134("01");
/* 369 */           acp2.setEac1342(sp.getEac1342());
/* 370 */           acp2.setEac181("05");
/*     */         } else {
/* 372 */           acp2.setEac134("02");
/* 373 */           acp2.setEac1342(sp.getEac1342());
/* 374 */           acp2.setEac181("05");
/*     */         
/*     */         }
/*     */ 
/*     */       
/*     */       }
/* 380 */       else if (dto.getLx().equals("06")) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 387 */         acp2.setEac166("02");
/* 388 */         acp2.setEac1662(sp.getEac1662());
/* 389 */         acp2.setEac181("06");
/* 390 */       } else if (dto.getLx().equals("20")) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 397 */         acp2.setEac133("05");
/* 398 */         acp2.setEac1662(sp.getEac1662());
/* 399 */         acp2.setEac181("20");
/*     */       } 
/* 401 */       sess.save(acp2);
/*     */ 
/*     */       
/* 404 */       if (sp.getEac1343() == null || !sp.getEac1343().equals("鍚?)) {
/*     */ 
/*     */ 
/*     */         
/* 408 */         Query queryac20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='25'");
/* 409 */         queryac20.setLong("aac001", sp.getAac001().longValue());
/* 410 */         List<Ac20> ac20List = queryac20.list();
/* 411 */         if (ac20List.size() > 0 && (
/* 412 */           (Ac20)ac20List.get(0)).getAaz289().longValue() - 2501L == 0L) {
/* 413 */           Ea31 ea31 = new Ea31();
/* 414 */           CopyIgnoreProperty.copy(ac20List.get(0), ea31);
/* 415 */           ea31.setAae031((new SysCal()).getOpym());
/* 416 */           Long eac123 = Long.valueOf(HBUtil.getSequence("SQ_EAC123"));
/* 417 */           ea31.setEac123(eac123);
/* 418 */           sess.save(ea31);
/* 419 */           ((Ac20)ac20List.get(0)).setAaz289(Long.valueOf(2504L));
/* 420 */           sess.update(ac20List.get(0));
/*     */         } 
/*     */       } 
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
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 438 */     HBSession sess = HBUtil.getHBSession();
/* 439 */     Query query = sess.createQuery("from Aa50 where aaz002=:aaz002 ");
/* 440 */     query.setLong("aaz002", aaz002.longValue());
/* 441 */     List<Aa50> aa50List = query.list();
/* 442 */     if (aa50List.size() > 0)
/* 443 */       for (int i = 0; i < aa50List.size(); i++) {
/* 444 */         Query queryAcp2 = sess.createQuery("from Acp2 where aaz308=:aaz308");
/* 445 */         queryAcp2.setLong("aaz308", ((Aa50)aa50List.get(i)).getAaz308().longValue());
/* 446 */         List<Acp2> acp2List = queryAcp2.list();
/* 447 */         if (acp2List.size() > 0) {
/* 448 */           Acp2 acp2 = acp2List.get(0);
/*     */           
/* 450 */           Query queryAcn2 = sess.createQuery("from Acn2 where aac001=:aac001");
/* 451 */           queryAcn2.setLong("aac001", ((Acp2)acp2List.get(0)).getAac001().longValue());
/* 452 */           List<Acn2> acn2List = queryAcn2.list();
/* 453 */           if (acn2List.size() > 0) {
/* 454 */             Acn2 acn2 = acn2List.get(0);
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
/* 467 */             Acn3 acn3 = new Acn3();
/*     */ 
/*     */ 
/*     */             
/* 471 */             if ((acp2.getEac181().equals("01") || acp2.getEac181().equals("02") || acp2.getEac181().equals("03") || acp2.getEac181().equals("04") || acp2.getEac181().equals("20")) && ((
/* 472 */               acn2.getEac133() == null && acp2.getEac133() != null) || !acn2.getEac133().equals(acp2.getEac133()))) {
/* 473 */               CopyIgnoreProperty.copy(acn2, acn3);
/* 474 */               acn3.setAaz308(acp2.getAaz308());
/* 475 */               sess.save(acn3);
/*     */               
/* 477 */               acn2.setEac133(acp2.getEac133());
/*     */             } 
/*     */             
/* 480 */             if (acp2.getEac181().equals("05") && ((
/* 481 */               acn2.getEac134() == null && acp2.getEac134() != null) || !acn2.getEac134().equals(acp2.getEac134()))) {
/* 482 */               CopyIgnoreProperty.copy(acn2, acn3);
/* 483 */               acn3.setAaz308(acp2.getAaz308());
/* 484 */               sess.save(acn3);
/*     */               
/* 486 */               acn2.setEac134(acp2.getEac134());
/*     */             } 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 492 */             if (acp2.getEac181().equals("06") && ((
/* 493 */               acn2.getEac166() == null && acp2.getEac166() != null) || !acn2.getEac166().equals(acp2.getEac166()))) {
/* 494 */               CopyIgnoreProperty.copy(acn2, acn3);
/* 495 */               acn3.setAaz308(acp2.getAaz308());
/* 496 */               sess.save(acn3);
/*     */               
/* 498 */               acn2.setEac166(acp2.getEac166());
/*     */             } 
/*     */             
/* 501 */             sess.update(acn2);
/*     */           } 
/*     */         } 
/*     */       }  
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\SpecialPersonConfirmBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
