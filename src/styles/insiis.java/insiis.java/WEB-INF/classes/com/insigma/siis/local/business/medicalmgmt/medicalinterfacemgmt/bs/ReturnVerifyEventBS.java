/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalinterfacemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalinterfacemgmt.bs.RtnVerifyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalinterfacemgmt.entity.Kcz4;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ 
/*     */ public class ReturnVerifyEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   private RtnVerifyDTO rvDTO;
/*     */   
/*     */   public void setRtnVerifyDTO(RtnVerifyDTO rvDTO) {
/*  37 */     this.rvDTO = rvDTO;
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
/*     */   public List<?> getApplyInfo(RtnVerifyDTO rvDTO) throws AppException {
/*  49 */     StringBuffer sql = new StringBuffer();
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*  51 */     sql.append("select a.eac001,a.aac003,a.akc021, a.akc190,a.ake023,a.aae030,a.aae031,a.ekc005,a.ake020,a.aaz107,a.aaz216,a.akb081,a.akc228,a.ake039,a.ake029,a.ake035,a.akb067,a.elc007,a.aac001,d.eaz040,c.aae044,d.aae016 from Kc24 a , Kb01 c,Kcz4 d,Ac01 b where a.aaz216=d.aaz216 and a.aaz107=c.aaz107 and a.eac001=b.eac001");
/*  52 */     if (rvDTO.getAaz216() != null) {
/*  53 */       sql.append(" and a.aaz216=" + rvDTO.getAaz216());
/*     */     }
/*  55 */     if (!rvDTO.getAke010_str().equals("")) {
/*  56 */       Long ake010_str = DateUtil.strDateToNum(rvDTO.getAke010_str());
/*  57 */       sql.append(" and a.ake010>='" + ake010_str + "'");
/*     */     } 
/*  59 */     if (!rvDTO.getAke010_end().equals("")) {
/*  60 */       Long ake010_end = DateUtil.strDateToNum(rvDTO.getAke010_end());
/*  61 */       sql.append(" and a.ake010<='" + ake010_end + "'");
/*     */     } 
/*  63 */     if (rvDTO.getAaz107() != null) {
/*  64 */       sql.append(" and a.aaz107=" + rvDTO.getAaz107());
/*     */     }
/*  66 */     if (!rvDTO.getAkc190().equals("")) {
/*  67 */       sql.append(" and a.akc190='" + rvDTO.getAkc190() + "'");
/*     */     }
/*  69 */     if (!rvDTO.getEac001().equals("")) {
/*  70 */       sql.append(" and a.eac001='" + rvDTO.getEac001() + "'");
/*     */     }
/*  72 */     if (rvDTO.getAae016().equals("0")) {
/*  73 */       sql.append(" and d.aae016='0' ");
/*     */     }
/*  75 */     if (rvDTO.getAae016().equals("1")) {
/*  76 */       sql.append(" and d.aae016='1'");
/*     */     }
/*  78 */     if (rvDTO.getAae016().equals("2")) {
/*  79 */       sql.append(" and d.aae016='2'");
/*     */     }
/*  81 */     if (rvDTO.getAae016().equals("3")) {
/*  82 */       sql.append(" and d.aae016='3'");
/*     */     }
/*  84 */     if (!rvDTO.getAac003().equals("")) {
/*  85 */       sql.append(" and b.aac003='" + rvDTO.getAac003() + "'");
/*     */     }
/*  87 */     if (!rvDTO.getAae135().equals("")) {
/*  88 */       sql.append(" and b.aae135='" + rvDTO.getAae135() + "'");
/*     */     }
/*     */     
/*  91 */     Query query = sess.createQuery(sql.toString());
/*  92 */     List<?> queryList = query.list();
/*  93 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(RtnVerifyDTO rvDTO) throws AppException {
/* 104 */     JSONArray jList = JSONArray.fromObject(rvDTO.getKc24ListData());
/* 105 */     for (int i = 0; i < jList.size(); i++) {
/* 106 */       JSONObject jObj = jList.getJSONObject(i);
/* 107 */       boolean checked = jObj.getBoolean("check");
/* 108 */       if (checked) {
/* 109 */         HBSession sess = HBUtil.getHBSession();
/* 110 */         List<Kcz4> kcz4List = sess.createQuery("from Kcz4 where aaz216=:aaz216").setLong("aaz216", jObj.getLong("aaz216")).list();
/* 111 */         for (int j = 0; j < kcz4List.size(); j++) {
/* 112 */           Kcz4 kcz4 = kcz4List.get(j);
/* 113 */           if (rvDTO.getBiaoji().toString().equals("1")) {
/* 114 */             kcz4.setAae016("1");
/* 115 */             kcz4.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 116 */             kcz4.setAae015(HBUtil.getSysdate());
/* 117 */             sess.update(kcz4);
/*     */           } else {
/*     */             
/* 120 */             kcz4.setAae016("2");
/* 121 */             kcz4.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 122 */             kcz4.setAae015(HBUtil.getSysdate());
/* 123 */             sess.update(kcz4);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 129 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalinterfacemgmt\bs\ReturnVerifyEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
