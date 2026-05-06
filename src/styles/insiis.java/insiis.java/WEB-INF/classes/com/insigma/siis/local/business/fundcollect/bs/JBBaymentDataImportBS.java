/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa18;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.module.fundcollection.jbpaymentdataimport.JBAccountInfoDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JBBaymentDataImportBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Object save(JBAccountInfoDTO dto) throws AppException {
/*  26 */     JSONArray jac43 = JSONArray.fromObject(dto.getListData());
/*  27 */     HBSession sess = HBUtil.getHBSession();
/*  28 */     for (int i = 0; i < jac43.size(); i++) {
/*  29 */       JSONObject jo = jac43.getJSONObject(i);
/*  30 */       boolean checked = jo.getBoolean("check");
/*  31 */       if (jo.getString("aaz289s").equals("鍩庝埂灞呬繚缂磋垂01妗?鍐滄潙)")) {
/*  32 */         dto.setAaz289ss("1701");
/*  33 */         dto.setaaz289("1201");
/*  34 */       }  if (jo.getString("aaz289s").equals("鍩庝埂灞呬繚缂磋垂02妗?鍩庨晣)")) {
/*  35 */         dto.setAaz289ss("1702");
/*  36 */         dto.setaaz289("1202");
/*  37 */       }  if (jo.getString("aaz289s").equals("鍩庝埂灞呬繚缂磋垂03妗?骞冲潎)")) {
/*  38 */         dto.setAaz289ss("1703");
/*  39 */         dto.setaaz289("1203");
/*  40 */       }  if (jo.getString("aaz289s").equals("鍩庝埂灞呬繚缂磋垂04妗?鍥哄畾)")) {
/*  41 */         dto.setAaz289ss("1704");
/*  42 */         dto.setaaz289("1204");
/*     */       } 
/*  44 */       if (jo.getString("aac013").equals("鍐滄潙"))
/*  45 */         dto.setaac013("3"); 
/*  46 */       if (jo.getString("aac013").equals("鍩庨晣")) {
/*  47 */         dto.setaac013("2");
/*     */       }
/*  49 */       if (checked) { if (jo.getString("jfxz").equals("鎸夊勾缂磋垂")) {
/*  50 */           Ac43 ac43 = new Ac43();
/*  51 */           Ac43 ac431 = new Ac43();
/*  52 */           Long aaz223 = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/*  53 */           ac43.setAaz223(aaz223);
/*  54 */           ac43.setEaz058(Long.valueOf(0L));
/*  55 */           ac43.setEaz035(Long.valueOf(0L));
/*  56 */           ac43.setAaa027("330400");
/*  57 */           ac43.setAae002(Long.valueOf(DateUtil.getYM(HBUtil.getSysdate()).intValue()));
/*  58 */           ac43.setAae003(Long.valueOf(String.valueOf(jo.getString("aae003")) + "12"));
/*  59 */           ac43.setAaa115("1");
/*  60 */           ac43.setAab033("1");
/*  61 */           ac43.setAac001(Long.valueOf(jo.getString("aac001")));
/*  62 */           ac43.setAaz001(Long.valueOf(jo.getString("aab001")));
/*  63 */           ac43.setAae140("12");
/*  64 */           ac43.setEac002("0");
/*  65 */           ac43.setEac003(Long.valueOf(12L));
/*  66 */           ac43.setAic020(Double.valueOf(0.0D));
/*  67 */           ac43.setAae020(Double.valueOf(0.0D));
/*  68 */           ac43.setAae021(Double.valueOf(0.0D));
/*  69 */           ac43.setAae022(Double.valueOf(jo.getString("aae058")));
/*  70 */           ac43.setAae023(Double.valueOf(jo.getString("aae058")));
/*  71 */           ac43.setAae024(Double.valueOf(0.0D));
/*  72 */           ac43.setAae025(Double.valueOf(0.0D));
/*  73 */           ac43.setAae026(Double.valueOf(0.0D));
/*  74 */           ac43.setAae027(Double.valueOf(0.0D));
/*  75 */           ac43.setAae028(Double.valueOf(0.0D));
/*  76 */           ac43.setAae029(Double.valueOf(0.0D));
/*  77 */           ac43.setAae058(Double.valueOf(jo.getString("aae058")));
/*  78 */           ac43.setEac066("70");
/*  79 */           ac43.setAaz157(Long.valueOf(jo.getString("aaz157")));
/*  80 */           ac43.setAaz159(Long.valueOf(jo.getString("aaz159")));
/*  81 */           ac43.setAaz289(Long.valueOf(jo.getString("aaz289")));
/*  82 */           ac43.setAae017("0");
/*  83 */           ac43.setEzd001("00");
/*  84 */           ac43.setAaz308(Long.valueOf(0L));
/*  85 */           ac43.setAae078("1");
/*  86 */           ac43.setAaa121("T20099");
/*  87 */           ac43.setAae079(DateUtil.stringToDate(jo.getString("aae079"), "yyyyMMdd"));
/*     */ 
/*     */ 
/*     */           
/*  91 */           Long aaz2231 = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/*  92 */           List<Ac20> ac20list = sess.createQuery("from Ac20 where aac001=" + jo.getString("aac001") + " and aae140='17'").list();
/*  93 */           ac431.setAaz223(aaz2231);
/*  94 */           ac431.setEaz058(Long.valueOf(0L));
/*  95 */           ac431.setEaz035(Long.valueOf(0L));
/*  96 */           ac431.setAaa027("330400");
/*  97 */           ac431.setAae002(Long.valueOf(DateUtil.getYM(HBUtil.getSysdate()).intValue()));
/*  98 */           ac431.setAae003(Long.valueOf(String.valueOf(jo.getString("aae003")) + "12"));
/*  99 */           ac431.setAaa115("1");
/* 100 */           ac431.setAab033("7");
/* 101 */           ac431.setAac001(Long.valueOf(jo.getString("aac001")));
/* 102 */           ac431.setAaz001(Long.valueOf(jo.getString("aab001")));
/* 103 */           ac431.setAae140("17");
/* 104 */           ac431.setEac002("0");
/* 105 */           ac431.setEac003(Long.valueOf(12L));
/* 106 */           ac431.setAic020(Double.valueOf(0.0D));
/* 107 */           ac431.setAae020(Double.valueOf(jo.getString("jfbt")));
/* 108 */           ac431.setAae021(Double.valueOf(0.0D));
/* 109 */           ac431.setAae022(Double.valueOf(0.0D));
/* 110 */           ac431.setAae023(Double.valueOf(jo.getString("jfbt")));
/* 111 */           ac431.setAae024(Double.valueOf(0.0D));
/* 112 */           ac431.setAae025(Double.valueOf(0.0D));
/* 113 */           ac431.setAae026(Double.valueOf(0.0D));
/* 114 */           ac431.setAae027(Double.valueOf(0.0D));
/* 115 */           ac431.setAae028(Double.valueOf(0.0D));
/* 116 */           ac431.setAae029(Double.valueOf(0.0D));
/* 117 */           ac431.setAae058(Double.valueOf(jo.getString("jfbt")));
/* 118 */           ac431.setEac066("70");
/* 119 */           ac431.setAaz157(((Ac20)ac20list.get(0)).getAaz157());
/* 120 */           ac431.setAaz159(((Ac20)ac20list.get(0)).getAaz159());
/* 121 */           ac431.setAaz289(Long.valueOf(jo.getString("aaz289ss")));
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
/* 134 */           if (Long.valueOf(jo.getString("aae003")).longValue() > 2009L) {
/* 135 */             Query query_aa18 = sess.createQuery("from Aa18  where eaa021 = :aae003   and aaz289 =:aaz289 and aac013 =:aac013  ");
/* 136 */             query_aa18.setLong("aae003", Long.valueOf(jo.getString("aae003")).longValue());
/* 137 */             query_aa18.setLong("aaz289", Long.valueOf(jo.getString("aaz289")).longValue());
/* 138 */             query_aa18.setLong("aac013", Long.valueOf(jo.getString("aac013")).longValue());
/* 139 */             List<Aa18> aa18lst = query_aa18.list();
/* 140 */             ac431.setAae021(((Aa18)aa18lst.get(0)).getEaa022());
/* 141 */             ac431.setAae020(((Aa18)aa18lst.get(0)).getEaa024());
/*     */           } 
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
/* 159 */           ac431.setAaa121("T20099");
/* 160 */           ac431.setAae017("0");
/* 161 */           ac431.setEzd001("00");
/* 162 */           ac431.setAaz308(Long.valueOf(0L));
/* 163 */           ac431.setAae078("1");
/* 164 */           ac431.setAae079(DateUtil.stringToDate(jo.getString("aae079"), "yyyyMMdd"));
/* 165 */           sess.save(ac431);
/* 166 */           sess.save(ac43);
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 172 */         if (jo.getString("jfxz").equals("涓€娆℃€х即璐?)) {
/* 173 */           Ac43 ac43 = new Ac43();
/* 174 */           Ac43 ac431 = new Ac43();
/* 175 */           Long aaz223 = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/* 176 */           ac43.setAaz223(aaz223);
/* 177 */           ac43.setEaz058(Long.valueOf(0L));
/* 178 */           ac43.setEaz035(Long.valueOf(0L));
/* 179 */           ac43.setAaa027("330400");
/* 180 */           ac43.setAae002(Long.valueOf(DateUtil.getYM(HBUtil.getSysdate()).intValue()));
/* 181 */           ac43.setAae003(Long.valueOf(String.valueOf(jo.getString("aae003").substring(5, 9)) + "12"));
/* 182 */           ac43.setAaa115("4");
/* 183 */           ac43.setAab033("1");
/* 184 */           ac43.setAac001(Long.valueOf(jo.getString("aac001")));
/* 185 */           ac43.setAaz001(Long.valueOf(jo.getString("aab001")));
/* 186 */           ac43.setAae140("12");
/* 187 */           ac43.setEac002("0");
/* 188 */           String ss = jo.getString("aae003");
/* 189 */           String st = ss.substring(0, 4);
/* 190 */           String et = ss.substring(5, 9);
/* 191 */           Long n = Long.valueOf(Long.valueOf(et).longValue() - Long.valueOf(st).longValue());
/* 192 */           ac43.setEac003(Long.valueOf((n.longValue() + 1L) * 12L));
/* 193 */           ac43.setAic020(Double.valueOf(0.0D));
/* 194 */           ac43.setAae020(Double.valueOf(0.0D));
/* 195 */           ac43.setAae021(Double.valueOf(0.0D));
/* 196 */           ac43.setAae022(Double.valueOf(jo.getString("aae058")));
/* 197 */           ac43.setAae023(Double.valueOf(jo.getString("aae058")));
/* 198 */           ac43.setAae024(Double.valueOf(0.0D));
/* 199 */           ac43.setAae025(Double.valueOf(0.0D));
/* 200 */           ac43.setAae026(Double.valueOf(0.0D));
/* 201 */           ac43.setAae027(Double.valueOf(0.0D));
/* 202 */           ac43.setAae028(Double.valueOf(0.0D));
/* 203 */           ac43.setAae029(Double.valueOf(0.0D));
/* 204 */           ac43.setAae058(Double.valueOf(jo.getString("aae058")));
/* 205 */           ac43.setEac066("70");
/* 206 */           ac43.setAaz157(Long.valueOf(jo.getString("aaz157")));
/* 207 */           ac43.setAaz159(Long.valueOf(jo.getString("aaz159")));
/* 208 */           ac43.setAaz289(Long.valueOf(jo.getString("aaz289")));
/* 209 */           ac43.setAae017("0");
/* 210 */           ac43.setEzd001("00");
/* 211 */           ac43.setAaz308(Long.valueOf(0L));
/* 212 */           ac43.setAae078("1");
/* 213 */           ac43.setAaa121("T20099");
/* 214 */           ac43.setAae079(DateUtil.stringToDate(jo.getString("aae079"), "yyyyMMdd"));
/*     */ 
/*     */ 
/*     */           
/* 218 */           Long aaz2231 = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/* 219 */           List<Ac20> ac20list = sess.createQuery("from Ac20 where aac001=" + jo.getString("aac001") + " and aae140='17'").list();
/* 220 */           ac431.setAaz223(aaz2231);
/* 221 */           ac431.setEaz058(Long.valueOf(0L));
/* 222 */           ac431.setEaz035(Long.valueOf(0L));
/* 223 */           ac431.setAaa027("330400");
/* 224 */           ac431.setAae002(Long.valueOf(DateUtil.getYM(HBUtil.getSysdate()).intValue()));
/* 225 */           ac431.setAae003(Long.valueOf(String.valueOf(jo.getString("aae003").substring(5, 9)) + "12"));
/* 226 */           ac431.setAaa115("4");
/* 227 */           ac431.setAab033("7");
/* 228 */           ac431.setAac001(Long.valueOf(jo.getString("aac001")));
/* 229 */           ac431.setAaz001(Long.valueOf(jo.getString("aab001")));
/* 230 */           ac431.setAae140("17");
/* 231 */           ac431.setEac002("0");
/*     */           
/* 233 */           ac431.setEac003(Long.valueOf((n.longValue() + 1L) * 12L));
/* 234 */           ac431.setAic020(Double.valueOf(0.0D));
/* 235 */           ac431.setAae020(Double.valueOf(jo.getString("jfbt")));
/* 236 */           ac431.setAae021(Double.valueOf(0.0D));
/* 237 */           ac431.setAae022(Double.valueOf(0.0D));
/* 238 */           ac431.setAae023(Double.valueOf(jo.getString("jfbt")));
/* 239 */           ac431.setAae024(Double.valueOf(0.0D));
/* 240 */           ac431.setAae025(Double.valueOf(0.0D));
/* 241 */           ac431.setAae026(Double.valueOf(0.0D));
/* 242 */           ac431.setAae027(Double.valueOf(0.0D));
/* 243 */           ac431.setAae028(Double.valueOf(0.0D));
/* 244 */           ac431.setAae029(Double.valueOf(0.0D));
/* 245 */           ac431.setAae058(Double.valueOf(jo.getString("jfbt")));
/* 246 */           ac431.setEac066("70");
/* 247 */           ac431.setAaz157(((Ac20)ac20list.get(0)).getAaz157());
/* 248 */           ac431.setAaz159(((Ac20)ac20list.get(0)).getAaz159());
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
/* 261 */           ac431.setAaz289(Long.valueOf(jo.getString("aaz289ss")));
/* 262 */           if (Long.valueOf(jo.getString("aae003").substring(5, 9)).longValue() == 2011L && Double.valueOf(jo.getString("aae058")).doubleValue() != 500.0D) {
/* 263 */             ac431.setAae021(Double.valueOf(190.0D));
/*     */           }
/* 265 */           ac431.setAae017("0");
/* 266 */           ac431.setEzd001("00");
/* 267 */           ac431.setAaz308(Long.valueOf(0L));
/* 268 */           ac431.setAae078("1");
/* 269 */           ac431.setAaa121("T20099");
/* 270 */           ac431.setAae079(DateUtil.stringToDate(jo.getString("aae079"), "yyyyMMdd"));
/* 271 */           sess.save(ac431);
/* 272 */           sess.save(ac43);
/*     */         }  }
/*     */     
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 281 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\JBBaymentDataImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
