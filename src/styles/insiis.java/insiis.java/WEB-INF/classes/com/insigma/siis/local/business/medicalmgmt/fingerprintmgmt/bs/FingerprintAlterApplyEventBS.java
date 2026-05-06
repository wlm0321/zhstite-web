/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.fingerprintmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.fingerprintmgmt.bs.FingerprintDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.fingerprintmgmt.bs.QueryFingerAlterDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.fingerprintmgmt.entity.Kc11;
/*     */ import com.insigma.siis.local.business.medicalmgmt.fingerprintmgmt.entity.Kc12;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FingerprintAlterApplyEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   private FingerprintDTO fpDTO;
/*     */   
/*     */   public List<?> queryFingerprintAlter(QueryFingerAlterDTO qfDTO) throws AppException {
/*  37 */     StringBuffer sql = new StringBuffer();
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*  39 */     sql.append("select b.id.eac001,b.id.aac003,b.id.aaz107,b.id.akc190,b.id.ekz024,b.id.ake023,b.id.ekc004,b.id.aae030,b.id.ekc006,b.id.bdjg,b.id.aaz217,b.id.aac001 from VZyzwxx b where 1=1");
/*  40 */     if (qfDTO.getAaz107() != null) {
/*  41 */       sql.append(" and b.id.aaz107=" + qfDTO.getAaz107());
/*     */     }
/*  43 */     if (!qfDTO.getEke066().equals("")) {
/*  44 */       sql.append(" and b.id.bdjg=" + qfDTO.getEke066());
/*     */     }
/*  46 */     if (!qfDTO.getEac001().equals("")) {
/*  47 */       sql.append(" and b.id.eac001='" + qfDTO.getEac001() + "'");
/*     */     }
/*  49 */     if (!qfDTO.getAac003().equals("")) {
/*  50 */       sql.append(" and b.id.aac003='" + qfDTO.getAac003() + "'");
/*     */     }
/*  52 */     if (!qfDTO.getAae135().equals("")) {
/*  53 */       sql.append(" and b.id.aae135='" + qfDTO.getAae135() + "'");
/*     */     }
/*  55 */     if (!qfDTO.getAkc190().equals("")) {
/*  56 */       sql.append(" and b.id.akc190='" + qfDTO.getAkc190() + "'");
/*     */     }
/*  58 */     if (!qfDTO.getYszw().equals("")) {
/*  59 */       sql.append(" and b.id.zwbj='" + qfDTO.getYszw() + "'");
/*     */     }
/*  61 */     if (!qfDTO.getYbbj().equals("")) {
/*  62 */       sql.append(" and b.id.ybbj='" + qfDTO.getYbbj() + "'");
/*     */     }
/*  64 */     Query query = sess.createQuery(sql.toString());
/*  65 */     List<?> queryList = query.list();
/*  66 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  76 */     HBSession sess = HBUtil.getHBSession();
/*  77 */     JSONArray jList = JSONArray.fromObject(this.fpDTO.getGrid1Data());
/*  78 */     for (int i = 0; i < jList.size(); i++) {
/*  79 */       JSONObject jObj = jList.getJSONObject(i);
/*  80 */       boolean checked = jObj.getBoolean("check");
/*  81 */       if (checked) {
/*  82 */         if (jObj.getString("eke066").equals("2")) {
/*  83 */           List<Kc11> kc11List = sess.createQuery("from Kc11 where aaz217=:aaz217").setLong("aaz217", jObj.getLong("aaz217")).list();
/*  84 */           Kc12 kc12 = new Kc12();
/*  85 */           Kc11 kc11 = kc11List.get(0);
/*  86 */           kc11.setEke066("1");
/*  87 */           kc11.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  88 */           kc11.setAae015(HBUtil.getSysdate());
/*  89 */           sess.update(kc11);
/*  90 */           kc12.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*     */           
/*  92 */           kc12.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/*  93 */           kc12.setAkc190(jObj.getString("akc190"));
/*  94 */           kc12.setAaz217(Long.valueOf(jObj.getLong("aaz217")));
/*  95 */           kc12.setEkc006(kc11.getEkc006());
/*  96 */           kc12.setEke066("1");
/*  97 */           kc12.setEke075(jObj.getString("eke066_str"));
/*  98 */           kc12.setEkz023(jObj.getString("ekz023"));
/*  99 */           kc12.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 100 */           kc12.setAae036(HBUtil.getSysdate());
/* 101 */           kc12.setAaz308(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ308"))));
/* 102 */           kc12.setAae016("1");
/* 103 */           sess.save(kc12);
/*     */         } 
/* 105 */         if (jObj.getString("eke066").equals("0")) {
/* 106 */           Kc12 kc12 = new Kc12();
/* 107 */           Kc11 kc11 = new Kc11();
/* 108 */           List<Kc11> kc11List = sess.createQuery("from Kc11 where aaz217=:aaz217").setLong("aaz217", jObj.getLong("aaz217")).list();
/* 109 */           if (kc11List.size() == 0) {
/* 110 */             kc11.setEkz022(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ022"))));
/* 111 */             kc11.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 112 */             kc11.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/* 113 */             kc11.setAkc190(jObj.getString("akc190"));
/* 114 */             kc11.setAaz217(Long.valueOf(jObj.getLong("aaz217")));
/* 115 */             kc11.setEkc006(new Long(1L));
/* 116 */             kc11.setEke066("1");
/* 117 */             kc11.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 118 */             kc11.setAae036(HBUtil.getSysdate());
/* 119 */             sess.save(kc11);
/*     */           } else {
/* 121 */             kc11 = kc11List.get(0);
/* 122 */             kc11.setEke066("1");
/* 123 */             kc11.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 124 */             kc11.setAae036(HBUtil.getSysdate());
/* 125 */             sess.update(kc11);
/*     */           } 
/* 127 */           kc12.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*     */           
/* 129 */           kc12.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/* 130 */           kc12.setAkc190(jObj.getString("akc190"));
/* 131 */           kc12.setAaz217(Long.valueOf(jObj.getLong("aaz217")));
/* 132 */           kc12.setEkc006(new Long(1L));
/* 133 */           kc12.setEke066("1");
/* 134 */           kc12.setEke075(jObj.getString("eke066_str"));
/* 135 */           kc12.setEkz023(jObj.getString("ekz023"));
/* 136 */           kc12.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 137 */           kc12.setAae036(HBUtil.getSysdate());
/* 138 */           kc12.setAaz308(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ308"))));
/* 139 */           kc12.setAae016("1");
/* 140 */           sess.save(kc12);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 145 */     return null;
/*     */   }
/*     */   
/*     */   public FingerprintDTO getFpDTO() {
/* 149 */     return this.fpDTO;
/*     */   }
/*     */   
/*     */   public void setFpDTO(FingerprintDTO fpDTO) {
/* 153 */     this.fpDTO = fpDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\fingerprintmgmt\bs\FingerprintAlterApplyEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
