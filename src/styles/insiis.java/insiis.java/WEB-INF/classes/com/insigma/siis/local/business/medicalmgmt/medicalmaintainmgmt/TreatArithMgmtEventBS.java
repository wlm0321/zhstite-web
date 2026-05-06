/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ka12;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.QueryTreatArithDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.TreatArithMgmtDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TreatArithMgmtEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(TreatArithMgmtDTO taDTO) throws AppException {
/*  36 */     HBSession sess = HBUtil.getHBSession();
/*  37 */     StringBuffer sql = new StringBuffer();
/*  38 */     sql.append("select a.eke029,a.eke030,a.aae030,a.aae031,a.aae100 from Ka14 a ");
/*  39 */     Query query = sess.createQuery(sql.toString());
/*  40 */     List<?> queryList = query.list();
/*  41 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<QueryTreatArithDTO> queryInfo(Long eke029) throws AppException {
/*  52 */     HBSession sess = HBUtil.getHBSession();
/*  53 */     List<?> queryList = sess.createQuery("from Ka12 a where a.eke029=:eke029 order by eke034").setLong("eke029", eke029.longValue()).list();
/*  54 */     List<QueryTreatArithDTO> dtolst = new ArrayList<QueryTreatArithDTO>();
/*     */     
/*  56 */     for (int i = 0; i < queryList.size(); i++) {
/*  57 */       QueryTreatArithDTO taDTO = new QueryTreatArithDTO();
/*  58 */       CopyIgnoreProperty.copy(queryList.get(i), taDTO);
/*  59 */       dtolst.add(taDTO);
/*     */     } 
/*  61 */     return dtolst;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object doDelete(TreatArithMgmtDTO taDTO) throws AppException {
/*  66 */     HBSession sess = HBUtil.getHBSession();
/*  67 */     JSONArray jList = JSONArray.fromObject(taDTO.getGrid2Data());
/*  68 */     for (int i = 0; i < jList.size(); i++) {
/*     */       
/*  70 */       JSONObject jObj = jList.getJSONObject(i);
/*  71 */       boolean checked = jObj.getBoolean("check");
/*  72 */       if (checked) {
/*  73 */         List<Ka12> ka12List = sess.createQuery("from Ka12 a where a.aaz131=:aaz131").setLong("aaz131", jObj.getLong("aaz131")).list();
/*  74 */         Ka12 ka12 = ka12List.get(0);
/*  75 */         sess.delete(ka12);
/*     */       } 
/*     */     } 
/*  78 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(TreatArithMgmtDTO taDTO) throws AppException {
/*  87 */     HBSession sess = HBUtil.getHBSession();
/*  88 */     if (taDTO.getAaz131() == null || taDTO.getAaz131().toString() == "") {
/*  89 */       Ka12 ka12 = new Ka12();
/*  90 */       ka12.setAaz131(new Long(HBUtil.getSequence("SQ_AAZ131")));
/*  91 */       ka12.setEke029(taDTO.getEke029());
/*  92 */       ka12.setEke034(taDTO.getEke034());
/*  93 */       ka12.setEka014(taDTO.getEka014());
/*  94 */       if (!taDTO.getAka101().equals("")) {
/*  95 */         ka12.setAka101(taDTO.getAka101());
/*     */       }
/*  97 */       if (taDTO.getEke061() == null || taDTO.getEke061().toString() == "") {
/*  98 */         ka12.setEke061(taDTO.getEke061());
/*     */       }
/* 100 */       ka12.setAka048(taDTO.getAka048());
/* 101 */       ka12.setAka049(taDTO.getAka049());
/* 102 */       ka12.setAka047(taDTO.getAka047());
/* 103 */       if (taDTO.getEka009() == null || taDTO.getEka009().toString() == "") {
/* 104 */         ka12.setEka009(taDTO.getEka009());
/*     */       }
/* 106 */       if (taDTO.getEke027() == null || taDTO.getEke027().toString() == "") {
/* 107 */         ka12.setEke027(taDTO.getEke027());
/*     */       }
/* 109 */       if (taDTO.getAja003() == null || taDTO.getAja003().toString() == "") {
/* 110 */         ka12.setAja003(taDTO.getAja003());
/*     */       }
/* 112 */       if (taDTO.getAja002() == null || taDTO.getAja002().toString() == "") {
/* 113 */         ka12.setAja002(taDTO.getAja002());
/*     */       }
/* 115 */       if (taDTO.getEka013() == null || taDTO.getEka013().toString() == "") {
/* 116 */         ka12.setEka013(taDTO.getEka013());
/*     */       }
/* 118 */       if (taDTO.getEke082() == null || taDTO.getEke082().toString() == "") {
/* 119 */         ka12.setEke082(taDTO.getEke082());
/*     */       }
/* 121 */       ka12.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 122 */       ka12.setAae036(HBUtil.getSysdate());
/* 123 */       sess.save(ka12);
/*     */     } else {
/*     */       
/* 126 */       List<Ka12> ka12List = sess.createQuery("from Ka12 a where a.aaz131=:aaz131").setLong("aaz131", taDTO.getAaz131().longValue()).list();
/* 127 */       Ka12 ka12 = ka12List.get(0);
/* 128 */       ka12.setEke034(taDTO.getEke034());
/* 129 */       ka12.setEka014(taDTO.getEka014());
/* 130 */       ka12.setAka101(taDTO.getAka101());
/* 131 */       ka12.setEke061(taDTO.getEke061());
/* 132 */       ka12.setAka048(taDTO.getAka048());
/* 133 */       ka12.setAka049(taDTO.getAka049());
/* 134 */       ka12.setAka047(taDTO.getAka047());
/* 135 */       ka12.setEka009(taDTO.getEka009());
/* 136 */       ka12.setEke027(taDTO.getEke027());
/* 137 */       ka12.setAja003(taDTO.getAja003());
/* 138 */       ka12.setAja002(taDTO.getAja002());
/* 139 */       ka12.setEka013(taDTO.getEka013());
/* 140 */       ka12.setEke082(taDTO.getEke082());
/* 141 */       ka12.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 142 */       ka12.setAae036(HBUtil.getSysdate());
/* 143 */       sess.update(ka12);
/*     */     } 
/* 145 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalmaintainmgmt\TreatArithMgmtEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
