/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad52;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad53;
/*     */ import com.insigma.siis.local.business.zerobalance.CZ614DTO;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.module.financemgmt.injurypayments.InjuryPaymentsDto;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.text.ParseException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InjuryPaymentsBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public List<Ad11DTO> getFinanceanteDefray(String aae117, String begin_date, String end_date, String parm, String aab301, String aaa121_s, String aac001) throws AppException {
/*  40 */     HBSession session = HBUtil.getHBSession();
/*  41 */     CommonQueryBS query = new CommonQueryBS();
/*  42 */     query.setConnection(session.connection());
/*  43 */     if (parm.equals("L")) {
/*     */       
/*  45 */       query.setQuerySQL("select  ad11.Aac001, ab01.aab001, ac01.eac001,ac01.aac003,ad11.Aaz001,ad11.Aae008,ad11.Aae009,ad11.Aae010,sum(ad11.Ead031) Ead031 from ad11 ad11, ac01 ac01,acd8 acd8, ac82 ac82, aa50 aa50,ab01 ab01, (select  distinct lc18.aaz002,lc18.aac001,lc18.aaz127 from Lc18 lc18,aa50 aa50,operationaudit op,sbds_userlog userlog  where lc18.aaz308=aa50.aaz308 and aa50.aaz002=op.seno and op.opseno=userlog.opseno and userlog.functionid<>'3557eb5f8f66ad0e4bafbc6ae5fed70b') lc18 where  ad11.ead001 = acd8.ead001 and acd8.eaz070 = ac82.eaz070 and ac82.aaz308 = aa50.aaz308 and aa50.aaz002 = lc18.aaz002 and ac01.aac001=ad11.aac001 and ad11.aaz001 = ab01.aaz001 and lc18.aac001 = ad11.aac001 and ad11.Aae117='" + 
/*     */ 
/*     */ 
/*     */           
/*  49 */           aae117 + "' and to_date(to_char(ad11.Aae036,'yyyy-mm-dd'),'yyyy-mm-dd')" + 
/*  50 */           " between to_date('" + begin_date + "','yyyy-mm-dd') and  to_date('" + end_date + "','yyyy-mm-dd') and ad11.aaa121 like '" + parm + "%'" + 
/*  51 */           " group by ad11.Aac001,ad11.Aaz001,ad11.Aae008,ad11.Aae009,ad11.Aae010,ac01.aac003, ab01.aab001, ac01.eac001,lc18.aaz127 order by ab01.aab001, ac01.eac001");
/*     */     }
/*  53 */     else if (parm.equals("K")) {
/*     */ 
/*     */       
/*  56 */       String sql = new String(" ");
/*  57 */       String sqllx = new String(" ");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  64 */       if ("".equals(aab301)) {
/*  65 */         sql = String.valueOf(sql) + " ";
/*     */       } else {
/*  67 */         sql = String.valueOf(sql) + " And  trim(Ad11.aae011)  In (Select aaa102 From aa10 Where aaa100='USER' And aaa105 = '" + aab301 + "'  )";
/*     */       } 
/*  69 */       if ("".equals(aaa121_s)) {
/*  70 */         sqllx = String.valueOf(sqllx) + " ";
/*     */       } else {
/*  72 */         sqllx = String.valueOf(sqllx) + " and SBp_Public.f_Isbeingintersection('" + aaa121_s + "',ad11.aaa121,',') = 1 ";
/*     */       } 
/*     */       
/*  75 */       if ("".equals(aac001)) {
/*  76 */         sql = String.valueOf(sql) + " ";
/*     */       } else {
/*  78 */         sql = String.valueOf(sql) + " And ac01.aac001='" + aac001 + "' ";
/*     */       } 
/*  80 */       String sql1 = "select ad11.Ead001, ad11.aae036,ad11.Aac001,ac01.aac003,ad11.Aaz001,ad11.Aae008,ad11.Aae009,ad11.Aae010,sum(ad11.Ead031) Ead031,ad11.aaa121  from ad11 ad11,ac01 ac01,ae10 ae10 where ad11.aaz001=ae10.aaz001 and ad11.aaa121 in ('K10001', 'K10053','K10057','K10081','K10082','K10083','K10003','K10073','K10074','A20024','A20043','A20224','K10016','A30010','K10059') and ad11.aac001 = ac01.aac001 and ad11.aae117 = '0' and to_char(ad11.aae036,'yyyymmdd') between '" + 
/*     */ 
/*     */         
/*  83 */         begin_date.replace("-", "").trim() + "' and '" + end_date.replace("-", "").trim() + "' " + 
/*  84 */         sqllx + 
/*  85 */         sql + 
/*  86 */         "group by ad11.Aac001,ad11.Aaz001,ad11.Aae008,ad11.Aae009,ad11.Aae010,ac01.aac003,ad11.Ead001, ad11.aae036,ad11.aaa121  order by Ead031 ";
/*  87 */       query.setQuerySQL(sql1);
/*     */     }
/*  89 */     else if (parm.equals("M")) {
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
/*     */       
/* 107 */       String sql = new String(" ");
/* 108 */       String sqllx = new String(" ");
/* 109 */       if ("".equals(aab301)) {
/* 110 */         sql = String.valueOf(sql) + " ";
/*     */       } else {
/* 112 */         sql = String.valueOf(sql) + " and ae10.aab301='" + aab301 + "'";
/*     */       } 
/* 114 */       if ("".equals(aaa121_s)) {
/* 115 */         sqllx = String.valueOf(sqllx) + " ";
/*     */       } else {
/* 117 */         sqllx = String.valueOf(sqllx) + " and SBp_Public.f_Isbeingintersection('" + aaa121_s + "',ad11.aaa121,',') = 1 ";
/*     */       } 
/* 119 */       if ("M10012".equals(aaa121_s)) {
/* 120 */         query.setQuerySQL(" select  ad11.Ead001, ad11.aae036,ad11.Aac001,ad11.aae009 aac003,ad11.Aaz001,nvl((select AAA103 from v_aa10 where aaa100='AAE008' and aaa102=ad11.Aae008),ad11.aae008) Aae008,ad11.Aae009,ad11.Aae010,ad11.Ead031  from ad11 ad11 where ad11.aaa121='M10012' and  aae117 = '" + 
/*     */             
/* 122 */             aae117 + "'" + 
/* 123 */             sql + 
/* 124 */             sqllx + 
/* 125 */             " and to_char(ad11.aae036, 'yyyymmdd') >= to_char(to_date('" + begin_date + "','yyyy-mm-dd'),'yyyymmdd') " + 
/* 126 */             " and to_char(ad11.aae036, 'yyyymmdd') <= to_char(to_date('" + end_date + "','yyyy-mm-dd'),'yyyymmdd') order by ead031");
/*     */       } else {
/* 128 */         query.setQuerySQL("select ad11.Ead001, ad11.aae036,ad11.Aac001,ac01.aac003,ad11.Aaz001,ad11.Aae008,ad11.Aae009,ad11.Aae010,sum(ad11.Ead031) Ead031 from ad11 ad11, ac01 ac01,acd8 acd8,ac82 ac82,ae10 ae10 where acd8.aaz001=ae10.aaz001 and ad11.aaa121 like '" + 
/*     */             
/* 130 */             parm + "%' and aae117 = '" + aae117 + "' " + 
/* 131 */             " and ad11.ead001=acd8.ead001 and acd8.eaz070=ac82.eaz070  and " + 
/* 132 */             " to_char(ad11.aae036, 'yyyymmdd') >= to_char(to_date('" + begin_date + "','yyyy-mm-dd'),'yyyymmdd') and to_char(ad11.aae036, 'yyyymmdd') <= to_char(to_date('" + end_date + "','yyyy-mm-dd'),'yyyymmdd') " + 
/* 133 */             sql + 
/* 134 */             sqllx + 
/* 135 */             " and ad11.aac001 = ac01.aac001 group by ad11.Aac001,ad11.Aaz001," + 
/* 136 */             " ad11.Aae008,ad11.Aae009,ad11.Aae010,ac01.aac003,ad11.Ead001, ad11.aae036  " + 
/* 137 */             " union all " + 
/* 138 */             " select  ad11.Ead001, ad11.aae036,mc09.Aac001,ac01.aac003,mc09.Aaz001,Nvl((select AAA103 from v_aa10 where aaa100='AAE008' and aaa102=ad11.Aae008),ad11.AAE008) Aae008,ad11.Aae009,ad11.Aae010,ad11.Ead031 " + 
/* 139 */             " from ad11 ad11, ac01 ac01,ae10 ae10 ,mc09 mc09 " + 
/* 140 */             " where ad11.aaa121 = 'M10011' and aae117 = '" + aae117 + "' and mc09.aac001 = ac01.aac001 and ad11.aaz001=ae10.aaz001 and mc09.ead001=ad11.ead001 " + 
/* 141 */             sql + 
/* 142 */             sqllx + 
/* 143 */             " and to_char(ad11.aae036, 'yyyymmdd') >= to_char(to_date('" + begin_date + "','yyyy-mm-dd'),'yyyymmdd') " + 
/* 144 */             " and to_char(ad11.aae036, 'yyyymmdd') <= to_char(to_date('" + end_date + "','yyyy-mm-dd'),'yyyymmdd') order by ead031");
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 149 */     else if (parm.equals("T30015")) {
/* 150 */       query.setQuerySQL("select b.aae002,b.ead001,b.aae036,b.aac001,a.aac003,b.aaz001,sbp_public.f_get_codeview('AAE008', b.aae008) aae008,b.aae009,b.aae010,b.Ead031 ead031 from ac01 a, ad11 b, ae10 c where a.aac001 = b.aac001 and b.aaz001 = c.aaz001 and b.aaa121 = 'T30015'   and aae117 = '" + 
/*     */           
/* 152 */           aae117 + "'  and to_char(b.aae036,'yyyymmdd') between " + begin_date.replace("-", "").trim() + " and " + end_date.replace("-", "").trim() + " order by c.aab004, b.aae036");
/*     */     }
/* 154 */     else if (parm.equals("N")) {
/* 155 */       String sql = new String(" ");
/* 156 */       String sqllx = new String(" ");
/* 157 */       if ("".equals(aaa121_s)) {
/* 158 */         sqllx = String.valueOf(sqllx) + " ";
/*     */       } else {
/* 160 */         sqllx = String.valueOf(sqllx) + " and SBp_Public.f_Isbeingintersection('" + aaa121_s + "',f.aaa121,',') = 1 ";
/*     */       } 
/*     */       
/* 163 */       if ("".equals(aab301)) {
/* 164 */         sql = String.valueOf(sql) + " ";
/*     */       } else {
/* 166 */         sql = String.valueOf(sql) + " And  trim(f.aae011)  In (Select aaa102 From aa10 Where aaa100='USER' And aaa105 = '" + aab301 + "'  )";
/*     */       } 
/*     */       
/* 169 */       if ("".equals(aac001)) {
/* 170 */         sql = String.valueOf(sql) + " ";
/*     */       } else {
/* 172 */         sql = String.valueOf(sql) + " And c.aac001='" + aac001 + "' ";
/*     */       } 
/*     */       
/* 175 */       query.setQuerySQL("select f.ead001, f.Aac001,c.aac003,f.Aaz001,f.Aae008,f.Aae009,f.Aae010,sum(f.Ead031) Ead031,f.aaa121  from ac01 c, ae10 d,ad11 f where f.aae117 = '" + 
/* 176 */           aae117 + "'  " + 
/* 177 */           " and  c.aac001=f.aac001 and d.aaz001 = f.aaz001   " + 
/* 178 */           " and f.aaa121 in ('N10001','N10081','N10082','N10083','N20007') " + 
/* 179 */           " and to_char(f.aae036,'yyyymmdd') between '" + begin_date.replace("-", "").trim() + "' and '" + end_date.replace("-", "").trim() + "' " + 
/* 180 */           " and f.ead031<>0 " + 
/* 181 */           sqllx + sql + 
/* 182 */           " group by f.ead001, c.aac003,f.aae036,f.Aac001,f.Aaz001,f.Aae008,f.Aae009,f.Aae010,f.aaa121,f.aae117 order by Ead031 ");
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 187 */     Vector<?> vector = query.query();
/* 188 */     Iterator<?> iterator = vector.iterator();
/* 189 */     List<Ad11DTO> list = null;
/* 190 */     if (iterator.hasNext()) {
/* 191 */       list = new LinkedList<Ad11DTO>();
/* 192 */       while (iterator.hasNext()) {
/*     */         
/* 194 */         Ad11DTO dto = new Ad11DTO();
/* 195 */         HashMap tmp = (HashMap)iterator.next();
/* 196 */         if (tmp.get("aac001") != null)
/* 197 */           dto.setAac001(Long.valueOf(tmp.get("aac001").toString())); 
/* 198 */         if (tmp.get("aac003") != null)
/* 199 */           dto.setAac003(tmp.get("aac003").toString()); 
/* 200 */         if (tmp.get("aae008") != null)
/* 201 */           dto.setAae008(tmp.get("aae008").toString()); 
/* 202 */         if (tmp.get("aae009") != null)
/* 203 */           dto.setAae009(tmp.get("aae009").toString()); 
/* 204 */         if (tmp.get("aae010") != null)
/* 205 */           dto.setAae010(tmp.get("aae010").toString()); 
/* 206 */         if (tmp.get("aae011") != null)
/* 207 */           dto.setAae011(tmp.get("aae011").toString()); 
/* 208 */         if (tmp.get("ead031") != null)
/* 209 */           dto.setEad031(Double.valueOf(tmp.get("ead031").toString())); 
/* 210 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 213 */     return list;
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
/*     */   public void save(InjuryPaymentsDto dto) throws AppException, ParseException {
/* 225 */     HBSession session = HBUtil.getHBSession();
/* 226 */     CommonQueryBS query = new CommonQueryBS();
/* 227 */     query.setConnection(session.connection());
/* 228 */     if (dto.getAae117() == null || dto.getAae117().equals("") || dto.getBegin_date() == null || dto.getBegin_date().equals("") || dto.getEnd_date() == null || dto.getEnd_date().equals("") || dto.getParm() == null || dto.getParm().equals("")) {
/* 229 */       throw new AppException("鍙傛暟鏈夎锛?);
/*     */     }
/* 231 */     if (dto.getParm().equals("L")) {
/*     */       
/* 233 */       query.setQuerySQL("select ad11.Aac001,ab01.aab001, ac01.eac001, ac01.aac003, ad11.Aaz001, sbp_public.f_Get_Codeview('AAE008',ad11.Aae008) aae008, ad11.Aae009, ad11.Aae010, sum(ad11.Ead031) Ead031, wm_concat(ad11.ead001) ead001,'0' bh from ad11 ad11, ac01 ac01, acd8 acd8, ac82 ac82, aa50 aa50, ab01 ab01, (select distinct lc18.aaz002,lc18.aac001,lc18.aaz127 from lc18 lc18,aa50 aa50,operationaudit op,sbds_userlog userlog  where lc18.aaz308=aa50.aaz308 and aa50.aaz002=op.seno and op.opseno=userlog.opseno and userlog.functionid<>'3557eb5f8f66ad0e4bafbc6ae5fed70b') lc18 where ad11.ead001 = acd8.ead001 and acd8.eaz070 = ac82.eaz070 and ac82.aaz308 = aa50.aaz308 and aa50.aaz002 = lc18.aaz002 and ac01.aac001 = ad11.aac001 and lc18.aac001 = ad11.aac001 and ad11.aaz001 = ab01.aaz001 and ad11.Aae117 =" + 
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
/* 250 */           dto.getAae117() + 
/* 251 */           " and to_number(to_char(ad11.Aae036, 'yyyymmdd')) >= to_number('" + dto.getBegin_date().replace("-", "").trim() + "')" + 
/* 252 */           " and to_number(to_char(ad11.Aae036, 'yyyymmdd')) <= to_number('" + dto.getEnd_date().replace("-", "").trim() + "')" + 
/* 253 */           " and ad11.aaa121 like '%" + dto.getParm() + "%'" + 
/* 254 */           " group by ad11.Aac001," + 
/* 255 */           " ad11.Aaz001," + 
/* 256 */           " ad11.Aae008," + 
/* 257 */           " ad11.Aae009," + 
/* 258 */           " ad11.Aae010," + 
/* 259 */           " ac01.aac003,ab01.aab001, ac01.eac001,lc18.aaz127" + 
/* 260 */           " order by ab01.aab001, ac01.eac001");
/*     */     }
/* 262 */     else if (dto.getParm().equals("M")) {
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
/*     */ 
/*     */ 
/*     */       
/* 282 */       String sql = new String(" ");
/* 283 */       String sqllx = new String(" ");
/* 284 */       if ("".equals(dto.getAab301())) {
/* 285 */         sql = String.valueOf(sql) + " ";
/*     */       } else {
/* 287 */         sql = String.valueOf(sql) + " and ae10.aab301='" + dto.getAab301() + "'";
/*     */       } 
/* 289 */       if ("".equals(dto.getAaa121())) {
/* 290 */         sqllx = String.valueOf(sqllx) + " ";
/*     */       } else {
/* 292 */         sqllx = String.valueOf(sqllx) + " and SBp_Public.f_Isbeingintersection('" + dto.getAaa121() + "',ad11.aaa121,',') = 1 ";
/*     */       } 
/* 294 */       if ("M10012".equals(dto.getAaa121())) {
/* 295 */         query.setQuerySQL(" select  ad11.Ead001, ad11.aae036,ad11.Aac001,ad11.aae009 aac003,ad11.Aaz001,nvl((select AAA103 from v_aa10 where aaa100='AAE008' and aaa102=ad11.Aae008),ad11.aae008) Aae008,ad11.Aae009,ad11.Aae010,ad11.Ead031  from ad11 ad11 where ad11.aaa121='M10012' and  aae117 = '" + 
/*     */             
/* 297 */             dto.getAae117() + "'" + 
/* 298 */             sql + 
/* 299 */             sqllx + 
/* 300 */             " and to_char(ad11.aae036, 'yyyymmdd') >= to_char(to_date('" + dto.getBegin_date().replace("-", "").trim() + "','yyyy-mm-dd'),'yyyymmdd') " + 
/* 301 */             " and to_char(ad11.aae036, 'yyyymmdd') <= to_char(to_date('" + dto.getEnd_date().replace("-", "").trim() + "','yyyy-mm-dd'),'yyyymmdd') order by ead031");
/*     */       } else {
/* 303 */         query.setQuerySQL("select ad11.Ead001, ad11.aae036,ad11.Aac001,ac01.aac003,ad11.Aaz001,ad11.Aae008,ad11.Aae009,ad11.Aae010,sum(ad11.Ead031) Ead031,substr(emc005,2,4) bh from ad11 ad11, ac01 ac01,acd8 acd8,ac82 ac82,aa50 aa50,mc06 mc06,aa50 aa50_2,ae10 ae10 where ae10.aaz001=acd8.aaz001 and ad11.aaa121 like '" + 
/*     */             
/* 305 */             dto.getParm() + "%' and aae117 = " + dto.getAae117() + " " + 
/* 306 */             " and ad11.ead001=acd8.ead001 and acd8.eaz070=ac82.eaz070 and ac82.aaz308=aa50.aaz308 and " + 
/* 307 */             " ad11.aac001 = ac01.aac001 and aa50.aaz002=aa50_2.aaz002 and aa50_2.aaz308=mc06.aaz308 " + 
/* 308 */             " and to_char(ad11.aae036, 'yyyymmdd') >= to_number('" + dto.getBegin_date().replace("-", "").trim() + "') and to_char(ad11.aae036, 'yyyymmdd') <= to_number('" + dto.getEnd_date().replace("-", "").trim() + "') " + 
/* 309 */             sql + 
/* 310 */             sqllx + 
/* 311 */             " group by ad11.Aac001,ad11.Aaz001," + 
/* 312 */             " ad11.Aae008,ad11.Aae009,ad11.Aae010,ac01.aac003,ad11.Ead001,ad11.aae036,substr(emc005,2,4)   " + 
/* 313 */             " union all " + 
/* 314 */             " select  ad11.Ead001, ad11.aae036,mc09.Aac001,ac01.aac003,mc09.Aaz001,Nvl((select AAA103 from v_aa10 where aaa100='AAE008' and aaa102=ad11.Aae008),ad11.AAE008) Aae008,ad11.Aae009,ad11.Aae010,ad11.Ead031,Null bh " + 
/* 315 */             " from ad11 ad11, ac01 ac01,ae10 ae10 ,mc09 mc09 " + 
/* 316 */             " where ad11.aaa121 = 'M10011' and aae117 = '" + dto.getAae117() + "' and mc09.aac001 = ac01.aac001 and ad11.aaz001=ae10.aaz001 and mc09.ead001=ad11.ead001 " + 
/* 317 */             sql + 
/* 318 */             sqllx + 
/* 319 */             " and to_char(ad11.aae036, 'yyyymmdd') >= to_char(to_date('" + dto.getBegin_date().replace("-", "").trim() + "','yyyy-mm-dd'),'yyyymmdd') " + 
/* 320 */             " and to_char(ad11.aae036, 'yyyymmdd') <= to_char(to_date('" + dto.getEnd_date().replace("-", "").trim() + "','yyyy-mm-dd'),'yyyymmdd')  order by ead031");
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 325 */     else if (dto.getParm().equals("K")) {
/*     */ 
/*     */       
/* 328 */       String sql = new String(" ");
/* 329 */       String sqllx = new String(" ");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 335 */       if ("".equals(dto.getAab301())) {
/* 336 */         sql = String.valueOf(sql) + " ";
/*     */       } else {
/* 338 */         sql = String.valueOf(sql) + " And  trim(Ad11.aae011)  In (Select aaa102 From aa10 Where aaa100='USER' And aaa105 = '" + dto.getAab301() + "'  )";
/*     */       } 
/*     */       
/* 341 */       if ("".equals(dto.getAaa121())) {
/* 342 */         sqllx = String.valueOf(sqllx) + " ";
/*     */       } else {
/* 344 */         sqllx = String.valueOf(sqllx) + " and SBp_Public.f_Isbeingintersection('" + dto.getAaa121() + "',ad11.aaa121,',') = 1 ";
/*     */       } 
/*     */       
/* 347 */       if ("".equals(dto.getAac001s())) {
/* 348 */         sqllx = String.valueOf(sqllx) + " ";
/*     */       } else {
/* 350 */         sqllx = String.valueOf(sqllx) + " and ac01.aac001 ='" + dto.getAac001s() + "' ";
/*     */       } 
/* 352 */       query.setQuerySQL("select ad11.Ead001, ad11.aae036,ad11.Aac001,ac01.aac003,ad11.Aaz001,sbp_public.f_Get_Codeview('AAE008',ad11.Aae008) aae008,ad11.Aae009,ad11.Aae010,sum(ad11.Ead031) Ead031,'0' bh,ad11.aaa121 from ad11 ad11,ac01 ac01,ae10 ae10 where ad11.aaz001=ae10.aaz001 and ad11.aaa121 in ('K10001','K10053','K10057','K10081','K10082','K10083','K10003','K10073','K10074','A20024','A20043','A20224','K10016','A30010','K10059') and ad11.aac001 = ac01.aac001 and ad11.aae117 = '0'and to_char(ad11.aae036,'yyyymmdd') between '" + 
/*     */ 
/*     */           
/* 355 */           dto.getBegin_date().replace("-", "").trim() + "' and '" + dto.getEnd_date().replace("-", "").trim() + "' " + 
/* 356 */           sql + 
/* 357 */           sqllx + 
/* 358 */           "group by ad11.Aac001,ad11.Aaz001,ad11.Aae008,ad11.Aae009,ad11.Aae010,ac01.aac003,ad11.Ead001, ad11.aae036,ad11.aaa121 order by Ead031 ");
/*     */     }
/* 360 */     else if (dto.getParm().equals("T30015")) {
/* 361 */       query.setQuerySQL("select b.ead001,b.aae036,b.aac001,a.aac003,b.aaz001,sbp_public.f_get_codeview('AAE008', b.aae008) aae008,b.aae009,b.aae010,b.Ead031 ead031,0 bh from ac01 a, ad11 b, ae10 c where a.aac001 = b.aac001 and b.aaz001 = c.aaz001 and b.aaa121 = 'T30015'   and aae117 = " + 
/*     */           
/* 363 */           dto.getAae117() + "  and to_char(b.aae036,'yyyymmdd') between  " + dto.getBegin_date().replace("-", "").trim() + " and " + dto.getEnd_date().replace("-", "").trim() + " order by c.aab004, b.aae036");
/*     */     }
/* 365 */     else if (dto.getParm().equals("N")) {
/* 366 */       String sqllx = new String(" ");
/* 367 */       if ("".equals(dto.getAaa121())) {
/* 368 */         sqllx = String.valueOf(sqllx) + " ";
/*     */       } else {
/* 370 */         sqllx = String.valueOf(sqllx) + " and SBp_Public.f_Isbeingintersection('" + dto.getAaa121() + "',f.aaa121,',') = 1 ";
/*     */       } 
/*     */       
/* 373 */       if ("".equals(dto.getAab301())) {
/* 374 */         sqllx = String.valueOf(sqllx) + " ";
/*     */       } else {
/* 376 */         sqllx = String.valueOf(sqllx) + " And  trim(f.aae011)  In (Select aaa102 From aa10 Where aaa100='USER' And aaa105 = '" + dto.getAab301() + "'  )";
/*     */       } 
/*     */       
/* 379 */       if ("".equals(dto.getAac001s())) {
/* 380 */         sqllx = String.valueOf(sqllx) + " ";
/*     */       } else {
/* 382 */         sqllx = String.valueOf(sqllx) + " and c.aac001 ='" + dto.getAac001s() + "' ";
/*     */       } 
/*     */       
/* 385 */       query.setQuerySQL("select f.ead001,f.Aac001,c.aac003,f.Aaz001,sbp_public.f_get_codeview('AAE008',f.Aae008)aae008,f.Aae009,f.Aae010,sum(f.Ead031) ead031,f.aaa121,'0' bh  from  ac01 c, ae10 d,ad11 f where f.aae117 = '" + 
/* 386 */           dto.getAae117() + "' " + 
/* 387 */           " and c.aac001 = f.aac001 and d.aaz001 = f.aaz001  " + 
/* 388 */           " and f.aaa121 in ('N10001','N10081','N10082','N10083','N20007') " + 
/* 389 */           " and to_char(f.aae036,'yyyymmdd') between '" + dto.getBegin_date().replace("-", "").trim() + "' and '" + dto.getEnd_date().replace("-", "").trim() + "' " + 
/* 390 */           " and f.ead031<>0 " + 
/* 391 */           sqllx + 
/* 392 */           " group by f.ead001, c.aac003,f.aae036,f.Aac001,f.Aaz001,f.Aae008,f.Aae009,f.Aae010,f.aaa121,f.aae117 order by Ead031 ");
/*     */     } 
/*     */     
/* 395 */     Vector<?> vector = query.query();
/* 396 */     Iterator<?> iterator = vector.iterator();
/*     */ 
/*     */     
/* 399 */     Long ead050_1 = Long.valueOf(1L);
/* 400 */     Long ead050_2 = Long.valueOf(1L);
/* 401 */     Long ead050_3 = Long.valueOf(1L);
/* 402 */     Long ead050_4 = Long.valueOf(1L);
/* 403 */     Long ead050_5 = Long.valueOf(1L);
/* 404 */     Long ead050_6 = Long.valueOf(1L);
/* 405 */     Long ead050_7 = Long.valueOf(1L);
/* 406 */     Long ead050_8 = Long.valueOf(1L);
/* 407 */     if (iterator.hasNext()) {
/* 408 */       while (iterator.hasNext()) {
/*     */ 
/*     */         
/* 411 */         Long aac001 = Long.valueOf(0L);
/* 412 */         String aac003 = "";
/*     */         
/* 414 */         Long aaz001 = Long.valueOf(0L);
/* 415 */         String aae008 = "";
/* 416 */         String aae009 = "";
/* 417 */         String aae010 = "";
/* 418 */         double ead031 = 0.0D;
/* 419 */         String ead001all = "";
/* 420 */         String bh = "";
/* 421 */         HashMap tmp = (HashMap)iterator.next();
/* 422 */         if (tmp.get("aac001") != null)
/* 423 */           aac001 = Long.valueOf(tmp.get("aac001").toString()); 
/* 424 */         if (tmp.get("aac003") != null)
/* 425 */           aac003 = tmp.get("aac003").toString(); 
/* 426 */         if (tmp.get("aaz001") != null)
/* 427 */           aaz001 = Long.valueOf(tmp.get("aaz001").toString()); 
/* 428 */         if (tmp.get("aae008") != null)
/* 429 */           aae008 = tmp.get("aae008").toString(); 
/* 430 */         if (tmp.get("aae009") != null)
/* 431 */           aae009 = tmp.get("aae009").toString(); 
/* 432 */         if (tmp.get("aae010") != null)
/* 433 */           aae010 = tmp.get("aae010").toString(); 
/* 434 */         if (tmp.get("ead031") != null)
/* 435 */           ead031 = Double.valueOf(tmp.get("ead031").toString()).doubleValue(); 
/* 436 */         if (tmp.get("ead001") != null)
/* 437 */           ead001all = tmp.get("ead001").toString(); 
/* 438 */         if (tmp.get("bh") != null) {
/* 439 */           bh = tmp.get("bh").toString();
/*     */         }
/* 441 */         Ad52 ad52 = null;
/* 442 */         Long aaz308 = Long.valueOf(0L);
/* 443 */         if (!dto.getParm().equals("K") && !dto.getParm().equals("T30015") && !dto.getParm().equals("M") && !dto.getParm().equals("N")) {
/*     */           
/* 445 */           ad52 = new Ad52();
/*     */           
/*     */           try {
/* 448 */             aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "AD52");
/* 449 */           } catch (Exception exception) {}
/*     */ 
/*     */           
/* 452 */           ad52.setAaz308(aaz308);
/*     */           
/* 454 */           if (dto.getParm().equals("L")) {
/*     */             
/* 456 */             ad52.setAaa121("D10021");
/* 457 */             ad52.setEad050(ead050_1);
/*     */           
/*     */           }
/* 460 */           else if (dto.getParm().equals("M")) {
/*     */             
/* 462 */             ad52.setAaa121("D10023");
/* 463 */             ad52.setEad050(Long.valueOf(ead050_2.longValue()));
/*     */           }
/* 465 */           else if (dto.getParm().equals("T30015")) {
/*     */             
/* 467 */             ad52.setAaa121("D10043");
/* 468 */             ad52.setEad050(Long.valueOf(ead050_4.longValue()));
/*     */           } 
/*     */           
/* 471 */           ad52.setEad041(Double.valueOf(ead031));
/* 472 */           ad52.setEad014(dto.getEad014());
/* 473 */           ad52.setEad131(DateUtil.parseDate(dto.getEad131()));
/* 474 */           ad52.setEad040(dto.getEad040());
/* 475 */           ad52.setAae008(aae008);
/* 476 */           ad52.setAae009(aae009);
/* 477 */           ad52.setAae010(aae010);
/* 478 */           ad52.setEaz052(null);
/* 479 */           if (dto.getChecked().equals("on")) {
/*     */             
/* 481 */             ad52.setEad165("1");
/*     */           }
/*     */           else {
/*     */             
/* 485 */             ad52.setEad165("0");
/*     */           } 
/* 487 */           ad52.setAae013(dto.getAae013());
/* 488 */           ad52.setEaz052s(dto.getCheckeds());
/*     */           
/* 490 */           session.save(ad52);
/*     */         } 
/*     */         
/* 493 */         CZ614DTO cz614DTO = new CZ614DTO();
/* 494 */         List<Ad11DTO> list2 = new ArrayList<Ad11DTO>();
/*     */         
/* 496 */         String[] ead001s = ead001all.split(",");
/* 497 */         for (int i = 0; i < ead001s.length; i++) {
/* 498 */           if (!dto.getParm().equals("K") && !dto.getParm().equals("T30015") && !dto.getParm().equals("M") && !dto.getParm().equals("N")) {
/*     */             
/* 500 */             Ad53 ad53 = new Ad53();
/* 501 */             ad53.setEad135(Long.valueOf(HBUtil.getSequence("SQ_EAD135")));
/* 502 */             ad53.setAaz308(aaz308);
/* 503 */             ad53.setEad001(Long.valueOf(ead001s[i]));
/* 504 */             session.save(ad53);
/*     */           } 
/*     */           
/* 507 */           Ad11DTO dto2 = new Ad11DTO();
/* 508 */           dto2.setEad001(Long.valueOf(ead001s[i]));
/* 509 */           dto2.setEad031(Double.valueOf(ead031));
/*     */           
/* 511 */           list2.add(dto2);
/* 512 */           if (dto.getParm().equals("K") || dto.getParm().equals("T30015") || dto.getParm().equals("M") || dto.getParm().equals("N")) {
/*     */             
/* 514 */             Ad11 ad11 = (Ad11)session.get(Ad11.class, dto2.getEad001());
/* 515 */             ad11.setAae117("7");
/* 516 */             session.update(ad11);
/*     */           } 
/*     */         } 
/*     */         
/* 520 */         cz614DTO.setList(list2);
/* 521 */         cz614DTO.setMoney(Double.valueOf(ead031));
/* 522 */         cz614DTO.setRemark(dto.getAae013());
/* 523 */         cz614DTO.setEae024("0");
/* 524 */         cz614DTO.setEae124(null);
/* 525 */         cz614DTO.setEae125(null);
/*     */ 
/*     */         
/* 528 */         cz614DTO.setRecebanknodename(aae008);
/* 529 */         cz614DTO.setReceaccname(aae009);
/* 530 */         cz614DTO.setRecebankacc(aae010);
/* 531 */         cz614DTO.setResultcode("0");
/* 532 */         cz614DTO.setRecebanknodecode("4");
/*     */         
/* 534 */         StringBuffer remark = new StringBuffer(SysUtil.getCacheCurrentUser().getUser().getUserid());
/*     */ 
/*     */         
/* 537 */         remark.append(" ");
/*     */         
/* 539 */         if (dto.getParm() == null || dto.getParm().equals("")) {
/* 540 */           throw new AppException("鑾峰彇妯″潡鍙傛暟2鏈夎");
/*     */         }
/*     */         
/* 543 */         if (dto.getParm().equals("L")) {
/* 544 */           remark.append("宸ヤ激 " + aac003 + ead050_1);
/* 545 */           ead050_1 = Long.valueOf(ead050_1.longValue() + 1L);
/* 546 */           cz614DTO.setBalanceproject("2011-090001-000007");
/*     */         
/*     */         }
/* 549 */         else if (dto.getParm().equals("M")) {
/* 550 */           if ("M10012".equals(dto.getAaa121())) {
/* 551 */             remark.append("鐢熻偛瀹氱偣鏀粯 " + ead050_2);
/* 552 */             ead050_2 = Long.valueOf(ead050_2.longValue() + 1L);
/*     */ 
/*     */             
/* 555 */             cz614DTO.setBalanceproject("090002##415030101##1");
/*     */           } else {
/*     */             
/* 558 */             remark.append("鐢熻偛 " + aac003 + ead050_2);
/* 559 */             ead050_2 = Long.valueOf(ead050_2.longValue() + 1L);
/*     */ 
/*     */             
/* 562 */             cz614DTO.setBalanceproject("090002##415030101##1");
/*     */           }
/*     */         
/*     */         }
/* 566 */         else if (dto.getParm().equals("K")) {
/* 567 */           if ("K10001".equals(tmp.get("aaa121")) || "K10053".equals(tmp.get("aaa121")) || "K10057".equals(tmp.get("aaa121"))) {
/* 568 */             remark.append("鍖讳繚鎶ラ攢 " + aac003 + ead050_3);
/* 569 */             ead050_3 = Long.valueOf(ead050_3.longValue() + 1L);
/*     */             
/* 571 */             cz614DTO.setBalanceproject("090002##415030101##1");
/*     */           } 
/* 573 */           if ("K10003".equals(tmp.get("aaa121"))) {
/* 574 */             remark.append("鍖呭共璐?" + aac003 + ead050_3);
/* 575 */             ead050_3 = Long.valueOf(ead050_3.longValue() + 1L);
/*     */             
/* 577 */             cz614DTO.setBalanceproject("090002##415030101##1");
/*     */           } 
/* 579 */           if ("K10073".equals(tmp.get("aaa121"))) {
/* 580 */             remark.append(String.valueOf(aac003) + ead050_3);
/* 581 */             ead050_3 = Long.valueOf(ead050_3.longValue() + 1L);
/*     */             
/* 583 */             cz614DTO.setBalanceproject("090002##41528##1");
/*     */           } 
/* 585 */           if ("K10074".equals(tmp.get("aaa121"))) {
/* 586 */             remark.append(String.valueOf(aac003) + ead050_3);
/* 587 */             ead050_3 = Long.valueOf(ead050_3.longValue() + 1L);
/* 588 */             cz614DTO.setBalanceproject("2011-090001-000009-009");
/*     */           } 
/* 590 */           if ("A20068".equals(tmp.get("aaa121")) || "A20043".equals(tmp.get("aaa121"))) {
/* 591 */             remark.append(String.valueOf(aac003) + ead050_3);
/* 592 */             ead050_3 = Long.valueOf(ead050_3.longValue() + 1L);
/*     */             
/* 594 */             cz614DTO.setBalanceproject("090002##415030101##1");
/*     */           } 
/* 596 */           if ("A20024".equals(tmp.get("aaa121"))) {
/* 597 */             remark.append("鍖讳繚杞Щ " + aac003 + ead050_3);
/* 598 */             ead050_3 = Long.valueOf(ead050_3.longValue() + 1L);
/*     */             
/* 600 */             cz614DTO.setBalanceproject("090002##415030101##2");
/*     */           } 
/* 602 */           if ("A20224".equals(tmp.get("aaa121"))) {
/* 603 */             remark.append("鍖讳繚杞Щ " + aac003 + ead050_3);
/* 604 */             ead050_3 = Long.valueOf(ead050_3.longValue() + 1L);
/*     */             
/* 606 */             cz614DTO.setBalanceproject("090002##415030101##2");
/*     */           } 
/* 608 */           if ("K10016".equals(tmp.get("aaa121"))) {
/* 609 */             remark.append("琛€閫忓寘骞茶垂 " + aac003 + ead050_3);
/* 610 */             ead050_3 = Long.valueOf(ead050_3.longValue() + 1L);
/*     */             
/* 612 */             cz614DTO.setBalanceproject("090002##415030101##1");
/*     */           } 
/* 614 */           if ("A30010".equals(tmp.get("aaa121"))) {
/* 615 */             remark.append("绋庡姟閫€璐?" + aac003 + ead050_3);
/* 616 */             ead050_3 = Long.valueOf(ead050_3.longValue() + 1L);
/*     */             
/* 618 */             cz614DTO.setBalanceproject("090002##415030101##1");
/*     */           } 
/* 620 */           if ("K10059".equals(tmp.get("aaa121"))) {
/* 621 */             remark.append("浣撴璐?" + aac003 + ead050_3);
/* 622 */             ead050_3 = Long.valueOf(ead050_3.longValue() + 1L);
/*     */             
/* 624 */             cz614DTO.setBalanceproject("090002##415030101##3");
/*     */           }
/*     */         
/*     */         }
/* 628 */         else if (dto.getParm().equals("T30015")) {
/* 629 */           remark.append("鍐滀繚 " + aac003 + ead050_4);
/* 630 */           ead050_4 = Long.valueOf(ead050_4.longValue() + 1L);
/* 631 */           cz614DTO.setBalanceproject("2011-090001-000003");
/*     */         
/*     */         }
/* 634 */         else if (dto.getParm().equals("N")) {
/* 635 */           if ("N10081".equals(tmp.get("aaa121"))) {
/* 636 */             remark.append("姘戞斂鏁戝姪 " + aac003 + ead050_8);
/* 637 */             ead050_8 = Long.valueOf(ead050_8.longValue() + 1L);
/*     */             
/* 639 */             cz614DTO.setBalanceproject("090002##41508##1");
/* 640 */           } else if ("N10082".equals(tmp.get("aaa121"))) {
/* 641 */             remark.append("姘戞斂浼樻姎 " + aac003 + ead050_8);
/* 642 */             ead050_8 = Long.valueOf(ead050_8.longValue() + 1L);
/*     */             
/* 644 */             cz614DTO.setBalanceproject("090002##41527##1");
/* 645 */           } else if ("N10083".equals(tmp.get("aaa121"))) {
/* 646 */             remark.append("娈嬬柧鏁戝姪 " + aac003 + ead050_8);
/* 647 */             ead050_8 = Long.valueOf(ead050_8.longValue() + 1L);
/*     */             
/* 649 */             cz614DTO.setBalanceproject("090002##41526##1");
/*     */           } else {
/* 651 */             remark.append("灞呮皯鍖讳繚 " + aac003 + ead050_8);
/* 652 */             ead050_8 = Long.valueOf(ead050_8.longValue() + 1L);
/*     */             
/* 654 */             cz614DTO.setBalanceproject("090002##415030102##1");
/*     */           } 
/*     */         } 
/* 657 */         if ("K10081".equals(tmp.get("aaa121"))) {
/* 658 */           remark.append("鍩庝埂鏁戝姪 " + aac003 + ead050_5);
/* 659 */           ead050_5 = Long.valueOf(ead050_5.longValue() + 1L);
/*     */           
/* 661 */           cz614DTO.setBalanceproject("090002##41508##1");
/*     */         } 
/* 663 */         if ("K10082".equals(tmp.get("aaa121"))) {
/* 664 */           remark.append("浼樻姎鏁戝姪 " + aac003 + ead050_6);
/* 665 */           ead050_6 = Long.valueOf(ead050_6.longValue() + 1L);
/*     */           
/* 667 */           cz614DTO.setBalanceproject("090002##41527##1");
/*     */         } 
/* 669 */         if ("K10083".equals(tmp.get("aaa121"))) {
/* 670 */           remark.append("娈嬬柧浜烘晳鍔?" + aac003 + ead050_7);
/* 671 */           ead050_7 = Long.valueOf(ead050_7.longValue() + 1L);
/*     */           
/* 673 */           cz614DTO.setBalanceproject("090002##41526##1");
/*     */         } 
/* 675 */         cz614DTO.setRemark(remark.toString());
/* 676 */         cz614DTO.setPaymenttype("0202");
/* 677 */         cz614DTO.setIsend("0");
/* 678 */         FinanceTradeInterface financeTradeInterface = new FinanceTradeInterface();
/* 679 */         financeTradeInterface.FinanceCZ614Trade_nosend(cz614DTO);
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 692 */     BusinessLogBS.eventAudit(getSno(), (IEventAudit)new Object(this));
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
/*     */   
/*     */   public Long getSno() {
/* 708 */     return this.sno;
/*     */   }
/*     */   
/*     */   public void setSno(Long sno) {
/* 712 */     this.sno = sno;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\InjuryPaymentsBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
