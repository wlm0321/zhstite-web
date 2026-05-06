/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalinterfacemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalinterfacemgmt.bs.ReturnApplyDTO;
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
/*     */ public class ReturnApplyBS
/*     */   extends BSSupport
/*     */ {
/*     */   private ReturnApplyDTO reDTO;
/*     */   
/*     */   public void setReturnApplyDTO(ReturnApplyDTO reDTO) {
/*  34 */     this.reDTO = reDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  44 */     HBSession sess = HBUtil.getHBSession();
/*  45 */     JSONArray jList = JSONArray.fromObject(this.reDTO.getKc24ListData());
/*  46 */     for (int i = 0; i < jList.size(); i++) {
/*  47 */       Kcz4 kcz4 = new Kcz4();
/*  48 */       JSONObject jObj = jList.getJSONObject(i);
/*  49 */       boolean checked = jObj.getBoolean("check");
/*  50 */       Long aaz308 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ308")));
/*  51 */       if (checked) {
/*  52 */         if (jObj.getString("ekz025").equals("1") || jObj.getString("ekz025").equals("2")) {
/*  53 */           throw new AppException("姝よ褰曞凡琚鏍搁€氳繃鎴栫粨绠楀畬姣曪紝涓嶅厑璁搁€€璐?);
/*     */         }
/*  55 */         if (!jObj.getString("eaz040").equals("")) {
/*  56 */           kcz4.setEaz040(jObj.getString("eaz040"));
/*     */         } else {
/*  58 */           kcz4.setEaz040("");
/*     */         } 
/*  60 */         if (!jObj.getString("akc190").equals("")) {
/*  61 */           kcz4.setAkc190(jObj.getString("akc190"));
/*     */         } else {
/*  63 */           kcz4.setAkc190("0");
/*     */         } 
/*  65 */         kcz4.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*     */         
/*  67 */         kcz4.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/*  68 */         kcz4.setAaz216(Long.valueOf(jObj.getLong("aaz216")));
/*  69 */         kcz4.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  70 */         kcz4.setAae036(HBUtil.getSysdate());
/*  71 */         kcz4.setAaz308(aaz308);
/*  72 */         kcz4.setAae016("0");
/*  73 */         sess.save(kcz4);
/*     */       } 
/*     */     } 
/*  76 */     return null;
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
/*     */   public List<?> getApplyInfo(ReturnApplyDTO reDTO) throws AppException {
/* 102 */     String flag = reDTO.getFlag();
/* 103 */     StringBuffer sql = new StringBuffer();
/* 104 */     HBSession sess = HBUtil.getHBSession();
/* 105 */     sql.append("select a.eac001,a.aac003,a.akc021, a.akc190,a.ake023,a.aae030,a.aae031,a.ekc005,a.ake020,a.aaz107,a.aaz216,a.akb081,a.akc228,a.ake039,a.ake029,a.ake035,a.akb067,a.elc007,a.aac001,c.aae044,a.ekz025 from Kc24 a ,Kb01 c,Ac01 b where not exists(from Kcz4 t2 where a.aaz216=t2.aaz216 and t2.aae016<>'2') and a.aka078='2' and a.aka030='2' and a.aaz107=c.aaz107 and a.eac001=b.eac001 ");
/* 106 */     if (flag.equals("1")) {
/* 107 */       sql.append(" and (a.eae020 = '25' or a.eae020 = '26')");
/*     */     }
/* 109 */     if (flag.equals("2")) {
/* 110 */       sql.append(" and a.eae020 = '20'");
/*     */     }
/* 112 */     if (reDTO.getAaz216() != null) {
/* 113 */       sql.append(" and a.aaz216=" + reDTO.getAaz216());
/*     */     }
/* 115 */     if (!reDTO.getAke010_str().equals("")) {
/* 116 */       Long ake010_str = DateUtil.strDateToNum(reDTO.getAke010_str());
/* 117 */       sql.append(" and a.ake010>='" + ake010_str + "'");
/*     */     } 
/* 119 */     if (!reDTO.getAke010_end().equals("")) {
/* 120 */       Long ake010_end = DateUtil.strDateToNum(reDTO.getAke010_end());
/* 121 */       sql.append(" and a.ake010<='" + ake010_end + "'");
/*     */     } 
/* 123 */     if (reDTO.getAaz107() != null) {
/* 124 */       sql.append(" and a.aaz107=" + reDTO.getAaz107());
/*     */     }
/* 126 */     if (!reDTO.getAkc190().equals("")) {
/* 127 */       sql.append(" and a.akc190='" + reDTO.getAkc190() + "'");
/*     */     }
/* 129 */     if (!reDTO.getEac001().equals("")) {
/* 130 */       sql.append(" and a.eac001='" + reDTO.getEac001() + "'");
/*     */     }
/* 132 */     if (!reDTO.getAac003().equals("")) {
/* 133 */       sql.append(" and b.aac003='" + reDTO.getAac003() + "'");
/*     */     }
/* 135 */     if (!reDTO.getAae135().equals("")) {
/* 136 */       sql.append(" and b.aae135='" + reDTO.getAae135() + "'");
/*     */     }
/*     */     
/* 139 */     Query query = sess.createQuery(sql.toString());
/* 140 */     List<?> queryList = query.list();
/* 141 */     return queryList;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalinterfacemgmt\bs\ReturnApplyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
