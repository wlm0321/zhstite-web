/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.HrEnterAccountDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kcic;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kcl7;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import java.sql.SQLException;
/*     */ import java.util.HashMap;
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
/*     */ public class HrEnterAccountVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   private HrEnterAccountDTO heDTO;
/*     */   
/*     */   public HrEnterAccountDTO getHeDTO() {
/*  36 */     return this.heDTO;
/*     */   }
/*     */   
/*     */   public void setHeDTO(HrEnterAccountDTO heDTO) {
/*  40 */     this.heDTO = heDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<?> queryInfo(HrEnterAccountDTO heDTO) throws AppException {
/*  51 */     StringBuffer sql = new StringBuffer();
/*  52 */     HBSession sess = HBUtil.getHBSession();
/*  53 */     sql.append("select a.ekz031,e.eac001,e.aac003,a.akc021,a.eke083,a.aae011,a.aae036 from Kcic a , Ac01 e where a.aac001=e.aac001");
/*  54 */     if (!heDTO.getEac001().equals("")) {
/*  55 */       sql.append(" and e.eac001='" + heDTO.getEac001() + "'");
/*     */     }
/*  57 */     if (!heDTO.getAke010_str().equals("")) {
/*  58 */       Long ake010_str = DateUtil.strDateToNum(heDTO.getAke010_str());
/*  59 */       sql.append(" and to_number(to_char(a.aae036,'yyyyMMdd'))>='" + ake010_str + "'");
/*     */     } 
/*  61 */     if (!heDTO.getAke010_end().equals("")) {
/*  62 */       Long ake010_end = DateUtil.strDateToNum(heDTO.getAke010_end());
/*  63 */       sql.append(" and to_number(to_char(a.aae036,'yyyyMMdd'))<='" + ake010_end + "'");
/*     */     } 
/*  65 */     if (heDTO.getAae016().equals("0")) {
/*  66 */       sql.append(" and a.aae016='0' ");
/*     */     }
/*  68 */     if (heDTO.getAae016().equals("1")) {
/*  69 */       sql.append(" and a.aae016='1'");
/*     */     }
/*  71 */     if (heDTO.getAae016().equals("2")) {
/*  72 */       sql.append(" and a.aae016='2'");
/*     */     }
/*  74 */     if (!heDTO.getAac003().equals("")) {
/*  75 */       sql.append(" and e.aac003='" + heDTO.getAac003() + "'");
/*     */     }
/*  77 */     if (!heDTO.getAae135().equals("")) {
/*  78 */       sql.append(" and e.aae135='" + heDTO.getAae135() + "'");
/*     */     }
/*  80 */     Query query = sess.createQuery(sql.toString());
/*  81 */     List<?> queryList = query.list();
/*  82 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(HrEnterAccountDTO heDTO) throws AppException {
/*  92 */     JSONArray jList = JSONArray.fromObject(heDTO.getGrid1Data());
/*  93 */     for (int i = 0; i < jList.size(); i++) {
/*  94 */       JSONObject jObj = jList.getJSONObject(i);
/*  95 */       boolean checked = jObj.getBoolean("check");
/*  96 */       if (checked) {
/*  97 */         HBSession sess = HBUtil.getHBSession();
/*  98 */         List<Kcic> kcicList = sess.createQuery("from Kcic where ekz031=:ekz031").setLong("ekz031", jObj.getLong("ekz031")).list();
/*  99 */         Kcic kcic = kcicList.get(0);
/* 100 */         Kcl7 kcl7 = new Kcl7();
/* 101 */         if (heDTO.getFlag().toString().equals("1")) {
/* 102 */           kcic.setAae016("1");
/* 103 */           sess.update(kcic);
/* 104 */           CopyIgnoreProperty.copy(kcic, kcl7);
/* 105 */           sess.save(kcl7);
/* 106 */           HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*     */           try {
/* 108 */             tmp = MedicalCommonBS.getQualification(kcic.getAac001(), HBUtil.getSysdate());
/* 109 */           } catch (Exception e) {
/* 110 */             e.printStackTrace();
/*     */           } 
/* 112 */           heDTO.setEae020((String)tmp.get(Integer.valueOf(1)));
/*     */           
/* 114 */           Connection conn = HBUtil.getHBSession().connection();
/*     */           
/*     */           try {
/* 117 */             CallableStatement proc = conn.prepareCall("{ call SIM_MEDICARE.p_Medaccounttransfer(?,?,?,?,?,?,?,?,?,?,?) }");
/*     */             
/* 119 */             proc.setLong(1, kcic.getAac001().longValue());
/* 120 */             proc.setLong(2, kcic.getAaz159().longValue());
/* 121 */             proc.setString(3, heDTO.getEae020());
/* 122 */             proc.setString(4, "103");
/* 123 */             proc.setDouble(5, kcic.getEke083().doubleValue());
/* 124 */             proc.setString(6, kcic.getAae011());
/*     */             
/* 126 */             Date sqlDate = new Date(kcic.getAae036().getTime());
/* 127 */             proc.setDate(7, sqlDate);
/* 128 */             proc.setLong(8, kcic.getAaz308().longValue());
/* 129 */             proc.setInt(9, 0);
/* 130 */             proc.registerOutParameter(10, 4);
/* 131 */             proc.registerOutParameter(11, 12);
/* 132 */             proc.execute();
/* 133 */             Integer retcode = Integer.valueOf(proc.getInt(10));
/* 134 */             if (retcode.intValue() < 0) {
/* 135 */               throw new AppException(proc.getString(11));
/*     */             }
/* 137 */             if (proc != null) {
/* 138 */               proc.close();
/*     */             }
/* 140 */           } catch (SQLException e) {
/* 141 */             e.printStackTrace();
/*     */           } 
/*     */         } else {
/*     */           
/* 145 */           kcic.setAae016("2");
/* 146 */           sess.update(kcic);
/* 147 */           CopyIgnoreProperty.copy(kcic, kcl7);
/* 148 */           sess.save(kcl7);
/*     */         } 
/*     */       } 
/*     */     } 
/* 152 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\HrEnterAccountVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
