/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.injury.bs.ExpenseMasterDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.QueryExpMasterDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc29;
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
/*     */ public class MedFeereimbusereverifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<ExpenseMasterDTO> queryExpMaster(QueryExpMasterDTO qemDTO) throws AppException {
/*  32 */     String sql = new String();
/*  33 */     HBSession sess = HBUtil.getHBSession();
/*  34 */     if (!qemDTO.getEac001().equals("")) {
/*  35 */       sql = String.valueOf(sql) + " and c.eac001='" + qemDTO.getEac001().toString() + "'";
/*     */     }
/*  37 */     if (!qemDTO.getAka130().equals("")) {
/*  38 */       sql = String.valueOf(sql) + " and a.aka130='" + qemDTO.getAka130().toString() + "'";
/*     */     }
/*  40 */     if (!qemDTO.getAac003().equals("")) {
/*  41 */       sql = String.valueOf(sql) + " and c.aac003='" + qemDTO.getAac003().toString() + "'";
/*     */     }
/*  43 */     if (!qemDTO.getAae135().equals("")) {
/*  44 */       sql = String.valueOf(sql) + " and c.aae135='" + qemDTO.getAae135().toString() + "'";
/*     */     }
/*  46 */     if (qemDTO.getEaz003() != null && !qemDTO.getEaz003().equals("")) {
/*  47 */       sql = String.valueOf(sql) + " and b.eaz003='" + qemDTO.getEaz003() + "'";
/*     */     }
/*  49 */     if (!qemDTO.getAke010_str().equals("")) {
/*  50 */       sql = String.valueOf(sql) + " and a.ake010>=" + DateUtil.strDateToNum(qemDTO.getAke010_str()).toString();
/*     */     }
/*  52 */     if (!qemDTO.getAke010_end().equals("")) {
/*  53 */       sql = String.valueOf(sql) + " and a.ake010<=" + DateUtil.strDateToNum(qemDTO.getAke010_end()).toString();
/*     */     }
/*  55 */     if (qemDTO.getAac001() != null) {
/*  56 */       sql = String.valueOf(sql) + " and a.aac001=" + qemDTO.getAac001().toString();
/*     */     }
/*  58 */     if (qemDTO.getAae016().equals("0")) {
/*  59 */       sql = String.valueOf(sql) + " and a.aka077='0'  and (b.aae016 is null or b.aae016=" + qemDTO.getAae016() + ") ";
/*     */     }
/*  61 */     if (qemDTO.getAae016().equals("2"))
/*  62 */       sql = String.valueOf(sql) + " and a.aka077='2'  and b.aae016=" + qemDTO.getAae016(); 
/*  63 */     if (qemDTO.getAae016().equals("1")) {
/*  64 */       sql = String.valueOf(sql) + " and a.aka077='0' and b.aae016=" + qemDTO.getAae016();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  73 */     sql = "from Kc25 a,Kc29 b, Ac01 c ,Operationaudit o,SbdsUserlog s,Ae02 d where a.aac001=c.aac001 and b.eaz002='1' and a.eae020='30' and a.akc021='60' and o.opseno=s.opseno and o.seno=d.aaz002 and o.seno=a.aaz002 and a.aaz217=b.aaz217 " + 
/*  74 */       sql;
/*     */ 
/*     */     
/*  77 */     List<?> queryList = sess.createQuery(sql).list();
/*  78 */     if (queryList.isEmpty()) {
/*  79 */       throw new AppException("鎵句笉鍒扮浉鍏宠褰?);
/*     */     }
/*  81 */     List<ExpenseMasterDTO> dtolst = new ArrayList<ExpenseMasterDTO>();
/*     */     
/*  83 */     for (int i = 0; i < queryList.size(); i++) {
/*  84 */       ExpenseMasterDTO emDTO = new ExpenseMasterDTO();
/*     */       
/*  86 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[1], emDTO);
/*  87 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[2], emDTO);
/*  88 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[3], emDTO);
/*  89 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[4], emDTO);
/*  90 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[0], emDTO);
/*  91 */       dtolst.add(emDTO);
/*     */     } 
/*  93 */     return dtolst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(QueryExpMasterDTO qemDTO) throws AppException {
/* 102 */     JSONArray jList = JSONArray.fromObject(qemDTO.getGrid1Data());
/* 103 */     for (int i = 0; i < jList.size(); i++) {
/* 104 */       JSONObject jObj = jList.getJSONObject(i);
/* 105 */       boolean checked = jObj.getBoolean("check");
/* 106 */       if (checked) {
/* 107 */         HBSession sess = HBUtil.getHBSession();
/* 108 */         List<Kc29> kc29List = sess.createQuery("from Kc29 where aaz217=:aaz217 ").setLong("aaz217", jObj.getLong("aaz217")).list();
/* 109 */         if (qemDTO.getBiaoji().toString().equals("1")) {
/* 110 */           HBSession session = HBUtil.getHBSession();
/* 111 */           String aaz3081 = jObj.getString("aaz308");
/* 112 */           Long aaz308s = Long.valueOf(aaz3081);
/* 113 */           String aaz309s = null;
/* 114 */           for (int j = 0; j < kc29List.size(); j++) {
/* 115 */             if (((Kc29)kc29List.get(j)).getAka078().equals("1")) {
/* 116 */               aaz309s = "ACD1";
/* 117 */             } else if (((Kc29)kc29List.get(j)).getAka078().equals("2")) {
/* 118 */               aaz309s = "ACD2";
/*     */             } 
/* 120 */             String hql = "from Aa50 b where b.aaz002 in(select a.aaz002 from Aa50 a where a.aaz308='" + aaz308s + "') and b.aaz309='" + aaz309s + "'";
/* 121 */             Query query = session.createQuery(hql);
/* 122 */             List<Aa50> listAa50 = query.list();
/* 123 */             if (!listAa50.isEmpty()) {
/* 124 */               Long aaz308 = ((Aa50)listAa50.get(0)).getAaz308();
/* 125 */               OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 126 */               onceBenefitEventBS.load(aaz308);
/* 127 */               onceBenefitEventBS.audit();
/*     */             } 
/* 129 */             for (int k = 0; k < kc29List.size(); k++) {
/* 130 */               Kc29 kc29 = kc29List.get(k);
/*     */               
/* 132 */               kc29.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 133 */               kc29.setAae015(HBUtil.getSysdate());
/* 134 */               kc29.setAae016("1");
/* 135 */               sess.update(kc29);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 141 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\MedFeereimbusereverifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
