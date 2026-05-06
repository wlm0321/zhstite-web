/*     */ package WEB.com.insigma.siis.local.common.smk;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.SmkIntfaces;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.common.smk.SB_QZSC_CBBX;
/*     */ import com.insigma.siis.local.common.smk.SB_QZSC_SBDW;
/*     */ import com.insigma.siis.local.common.smk.SB_QZSC_XZXX;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.Iterator;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SMK
/*     */   implements SmkIntfaces
/*     */ {
/*     */   public void sendSmk(Long aaz002) throws AppException {
/*  28 */     HBSession session = HBUtil.getHBSession();
/*  29 */     session.flush();
/*  30 */     Ae02 ae02 = (Ae02)session.get(Ae02.class, aaz002);
/*  31 */     if (ae02 == null) {
/*     */       return;
/*     */     }
/*  34 */     unitInfo(session, ae02, aaz002);
/*  35 */     insureInfo(session, ae02, aaz002);
/*  36 */     insureInfo_xzxx(session, ae02, aaz002);
/*  37 */     session.flush();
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
/*     */   private final void unitInfo(HBSession session, Ae02 ae02, Long aaz002) throws AppException {
/*  49 */     SQLQuery query = session.createSQLQuery("select a.aab001,b.aab004,b.aab003,a.aab002,a.eab030, b.aae005,b.aae006,b.aae007,a.aab019,a.aab020,a.aab021,a.aab022,a.aab023,b.aae045, decode(b.aae046,null,null,'韬唤璇?),b.aae046,b.eac153,a.aab006,a.aab007,to_date(a.aab008,'yyyy/mm/dd'), a.aab009,b.aae048,to_date(b.aae049,'yyyy/mm/dd'),b.aae051,a.aab030,a.aaa149,a.eab026 from ab01 a,ae10 b  where a.aaz001 = b.aaz001 and a.aaz308 in  (select aaz308 from aa50 where aaz002 =:aaz002) union select a.aab001,b.aab004, b.aab003,a.aab002,a.eab030,b.aae005,b.aae006,b.aae007,a.aab019,a.aab020,a.aab021, a.aab022,a.aab023,b.aae045,decode(b.aae046,null,null,'韬唤璇?),b.aae046,b.eac153, a.aab006,a.aab007,to_date(a.aab008,'yyyy/mm/dd'),a.aab009,b.aae048,to_date(b.aae049,'yyyy/mm/dd'),b.aae051,a.aab030,a.aaa149, a.eab026 from ab01 a,ae10 b where a.aaz001 = b.aaz001 and b.aaz308 in  (select aaz308 from aa50 where aaz002 =:aaz002)");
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
/*  60 */     query.setLong("aaz002", aaz002.longValue());
/*  61 */     Iterator<Object[]> ite = query.list().iterator();
/*  62 */     while (ite.hasNext()) {
/*  63 */       Object[] obj = ite.next();
/*  64 */       SB_QZSC_SBDW dw = new SB_QZSC_SBDW();
/*  65 */       dw.setXh(Long.valueOf(HBUtil.getSequence("SQ_XH")));
/*  66 */       dw.setDwbh(obj[0].toString());
/*  67 */       dw.setDwmc(obj[1].toString());
/*  68 */       if (obj[2] != null)
/*  69 */         dw.setZzjgbh(obj[2].toString()); 
/*  70 */       if (obj[3] != null)
/*  71 */         dw.setSbdjzh(obj[3].toString()); 
/*  72 */       if (obj[4] != null)
/*  73 */         dw.setLssq(obj[4].toString()); 
/*  74 */       if (obj[5] != null)
/*  75 */         dw.setDwdh(obj[5].toString()); 
/*  76 */       if (obj[6] != null)
/*  77 */         dw.setLxdz(obj[6].toString()); 
/*  78 */       if (obj[7] != null)
/*  79 */         dw.setYzbm(obj[7].toString()); 
/*  80 */       if (obj[8] != null)
/*  81 */         dw.setDwlx(obj[8].toString()); 
/*  82 */       if (obj[9] != null)
/*  83 */         dw.setJjlx(obj[9].toString()); 
/*  84 */       if (obj[10] != null)
/*  85 */         dw.setLsgx(obj[10].toString()); 
/*  86 */       if (obj[11] != null)
/*  87 */         dw.setHydm(obj[11].toString()); 
/*  88 */       if (obj[12] != null)
/*  89 */         dw.setZgbm(obj[12].toString()); 
/*  90 */       if (obj[13] != null)
/*  91 */         dw.setFrxm(obj[13].toString()); 
/*  92 */       if (obj[14] != null)
/*  93 */         dw.setFrzjmc(obj[14].toString()); 
/*  94 */       if (obj[15] != null)
/*  95 */         dw.setFrzjhm(obj[15].toString()); 
/*  96 */       if (obj[16] != null)
/*  97 */         dw.setFrlxdh(obj[16].toString()); 
/*  98 */       if (obj[17] != null)
/*  99 */         dw.setGszzzl(obj[17].toString()); 
/* 100 */       if (obj[18] != null)
/* 101 */         dw.setGszzhm(obj[18].toString()); 
/* 102 */       if (obj[19] != null) {
/* 103 */         dw.setGsfzrq(DateUtil.stringToDate(obj[19].toString(), "yyyy-MM-dd"));
/*     */       }
/* 105 */       if (obj[20] != null)
/* 106 */         dw.setGsyxqx(obj[20].toString()); 
/* 107 */       if (obj[21] != null)
/* 108 */         dw.setPzcldw(obj[21].toString()); 
/* 109 */       if (obj[22] != null) {
/* 110 */         dw.setDwpzrq(DateUtil.stringToDate(obj[22].toString(), "yyyy-MM-dd"));
/*     */       }
/* 112 */       if (obj[23] != null)
/* 113 */         dw.setDwpzwh(obj[23].toString()); 
/* 114 */       if (obj[24] != null)
/* 115 */         dw.setDwsh(obj[24].toString()); 
/* 116 */       if (obj[25] != null)
/* 117 */         dw.setGsfxdj(obj[25].toString()); 
/* 118 */       if (obj[26] != null)
/* 119 */         dw.setDwzt(obj[26].toString()); 
/* 120 */       if ("A10005".equals(ae02.getAaa121()) || "A10019".equals(ae02.getAaa121()) || "A40001".equals(ae02.getAaa121())) {
/* 121 */         dw.setCzlx("1");
/*     */       } else {
/* 123 */         dw.setCzlx("0");
/* 124 */       }  dw.setCzsj(ae02.getAae217());
/* 125 */       dw.setClbz("0");
/* 126 */       dw.setAaz002(aaz002);
/* 127 */       session.save(dw);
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
/*     */   private final void insureInfo(HBSession session, Ae02 ae02, Long aaz002) throws AppException {
/* 140 */     SQLQuery query = session.createSQLQuery("select distinct b.eac001,c.aab001,a.aae140,to_date(substr(a.aac033,0,6),'yyyy/mm'),to_date(substr(a.aae030,0,6),'yyyy/mm'),a.cbzt,a.aic020 from  (select a.aac001,a.aaz001,a.aae140,b.aac033,GREATEST(substr(a.aae030,1,6),substr(b.aae030,1,6)) aae030, decode(b.aac008,'4','缁堟',decode(b.eac070,'0',decode(a.aac031,'1','鍙備繚','涓柇'),'1',decode(a.aac031,'1','鍙備繚','涓柇'),'閫€浼?)) cbzt, a.aic020 from ac20 a,ac02 b where a.aaz159 = b.aaz159 and b.aae140 not in ('17','18') and a.aaz308 in (select aaz308 from aa50 where aaz002 =:aaz002) and a.eaz132<>'2' union all select a.aac001,a.aaz001,a.aae140,b.aac033,GREATEST(substr(a.aae030,1,6), substr(b.aae030,1,6)) aae030,decode(b.aac008,'4','缁堟',decode(b.eac070,'0', decode(a.aac031,'1','鍙備繚','涓柇'),'1',decode(a.aac031,'1','鍙備繚','涓柇'),'閫€浼?)) cbzt, a.aic020  from ac20 a,ac02 b where a.aaz159 = b.aaz159 and b.aae140 not in ('17','18') and b.aaz308 in (select aaz308 from aa50 where aaz002 =:aaz002) and b.eaz132 <>'2'  union all select a.aac001,a.aaz001,a.aae140,b.aac033,GREATEST(substr(a.aae030,1,6), substr(b.aae030,1,6)) aae030,decode(b.aac008,'4','缁堟',decode(b.eac070,'0', decode(a.aac031,'1','鍙備繚','涓柇'),'1',decode(a.aac031,'1','鍙備繚','涓柇'),'閫€浼?)) cbzt, a.aic020 from ac25 a,ac02 b where a.aaz159 = b.aaz159 and b.aae140 not in ('17','18') and a.aaz308 in (select aaz308 from aa50 where aaz002 =:aaz002) and a.eaz132<>'2' union all select a.aac001,a.aaz001,a.aae140,b.aac033,GREATEST(substr(a.aae030,1,6), substr(b.aae030,1,6)) aae030,decode(b.aac008,'4','缁堟',decode(b.eac070,'0', decode(a.aac031,'1','鍙備繚','涓柇'),'1',decode(a.aac031,'1','鍙備繚','涓柇'),'閫€浼?)) cbzt, a.aic020 from ac25 a,ac02 b where a.aaz159 = b.aaz159 and b.aae140 not in ('17','18') and b.aaz308 in (select aaz308 from aa50 where aaz002 =:aaz002) and b.eaz132<>'2') a,ac01 b,ab01 c where a.aac001 = b.aac001 and a.aaz001 = c.aaz001");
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
/* 157 */     query.setLong("aaz002", aaz002.longValue());
/* 158 */     Iterator<Object[]> ite = query.list().iterator();
/* 159 */     while (ite.hasNext()) {
/* 160 */       Object[] obj = ite.next();
/* 161 */       SB_QZSC_CBBX bx = new SB_QZSC_CBBX();
/* 162 */       bx.setXh(Long.valueOf(HBUtil.getSequence("SQ_XH")));
/* 163 */       bx.setSbbh(obj[0].toString());
/* 164 */       bx.setDwbm(obj[1].toString());
/* 165 */       bx.setXzlb(obj[2].toString());
/* 166 */       if (obj[3] != null)
/* 167 */         bx.setSccbsj(DateUtil.stringToDate(obj[3].toString(), "yyyy-MM-dd")); 
/* 168 */       if (obj[4] != null) {
/* 169 */         bx.setBdsj(DateUtil.stringToDate(obj[4].toString(), "yyyy-MM-dd"));
/*     */       }
/* 171 */       bx.setCbzt(obj[5].toString());
/* 172 */       bx.setJfjs(Double.valueOf(obj[6].toString()));
/* 173 */       bx.setCzlx("0");
/* 174 */       bx.setCzsj(ae02.getAae217());
/* 175 */       bx.setClbz("0");
/* 176 */       bx.setAaz002(aaz002);
/* 177 */       session.save(bx);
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
/*     */   private final void insureInfo_xzxx(HBSession session, Ae02 ae02, Long aaz002) throws AppException {
/* 211 */     SQLQuery queryxzxx = session.createSQLQuery("select b.aae135 aac002,DECODE(AAA029,'1','01','2','04','3','02','6','16','1') aac058,b.aae135 AAZ500,b.aac003,b.aac004,b.aac006,b.aac010 aac007,b.aac005,NULL AAC161,b.aac010,b.aae006,b.aae007,b.aae005,b.eac101 AAC067,NVL(a.aaa027,'330400') AAB301,c.aab001,d.aab004,decode(a.aac008, 1, decode(a.aac031, '1', '1', '2', '1', '4'), a.aac008) AAC008,a.aae140, case when a.aac008 = '1' and a.eac070 = '0' and a.aac031 = '1' then '10' when a.aac008 = '1' and a.eac070 = '0' and a.aac031 = '2' then '80' when a.aac008 = '1' and a.eac070 in ('1', '2') then '20' when a.aac008 = '1' and a.eac070 = '0' and a.aac031 = '3' then '90' when a.aac008 = '4' and a.eac070 = '0' then '90' when a.aac008 = '1' and a.eac070 in ('1', '2') and a.aac031 = '3' then '95' when a.aac008 = '4' and a.eac070 in ('1', '2') then '95' else '00' end AAC013, decode(a.eac070, '0', '0', '1') aae111, '1' czlx, sysdate, '0' from ( select a.aac001,a.aaz001,a.aae140,b.aac033,b.aaa027,b.aac008,a.aac031,a.aic020,b.eac070 from ac20 a, ac02 b where a.aaz159 = b.aaz159 and b.aae140 not in ('17', '18') and a.aaz308 in (select aaz308 from aa50 where aaz002 = " + 
/*     */ 
/*     */         
/* 214 */         aaz002 + ") and a.eaz132 <> '2'" + 
/* 215 */         " union all select a.aac001,a.aaz001,a.aae140,b.aac033,b.aaa027,b.aac008,a.aac031,a.aic020,b.eac070 from ac20 a, ac02 b where a.aaz159 = b.aaz159 and b.aae140 not in ('17', '18') and b.aaz308 in (select aaz308 from aa50 where aaz002 = " + aaz002 + ") and b.eaz132 <> '2'" + 
/* 216 */         " union all select a.aac001,a.aaz001,a.aae140,b.aac033,b.aaa027,b.aac008,a.aac031,a.aic020,b.eac070 from ac25 a, ac02 b where a.aaz159 = b.aaz159 and b.aae140 not in ('17', '18') and a.aaz308 in (select aaz308 from aa50 where aaz002 = " + aaz002 + ") and a.eaz132 <> '2'" + 
/* 217 */         " union all select a.aac001,a.aaz001,a.aae140,b.aac033,b.aaa027,b.aac008,a.aac031,a.aic020,b.eac070 from ac25 a, ac02 b where a.aaz159 = b.aaz159 and b.aae140 not in ('17', '18') and b.aaz308 in (select aaz308 from aa50 where aaz002 = " + aaz002 + ") and b.eaz132 <> '2') a," + 
/* 218 */         " ac01 b,ab01 c,ae10 d where a.aac001 = b.aac001 and a.aaz001 = c.aaz001 and c.aaz001 = d.aaz001 ");
/*     */     
/* 220 */     Iterator<Object[]> itexzxx = queryxzxx.list().iterator();
/* 221 */     while (itexzxx.hasNext()) {
/* 222 */       Object[] obj = itexzxx.next();
/* 223 */       SB_QZSC_XZXX xzxx = new SB_QZSC_XZXX();
/* 224 */       xzxx.setXh(HBUtil.getSequence("SQ_XHNEW"));
/* 225 */       xzxx.setAac002((obj[0] == null) ? "" : obj[0].toString());
/* 226 */       xzxx.setAac058((obj[1] == null) ? "" : obj[1].toString());
/* 227 */       xzxx.setAaz500((obj[2] == null) ? "" : obj[2].toString());
/* 228 */       xzxx.setAac003((obj[3] == null) ? "" : obj[3].toString());
/* 229 */       xzxx.setAac004((obj[4] == null) ? "" : obj[4].toString());
/* 230 */       if (obj[5] != null && obj[5].equals(obj)) {
/*     */         try {
/* 232 */           xzxx.setAac006(DateFactory.tranDate(Long.valueOf(Long.parseLong(obj[5].toString()))));
/* 233 */         } catch (NumberFormatException e) {
/*     */           
/* 235 */           e.printStackTrace();
/* 236 */         } catch (Exception e) {
/*     */           
/* 238 */           e.printStackTrace();
/*     */         } 
/*     */       }
/* 241 */       xzxx.setAac007((obj[6] == null) ? "" : obj[6].toString());
/* 242 */       xzxx.setAac005((obj[7] == null) ? "" : obj[7].toString());
/*     */       
/* 244 */       xzxx.setAac010((obj[9] == null) ? "" : obj[9].toString());
/* 245 */       xzxx.setAae006((obj[10] == null) ? "" : obj[10].toString());
/* 246 */       xzxx.setAae007((obj[11] == null) ? "" : obj[11].toString());
/* 247 */       xzxx.setAae005((obj[12] == null) ? "" : obj[12].toString());
/* 248 */       xzxx.setAac067((obj[13] == null) ? "" : obj[13].toString());
/*     */ 
/*     */ 
/*     */       
/* 252 */       xzxx.setAab301((obj[14] == null) ? "" : obj[14].toString());
/* 253 */       xzxx.setAab001((obj[15] == null) ? "" : obj[15].toString());
/* 254 */       xzxx.setAab004((obj[16] == null) ? "" : obj[16].toString());
/* 255 */       xzxx.setAac008((obj[17] == null) ? "" : obj[17].toString());
/* 256 */       xzxx.setAae140((obj[18] == null) ? "" : obj[18].toString());
/* 257 */       xzxx.setAac013((obj[19] == null) ? "" : obj[19].toString());
/*     */       
/* 259 */       xzxx.setAae111((obj[20] == null) ? "" : obj[20].toString());
/*     */       
/* 261 */       xzxx.setCzlx((obj[21] == null) ? "" : obj[21].toString());
/* 262 */       xzxx.setCzsj(ae02.getAae217());
/* 263 */       xzxx.setClbz((obj[23] == null) ? "" : obj[23].toString());
/*     */       
/* 265 */       session.save(xzxx);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\common\smk\SMK.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
