/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.diffmedpersonnalreg.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diffmedpersonnalreg.entity.Kc70;
/*     */ import com.insigma.siis.local.module.medicalmgmt.diffmedpersonnalreg.DiffMedPersonnalRegDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.diffmedpersonnalreg.Kc70DTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DiffMedPersonnalRegBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<Kc70DTO> getPersonnelInfos(Long aac001) throws AppException {
/*  28 */     List<Kc70DTO> kc70List = new ArrayList<Kc70DTO>();
/*  29 */     HBSession sess = HBUtil.getHBSession();
/*  30 */     CommonQueryBS query = new CommonQueryBS();
/*     */ 
/*     */ 
/*     */     
/*  34 */     Long nCount = Long.valueOf(0L);
/*  35 */     query.setConnection(sess.connection());
/*  36 */     String sql = "select a.ekz070,a.aac001,b.eac001,b.aae135,b.aac003,b.aac004,a.eae020,a.aae030,a.aae031,a.aae100,a.aae011,to_char(a.aae036,'yyyy-mm-dd hh24:mi:ss') aae036,a.aae013,a.eky011,a.eky012,a.eky013 from kc70 a, ac01 b where a.aac001 = b.aac001 and a.aac001 = " + 
/*     */       
/*  38 */       aac001 + 
/*  39 */       "order by a.aae030 desc";
/*  40 */     query.setQuerySQL(sql);
/*  41 */     Vector<?> vector = query.query();
/*  42 */     Iterator<?> iterator = vector.iterator();
/*  43 */     if (iterator != null)
/*     */     {
/*  45 */       while (iterator.hasNext()) {
/*     */         try {
/*  47 */           Kc70DTO dto = new Kc70DTO();
/*  48 */           HashMap tmp = (HashMap)iterator.next();
/*  49 */           dto.setCheck(Boolean.valueOf(false));
/*     */           
/*  51 */           dto.setAac001(Long.valueOf(tmp.get("aac001").toString()));
/*  52 */           dto.setAac003(tmp.get("aac003").toString());
/*  53 */           dto.setAac004(tmp.get("aac004").toString());
/*  54 */           dto.setEac001(tmp.get("eac001").toString());
/*  55 */           dto.setAae135(tmp.get("aae135").toString());
/*  56 */           dto.setEkz070(Long.valueOf(tmp.get("ekz070").toString()));
/*  57 */           if (tmp.get("eae020") != null && !tmp.get("eae020").equals("")) {
/*  58 */             dto.setEae020(tmp.get("eae020").toString());
/*     */           } else {
/*  60 */             dto.setEae020("");
/*     */           } 
/*  62 */           if (tmp.get("aae100") != null && !tmp.get("aae100").equals("")) {
/*  63 */             dto.setAae100(tmp.get("aae100").toString());
/*     */           } else {
/*  65 */             dto.setAae100("");
/*     */           } 
/*  67 */           if (tmp.get("aae013") != null && !tmp.get("aae013").equals("")) {
/*  68 */             dto.setAae013(tmp.get("aae013").toString());
/*     */           } else {
/*  70 */             dto.setAae013("");
/*     */           } 
/*  72 */           if (tmp.get("aae030") != null && !tmp.get("aae030").equals("")) {
/*  73 */             dto.setAae030(tmp.get("aae030").toString());
/*     */           } else {
/*  75 */             dto.setAae030("");
/*     */           } 
/*  77 */           if (tmp.get("aae031") != null && !tmp.get("aae031").equals("")) {
/*  78 */             dto.setAae031(tmp.get("aae031").toString());
/*     */           } else {
/*  80 */             dto.setAae031("");
/*     */           } 
/*  82 */           if (tmp.get("aae011") != null && !tmp.get("aae011").equals("")) {
/*  83 */             dto.setAae011(tmp.get("aae011").toString());
/*     */           } else {
/*  85 */             dto.setAae011("");
/*     */           } 
/*  87 */           if (tmp.get("aae036") != null && !tmp.get("aae036").equals("")) {
/*  88 */             dto.setAae036(tmp.get("aae036").toString());
/*     */           } else {
/*  90 */             dto.setAae036(null);
/*     */           } 
/*  92 */           if (tmp.get("eky011") != null && !tmp.get("eky011").equals("")) {
/*  93 */             dto.setEky011(tmp.get("eky011").toString());
/*     */           } else {
/*  95 */             dto.setEky011("");
/*     */           } 
/*  97 */           if (tmp.get("eky012") != null && !tmp.get("eky012").equals("")) {
/*  98 */             dto.setEky012(tmp.get("eky012").toString());
/*     */           } else {
/* 100 */             dto.setEky012(null);
/*     */           } 
/* 102 */           if (tmp.get("eky013") != null && !tmp.get("eky013").equals("")) {
/* 103 */             dto.setEky013(tmp.get("eky013").toString());
/*     */           } else {
/* 105 */             dto.setEky013("");
/*     */           } 
/* 107 */           nCount = Long.valueOf(nCount.longValue() + 1L);
/* 108 */           kc70List.add(dto);
/* 109 */         } catch (Exception e) {
/* 110 */           throw new AppException("鑾峰彇寮傚湴灏卞尰鐧昏浜哄憳淇℃伅鍑洪敊!", e);
/*     */         } 
/*     */       } 
/*     */     }
/* 114 */     return kc70List;
/*     */   }
/*     */   
/*     */   public void save(DiffMedPersonnalRegDTO dto) throws AppException {
/* 118 */     HBSession sess = HBUtil.getHBSession();
/* 119 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 120 */     eventDto.setAaz002(dto.getAaz002());
/* 121 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 122 */     JSONArray jList = JSONArray.fromObject(dto.getKc70Data());
/* 123 */     for (int i = 0; i < jList.size(); i++) {
/* 124 */       JSONObject jo = jList.getJSONObject(i);
/* 125 */       Long ekz070 = Long.valueOf(jo.getLong("ekz070"));
/* 126 */       Long aae030 = Long.valueOf(Long.parseLong(String.valueOf(jo.getString("aae030").substring(0, 4)) + jo.getString("aae030").substring(5, 7) + jo.getString("aae030").substring(8, 10)));
/* 127 */       String saae031 = jo.getString("aae031");
/* 128 */       Long aae031 = null;
/* 129 */       if (jo.containsKey("aae031") && !saae031.equals("null")) {
/* 130 */         aae031 = Long.valueOf(Long.parseLong(String.valueOf(jo.getString("aae031").substring(0, 4)) + jo.getString("aae031").substring(5, 7) + jo.getString("aae031").substring(8, 10)));
/*     */       }
/* 132 */       String aaaaaa = jo.getString("aaaaaa");
/* 133 */       if (!ekz070.equals(Long.valueOf(0L)) && aaaaaa.equals("2")) {
/* 134 */         Query kc70query = sess.createQuery(" from Kc70 where ekz070 =:ekz070 ");
/* 135 */         kc70query.setLong("ekz070", ekz070.longValue());
/* 136 */         Kc70 kc70update = (Kc70)kc70query.uniqueResult();
/* 137 */         kc70update.setAae100(jo.getString("aae100"));
/* 138 */         kc70update.setAae030(aae030);
/* 139 */         kc70update.setAae031(aae031);
/* 140 */         kc70update.setEky011(jo.getString("eky011"));
/* 141 */         kc70update.setEky012(jo.getString("eky012"));
/* 142 */         kc70update.setEky013(jo.getString("eky013"));
/* 143 */         kc70update.setAae013(jo.getString("aae013"));
/* 144 */         kc70update.setAae011(aae011);
/* 145 */         kc70update.setAae036(HBUtil.getSysdate());
/* 146 */         sess.update(kc70update);
/*     */       } 
/* 148 */       if (aaaaaa.equals("1")) {
/* 149 */         Kc70 kc70 = new Kc70();
/* 150 */         kc70.setEkz070(Long.valueOf(HBUtil.getSequence("SQ_EKZ070")));
/* 151 */         kc70.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 152 */         kc70.setEae020(jo.getString("eae020"));
/* 153 */         kc70.setAae030(aae030);
/* 154 */         kc70.setAae031(aae031);
/* 155 */         kc70.setAae100(jo.getString("aae100"));
/* 156 */         kc70.setEky011(jo.getString("eky011"));
/* 157 */         kc70.setEky012(jo.getString("eky012"));
/* 158 */         kc70.setEky013(jo.getString("eky013"));
/* 159 */         kc70.setAae013(jo.getString("aae013"));
/* 160 */         kc70.setAae011(aae011);
/* 161 */         kc70.setAae036(HBUtil.getSysdate());
/* 162 */         sess.save(kc70);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\diffmedpersonnalreg\bs\DiffMedPersonnalRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
