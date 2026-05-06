/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.ReAuditBS;
/*     */ import com.insigma.siis.local.module.maternitymgmt.benefitconfirmreverify.BenefitConfirmReverifyDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.text.ParseException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitConfirmReverifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<BenefitConfirmReverifyDTO> queryExpMaster(BenefitConfirmReverifyDTO benDTO) throws AppException {
/*  26 */     String sql = new String();
/*  27 */     HBSession sess = HBUtil.getHBSession();
/*  28 */     if (!benDTO.getEac001().equals("")) {
/*  29 */       sql = String.valueOf(sql) + " and c.eac001='" + benDTO.getEac001().toString() + "'";
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  34 */     if (!benDTO.getAac003().equals("")) {
/*  35 */       sql = String.valueOf(sql) + " and c.aac003='" + benDTO.getAac003().toString() + "'";
/*     */     }
/*  37 */     if (!benDTO.getAae135().equals("")) {
/*  38 */       sql = String.valueOf(sql) + " and c.aae135='" + benDTO.getAae135().toString() + "'";
/*     */     }
/*     */     
/*  41 */     if (!benDTO.getAke010_str().equals("")) {
/*  42 */       sql = String.valueOf(sql) + " and to_date(to_char(s.aae036,'yyyy-MM-dd'),'yyyy-MM-dd')>=to_date(" + DateUtil.dateToString(DateUtil.stringToDate(benDTO.getAke010_str(), "yyyy-MM-dd"), "yyyyMMdd") + ",'yyyy-MM-dd')";
/*     */     }
/*  44 */     if (!benDTO.getAke010_end().equals("")) {
/*  45 */       sql = String.valueOf(sql) + " and to_date(to_char(s.aae036,'yyyy-MM-dd'),'yyyy-MM-dd')<=to_date(" + DateUtil.dateToString(DateUtil.stringToDate(benDTO.getAke010_end(), "yyyy-MM-dd"), "yyyyMMdd") + ",'yyyy-MM-dd')";
/*     */     }
/*  47 */     if (benDTO.getAac001() != null) {
/*  48 */       sql = String.valueOf(sql) + " and a.aac001=" + benDTO.getAac001().toString();
/*     */     }
/*  50 */     if (benDTO.getAae016().equals("0")) {
/*  51 */       sql = String.valueOf(sql) + " and o.auflag='1' and (o.reauflag is null or o.reauflag='" + benDTO.getAae016() + "') ";
/*     */     }
/*  53 */     if (benDTO.getAuuser() != null && !benDTO.getAuuser().equals("")) {
/*  54 */       sql = String.valueOf(sql) + " and o.auuser='" + benDTO.getAuuser() + "'";
/*     */     }
/*  56 */     if (benDTO.getAae016().equals("2"))
/*  57 */       sql = String.valueOf(sql) + " and o.reauflag='" + benDTO.getAae016() + "'"; 
/*  58 */     if (benDTO.getAae016().equals("1")) {
/*  59 */       sql = String.valueOf(sql) + " and o.reauflag='" + benDTO.getAae016() + "'";
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  67 */     sql = String.valueOf(sql) + " order by b.aae218";
/*     */     
/*  69 */     sql = "select d.aab001,e.aab004,d.aab019,c.eac001,c.aac003,c.aae135,c.aac004, to_char(a.amc020,'yyyymmdd') amc020,a.amc026,a.amc024,o.opseno,a.aaz308,a.eac046  from mc02 a,ae02 b, ac01 c ,ab01 d, ae10 e, operationaudit o,sbds_userlog s  where a.aac001=c.aac001 and a.amc024='0207' and a.aaz001=d.aaz001  and b.aae016='1' and o.opseno=s.opseno and a.aaz002=b.aaz002  and o.seno=a.aaz002 and d.aaz001=e.aaz001 and s.functionid in ('4028c7a416c2efdb0116c2f1d1a00003') " + 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  74 */       sql;
/*     */ 
/*     */     
/*  77 */     List<?> queryList = sess.createSQLQuery(sql).list();
/*  78 */     if (queryList.isEmpty()) {
/*  79 */       throw new AppException("鎵句笉鍒扮浉鍏宠褰?);
/*     */     }
/*  81 */     List<BenefitConfirmReverifyDTO> dtolst = new ArrayList<BenefitConfirmReverifyDTO>();
/*     */     
/*  83 */     for (int i = 0; i < queryList.size(); i++) {
/*  84 */       BenefitConfirmReverifyDTO emDTO = new BenefitConfirmReverifyDTO();
/*     */       
/*  86 */       emDTO.setAab001(((Object[])queryList.get(i))[0].toString());
/*  87 */       emDTO.setAab004(((Object[])queryList.get(i))[1].toString());
/*  88 */       emDTO.setAab019(((Object[])queryList.get(i))[2].toString());
/*  89 */       emDTO.setEac001(((Object[])queryList.get(i))[3].toString());
/*  90 */       emDTO.setAac003(((Object[])queryList.get(i))[4].toString());
/*  91 */       emDTO.setAae135(((Object[])queryList.get(i))[5].toString());
/*  92 */       emDTO.setAac004(((Object[])queryList.get(i))[6].toString());
/*     */       try {
/*  94 */         emDTO.setAmc020((new SimpleDateFormat("yyyyMMdd")).parse(((Object[])queryList.get(i))[7].toString()));
/*  95 */       } catch (ParseException e) {
/*  96 */         e.printStackTrace();
/*     */       } 
/*  98 */       emDTO.setAmc026(((Object[])queryList.get(i))[8].toString());
/*  99 */       emDTO.setAmc024(((Object[])queryList.get(i))[9].toString());
/* 100 */       emDTO.setOpseno(Long.valueOf(Long.parseLong(((Object[])queryList.get(i))[10].toString())));
/* 101 */       emDTO.setAaz308(Long.valueOf(Long.parseLong(((Object[])queryList.get(i))[11].toString())));
/* 102 */       emDTO.setEac046(Double.valueOf(Double.parseDouble(((Object[])queryList.get(i))[12].toString())));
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
/* 115 */       dtolst.add(emDTO);
/*     */     } 
/*     */     
/* 118 */     return dtolst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(BenefitConfirmReverifyDTO benDTO) throws AppException {
/* 127 */     JSONArray jList = JSONArray.fromObject(benDTO.getGrid1Data());
/* 128 */     for (int i = 0; i < jList.size(); i++) {
/* 129 */       JSONObject jObj = jList.getJSONObject(i);
/* 130 */       boolean checked = jObj.getBoolean("check");
/* 131 */       if (checked && 
/* 132 */         benDTO.getBiaoji().toString().equals("1")) {
/* 133 */         Long opseno = Long.valueOf(jObj.getString("opseno"));
/* 134 */         ReAuditBS reaudit = new ReAuditBS();
/* 135 */         reaudit.reAudit(opseno);
/*     */       } 
/*     */     } 
/*     */     
/* 139 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\BenefitConfirmReverifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
