/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa01;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.injury.bs.ExpenseMasterDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.QueryExpMasterDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc29;
/*     */ import com.insigma.siis.local.util.ComParameter;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedfeereimburseVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<ExpenseMasterDTO> queryExpMaster(QueryExpMasterDTO qemDTO) throws AppException {
/*  38 */     String sql = new String();
/*  39 */     HBSession sess = HBUtil.getHBSession();
/*  40 */     if (!qemDTO.getEac001().equals("")) {
/*  41 */       sql = String.valueOf(sql) + " and c.eac001='" + qemDTO.getEac001().toString() + "'";
/*     */     }
/*  43 */     if (!qemDTO.getAka130().equals("")) {
/*  44 */       sql = String.valueOf(sql) + " and a.aka130='" + qemDTO.getAka130().toString() + "'";
/*     */     }
/*  46 */     if (!qemDTO.getAac003().equals("")) {
/*  47 */       sql = String.valueOf(sql) + " and c.aac003='" + qemDTO.getAac003().toString() + "'";
/*     */     }
/*  49 */     if (!qemDTO.getAae135().equals("")) {
/*  50 */       sql = String.valueOf(sql) + " and c.aae135='" + qemDTO.getAae135().toString() + "'";
/*     */     }
/*     */     
/*  53 */     if (!qemDTO.getAke010_str().equals("")) {
/*  54 */       sql = String.valueOf(sql) + " and a.ake010>=" + DateUtil.strDateToNum(qemDTO.getAke010_str()).toString();
/*     */     }
/*  56 */     if (!qemDTO.getAke010_end().equals("")) {
/*  57 */       sql = String.valueOf(sql) + " and a.ake010<=" + DateUtil.strDateToNum(qemDTO.getAke010_end()).toString();
/*     */     }
/*  59 */     if (qemDTO.getAac001() != null) {
/*  60 */       sql = String.valueOf(sql) + " and a.aac001=" + qemDTO.getAac001().toString();
/*     */     }
/*  62 */     if (qemDTO.getEaz002().equals("2")) {
/*  63 */       sql = String.valueOf(sql) + " and a.aka077='2' ";
/*     */     } else {
/*  65 */       sql = String.valueOf(sql) + " and a.aka077='0' ";
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  75 */     sql = "from Kc25 a,Kc29 b, Ac01 c ,Operationaudit o,SbdsUserlog s,Ae02 d where a.aac001=c.aac001 and a.eae020='30' and a.akc021='60' and o.opseno=s.opseno and o.seno=d.aaz002 and o.seno=a.aaz002 and a.aaz217=b.aaz217 " + 
/*     */       
/*  77 */       sql + " and b.eaz002='" + qemDTO.getEaz002() + "'";
/*     */     
/*  79 */     List<?> queryList = sess.createQuery(sql).list();
/*  80 */     if (queryList.isEmpty()) {
/*  81 */       throw new AppException("鎵句笉鍒扮浉鍏宠褰?);
/*     */     }
/*  83 */     List<ExpenseMasterDTO> dtolst = new ArrayList<ExpenseMasterDTO>();
/*     */     
/*  85 */     for (int i = 0; i < queryList.size(); i++) {
/*  86 */       ExpenseMasterDTO emDTO = new ExpenseMasterDTO();
/*     */       
/*  88 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[1], emDTO);
/*  89 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[2], emDTO);
/*  90 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[3], emDTO);
/*  91 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[4], emDTO);
/*  92 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[0], emDTO);
/*  93 */       dtolst.add(emDTO);
/*     */     } 
/*  95 */     return dtolst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(QueryExpMasterDTO qemDTO) throws AppException {
/* 105 */     JSONArray jList = JSONArray.fromObject(qemDTO.getGrid1Data());
/* 106 */     for (int i = 0; i < jList.size(); i++) {
/* 107 */       JSONObject jObj = jList.getJSONObject(i);
/* 108 */       boolean checked = jObj.getBoolean("check");
/* 109 */       HBSession sess = HBUtil.getHBSession();
/* 110 */       List<Kc29> kc29List = sess.createQuery(
/* 111 */           "from Kc29 where aaz217=:aaz217 ").setLong("aaz217", 
/* 112 */           jObj.getLong("aaz217")).list();
/* 113 */       if (checked && 
/* 114 */         qemDTO.getBiaoji().toString().equals("1")) {
/* 115 */         String flag = null;
/* 116 */         Aa01 aa01 = ComParameter.getAa01("INJURY_REVERIFY_FLAG");
/* 117 */         String reverifyflag = aa01.getAaa005();
/* 118 */         long reverifyflag1 = (new Long(reverifyflag)).longValue();
/* 119 */         if (reverifyflag1 == 0L) {
/* 120 */           flag = "0";
/*     */         } else {
/* 122 */           flag = "1";
/*     */         } 
/* 124 */         aa01 = ComParameter.getAa01("INJURY_VERIFY_QUOTA");
/* 125 */         String quote = aa01.getAaa005();
/* 126 */         long quote1 = (new Long(quote)).longValue();
/* 127 */         if (jObj.getLong("elc007") >= quote1 && 
/* 128 */           flag.equals("1")) {
/* 129 */           for (int j = 0; j < kc29List.size(); j++) {
/* 130 */             Kc29 kc29 = kc29List.get(j);
/*     */             
/* 132 */             kc29.setEaz003(
/* 133 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 134 */             kc29.setEaz004(HBUtil.getSysdate());
/* 135 */             kc29.setEaz002("1");
/* 136 */             kc29.setAae016("0");
/*     */             
/* 138 */             sess.update(kc29);
/*     */           } 
/*     */         } else {
/* 141 */           HBSession session = HBUtil.getHBSession();
/* 142 */           String aaz3081 = jObj.getString("aaz308");
/* 143 */           Long aaz308s = Long.valueOf(aaz3081);
/* 144 */           String aaz309s = null;
/* 145 */           for (int j = 0; j < kc29List.size(); j++) {
/* 146 */             if (((Kc29)kc29List.get(j)).getAka078().equals("1")) {
/* 147 */               aaz309s = "ACD1";
/* 148 */             } else if (((Kc29)kc29List.get(j)).getAka078().equals("2")) {
/* 149 */               aaz309s = "ACD2";
/*     */             } 
/* 151 */             String hql = "from Aa50 b where b.aaz002 in(select a.aaz002 from Aa50 a where a.aaz308='" + aaz308s + "') and b.aaz309='" + aaz309s + "'";
/* 152 */             Query query = session.createQuery(hql);
/* 153 */             List<Aa50> listAa50 = query.list();
/* 154 */             if (listAa50.isEmpty()) {
/* 155 */               for (int k = 0; k < kc29List.size(); k++) {
/* 156 */                 Kc29 kc29 = kc29List.get(k);
/*     */                 
/* 158 */                 kc29.setEaz003(
/* 159 */                     SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 160 */                 kc29.setEaz004(HBUtil.getSysdate());
/* 161 */                 kc29.setEaz002("1");
/* 162 */                 kc29.setAae016("1");
/* 163 */                 sess.update(kc29);
/*     */               } 
/*     */             } else {
/* 166 */               Long aaz308 = ((Aa50)listAa50.get(0)).getAaz308();
/* 167 */               OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 168 */               onceBenefitEventBS.load(aaz308);
/* 169 */               onceBenefitEventBS.audit();
/* 170 */               for (int f = 0; f < kc29List.size(); f++) {
/* 171 */                 Kc29 kc29 = kc29List.get(f);
/*     */                 
/* 173 */                 kc29.setEaz003(
/* 174 */                     SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 175 */                 kc29.setEaz004(HBUtil.getSysdate());
/* 176 */                 kc29.setEaz002("1");
/* 177 */                 kc29.setAae016("1");
/* 178 */                 sess.update(kc29);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 187 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\MedfeereimburseVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
